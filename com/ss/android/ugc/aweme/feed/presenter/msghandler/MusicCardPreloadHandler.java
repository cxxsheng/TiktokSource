package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.C20221913xe;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.MusicCardOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.ugc.aweme.MusicCardInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes36.dex */
public final class MusicCardPreloadHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    public static final C20221913xe Companion = new Object() { // from class: X.13xe
    };
    public boolean hasPreloadedGecko;

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        if ((((Number) MusicCardOptExperiment.LIZ.getValue()).longValue() & MusicCardOptExperiment.LIZIZ) > 0) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        }
        return null;
    }

    private final String getSchema(Aweme aweme) {
        return parseMusicCardSchema(aweme);
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final void preloadMusicCardData(FeedItemList feedItemList) {
        List<Aweme> items;
        if (feedItemList == null || (items = feedItemList.getItems()) == null || (r2 = items.iterator()) == null) {
            return;
        }
        for (Aweme aweme : items) {
            Intrinsics.checkNotNull(aweme);
            if (MusicCardExtKt.LIZIZ(aweme)) {
                preloadMusicCardResource(aweme);
            }
        }
    }

    private final String parseMusicCardSchema(Aweme aweme) {
        MusicCardInfo musicCardInfo;
        String str;
        Object objCreateFailure;
        Object obj = null;
        if (aweme == null || (musicCardInfo = aweme.musicCardInfo) == null || (str = musicCardInfo.extra) == null) {
            return null;
        }
        try {
            objCreateFailure = (String) ((HashMap) JsonParseUtils.LIZJ(str, new HashMap().getClass())).get("card_style");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pre.msg.mus14", "pamucarsc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[Catch: all -> 0x0080, TRY_ENTER, TryCatch #0 {all -> 0x0080, blocks: (B:17:0x0035, B:19:0x003e, B:21:0x0044, B:23:0x004a, B:25:0x0050, B:26:0x0056, B:32:0x0067, B:27:0x005a, B:29:0x005e, B:31:0x0062), top: B:70:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010d A[Catch: all -> 0x0118, TryCatch #1 {all -> 0x0118, blocks: (B:42:0x00ab, B:44:0x00af, B:49:0x00d7, B:54:0x00e2, B:56:0x00e8, B:57:0x00ec, B:60:0x00f4, B:61:0x010d, B:48:0x00cd, B:46:0x00b3), top: B:72:0x00ab, inners: #2 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [T, org.json.JSONObject] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void preloadMusicCardResource(com.ss.android.ugc.aweme.feed.model.Aweme r12) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.MusicCardPreloadHandler.preloadMusicCardResource(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        preloadMusicCardData(interfaceC1020340cY9.request().LIZ);
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
