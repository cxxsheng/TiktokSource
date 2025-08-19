package com.ss.android.ugc.aweme.commerce.sdk.assistant.event;

import X.C1FS1;
import X.C2324781FsX;
import X.C2325001Fst;
import X.C2325021Fsv;
import X.InterfaceC2325031Fsw;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public abstract class BaseEvent {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public final Lazy LIZJ;

    public abstract void LIZIZ();

    public BaseEvent(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(133));
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            try {
                ((JSONObject) this.LIZJ.getValue()).put(key, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.ev.BaseEvent", "appar", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }

    public final void LIZJ(ShoppingGuideViewModel shoppingGuideViewModel, String str, String str2) {
        C2325001Fst c2325001FstLIZIZ;
        Boolean bool;
        C2325001Fst c2325001FstLIZIZ2;
        String str3;
        C2325001Fst c2325001FstLIZIZ3;
        String str4;
        C2325001Fst c2325001FstLIZIZ4;
        String str5;
        String strLIZJ = C2325021Fsv.LIZJ(shoppingGuideViewModel);
        if (strLIZJ != null) {
            this.LIZIZ.put("enter_from", strLIZJ);
        }
        String strLIZIZ = C2325021Fsv.LIZIZ(shoppingGuideViewModel);
        if (strLIZIZ != null) {
            this.LIZIZ.put("enter_bot_method", strLIZIZ);
        }
        this.LIZIZ.put("page_name", C2325021Fsv.LJ(shoppingGuideViewModel));
        InterfaceC2325031Fsw interfaceC2325031FswLIZ = C2325021Fsv.LIZ(shoppingGuideViewModel);
        if (interfaceC2325031FswLIZ != null && (c2325001FstLIZIZ4 = interfaceC2325031FswLIZ.LIZIZ()) != null && (str5 = c2325001FstLIZIZ4.LJI) != null) {
            this.LIZIZ.put("agent_name", str5);
        }
        String strLJFF = C2325021Fsv.LJFF(shoppingGuideViewModel);
        if (strLJFF != null) {
            this.LIZIZ.put("previous_page", strLJFF);
        }
        InterfaceC2325031Fsw interfaceC2325031FswLIZ2 = C2325021Fsv.LIZ(shoppingGuideViewModel);
        if (interfaceC2325031FswLIZ2 != null && (c2325001FstLIZIZ3 = interfaceC2325031FswLIZ2.LIZIZ()) != null && (str4 = c2325001FstLIZIZ3.LJIIIIZZ) != null) {
            this.LIZIZ.put("guide_ui_type", str4);
        }
        InterfaceC2325031Fsw interfaceC2325031FswLIZ3 = C2325021Fsv.LIZ(shoppingGuideViewModel);
        if (interfaceC2325031FswLIZ3 != null && (c2325001FstLIZIZ2 = interfaceC2325031FswLIZ3.LIZIZ()) != null && (str3 = c2325001FstLIZIZ2.LJIIIZ) != null) {
            this.LIZIZ.put("income_query_text", str3);
        }
        InterfaceC2325031Fsw interfaceC2325031FswLIZ4 = C2325021Fsv.LIZ(shoppingGuideViewModel);
        if (interfaceC2325031FswLIZ4 != null && (c2325001FstLIZIZ = interfaceC2325031FswLIZ4.LIZIZ()) != null && (bool = c2325001FstLIZIZ.LJII) != null) {
            this.LIZIZ.put("is_on_mixed_mode", Integer.valueOf(Intrinsics.areEqual(Boolean.valueOf(bool.booleanValue()), Boolean.TRUE) ? 1 : 0));
        }
        if (str2 != null && str2.length() != 0 && str != null && str.length() != 0) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(str);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(str2, pageFinderVia);
            if (mapCreateReportParams != null) {
                for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (key != null && value != null) {
                        this.LIZIZ.put(key, value);
                    }
                }
            }
        }
        C1FS1.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EventMachine$postEvent$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                BaseEvent baseEvent = this.$event;
                baseEvent.LIZ("commerce_data", "data_type");
                baseEvent.LIZ("TEMAI", "EVENT_ORIGIN_FEATURE");
                baseEvent.LIZIZ();
                for (Map.Entry entry2 : ((LinkedHashMap) baseEvent.LIZIZ).entrySet()) {
                    baseEvent.LIZ(entry2.getValue(), (String) entry2.getKey());
                }
                JSONObject jSONObject = (JSONObject) baseEvent.LIZJ.getValue();
                C2324781FsX.LIZ("EventMachine", "event: " + this.$event.LIZ + " parmas:" + jSONObject);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3(this.$event.LIZ, jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EventMachine", "com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EventMachine$postEvent$1", "invoke", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }
}
