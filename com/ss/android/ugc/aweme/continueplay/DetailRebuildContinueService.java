package com.ss.android.ugc.aweme.continueplay;

import X.C813602zr;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.detail.experiment.DetailRebuildOptScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DetailRebuildContinueService implements IContinuePlayService {
    public static C813602zr LIZ;
    public static volatile DetailRebuildContinueService LIZIZ;

    public static DetailRebuildContinueService LIZJ() {
        if (LIZIZ == null) {
            synchronized (DetailRebuildContinueService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new DetailRebuildContinueService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final void LIZ(Aweme aweme, String str) {
        LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final long LIZIZ(Aweme aweme, String str, String str2) {
        String aid;
        C813602zr c813602zr;
        if (aweme == null || (aid = aweme.getAid()) == null || (c813602zr = LIZ) == null) {
            return -1L;
        }
        if ((ArraysKt___ArraysKt.contains((String[]) DetailRebuildOptScene.LIZIZ.getValue(), str) || c813602zr.LIZJ) && Intrinsics.areEqual(str2, "textureAvailable") && Intrinsics.areEqual(c813602zr.LIZ, aid)) {
            long j = c813602zr.LIZIZ;
            if (j != -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getForcePlayStartPosition from texture available aid = ");
                sb.append(aid);
                sb.append(", position = ");
                sb.append(j);
                ALog.i("DetailRebuildContinueService", StringBuilderCache.release(sb));
            }
            return j;
        }
        return -1L;
    }
}
