package com.bytedance.minigame.merge.app.minigame.live.module.prefix;

import X.ActivityC489520J1n;
import X.C0J9U;
import X.C0JJ3;
import X.C0JJS;
import X.C1797280wlH;
import X.C485420Iu1;
import X.C490470J5e;
import X.C491450J8y;
import X.InterfaceC1797330wlM;
import X.InterfaceC1798350wn0;
import X.InterfaceC487020Iwb;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveEventUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveConfigHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.ui.GLiveAgreementDialog;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.activity.OpenSchemaHostStackRelayActivity;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.popup.BdpPopupService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class GLiveVerifyHelper {
    public static final Companion Companion = new Companion();
    public final BdpAppContext ctx;
    public final GameLiveServiceImpl service;

    public static final class Companion {
    }

    public interface VerifiedInfoCallback {
        void onResponse(String str, String str2);
    }

    public final BdpAppContext getCtx() {
        return this.ctx;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    public final void triggerHostLogin(final Function0<Unit> onLogged) {
        Intrinsics.checkNotNullParameter(onLogged, "onLogged");
        C0J9U.LIZIZ(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper.triggerHostLogin.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (GLiveVerifyHelper.this.getService().getMPrepareHelper$minigame_ext_live_stream_release().checkUserInfo()) {
                    BdpLogger.e("GLive.client.m.prefix.verify", "user already logged");
                }
                UserInfoManager userInfoManager = (UserInfoManager) GLiveVerifyHelper.this.getService().getAppContext().getService(UserInfoManager.class);
                FragmentActivity mActivity$minigame_ext_live_stream_release = GLiveVerifyHelper.this.getService().getMActivity$minigame_ext_live_stream_release();
                final Function0<Unit> function0 = onLogged;
                userInfoManager.requestLoginHostClient(mActivity$minigame_ext_live_stream_release, new InterfaceC487020Iwb() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper.triggerHostLogin.1.1
                    @Override // X.InterfaceC487020Iwb
                    public void onLoginUnSupport() {
                        BdpLogger.e("GLive.client.m.prefix.verify", "onLoginUnSupport");
                    }

                    @Override // X.InterfaceC487020Iwb
                    public void onLoginWhenBackground() {
                        BdpLogger.e("GLive.client.m.prefix.verify", "onLoginWhenBackground");
                    }

                    @Override // X.InterfaceC487020Iwb
                    public void onLoginFail(String str) {
                        BdpLogger.e("GLive.client.m.prefix.verify", "onLoginFail");
                    }

                    @Override // X.InterfaceC487020Iwb
                    public void onTriggerHostClientLogin(String str) {
                        BdpLogger.i("GLive.client.m.prefix.verify", "onTriggerHostClientLogin");
                    }

                    @Override // X.InterfaceC487020Iwb
                    public void onLoginSuccess(BdpUserInfo userInfo) {
                        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                        BdpLogger.i("GLive.client.m.prefix.verify", "onLoginSuccess");
                        BdpPool.runOnMain(function0);
                    }
                }, null, false, "");
            }
        });
    }

    public final void fetchGameVerifiedInfo(final VerifiedInfoCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        GameHealthService gameHealthService = (GameHealthService) this.service.getAppContext().getService(GameHealthService.class);
        String str = null;
        if (gameHealthService instanceof AntiAddictionMgr) {
            AntiAddictionMgr antiAddictionMgr = (AntiAddictionMgr) gameHealthService;
            C0JJ3 userInfo$minigame_ext_live_stream_release = this.service.getMPrepareHelper$minigame_ext_live_stream_release().getUserInfo$minigame_ext_live_stream_release();
            if (userInfo$minigame_ext_live_stream_release != null) {
                str = userInfo$minigame_ext_live_stream_release.LJI;
            }
            antiAddictionMgr.requestUserIdentityInfo(str, new InterfaceC1798350wn0() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper.fetchGameVerifiedInfo.1
                @Override // X.InterfaceC1798350wn0
                public final void onResult(final int i, final String str2, final String str3) {
                    final VerifiedInfoCallback verifiedInfoCallback = callback;
                    C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper.fetchGameVerifiedInfo.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i2 = i;
                            if (i2 != 1 && i2 != 2) {
                                verifiedInfoCallback.onResponse(str2, str3);
                            } else {
                                verifiedInfoCallback.onResponse(null, null);
                            }
                        }
                    }, true);
                }
            });
            return;
        }
        callback.onResponse(null, null);
    }

    public final void showLiveAgreement(final Function1<? super Boolean, Unit> onAgreeListener) {
        final FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(onAgreeListener, "onAgreeListener");
        BdpLogger.i("GLive.client.m.prefix.verify", "showLiveAgreement");
        Activity currentActivity = this.ctx.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            final GLiveAgreementDialog gLiveAgreementDialog = new GLiveAgreementDialog();
            gLiveAgreementDialog.setOnBtnListener(new DialogInterface.OnClickListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper.showLiveAgreement.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    if (i != -3) {
                        if (i != -2) {
                            if (i == -1) {
                                gLiveAgreementDialog.dismissAllowingStateLoss();
                                onAgreeListener.invoke(Boolean.TRUE);
                                GLiveEventUtil.INSTANCE.mpPopupClick(GLiveVerifyHelper.this.getCtx(), "live_agreement", "agree");
                                return;
                            }
                            return;
                        }
                        gLiveAgreementDialog.dismissAllowingStateLoss();
                        onAgreeListener.invoke(Boolean.FALSE);
                        GLiveEventUtil.INSTANCE.mpPopupClick(GLiveVerifyHelper.this.getCtx(), "live_agreement", "cancel");
                        return;
                    }
                    GLiveConfigHelper mCfgHelper$minigame_ext_live_stream_release = GLiveVerifyHelper.this.getService().getMCfgHelper$minigame_ext_live_stream_release();
                    String string = GameSettings.BdpGameLiveConfig.GAME_LIVE_PROTOCOL.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "GAME_LIVE_PROTOCOL.toString()");
                    String string2 = mCfgHelper$minigame_ext_live_stream_release.getString(string, "https://webcast.amemv.com/falcon/webcast_douyin/page/anchor_agreement/index.html?type=fullscreen&title=&hide_more=0&hide_nav_bar=0&hide_status_bar=0&__live_platform__=webcast");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
                    sb.append("://webview?url=");
                    sb.append(string2);
                    String strRelease = StringBuilderCache.release(sb);
                    C490470J5e c490470J5e = new C490470J5e();
                    c490470J5e.LIZLLL = 0;
                    C491450J8y.LJIIIZ(GLiveVerifyHelper.this.getCtx(), fragmentActivity, strRelease, c490470J5e);
                    GLiveEventUtil.INSTANCE.mpPopupClick(GLiveVerifyHelper.this.getCtx(), "live_agreement", "agreement");
                }
            });
            BdpPopupService bdpPopupService = (BdpPopupService) this.ctx.getService(BdpPopupService.class);
            InterfaceC1797330wlM.LLLZZ.getClass();
            bdpPopupService.submit(new C1797280wlH(gLiveAgreementDialog, fragmentActivity, C0JJS.LJII) { // from class: com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper.showLiveAgreement.2
                @Override // X.C1797280wlH
                public void onDialogShow(boolean z) {
                    super.onDialogShow(z);
                    if (z) {
                        GLiveEventUtil.INSTANCE.mpPopupShow(this.getCtx(), "live_agreement");
                    }
                }
            });
        }
    }

    public GLiveVerifyHelper(GameLiveServiceImpl service, BdpAppContext ctx) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.service = service;
        this.ctx = ctx;
    }

    public final void openUserVerify(boolean z, final Function1<? super Boolean, Unit> onVerifiedListener) {
        Intrinsics.checkNotNullParameter(onVerifiedListener, "onVerifiedListener");
        BdpLogger.i("GLive.client.m.prefix.verify", "openUserVerify()");
        IpcCallback ipcCallback = new IpcCallback() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper$openUserVerify$ipcCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super("hostProcess");
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public void onIpcCallback(Bundle bundle) {
                boolean z2;
                if (bundle == null) {
                    BdpLogger.e("GLive.client.ipc.binder.bridge", "openUserVerify failed, host process died");
                    return;
                }
                if (bundle.getInt("live_action_code", -255) == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openUserVerify auth succeed?");
                sb.append(z2);
                BdpLogger.d("GLive.client.ipc.binder.bridge", StringBuilderCache.release(sb));
                onVerifiedListener.invoke(Boolean.valueOf(z2));
            }
        };
        FragmentActivity mActivity$minigame_ext_live_stream_release = this.service.getMActivity$minigame_ext_live_stream_release();
        Intent intent = new Intent(mActivity$minigame_ext_live_stream_release, (Class<?>) OpenSchemaHostStackRelayActivity.class);
        IAppInfo appInfo = this.service.getAppContext().getAppInfo();
        intent.putExtra("from_app_id", appInfo.getAppId());
        intent.putExtra("from_unique_id", this.service.getAppContext().getUniqueId());
        intent.putExtra("live_auth_sync", z);
        intent.putExtra("intent_type", "intent_type_game_live");
        if (mActivity$minigame_ext_live_stream_release instanceof ActivityC489520J1n) {
            intent.putExtra("is_from_app_in_host_stack", ((ActivityC489520J1n) mActivity$minigame_ext_live_stream_release).isInHostStack());
        }
        String strLJIIIZ = C485420Iu1.LJIIIZ("", GameSettings.TT_TMA_SWITCH, GameSettings.TmaSwitch.LAUNCH_FLAG);
        intent.putExtra("launch_flag", strLJIIIZ);
        if (!StringsKt__StringsJVMKt.equals("currentTask", strLJIIIZ, true)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("delay_time", 0);
        intent.putExtra("is_landScape", appInfo.isLandScape());
        intent.putExtra("is_game", appInfo.isGame());
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, ipcCallback);
        BdpPool.runOnAsyncIfMain(new ALambdaS536S0200000_11(mActivity$minigame_ext_live_stream_release, intent, 66));
        GLiveEventUtil.INSTANCE.mpUnCertification(this.service.getAppContext(), z);
    }
}
