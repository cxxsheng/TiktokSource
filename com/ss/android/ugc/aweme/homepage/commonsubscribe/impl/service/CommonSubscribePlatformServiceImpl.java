package com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.service;

import X.C0EQU;
import X.C0ERO;
import X.C0F9S;
import X.C112J;
import X.C112K;
import X.C2309421FLd;
import X.C389860FAf;
import X.C395170FUq;
import X.C395190FUs;
import X.C840820Wrt;
import Y.AObjectS104S0000000_8;
import Y.AObjectS490S0100000_8;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeDemotionConfig;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeOptimizeConfig;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.trigger.CommonSubscribePanelPopViewTrigger;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes54.dex */
public final class CommonSubscribePlatformServiceImpl implements ICommonSubscribePlatformService {
    public static volatile CommonSubscribePlatformServiceImpl LJ;
    public final Map<String, IDuxToastOperation> LIZ = new LinkedHashMap();
    public final Lazy LIZIZ = IMExtKt.LJIIIZ(AFLambdaS304S0000000_8.get$arr$(172));
    public WeakReference<FragmentActivity> LIZJ;
    public C395170FUq LIZLLL;

    public static CommonSubscribePlatformServiceImpl LJJLIIJ() {
        if (LJ == null) {
            synchronized (CommonSubscribePlatformServiceImpl.class) {
                if (LJ == null) {
                    LJ = new CommonSubscribePlatformServiceImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final void LJIIJ() {
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final void LJJIIJ() {
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final void isLocalTest() {
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final boolean LJIIZILJ() {
        return ((C0ERO) CommonSubscribeOptimizeConfig.LIZIZ.getValue()).LIZ();
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final int LJJIJLIJ() {
        return ((C0EQU) CommonSubscribeDemotionConfig.LIZIZ.getValue()).LIZJ();
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final int LJJJJL() {
        return ((C0EQU) CommonSubscribeDemotionConfig.LIZIZ.getValue()).LIZIZ();
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final Integer LJJIIJZLJL() {
        int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
        if (i > 0) {
            return Integer.valueOf(i);
        }
        return null;
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final void LJJJJ() {
        ComponentActivity componentActivity;
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) topActivity) != null) {
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, componentActivity, componentActivity), CommonSubscribePanelPopViewTrigger.LIZ);
        }
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final int LJJJJZI() {
        Lazy lazy = CommonSubscribeOptimizeConfig.LIZIZ;
        if (((C0ERO) lazy.getValue()).LIZ()) {
            return ((C0ERO) lazy.getValue()).LIZJ();
        }
        return 0;
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final void LJJLI() {
        Application application;
        Context contextLIZJ = C840820Wrt.LIZJ();
        if ((contextLIZJ instanceof Application) && (application = (Application) contextLIZJ) != null) {
            application.unregisterActivityLifecycleCallbacks(this.LIZLLL);
        }
        WeakReference<FragmentActivity> weakReference = this.LIZJ;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.LIZJ = null;
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final boolean LJIILJJIL() {
        Resources resources;
        Configuration configuration;
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && topActivity != null && (resources = topActivity.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2 && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final String LJIJI() {
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && topActivity != null) {
            PopupToast popupToastLJ = DuxToastV2.LJ(DuxToastV2.INSTANCE, topActivity, null, true, true, null, 50);
            String strValueOf = String.valueOf(popupToastLJ.hashCode());
            this.LIZ.put(strValueOf, popupToastLJ);
            return strValueOf;
        }
        return "";
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final String LJIIJJI(Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return GsonProtectorUtils.toJson(GsonUtil.getGson(), params);
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final void LJJIJIL(AObjectS104S0000000_8 aObjectS104S0000000_8) {
        FragmentActivity fragmentActivity;
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
            ((C2309421FLd) this.LIZIZ.getValue()).LIZIZ(fragmentActivity, aObjectS104S0000000_8);
        }
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final void LJJJJLI(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IDuxToastOperation iDuxToastOperationRemove = this.LIZ.remove(id);
        if (iDuxToastOperationRemove != null) {
            iDuxToastOperationRemove.dismiss();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0FUq] */
    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final void LJIIIZ(final AObjectS490S0100000_8 onChange) {
        Application application;
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && topActivity != null) {
            this.LIZJ = new WeakReference<>(topActivity);
            this.LIZLLL = new C395190FUs() { // from class: X.0FUq
                @Override // X.C395190FUs, android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    FragmentActivity fragmentActivity;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    WeakReference<FragmentActivity> weakReference = this.a.LIZJ;
                    if (weakReference != null) {
                        fragmentActivity = weakReference.get();
                    } else {
                        fragmentActivity = null;
                    }
                    if (Intrinsics.areEqual(fragmentActivity, activity) && !Intrinsics.areEqual(ActivityStack.getTopActivity(), activity)) {
                        onChange.invoke();
                    }
                }
            };
            Context contextLIZJ = C840820Wrt.LIZJ();
            if ((contextLIZJ instanceof Application) && (application = (Application) contextLIZJ) != null) {
                application.registerActivityLifecycleCallbacks(this.LIZLLL);
            }
        }
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final void LJIILIIL(C0F9S info) throws JSONException {
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(info, "info");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        Object obj = info.LIZ;
        if (obj == null) {
            obj = "";
        }
        jSONObject.put("serviceAccountId", obj);
        jSONObject.put("subscribeStatus", info.LIZIZ);
        jSONObject.put("disturbStatus", info.LIZJ);
        List<C389860FAf> list = info.LIZLLL;
        if (list != null) {
            jSONArray = new JSONArray();
            for (C389860FAf c389860FAf : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("subcategoryId", c389860FAf.LIZ);
                jSONObject2.put("subcategoryName", c389860FAf.LIZIZ);
                jSONObject2.put("channelId", c389860FAf.LIZJ);
                jSONObject2.put("subscribeStatus", c389860FAf.LIZLLL);
                jSONArray.put(jSONObject2);
            }
        } else {
            jSONArray = null;
        }
        jSONObject.put("subcategorySubscribeInfos", jSONArray);
        EventCenter.enqueueEvent(new Event("mainArch.commonSubscribeStatusDidChange", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService
    public final void LJJJJI(String str, Map<String, ? extends Object> params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", str);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : ((LinkedHashMap) params).entrySet()) {
            try {
                Result.m1866constructorimpl(jSONObject2.put((String) entry.getKey(), entry.getValue()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.com60.im.se.CommonSubscribePlatformServiceImpl", "eventNotification", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        jSONObject.put("params", jSONObject2);
        EventCenter.enqueueEvent(new Event("mainArch.commonSubscribeNotification", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }
}
