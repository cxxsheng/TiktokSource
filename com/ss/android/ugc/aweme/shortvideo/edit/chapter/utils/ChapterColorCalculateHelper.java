package com.ss.android.ugc.aweme.shortvideo.edit.chapter.utils;

import X.AbstractC2274651Dts;
import X.InterfaceC1125410fHc;
import X.InterfaceC1897460zMr;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes32.dex */
public final class ChapterColorCalculateHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(InterfaceC1125410fHc chapterPlayComponentApi, InterfaceC1897460zMr chapterPlayer, AbstractC2274651Dts parentScene, boolean z, ChapterDetail chapterDetail, List localChapterBarColorList, Function1 successCallBack) {
        long timestamp;
        Intrinsics.checkNotNullParameter(chapterPlayComponentApi, "chapterPlayComponentApi");
        Intrinsics.checkNotNullParameter(chapterPlayer, "chapterPlayer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(localChapterBarColorList, "localChapterBarColorList");
        Intrinsics.checkNotNullParameter(successCallBack, "successCallBack");
        if (!z && chapterDetail != null) {
            timestamp = chapterDetail.getTimestamp();
        } else {
            timestamp = 0;
        }
        Lifecycle lifecycle = parentScene.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ChapterColorCalculateHelper$localUpdateBarColor$1(chapterPlayComponentApi, chapterPlayer, timestamp, localChapterBarColorList, successCallBack, null), 2, null);
    }
}
