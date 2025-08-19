package com.bytedance.creationkit.domainservice.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEMomentsBimResult;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes32.dex */
public class FeatureInfo {
    public String assetId;
    public float[] c3Feature;
    public VEMomentsBimResult.FaceFeature[] faceFeatures;
    public float[][] faceVerifyFeatures;
    public boolean isLeader;
    public boolean isPorn;
    public String localPath;
    public VEMomentsBimResult.MomentTag[] momentTags;
    public List<Integer> peopleIds;
    public VEMomentsBimResult.ReframeInfo[] reFrameInfos;
    public VEMomentsBimResult.ScoreInfo[] scoreInfos;
    public byte[] similarityFeature;
    public int similarityId;
    public long takenTime;
    public VEMomentsBimResult.ScoreInfo totalScoreInfo;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeatureInfo{assetId='");
        sb.append(this.assetId);
        sb.append('\'');
        sb.append(", localPath='");
        sb.append(this.localPath);
        sb.append('\'');
        sb.append(", faceVerifyFeatures=");
        sb.append(Arrays.toString(this.faceVerifyFeatures));
        sb.append(", reFrameInfos=");
        sb.append(Arrays.toString(this.reFrameInfos));
        sb.append(", isPorn=");
        sb.append(this.isPorn);
        sb.append(", isLeader=");
        sb.append(this.isLeader);
        sb.append(", momentTags=");
        sb.append(Arrays.toString(this.momentTags));
        sb.append(", faceFeatures=");
        sb.append(Arrays.toString(this.faceFeatures));
        sb.append(", totalScoreInfo=");
        sb.append(this.totalScoreInfo);
        sb.append(", scoreInfos=");
        sb.append(Arrays.toString(this.scoreInfos));
        sb.append(", similarityFeature=");
        sb.append(Arrays.toString(this.similarityFeature));
        sb.append(", c3Feature=");
        sb.append(Arrays.toString(this.c3Feature));
        sb.append(", similarityId=");
        sb.append(this.similarityId);
        sb.append(", peopleIds=");
        sb.append(this.peopleIds);
        sb.append(", takenTime=");
        sb.append(this.takenTime);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
