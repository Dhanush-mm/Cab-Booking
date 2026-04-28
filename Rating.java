class Rating {
    int ratingId;
    int tripId;
    String raterType;
    int score;
    String comment;
    public Rating(int ratingId,int tripId,String raterType,int score,String comment)
    {
        this.ratingId=ratingId;
        this.tripId=tripId;
        this.raterType=raterType;
        this.score=score;
        this.comment=comment;
    }
}
