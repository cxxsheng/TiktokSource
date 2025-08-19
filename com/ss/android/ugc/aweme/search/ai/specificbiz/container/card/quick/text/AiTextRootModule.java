package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text;

import X.C1207210hPY;
import X.C1207240hPb;
import X.C1208060hQv;
import X.C1208160hR5;
import X.C1208240hRD;
import X.C1208390hRS;
import X.C1208610hRo;
import X.C1208630hRq;
import X.C1208660hRt;
import X.C1208670hRu;
import X.C1208690hRw;
import X.C1208870hSE;
import X.C1208910hSI;
import X.C1209290hSu;
import X.InterfaceC1208760hS3;
import Y.AObserverS256S0100000_26;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.card.text.model.CachedStreamContent;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.copilot.AiCopilotComponentModule;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.error.AiErrorComponentModule;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.AiOperationComponentModule;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.AiTextComponentModule;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.BaseAiCardModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.debug.AiDebugModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.AiTextCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.AiErrorUiPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.AiTextPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.android.ugc.aweme.search.module.copilot.AiCopilotMode;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiTextRootModule extends BaseAiCardModule {
    public final AiContainerScene a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiTextRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C1208240hRD());
        qGroupPresenter2.add(new C1208390hRS());
        qGroupPresenter2.add(new C1208060hQv());
        qGroupPresenter2.add(new AiTextPresenter());
        qGroupPresenter2.add(new BaseTextCardPresenter() { // from class: X.0hRM
            public final AObserverS256S0100000_26 i = new AObserverS256S0100000_26(this, 59);

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                InterfaceC1207480hPz interfaceC1207480hPz;
                MutableLiveData mutableLiveDataLJIJJLI;
                super.onUnBind();
                C1207240hPb c1207240hPb = (C1207240hPb) this.b;
                if (c1207240hPb != null && (interfaceC1207480hPz = c1207240hPb.g) != null && (mutableLiveDataLJIJJLI = interfaceC1207480hPz.LJIJJLI()) != null) {
                    mutableLiveDataLJIJJLI.removeObserver(this.i);
                }
            }

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter, X.C882050YcC
            public final /* bridge */ /* synthetic */ void T(C1207240hPb<C1207210hPY> c1207240hPb) {
                T(c1207240hPb);
            }

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter
            /* renamed from: W */
            public final void T(C1207240hPb<C1207210hPY> model) {
                InterfaceC1207480hPz interfaceC1207480hPz;
                MutableLiveData mutableLiveDataLJIJJLI;
                Intrinsics.checkNotNullParameter(model, "model");
                super.T(model);
                Fragment fragment = model.b;
                if (fragment != null && (interfaceC1207480hPz = model.g) != null && (mutableLiveDataLJIJJLI = interfaceC1207480hPz.LJIJJLI()) != null) {
                    mutableLiveDataLJIJJLI.observe(fragment, this.i);
                }
            }
        });
        qGroupPresenter2.add(new BaseTextCardPresenter() { // from class: X.0hR4
            public final boolean Z() {
                C1207240hPb c1207240hPb;
                FeedStructModel feedStructModel;
                Integer numLJI;
                QModel qModel = this.b;
                if ((qModel instanceof C1207240hPb) && (c1207240hPb = (C1207240hPb) qModel) != null && (feedStructModel = c1207240hPb.d) != null && (numLJI = AnswerUtilsKt.LJI(feedStructModel)) != null && numLJI.intValue() != 0) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void a0() throws android.content.res.Resources.NotFoundException {
                /*
                    r4 = this;
                    boolean r0 = r4.Z()
                    r2 = 0
                    if (r0 == 0) goto L14
                    X.0hRE r0 = r4.V()
                    r3 = 1
                    if (r0 == 0) goto L26
                    boolean r0 = r0.Zk1()
                    if (r0 != r3) goto L26
                L14:
                    android.view.View r0 = r4.getView()
                    int r0 = r0.getMinimumHeight()
                    if (r0 == 0) goto L25
                    android.view.View r0 = r4.getView()
                    r0.setMinimumHeight(r2)
                L25:
                    return
                L26:
                    com.ss.android.ugc.aweme.kiwi.model.QModel r0 = r4.b
                    X.0hPb r0 = (X.C1207240hPb) r0
                    if (r0 == 0) goto L44
                    X.0Yzf r0 = r0.e
                    if (r0 == 0) goto L44
                    com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene r0 = r0.LIZIZ
                    if (r0 == 0) goto L44
                    int[] r1 = X.C1207580hQ9.LIZ
                    int r0 = r0.ordinal()
                    r1 = r1[r0]
                    if (r1 == r3) goto L65
                    r0 = 2
                    if (r1 == r0) goto L65
                    r0 = 3
                    if (r1 == r0) goto L53
                L44:
                    android.view.View r0 = r4.getView()
                    android.content.res.Resources r1 = r0.getResources()
                    r0 = 2131167703(0x7f0709d7, float:1.7949687E38)
                    int r2 = r1.getDimensionPixelSize(r0)
                L53:
                    android.view.View r0 = r4.getView()
                    int r0 = r0.getMinimumHeight()
                    if (r0 == r2) goto L25
                    android.view.View r0 = r4.getView()
                    r0.setMinimumHeight(r2)
                    return
                L65:
                    android.view.View r0 = r4.getView()
                    android.content.res.Resources r1 = r0.getResources()
                    r0 = 2131167704(0x7f0709d8, float:1.794969E38)
                    int r2 = r1.getDimensionPixelSize(r0)
                    goto L53
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1208150hR4.a0():void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void b0() {
                String strLJ;
                C1207210hPY c1207210hPY;
                List<C1205890hNQ> listLJFF;
                List<C1209370hT2> listLIZIZ;
                Integer numLJ;
                InterfaceC1207480hPz interfaceC1207480hPz;
                C1208250hRE c1208250hREV = V();
                if (c1208250hREV != null && c1208250hREV.Zk1()) {
                    C1207240hPb c1207240hPb = (C1207240hPb) this.b;
                    CachedStreamContent cachedStreamContentLJIIZILJ = null;
                    String dataId = null;
                    cachedStreamContentLJIIZILJ = null;
                    if (c1207240hPb != null && (interfaceC1207480hPz = c1207240hPb.g) != null) {
                        FeedStructModel feedStructModel = c1207240hPb.d;
                        if (feedStructModel != null) {
                            dataId = feedStructModel.getDataId();
                        }
                        cachedStreamContentLJIIZILJ = interfaceC1207480hPz.LJIIZILJ(dataId);
                    }
                    C1207240hPb c1207240hPb2 = (C1207240hPb) this.b;
                    if (c1207240hPb2 != null && (c1207210hPY = (C1207210hPY) c1207240hPb2.c) != null && (listLJFF = c1207210hPY.LJFF()) != null && (!(listLJFF instanceof Collection) || !listLJFF.isEmpty())) {
                        Iterator<T> it = listLJFF.iterator();
                        while (it.hasNext()) {
                            C1209150hSg c1209150hSgLIZ = ((C1205890hNQ) it.next()).LIZ();
                            if (c1209150hSgLIZ != null && (listLIZIZ = c1209150hSgLIZ.LIZIZ()) != null && (!(listLIZIZ instanceof Collection) || !listLIZIZ.isEmpty())) {
                                for (C1209370hT2 c1209370hT2 : listLIZIZ) {
                                    if (c1209370hT2 != null && (numLJ = c1209370hT2.LJ()) != null && numLJ.intValue() == 4) {
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    if (cachedStreamContentLJIIZILJ != null) {
                        String strLJFF = CachedStreamContent.LJFF(cachedStreamContentLJIIZILJ);
                        if (strLJFF == null || StringsKt__StringsKt.isBlank(strLJFF)) {
                            if (cachedStreamContentLJIIZILJ != null && (strLJ = cachedStreamContentLJIIZILJ.LJ()) != null && !StringsKt__StringsKt.isBlank(strLJ)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    getView().setVisibility(8);
                }
            }

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter, X.C882050YcC
            public final /* bridge */ /* synthetic */ void T(C1207240hPb<C1207210hPY> c1207240hPb) {
                T(c1207240hPb);
            }

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter
            public final void Y(AiTextCardState textCardState) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(textCardState, "textCardState");
                b0();
                a0();
            }

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter
            /* renamed from: W */
            public final void T(C1207240hPb<C1207210hPY> model) throws Resources.NotFoundException {
                int i;
                int iRoundToInt;
                C896600Yzf c896600Yzf;
                C896590Yze c896590Yze;
                int i2;
                C896590Yze c896590Yze2;
                float f;
                int i3;
                C896600Yzf c896600Yzf2;
                C896600Yzf c896600Yzf3;
                C896590Yze c896590Yze3;
                C896600Yzf c896600Yzf4;
                C896590Yze c896590Yze4;
                Intrinsics.checkNotNullParameter(model, "model");
                super.T(model);
                View view = getView();
                C1207240hPb c1207240hPb = (C1207240hPb) this.b;
                boolean z = false;
                if (c1207240hPb != null && (c896600Yzf4 = c1207240hPb.e) != null && (c896590Yze4 = c896600Yzf4.LIZ) != null) {
                    i = c896590Yze4.LIZJ;
                } else {
                    i = 0;
                }
                if (!Z()) {
                    iRoundToInt = 0;
                } else {
                    C1207240hPb c1207240hPb2 = (C1207240hPb) this.b;
                    if (c1207240hPb2 != null && (c896600Yzf = c1207240hPb2.e) != null && (c896590Yze = c896600Yzf.LIZ) != null) {
                        iRoundToInt = c896590Yze.LJIIIIZZ;
                    } else {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                }
                C1207240hPb c1207240hPb3 = (C1207240hPb) this.b;
                if (c1207240hPb3 != null && (c896600Yzf3 = c1207240hPb3.e) != null && (c896590Yze3 = c896600Yzf3.LIZ) != null) {
                    i2 = c896590Yze3.LIZLLL;
                } else {
                    i2 = 0;
                }
                view.setPadding(i, iRoundToInt, i2, 0);
                b0();
                C1207210hPY c1207210hPY = model.c;
                if (c1207210hPY != null && !c1207210hPY.isUseClientStyle()) {
                    z = true;
                }
                if (z) {
                    C1207240hPb c1207240hPb4 = (C1207240hPb) this.b;
                    if (c1207240hPb4 != null && (c896600Yzf2 = c1207240hPb4.e) != null) {
                        c896590Yze2 = c896600Yzf2.LIZ;
                    } else {
                        c896590Yze2 = null;
                    }
                    View view2 = getView();
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(ResourcesCompat.getColor(getView().getContext().getResources(), R.color.BGCard, null));
                    if (c896590Yze2 != null) {
                        f = c896590Yze2.LJ;
                    } else {
                        f = 0.0f;
                    }
                    gradientDrawable.setCornerRadius(f);
                    view2.setBackground(gradientDrawable);
                    int dimensionPixelSize = getView().getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709da);
                    View view3 = getView();
                    if (c896590Yze2 != null) {
                        i3 = c896590Yze2.LIZ;
                        dimensionPixelSize = c896590Yze2.LIZIZ;
                    } else {
                        i3 = dimensionPixelSize;
                    }
                    ViewExtensionFunctionsKt.setMargin(view3, i3, -1, dimensionPixelSize, -1);
                } else {
                    getView().setBackground(null);
                    ViewExtensionFunctionsKt.setMargin(getView(), 0, -1, 0, -1);
                }
                a0();
            }
        });
        if (this.a == AiContainerScene.VISION_GENERAL_AI) {
            qGroupPresenter2.add(new AiErrorUiPresenter());
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        List<QUIModule> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new AiCopilotComponentModule(new C1208630hRq(R.layout.__res_0x7f0d01f8, 6), new C1208670hRu(new InterfaceC1208760hS3<C1207240hPb<C1207210hPY>, C1208910hSI>() { // from class: X.0hRJ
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
                C1207330hPk c1207330hPkLJ;
                AiCardClientDataHolder aiCardClientDataHolder;
                final C1207240hPb sourceModel = (C1207240hPb) obj;
                Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                C1207210hPY c1207210hPY = (C1207210hPY) sourceModel.c;
                if (c1207210hPY != null && (c1207330hPkLJ = c1207210hPY.LJ()) != null && (aiCardClientDataHolder = c1207330hPkLJ.LIZ) != null) {
                    str = aiCardClientDataHolder.c;
                } else {
                    str = null;
                }
                InterfaceC1209210hSm interfaceC1209210hSm = new InterfaceC1209210hSm() { // from class: X.0hRR
                    @Override // X.InterfaceC1209210hSm
                    public final C1200480hEh LIZ() {
                        return null;
                    }

                    @Override // X.InterfaceC1209210hSm
                    public final boolean LIZIZ() {
                        FeedStructModel feedStructModel;
                        Integer numLJI;
                        C1207240hPb<C1207210hPY> c1207240hPb = sourceModel;
                        AiCopilotMode aiCopilotModeLIZJ = null;
                        if ((c1207240hPb instanceof C1207240hPb) && c1207240hPb != null && (feedStructModel = c1207240hPb.d) != null && (numLJI = AnswerUtilsKt.LJI(feedStructModel)) != null && numLJI.intValue() == 0) {
                            InterfaceC1208490hRc<C1208440hRX> interfaceC1208490hRc = sourceModel.f3071m;
                            if (interfaceC1208490hRc != null) {
                                aiCopilotModeLIZJ = interfaceC1208490hRc.LIZJ();
                            }
                            if (aiCopilotModeLIZJ == AiCopilotMode.VIEW) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                };
                InterfaceC1209220hSn interfaceC1209220hSn = new InterfaceC1209220hSn() { // from class: X.0hRI
                    @Override // X.InterfaceC1209220hSn
                    public final void LIZ() {
                        AiStatusRecordInfo aiStatusRecordInfoLJII;
                        C1207330hPk c1207330hPkLJ2;
                        AiCardClientDataHolder aiCardClientDataHolder2;
                        C1205590hMw c1205590hMwLIZIZ;
                        C1207330hPk c1207330hPkLJ3;
                        AiCardClientDataHolder aiCardClientDataHolder3;
                        C1207240hPb<C1207210hPY> c1207240hPb = sourceModel;
                        InterfaceC1208540hRh interfaceC1208540hRh = c1207240hPb.l;
                        if (interfaceC1208540hRh != null) {
                            C1207210hPY c1207210hPY2 = c1207240hPb.c;
                            AiCardRenderInfo aiCardRenderInfoLIZ = null;
                            if (c1207210hPY2 != null && (c1207330hPkLJ3 = c1207210hPY2.LJ()) != null && (aiCardClientDataHolder3 = c1207330hPkLJ3.LIZ) != null) {
                                aiStatusRecordInfoLJII = aiCardClientDataHolder3.LJII();
                            } else {
                                aiStatusRecordInfoLJII = null;
                            }
                            C1207210hPY c1207210hPY3 = sourceModel.c;
                            if (c1207210hPY3 != null && (c1207330hPkLJ2 = c1207210hPY3.LJ()) != null && (aiCardClientDataHolder2 = c1207330hPkLJ2.LIZ) != null && (c1205590hMwLIZIZ = aiCardClientDataHolder2.LIZIZ()) != null) {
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
                return new C1208910hSI(str, interfaceC1209210hSm, interfaceC1209220hSn, false, null, mapLIZ, btmSDK.createReportParams("a1128.b91781.c32539", pageFinderVia));
            }
        }), R.id.ixu), new AiTextComponentModule(new C1208670hRu(new InterfaceC1208760hS3<C1207240hPb<C1207210hPY>, C1209290hSu>() { // from class: X.0hQ1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:174:0x027c  */
            /* JADX WARN: Type inference failed for: r14v0, types: [X.0hPl] */
            @Override // X.InterfaceC1208760hS3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(java.lang.Object r21) {
                /*
                    Method dump skipped, instructions count: 689
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1207500hQ1.LIZ(java.lang.Object):java.lang.Object");
            }
        })), new AiOperationComponentModule(new C1208670hRu(new InterfaceC1208760hS3<C1207240hPb<C1207210hPY>, C1208870hSE>() { // from class: X.0hR0
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:72:0x00ef  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x00f8  */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0106  */
            @Override // X.InterfaceC1208760hS3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(java.lang.Object r21) {
                /*
                    Method dump skipped, instructions count: 599
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1208110hR0.LIZ(java.lang.Object):java.lang.Object");
            }
        }), new C1208690hRw(C1208160hR5.LIZ(this.a), C1208160hR5.LIZIZ(this.a), C1208160hR5.LIZJ(this.a), false)));
        if (this.a == AiContainerScene.VISION_GENERAL_AI) {
            listMutableListOf.add(new AiErrorComponentModule(new C1208670hRu(new InterfaceC1208760hS3<C1207240hPb<C1207210hPY>, C1208610hRo>() { // from class: X.0hRN
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1208760hS3
                public final Object LIZ(Object obj) {
                    Integer numValueOf;
                    C1207330hPk c1207330hPkLJ;
                    AiCardClientDataHolder aiCardClientDataHolder;
                    final C1207240hPb sourceModel = (C1207240hPb) obj;
                    Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                    C1207210hPY c1207210hPY = (C1207210hPY) sourceModel.c;
                    if (c1207210hPY != null && (c1207330hPkLJ = c1207210hPY.LJ()) != null && (aiCardClientDataHolder = c1207330hPkLJ.LIZ) != null) {
                        numValueOf = Integer.valueOf(aiCardClientDataHolder.a);
                    } else {
                        numValueOf = null;
                    }
                    return new C1208610hRo(numValueOf, null, sourceModel.k, new InterfaceC1209260hSr() { // from class: X.0hRH
                        @Override // X.InterfaceC1209260hSr
                        public final boolean LIZ() {
                            AiCardClientDataHolder aiCardClientDataHolder2;
                            C1207330hPk c1207330hPkLJ2;
                            C1207240hPb<C1207210hPY> c1207240hPb = sourceModel;
                            InterfaceC1207480hPz interfaceC1207480hPz = c1207240hPb.g;
                            if (interfaceC1207480hPz != null) {
                                C1207210hPY c1207210hPY2 = c1207240hPb.c;
                                if (c1207210hPY2 != null && (c1207330hPkLJ2 = c1207210hPY2.LJ()) != null) {
                                    aiCardClientDataHolder2 = c1207330hPkLJ2.LIZ;
                                } else {
                                    aiCardClientDataHolder2 = null;
                                }
                                if (interfaceC1207480hPz.LJIILJJIL(aiCardClientDataHolder2, true)) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }

                        @Override // X.InterfaceC1209260hSr
                        public final boolean needShow() {
                            AiCardClientDataHolder aiCardClientDataHolder2;
                            C1207330hPk c1207330hPkLJ2;
                            AiCardClientDataHolder aiCardClientDataHolder3;
                            FeedStructModel feedStructModel;
                            String id;
                            C1207330hPk c1207330hPkLJ3;
                            C1207240hPb<C1207210hPY> c1207240hPb = sourceModel;
                            InterfaceC1207480hPz interfaceC1207480hPz = c1207240hPb.g;
                            Object obj2 = null;
                            if (interfaceC1207480hPz != null) {
                                C1207210hPY c1207210hPY2 = c1207240hPb.c;
                                if (c1207210hPY2 != null && (c1207330hPkLJ3 = c1207210hPY2.LJ()) != null) {
                                    aiCardClientDataHolder2 = c1207330hPkLJ3.LIZ;
                                } else {
                                    aiCardClientDataHolder2 = null;
                                }
                                if (interfaceC1207480hPz.LJIILJJIL(aiCardClientDataHolder2, true)) {
                                    C1207210hPY c1207210hPY3 = sourceModel.c;
                                    if (c1207210hPY3 != null && (c1207330hPkLJ2 = c1207210hPY3.LJ()) != null && (aiCardClientDataHolder3 = c1207330hPkLJ2.LIZ) != null && (feedStructModel = sourceModel.d) != null && (id = feedStructModel.getId()) != null) {
                                        obj2 = ((Map) aiCardClientDataHolder3.A.getValue()).get(id);
                                    }
                                    if (Intrinsics.areEqual(obj2, "2")) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                    });
                }
            }), new C1208660hRt(R.layout.__res_0x7f0d2ef3, false, true), R.id.iyw));
        }
        if (SearchTool.LJIIJJI()) {
            listMutableListOf.add(new AiDebugModule());
        }
        return listMutableListOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTextRootModule(AiContainerScene aiContainerScene) {
        super(0, 3);
        Intrinsics.checkNotNullParameter(aiContainerScene, "aiContainerScene");
        this.a = aiContainerScene;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f1e, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-1, -2));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
