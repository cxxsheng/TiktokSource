package com.ss.android.ugc.aweme.sticker.handler;

import X.C0ROB;
import X.C0RQ2;
import X.C1G59;
import X.C2268221DjV;
import X.C512450JwW;
import X.C699860RQn;
import X.C700330RSi;
import X.C970540bFp;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import Y.AObjectS283S0100000_12;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class EffectUGCDataHandler extends C0RQ2 implements C0ROB, ByteXGenericLifecycleObserver {
    public static final Map<Integer, String> j = new LinkedHashMap();
    public static final Map<String, String> k = new LinkedHashMap();
    public static final MutableLiveData<Map<String, String>> l = new MutableLiveData<>();
    public final ShortVideoContext b;
    public final InterfaceC687550QrG c;
    public final InterfaceC692890Qzs d;
    public final LifecycleOwner e;
    public final Function0<EffectUGCDownloader> f;
    public Effect g;
    public final Lazy h;
    public final Lazy i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.g = null;
        ((LinkedHashMap) j).clear();
    }

    public final int LJIIIIZZ() {
        int i;
        int size = this.b.LIZLLL().size();
        ShortVideoContext shortVideoContext = this.b;
        if (shortVideoContext.b.k) {
            RetakeVideoContext retakeVideoContextLJIL = shortVideoContext.LJIL();
            if (retakeVideoContextLJIL == null || (i = retakeVideoContextLJIL.c) == 0) {
                return this.b.LJI().size();
            }
            return i;
        }
        return size;
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        if (effect != null && C699860RQn.LJIILJJIL(effect.getSdkExtra(), "is_db_inheritance_effect")) {
            return true;
        }
        return false;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        if (effect != null && C699860RQn.LJIILJJIL(effect.getSdkExtra(), "is_db_inheritance_effect")) {
            Effect effect2 = session.LIZ;
            this.g = effect2;
            LinkedHashMap linkedHashMap = (LinkedHashMap) k;
            String str = (String) linkedHashMap.get(effect2.getEffectId());
            if ((str != null || (str = (String) linkedHashMap.get(session.LIZ.getOriginal_effect_id())) != null) && C2268221DjV.LIZ().LIZ().getFileProvider().getFile(str).exists()) {
                VEUtils.setGlobalAllowedPaths(new String[]{str});
                IEffectController effectController = this.c.l0().getEffectController();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(session.LIZ.getUnzipPath());
                sb.append("_ReadEffectUGC");
                effectController.setRenderCacheString(StringBuilderCache.release(sb), str);
                C970540bFp c970540bFp = C970540bFp.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("user sticker send read path to effect, effectId = ");
                sb2.append(session.LIZ.getEffectId());
                sb2.append(", path = ");
                sb2.append(str);
                C1G59.LIZJ(c970540bFp, StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        Object objCreateFailure;
        if (i != 41 || i2 != 41 || str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (TextUtils.equals("UidForAvatar", jSONObject.optString("interface"))) {
                BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.h.getValue(), null, null, new EffectUGCDataHandler$handleAvatarRequest$1(jSONObject, this, i3, null), 3, null);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ha.eff18", "omerec3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1G59.LJII(C970540bFp.LIZIZ, "EffectUGCDataHandler", "onMessageReceived::interfaceName=" + this + ", json=" + str + ", msg=" + thM1869exceptionOrNullimpl.getMessage());
        }
    }

    public EffectUGCDataHandler(ShortVideoContext shortVideoContext, InterfaceC687550QrG cameraApi, InterfaceC692890Qzs recordControlApi, LifecycleOwner lifecycleOwner, Function0<EffectUGCDownloader> effectUGCDownloaderFun) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(effectUGCDownloaderFun, "effectUGCDownloaderFun");
        this.b = shortVideoContext;
        this.c = cameraApi;
        this.d = recordControlApi;
        this.e = lifecycleOwner;
        this.f = effectUGCDownloaderFun;
        recordControlApi.XG().observe(lifecycleOwner, new AObjectS283S0100000_12(this, 16));
        recordControlApi.DK().observe(lifecycleOwner, new AObjectS283S0100000_12(this, 17));
        l.observe(lifecycleOwner, new C512450JwW(new ALambdaS896S0100000_12(this, 920)));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(607));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 323));
    }
}
