package com.bytedance.bdp.app.miniapp.se.follow;

import X.C1261570ipE;
import X.C488330Iyi;
import X.C818860VxZ;
import X.InterfaceC2162208Sj;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS48S0100000_11;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.FollowService;
import com.bytedance.bdp.app.miniapp.se.follow.MicroGameFollowDialog;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.tt.miniapp.AppbrandConstantFlavor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MicroGameFollowDialog extends Dialog {
    public static String TAG = "MicroGameFollowDialog";
    public final BdpAppContext appContext;
    public boolean hasFollowed;
    public boolean isFirstTimeShow;
    public ImageView mAuthImage;
    public InterfaceC2162208Sj mOnClickListener;
    public ImageView mUserAvatarImage;
    public TextView mUserDescTv;
    public C488330Iyi mUserInfo;
    public TextView mUserNameTv;
    public TextView tvConfirm;

    public void com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog__hide$___twin___() {
        super.hide();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog__onStop$___twin___() {
        super.onStop();
    }

    private void clearConfirmEvent() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvConfirm, null);
        this.tvConfirm.setClickable(false);
    }

    private void bindConfirmEvent() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvConfirm, new ACListenerS42S0100000_4(this, 58));
        this.tvConfirm.setClickable(true);
    }

    public void requestAndSyncFollowState() {
        Chain<NetResult<Boolean>> chainCheckFollowState = ((FollowService) this.appContext.getService(FollowService.class)).checkFollowState();
        chainCheckFollowState.runOnMain();
        chainCheckFollowState.map((ICnCall<NetResult<Boolean>, N>) new ICnCall<NetResult<Boolean>, Object>() { // from class: X.0J8Y
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<Boolean> netResult, Flow flow) {
                Boolean bool = netResult.data;
                if (bool != null) {
                    this.LIZ.hasFollowed = bool.booleanValue();
                    this.LIZ.syncFollowState();
                    return null;
                }
                if (!DebugUtil.DEBUGLOG) {
                    return null;
                }
                BdpLogger.d(MicroGameFollowDialog.TAG, "requestAndSyncFollowState sync failed");
                return null;
            }
        }).start(null);
    }

    public void syncFollowState() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(TAG, "syncFollowState:");
        }
        if (this.hasFollowed) {
            showHasfollowedState();
        } else {
            showUnfollowedState();
        }
    }

    private void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.nnp), new ACListenerS48S0100000_11(this, 2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.nqw), new ACListenerS42S0100000_4(this, 57));
    }

    private void initViews() {
        this.mUserAvatarImage = (ImageView) findViewById(R.id.nmq);
        this.mUserNameTv = (TextView) findViewById(R.id.nrk);
        this.mUserDescTv = (TextView) findViewById(R.id.nq5);
        this.tvConfirm = (TextView) findViewById(R.id.nqw);
        this.mAuthImage = (ImageView) findViewById(R.id.nmr);
    }

    public void com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(TAG, "onstart");
        }
        bindData(getContext());
        syncFollowState();
        if (this.isFirstTimeShow) {
            this.isFirstTimeShow = false;
        }
    }

    public void showHasfollowedState() {
        ((GradientDrawable) this.tvConfirm.getBackground()).setAlpha(102);
        this.tvConfirm.setText(getContext().getString(R.string.__res_0x7f115ad9));
        clearConfirmEvent();
    }

    public void showUnfollowedState() {
        ((GradientDrawable) this.tvConfirm.getBackground()).setAlpha(255);
        this.tvConfirm.setText(getContext().getString(R.string.__res_0x7f1159be));
        bindConfirmEvent();
    }

    private void loadAuthTypeImg() {
        String authTypeIconUrl;
        C488330Iyi c488330Iyi = this.mUserInfo;
        if (c488330Iyi == null || TextUtils.isEmpty(c488330Iyi.LIZLLL)) {
            return;
        }
        try {
            authTypeIconUrl = getAuthTypeIconUrl(Integer.valueOf(this.mUserInfo.LIZLLL).intValue());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.fo.mic11", "loaut1tyimg", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e(TAG, "auth type format error", th);
            authTypeIconUrl = null;
        }
        if (TextUtils.isEmpty(authTypeIconUrl) || this.mAuthImage == null) {
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(TAG, "loadAuthTypeImg:" + this.mAuthImage);
        }
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(authTypeIconUrl);
        bdpLoadImageOptions.fitXY();
        bdpLoadImageOptions.resize(this.mAuthImage.getWidth(), this.mAuthImage.getHeight());
        bdpLoadImageOptions.into(this.mAuthImage);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
    }

    private String getAuthTypeIconUrl(int i) {
        return AppbrandConstantFlavor.OpenApi.getFollowUserAuthTypeIconUrl(i);
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(MicroGameFollowDialog microGameFollowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microGameFollowDialog, false);
        }
        microGameFollowDialog.com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog__hide$___twin___();
    }

    public static void com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(MicroGameFollowDialog microGameFollowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microGameFollowDialog, true);
        }
        microGameFollowDialog.com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog__onStart$___twin___();
    }

    public static void com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(MicroGameFollowDialog microGameFollowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microGameFollowDialog, false);
        }
        microGameFollowDialog.com_bytedance_bdp_app_miniapp_se_follow_MicroGameFollowDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            requestAndSyncFollowState();
        }
    }

    private String getAuthType(String str) {
        String strOptString = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            strOptString = new JSONObject(str).optString("auth_type");
            return strOptString;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fo.mic11", "gaut1ty", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e(TAG, "auth info error", e);
            return strOptString;
        }
    }

    private void bindData(Context context) {
        C488330Iyi c488330Iyi = this.mUserInfo;
        if (c488330Iyi != null) {
            this.mUserNameTv.setText(c488330Iyi.LIZIZ);
            this.mUserDescTv.setText(this.mUserInfo.LIZJ);
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.mUserInfo.LIZ);
            bdpLoadImageOptions.fitXY();
            bdpLoadImageOptions.resize(this.mUserAvatarImage.getWidth(), this.mUserAvatarImage.getHeight());
            bdpLoadImageOptions.angle(25.0f);
            bdpLoadImageOptions.into(this.mUserAvatarImage);
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
            loadAuthTypeImg();
        }
    }

    public MicroGameFollowDialog(Context context, BdpAppContext bdpAppContext, C488330Iyi c488330Iyi, boolean z, InterfaceC2162208Sj interfaceC2162208Sj) {
        super(context, R.style.__res_0x7f120971);
        this.isFirstTimeShow = true;
        this.mUserInfo = c488330Iyi;
        this.mOnClickListener = interfaceC2162208Sj;
        this.hasFollowed = z;
        this.appContext = bdpAppContext;
        setContentView(R.layout.__res_0x7f0d24e6);
        setCancelable(false);
        initViews();
        initListener();
    }
}
