package com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.album;

import X.C1875930yo8;
import X.C1875980yoD;
import X.C1875990yoE;
import X.InterfaceC1876150yoU;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.pixelplastic.AlbumAutoFilmPerformanceMob;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes32.dex */
public final class AlbumAutoFilmDownloadResource {
    public final InterfaceC1876150yoU LIZ;

    public AlbumAutoFilmDownloadResource(InterfaceC1876150yoU templateService) {
        Intrinsics.checkNotNullParameter(templateService, "templateService");
        this.LIZ = templateService;
    }

    public final void LIZ(C1875930yo8 data, AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob, Function2<? super C1875980yoD, ? super C1875930yo8, Unit> callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(albumAutoFilmPerformanceMob, "albumAutoFilmPerformanceMob");
        Intrinsics.checkNotNullParameter(callback, "callback");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C1875990yoE(CoroutineExceptionHandler.Key, callback, jCurrentTimeMillis, data))), null, null, new AlbumAutoFilmDownloadResource$downloadResource$2(albumAutoFilmPerformanceMob, this, data, callback, jCurrentTimeMillis, null), 3, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.pix.sma.al.alb7", "dowres2", "java/lang/Exception", ProfileManager.VERSION);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception: ");
            sb.append(e.getMessage());
            callback.invoke(new C1875980yoD(jCurrentTimeMillis2, 3, 0, -88, StringBuilderCache.release(sb)), data);
        }
    }
}
