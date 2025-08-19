package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.copilot;

import X.C1205460hMj;
import X.C1207240hPb;
import X.C1208400hRT;
import X.C1208520hRf;
import X.C1208630hRq;
import X.C1208670hRu;
import X.C1208910hSI;
import X.C791730Uuu;
import X.C850710XIs;
import X.InterfaceC1208760hS3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.AiCanvasSwitchComponentModule;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.copilot.AiCopilotComponentModule;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.SwitchButtonTabConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.BaseAiCardModule;
import com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentConfigModule;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiGeneralTop1CopilotRootModule extends BaseAiCardModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiGeneralTop1CopilotRootModule";
    }

    public AiGeneralTop1CopilotRootModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C1208400hRT());
        return qGroupPresenter2;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0hRs] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new BaseAiComponentConfigModule[]{new AiCopilotComponentModule(new C1208630hRq(R.layout.__res_0x7f0d0214, false, R.color.__res_0x7f0617fd), new C1208670hRu(new InterfaceC1208760hS3<C1207240hPb<C1205460hMj>, C1208910hSI>() { // from class: X.0hRK
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1208760hS3
            public final Object LIZ(Object obj) {
                String str;
                String strOptString;
                JSONArray jSONArrayOptJSONArray;
                JSONObject jSONObjectOptJSONObject;
                String strOptString2;
                String strOptString3;
                String strOptString4;
                String strOptString5;
                String strOptString6;
                String strOptString7;
                String strOptString8;
                String strOptString9;
                String strOptString10;
                AiCardClientDataHolder aiCardClientDataHolder;
                final C1207240hPb sourceModel = (C1207240hPb) obj;
                Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                C1205460hMj c1205460hMj = (C1205460hMj) sourceModel.c;
                String str2 = null;
                if (c1205460hMj != null && (aiCardClientDataHolder = c1205460hMj.LIZ) != null) {
                    str = aiCardClientDataHolder.c;
                } else {
                    str = null;
                }
                InterfaceC1209210hSm interfaceC1209210hSm = new InterfaceC1209210hSm() { // from class: X.0hRZ
                    @Override // X.InterfaceC1209210hSm
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.InterfaceC1209210hSm
                    public final C1200480hEh LIZ() {
                        AiCardClientDataHolder aiCardClientDataHolder2;
                        C1207510hQ2 c1207510hQ2;
                        C1205460hMj c1205460hMj2 = sourceModel.c;
                        if (c1205460hMj2 != null && (aiCardClientDataHolder2 = c1205460hMj2.LIZ) != null && (c1207510hQ2 = aiCardClientDataHolder2.g) != null) {
                            return c1207510hQ2.LJ;
                        }
                        return null;
                    }
                };
                InterfaceC1209220hSn interfaceC1209220hSn = new InterfaceC1209220hSn() { // from class: X.0hRL
                    @Override // X.InterfaceC1209220hSn
                    public final void LIZ() {
                        AiStatusRecordInfo aiStatusRecordInfoLJII;
                        AiCardClientDataHolder aiCardClientDataHolder2;
                        C1205590hMw c1205590hMwLIZIZ;
                        AiCardClientDataHolder aiCardClientDataHolder3;
                        C1207240hPb<C1205460hMj> c1207240hPb = sourceModel;
                        InterfaceC1208540hRh interfaceC1208540hRh = c1207240hPb.l;
                        if (interfaceC1208540hRh != null) {
                            C1205460hMj c1205460hMj2 = c1207240hPb.c;
                            AiCardRenderInfo aiCardRenderInfoLIZ = null;
                            if (c1205460hMj2 != null && (aiCardClientDataHolder3 = c1205460hMj2.LIZ) != null) {
                                aiStatusRecordInfoLJII = aiCardClientDataHolder3.LJII();
                            } else {
                                aiStatusRecordInfoLJII = null;
                            }
                            C1205460hMj c1205460hMj3 = sourceModel.c;
                            if (c1205460hMj3 != null && (aiCardClientDataHolder2 = c1205460hMj3.LIZ) != null && (c1205590hMwLIZIZ = aiCardClientDataHolder2.LIZIZ()) != null) {
                                aiCardRenderInfoLIZ = c1205590hMwLIZIZ.LIZ(sourceModel.d);
                            }
                            interfaceC1208540hRh.LIZJ(aiStatusRecordInfoLJII, aiCardRenderInfoLIZ);
                        }
                    }

                    @Override // X.InterfaceC1209220hSn
                    public final boolean LIZIZ(C1209030hSU c1209030hSU) {
                        Function1<? super View, Boolean> function1;
                        if (c1209030hSU == null || (function1 = c1209030hSU.LJ) == null || !function1.invoke(null).booleanValue()) {
                            return false;
                        }
                        return true;
                    }
                };
                if (c1205460hMj != null) {
                    str2 = c1205460hMj.LIZIZ;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                JSONObject jSONObject = sourceModel.p;
                if (jSONObject != null && (strOptString10 = jSONObject.optString("enter_from")) != null) {
                    linkedHashMap.put("enter_from", strOptString10);
                }
                JSONObject jSONObject2 = sourceModel.p;
                if (jSONObject2 != null && (strOptString9 = jSONObject2.optString("enter_method")) != null) {
                    linkedHashMap.put("enter_method", strOptString9);
                }
                JSONObject jSONObject3 = sourceModel.p;
                if (jSONObject3 != null && (strOptString8 = jSONObject3.optString("impr_id")) != null) {
                    linkedHashMap.put("impr_id", strOptString8);
                }
                JSONObject jSONObject4 = sourceModel.p;
                if (jSONObject4 != null && (strOptString7 = jSONObject4.optString("search_id")) != null) {
                    linkedHashMap.put("search_id", strOptString7);
                }
                JSONObject jSONObject5 = sourceModel.p;
                if (jSONObject5 != null && (strOptString6 = jSONObject5.optString("search_type")) != null) {
                    linkedHashMap.put("search_type", strOptString6);
                }
                JSONObject jSONObject6 = sourceModel.p;
                if (jSONObject6 != null && (strOptString5 = jSONObject6.optString("log_pb")) != null) {
                    linkedHashMap.put("log_pb", strOptString5);
                }
                JSONObject jSONObject7 = sourceModel.p;
                if (jSONObject7 != null && (strOptString4 = jSONObject7.optString("rank")) != null) {
                    linkedHashMap.put("rank", strOptString4);
                }
                JSONObject jSONObject8 = sourceModel.p;
                if (jSONObject8 != null && (strOptString3 = jSONObject8.optString("search_keyword")) != null) {
                    linkedHashMap.put("search_keyword", strOptString3);
                }
                JSONObject jSONObject9 = sourceModel.p;
                if (jSONObject9 != null && (strOptString2 = jSONObject9.optString("search_result_id")) != null) {
                    linkedHashMap.put("search_result_id", strOptString2);
                }
                JSONObject jSONObject10 = sourceModel.p;
                if (jSONObject10 != null && (jSONArrayOptJSONArray = jSONObject10.optJSONArray("sub_result")) != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                    String strOptString11 = jSONObjectOptJSONObject.optString("aladdin_rank");
                    Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
                    linkedHashMap.put("aladdin_rank", strOptString11);
                    String strOptString12 = jSONObjectOptJSONObject.optString("list_item_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
                    linkedHashMap.put("list_item_id", strOptString12);
                    String strOptString13 = jSONObjectOptJSONObject.optString("list_result_type");
                    Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
                    linkedHashMap.put("list_result_type", strOptString13);
                }
                JSONObject jSONObject11 = sourceModel.p;
                if (jSONObject11 != null && (strOptString = jSONObject11.optString("token_type")) != null) {
                    linkedHashMap.put("token_type", strOptString);
                }
                linkedHashMap.put("is_aladdin", ProfileManager.VERSION);
                C1207490hQ0.LJ(sourceModel, linkedHashMap);
                Map mapLIZ = C613702Ku.LIZ(linkedHashMap);
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(sourceModel.b);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                return new C1208910hSI(str, interfaceC1209210hSm, interfaceC1209220hSn, true, str2, mapLIZ, btmSDK.createReportParams("a1128.b91781.c32539", pageFinderVia));
            }
        }), -1), new AiCanvasSwitchComponentModule(new C791730Uuu() { // from class: X.0hRs
        }, new C1208670hRu(new InterfaceC1208760hS3<C1207240hPb<C1205460hMj>, C1208520hRf>() { // from class: X.0hRa
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v3, types: [X.0hRe] */
            @Override // X.InterfaceC1208760hS3
            public final Object LIZ(Object obj) {
                AiCardClientDataHolder aiCardClientDataHolder;
                final C1207240hPb sourceModel = (C1207240hPb) obj;
                Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                C1205460hMj c1205460hMj = (C1205460hMj) sourceModel.c;
                if (c1205460hMj != null) {
                    aiCardClientDataHolder = c1205460hMj.LIZ;
                } else {
                    aiCardClientDataHolder = null;
                }
                return new C1208520hRf(aiCardClientDataHolder, sourceModel.k, new InterfaceC1208960hSN() { // from class: X.0hRe
                    @Override // X.InterfaceC1208960hSN
                    public final String LIZ() {
                        C1205460hMj c1205460hMj2 = sourceModel.c;
                        if (c1205460hMj2 != null) {
                            return c1205460hMj2.LIZLLL;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1208960hSN
                    public final SwitchButtonTabConfig LIZIZ() {
                        C1205460hMj c1205460hMj2 = sourceModel.c;
                        if (c1205460hMj2 != null) {
                            return c1205460hMj2.LIZJ;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1208960hSN
                    public final void LIZJ(String str) {
                        C1205460hMj c1205460hMj2 = sourceModel.c;
                        if (c1205460hMj2 != null) {
                            c1205460hMj2.LIZLLL = str;
                        }
                    }

                    @Override // X.InterfaceC1208960hSN
                    public final void LIZLLL(SwitchButtonTabConfig switchButtonTabConfig) {
                        C1205460hMj c1205460hMj2 = sourceModel.c;
                        if (c1205460hMj2 != null) {
                            c1205460hMj2.LIZJ = switchButtonTabConfig;
                        }
                    }
                });
            }
        }))});
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f0e, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-1, -2));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setPadding(C850710XIs.LIZJ(16), 0, C850710XIs.LIZJ(16), 0);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
