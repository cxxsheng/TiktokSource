package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AudioModel {
    public final Long duration;
    public final File localFile;
    public String vid;
    public final List<Float> waveList;

    public AudioModel() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioModel)) {
            return false;
        }
        AudioModel audioModel = (AudioModel) obj;
        return Intrinsics.areEqual(this.localFile, audioModel.localFile) && Intrinsics.areEqual(this.waveList, audioModel.waveList) && Intrinsics.areEqual(this.duration, audioModel.duration) && Intrinsics.areEqual(this.vid, audioModel.vid);
    }

    public final int hashCode() {
        int iHashCode = ((this.localFile.hashCode() * 31) + this.waveList.hashCode()) * 31;
        Long l = this.duration;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.vid;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioModel(localFile=");
        sb.append(this.localFile);
        sb.append(", waveList=");
        sb.append(this.waveList);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", vid=");
        sb.append(this.vid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.duration;
    }

    public final File LIZIZ() {
        return this.localFile;
    }

    public final String LIZJ() {
        return this.vid;
    }

    public final List<Float> LIZLLL() {
        return this.waveList;
    }

    public final void LJ(String str) {
        this.vid = str;
    }

    public AudioModel(File localFile, List waveList, Long l) {
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        Intrinsics.checkNotNullParameter(waveList, "waveList");
        this.localFile = localFile;
        this.waveList = waveList;
        this.duration = l;
        this.vid = null;
    }
}
