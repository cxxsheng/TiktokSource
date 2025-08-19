package com.ss.android.ugc.aweme.album.extra;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class UploadContentNextEvent {
    public final ShortVideoContext LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final EventMapBuilder LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadContentNextEvent)) {
            return false;
        }
        UploadContentNextEvent uploadContentNextEvent = (UploadContentNextEvent) obj;
        return Intrinsics.areEqual(this.LIZ, uploadContentNextEvent.LIZ) && Intrinsics.areEqual(this.LIZIZ, uploadContentNextEvent.LIZIZ) && Intrinsics.areEqual(this.LIZJ, uploadContentNextEvent.LIZJ) && this.LIZLLL == uploadContentNextEvent.LIZLLL && this.LJ == uploadContentNextEvent.LJ && this.LJFF == uploadContentNextEvent.LJFF && Intrinsics.areEqual(this.LJI, uploadContentNextEvent.LJI) && Intrinsics.areEqual(this.LJII, uploadContentNextEvent.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, uploadContentNextEvent.LJIIIIZZ);
    }

    public final int hashCode() {
        ShortVideoContext shortVideoContext = this.LIZ;
        int iHashCode = (((((((((((((shortVideoContext == null ? 0 : shortVideoContext.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31;
        String str = this.LJII;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadContentNextEvent(shortVideoContext=");
        sb.append(this.LIZ);
        sb.append(", contentType=");
        sb.append(this.LIZIZ);
        sb.append(", uploadType=");
        sb.append(this.LIZJ);
        sb.append(", photoCount=");
        sb.append(this.LIZLLL);
        sb.append(", videoCount=");
        sb.append(this.LJ);
        sb.append(", isMultiContent=");
        sb.append(this.LJFF);
        sb.append(", eventMapBuilder=");
        sb.append(this.LJI);
        sb.append(", mvId=");
        sb.append(this.LJII);
        sb.append(", currentTab=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        ShortVideoContext shortVideoContext = this.LIZ;
        if (shortVideoContext != null && TextUtils.equals(shortVideoContext.getEditReportModel().getEnterMethodAlbum(), "click_fast_album")) {
            return;
        }
        CreativeMonitorExperiment.LJII(MobUtilsKt.LJJJLL(this.LIZ, "upload_content_next"), new ALambdaS900S0100000_16(this, 116));
    }

    public UploadContentNextEvent(ShortVideoContext shortVideoContext, String contentType, String uploadType, int i, int i2, int i3, EventMapBuilder eventMapBuilder, String str, String str2, int i4) {
        i = (i4 & 8) != 0 ? 0 : i;
        i2 = (i4 & 16) != 0 ? 0 : i2;
        i3 = (i4 & 32) != 0 ? 0 : i3;
        eventMapBuilder = (i4 & 64) != 0 ? EventMapBuilder.newBuilder() : eventMapBuilder;
        str = (i4 & 128) != 0 ? null : str;
        str2 = (i4 & 256) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(uploadType, "uploadType");
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        this.LIZ = shortVideoContext;
        this.LIZIZ = contentType;
        this.LIZJ = uploadType;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = eventMapBuilder;
        this.LJII = str;
        this.LJIIIIZZ = str2;
    }
}
