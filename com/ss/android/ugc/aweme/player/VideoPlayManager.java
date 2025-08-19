package com.ss.android.ugc.aweme.player;

import X.AbstractC1630430sQA;
import X.C1690690tzM;
import Y.AConsumerS106S0100000_19;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoPlayManager {
    public static boolean LIZJ;
    public static AbstractC1630430sQA<Long> LJ;
    public static boolean LJFF;
    public static final VideoPlayManager LIZ = new VideoPlayManager();
    public static final CompositeDisposable LIZIZ = new CompositeDisposable();
    public static long LIZLLL = 30000;
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(698));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(699));

    public static QArchLiveData LIZ() {
        return (QArchLiveData) LJI.getValue();
    }

    public static QArchLiveData LIZIZ() {
        return (QArchLiveData) LJII.getValue();
    }

    public static void LIZLLL() {
        LIZIZ.clear();
        AbstractC1630430sQA<Long> abstractC1630430sQA = LJ;
        if (abstractC1630430sQA != null) {
            Intrinsics.checkNotNull(abstractC1630430sQA);
            abstractC1630430sQA.dispose();
            LJ = null;
        }
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).release();
        ISimPlayerService.Companion.get().release();
        LIZJ = false;
    }

    public static void LIZJ() {
        if (!LIZJ) {
            LIZJ = true;
            if (ABManager.getInstance().getIntValue(true, "player_background_release_codec_res", 31744, 0) == 1) {
                LIZLLL = ABManager.getInstance().getLongValue(true, "player_background_release_codec_res_countdown_duration", 31744, 30000L);
                LIZIZ.add(AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS391S0000000_33.get$arr$(221), 183)));
            }
        }
    }
}
