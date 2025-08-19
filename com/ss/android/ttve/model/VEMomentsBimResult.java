package com.ss.android.ttve.model;

/* loaded from: classes32.dex */
public class VEMomentsBimResult {
    public float[] c3Feature;
    public VEMomentError error;
    public FaceFeature[] faceFeatures;
    public float[][] faceVerifyFeatures;
    public boolean isLeader;
    public boolean isPorn;
    public MomentTag[] momentTags;
    public ReframeInfo[] reFrameInfos;
    public ScoreInfo[] scoreInfos;
    public MomentFeature similarityFeature;
    public ScoreInfo totalScoreInfo;

    public static class Bbox {
        public int ld_x;
        public int ld_y;
        public int lu_x;
        public int lu_y;
        public int rd_x;
        public int rd_y;
        public int ru_x;
        public int ru_y;

        public Bbox() {
        }

        public Bbox(float f, float f2, float f3, float f4, int i, int i2) {
            float f5 = i;
            int i3 = (int) (f * f5);
            this.ld_x = i3;
            this.lu_x = i3;
            int i4 = (int) (f3 * f5);
            this.rd_x = i4;
            this.ru_x = i4;
            float f6 = i2;
            int i5 = (int) (f2 * f6);
            this.ru_y = i5;
            this.lu_y = i5;
            int i6 = (int) (f4 * f6);
            this.rd_y = i6;
            this.ld_y = i6;
        }
    }

    public static class FaceFeature {
        public float age;
        public Bbox bbox;
        public float boyProb;
        public long faceId;
        public float happyScore;
        public float pitch;
        public float quality;
        public float realFaceProb;
        public Rect rect;
        public float roll;
        public float yaw;

        public FaceFeature() {
        }

        public FaceFeature(long j, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, Rect rect, Bbox bbox) {
            this.faceId = j;
            this.yaw = f;
            this.pitch = f2;
            this.roll = f3;
            this.realFaceProb = f4;
            this.quality = f5;
            this.boyProb = f6;
            this.age = f7;
            this.happyScore = f8;
            this.rect = rect;
            this.bbox = bbox;
        }
    }

    public static class MomentFeature {
        public byte[] featureData;

        public MomentFeature() {
        }

        public MomentFeature(byte[] bArr) {
            this.featureData = bArr;
        }
    }

    public static class MomentTag {
        public float confidence;
        public String name;
        public long tagId;
        public int type;

        public MomentTag() {
        }

        public MomentTag(long j, String str, int i, float f) {
            this.tagId = j;
            this.name = str;
            this.type = i;
            this.confidence = f;
        }
    }

    public static class Rect {
        public float bottom;
        public float left;
        public float right;
        public float top;

        public Rect() {
        }

        public Rect(float f, float f2, float f3, float f4) {
            this.left = f;
            this.top = f2;
            this.right = f3;
            this.bottom = f4;
        }
    }

    public static class ScoreInfo {
        public float faceScore;
        public float frameTimestamp;
        public float meaninglessScore;
        public float portraitScore;
        public float qualityScore;
        public float score;
        public float sharpnessScore;

        public ScoreInfo() {
        }

        public ScoreInfo(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            this.frameTimestamp = f;
            this.score = f2;
            this.faceScore = f3;
            this.qualityScore = f4;
            this.sharpnessScore = f5;
            this.meaninglessScore = f6;
            this.portraitScore = f7;
        }
    }

    public VEMomentsBimResult(VEMomentError vEMomentError) {
        this.error = vEMomentError;
    }

    public static class ReframeInfo {
        public ReframeBoundingBox reframeBoundingBox;
        public float reframeScore;

        public ReframeInfo(float f, ReframeBoundingBox reframeBoundingBox) {
            this.reframeScore = f;
            this.reframeBoundingBox = reframeBoundingBox;
        }
    }

    public static class ReframeBoundingBox {
        public float centerX;
        public float centerY;
        public float height;
        public float rotateAngle;
        public float width;

        public ReframeBoundingBox(float f, float f2, float f3, float f4, float f5) {
            this.centerX = f;
            this.centerY = f2;
            this.width = f3;
            this.height = f4;
            this.rotateAngle = f5;
        }
    }

    public VEMomentsBimResult(FaceFeature[] faceFeatureArr, float[][] fArr, MomentTag[] momentTagArr, boolean z, boolean z2, ScoreInfo scoreInfo, ScoreInfo[] scoreInfoArr, MomentFeature momentFeature, ReframeInfo[] reframeInfoArr, float[] fArr2) {
        this.faceFeatures = faceFeatureArr;
        this.faceVerifyFeatures = fArr;
        this.momentTags = momentTagArr;
        this.isLeader = z;
        this.isPorn = z2;
        this.totalScoreInfo = scoreInfo;
        this.scoreInfos = scoreInfoArr;
        this.similarityFeature = momentFeature;
        this.reFrameInfos = reframeInfoArr;
        this.c3Feature = fArr2;
    }
}
