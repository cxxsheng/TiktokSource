package com.ss.android.ugc.aweme.servicimpl.aicreation.lora;

import X.AbstractC2274651Dts;
import X.C0GQP;
import X.C0GTL;
import X.C0GTN;
import X.C1244204n7;
import X.C2274291DtI;
import X.C418990GOg;
import X.C420770GVc;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import Y.ACListenerS46S0100000_9;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.AICreationLoraEnterAlbumAction;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.property.AICreationLoraAgreementLink;
import com.ss.android.ugc.aweme.property.AICreationLoraCamera;
import com.ss.android.ugc.aweme.property.AICreationLoraUploadConfig;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.AIGCLoraCameraEffect;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.view.AICreationBottomPanel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class AICreationCreateLoraPanelComponentNew extends UIStateComponent<C0GTN, C0GTL, C1244204n7> implements C0GTN, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final Lazy d;
    public final C680150QfK e;
    public final C680150QfK f;
    public AICreationBottomPanel g;
    public Function0<Unit> h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1244204n7> getSceneActions() {
        return new ALambdaS840S0100000_9(this, 130);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GTL> getDefaultStates() {
        return AFLambdaS305S0000000_9.get$arr$(485);
    }

    public final AICreationLoraBusinessParams s0() {
        return (AICreationLoraBusinessParams) this.e.getValue(this, i[0]);
    }

    public final AICreationLoraMobParams t0() {
        return (AICreationLoraMobParams) this.f.getValue(this, i[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AICreationCreateLoraPanelComponentNew.class, "businessParams", "getBusinessParams()Lcom/ss/android/ugc/aweme/aicreation/lora/model/AICreationLoraBusinessParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AICreationCreateLoraPanelComponentNew.class, "mobParams", "getMobParams()Lcom/ss/android/ugc/aweme/aicreation/lora/model/AICreationLoraMobParams;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(this.b, (Scene) this.d.getValue(), "AICreationCreateLoraPanelNew");
        AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
        String str = (String) AIGCLoraCameraEffect.LIZ.getValue();
        aICreationEffectDownloader.getClass();
        AICreationEffectDownloader.LIZ(str, null);
        AICreationLoraPreDownloader.LIZ.getClass();
        AICreationLoraPreDownloader.LJIIL(AICreationLoraPreDownloader.LIZJ);
        String strLIZ = C418990GOg.LIZ(s0());
        String str2 = s0().a;
        String str3 = t0().a;
        String strLJIIL = t0().g;
        if (strLJIIL == null) {
            strLJIIL = AIGCMobUtils.LJIIL(s0());
        }
        AIGCMobUtils.LJJLJLI(strLIZ, t0().h, str2, str3, strLJIIL, t0().c, t0().d, t0().e, t0().b);
    }

    public final void u0() {
        int iLIZIZ;
        Activity activityLJ = C2274291DtI.LJ(this);
        String str = s0().a;
        Effect effect = s0().c;
        ShortVideoContext shortVideoContext = s0().d;
        String str2 = t0().a;
        String str3 = t0().b;
        if (((Boolean) AICreationLoraCamera.LIZ.getValue()).booleanValue()) {
            iLIZIZ = 1;
        } else {
            iLIZIZ = AICreationLoraUploadConfig.LIZ().LIZIZ();
        }
        new AICreationLoraEnterAlbumAction(activityLJ, str, effect, shortVideoContext, str2, str3, iLIZIZ, AICreationLoraUploadConfig.LIZ().LIZ(), false, s0(), t0(), null, 14336).LIZ();
        C2274291DtI.LJ(this).finish();
    }

    public final void x0() {
        String shootWay;
        EditReportModel editReportModel;
        ShortVideoContext shortVideoContext = s0().d;
        if (shortVideoContext == null || (editReportModel = shortVideoContext.getEditReportModel()) == null || (shootWay = editReportModel.getShootWay()) == null) {
            AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly = s0().e;
            if (aICreationLoraCreatePortraitOnly != null) {
                shootWay = aICreationLoraCreatePortraitOnly.b;
            } else {
                shootWay = null;
            }
        }
        String str = s0().a;
        String str2 = t0().a;
        String str3 = t0().c;
        String str4 = t0().d;
        String str5 = t0().e;
        String str6 = t0().b;
        String strLJIIL = t0().g;
        if (strLJIIL == null) {
            strLJIIL = AIGCMobUtils.LJIIL(s0());
        }
        AIGCMobUtils.LJIJJLI(Integer.valueOf(t0().h), shootWay, str, str2, str3, str4, str5, str6, strLJIIL);
        C0GQP.LIZ(C2274291DtI.LJ(this), s0(), t0());
    }

    public final void z0(Function0<Unit> function0) {
        this.h = function0;
        if (this.g == null) {
            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) C2274291DtI.LJ(this).getString(R.string.__res_0x7f1103cb)).append(C2274291DtI.LJ(this).getString(R.string.__res_0x7f1103cc), new ClickableSpan() { // from class: X.0GTV
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    C2268221DjV.LIZ().LJI().LIZLLL((String) AICreationLoraAgreementLink.LIZ.getValue(), null);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C2274291DtI.LJ(this.a), R.color.__res_0x7f0602f6));
                    ds.setUnderlineText(false);
                }
            }, 33).append((CharSequence) C2274291DtI.LJ(this).getString(R.string.__res_0x7f1103cd));
            AICreationBottomPanel aICreationBottomPanel = new AICreationBottomPanel(C2274291DtI.LJ(this));
            String string = C2274291DtI.LJ(this).getString(R.string.__res_0x7f1103ca);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            aICreationBottomPanel.setTitle(string, null, Boolean.FALSE);
            AppCompatTextView appCompatTextView = new AppCompatTextView(C2274291DtI.LJ(this));
            appCompatTextView.setMovementMethod(LinkMovementMethod.getInstance());
            ViewCompat.enableAccessibleClickableSpanSupport(appCompatTextView);
            appCompatTextView.setText(spannableStringBuilderAppend);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            float f = 24;
            layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            aICreationBottomPanel.setMiddleView(appCompatTextView, layoutParams);
            Context context = aICreationBottomPanel.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(context, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
            String string2 = C2274291DtI.LJ(this).getString(R.string.__res_0x7f110cca);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            duxInfoPanelDoubleBtnActionView.configLeftBtn(string2, new ACListenerS46S0100000_9(this, 17));
            String string3 = C2274291DtI.LJ(this).getString(R.string.__res_0x7f1103b6);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            duxInfoPanelDoubleBtnActionView.configRightBtn(string3, new ACListenerS46S0100000_9(this, 18));
            aICreationBottomPanel.setBottomView(duxInfoPanelDoubleBtnActionView, new FrameLayout.LayoutParams(-1, -2));
            this.g = aICreationBottomPanel;
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(aICreationBottomPanel, new DialogInterface.OnCancelListener() { // from class: X.0GTK
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    String str = this.a.t0().b;
                    String strLJIIL = this.a.t0().g;
                    if (strLJIIL == null) {
                        strLJIIL = AIGCMobUtils.LJIIL(this.a.s0());
                    }
                    AIGCMobUtils.LJJIII(2, str, strLJIIL, this.a.t0().e);
                }
            });
        }
        AICreationBottomPanel aICreationBottomPanel2 = this.g;
        if (aICreationBottomPanel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementConfirmPanel");
            aICreationBottomPanel2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(aICreationBottomPanel2);
        String str = t0().b;
        String strLJIIL = t0().g;
        if (strLJIIL == null) {
            strLJIIL = AIGCMobUtils.LJIIL(s0());
        }
        AIGCMobUtils.LJJIIJ(str, strLJIIL, t0().e, t0().a);
    }

    public AICreationCreateLoraPanelComponentNew(ObjectContainer diContainer, C420770GVc parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.wvs;
        this.c = diContainer;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 129));
        this.e = C680170QfM.LIZ(diContainer, AICreationLoraBusinessParams.class);
        this.f = C680170QfM.LIZ(diContainer, AICreationLoraMobParams.class);
    }
}
