package com.ss.android.ugc.aweme.ad.container.profile.delegate;

import X.C1569680qqB;
import X.C19818112Zc;
import X.RunnableC1573850qwu;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.ab.AdLandingPageCommentTabAB;
import com.ss.android.ugc.aweme.ad.comment.depend.AdCommentDependImpl;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.container.profile.delegate.BaseCommentProfileDelegate;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.hybrid.AdFeedbackServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.feed.model.comment.ConvertFeedbackDetailModel;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class BaseCommentProfileDelegate extends BaseProfilePageDelegate {
    public final long LIZJ;
    public final Aweme LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public BDXPageModel LJII;
    public DuxPopupNotice LJIIIIZZ;
    public final TransmitHandler LJIIIZ;
    public RunnableC1573850qwu LJIIJ;

    public abstract void LJIILLIIL();

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LIZLLL() {
        RunnableC1573850qwu runnableC1573850qwu = this.LJIIJ;
        if (runnableC1573850qwu != null) {
            QmiHandler.removeCallbacks2(this.LJIIIZ, runnableC1573850qwu);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate, X.InterfaceC1550750qLe
    public void onBackEvent() {
        this.LJI = true;
        RunnableC1573850qwu runnableC1573850qwu = this.LJIIJ;
        if (runnableC1573850qwu != null) {
            QmiHandler.removeCallbacks2(this.LJIIIZ, runnableC1573850qwu);
        }
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [X.0qwu] */
    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public void LIZ() {
        long convertFeedbackCount;
        AdConvertCommentModel adConvertCommentModel;
        this.LJI = false;
        this.LJFF = false;
        if (AdFeedbackServiceImpl.LJII().LJFF() && this.LJIIIIZZ == null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZLLL);
            if (awemeRawAdLIZIZ != null && (adConvertCommentModel = awemeRawAdLIZIZ.getAdConvertCommentModel()) != null) {
                convertFeedbackCount = adConvertCommentModel.getConvertFeedbackCount();
            } else {
                convertFeedbackCount = 0;
            }
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(this.LIZ.LIZ, NoticeBizProxy.INSTANCE.LIZIZ());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(convertFeedbackCount);
            sb.append("位用户评价过，看看大家怎么说");
            builder.setLeftTitle(StringBuilderCache.release(sb));
            builder.setAnchorView(this.LIZ.LIZJ.invoke());
            builder.setYOffset((int) UIUtils.dip2Px(this.LIZ.LIZ, 46.0f));
            builder.setEnableAutoDismiss(false);
            builder.setOutsideTouchable(true);
            builder.setLeftIconAttrs(AFLambdaS377S0000000_19.get$arr$(274));
            builder.setRightIconAttrs(new ALambdaS886S0100000_2(this, 167));
            builder.setRightTextAttrs(new ALambdaS886S0100000_2(this, 168));
            builder.setUseButtonStyleAtEnd(true);
            this.LJIIIIZZ = builder.build();
            if (this.LJIIJ == null) {
                this.LJIIJ = new Runnable() { // from class: X.0qwu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseCommentProfileDelegate baseCommentProfileDelegate = this.a;
                        if (!baseCommentProfileDelegate.LJFF) {
                            DuxPopupNotice duxPopupNotice = baseCommentProfileDelegate.LJIIIIZZ;
                            if (duxPopupNotice != null) {
                                duxPopupNotice.show();
                            }
                            this.a.LJFF = true;
                            AdFeedbackServiceImpl.LJII().LIZLLL();
                            this.a.LJIIZILJ("othershow", "comment_tip");
                        }
                    }
                };
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final boolean LIZIZ() {
        AwemeRawAd awemeRawAdLIZIZ;
        AdConvertCommentModel adConvertCommentModel;
        double applauseRate;
        BDXPageModel bDXPageModel;
        BooleanParam hideNavBar;
        Activity activity = this.LIZ.LIZ;
        if (!(activity instanceof FragmentActivity)) {
            activity = null;
        }
        if (activity == null) {
            return false;
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LIZLLL);
        if ((awemeRawAdLIZIZ2 != null && !awemeRawAdLIZIZ2.isRealAuthor() && (bDXPageModel = this.LJII) != null && (hideNavBar = bDXPageModel.getHideNavBar()) != null && Intrinsics.areEqual(hideNavBar.getValue(), Boolean.TRUE)) || this.LJFF) {
            return false;
        }
        if (AdLandingPageCommentTabAB.LIZ() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZLLL)) != null && (adConvertCommentModel = awemeRawAdLIZIZ.getAdConvertCommentModel()) != null) {
            ConvertFeedbackDetailModel convertFeedbackDetailModel = adConvertCommentModel.getConvertFeedbackDetailModel();
            if (convertFeedbackDetailModel != null) {
                applauseRate = convertFeedbackDetailModel.getApplauseRate();
            } else {
                applauseRate = 0.0d;
            }
            if (adConvertCommentModel.getConvertFeedbackCount() <= 0 || applauseRate <= 0.5d) {
                return false;
            }
        }
        View viewLJIIIIZZ = AdCommentDependImpl.LJIIJJI().LJIIIIZZ(this.LIZ.LIZ, this.LIZLLL);
        if (viewLJIIIIZZ == null) {
            return false;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).create();
        alertDialogCreate.setView(viewLJIIIIZZ);
        alertDialogCreate.setCancelable(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.ilg);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(alertDialogCreate, this, 292));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.ime);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(alertDialogCreate, this, 293));
        }
        AdFeedbackServiceImpl.LJII().LIZIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = (int) UIUtils.dip2Px(activity, 280.0f);
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        LJIIZILJ("othershow", "comment_popup");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJI(SchemaModelUnion schemaModelUnion) {
        BDXPageModel bDXPageModel;
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        ISchemaModel iSchemaModel = schemaModelUnion.LIZJ;
        if ((iSchemaModel instanceof BDXPageModel) && (bDXPageModel = (BDXPageModel) iSchemaModel) != null) {
            this.LJII = bDXPageModel;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCommentProfileDelegate(C1569680qqB delegateModel) {
        super(delegateModel);
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        this.LJ = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseCommentProfileDelegate_<init>_mHandle");
        this.LJIIIZ = transmitHandler;
        long j = delegateModel.LIZIZ.getLong("ad_id");
        this.LIZJ = j;
        this.LIZLLL = AwemeService.LJIJI().LJIIJJI(String.valueOf(j));
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJIIIIZZ(IKitViewService iKitViewService) {
        int showNoticeSeconds;
        AdConvertCommentModel adConvertCommentModel;
        AwemeRawAd awemeRawAdLIZIZ;
        AdConvertCommentModel adConvertCommentModel2;
        double applauseRate;
        RunnableC1573850qwu runnableC1573850qwu = this.LJIIJ;
        if (runnableC1573850qwu == null || !AdFeedbackServiceImpl.LJII().LJFF()) {
            return;
        }
        if (AdLandingPageCommentTabAB.LIZ() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZLLL)) != null && (adConvertCommentModel2 = awemeRawAdLIZIZ.getAdConvertCommentModel()) != null) {
            ConvertFeedbackDetailModel convertFeedbackDetailModel = adConvertCommentModel2.getConvertFeedbackDetailModel();
            if (convertFeedbackDetailModel != null) {
                applauseRate = convertFeedbackDetailModel.getApplauseRate();
            } else {
                applauseRate = 0.0d;
            }
            if (adConvertCommentModel2.getConvertFeedbackCount() <= 0 || applauseRate <= 0.5d) {
                return;
            }
        }
        if (!this.LJFF && !this.LJI) {
            QmiHandler.removeCallbacks2(this.LJIIIZ, runnableC1573850qwu);
            TransmitHandler transmitHandler = this.LJIIIZ;
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LIZLLL);
            if (awemeRawAdLIZIZ2 != null && (adConvertCommentModel = awemeRawAdLIZIZ2.getAdConvertCommentModel()) != null) {
                showNoticeSeconds = adConvertCommentModel.getShowNoticeSeconds();
            } else {
                showNoticeSeconds = 3;
            }
            transmitHandler.postDelayed(runnableC1573850qwu, showNoticeSeconds * 1000);
        }
    }

    public final void LJIIZILJ(String label, String refer) {
        ConvertFeedbackDetailModel convertFeedbackDetailModel;
        long feedbackCount;
        Object objValueOf;
        AdConvertCommentModel adConvertCommentModel;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZLLL);
        if (awemeRawAdLIZIZ != null && (adConvertCommentModel = awemeRawAdLIZIZ.getAdConvertCommentModel()) != null) {
            convertFeedbackDetailModel = adConvertCommentModel.getConvertFeedbackDetailModel();
        } else {
            convertFeedbackDetailModel = null;
        }
        C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("landing_ad", label, AwemeRawAdExtensions.LIZIZ(this.LIZLLL), refer);
        if (convertFeedbackDetailModel != null) {
            feedbackCount = convertFeedbackDetailModel.getFeedbackCount();
        } else {
            feedbackCount = 0;
        }
        c19818112ZcOnAdEventWithRefer.LIZJ(Long.valueOf(feedbackCount), "feedback_num");
        if (convertFeedbackDetailModel != null) {
            objValueOf = Double.valueOf(convertFeedbackDetailModel.getApplauseRate());
        } else {
            objValueOf = 0;
        }
        c19818112ZcOnAdEventWithRefer.LIZJ(objValueOf, "grade_rate");
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
    }
}
