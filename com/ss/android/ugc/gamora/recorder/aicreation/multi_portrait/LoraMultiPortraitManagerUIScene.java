package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import X.C0GMN;
import X.C0GPB;
import X.C1DRD;
import X.C2260271DSc;
import X.C419900GRt;
import X.InterfaceC419370GPs;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS21S2100000_9;
import Y.ACListenerS22S0200000_9;
import Y.ACListenerS47S1000000_9;
import Y.ACListenerS59S1200000_9;
import Y.ACListenerS68S1100000_9;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes2.dex */
public final class LoraMultiPortraitManagerUIScene extends UIScene<C0GPB, C0GMN> {
    public ViewGroup a;
    public View b;
    public View c;
    public RecyclerView d;
    public ViewStub e;
    public StaggeredGridLayoutManager f;
    public View g;
    public C419900GRt h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(839));

    public final void LLJJJIL() {
        DuxTextView duxTextView;
        Log.INSTANCE.d("lora_portrait", "showEmptyView");
        RecyclerView recyclerView = this.d;
        ViewStub viewStub = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewContainer");
            recyclerView = null;
        }
        recyclerView.setVisibility(8);
        if (this.g == null) {
            ViewStub viewStub2 = this.e;
            if (viewStub2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emptyViewStub");
            } else {
                viewStub = viewStub2;
            }
            View viewInflate = viewStub.inflate();
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            this.g = viewInflate;
        }
        View view = this.g;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.g;
        if (view2 != null && (duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qfu)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS22S0200000_9(duxTextView, this, 34));
        }
    }

    public final void LLJJIJIIJIL() {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "//tools/ai_creation/add/lora");
        smartRouteBuildRoute.withParam("enter_from", getUiStates().getState().LJ);
        smartRouteBuildRoute.withParam("ai_entrance", getUiStates().getState().LJII);
        smartRouteBuildRoute.withParam("aigc_type", getUiStates().getState().LJIIIIZZ);
        String str = getUiStates().getState().LJFF;
        if (str == null) {
            str = "";
        }
        smartRouteBuildRoute.withParam("create_portrait_only_data", new AICreationLoraCreatePortraitOnly(false, str, getUiStates().getState().LJ, (String) null, (String) null, (IAIGCLoraService.Business) null, 120));
        smartRouteBuildRoute.withParam("lora_custom_params", new AICreationLoraCustomBusinessParams(null, null, null, false, false, null, null, false, null, getUiStates().getState().LIZ, null, null, null, 7556));
        smartRouteBuildRoute.withParam("ai_role_enter_method", "create_role_more");
        smartRouteBuildRoute.open();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        boolean zIsNightMode;
        Intent intent;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.v4m);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.c = viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.uci);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.b = viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id.vqu);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.d = (RecyclerView) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.ucr);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.e = (ViewStub) viewRequireViewById4;
        Activity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            zIsNightMode = intent.getBooleanExtra("force_dark", TiktokSkinHelper.isNightMode());
        } else {
            zIsNightMode = TiktokSkinHelper.isNightMode();
        }
        this.h = new C419900GRt(UGFileUtilsKt.getContext(), zIsNightMode, new InterfaceC419370GPs() { // from class: X.0GPi
            @Override // X.InterfaceC419370GPs
            public final void LIZLLL() {
                LoraMultiPortraitManagerUIScene loraMultiPortraitManagerUIScene = this.LIZ;
                loraMultiPortraitManagerUIScene.getClass();
                if (!NetworkStateManager.getInstance().LIZ()) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, UGFileUtilsKt.getContext());
                    return;
                }
                int iIntValue = ((Number) loraMultiPortraitManagerUIScene.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$onAddConfirmDialog$dailyRemainingTimes$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Integer.valueOf(((C0GPB) obj).LIZJ);
                    }
                }).getValue()).intValue();
                String str = (String) loraMultiPortraitManagerUIScene.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$onAddConfirmDialog$enterFrom$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C0GPB) obj).LJ;
                    }
                }).getValue();
                if (str == null) {
                    str = "";
                }
                if (iIntValue >= ((C0GSS) loraMultiPortraitManagerUIScene.i.getValue()).LIZ()) {
                    loraMultiPortraitManagerUIScene.LLJJIJIIJIL();
                    AIGCMobUtils.LJJJ(str, "create_more");
                    return;
                }
                ViewGroup viewGroup = null;
                if (iIntValue <= 0) {
                    ViewGroup viewGroup2 = loraMultiPortraitManagerUIScene.a;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    } else {
                        viewGroup = viewGroup2;
                    }
                    Context context = viewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    c677850Qbc.LIZ.LIZ = String.valueOf(loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f1103f9));
                    c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
                    return;
                }
                ViewGroup viewGroup3 = loraMultiPortraitManagerUIScene.a;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                } else {
                    viewGroup = viewGroup3;
                }
                Context context2 = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LIZIZ = loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f1103e0);
                c1drd.LIZ.LIZ = loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f1103de, Integer.valueOf(iIntValue));
                c1drd.LIZ(loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f110402), new DialogInterface.OnClickListener() { // from class: X.0GPm
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                    }
                });
                c1drd.LIZIZ(loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f1103df), new ACListenerS68S1100000_9(loraMultiPortraitManagerUIScene, str, 3));
                c1drd.LIZ.LJFF = 0;
                CreativeStyleDialogFactory.LIZ(context2, 1433, c1drd).show();
            }

            @Override // X.InterfaceC419370GPs
            public final void LIZIZ(String modelId) {
                Intrinsics.checkNotNullParameter(modelId, "modelId");
                LoraMultiPortraitManagerUIScene loraMultiPortraitManagerUIScene = this.LIZ;
                String str = (String) loraMultiPortraitManagerUIScene.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$onSelectDefaultPortrait$enterFrom$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C0GPB) obj).LJ;
                    }
                }).getValue();
                if (str == null) {
                    str = "";
                }
                AIGCMobUtils.LJJJ(str, "change_role");
                loraMultiPortraitManagerUIScene.getUiActions().LJ.invoke(modelId);
            }

            @Override // X.InterfaceC419370GPs
            public final void LJFF(String modelId) {
                Intrinsics.checkNotNullParameter(modelId, "modelId");
                LoraMultiPortraitManagerUIScene loraMultiPortraitManagerUIScene = this.LIZ;
                String str = (String) loraMultiPortraitManagerUIScene.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$onFailRetryConfirmDialog$enterFrom$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C0GPB) obj).LJ;
                    }
                }).getValue();
                if (str == null) {
                    str = "";
                }
                String string = loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f11041d);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f11041b);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                loraMultiPortraitManagerUIScene.LLJJIJIL(str, string, string2, modelId);
            }

            @Override // X.InterfaceC419370GPs
            public final void LJ(String modelId) {
                Intrinsics.checkNotNullParameter(modelId, "modelId");
                LoraMultiPortraitManagerUIScene loraMultiPortraitManagerUIScene = this.LIZ;
                loraMultiPortraitManagerUIScene.getClass();
                if (!NetworkStateManager.getInstance().LIZ()) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, UGFileUtilsKt.getContext());
                    return;
                }
                int iIntValue = ((Number) loraMultiPortraitManagerUIScene.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$onDeleteConfirmDialog$remainingTimes$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Integer.valueOf(((C0GPB) obj).LIZJ);
                    }
                }).getValue()).intValue();
                String str = (String) loraMultiPortraitManagerUIScene.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$onDeleteConfirmDialog$enterFrom$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C0GPB) obj).LJ;
                    }
                }).getValue();
                if (str == null) {
                    str = "";
                }
                Activity activity2 = loraMultiPortraitManagerUIScene.getActivity();
                Intrinsics.checkNotNull(activity2);
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LIZIZ = loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f110408);
                c1drd.LIZ.LIZ = loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f11043e, Integer.valueOf(iIntValue));
                c1drd.LIZ(loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f110402), new ACListenerS47S1000000_9(str, 0));
                c1drd.LIZIZ(loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f110403), new ACListenerS21S2100000_9(loraMultiPortraitManagerUIScene, modelId, str, 6));
                c1drd.LIZ.LJFF = 2;
                CreativeStyleDialogFactory.LIZ(activity2, 1433, c1drd).show();
            }

            @Override // X.InterfaceC419370GPs
            public final void LIZ(AiPortraitModelStruct model) {
                String string;
                String string2;
                Intrinsics.checkNotNullParameter(model, "model");
                String aigcServerCodeImpl = null;
                String str = "";
                if (AIGCRetryConfig.LIZ()) {
                    LoraMultiPortraitManagerUIScene loraMultiPortraitManagerUIScene = this.LIZ;
                    loraMultiPortraitManagerUIScene.getClass();
                    String modeIdImpl = model.getModeIdImpl();
                    if (modeIdImpl != null) {
                        if (!NetworkStateManager.getInstance().LIZ()) {
                            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, UGFileUtilsKt.getContext());
                            return;
                        }
                        String str2 = (String) loraMultiPortraitManagerUIScene.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$handleRetryClick$enterFrom$1
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((C0GPB) obj).LJ;
                            }
                        }).getValue();
                        if (str2 != null) {
                            str = str2;
                        }
                        ((Number) loraMultiPortraitManagerUIScene.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$handleRetryClick$remainingTimes$1
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return Integer.valueOf(((C0GPB) obj).LIZIZ);
                            }
                        }).getValue()).intValue();
                        int iIntValue = ((Number) loraMultiPortraitManagerUIScene.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$handleRetryClick$dailyRemainingTimes$1
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return Integer.valueOf(((C0GPB) obj).LIZJ);
                            }
                        }).getValue()).intValue();
                        if (iIntValue < 0) {
                            String string3 = loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f11041e);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            loraMultiPortraitManagerUIScene.LLJJJ(modeIdImpl, string3, str);
                            return;
                        }
                        if (C0GH3.LIZ(model)) {
                            AigcRetryDetail retryDetailImpl = model.getRetryDetailImpl();
                            if (retryDetailImpl == null || (string2 = retryDetailImpl.getToastContentyImpl()) == null || string2.length() == 0) {
                                string2 = loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f1103e2, Integer.valueOf(iIntValue));
                            }
                            String string4 = loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f11041e);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            loraMultiPortraitManagerUIScene.LLJJL(model, string4, string2);
                            return;
                        }
                        AigcTaskCodeInfo codeInfoImpl = model.getCodeInfoImpl();
                        if (codeInfoImpl != null) {
                            aigcServerCodeImpl = codeInfoImpl.getAigcServerCodeImpl();
                        }
                        if (Intrinsics.areEqual(aigcServerCodeImpl, "3002418")) {
                            String string5 = loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f11041e);
                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                            loraMultiPortraitManagerUIScene.LLJJL(model, string5, loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f1103e2, Integer.valueOf(iIntValue)));
                            return;
                        }
                        AigcRetryDetail retryDetailImpl2 = model.getRetryDetailImpl();
                        if (retryDetailImpl2 == null || (string = retryDetailImpl2.getToastContentyImpl()) == null || string.length() == 0) {
                            string = loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f11041b);
                        }
                        String string6 = loraMultiPortraitManagerUIScene.getString(R.string.__res_0x7f11041e);
                        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                        loraMultiPortraitManagerUIScene.LLJJIJIL(str, string6, string, modeIdImpl);
                        return;
                    }
                    return;
                }
                LoraMultiPortraitManagerUIScene loraMultiPortraitManagerUIScene2 = this.LIZ;
                loraMultiPortraitManagerUIScene2.getClass();
                String modeIdImpl2 = model.getModeIdImpl();
                if (modeIdImpl2 == null) {
                    return;
                }
                if (!NetworkStateManager.getInstance().LIZ()) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, UGFileUtilsKt.getContext());
                    return;
                }
                ((Number) loraMultiPortraitManagerUIScene2.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$onRetryConfirmDialog$remainingTimes$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Integer.valueOf(((C0GPB) obj).LIZIZ);
                    }
                }).getValue()).intValue();
                int iIntValue2 = ((Number) loraMultiPortraitManagerUIScene2.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$onRetryConfirmDialog$dailyRemainingTimes$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Integer.valueOf(((C0GPB) obj).LIZJ);
                    }
                }).getValue()).intValue();
                String str3 = (String) loraMultiPortraitManagerUIScene2.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$onRetryConfirmDialog$enterFrom$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C0GPB) obj).LJ;
                    }
                }).getValue();
                if (str3 != null) {
                    str = str3;
                }
                if (iIntValue2 >= ((C0GSS) loraMultiPortraitManagerUIScene2.i.getValue()).LIZ()) {
                    String string7 = loraMultiPortraitManagerUIScene2.getString(R.string.__res_0x7f11041c);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    loraMultiPortraitManagerUIScene2.LLJJL(model, string7, null);
                } else if (iIntValue2 > 0) {
                    String string8 = loraMultiPortraitManagerUIScene2.getString(R.string.__res_0x7f11041c);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    loraMultiPortraitManagerUIScene2.LLJJL(model, string8, loraMultiPortraitManagerUIScene2.getString(R.string.__res_0x7f1103e2, Integer.valueOf(iIntValue2)));
                } else {
                    String string9 = loraMultiPortraitManagerUIScene2.getString(R.string.__res_0x7f11041c);
                    Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                    loraMultiPortraitManagerUIScene2.LLJJJ(modeIdImpl2, string9, str);
                }
            }

            @Override // X.InterfaceC419370GPs
            public final void LIZJ(Long l, String str, String str2, String str3) {
                boolean zIsNightMode2;
                Intent intent2;
                Activity activity2 = this.LIZ.getActivity();
                if (activity2 != null && (intent2 = activity2.getIntent()) != null) {
                    zIsNightMode2 = intent2.getBooleanExtra("force_dark", TiktokSkinHelper.isNightMode());
                } else {
                    zIsNightMode2 = TiktokSkinHelper.isNightMode();
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getActivity(), "//tools/ai_creation/lora/portrait/save");
                smartRouteBuildRoute.withParam("force_dark", zIsNightMode2);
                smartRouteBuildRoute.withParam("portrait_img_url", str);
                smartRouteBuildRoute.withParam("portrait_img_watermark_url", str2);
                smartRouteBuildRoute.withParam("model_id", str3);
                smartRouteBuildRoute.withParam("create_time", l);
                smartRouteBuildRoute.open();
            }
        });
        RecyclerView recyclerView = this.d;
        View view = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewContainer");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.h);
        this.f = new StaggeredGridLayoutManager(2, 1);
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewContainer");
            recyclerView2 = null;
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f;
        if (staggeredGridLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayoutManager");
            staggeredGridLayoutManager = null;
        }
        recyclerView2.setLayoutManager(staggeredGridLayoutManager);
        C419900GRt c419900GRt = this.h;
        if (c419900GRt != null) {
            RecyclerView recyclerView3 = this.d;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerViewContainer");
                recyclerView3 = null;
            }
            c419900GRt.h = recyclerView3;
        }
        View view2 = this.b;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backBtn");
        } else {
            view = view2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 1200));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0GPB) obj).LIZLLL);
            }
        }, null, new ALambdaS893S0100000_9(this, 1099), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GPB) obj).LIZ;
            }
        }, null, new ALambdaS893S0100000_9(this, 1100), 2, null);
    }

    public final void LLJJJ(String str, String str2, String str3) {
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZIZ = str2;
        c1drd.LIZ.LIZ = getString(R.string.__res_0x7f1103e1);
        c1drd.LIZ(getString(R.string.__res_0x7f110403), new ACListenerS21S2100000_9(this, str3, str, 4));
        c1drd.LIZIZ(getString(R.string.__res_0x7f11247f), null);
        CreativeStyleDialogFactory.LIZ(activity, 1434, c1drd).show();
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e4c, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup;
    }

    public final void LLJJL(AiPortraitModelStruct aiPortraitModelStruct, String str, String str2) {
        String modeIdImpl = aiPortraitModelStruct.getModeIdImpl();
        if (modeIdImpl == null) {
            return;
        }
        String str3 = (String) getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$showRetryDialog$enterFrom$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GPB) obj).LJ;
            }
        }).getValue();
        if (str3 == null) {
            str3 = "";
        }
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = str;
        if (str2 != null) {
            c2260271DSc.LIZ = str2;
        }
        c1drd.LIZ(getString(R.string.__res_0x7f110403), new ACListenerS21S2100000_9(this, str3, modeIdImpl, 5));
        c1drd.LIZIZ(getString(R.string.__res_0x7f110419), new ACListenerS59S1200000_9(this, aiPortraitModelStruct, str3, 1));
        c1drd.LIZ.LJIIIIZZ = 1;
        c1drd.LIZ.LJFF = 0;
        CreativeStyleDialogFactory.LIZ(activity, 1434, c1drd).show();
    }

    public final void LLJJIJIL(String str, String str2, String str3, String str4) {
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = str2;
        c2260271DSc.LIZ = str3;
        c1drd.LIZ(getString(R.string.__res_0x7f11041a), new ACListenerS21S2100000_9(this, str, str4, 3));
        CreativeStyleDialogFactory.LIZ(activity, 1436, c1drd).show();
    }
}
