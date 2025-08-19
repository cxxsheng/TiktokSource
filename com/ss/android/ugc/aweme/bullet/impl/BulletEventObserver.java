package com.ss.android.ugc.aweme.bullet.impl;

import X.C1027220cjF;
import X.C1027860ckH;
import X.C1225040hsJ;
import X.C470460IQf;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class BulletEventObserver implements ByteXGenericLifecycleObserver {
    public final Activity activity;
    public final ContextProviderFactory contextProviderFactory;
    public boolean isResume;
    public long startTime;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final ContextProviderFactory getContextProviderFactory() {
        return this.contextProviderFactory;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        EventBus.getDefault().unregister(this);
    }

    private final IBulletContainer getKitContainerApi() {
        ContextProviderFactory contextProviderFactory = this.contextProviderFactory;
        if (contextProviderFactory != null) {
            return (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class);
        }
        return null;
    }

    private final String getReactId() {
        String sessionId;
        IBulletContainer kitContainerApi = getKitContainerApi();
        if (kitContainerApi == null || (sessionId = kitContainerApi.getSessionId()) == null) {
            return "";
        }
        return sessionId;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        EventBus.getDefault().register(this);
        this.startTime = System.currentTimeMillis();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        KitType kitType;
        IKitViewService kitView;
        this.isResume = false;
        IBulletContainer kitContainerApi = getKitContainerApi();
        if (kitContainerApi != null && (kitView = kitContainerApi.getKitView()) != null) {
            kitType = kitView.getKitType();
        } else {
            kitType = null;
        }
        if (kitType == KitType.WEB) {
            if (checkNeedKeepEvent()) {
                sendEvent("viewDisappeared", null);
            }
            sendEvent("invisible", null);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        KitType kitType;
        IKitViewService kitView;
        this.isResume = true;
        IBulletContainer kitContainerApi = getKitContainerApi();
        if (kitContainerApi != null && (kitView = kitContainerApi.getKitView()) != null) {
            kitType = kitView.getKitType();
        } else {
            kitType = null;
        }
        if (kitType == KitType.WEB && checkNeedKeepEvent()) {
            sendEvent("viewAppeared", null);
        }
    }

    private final boolean checkNeedKeepEvent() {
        List<String> arrayList;
        Uri currentUri;
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService == null || (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) == null || (arrayList = bulletSettingsProvideBulletSettings.getKeepWebViewEvent()) == null) {
            arrayList = new ArrayList<>();
        }
        for (String str : arrayList) {
            IBulletContainer kitContainerApi = getKitContainerApi();
            if (kitContainerApi != null) {
                currentUri = kitContainerApi.getCurrentUri();
            } else {
                currentUri = null;
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(currentUri), (CharSequence) str, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    @Subscribe
    public final void onEvent(C470460IQf c470460IQf) {
        String str;
        Activity activity;
        if (c470460IQf != null && (str = c470460IQf.LIZ) != null && str.length() != 0 && StringsKt__StringsJVMKt.equals(c470460IQf.LIZ, getReactId(), true) && 1 != 0 && (activity = this.activity) != null && (!activity.isFinishing())) {
            activity.finish();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadcastEvent(C1225040hsJ event) {
        String strOptString;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletEventObserver onJsBroadcastEvent event:");
        JSONObject jSONObject2 = event.LIZIZ;
        String strOptString2 = null;
        if (jSONObject2 != null) {
            strOptString = jSONObject2.optString("eventName");
        } else {
            strOptString = null;
        }
        sb.append(strOptString);
        StringBuilderCache.release(sb);
        if (this.isResume) {
            JSONObject jSONObject3 = event.LIZIZ;
            if (jSONObject3 != null) {
                strOptString2 = jSONObject3.optString("eventName");
            }
            if (TextUtils.equals("goods_rn_page_monitor", strOptString2)) {
                try {
                    JSONObject jSONObject4 = event.LIZIZ;
                    if (jSONObject4 != null && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject4, "data")) != null) {
                        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                        C1027860ckH c1027860ckH = new C1027860ckH();
                        c1027860ckH.LJIJJ = Long.valueOf(Long.valueOf(jSONObject.optString("interact_render_ts")).longValue() - this.startTime);
                        c1027860ckH.LJIL = jSONObject.optString("page_id");
                        c1027860ckH.LJIJI = Long.valueOf(Long.valueOf(jSONObject.optString("ender_render_ts")).longValue() - this.startTime);
                        c1027860ckH.LJIJJLI = jSONObject.optString("session_id");
                        iCommerceServiceLIZIZ.logCommerceEvents("commerce_page_render_time", c1027860ckH);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.im.bul40", "ojsbro1e", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public BulletEventObserver(ContextProviderFactory contextProviderFactory, Activity activity) {
        this.contextProviderFactory = contextProviderFactory;
        this.activity = activity;
    }

    private final void sendEvent(String str, JSONObject jSONObject) {
        IBulletContainer kitContainerApi = getKitContainerApi();
        if (kitContainerApi != null) {
            kitContainerApi.onEvent(new IEvent(str, jSONObject) { // from class: com.ss.android.ugc.aweme.bullet.impl.BulletEventObserver.sendEvent.1
                public final String name;
                public final JSONObject params;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public String getName() {
                    return this.name;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public JSONObject getParams() {
                    return this.params;
                }

                {
                    this.name = str;
                    this.params = jSONObject;
                }
            });
        }
    }
}
