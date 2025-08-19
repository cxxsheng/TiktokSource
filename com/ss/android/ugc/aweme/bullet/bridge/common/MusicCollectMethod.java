package com.ss.android.ugc.aweme.bullet.bridge.common;

import X.AbstractC1506330pC0;
import X.C1335550kkY;
import X.C1348240l51;
import X.C1348420l5J;
import X.RunnableC1348430l5K;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.bridge.common.MusicCollectMethod;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.musicprovider.util.RunOnThreadKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MusicCollectMethod extends AbstractC1506330pC0 {
    public static final String g = C1348240l51.class.getSimpleName();
    public final String a;
    public final C1348420l5J b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public final RunnableC1348430l5K f;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        EventBusWrapper.unregister(this.b);
        try {
            RunOnThreadKt.LIZ(new ALambdaS553S0200000_28(getContext(), this, 13));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.com.mus20", "odes", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super.release();
        EventBusWrapper.unregister(this.b);
        if (this.d) {
            if (!this.e) {
                ThreadUtils.LIZ(this.f);
            }
            Object context = getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0l5K] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0l5J] */
    public MusicCollectMethod(ContextProviderFactory contextProviderFactory) {
        boolean zHitJsbMemoryOptimization;
        IBulletService iBulletService;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "musicCollectStatusChange";
        final WeakReference weakReference = new WeakReference(this);
        this.b = new Object(weakReference) { // from class: X.0l5J
            public final WeakReference<MusicCollectMethod> LIZ;

            {
                Intrinsics.checkNotNullParameter(weakReference, "userFollowMethodRef");
                this.LIZ = weakReference;
            }

            @Subscribe
            public final void onCollectStatusChanged(C1335550kkY event) throws JSONException {
                String strRelease;
                MusicCollectMethod musicCollectMethod;
                Intrinsics.checkNotNullParameter(event, "event");
                String str = event.LIZJ;
                MusicCollectMethod musicCollectMethod2 = this.LIZ.get();
                if (musicCollectMethod2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(MusicCollectMethod.g);
                    sb.append('_');
                    sb.append(musicCollectMethod2.hashCode());
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = null;
                }
                if (!Intrinsics.areEqual(str, strRelease) && (musicCollectMethod = this.LIZ.get()) != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("music_id", event.LIZIZ.getMusicId());
                    jSONObject.put("collect_stat", event.LIZ);
                    musicCollectMethod.sendEvent("H5_musicCollectStatusChange", jSONObject);
                }
            }
        };
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iBulletService = (IBulletService) serviceManager.getService(IBulletService.class)) != null) {
            zHitJsbMemoryOptimization = iBulletService.hitJsbMemoryOptimization();
        } else {
            zHitJsbMemoryOptimization = true;
        }
        this.c = zHitJsbMemoryOptimization;
        this.e = true;
        if (!zHitJsbMemoryOptimization) {
            try {
                RunOnThreadKt.LIZ(new ALambdaS553S0200000_28(getContext(), this, 12));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.com.mus20", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        EventBusWrapper.register(this.b);
        this.f = new Runnable() { // from class: X.0l5K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleOwner lifecycleOwner;
                Lifecycle lifecycle;
                Object context = this.a.getContext();
                if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.addObserver(this.a);
                }
            }
        };
    }

    @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = 1;
        if (!this.d && this.c) {
            this.d = true;
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            Thread looperThread = null;
            if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper != null) {
                looperThread = ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
            }
            boolean zAreEqual = Intrinsics.areEqual(looperThread, ThreadMethodProxy.currentThread());
            this.e = zAreEqual;
            if (zAreEqual) {
                Object context = getContext();
                if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.addObserver(this);
                }
            } else {
                ThreadUtils.runOnUiThread(this.f);
            }
        }
        String strOptString = params.optString("music_id", "");
        int iOptInt = params.optInt("collect_stat", -1);
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() != 0 && iOptInt != -1) {
            if (iOptInt != 1) {
                i = 0;
            }
            try {
                MusicModel musicModel = new MusicModel();
                musicModel.setMusicId(strOptString);
                Music music = new Music();
                music.setMid(strOptString);
                musicModel.setMusic(music);
                C1335550kkY c1335550kkY = new C1335550kkY(i, musicModel);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(g);
                sb.append('_');
                sb.append(hashCode());
                c1335550kkY.LIZJ = StringBuilderCache.release(sb);
                EventBusWrapper.post(c1335550kkY);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.com.mus20", "nomucol1cha1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            callback.onComplete(new JSONObject());
            return;
        }
        callback.onError(-1, "param illegal");
    }
}
