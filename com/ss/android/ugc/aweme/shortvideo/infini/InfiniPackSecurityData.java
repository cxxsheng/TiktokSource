package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPackSecurityData implements Serializable {

    @CCG(draftName = "encodedAudioOutputFile", owner = "pengzipei")
    public String encodedAudioOutputFile;

    @CCG(draftName = "extractFramesModel", owner = "pengzipei")
    public ExtractFramesModel extractFramesModel;

    @CCG(draftName = "forceUploadAudioFrame", owner = "pengzipei")
    public Boolean forceUploadAudioFrame;

    public final InfiniPackSecurityData copy(ExtractFramesModel extractFramesModel, String str, Boolean bool) {
        return new InfiniPackSecurityData(extractFramesModel, str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniPackSecurityData)) {
            return false;
        }
        InfiniPackSecurityData infiniPackSecurityData = (InfiniPackSecurityData) obj;
        return Intrinsics.areEqual(this.extractFramesModel, infiniPackSecurityData.extractFramesModel) && Intrinsics.areEqual(this.encodedAudioOutputFile, infiniPackSecurityData.encodedAudioOutputFile) && Intrinsics.areEqual(this.forceUploadAudioFrame, infiniPackSecurityData.forceUploadAudioFrame);
    }

    public int hashCode() {
        ExtractFramesModel extractFramesModel = this.extractFramesModel;
        int iHashCode = (extractFramesModel == null ? 0 : extractFramesModel.hashCode()) * 31;
        String str = this.encodedAudioOutputFile;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.forceUploadAudioFrame;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniPackSecurityData(extractFramesModel=");
        sb.append(this.extractFramesModel);
        sb.append(", encodedAudioOutputFile=");
        sb.append(this.encodedAudioOutputFile);
        sb.append(", forceUploadAudioFrame=");
        sb.append(this.forceUploadAudioFrame);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEncodedAudioOutputFile() {
        return this.encodedAudioOutputFile;
    }

    public final ExtractFramesModel getExtractFramesModel() {
        return this.extractFramesModel;
    }

    public final Boolean getForceUploadAudioFrame() {
        return this.forceUploadAudioFrame;
    }

    public InfiniPackSecurityData() {
        this(null, null, null);
    }

    public final void setEncodedAudioOutputFile(String str) {
        this.encodedAudioOutputFile = str;
    }

    public final void setExtractFramesModel(ExtractFramesModel extractFramesModel) {
        this.extractFramesModel = extractFramesModel;
    }

    public final void setForceUploadAudioFrame(Boolean bool) {
        this.forceUploadAudioFrame = bool;
    }

    public InfiniPackSecurityData(ExtractFramesModel extractFramesModel, String str, Boolean bool) {
        this.extractFramesModel = extractFramesModel;
        this.encodedAudioOutputFile = str;
        this.forceUploadAudioFrame = bool;
    }
}
