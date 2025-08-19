package com.ss.android.ugc.aweme.share.qrcode;

import X.AbstractC1069060doj;
import X.C1065070diI;
import X.C1069070dok;
import X.C1088910eKk;
import X.C1088940eKn;
import X.C689430QuI;
import X.C865203Jn;
import X.C903920ZRj;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.qrcode.platform.QrErrorView;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS497S0200000_24;

/* loaded from: classes18.dex */
public final class QrCodePreviewPresenter extends QPresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        DialogFragment dialogFragment;
        C903920ZRj c903920ZRj;
        MutableLiveData<Boolean> mutableLiveData;
        DialogFragment dialogFragment2;
        C903920ZRj c903920ZRj2;
        MutableLiveData<Function2<Integer, Bitmap, Unit>> mutableLiveData2;
        ShareQrcodeConfig shareQrcodeConfigLIZIZ;
        QrCodeDynamicModel dymModel;
        ViewGroup viewGroupLIZ;
        if (!(qModel instanceof C1069070dok)) {
            return;
        }
        C1069070dok c1069070dok = (C1069070dok) qModel;
        if (!(((LinkedHashMap) c1069070dok.j).get(this) instanceof C1088940eKn)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x1_);
        AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
        if (abstractC1069060doj != null && (shareQrcodeConfigLIZIZ = C1088910eKk.LIZIZ(abstractC1069060doj)) != null && (dymModel = shareQrcodeConfigLIZIZ.getDymModel()) != null && (viewGroupLIZ = dymModel.LIZ()) != null && viewGroup != null) {
            viewGroup.addView(viewGroupLIZ);
        }
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.uje);
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(0);
            dmtStatusView.showLoading();
        }
        QrErrorView qrErrorView = (QrErrorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.u_i_res_0x7f0a8b91);
        AbstractC1069060doj abstractC1069060doj2 = c1069070dok.l;
        if (abstractC1069060doj2 != null && (dialogFragment2 = abstractC1069060doj2.LIZLLL) != null && (c903920ZRj2 = (C903920ZRj) C1065070diI.LIZ(c1069070dok, C903920ZRj.class, null)) != null && (mutableLiveData2 = c903920ZRj2.a) != null) {
            mutableLiveData2.observe(dialogFragment2, new C865203Jn(new ALambdaS497S0200000_24(qModel, this, 154)));
        }
        AbstractC1069060doj abstractC1069060doj3 = c1069070dok.l;
        if (abstractC1069060doj3 != null && (dialogFragment = abstractC1069060doj3.LIZLLL) != null && (c903920ZRj = (C903920ZRj) C1065070diI.LIZ(c1069070dok, C903920ZRj.class, null)) != null && (mutableLiveData = c903920ZRj.b) != null) {
            mutableLiveData.observe(dialogFragment, new C865203Jn(new ALambdaS497S0200000_24(dmtStatusView, qrErrorView, 155)));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x1__res_0x7f0a9ceb);
        if (UIUtils.getScreenWidth(getQContext().context()) > C689430QuI.LIZ(360) && UIUtils.getScreenHeight(getQContext().context()) > C689430QuI.LIZ(725)) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return;
            }
        } else {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPivotX(layoutParams.width / 2.0f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPivotY(layoutParams.height);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(0.8f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleY(0.8f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1212504i0.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1212504i0 viewOnClickListenerC1212504i0, View view) {
                String simpleName;
                viewOnClickListenerC1212504i0.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1212504i0.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.QrCodePreviewPresenter$initShareContentLayout$2", "com_ss_android_ugc_aweme_share_qrcode_QrCodePreviewPresenter$initShareContentLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
