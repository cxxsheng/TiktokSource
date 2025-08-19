package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C0O4K;
import X.C1256520ih5;
import X.C21626919dg;
import X.C362601Mf;
import X.C385001Uv;
import X.C997103oM;
import Y.ACallableS414S0100000_27;
import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MABaseOptimizeComponent extends BaseComponent<ViewModel> {
    public static boolean b;
    public static boolean c;
    public static final /* synthetic */ Collection d;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 153));

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MABaseOptimizeComponent";
    }

    public final Aweme LLI() {
        Aweme awemeLJIIIIZZ;
        if (!SplashAdServices.getSplashAdService().LIZJ()) {
            return null;
        }
        String strLJII = SplashAdServices.getSplashAdService().getPreloadManager().LJII();
        Intrinsics.checkNotNullExpressionValue(strLJII, "getLastSuccessId(...)");
        if (TextUtils.isEmpty(strLJII) || (awemeLJIIIIZZ = SplashAdServices.getSplashAdService().getPreloadManager().LJIIIIZZ(strLJII)) == null || !awemeLJIIIIZZ.isAd()) {
            return null;
        }
        return awemeLJIIIIZZ;
    }

    static {
        ArrayList arrayList = new ArrayList(9);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(103, -100, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(104, 0, State.BEFORE_SUPER_ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(105, 0, State.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(106, 0, State.ON_WINDOW_FOCUS_CHANGED_FIRST_VISIBLE, false, "onWindowFocusChangedFirstVisible"));
        arrayList.add(new C0O4K(107, -100, State.ON_WINDOW_FOCUS_CHANGED, false, "onWindowFocusChanged"));
        arrayList.add(new C0O4K(108, 0, State.ON_WINDOW_FOCUS_CHANGED_END, false, "onWindowFocusChangedEnd"));
        arrayList.add(new C0O4K(109, 0, State.ON_DESTROY, false, "onDestroy"));
        b = true;
    }

    public final void LLII(boolean z) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && !z) {
            C1256520ih5.LIZLLL(LLI());
        } else {
            Task.callInBackground(new ACallableS414S0100000_27(this, 16));
        }
    }

    public final boolean LLFZ(long j, boolean z) {
        boolean zLIZ;
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "enable_feed_restore_open_cache", "com/ss/android/ugc/aweme/feed/experiment/FeedRestoreOpenCacheConfig", "default") > 0) {
            FeedCacheLoader.LIZ.getClass();
            zLIZ = FeedCacheLoader.LJIIJ();
        } else {
            Lazy<Boolean> lazy = FeedCacheConfig.LIZ;
            zLIZ = C362601Mf.LIZ();
        }
        if (!((C21626919dg) this.a.getValue()).b.LIZ() || z) {
            return false;
        }
        if (j - C997103oM.LIZ.LJJI >= PageSessionHandleDelay.DEFAULT && !FeedCacheConfig.LIZJ.getValue().booleanValue()) {
            return false;
        }
        Intent intent = getActivity().getIntent();
        if (((intent == null || !TextUtils.equals(intent.getAction(), "android.intent.action.MAIN") || !intent.hasCategory("android.intent.category.LAUNCHER")) && !FeedCacheConfig.LIZIZ.getValue().booleanValue()) || !zLIZ || SplashAdServices.getSplashAdService().LIZJ()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02a1  */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(int r13, com.ss.android.ugc.aweme.tetris.State r14, android.os.Bundle r15, X.C039G r16, boolean r17) throws java.lang.IllegalAccessException, org.json.JSONException, java.lang.InterruptedException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 1925
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MABaseOptimizeComponent.run(int, com.ss.android.ugc.aweme.tetris.State, android.os.Bundle, X.039G, boolean):void");
    }
}
