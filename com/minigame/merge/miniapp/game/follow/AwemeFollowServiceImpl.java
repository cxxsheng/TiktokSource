package com.minigame.merge.miniapp.game.follow;

import X.C0IZ9;
import X.C1C1M;
import X.C472780IZd;
import X.C473260IaP;
import X.C482310Ip0;
import Y.ADListenerS726S0100000_47;
import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.AwemeFollowService;
import com.minigame.merge.miniapp.game.follow.AwemeFollowServiceImpl;
import com.minigame.merge.miniapp.game.follow.FollowConfirmationDialog;
import com.minigame.merge.miniapp.game.follow.FollowSuccDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class AwemeFollowServiceImpl extends AwemeFollowService {
    public static final C1C1M Companion = new Object() { // from class: X.1C1M
    };
    public static final Lazy<String> sTestSettingsKey$delegate = LazyKt__LazyKt.lazyOf("bdp_awe_follow_experiment");
    public String a;
    public FollowConfirmationDialog accountDialog;
    public String b;
    public final String c;
    public final BdpAppContext context;
    public final String d;
    public Runnable e;
    public final Lazy f;
    public boolean mHasCallback;
    public AwemeFollowService.FollowAwemeOfficialAccountListener mListener;
    public Runnable resultRunnable;

    public final Runnable getCallbackRunnable() {
        return this.e;
    }

    public final String getMGameId() {
        return this.c;
    }

    public final String getMGameName() {
        return this.d;
    }

    public final Dialog getLoadingDialog() {
        return (Dialog) this.f.getValue();
    }

    public final AwemeFollowService.FollowAwemeOfficialAccountListener getMListener() {
        AwemeFollowService.FollowAwemeOfficialAccountListener followAwemeOfficialAccountListener = this.mListener;
        if (followAwemeOfficialAccountListener != null) {
            return followAwemeOfficialAccountListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mListener");
        return null;
    }

    public final void setCallbackRunnable(Runnable runnable) {
        this.e = runnable;
    }

    public final void setMListener(AwemeFollowService.FollowAwemeOfficialAccountListener followAwemeOfficialAccountListener) {
        Intrinsics.checkNotNullParameter(followAwemeOfficialAccountListener, "<set-?>");
        this.mListener = followAwemeOfficialAccountListener;
    }

    public final void showFollowSuccessDialog(final Activity activity) {
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.05aV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                Resources resources;
                Activity currentActivity = this.a.context.getCurrentActivity();
                if (currentActivity == null || (resources = currentActivity.getResources()) == null || (string = resources.getString(R.string.__res_0x7f115882)) == null) {
                    string = "";
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new FollowSuccDialog(activity, string, 800L));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeFollowServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.c = context.getAppInfo().getAppId();
        this.d = context.getAppInfo().getAppName();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 409));
    }

    public final void LIZ(Activity activity, FollowAwemeModel followAwemeModel) {
        ((AwemeService) this.context.getService(AwemeService.class)).openAwemeUserProfile(activity, followAwemeModel.getUid(), followAwemeModel.getSecUid(), true, new FollowAwemeCallback() { // from class: X.1C1G
            @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
            public final void onFollowAwemeResult(Boolean bool) {
                String str;
                BdpAppContext bdpAppContext = this.LIZ.context;
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    str = "success_by_profile";
                } else {
                    str = "unfollowed";
                }
                C482310Ip0.LJIIIZ(bdpAppContext, str);
                AwemeFollowService.FollowAwemeOfficialAccountListener mListener = this.LIZ.getMListener();
                if (!this.LIZ.mHasCallback) {
                    bool = null;
                }
                mListener.onSuccess(bool);
            }

            @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
            public final void onFailure(int i, String str) {
                C482310Ip0.LJIIIZ(this.LIZ.context, "fail");
                AwemeFollowServiceImpl awemeFollowServiceImpl = this.LIZ;
                if (awemeFollowServiceImpl.mHasCallback) {
                    AwemeFollowService.FollowAwemeOfficialAccountListener mListener = awemeFollowServiceImpl.getMListener();
                    if (str == null) {
                        str = "unknown";
                    }
                    mListener.onFailure(str);
                    return;
                }
                awemeFollowServiceImpl.getMListener().onSuccess(null);
            }
        });
    }

    public final void followAwemeAccountForDialog(Activity activity, final Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        if (bdpAwemeService != null) {
            String str = this.a;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUid");
                str = null;
            }
            String str2 = this.b;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSecUid");
                str2 = null;
            }
            bdpAwemeService.followAwemeAccountWithOutJump(str, str2, 1, -1, -1, null, -1, null, new BdpAwemeService.FollowStatusListener() { // from class: X.1C1L
                @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.FollowStatusListener
                public final void onFollow(int i) {
                    final boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    final AwemeFollowServiceImpl awemeFollowServiceImpl = this.LIZ;
                    awemeFollowServiceImpl.resultRunnable = new Runnable() { // from class: X.1C1K
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str3;
                            Boolean boolValueOf;
                            BdpAppContext bdpAppContext = awemeFollowServiceImpl.context;
                            if (z) {
                                str3 = "success_by_follow";
                            } else {
                                str3 = "unfollowed";
                            }
                            C482310Ip0.LJIIIZ(bdpAppContext, str3);
                            AwemeFollowService.FollowAwemeOfficialAccountListener mListener = awemeFollowServiceImpl.getMListener();
                            if (awemeFollowServiceImpl.mHasCallback) {
                                boolValueOf = Boolean.valueOf(z);
                            } else {
                                boolValueOf = null;
                            }
                            mListener.onSuccess(boolValueOf);
                        }
                    };
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.valueOf(z));
                    }
                }
            }, this.c);
        }
    }

    public final void openAwemeUserProfileFromDialog(Activity activity, FollowAwemeModel awemeModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        ((AwemeService) this.context.getService(AwemeService.class)).openAwemeUserProfile(activity, awemeModel.getUid(), awemeModel.getSecUid(), true, new FollowAwemeCallback() { // from class: com.minigame.merge.miniapp.game.follow.AwemeFollowServiceImpl.openAwemeUserProfileFromDialog.1
            @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
            public final void onFollowAwemeResult(final Boolean bool) {
                final AwemeFollowServiceImpl awemeFollowServiceImpl = AwemeFollowServiceImpl.this;
                awemeFollowServiceImpl.resultRunnable = new Runnable() { // from class: X.1C1H
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        Boolean bool2;
                        BdpAppContext bdpAppContext = awemeFollowServiceImpl.context;
                        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                            str = "success_by_profile";
                        } else {
                            str = "unfollowed";
                        }
                        C482310Ip0.LJIIIZ(bdpAppContext, str);
                        AwemeFollowService.FollowAwemeOfficialAccountListener mListener = awemeFollowServiceImpl.getMListener();
                        if (awemeFollowServiceImpl.mHasCallback) {
                            bool2 = bool;
                        } else {
                            bool2 = null;
                        }
                        mListener.onSuccess(bool2);
                    }
                };
                BdpPool.runOnMain(new ALambdaS572S0200000_47(awemeFollowServiceImpl, bool, 33));
            }

            @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
            public final void onFailure(int i, final String str) {
                final AwemeFollowServiceImpl awemeFollowServiceImpl = AwemeFollowServiceImpl.this;
                awemeFollowServiceImpl.resultRunnable = new Runnable() { // from class: X.1C1I
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C482310Ip0.LJIIIZ(awemeFollowServiceImpl.context, "fail");
                        AwemeFollowServiceImpl awemeFollowServiceImpl2 = awemeFollowServiceImpl;
                        if (awemeFollowServiceImpl2.mHasCallback) {
                            AwemeFollowService.FollowAwemeOfficialAccountListener mListener = awemeFollowServiceImpl2.getMListener();
                            String str2 = str;
                            if (str2 == null) {
                                str2 = "unknown";
                            }
                            mListener.onFailure(str2);
                            return;
                        }
                        awemeFollowServiceImpl2.getMListener().onSuccess(null);
                    }
                };
            }
        });
    }

    public final void showToastDialog(final Activity activity, final String str, final long j) {
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.05aU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activity2 = activity;
                if (activity2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new FollowSuccDialog(activity2, str, j));
                }
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.AwemeFollowService
    public void followAwemeOfficialAccount(final Activity activity, final FollowAwemeModel awemeModel, AwemeFollowService.FollowAwemeOfficialAccountListener listener) {
        int iOptInt;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = awemeModel.getUid();
        this.b = awemeModel.getSecUid();
        this.mHasCallback = awemeModel.getHasFollowedCallback();
        setMListener(listener);
        BdpAppContext bdpAppContext = this.context;
        String str = this.c;
        String str2 = this.d;
        int i = C482310Ip0.LIZIZ;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_account_follow_click", bdpAppContext, null, null);
        c473260IaPLIZ.LIZ.kv("_param_for_special", "micro_game");
        c473260IaPLIZ.LIZ.kv("mp_id", str);
        c473260IaPLIZ.LIZ.kv("mp_name", str2);
        c473260IaPLIZ.LIZ();
        Companion.getClass();
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(sTestSettingsKey$delegate.getValue());
        if (jSONObjectLIZIZ != null && (iOptInt = jSONObjectLIZIZ.optInt("type")) != 0) {
            if (iOptInt != 1) {
                if (iOptInt != 2) {
                    LIZ(activity, awemeModel);
                    return;
                } else {
                    final BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
                    bdpAwemeService.getAwemeOfficialAccountInfo(awemeModel.getUid(), awemeModel.getSecUid(), new BdpAwemeService.GetAwemeOfficialAccountInfoListener() { // from class: X.1C1E
                        @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.GetAwemeOfficialAccountInfoListener
                        public final void onResponse(BdpAwemeService.AwemeOfficialAccountInfo awemeOfficialAccountInfo) {
                            Boolean bool = null;
                            if (awemeOfficialAccountInfo != null) {
                                AwemeFollowServiceImpl awemeFollowServiceImpl = this.LIZ;
                                BdpAppContext bdpAppContext2 = awemeFollowServiceImpl.context;
                                Boolean bool2 = Boolean.TRUE;
                                C482310Ip0.LJIIIIZZ(bdpAppContext2, awemeFollowServiceImpl.getMGameId(), this.LIZ.getMGameName(), Boolean.valueOf(awemeOfficialAccountInfo.mHasFollowed));
                                if (awemeOfficialAccountInfo.mHasFollowed) {
                                    this.LIZ.showFollowSuccessDialog(activity);
                                    C482310Ip0.LJIIIZ(this.LIZ.context, "success");
                                    AwemeFollowService.FollowAwemeOfficialAccountListener mListener = this.LIZ.getMListener();
                                    if (this.LIZ.mHasCallback) {
                                        bool = bool2;
                                    }
                                    mListener.onSuccess(bool);
                                    return;
                                }
                                BdpAwemeService bdpAwemeService2 = bdpAwemeService;
                                String uid = awemeModel.getUid();
                                String secUid = awemeModel.getSecUid();
                                final AwemeFollowServiceImpl awemeFollowServiceImpl2 = this.LIZ;
                                final Activity activity2 = activity;
                                bdpAwemeService2.followAwemeAccountWithOutJump(uid, secUid, 1, -1, -1, null, -1, null, new BdpAwemeService.FollowStatusListener() { // from class: X.1C1F
                                    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.FollowStatusListener
                                    public final void onFollow(int i2) {
                                        boolean z;
                                        String str3;
                                        Boolean boolValueOf;
                                        if (i2 != 1 && i2 != 2) {
                                            z = false;
                                        } else {
                                            z = true;
                                            awemeFollowServiceImpl2.showFollowSuccessDialog(activity2);
                                        }
                                        BdpAppContext bdpAppContext3 = awemeFollowServiceImpl2.context;
                                        if (z) {
                                            str3 = "success";
                                        } else {
                                            str3 = "fail";
                                        }
                                        C482310Ip0.LJIIIZ(bdpAppContext3, str3);
                                        AwemeFollowService.FollowAwemeOfficialAccountListener mListener2 = awemeFollowServiceImpl2.getMListener();
                                        if (awemeFollowServiceImpl2.mHasCallback) {
                                            boolValueOf = Boolean.valueOf(z);
                                        } else {
                                            boolValueOf = null;
                                        }
                                        mListener2.onSuccess(boolValueOf);
                                    }
                                }, awemeFollowServiceImpl2.getMGameId());
                                return;
                            }
                            C482310Ip0.LJIIIZ(this.LIZ.context, "fail");
                            AwemeFollowServiceImpl awemeFollowServiceImpl3 = this.LIZ;
                            if (awemeFollowServiceImpl3.mHasCallback) {
                                awemeFollowServiceImpl3.getMListener().onFailure("can't get official account info.");
                            } else {
                                awemeFollowServiceImpl3.getMListener().onSuccess(null);
                            }
                        }
                    });
                    return;
                }
            }
            BdpAwemeService bdpAwemeService2 = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
            BdpPool.runOnMain(new ALambdaS878S0100000_47(this, 135));
            if (bdpAwemeService2 == null) {
                return;
            }
            bdpAwemeService2.getAwemeOfficialAccountInfo(awemeModel.getUid(), awemeModel.getSecUid(), new BdpAwemeService.GetAwemeOfficialAccountInfoListener() { // from class: com.minigame.merge.miniapp.game.follow.AwemeFollowServiceImpl$followAwemeAccountWithConfirmation$2
                @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.GetAwemeOfficialAccountInfoListener
                public final void onResponse(final BdpAwemeService.AwemeOfficialAccountInfo awemeOfficialAccountInfo) {
                    BdpPool.runOnMain(new ALambdaS878S0100000_47(this.LIZ, 136));
                    if (awemeOfficialAccountInfo != null) {
                        AwemeFollowServiceImpl awemeFollowServiceImpl = this.LIZ;
                        C482310Ip0.LJIIIIZZ(awemeFollowServiceImpl.context, awemeFollowServiceImpl.getMGameId(), this.LIZ.getMGameName(), Boolean.valueOf(awemeOfficialAccountInfo.mHasFollowed));
                        final AwemeFollowServiceImpl awemeFollowServiceImpl2 = this.LIZ;
                        final Activity activity2 = activity;
                        final FollowAwemeModel followAwemeModel = awemeModel;
                        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.1C12
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AwemeFollowServiceImpl awemeFollowServiceImpl3 = awemeFollowServiceImpl2;
                                Activity activity3 = activity2;
                                BdpAwemeService.AwemeOfficialAccountInfo awemeOfficialAccountInfo2 = awemeOfficialAccountInfo;
                                awemeFollowServiceImpl3.accountDialog = new FollowConfirmationDialog(activity3, awemeOfficialAccountInfo2.mName, awemeOfficialAccountInfo2.mAvatar, Boolean.valueOf(awemeOfficialAccountInfo2.mHasFollowed), awemeFollowServiceImpl2, followAwemeModel);
                                final boolean z = awemeOfficialAccountInfo.mHasFollowed;
                                final AwemeFollowServiceImpl awemeFollowServiceImpl4 = awemeFollowServiceImpl2;
                                awemeFollowServiceImpl4.resultRunnable = new Runnable() { // from class: X.1C1J
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str3;
                                        Boolean boolValueOf;
                                        BdpAppContext bdpAppContext2 = awemeFollowServiceImpl4.context;
                                        if (z) {
                                            str3 = "success_by_follow";
                                        } else {
                                            str3 = "unfollowed";
                                        }
                                        C482310Ip0.LJIIIZ(bdpAppContext2, str3);
                                        AwemeFollowService.FollowAwemeOfficialAccountListener mListener = awemeFollowServiceImpl4.getMListener();
                                        if (awemeFollowServiceImpl4.mHasCallback) {
                                            boolValueOf = Boolean.valueOf(z);
                                        } else {
                                            boolValueOf = null;
                                        }
                                        mListener.onSuccess(boolValueOf);
                                    }
                                };
                                FollowConfirmationDialog followConfirmationDialog = awemeFollowServiceImpl4.accountDialog;
                                if (followConfirmationDialog != null) {
                                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(followConfirmationDialog, new ADListenerS726S0100000_47(awemeFollowServiceImpl4, 0));
                                }
                                FollowConfirmationDialog followConfirmationDialog2 = awemeFollowServiceImpl2.accountDialog;
                                if (followConfirmationDialog2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(followConfirmationDialog2);
                                }
                                AwemeFollowServiceImpl awemeFollowServiceImpl5 = awemeFollowServiceImpl2;
                                BdpAppContext bdpAppContext2 = awemeFollowServiceImpl5.context;
                                String mGameId = awemeFollowServiceImpl5.getMGameId();
                                String mGameName = awemeFollowServiceImpl2.getMGameName();
                                int i2 = C482310Ip0.LIZIZ;
                                C473260IaP c473260IaPLIZ2 = C0IZ9.LIZ("mp_account_follow_popup_show", bdpAppContext2, null, null);
                                c473260IaPLIZ2.LIZ.kv("_param_for_special", "micro_game");
                                c473260IaPLIZ2.LIZ.kv("mp_id", mGameId);
                                c473260IaPLIZ2.LIZ.kv("mp_name", mGameName);
                                c473260IaPLIZ2.LIZ();
                            }
                        });
                        return;
                    }
                    C482310Ip0.LJIIIZ(this.LIZ.context, "fail");
                    AwemeFollowServiceImpl awemeFollowServiceImpl3 = this.LIZ;
                    if (awemeFollowServiceImpl3.mHasCallback) {
                        awemeFollowServiceImpl3.getMListener().onFailure("can't get official account info.");
                    } else {
                        awemeFollowServiceImpl3.getMListener().onSuccess(null);
                    }
                }
            });
            return;
        }
        LIZ(activity, awemeModel);
    }
}
