package com.minigame.merge.miniapp.follow;

import X.C1261570ipE;
import X.C488340Iyj;
import X.C818860VxZ;
import X.InterfaceC2162308Sk;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS48S0100000_11;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.follow.MicroGameFollowDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MicroGameFollowDialog extends Dialog {
    public static String TAG = "MicroGameFollowDialog";
    public final BdpAppContext appContext;
    public boolean hasFollowed;
    public boolean isFirstTimeShow;
    public ImageView mAuthImage;
    public InterfaceC2162308Sk mOnClickListener;
    public ImageView mUserAvatarImage;
    public TextView mUserDescTv;
    public C488340Iyj mUserInfo;
    public TextView mUserNameTv;
    public TextView tvConfirm;

    private String getAuthTypeIconUrl(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "" : "https://p3-developer.bytemaimg.com/microapp/app/pic/2f100002ba0f3f2a1a79.png~tplv-1luufz2yep-jpg.jpeg" : "https://p3-developer.bytemaimg.com/microapp/app/pic/vlogo.webp~tplv-1luufz2yep-webp.webp" : "https://p3-developer.bytemaimg.com/microapp/app/pic/3ea40000a242b0178dd2.png~tplv-1luufz2yep-jpg.jpeg";
    }

    public void com_minigame_merge_miniapp_follow_MicroGameFollowDialog__hide$___twin___() {
        super.hide();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_minigame_merge_miniapp_follow_MicroGameFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_minigame_merge_miniapp_follow_MicroGameFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_minigame_merge_miniapp_follow_MicroGameFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_minigame_merge_miniapp_follow_MicroGameFollowDialog__onStop$___twin___() {
        super.onStop();
    }

    private void clearConfirmEvent() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvConfirm, null);
        this.tvConfirm.setClickable(false);
    }

    private void bindConfirmEvent() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvConfirm, new ACListenerS42S0100000_4(this, NitaOptAB.OPEN_ALL));
        this.tvConfirm.setClickable(true);
    }

    public void requestAndSyncFollowState() {
        Chain<NetResult<Boolean>> chainCheckFollowState = ((FollowService) this.appContext.getService(FollowService.class)).checkFollowState();
        chainCheckFollowState.runOnMain();
        chainCheckFollowState.map((ICnCall<NetResult<Boolean>, N>) new ICnCall<NetResult<Boolean>, Object>() { // from class: X.0J8Z
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<Boolean> netResult, Flow flow) {
                Boolean bool = netResult.data;
                if (bool != null) {
                    this.LIZ.hasFollowed = bool.booleanValue();
                    this.LIZ.syncFollowState();
                    return null;
                }
                AppBrandLogger.d(MicroGameFollowDialog.TAG, "requestAndSyncFollowState sync failed");
                return null;
            }
        }).start();
    }

    public void syncFollowState() {
        AppBrandLogger.d(TAG, "syncFollowState:");
        if (this.hasFollowed) {
            showHasfollowedState();
        } else {
            showUnfollowedState();
        }
    }

    private void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.nnp), new ACListenerS48S0100000_11(this, 16));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.nqw), new ACListenerS42S0100000_4(this, 126));
    }

    private void initViews() {
        this.mUserAvatarImage = (ImageView) findViewById(R.id.nmq);
        this.mUserNameTv = (TextView) findViewById(R.id.nrk);
        this.mUserDescTv = (TextView) findViewById(R.id.nq5);
        this.tvConfirm = (TextView) findViewById(R.id.nqw);
        this.mAuthImage = (ImageView) findViewById(R.id.nmr);
    }

    public void com_minigame_merge_miniapp_follow_MicroGameFollowDialog__onStart$___twin___() {
        INVOKESPECIAL_com_minigame_merge_miniapp_follow_MicroGameFollowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        AppBrandLogger.d(TAG, "onstart");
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
        C488340Iyj c488340Iyj = this.mUserInfo;
        if (c488340Iyj == null || TextUtils.isEmpty(c488340Iyj.LIZLLL)) {
            return;
        }
        try {
            authTypeIconUrl = getAuthTypeIconUrl(Integer.valueOf(this.mUserInfo.LIZLLL).intValue());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.fo.mic11", "loaut1tyimg", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable(TAG, "auth type format error", th);
            authTypeIconUrl = null;
        }
        if (TextUtils.isEmpty(authTypeIconUrl) || this.mAuthImage == null) {
            return;
        }
        AppBrandLogger.d(TAG, "loadAuthTypeImg:" + this.mAuthImage);
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(authTypeIconUrl);
        bdpLoadImageOptions.fitXY();
        bdpLoadImageOptions.resize(this.mAuthImage.getWidth(), this.mAuthImage.getHeight());
        bdpLoadImageOptions.into(this.mAuthImage);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_follow_MicroGameFollowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_minigame_merge_miniapp_follow_MicroGameFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(MicroGameFollowDialog microGameFollowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microGameFollowDialog, false);
        }
        microGameFollowDialog.com_minigame_merge_miniapp_follow_MicroGameFollowDialog__hide$___twin___();
    }

    public static void com_minigame_merge_miniapp_follow_MicroGameFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(MicroGameFollowDialog microGameFollowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microGameFollowDialog, true);
        }
        microGameFollowDialog.com_minigame_merge_miniapp_follow_MicroGameFollowDialog__onStart$___twin___();
    }

    public static void com_minigame_merge_miniapp_follow_MicroGameFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(MicroGameFollowDialog microGameFollowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microGameFollowDialog, false);
        }
        microGameFollowDialog.com_minigame_merge_miniapp_follow_MicroGameFollowDialog__onStop$___twin___();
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fo.mic11", "gaut1ty", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable(TAG, "auth info error", e);
            return strOptString;
        }
    }

    private void bindData(Context context) {
        C488340Iyj c488340Iyj = this.mUserInfo;
        if (c488340Iyj != null) {
            this.mUserNameTv.setText(c488340Iyj.LIZIZ);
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

    public MicroGameFollowDialog(Context context, BdpAppContext bdpAppContext, C488340Iyj c488340Iyj, boolean z, InterfaceC2162308Sk interfaceC2162308Sk) {
        super(context, R.style.mgl_i_dialog_concern_guide_custom);
        this.isFirstTimeShow = true;
        this.mUserInfo = c488340Iyj;
        this.mOnClickListener = interfaceC2162308Sk;
        this.hasFollowed = z;
        this.appContext = bdpAppContext;
        setContentView(R.layout.__res_0x7f0d258d);
        setCancelable(false);
        initViews();
        initListener();
    }
}
