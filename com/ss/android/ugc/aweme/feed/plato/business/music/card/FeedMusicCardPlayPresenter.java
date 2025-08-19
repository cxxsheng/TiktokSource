package com.ss.android.ugc.aweme.feed.plato.business.music.card;

import X.AbstractC1656950t6w;
import X.C1013350cMs;
import X.C1656390t62;
import X.C20275014Ev;
import X.InterfaceC860503Hs;
import X.InterfaceC861103Hy;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FeedMusicCardPlayPresenter extends AbstractC1656950t6w<InterfaceC861103Hy, InterfaceC860503Hs> {
    public WeakReference<C1013350cMs> l;

    /* renamed from: m, reason: collision with root package name */
    public float f9986m;
    public final Lazy n;
    public C1656390t62 o;

    @Override // X.AbstractC1656950t6w
    public final long Z() {
        return 392L;
    }

    @Override // X.AbstractC1656950t6w, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC1656950t6w, X.C818150VwQ
    public final void unBindSafe() {
        NextLiveData<Triple<String, String, Float>> nextLiveData;
        C1656390t62 c1656390t62 = this.o;
        if (c1656390t62 != null && (nextLiveData = c1656390t62.a) != null) {
            nextLiveData.removeObserver((Observer) this.n.getValue());
        }
        this.f9986m = 1.0f;
        this.o = null;
        super.unBindSafe();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedMusicCardPlayPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f9986m = 1.0f;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 264));
    }

    public static JSONObject z0(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("playing", z));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mu.car.fee68", "bumucarpla2sta1cha", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    @Override // X.AbstractC1656950t6w, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        Object objCreateFailure;
        Object objCreateFailure2;
        C1656390t62 c1656390t62;
        NextLiveData<Triple<String, String, Float>> nextLiveData;
        super.onBindSafe(qModel);
        try {
            objCreateFailure = getQContext().activity();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mu.car.fee68", "obisaf", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            try {
                objCreateFailure2 = (C1656390t62) ViewModelProviders.of((FragmentActivity) objCreateFailure).get(C1656390t62.class);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.pla1.bu.mu.car.fee68", "obisaf", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
        } else {
            Result.m1866constructorimpl(objCreateFailure);
            objCreateFailure2 = objCreateFailure;
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        this.o = (C1656390t62) objCreateFailure2;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        ComponentActivity componentActivity = (ComponentActivity) objCreateFailure;
        if (componentActivity != null && (c1656390t62 = this.o) != null && (nextLiveData = c1656390t62.a) != null) {
            nextLiveData.observe(componentActivity, (Observer) this.n.getValue());
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void o0(VideoItemParams params, FeedPausePlayParam data) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(data, "data");
        B0(this.l, "music_card_playing_state_change", z0(false));
    }

    @Override // X.AbstractC1656950t6w
    public final void s0(VideoItemParams params, FeedPlayingParam data) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(data, "data");
        B0(this.l, "music_card_playing_state_change", z0(true));
    }

    @Override // X.AbstractC1656950t6w
    public final void r0(VideoItemParams params, FeedPlayProgressParam progressParam) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressParam, "progressParam");
        WeakReference<C1013350cMs> weakReference = this.l;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("progress", progressParam.LJ());
            jSONObject.put("duration", progressParam.LIZLLL());
            Result.m1866constructorimpl(jSONObject.put("speed", Float.valueOf(this.f9986m)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mu.car.fee68", "bumucarpro2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        B0(weakReference, "music_card_progress", jSONObject);
    }

    public static void B0(WeakReference weakReference, String str, JSONObject jSONObject) throws JSONException {
        C1013350cMs c1013350cMs;
        C20275014Ev c20275014Ev = C20275014Ev.LIZIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        c20275014Ev.LJ("MusicCardPlayPresenter", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (weakReference != null && (c1013350cMs = (C1013350cMs) weakReference.get()) != null) {
            c1013350cMs.LJIIZILJ(str, jSONObject);
        } else {
            EnsureManager.ensureNotReachHere("sent event before bullet view is injected");
        }
    }
}
