package com.ss.android.ugc.aweme.sec.captcha;

import X.C0HRB;
import X.C0WBQ;
import X.C0WBR;
import X.C0WCB;
import X.C0WJB;
import X.C0WMS;
import X.C0WNF;
import X.C825510WJu;
import X.C825650WKi;
import X.C825670WKk;
import X.C825750WKs;
import X.C825810WKy;
import X.C825820WKz;
import X.C826090WMa;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.livedetect.pty.TuringPTYManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class SecCaptcha implements C0WJB, ByteXGenericLifecycleObserver {
    public final Context a;
    public final C825750WKs b;
    public final C0WMS c;
    public final Lazy d;
    public final C825670WKk e;
    public WeakReference<Activity> f;
    public C825810WKy g;
    public String h;
    public String i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            release();
        }
    }

    public final BdTuringConfig LIZIZ() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BdTuringConfig) value;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void release() {
        ComponentCallbacks2 componentCallbacks2;
        WeakReference<Activity> weakReference = this.f;
        if (weakReference != null) {
            componentCallbacks2 = (Activity) weakReference.get();
        } else {
            componentCallbacks2 = null;
        }
        if (componentCallbacks2 instanceof LifecycleOwner) {
            ((LifecycleOwner) componentCallbacks2).getLifecycle().removeObserver(this);
        }
        C825670WKk c825670WKk = this.e;
        if (c825670WKk != null && c825670WKk.LIZIZ) {
            c825670WKk.LIZJ.dismissVerifyDialog();
        }
    }

    @Override // X.C0WJB
    public final void onSuccess(int i, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("popCaptcha-onSuccess, code=");
        sb.append(i);
        CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb));
        C825810WKy c825810WKy = this.g;
        if (c825810WKy != null) {
            c825810WKy.onResult(true, i);
        }
    }

    @Override // X.C0WJB
    public final void LIZ(int i, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("popCaptcha-onFail, code=");
        sb.append(i);
        CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb));
        C825810WKy c825810WKy = this.g;
        if (c825810WKy != null) {
            c825810WKy.onResult(false, i);
        }
        C825810WKy c825810WKy2 = this.g;
        if (c825810WKy2 != null) {
            c825810WKy2.onClose();
        }
    }

    public final void LIZJ(String deviceId, String iid) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(iid, "iid");
        C825750WKs c825750WKs = this.b;
        c825750WKs.getClass();
        c825750WKs.LJ = deviceId;
        C825750WKs c825750WKs2 = this.b;
        c825750WKs2.getClass();
        c825750WKs2.LIZLLL = iid;
        LIZIZ().setInstallId(this.b.LIZLLL);
        LIZIZ().setDeviceId(this.b.LJ);
    }

    public SecCaptcha(Context context, C825750WKs params, C0WMS secGetDataCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(secGetDataCallBack, "secGetDataCallBack");
        this.a = context;
        this.b = params;
        this.c = secGetDataCallBack;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 686));
        C825670WKk c825670WKk = C0WBQ.LIZ;
        final BdTuringConfig bdTuringConfigLIZIZ = LIZIZ();
        synchronized (c825670WKk) {
            if (!c825670WKk.LIZIZ) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                c825670WKk.LIZ = bdTuringConfigLIZIZ;
                C825670WKk.LIZIZ(bdTuringConfigLIZIZ);
                c825670WKk.LIZLLL();
                C0WCB c0wcb = C0WBR.LIZ;
                c0wcb.LIZJ();
                C825650WKi c825650WKi = C825650WKi.LIZ;
                C825650WKi.LIZIZ(C0HRB.LJFF());
                c825650WKi.LJIIIZ(bdTuringConfigLIZIZ.getApplicationContext(), new C0WNF() { // from class: X.0WKb
                    @Override // X.C0WNF
                    public final String getSDKVersion() {
                        return "4.0.2.cn";
                    }

                    @Override // X.C0WNF
                    public final C0HQO LIZ() {
                        return bdTuringConfigLIZIZ.getHttpClient();
                    }

                    @Override // X.C0WNF
                    public final void LIZJ() {
                        bdTuringConfigLIZIZ.getServiceInterceptor();
                    }

                    @Override // X.C0WNF
                    public final String LIZLLL() {
                        return bdTuringConfigLIZIZ.getLanguage();
                    }

                    @Override // X.C0WNF
                    public final String getAppId() {
                        return bdTuringConfigLIZIZ.getAppId();
                    }

                    @Override // X.C0WNF
                    public final String getAppName() {
                        return bdTuringConfigLIZIZ.getAppName();
                    }

                    @Override // X.C0WNF
                    public final String getAppVersion() {
                        return bdTuringConfigLIZIZ.getAppVersion();
                    }

                    @Override // X.C0WNF
                    public final String getAppVersionCode() {
                        return bdTuringConfigLIZIZ.getAppVersionCode();
                    }

                    @Override // X.C0WNF
                    public final String getChannel() {
                        return bdTuringConfigLIZIZ.getChannel();
                    }

                    @Override // X.C0WNF
                    public final String getDeviceId() {
                        return bdTuringConfigLIZIZ.getDeviceId();
                    }

                    @Override // X.C0WNF
                    public final String getInstallId() {
                        return bdTuringConfigLIZIZ.getInstallId();
                    }

                    @Override // X.C0WNF
                    public final Looper LIZIZ() {
                        return C0WBR.LIZ.LIZ.getLooper();
                    }

                    @Override // X.C0WNF
                    public final String getRegion() {
                        BdTuringConfig.RegionType regionType;
                        if (bdTuringConfigLIZIZ.getRegionType() != null) {
                            regionType = bdTuringConfigLIZIZ.getRegionType();
                        } else {
                            regionType = BdTuringConfig.RegionType.REGION_CN;
                        }
                        return regionType.getName();
                    }
                });
                C825650WKi.LIZIZ(C825820WKz.LIZ);
                c825670WKk.LJFF();
                C825510WJu.LIZ().LIZ = c825670WKk.LIZ.getTwiceVerifyDepend();
                c825670WKk.LIZIZ = true;
                EventReport.LJJJIL(System.currentTimeMillis() - jCurrentTimeMillis, bdTuringConfigLIZIZ);
                C826090WMa.LIZJ().LJI();
                final Context applicationContext = bdTuringConfigLIZIZ.getApplicationContext();
                c0wcb.LIZ(PageSessionHandleDelay.DEFAULT, new Runnable() { // from class: X.0WJc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TuringPTYManager.LIZIZ().LIZLLL(applicationContext, null, C825670WKk.class.getName());
                    }
                });
            }
        }
        this.e = c825670WKk;
        this.h = "";
        this.i = "";
    }
}
