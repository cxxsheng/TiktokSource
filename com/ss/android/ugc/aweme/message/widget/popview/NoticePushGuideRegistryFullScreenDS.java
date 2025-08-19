package com.ss.android.ugc.aweme.message.widget.popview;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C11ED;
import X.C11EK;
import X.InterfaceC19821612aB;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.common.utils.UExKt;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.button.MaterialButton;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discovery.service.DuoshanViewBgSize;
import com.ss.android.ugc.aweme.im.ab.IMMayaColdLaunchPushGuideExp;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.popview.MessagePopViewTrigger;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message.widget.popview.IMMayaNoticePermissionApplyFullScreen;
import com.ss.android.ugc.aweme.message.widget.popview.NoticePushGuideFullScreenRegistryDSKt;
import com.ss.android.ugc.aweme.message.widget.popview.PopupWindowStep;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

@PopViewBusiness(business = "社交")
@PopViewOwner(owner = "zhangmingrui.s1")
@PopViewDescription(description = "多闪-引导打开通知开关弹窗-全屏版本")
/* loaded from: classes33.dex */
public final class NoticePushGuideRegistryFullScreenDS implements InterfaceC19821612aB {
    @Override // X.InterfaceC19821612aB
    public String getId() {
        return "NoticePushGuideRegistryFullScreenDS";
    }

    @Override // X.InterfaceC19821612aB
    public int getPriority() {
        return 100;
    }

    @Override // X.InterfaceC19821612aB
    public C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // X.InterfaceC19821612aB
    public AbstractC19823412aT getCondition() {
        return C11ED.LIZJ;
    }

    @Override // X.InterfaceC19821612aB
    public Trigger getTrigger() {
        return MessagePopViewTrigger.LIZ;
    }

