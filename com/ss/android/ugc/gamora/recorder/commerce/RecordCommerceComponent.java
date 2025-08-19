package com.ss.android.ugc.gamora.recorder.commerce;

import X.AbstractC2274651Dts;
import X.C0XNL;
import X.C1382280lxv;
import X.C2317371Fga;
import X.C513610JyO;
import X.C680580Qg1;
import X.C680960Qgd;
import X.C684810Qmq;
import X.C684820Qmr;
import X.C684830Qms;
import X.C684840Qmt;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC497700JWz;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC685240QnX;
import X.InterfaceC688630Qt0;
import X.InterfaceC688720Qt9;
import X.InterfaceC707070Rhe;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.LogicComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerCommerceBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordCommerceComponent extends LogicComponent<InterfaceC707070Rhe> implements InterfaceC707070Rhe, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final RecordCommerceComponent c;
    public final InterfaceC684500QmL d;
    public final C680580Qg1 e;
    public final ShortVideoContext f;
    public final C684810Qmq g;
    public final DistinctMutableLiveState<Float> h;
    public final DistinctMutableLiveState<Boolean> i;
    public boolean j;
    public boolean k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final InterfaceC688630Qt0 t0() {
        return (InterfaceC688630Qt0) this.e.getValue(this, l[0]);
    }

    @Override // X.InterfaceC707070Rhe
    public final void QU0() {
        InterfaceC685240QnX interfaceC685240QnX;
        if (s0() && (interfaceC685240QnX = (InterfaceC685240QnX) findReadyComponent(this, InterfaceC685240QnX.class)) != null) {
            interfaceC685240QnX.Mo(false);
        }
        u0();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordCommerceComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordCommerceComponent.class, "switchRootSwitchApiComponent", "getSwitchRootSwitchApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final boolean s0() {
        FaceStickerBean currentSticker;
        Effect effectQc;
        String extra;
        Object objFromJson;
        if (C684830Qms.LIZJ) {
            InterfaceC688630Qt0 interfaceC688630Qt0T0 = t0();
            if (interfaceC688630Qt0T0 == null || (effectQc = interfaceC688630Qt0T0.qc()) == null || !effectQc.isBusiness() || (extra = effectQc.getExtra()) == null || extra.length() == 0) {
                return false;
            }
            Gson GSON = C2317371Fga.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(GSON, "GSON");
            try {
                objFromJson = GSON.fromJson(extra, FaceStickerCommerceBean.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.ga.rec1.com2.fac11", "shoscom7stitag", "java/lang/Throwable", ProfileManager.VERSION);
                objFromJson = null;
            }
            FaceStickerCommerceBean faceStickerCommerceBean = (FaceStickerCommerceBean) objFromJson;
            if (faceStickerCommerceBean == null || faceStickerCommerceBean.LIZJ() != 1 || TextUtils.isEmpty(faceStickerCommerceBean.LIZ())) {
                return false;
            }
            return true;
        }
        InterfaceC688630Qt0 interfaceC688630Qt0T02 = t0();
        if (interfaceC688630Qt0T02 == null || (currentSticker = interfaceC688630Qt0T02.getCurrentSticker()) == null) {
            return false;
        }
        return C684820Qmr.LIZ(currentSticker);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        MutableLiveData mutableLiveDataTl;
        C694510R5y c694510R5yU7;
        C694510R5y c694510R5yUh;
        super.onCreate();
        AVPerformance.a.step("av_video_record_init", "RecordCommerceComponent#onCreateStart");
        C1382280lxv.LIZ(this.a, R.id.voj, new C680960Qgd(this.d.rw(), this.h), "RecordCommerceTagScene");
        this.i.observe(this, new AObjectS286S0100000_16(this, 685));
        this.d.RP().observe(this, new AObjectS286S0100000_16(this, 686));
        InterfaceC688630Qt0 interfaceC688630Qt0T0 = t0();
        if (interfaceC688630Qt0T0 != null && (c694510R5yUh = interfaceC688630Qt0T0.uh()) != null) {
            c694510R5yUh.observe(this, new AObjectS286S0100000_16(this, 687));
        }
        InterfaceC688630Qt0 interfaceC688630Qt0T02 = t0();
        if (interfaceC688630Qt0T02 != null && (c694510R5yU7 = interfaceC688630Qt0T02.U7()) != null) {
            c694510R5yU7.observe(this, new AObjectS286S0100000_16(this, 688));
        }
        InterfaceC688720Qt9 interfaceC688720Qt9 = (InterfaceC688720Qt9) this.g.getValue(this, l[1]);
        if (interfaceC688720Qt9 != null && (mutableLiveDataTl = interfaceC688720Qt9.Tl()) != null) {
            mutableLiveDataTl.observe(this, new C513610JyO(new ALambdaS900S0100000_16(this, 1253)));
        }
        if (this.b.LIZLLL(InterfaceC685240QnX.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC685240QnX.class, new ALambdaS900S0100000_16(this, 1252));
        }
    }

    public final void u0() {
        final FaceStickerBean currentSticker;
        boolean zS0 = s0();
        if (this.j && zS0 && this.i.getValue().booleanValue()) {
            final C680960Qgd c680960Qgd = (C680960Qgd) this.a.findSceneByTag("RecordCommerceTagScene");
            if (c680960Qgd != null) {
                InterfaceC688630Qt0 interfaceC688630Qt0T0 = t0();
                LinearLayout linearLayout = null;
                if (interfaceC688630Qt0T0 != null) {
                    currentSticker = interfaceC688630Qt0T0.getCurrentSticker();
                } else {
                    currentSticker = null;
                }
                final C684840Qmt c684840Qmt = new C684840Qmt(currentSticker, this.f.getEditReportModel().getShootWay());
                if (currentSticker != null && C684820Qmr.LIZ(currentSticker)) {
                    Scene parentScene = c680960Qgd.getParentScene();
                    Intrinsics.checkNotNull(parentScene, "null cannot be cast to non-null type com.bytedance.scene.group.GroupScene");
                    ((AbstractC2274651Dts) parentScene).show(c680960Qgd);
                    final FaceStickerCommerceBean faceStickerCommerceBean = currentSticker.getFaceStickerCommerceBean();
                    Intrinsics.checkNotNull(faceStickerCommerceBean);
                    if (c680960Qgd.b != currentSticker.getStickerId()) {
                        CreativeMonitorExperiment.LJII("show_transform_link", new ALambdaS489S0200000_16(currentSticker, c684840Qmt, 411));
                    }
                    c680960Qgd.b = currentSticker.getStickerId();
                    DmtTextView dmtTextView = c680960Qgd.d;
                    if (dmtTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("commerceStickerText");
                        dmtTextView = null;
                    }
                    dmtTextView.setText(faceStickerCommerceBean.LIZ());
                    LinearLayout linearLayout2 = c680960Qgd.c;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("commerceStickerGoods");
                    } else {
                        linearLayout = linearLayout2;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: com.ss.android.ugc.gamora.recorder.commerce.RecordCommerceTagScene$show$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, RecordCommerceTagScene$show$2.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(RecordCommerceTagScene$show$2 recordCommerceTagScene$show$2, View view) {
                            recordCommerceTagScene$show$2.getClass();
                            CreativeMonitorExperiment.LJII("click_transform_link", new ALambdaS489S0200000_16(currentSticker, c684840Qmt, 412));
                            String simpleName = null;
                            if (!C2317371Fga.LJIIJJI.openAdOpenUrl(c680960Qgd.requireActivity(), faceStickerCommerceBean.LIZIZ(), false)) {
                                InterfaceC497700JWz interfaceC497700JWz = C2317371Fga.LJIIJJI;
                                Activity activityRequireActivity = c680960Qgd.requireActivity();
                                C680960Qgd c680960Qgd2 = c680960Qgd;
                                String strLIZLLL = faceStickerCommerceBean.LIZLLL();
                                Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getCommerceStickerWebUrl(...)");
                                String strValueOf = String.valueOf(currentSticker.getStickerId());
                                c680960Qgd2.getClass();
                                if (!TextUtils.isEmpty(strLIZLLL)) {
                                    Uri.Builder builderAppendQueryParameter = Uri.parse(strLIZLLL).buildUpon().appendQueryParameter("enter_from", "commerce_sticker_button");
                                    if (TextUtils.isEmpty(strValueOf)) {
                                        strValueOf = "";
                                    }
                                    strLIZLLL = builderAppendQueryParameter.appendQueryParameter("sticker_id", strValueOf).build().toString();
                                }
                                Intrinsics.checkNotNull(strLIZLLL);
                                interfaceC497700JWz.openAdWebUrl(activityRequireActivity, strLIZLLL, null);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(recordCommerceTagScene$show$2.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.com2.RecordCommerceTagScene$show$2", "com_ss_android_ugc_gamora_recorder_commerce_RecordCommerceTagScene$show$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    return;
                }
                Scene parentScene2 = c680960Qgd.getParentScene();
                Intrinsics.checkNotNull(parentScene2, "null cannot be cast to non-null type com.bytedance.scene.group.GroupScene");
                ((AbstractC2274651Dts) parentScene2).hide(c680960Qgd);
                return;
            }
            return;
        }
        C1382280lxv.LIZIZ(this.a, "RecordCommerceTagScene");
    }

    @Override // X.InterfaceC707070Rhe
    public final void Mh0(float f) {
        this.h.LJFF(Float.valueOf(f));
    }

    public RecordCommerceComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parent;
        this.b = diContainer;
        this.c = this;
        this.d = (InterfaceC684500QmL) diContainer.LJII(null, InterfaceC684500QmL.class);
        this.e = new C680580Qg1(diContainer);
        this.f = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        this.g = new C684810Qmq(diContainer);
        this.h = new DistinctMutableLiveState<>(Float.valueOf(0.0f));
        this.i = new DistinctMutableLiveState<>(Boolean.TRUE);
    }
}
