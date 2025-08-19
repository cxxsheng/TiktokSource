package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C08LD;
import X.C16YZ;
import X.C421201df;
import X.C421801dl;
import X.C421901dm;
import X.C512040Jvr;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.AnchorPublishModel;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.shortvideo.api.JxReeditAnchorApi$RealApi;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.commerce.CommerceModel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class JxReeditAnchorPublishExtension extends AbsAVPublishAnchorMobCommonExtension<AnchorPublishModel> {
    public C08LD a;
    public AVPublishExtensionComponent b;
    public CommerceModel c;
    public LinearLayout d;
    public Context e;
    public C421901dm f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 582));

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "JxReeditAnchorPublishExtension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final Object provideExtensionData() {
        return new AnchorPublishModel();
    }

    public final C08LD LIZIZ() {
        C08LD c08ld = this.a;
        if (c08ld != null) {
            return c08ld;
        }
        Intrinsics.throwUninitializedPropertyAccessException("delegate");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        int i;
        boolean zShouldShowAnchorExtension = shouldShowAnchorExtension();
        C08LD c08ldLIZIZ = LIZIZ();
        if (zShouldShowAnchorExtension) {
            i = 0;
        } else {
            i = 8;
        }
        c08ldLIZIZ.setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
        List<AnchorPublishStruct> list = (List) this.g.getValue();
        if (list != null) {
            for (AnchorPublishStruct anchorPublishStruct : list) {
                AFLambdaS340S0000000_42 aFLambdaS340S0000000_42 = AFLambdaS340S0000000_42.get$arr$(315);
                anchorPublishStruct.getClass();
                Intrinsics.checkNotNullParameter(aFLambdaS340S0000000_42, "<set-?>");
                anchorPublishStruct.LJIIJJI = aFLambdaS340S0000000_42;
                anchorPublishStruct.LJIIL = null;
            }
        }
    }

    public final CommerceModel LIZ() {
        CommerceModel commerceModel;
        C16YZ publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            return new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        return commerceModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r4 = this;
            com.ss.ugc.aweme.commerce.CommerceModel r0 = r4.c
            java.lang.String r3 = "data"
            r2 = 0
            if (r0 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r2
        Lb:
            int r1 = X.C20836516Yu.LIZ(r0)
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType r0 = com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType.SHOP
            int r0 = r0.getTYPE()
            if (r1 != r0) goto L2f
            com.ss.android.ugc.aweme.services.publish.ExtensionMisc r0 = r4.getExtensionMisc()
            com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo r0 = r0.getExtensionDataRepo()
            androidx.lifecycle.MutableLiveData r0 = r0.getWithStarAtlasOrderGoods()
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L45
        L2f:
            com.ss.ugc.aweme.commerce.CommerceModel r0 = r4.c
            if (r0 != 0) goto L37
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r2
        L37:
            com.ss.ugc.aweme.commerce.Anchor r0 = r0.getAnchor()
            if (r0 == 0) goto L54
            int r1 = r0.getSource()
            r0 = 999(0x3e7, float:1.4E-42)
            if (r1 != r0) goto L54
        L45:
            com.ss.android.ugc.aweme.services.publish.ExtensionMisc r0 = r4.getExtensionMisc()
            com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo r0 = r0.getExtensionDataRepo()
            com.ss.android.ugc.aweme.utils.AnchorUpdater r0 = r0.getUpdateAnchor()
            r0.setValue(r2)
        L54:
            kotlin.Lazy r0 = r4.g
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L7a
            java.util.Iterator r1 = r0.iterator()
            if (r1 == 0) goto L7a
        L64:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct r0 = (com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct) r0
            boolean r0 = r0.LJIIJ()
            if (r0 == 0) goto L64
            r1.remove()
            goto L64
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.JxReeditAnchorPublishExtension.LIZJ():void");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        List list;
        IAwemeJingxuanService iAwemeJingxuanService = (IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class);
        if (iAwemeJingxuanService != null && iAwemeJingxuanService.LJIILL() && (list = (List) this.g.getValue()) != null) {
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((AnchorPublishStruct) it.next()).getType() == AnchorBusinessType.JINGXUAN_ANCHOR.getTYPE()) {
                    if (this.f == null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final void LIZLLL() {
        Integer numValueOf;
        boolean z;
        boolean z2;
        AnchorTransData value = getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue();
        PoiStruct value2 = getExtensionMisc().getExtensionDataRepo().getSelectPoi().getValue();
        if (value != null) {
            numValueOf = Integer.valueOf(value.getBusinessType());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && value.getBusinessType() != AnchorBusinessType.JINGXUAN_ANCHOR.getTYPE()) {
            z = false;
        } else {
            z = true;
        }
        if (value2 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            LIZIZ().setAlpha(1.0f);
            LIZIZ().setEnable(true);
            C08LD c08ldLIZIZ = LIZIZ();
            c08ldLIZIZ.d.setEnabled(true);
            c08ldLIZIZ.e.setEnabled(true);
            return;
        }
        LIZIZ().setAlpha(0.5f);
        LIZIZ().setEnable(false);
        C08LD c08ldLIZIZ2 = LIZIZ();
        c08ldLIZIZ2.d.setEnabled(false);
        c08ldLIZIZ2.e.setEnabled(false);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, final ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.onCreate(component, uiContainer, bundle, contentType, publishOutput, extensionMisc, callback);
        this.b = component;
        setExtensionMisc(extensionMisc);
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        Intrinsics.checkNotNull(extensionWidgetContainer);
        Intrinsics.checkNotNullParameter(extensionWidgetContainer, "<set-?>");
        this.d = extensionWidgetContainer;
        Object obj = null;
        Context context = extensionWidgetContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.e = context;
        LinearLayout linearLayout = this.d;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout = null;
        }
        Context context2 = this.e;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        C08LD c08ld = new C08LD(context2);
        linearLayout.addView(c08ld, -1, (int) UIUtils.dip2Px(c08ld.getContext(), 52.0f));
        c08ld.setGravity(16);
        c08ld.setOrientation(1);
        this.a = c08ld;
        CommerceModel commerceModelLIZ = LIZ();
        Intrinsics.checkNotNullParameter(commerceModelLIZ, "<set-?>");
        this.c = commerceModelLIZ;
        List list = (List) this.g.getValue();
        if (list != null && (!list.isEmpty()) && ((AnchorPublishStruct) list.get(0)).LJIIJ()) {
            list.remove(0);
        }
        if (!shouldShowAnchorExtension()) {
            LIZIZ().setVisibility(8);
            return;
        }
        List list2 = (List) this.g.getValue();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.JINGXUAN_ANCHOR.getTYPE()) {
                    obj = next;
                    break;
                }
            }
            final AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) obj;
            if (anchorPublishStruct != null) {
                LIZIZ().setVisibility(0);
                ((JxReeditAnchorApi$RealApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(JxReeditAnchorApi$RealApi.class)).getReeditAnchors(extensionMisc.getAwemeId(), "edit").enqueue(new Callback<C421201df>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.JxReeditAnchorPublishExtension$onCreate$3$1
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<C421201df> call, Throwable t2) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        this.LIZIZ().setVisibility(8);
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<C421201df> call, SsResponse<C421201df> response) {
                        boolean z;
                        C421901dm c421901dmLIZ;
                        C421801dl c421801dlLIZ;
                        C421201df c421201dfBody;
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        boolean z2 = true;
                        if (response.isSuccessful() && (c421201dfBody = response.body()) != null && c421201dfBody.LIZIZ() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C421201df c421201dfBody2 = response.body();
                        if (c421201dfBody2 != null && (c421801dlLIZ = c421201dfBody2.LIZ()) != null) {
                            c421901dmLIZ = c421801dlLIZ.LIZ();
                        } else {
                            c421901dmLIZ = null;
                        }
                        JxReeditAnchorPublishExtension jxReeditAnchorPublishExtension = this;
                        jxReeditAnchorPublishExtension.f = c421901dmLIZ;
                        C08LD c08ldLIZIZ = jxReeditAnchorPublishExtension.LIZIZ();
                        UrlModel urlModelLJI = anchorPublishStruct.LJI();
                        if (urlModelLJI != null) {
                            FrescoHelper.LJIIJJI(urlModelLJI, c08ldLIZIZ.c);
                        } else {
                            c08ldLIZIZ.getClass();
                        }
                        C08LD c08ldLIZIZ2 = this.LIZIZ();
                        String title = anchorPublishStruct.getTitle();
                        if (title != null) {
                            c08ldLIZIZ2.b.setText(title);
                        } else {
                            c08ldLIZIZ2.getClass();
                        }
                        if (z && c421901dmLIZ == null) {
                            this.LIZIZ().setVisibility(0);
                            C08LD c08ldLIZIZ3 = this.LIZIZ();
                            c08ldLIZIZ3.d.setVisibility(0);
                            c08ldLIZIZ3.e.setVisibility(8);
                            C08LD c08ldLIZIZ4 = this.LIZIZ();
                            ALambdaS265S0300000_42 aLambdaS265S0300000_42 = new ALambdaS265S0300000_42(extensionMisc, this, anchorPublishStruct, 18);
                            c08ldLIZIZ4.getClass();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08ldLIZIZ4.d, new ACListenerS40S0100000_2(aLambdaS265S0300000_42, (Function1<? super View, Unit>) 3975));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08ldLIZIZ4.e, new ACListenerS40S0100000_2(aLambdaS265S0300000_42, (Function1<? super View, Unit>) 3976));
                            return;
                        }
                        this.LIZIZ().setVisibility(8);
                        if (!z) {
                            return;
                        }
                        MutableLiveData<Boolean> mutableLiveDataIsJingxuanAnchorAdd = extensionMisc.getExtensionDataRepo().isJingxuanAnchorAdd();
                        if (c421901dmLIZ == null || c421901dmLIZ.LIZ() != AnchorBusinessType.JINGXUAN_ANCHOR.getTYPE()) {
                            z2 = false;
                        }
                        mutableLiveDataIsJingxuanAnchorAdd.setValue(Boolean.valueOf(z2));
                    }
                });
            }
        }
        extensionMisc.getExtensionDataRepo().getUpdateAnchor().LIZ(component, new AObjectS179S0100000_42(this, 141));
        extensionMisc.getExtensionDataRepo().getSelectPoi().observe(component, new C512040Jvr(new ALambdaS515S0200000_42(this, extensionMisc, 91)));
        refreshAnchorShow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZIZ(), new View.OnClickListener() { // from class: X.04i7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1213204i7.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1213204i7 viewOnClickListenerC1213204i7, View view) {
                String simpleName;
                viewOnClickListenerC1213204i7.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1213204i7.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.JxReeditAnchorPublishExtension$onCreate$6", "com_ss_android_ugc_aweme_shortvideo_ui_JxReeditAnchorPublishExtension$onCreate$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        AnchorChecker anchorChecker = extensionMisc.getExtensionDataRepo().getUpdateAnchor().getAnchorChecker();
        if (anchorChecker != null) {
            anchorChecker.LIZIZ(component, new AObjectS179S0100000_42(extensionMisc, 142));
        }
    }
}
