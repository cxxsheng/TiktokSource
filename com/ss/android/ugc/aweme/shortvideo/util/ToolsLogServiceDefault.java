package com.ss.android.ugc.aweme.shortvideo.util;

import X.C1G38;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.log.ToolsLogService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ToolsLogServiceDefault implements ToolsLogService {
    public final /* synthetic */ C1G38 LIZ = C1G38.LIZ;

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJ(ToolsLogBusiness tag, String subTag, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.LIZ.LJ(tag, subTag, th);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJFF(ToolsLogBusiness tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.LIZ.LJFF(tag, subTag, str);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJI(ToolsLogBusiness tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.LIZ.LJI(tag, subTag, str);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJII(ToolsLogBusiness tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.LIZ.LJII(tag, subTag, str);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJIIIIZZ(ToolsLogBusiness tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.LIZ.LJIIIIZZ(tag, subTag, str);
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LIZ(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.getClass();
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LIZIZ(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.getClass();
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LIZJ(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.getClass();
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LIZLLL(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.getClass();
    }

    @Override // com.ss.android.ugc.aweme.log.ToolsLogService
    public final void LJIIIZ(ToolsLogBusiness tag, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.getClass();
    }
}
