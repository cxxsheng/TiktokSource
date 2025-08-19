package com.ss.android.ugc.push.permission_dialog.subscribe;

import X.C0HAY;
import X.C0HDD;
import X.C1273204rn;
import X.C15G0;
import X.C15GE;
import X.C15GH;
import X.C15GI;
import X.C2256591DDy;
import X.C447300HZd;
import X.C817760Vvn;
import X.InterfaceC20532515Fw;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushImpl;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager;
import com.ss.android.ugc.push.permission_dialog.PushPermissionGuideResponse;
import com.ss.android.ugc.push.permission_dialog.modelview.PushNoticeAction;
import com.ss.android.ugc.push.permission_dialog.subscribe.SubscribeDialogFragment;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class SubscribeDialogFragment extends BottomSheetDialogFragment implements InterfaceC2256481DDn, SceneInterface {
    public static final C15GH Companion = new Object() { // from class: X.15GH
    };
    public boolean hasReportShow;
    public IPushPermissionGuideData pushGuideParams;
    public InterfaceC20532515Fw requestCallback;
    public SubscribeGuideModel subscribeModel;
    public C15G0 subscribeRequest;

    private final int getLayoutResource() {
        return R.layout.__res_0x7f0d2c2a;
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/push/permission_dialog/subscribe/SubscribeDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SubscribeDialogFragment";
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    private final void notifyDialogShow() throws JSONException {
        C15G0 c15g0 = this.subscribeRequest;
        if (c15g0 != null) {
            C15GE.LJFF(c15g0, "show", "");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws JSONException, NoSuchMethodException, SecurityException {
        super.onResume();
        if (!this.hasReportShow) {
            notifyDialogShow();
            this.hasReportShow = true;
        }
    }

    private final void notifyDialogCancel() throws JSONException {
        C15G0 c15g0 = this.subscribeRequest;
        if (c15g0 != null) {
            C15GE.LJ(c15g0, "cancel", null);
        }
        InterfaceC20532515Fw interfaceC20532515Fw = this.requestCallback;
        if (interfaceC20532515Fw != null) {
            interfaceC20532515Fw.LIZ(1, true);
        }
    }

    public final void notifyDialogClose() {
        C15G0 c15g0 = this.subscribeRequest;
        if (c15g0 != null) {
            C15GE.LJ(c15g0, "close", null);
        }
        InterfaceC20532515Fw interfaceC20532515Fw = this.requestCallback;
        if (interfaceC20532515Fw != null) {
            interfaceC20532515Fw.LIZ(1, true);
        }
        dismissAllowingStateLoss();
    }

    public final void notifyDialogSubscribe() {
        IActivityResult iActivityResult;
        AmeActivity ameActivity;
        if (C0HDD.LIZJ(getContext())) {
            InterfaceC20532515Fw interfaceC20532515Fw = this.requestCallback;
            if (interfaceC20532515Fw != null) {
                interfaceC20532515Fw.LIZ(2, true);
            }
            C15G0 c15g0 = this.subscribeRequest;
            if (c15g0 != null) {
                C15GE.LJ(c15g0, "subscribe", 0);
            }
            dismissAllowingStateLoss();
            return;
        }
        final IPushPermissionGuideData iPushPermissionGuideData = this.pushGuideParams;
        if (iPushPermissionGuideData != null) {
            RequestResultCallback requestResultCallback = new RequestResultCallback() { // from class: X.15GF
                @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                public final void onUserReject() {
                    InterfaceC20532515Fw interfaceC20532515Fw2 = this.requestCallback;
                    if (interfaceC20532515Fw2 != null) {
                        interfaceC20532515Fw2.LIZ(4, true);
                    }
                    this.dismissAllowingStateLoss();
                }

                @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                public final void onUserAgree(boolean z) {
                    InterfaceC20532515Fw interfaceC20532515Fw2 = this.requestCallback;
                    if (interfaceC20532515Fw2 != null) {
                        interfaceC20532515Fw2.LIZ(3, true);
                    }
                    C15GE.LIZ(iPushPermissionGuideData.getEnterFrom(), "modal_view", "open", "default", C15GI.LIZJ(iPushPermissionGuideData, null));
                    this.dismissAllowingStateLoss();
                }

                @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                public final void onRequestResult(boolean z, String str) throws JSONException {
                    JSONObject jSONObject;
                    if (z) {
                        try {
                            jSONObject = new JSONObject(iPushPermissionGuideData.LJJLIIIJILLIZJL());
                            jSONObject.put("target_landing_type", 1);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.sub.SubscribeDialogFragment$notifyDialogSubscribe$2$1", "onRequestResult", "org/json/JSONException", ProfileManager.VERSION);
                            jSONObject = new JSONObject();
                        }
                        C15G0 c15g02 = this.subscribeRequest;
                        if (c15g02 != null) {
                            C15GE.LJ(c15g02, "subscribe", 2);
                        }
                        C15GE.LIZLLL(iPushPermissionGuideData, jSONObject);
                        return;
                    }
                    C15G0 c15g03 = this.subscribeRequest;
                    if (c15g03 != null) {
                        C15GE.LJ(c15g03, "subscribe", 1);
                    }
                    FragmentActivity activity = this.getActivity();
                    if (activity != null) {
                        final SubscribeDialogFragment subscribeDialogFragment = this;
                        final IPushPermissionGuideData iPushPermissionGuideData2 = iPushPermissionGuideData;
                        TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.15GG
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                subscribeDialogFragment.showPushPermissionDialog(iPushPermissionGuideData2);
                                subscribeDialogFragment.dismissAllowingStateLoss();
                            }
                        });
                    }
                }
            };
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("54236930", MapsKt__MapsKt.hashMapOf(TuplesKt.to("show_reason", iPushPermissionGuideData.LJJJIL())), ActivityStack.getValidTopActivity(), (Map<String, ? extends Object>) null);
            if (C15GI.LIZIZ(iPushPermissionGuideData)) {
                CrashlyticsWrapper.log("Push-PermissionDialog", "try show system dialog");
                Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
                if ((topActivity instanceof AmeActivity) && (ameActivity = (AmeActivity) topActivity) != null) {
                    ameActivity.putAmeActivityResultListener("callback_system_notification", new AmeSSActivity.IOnActivityResultListener() { // from class: X.15GS
                        @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
                        public final void onActivityResult(int i, int i2, Intent intent) {
                            C447300HZd.LIZ.LJ(i, i2, intent);
                        }
                    });
                } else {
                    ComponentCallbacks2 topActivity2 = ActivityLifecycleObserver.getIns().getTopActivity();
                    if ((topActivity2 instanceof IActivityResult) && (iActivityResult = (IActivityResult) topActivity2) != null) {
                        iActivityResult.setActivityResultListener(new ActivityResultListener() { // from class: X.15GT
                            @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
                            public final boolean onActivityResult(int i, int i2, Intent intent) {
                                C447300HZd.LIZ.LJ(i, i2, intent);
                                return false;
                            }
                        });
                    }
                }
                PushImpl pushImpl = C447300HZd.LIZ;
                String enterFrom = iPushPermissionGuideData.getEnterFrom();
                pushImpl.getClass();
                PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJIIL(enterFrom, null, true, requestResultCallback);
                return;
            }
            requestResultCallback.onRequestResult(false, "not allow");
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) throws JSONException {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        notifyDialogCancel();
    }

    private final void notifyDialogShowFailed(String str) throws JSONException {
        C15G0 c15g0 = this.subscribeRequest;
        if (c15g0 != null) {
            C15GE.LJFF(c15g0, "show_failed", str);
        }
        InterfaceC20532515Fw interfaceC20532515Fw = this.requestCallback;
        if (interfaceC20532515Fw != null) {
            interfaceC20532515Fw.LIZ(0, false);
        }
        dismissAllowingStateLoss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(true);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public final void showPushPermissionDialog(IPushPermissionGuideData iPushPermissionGuideData) {
        String str;
        if (iPushPermissionGuideData instanceof PushPermissionGuideResponse) {
            C15G0 c15g0 = this.subscribeRequest;
            if (c15g0 != null && (str = c15g0.LIZ) != null) {
                PushPermissionGuideResponse pushPermissionGuideResponse = (PushPermissionGuideResponse) iPushPermissionGuideData;
                pushPermissionGuideResponse.getClass();
                pushPermissionGuideResponse.c = str;
            }
            ((PushPermissionGuideResponse) iPushPermissionGuideData).h = false;
        }
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        DialogFragment dialogFragmentLIZIZ = PushPermissionDialogManager.LIZIZ(iPushPermissionGuideData, null);
        if (dialogFragmentLIZIZ instanceof BasePermissionDialogFragment) {
            ((BasePermissionDialogFragment) dialogFragmentLIZIZ).setRequestCallback(new IPushPermissionRequestCallback() { // from class: X.15Fz
                @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                public final void onPermissionDenied() {
                    InterfaceC20532515Fw interfaceC20532515Fw = this.LIZ.requestCallback;
                    if (interfaceC20532515Fw != null) {
                        interfaceC20532515Fw.LIZ(4, true);
                    }
                }

                @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                public final void onPermissionGranted() {
                    InterfaceC20532515Fw interfaceC20532515Fw = this.LIZ.requestCallback;
                    if (interfaceC20532515Fw != null) {
                        interfaceC20532515Fw.LIZ(3, true);
                    }
                }
            });
        }
        dialogFragmentLIZIZ.show(requireActivity().getSupportFragmentManager(), "PUSH_PERMISSION_GUIDE_DIALOG_TAG");
    }

    private final void initGuideNotice(View view) {
        String pushTitle;
        PushNoticeAction pushAction;
        String imageUrl;
        PushNoticeAction pushAction2;
        PushNoticeAction pushAction3;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u95);
        SubscribeGuideModel subscribeGuideModel = this.subscribeModel;
        String pushContent = null;
        if (subscribeGuideModel != null && (pushAction3 = subscribeGuideModel.getPushAction()) != null) {
            pushTitle = pushAction3.getPushTitle();
        } else {
            pushTitle = null;
        }
        textView.setText(pushTitle);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u8n);
        SubscribeGuideModel subscribeGuideModel2 = this.subscribeModel;
        if (subscribeGuideModel2 != null && (pushAction2 = subscribeGuideModel2.getPushAction()) != null) {
            pushContent = pushAction2.getPushContent();
        }
        textView2.setText(pushContent);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u7__res_0x7f0a8ae6);
        SubscribeGuideModel subscribeGuideModel3 = this.subscribeModel;
        if (subscribeGuideModel3 != null && (pushAction = subscribeGuideModel3.getPushAction()) != null && (imageUrl = pushAction.getImageUrl()) != null) {
            simpleDraweeView.setImageURI(imageUrl);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws JSONException {
        SubscribeGuideModel subscribeGuideModel;
        SubscribeGuideModelWrapper subscribeGuideModelWrapper;
        super.onCreate(bundle);
        IPushPermissionGuideData iPushPermissionGuideData = this.pushGuideParams;
        if (iPushPermissionGuideData != null && (subscribeGuideModelWrapper = (SubscribeGuideModelWrapper) iPushPermissionGuideData.LJJIIJ(SubscribeGuideModelWrapper.class)) != null) {
            subscribeGuideModel = subscribeGuideModelWrapper.getSubscribeGuideModel();
        } else {
            subscribeGuideModel = null;
        }
        this.subscribeModel = subscribeGuideModel;
        if (this.subscribeRequest == null || this.pushGuideParams == null || subscribeGuideModel == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribeRequest=");
            sb.append(this.subscribeRequest);
            sb.append(", pushGuideParams=");
            sb.append(this.pushGuideParams);
            sb.append(", subscribeModel=");
            sb.append(this.subscribeModel);
            CrashlyticsWrapper.log(4, "PushSubscribeGuideDialog", StringBuilderCache.release(sb));
            notifyDialogShowFailed("invalid guide params");
        }
        setStyle(1, R.style.__res_0x7f120655);
    }

    private final void initView(View view) {
        String title;
        String text;
        String strLJFF;
        if (this.subscribeModel == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb9), new ACListenerS40S0100000_2(this, 4480));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sce);
        SubscribeGuideModel subscribeGuideModel = this.subscribeModel;
        String leftBtnText = null;
        if (subscribeGuideModel != null) {
            title = subscribeGuideModel.getTitle();
        } else {
            title = null;
        }
        textView.setText(title);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.scc);
        SubscribeGuideModel subscribeGuideModel2 = this.subscribeModel;
        if (subscribeGuideModel2 != null) {
            text = subscribeGuideModel2.getText();
        } else {
            text = null;
        }
        if (TextUtils.isEmpty(text)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(text);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb__res_0x7f0a7949), new ACListenerS40S0100000_2(this, 4481));
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb__res_0x7f0a794b);
        SubscribeGuideModel subscribeGuideModel3 = this.subscribeModel;
        if (subscribeGuideModel3 == null || (strLJFF = subscribeGuideModel3.getRightBtnText()) == null) {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1163ed);
        }
        textView3.setText(strLJFF);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb8);
        SubscribeGuideModel subscribeGuideModel4 = this.subscribeModel;
        if (subscribeGuideModel4 != null) {
            leftBtnText = subscribeGuideModel4.getLeftBtnText();
        }
        if (TextUtils.isEmpty(leftBtnText)) {
            textView4.setVisibility(8);
        } else {
            textView4.setVisibility(0);
            textView4.setText(leftBtnText);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 4482));
        initGuideNotice(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutResource(), viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void setDialogParams(IPushPermissionGuideData pushGuideParams, C15G0 subscribeRequest, final InterfaceC20532515Fw requestCallback) {
        Intrinsics.checkNotNullParameter(pushGuideParams, "pushGuideParams");
        Intrinsics.checkNotNullParameter(subscribeRequest, "subscribeRequest");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        this.pushGuideParams = pushGuideParams;
        this.subscribeRequest = subscribeRequest;
        this.requestCallback = new InterfaceC20532515Fw(requestCallback) { // from class: X.15Fy
            public final InterfaceC20532515Fw LIZ;

            {
                Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
                this.LIZ = requestCallback;
            }

            @Override // X.InterfaceC20532515Fw
            public final void LIZ(int i, boolean z) {
                if (i == 4) {
                    C15GI.LJIIJ(R.string.__res_0x7f117268);
                }
                this.LIZ.LIZ(i, z);
            }
        };
    }
}
