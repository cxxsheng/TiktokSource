package com.ss.android.ugc.campaign.coin.sidebar;

import X.C849520XEd;
import Y.AObjectS127S0300000_23;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.caption.DailyRedOpeningCaption;
import com.ss.android.ugc.campaign.coin.sidebar.DefaultRedOpeningEntranceComponent;
import com.ss.android.ugc.campaign.coin.sidebar.EnterFrom;
import com.ss.android.ugc.campaign.coin.sidebar.EnterTo;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class DefaultRedOpeningEntranceComponent extends BaseSideBarEntranceComponent {
    public volatile JSONObject f;
    public final AtomicBoolean g;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final boolean LJFF() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIZILJ(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final boolean LIZIZ() {
        return AccountProxyService.userService().isLogin();
    }

    public void LJJ() {
        CampaignLogger.INSTANCE.i("DefaultRedOpeningEnterComponent", "registerJsEventListener");
        EventCenter.registerJsEventSubscriber("dailycashBack", new JsEventSubscriber() { // from class: X.0bVB
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                this.a.getClass();
                DefaultRedOpeningEntranceComponent.LJIJJ(jsEvent);
                this.a.g.compareAndSet(false, true);
                this.a.f.put("js_params", jsEvent.getParams());
                this.a.f.put("event_time", C1153700g1F.LIZ());
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public void LJIILJJIL() {
        CampaignLogger.INSTANCE.i("DefaultRedOpeningEnterComponent", "onCreate");
        String str = this.a.LIZIZ;
        DailyRedOpeningCaption dailyRedOpeningCaption = DailyRedOpeningCaption.LIZ;
        EnterFrom enterFrom = EnterFrom.MASTER;
        EnterTo enterTo = EnterTo.DAILY;
        dailyRedOpeningCaption.getClass();
        DailyRedOpeningCaption.LIZJ(enterFrom, enterTo, str, DailyRedOpeningCaption.LIZIZ(str, enterFrom), null);
        LJIJJLI();
        LJJ();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0bNR] */
    public void LJIJJLI() {
        CampaignLogger.INSTANCE.i("DefaultRedOpeningEnterComponent", "registerFeedSceneListener");
        final String str = this.a.LIZIZ;
        final ?? r3 = new Runnable() { // from class: X.0bNR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DailyRedOpeningCaption dailyRedOpeningCaption = DailyRedOpeningCaption.LIZ;
                EnterFrom enterFrom = EnterFrom.APPRENTICE;
                EnterTo enterTo = EnterTo.DAILY;
                String str2 = str;
                dailyRedOpeningCaption.getClass();
                DailyRedOpeningCaption.LIZJ(enterFrom, enterTo, str2, DailyRedOpeningCaption.LIZIZ(str2, enterFrom), this.f);
                this.f = new JSONObject();
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DefaultRedOpeningEntranceComponent_registerFeedSceneListener_handler");
        final TransmitHandler transmitHandler2 = transmitHandler;
        MainThreadExecutor.INSTANCE.execute(new Runnable() { // from class: X.0cfb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1039703vE.LIZ.getClass();
                Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
                if (obj == null) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("inject not found: ");
                    sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
                }
                if (!(obj instanceof InterfaceC1102640egt)) {
                    obj = null;
                }
                InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
                if (interfaceC1103330ei0 != null) {
                    interfaceC1103330ei0.LJIIL(ProcessLifecycleOwner.Companion.get(), new AObjectS127S0300000_23(this.a, transmitHandler2, r3, 1));
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultRedOpeningEntranceComponent(C849520XEd context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new JSONObject();
        this.g = new AtomicBoolean(false);
    }

    public static void LJIJJ(Js2NativeEvent jsEvent) {
        Map<String, Object> map;
        Set<Map.Entry<String, Object>> setEntrySet;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        try {
            XReadableMap params = jsEvent.getParams();
            String strJoinToString$default = null;
            if (params != null && (map = params.toMap()) != null && (setEntrySet = map.entrySet()) != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(setEntrySet, ", ", "{", "}", 0, null, (DefaultRedOpeningEntranceComponent$printParams$result$1) new Function1<Map.Entry<? extends String, ? extends Object>, CharSequence>() { // from class: com.ss.android.ugc.campaign.coin.sidebar.DefaultRedOpeningEntranceComponent$printParams$result$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<? extends String, ? extends Object> entry) {
                        Map.Entry<? extends String, ? extends Object> entry2 = entry;
                        Intrinsics.checkNotNullParameter(entry2, "<destruct>");
                        String key = entry2.getKey();
                        Object value = entry2.getValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(key);
                        sb.append(" -> ");
                        sb.append(value);
                        return StringBuilderCache.release(sb);
                    }
                }, 24, null);
            }
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data: ");
            sb.append(strJoinToString$default);
            campaignLogger.i("DefaultRedOpeningEnterComponent", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.si.def50", "pri3p", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("printParams: ");
            sb2.append(e.getMessage());
            campaignLogger2.e("DefaultRedOpeningEnterComponent", StringBuilderCache.release(sb2));
        }
    }
}
