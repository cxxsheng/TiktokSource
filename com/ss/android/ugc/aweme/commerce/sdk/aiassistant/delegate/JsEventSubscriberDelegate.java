package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate;

import X.AbstractC2301711EwQ;
import X.AbstractC2325061Fsz;
import X.C1B7M;
import X.C20665315my;
import X.C2301721EwR;
import X.C2324031FrK;
import X.C2324241Frf;
import X.C2324421Frx;
import X.C2324781FsX;
import X.C2324911Fsk;
import X.C2324921Fsl;
import X.C2325081Ft1;
import X.C550160Lb9;
import X.InterfaceC2324981Fsr;
import X.InterfaceC2325011Fsu;
import X.InterfaceC2325041Fsx;
import X.InterfaceC2325401FtX;
import android.content.Context;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS130S1200000_50;
import kotlin.jvm.internal.ALambdaS49S2200000_50;
import kotlin.jvm.internal.ALambdaS99S1000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class JsEventSubscriberDelegate implements JsEventSubscriber {
    public final Context a;
    public final InterfaceC2324981Fsr b;
    public final ShoppingGuideViewModel c;
    public final InterfaceC2325041Fsx d;
    public final InterfaceC2325401FtX e;
    public final InterfaceC2325011Fsu f;
    public final ECEventHistoryMap g;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, java.lang.String] */
    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
        String strOptStringOrNull;
        Map<String, Object> map;
        String strOptStringOrNull2;
        XReadableMap xReadableMapOptMap;
        String strOptStringOrNull3;
        String strOptStringOrNull4;
        String strOptStringOrNull5;
        String strOptStringOrNull6;
        String strOptStringOrNull7;
        String strOptStringOrNull8;
        String strOptStringOrNull9;
        String strOptStringOrNull10;
        String strOptStringOrNull11;
        String strOptStringOrNull12;
        XReadableMap xReadableMapOptMap2;
        XReadableMap params;
        XReadableMap xReadableMapOptMap3;
        String strOptStringOrNull13;
        Map<String, Object> mapEmptyMap;
        boolean z;
        String strOptStringOrNull14;
        String strOptStringOrNull15;
        String strOptStringOrNull16;
        Object objLIZJ;
        AbstractC2325061Fsz abstractC2325061Fsz;
        C2324911Fsk c2324911Fsk;
        C2301721EwR c2301721EwR;
        String string;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String strOptStringOrNull17 = null;
        t = 0;
        T t2 = 0;
        String strOptStringOrNull18 = null;
        String strOptStringOrNull19 = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("event_name: ");
            sb.append(jsEvent.getEventName());
            sb.append(" event_params: ");
            XReadableMap params2 = jsEvent.getParams();
            if (params2 != null) {
                string = params2.toString();
            } else {
                string = null;
            }
            sb.append(string);
            C2324781FsX.LIZ("onReceiveJsEvent", StringBuilderCache.release(sb));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.aia.del.jse4", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String eventName = jsEvent.getEventName();
        String str = "";
        int iOptInt = 0;
        boolean z2 = false;
        int iOptInt2 = 1;
        switch (eventName.hashCode()) {
            case -2054718840:
                if (eventName.equals("ecom_llm_shopping_guide_send_event_unique")) {
                    XReadableMap params3 = jsEvent.getParams();
                    if (params3 != null) {
                        strOptStringOrNull = XCollectionsKt.optStringOrNull(params3, "event_name", "");
                    } else {
                        strOptStringOrNull = null;
                    }
                    XReadableMap params4 = jsEvent.getParams();
                    if (params4 != null && (xReadableMapOptMap = XCollectionsKt.optMap(params4, "event_params", null)) != null) {
                        map = xReadableMapOptMap.toMap();
                    } else {
                        map = null;
                    }
                    XReadableMap params5 = jsEvent.getParams();
                    if (params5 != null) {
                        strOptStringOrNull17 = XCollectionsKt.optStringOrNull(params5, "btm", "");
                    }
                    XReadableMap params6 = jsEvent.getParams();
                    if (params6 != null && (strOptStringOrNull2 = XCollectionsKt.optStringOrNull(params6, "unique_id", "")) != null) {
                        str = strOptStringOrNull2;
                    }
                    if (strOptStringOrNull != null && strOptStringOrNull.length() != 0) {
                        String str2 = strOptStringOrNull;
                        this.g.doActionIfNotContains(str2, str, new ALambdaS49S2200000_50(str2, (String) map, (Map<String, ? extends Object>) this, (JsEventSubscriberDelegate) strOptStringOrNull17, (String) 0));
                        break;
                    }
                }
                break;
            case -992437523:
                if (eventName.equals("ecom_llm_shopping_guide_feedback_submit")) {
                    XReadableMap params7 = jsEvent.getParams();
                    if (params7 != null) {
                        strOptStringOrNull3 = XCollectionsKt.optStringOrNull(params7, "message_id", "");
                    } else {
                        strOptStringOrNull3 = null;
                    }
                    XReadableMap params8 = jsEvent.getParams();
                    if (params8 != null) {
                        strOptStringOrNull4 = XCollectionsKt.optStringOrNull(params8, "msg_id", "");
                    } else {
                        strOptStringOrNull4 = null;
                    }
                    XReadableMap params9 = jsEvent.getParams();
                    if (params9 != null) {
                        iOptInt = XCollectionsKt.optInt(params9, "feed_back_status", 0);
                    }
                    XReadableMap params10 = jsEvent.getParams();
                    if (params10 != null) {
                        strOptStringOrNull5 = XCollectionsKt.optStringOrNull(params10, "conversation_id", "");
                    } else {
                        strOptStringOrNull5 = null;
                    }
                    XReadableMap params11 = jsEvent.getParams();
                    if (params11 != null) {
                        strOptStringOrNull6 = XCollectionsKt.optStringOrNull(params11, "session_id", "");
                    } else {
                        strOptStringOrNull6 = null;
                    }
                    XReadableMap params12 = jsEvent.getParams();
                    if (params12 != null) {
                        strOptStringOrNull7 = XCollectionsKt.optStringOrNull(params12, "feed_back_title", "");
                    } else {
                        strOptStringOrNull7 = null;
                    }
                    XReadableMap params13 = jsEvent.getParams();
                    if (params13 != null) {
                        strOptStringOrNull8 = XCollectionsKt.optStringOrNull(params13, "feed_back_content", "");
                    } else {
                        strOptStringOrNull8 = null;
                    }
                    XReadableMap params14 = jsEvent.getParams();
                    if (params14 != null) {
                        strOptStringOrNull9 = XCollectionsKt.optStringOrNull(params14, "msg_query_id", "");
                    } else {
                        strOptStringOrNull9 = null;
                    }
                    XReadableMap params15 = jsEvent.getParams();
                    if (params15 != null) {
                        strOptStringOrNull10 = XCollectionsKt.optStringOrNull(params15, "msg_query", "");
                    } else {
                        strOptStringOrNull10 = null;
                    }
                    XReadableMap params16 = jsEvent.getParams();
                    if (params16 != null) {
                        iOptInt2 = XCollectionsKt.optInt(params16, "scene_type", 1);
                    }
                    XReadableMap params17 = jsEvent.getParams();
                    if (params17 != null) {
                        strOptStringOrNull11 = XCollectionsKt.optStringOrNull(params17, "enter_from", "");
                    } else {
                        strOptStringOrNull11 = null;
                    }
                    XReadableMap params18 = jsEvent.getParams();
                    if (params18 != null && (xReadableMapOptMap2 = XCollectionsKt.optMap(params18, "ext", null)) != null) {
                        strOptStringOrNull12 = XCollectionsKt.optStringOrNull(xReadableMapOptMap2, "previous_page", "");
                        strOptStringOrNull19 = XCollectionsKt.optStringOrNull(xReadableMapOptMap2, "enter_bot_method", "");
                    } else {
                        strOptStringOrNull12 = null;
                    }
                    this.b.LLLLJI(iOptInt, iOptInt2, strOptStringOrNull3, strOptStringOrNull4, strOptStringOrNull5, strOptStringOrNull6, strOptStringOrNull7, strOptStringOrNull8, strOptStringOrNull9, strOptStringOrNull10, strOptStringOrNull11, strOptStringOrNull12, strOptStringOrNull19);
                    break;
                }
                break;
            case -402534506:
                if (eventName.equals("ecom_llm_shopping_guide_send_query") && (params = jsEvent.getParams()) != null && (xReadableMapOptMap3 = XCollectionsKt.optMap(params, "params", null)) != null && (strOptStringOrNull13 = XCollectionsKt.optStringOrNull(xReadableMapOptMap3, "query", "")) != null) {
                    XReadableMap xReadableMapOptMap4 = XCollectionsKt.optMap(xReadableMapOptMap3, "biz_extra", null);
                    if (xReadableMapOptMap4 == null || (mapEmptyMap = xReadableMapOptMap4.toMap()) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    String strOptStringOrNull20 = XCollectionsKt.optStringOrNull(xReadableMapOptMap3, "query_type", "");
                    int iOptInt3 = XCollectionsKt.optInt(xReadableMapOptMap3, "interrupt", 0);
                    ShoppingGuideViewModel shoppingGuideViewModel = this.c;
                    if (iOptInt3 == 1) {
                        z2 = true;
                    }
                    C1B7M.LIZJ(shoppingGuideViewModel, new C2325081Ft1(strOptStringOrNull13, strOptStringOrNull20, mapEmptyMap, z2));
                    break;
                }
                break;
            case 117290912:
                if (eventName.equals("ecom_llm_shopping_guide_clear_event_map")) {
                    XReadableMap params19 = jsEvent.getParams();
                    if (params19 != null) {
                        strOptStringOrNull18 = XCollectionsKt.optStringOrNull(params19, "event_name", "");
                    }
                    XReadableMap params20 = jsEvent.getParams();
                    if (params20 != null && (strOptStringOrNull14 = XCollectionsKt.optStringOrNull(params20, "uniqueId", "")) != null) {
                        str = strOptStringOrNull14;
                    }
                    XReadableMap params21 = jsEvent.getParams();
                    if (params21 != null && XCollectionsKt.optInt(params21, "clear_all", 0) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (strOptStringOrNull18 != null && strOptStringOrNull18.length() != 0) {
                        if (z) {
                            this.g.clearKey(CollectionsKt__CollectionsJVMKt.listOf(strOptStringOrNull18));
                            break;
                        } else {
                            this.g.remove(strOptStringOrNull18, str);
                            break;
                        }
                    }
                }
                break;
            case 411681607:
                if (eventName.equals("ecom_llm_shopping_guide_add_cart_success")) {
                    XReadableMap params22 = jsEvent.getParams();
                    int iOptInt4 = -1;
                    if (params22 != null) {
                        iOptInt4 = XCollectionsKt.optInt(params22, "cart_num", -1);
                    }
                    ShoppingGuideViewModel shoppingGuideViewModel2 = this.c;
                    if (iOptInt4 >= 0) {
                        shoppingGuideViewModel2.h.postValue(Integer.valueOf(iOptInt4));
                        break;
                    } else {
                        shoppingGuideViewModel2.getClass();
                        break;
                    }
                }
                break;
            case 624944648:
                if (eventName.equals("ecom_llm_shopping_guide_update_card_data")) {
                    XReadableMap params23 = jsEvent.getParams();
                    if (params23 != null) {
                        strOptStringOrNull15 = XCollectionsKt.optStringOrNull(params23, "card_id", "");
                    } else {
                        strOptStringOrNull15 = null;
                    }
                    String strLIZ = C550160Lb9.LIZ(strOptStringOrNull15);
                    if (strLIZ != null) {
                        XReadableMap params24 = jsEvent.getParams();
                        if (params24 != null) {
                            strOptStringOrNull16 = XCollectionsKt.optStringOrNull(params24, "card_data", "");
                        } else {
                            strOptStringOrNull16 = null;
                        }
                        String strLIZ2 = C550160Lb9.LIZ(strOptStringOrNull16);
                        if (strLIZ2 != null && (objLIZJ = C20665315my.LIZJ(strLIZ2)) != null) {
                            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) this.e.LIZLLL(new ALambdaS99S1000000_50(strLIZ, 7)));
                            if ((objFirstOrNull instanceof AbstractC2325061Fsz) && (abstractC2325061Fsz = (AbstractC2325061Fsz) objFirstOrNull) != null) {
                                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                if (abstractC2325061Fsz instanceof C2324241Frf) {
                                    C2324241Frf c2324241Frf = (C2324241Frf) abstractC2325061Fsz;
                                    objectRef.element = c2324241Frf.LJFF;
                                    AbstractC2301711EwQ abstractC2301711EwQ = c2324241Frf.LJII;
                                    if ((abstractC2301711EwQ instanceof C2301721EwR) && (c2301721EwR = (C2301721EwR) abstractC2301711EwQ) != null) {
                                        TemplateData templateData = c2301721EwR.LJIIIIZZ.getTemplateData();
                                        if (templateData != null) {
                                            templateData.put("card_data", objLIZJ);
                                        }
                                    }
                                } else if (abstractC2325061Fsz instanceof C2301721EwR) {
                                    C2301721EwR c2301721EwR2 = (C2301721EwR) abstractC2325061Fsz;
                                    C2324921Fsl c2324921Fsl = c2301721EwR2.LJFF;
                                    if (c2324921Fsl != null && (c2324911Fsk = c2324921Fsl.LIZ) != null) {
                                        t2 = c2324911Fsk.LIZIZ;
                                    }
                                    objectRef.element = t2;
                                    TemplateData templateData2 = c2301721EwR2.LJIIIIZZ.getTemplateData();
                                    if (templateData2 != null) {
                                        templateData2.put("card_data", objLIZJ);
                                    }
                                }
                                if (objectRef.element != 0) {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("card_id", strLIZ);
                                    jSONObject.put("card_data", strLIZ2);
                                    EventCenter.enqueueEvent(new Event("ecom_llm_shopping_guide_update_card_data_success", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                                    XReadableMap params25 = jsEvent.getParams();
                                    if (params25 == null || XCollectionsKt.optInt(params25, "save_db", 1) == 1) {
                                        this.d.LIZLLL(abstractC2325061Fsz.LIZ(), new ALambdaS130S1200000_50(strLIZ2, (String) this, (JsEventSubscriberDelegate) objectRef, (Ref.ObjectRef<String>) 3));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 1700962558:
                if (eventName.equals("ecom_llm_shopping_guide_close_top_float_view")) {
                    this.f.remove();
                    break;
                }
                break;
        }
    }

    public JsEventSubscriberDelegate(Context context, FeedbackDelegate feedbackHandler, ShoppingGuideViewModel viewModel, HistoryMsgAIMiddleware historyOperator, C2324421Frx listOperator, C2324031FrK topFlowDelegate) {
        Intrinsics.checkNotNullParameter(feedbackHandler, "feedbackHandler");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(historyOperator, "historyOperator");
        Intrinsics.checkNotNullParameter(listOperator, "listOperator");
        Intrinsics.checkNotNullParameter(topFlowDelegate, "topFlowDelegate");
        this.a = context;
        this.b = feedbackHandler;
        this.c = viewModel;
        this.d = historyOperator;
        this.e = listOperator;
        this.f = topFlowDelegate;
        this.g = new ECEventHistoryMap();
    }
}