    @Override // X.InterfaceC19821612aB
    public AbstractC856610XcG getTask() {
        return new SimpleCustomPopViewTask() { // from class: X.15Hv
            @Override // X.InterfaceC1022400cbT
            public final boolean canShowBySync(C112J context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (C1865400yX9.LIZIZ(100)) {
                    return true;
                }
                DefaultFlavorService.LIZIZ().LJJIIJ(context);
                return false;
            }

            @Override // X.InterfaceC19820312Zy
            public final void showPopView(C112J context, C856600XcF wrapper) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                if (((Number) IMMayaColdLaunchPushGuideExp.LIZ.getValue()).intValue() == 1) {
                    IMKevaConfig.Companion.getClass();
                    C1750190vXK.LIZ().setDuoshanNoticePushGuideDialogLastShownTime(System.currentTimeMillis());
                    new PopupWindowStep() { // from class: X.15Ir
                        /* JADX WARN: Removed duplicated region for block: B:44:0x00eb  */
                        @Override // com.ss.android.ugc.aweme.message.widget.popview.PopupWindowStep
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final X.C15IS LIZIZ(X.C112J r12, final X.C856600XcF r13) {
                            /*
                                Method dump skipped, instructions count: 388
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C20539815Ir.LIZIZ(X.112J, X.0XcF):X.15IS");
                        }
                    }.LIZ(context, wrapper);
                } else {
                    PopupWindowStep popupWindowStep = new PopupWindowStep() { // from class: X.15Iq
                        @Override // com.ss.android.ugc.aweme.message.widget.popview.PopupWindowStep
                        public final C15IS LIZIZ(C112J context2, final C856600XcF wrapper2) {
                            ConstraintLayout constraintLayout;
                            SimpleDraweeView simpleDraweeView;
                            GenericDraweeHierarchy genericDraweeHierarchy;
                            GenericDraweeHierarchy genericDraweeHierarchy2;
                            TextView textView;
                            TextView textView2;
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Intrinsics.checkNotNullParameter(wrapper2, "wrapper");
                            FragmentActivity fragmentActivityLIZJ = context2.LIZJ();
                            if (fragmentActivityLIZJ == null) {
                                return null;
                            }
                            View viewInflate = LayoutInflater.from(context2.LIZ).inflate(R.layout.__res_0x7f0d1b94, (ViewGroup) null);
                            if (viewInflate instanceof ConstraintLayout) {
                                constraintLayout = (ConstraintLayout) viewInflate;
                            } else {
                                constraintLayout = null;
                            }
                            if (constraintLayout == null) {
                                IMLog2.LJIIJ(IMModuleTag.MAYA_NOTICE_PUSH_SETTING, "GuideWindow: inflate failed", null);
                                IMLog2.LJIIJ(IMModuleTag.MAYA_NOTICE_PUSH_SETTING, "GuideWindow: inflated view is null", null);
                                return null;
                            }
                            IMMayaNoticePermissionApplyFullScreen iMMayaNoticePermissionApplyFullScreen = IMMayaNoticePermissionApplyFullScreen.LIZ;
                            String strLJI = IMMayaNoticePermissionApplyFullScreen.LIZ(iMMayaNoticePermissionApplyFullScreen).LJI();
                            if (strLJI != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.title)) != null) {
                                textView2.setText(strLJI);
                            }
                            String strLJFF = IMMayaNoticePermissionApplyFullScreen.LIZ(iMMayaNoticePermissionApplyFullScreen).LJFF();
                            if (strLJFF != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.uvg)) != null) {
                                textView.setText(strLJFF);
                            }
                            DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.top_image);
                            if (draweeView != null && (genericDraweeHierarchy2 = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                                genericDraweeHierarchy2.setPlaceholderImage(new ColorDrawable(0));
                            }
                            String strLIZIZ = IMMayaNoticePermissionApplyFullScreen.LIZ(iMMayaNoticePermissionApplyFullScreen).LIZIZ();
                            if (strLIZIZ != null) {
                                NoticePushGuideFullScreenRegistryDSKt.LIZIZ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.top_image), strLIZIZ, true);
                            }
                            DraweeView draweeView2 = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.blj);
                            if (draweeView2 != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView2.getHierarchy()) != null) {
                                genericDraweeHierarchy.setPlaceholderImage(new ColorDrawable(-1));
                            }
                            String strLIZ = IMMayaNoticePermissionApplyFullScreen.LIZ(iMMayaNoticePermissionApplyFullScreen).LIZ();
                            if (strLIZ != null) {
                                NoticePushGuideFullScreenRegistryDSKt.LIZIZ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.blj), strLIZ, false);
                            }
                            if (IMMayaNoticePermissionApplyFullScreen.LIZ(iMMayaNoticePermissionApplyFullScreen).LJ() != null) {
                                NoticePushGuideFullScreenRegistryDSKt.LIZ(context2, (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.c_a), "push_video");
                            } else {
                                String strLIZJ = IMMayaNoticePermissionApplyFullScreen.LIZ(iMMayaNoticePermissionApplyFullScreen).LIZJ();
                                if (strLIZJ != null && (simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.c_2_res_0x7f0a1960)) != null) {
                                    simpleDraweeView.setVisibility(0);
                                    NoticePushGuideFullScreenRegistryDSKt.LIZIZ(simpleDraweeView, strLIZJ, false);
                                }
                            }
                            if (IMMayaNoticePermissionApplyFullScreen.LIZ(iMMayaNoticePermissionApplyFullScreen).LIZLLL() != null) {
                                NoticePushGuideFullScreenRegistryDSKt.LIZ(context2, (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.khg), "finger_video");
                            }
                            MaterialButton materialButton = (MaterialButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.hpk);
                            if (materialButton != null) {
                                materialButton.setBackgroundTintList(null);
                                C816960VuV.LIZIZ.LIZIZ(materialButton, DuoshanViewBgSize.DEFAULT);
                            }
                            RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.hpl);
                            if (roundedFrameLayout != null) {
                                roundedFrameLayout.setRadius((int) UExKt.dp(12));
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.hpk);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS926S0100000_42(this, 312));
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.f7c);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS926S0100000_42(this, 313));
                            }
                            PlatformAbility.LIZIZ.getGuidePopupWindow().LJ(true);
                            fragmentActivityLIZJ.getWindow().setStatusBarColor(0);
                            C15IS c15is = new C15IS(constraintLayout);
                            this.LIZ = new WeakReference<>(c15is);
                            c15is.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.15IE
                                @Override // android.widget.PopupWindow.OnDismissListener
                                public final void onDismiss() {
                                    if (this.a.LIZIZ == null) {
                                        PlatformAbility.LIZIZ.getGuidePopupWindow().LJ(false);
                                        wrapper2.LIZIZ();
                                    }
                                }
                            });
                            c15is.setClippingEnabled(false);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c15is, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivityLIZJ.getWindow()), 0, 0, 0);
                            IMKevaConfig.Companion.getClass();
                            C1750190vXK.LIZ().setDuoshanNoticePushGuideDialogLastShownTime(System.currentTimeMillis());
                            DefaultIMOpenPushService.LJIILIIL().LJIIJ("show", "ds_launch_popup_fullscreen");
                            return c15is;
                        }
                    };
                    popupWindowStep.LIZIZ = new PopupWindowStep() { // from class: X.15Ir
                        @Override // com.ss.android.ugc.aweme.message.widget.popview.PopupWindowStep
                        public final C15IS LIZIZ(C112J v, C856600XcF v2) {
                            /*
                                Method dump skipped, instructions count: 388
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C20539815Ir.LIZIZ(X.112J, X.0XcF):X.15IS");
                        }
                    };
                    popupWindowStep.LIZ(context, wrapper);
                }
            }
        };
    }
}
