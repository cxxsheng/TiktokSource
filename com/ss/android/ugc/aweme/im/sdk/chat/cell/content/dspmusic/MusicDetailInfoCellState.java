package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic;

import X.C05I4;
import X.C0MFH;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MusicDetailInfoCellState extends C05I4 {
    public final C0MFH contentClickListener;
    public final String musicDesc;
    public final String musicName;
    public final Function0<Unit> reportAttachCallback;
    public final boolean show;

    public final MusicDetailInfoCellState copy(boolean z, String str, String str2, C0MFH c0mfh, Function0<Unit> function0) {
        return new MusicDetailInfoCellState(z, str, str2, c0mfh, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicDetailInfoCellState)) {
            return false;
        }
        MusicDetailInfoCellState musicDetailInfoCellState = (MusicDetailInfoCellState) obj;
        return this.show == musicDetailInfoCellState.show && Intrinsics.areEqual(this.musicName, musicDetailInfoCellState.musicName) && Intrinsics.areEqual(this.musicDesc, musicDetailInfoCellState.musicDesc) && Intrinsics.areEqual(this.contentClickListener, musicDetailInfoCellState.contentClickListener) && Intrinsics.areEqual(this.reportAttachCallback, musicDetailInfoCellState.reportAttachCallback);
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        String str = this.musicName;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.musicDesc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C0MFH c0mfh = this.contentClickListener;
        int iHashCode3 = (iHashCode2 + (c0mfh == null ? 0 : c0mfh.hashCode())) * 31;
        Function0<Unit> function0 = this.reportAttachCallback;
        return iHashCode3 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicDetailInfoCellState(show=");
        sb.append(this.show);
        sb.append(", musicName=");
        sb.append(this.musicName);
        sb.append(", musicDesc=");
        sb.append(this.musicDesc);
        sb.append(", contentClickListener=");
        sb.append(this.contentClickListener);
        sb.append(", reportAttachCallback=");
        sb.append(this.reportAttachCallback);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0MFH getContentClickListener() {
        return this.contentClickListener;
    }

    public final String getMusicDesc() {
        return this.musicDesc;
    }

    public final String getMusicName() {
        return this.musicName;
    }

    public final Function0<Unit> getReportAttachCallback() {
        return this.reportAttachCallback;
    }

    public final boolean getShow() {
        return this.show;
    }

    public MusicDetailInfoCellState() {
        this(false, null, null, null, null);
    }

    public MusicDetailInfoCellState(boolean z, String str, String str2, C0MFH c0mfh, Function0<Unit> function0) {
        this.show = z;
        this.musicName = str;
        this.musicDesc = str2;
        this.contentClickListener = c0mfh;
        this.reportAttachCallback = function0;
    }
}
