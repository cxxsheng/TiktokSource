package com.minigame.merge.miniapp.exit.popup;

import X.C0JBW;
import X.C0XNL;
import X.C482310Ip0;
import X.InterfaceC492240JBz;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.entity.SubscribeMsgError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.minigame.merge.miniapp.subscribe.SubscribeMsgService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class SubscribeGameDialog extends BdpDialogFragment {
    public final BdpAppContext bdpContext;
    public final int exitType;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        View view = getView();
        if (view instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
        }
        super.onDestroyView();
        BdpLogger.d("SubcribeGameDialog", "onDestroyView.");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.mgl_i_full_screen_dialog);
    }

    public final void showDialog(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        show(activity.getSupportFragmentManager(), (String) null);
    }

    public final void setToast(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Activity currentActivity = this.bdpContext.getCurrentActivity();
        if (currentActivity != null) {
            DuxToast.showText(currentActivity, text, 17, 0, 0, 0, 1);
        }
    }

    public SubscribeGameDialog(BdpAppContext bdpContext, int i) {
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        this.bdpContext = bdpContext;
        this.exitType = i;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window2;
        Window window3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = null;
        if (dialog != null && (window3 = dialog.getWindow()) != null) {
            attributes = window3.getAttributes();
        }
        if (this.bdpContext.getAppInfo().isLandScape()) {
            if (attributes != null) {
                attributes.width = (int) UIUtils.dip2Px(getContext(), 375.0f);
                attributes.height = -2;
                attributes.gravity = 80;
            }
        } else if (attributes != null) {
            attributes.width = -1;
            attributes.height = -2;
            attributes.gravity = 80;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setAttributes(attributes);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvj);
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions("https://lf9-mg-developer.dailygn.com/obj/minigame-developer-public/static/images/exit_popup/mgl_m_subcribe_background.png");
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0JBa
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
            }
        });
        bdpLoadImageOptions.fitXY();
        bdpLoadImageOptions.into(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.bdpContext.getCurrentActivity(), bdpLoadImageOptions);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvi);
        BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions("https://lf9-mg-developer.dailygn.com/obj/minigame-developer-public/static/images/exit_popup/mgl_m_recommend_background3.png");
        bdpLoadImageOptions2.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0JBb
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
            }
        });
        bdpLoadImageOptions2.fitXY();
        bdpLoadImageOptions2.into(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.bdpContext.getCurrentActivity(), bdpLoadImageOptions2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qxr), new ACListenerS40S0100000_2(this, 1214));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qxq), new View.OnClickListener() { // from class: com.minigame.merge.miniapp.exit.popup.SubscribeGameDialog.onViewCreated.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass2.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view2) {
                String simpleName;
                SubscribeMsgService subscribeMsgService = (SubscribeMsgService) SubscribeGameDialog.this.bdpContext.getService(SubscribeMsgService.class);
                C0JBW c0jbw = new C0JBW();
                c0jbw.LIZ = "TPLGameRecall";
                c0jbw.LIZIZ = 2;
                ArrayList arrayList = new ArrayList();
                arrayList.add(c0jbw);
                final SubscribeGameDialog subscribeGameDialog = SubscribeGameDialog.this;
                subscribeMsgService.reportSubscriptions(arrayList, new InterfaceC492240JBz() { // from class: com.minigame.merge.miniapp.exit.popup.SubscribeGameDialog.onViewCreated.2.1
                    @Override // X.InterfaceC492240JBz
                    public void LIZJ(String errMsg) {
                        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                        BdpPool.postMain(new ALambdaS842S0100000_11(subscribeGameDialog, 382));
                        subscribeGameDialog.dismissAllowingStateLoss();
                    }

                    @Override // X.InterfaceC492240JBz
                    public void onInternalError(String errMsg) {
                        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                        BdpPool.postMain(new ALambdaS842S0100000_11(subscribeGameDialog, 381));
                        subscribeGameDialog.dismissAllowingStateLoss();
                    }

                    @Override // X.InterfaceC492240JBz
                    public final void onSuccess(ArrayMap<String, String> arrayMap) {
                        BdpPool.postMain(new ALambdaS842S0100000_11(subscribeGameDialog, 384));
                        subscribeGameDialog.dismissAllowingStateLoss();
                    }

                    @Override // X.InterfaceC492240JBz
                    public void LIZIZ(SubscribeMsgError errorType, String errMsg) {
                        Intrinsics.checkNotNullParameter(errorType, "errorType");
                        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                        BdpPool.postMain(new ALambdaS842S0100000_11(subscribeGameDialog, 383));
                        subscribeGameDialog.dismissAllowingStateLoss();
                    }
                });
                C482310Ip0.LJJIIZI(SubscribeGameDialog.this.bdpContext, "subscribe", "subscribe");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.exi1.po.SubscribeGameDialog$onViewCreated$2", "com_minigame_merge_miniapp_exit_popup_SubscribeGameDialog$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qxs), new ACListenerS40S0100000_2(this, 1215));
        C482310Ip0.LJJIJ(this.bdpContext, "subscribe");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d249e, viewGroup, false);
    }
}
