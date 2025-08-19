package com.ss.android.ttve.model;

import com.ss.android.ttve.model.VEMomentsBimResult;

/* loaded from: classes49.dex */
public class VEMomentsAimTimInput {
    public MaterialInfo[] materialInfos;
    public long templateId;
    public TemplateRec templateRec;
    public UserInfo userInfo;

    /* loaded from: classes32.dex */
    public static class ContentInfo {
        public VEMomentsBimResult.FaceFeature[] faceFeatures;
        public boolean isLeader;
        public boolean isPorn;
        public VEMomentsBimResult.MomentTag[] momentTags;
        public int[] peopleIds;
        public VEMomentsBimResult.ScoreInfo[] scoreInfos;
        public long similarityId;
        public VEMomentsBimResult.ScoreInfo totalScoreInfo;
    }

    public static class MaterialInfo {
        public ContentInfo contentInfo;
        public int materialId;
        public MetaInfo metaInfo;
    }

    public static class MetaInfo {
        public long createTime;
        public float duration;
        public int height;
        public String imgPath;
        public boolean isCamera;
        public String location;
        public long modifyTime;
        public int orientation;
        public long shotTime;
        public long size;
        public int width;
    }

    public static class TemplatePair {
        public String momentId;
        public int momentSource;
        public long templateId;
    }

    public static class TemplateRec {
        public int coverId;
        public String momentId;
        public TemplatePair[] templatePairs;
    }

    public static class UserInfo {
        public float age;
        public float boyProb;
        public String place;
    }
}
