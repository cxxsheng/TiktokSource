package com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin;

import X.C124M;
import X.C124W;
import X.C12BF;
import X.C12BG;
import X.C12BI;
import X.C12BQ;
import X.C12BV;
import X.C12BW;
import X.C12CK;
import X.C19641411mD;
import X.C197347123a;
import X.C197348123b;
import X.C197349123c;
import X.C19759412Cn;
import X.C2546209rd;
import X.C2546409rf;
import X.C826900WPd;
import X.C962150b2I;
import Y.AConsumerS126S0100000_39;
import android.app.Dialog;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.activity.CGMidShellCMD;
import com.bytedance.gamecp.cloudgame_impl.api.CloudGameLoginInfo;
import com.bytedance.gamecp.cloudgame_impl.api.LoginInfoResponse;
import com.bytedance.gamecp.cloudgame_impl.api.LoginStatus;
import com.bytedance.gamecp.cloudgame_impl.api.LoginType;
import com.bytedance.gamecp.cloudgame_impl.api.TxLoginApi;
import com.bytedance.gamecp.cloudgame_impl.dialog.CGBaseLifecycleDialog;
import com.bytedance.gamecp.cloudgame_impl.dialog.DoubleBallLoadingDialog;
import com.bytedance.gamecp.cloudgame_impl.dialog.TxLoginDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.CGTXLoginBusiness;
import com.bytedance.gamecp.cloudgame_impl.track.TraceTxLoginStepEvent;
import com.bytedance.gamecp.cloudgame_impl.view.AntiAddictionDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS120S1200000_39;
import kotlin.jvm.internal.ALambdaS164S1100000_39;
import kotlin.jvm.internal.ALambdaS165S1200000_39;
import kotlin.jvm.internal.ALambdaS239S1100000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class TxLoginInstance {
    public static Disposable LIZ;

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f A[PHI: r5
      0x000f: PHI (r5v5 java.lang.String) = (r5v0 java.lang.String), (r5v6 java.lang.String) binds: [B:7:0x0009, B:9:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0012 A[PHI: r5 r6
      0x0012: PHI (r5v1 java.lang.String) = (r5v5 java.lang.String), (r5v6 java.lang.String) binds: [B:11:0x0010, B:9:0x000d] A[DONT_GENERATE, DONT_INLINE]
      0x0012: PHI (r6v0 java.lang.String) = (r6v6 java.lang.String), (r6v7 java.lang.String) binds: [B:11:0x0010, B:9:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050 A[PHI: r5 r6
      0x0050: PHI (r5v4 java.lang.String) = (r5v1 java.lang.String), (r5v5 java.lang.String) binds: [B:13:0x0014, B:11:0x0010] A[DONT_GENERATE, DONT_INLINE]
      0x0050: PHI (r6v5 java.lang.String) = (r6v0 java.lang.String), (r6v6 java.lang.String) binds: [B:13:0x0014, B:11:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000b A[PHI: r5
      0x000b: PHI (r5v6 java.lang.String) = (r5v0 java.lang.String), (r5v7 java.lang.String) binds: [B:7:0x0009, B:5:0x0006] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.OpenMicroAppCode LIZLLL(android.content.Context r9, java.lang.String r10, com.bytedance.gamecp.cloudgame_impl.api.LoginType r11, X.C2546409rf r12) {
        /*
            java.lang.String r7 = ""
            if (r12 == 0) goto L8
            java.lang.String r5 = r12.b
            if (r5 != 0) goto Lb
        L8:
            r5 = r7
            if (r12 == 0) goto Lf
        Lb:
            java.lang.String r6 = r12.c
            if (r6 != 0) goto L12
        Lf:
            r6 = r7
            if (r12 == 0) goto L50
        L12:
            java.lang.String r0 = r12.d
            if (r0 == 0) goto L50
            r7 = r0
        L17:
            int r3 = r12.e
        L19:
            com.bytedance.gamecp.cloudgame_impl.api.LoginType r0 = com.bytedance.gamecp.cloudgame_impl.api.LoginType.QQ
            r4 = r11
            if (r4 != r0) goto L45
            X.0zzv r0 = X.C1921680zzv.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L45
            java.lang.String r0 = "dygame://cloud_game/login/callback?type=qq_login"
            java.lang.String r2 = android.net.Uri.encode(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            java.lang.String r0 = "&appPath="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L45:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            r3 = r10
            r2 = r9
            com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.OpenMicroAppCode r0 = LJ(r2, r3, r4, r5, r6, r7, r8)
            return r0
        L50:
            if (r12 != 0) goto L17
            r3 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance.LIZLLL(android.content.Context, java.lang.String, com.bytedance.gamecp.cloudgame_impl.api.LoginType, X.09rf):com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.OpenMicroAppCode");
    }

    public static void LJIIIZ(Context ctx, final String gameId, final String unifiedGameId, final Function1 onLoginSuc, final Function2 onLoginFail) {
        Integer numValueOf;
        int i;
        boolean z;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(unifiedGameId, "unifiedGameId");
        Intrinsics.checkNotNullParameter(onLoginSuc, "onLoginSuc");
        Intrinsics.checkNotNullParameter(onLoginFail, "onLoginFail");
        C124W c124wLIZ = C197349123c.LIZ(gameId);
        if (c124wLIZ != null) {
            c124wLIZ.LJL("dygame_tech_cg_txlogin_auth_start", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "outer")));
        }
        C124M c124mLIZJ = C197348123b.LIZJ(gameId);
        if (c124mLIZJ != null) {
            c124mLIZJ.LJJIII("start_login", null, null, null);
        }
        C962150b2I c962150b2ILIZIZ = C12BF.LIZIZ(gameId);
        C12BQ c12bq = LoginType.Companion;
        if (c962150b2ILIZIZ != null) {
            numValueOf = Integer.valueOf(c962150b2ILIZIZ.LIZIZ);
        } else {
            numValueOf = null;
        }
        c12bq.getClass();
        LoginType loginTypeLIZ = C12BQ.LIZ(numValueOf);
        C124M c124mLIZJ2 = C197348123b.LIZJ(gameId);
        if (c124mLIZJ2 != null) {
            Pair[] pairArr = new Pair[3];
            if (c962150b2ILIZIZ == null) {
                z = true;
            } else {
                z = false;
            }
            pairArr[0] = new Pair("cache_valid", String.valueOf(z));
            pairArr[1] = new Pair("login_type", String.valueOf(loginTypeLIZ.getType()));
            if (c962150b2ILIZIZ != null) {
                lValueOf = Long.valueOf(c962150b2ILIZIZ.LIZ);
            } else {
                lValueOf = null;
            }
            pairArr[2] = new Pair("last_login_time", String.valueOf(lValueOf));
            i = 3;
            c124mLIZJ2.LJJIII("cache_check", MapsKt__MapsKt.mutableMapOf(pairArr), null, null);
        } else {
            i = 3;
        }
        if (loginTypeLIZ != LoginType.UNKNOWN) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preLogin has session ");
            sb.append(loginTypeLIZ);
            C197347123a.LIZLLL("tx_login", StringBuilderCache.release(sb));
            C124W c124wLIZ2 = C197349123c.LIZ(gameId);
            if (c124wLIZ2 != null) {
                Pair[] pairArr2 = new Pair[i];
                pairArr2[0] = TuplesKt.to(Scene.SCENE_SERVICE, "outer");
                pairArr2[1] = TuplesKt.to("from_cache", ProfileManager.VERSION);
                pairArr2[2] = TuplesKt.to("login_type", loginTypeLIZ.getTypeName());
                c124wLIZ2.LJL("dygame_tech_cg_txlogin_auth_suc", MapsKt__MapsKt.mutableMapOf(pairArr2));
            }
            onLoginSuc.invoke(loginTypeLIZ);
            return;
        }
        CGBaseLifecycleDialog.Companion companion = CGBaseLifecycleDialog.Companion;
        CGMidShellCMD cGMidShellCMD = CGMidShellCMD.CMD_TX_LOGIN;
        final C12BW c12bw = null;
        Function1<Context, Unit> function1 = new Function1<Context, Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance$preLogin$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                Context innerCtx = context;
                Intrinsics.checkNotNullParameter(innerCtx, "innerCtx");
                final DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(innerCtx, "");
                doubleBallLoadingDialog.shouldShowBackground(false);
                String str = gameId;
                String str2 = unifiedGameId;
                C12BW c12bw2 = c12bw;
                ALambdaS120S1200000_39 aLambdaS120S1200000_39 = new ALambdaS120S1200000_39(str, (String) onLoginSuc, (Function1<? super LoginType, Unit>) doubleBallLoadingDialog, (Dialog) 11);
                final String str3 = gameId;
                final Function2<LoginFailErrorType, String, Unit> function2 = onLoginFail;
                TxLoginInstance.LJII(innerCtx, str, str2, c12bw2, true, true, false, aLambdaS120S1200000_39, new Function2<LoginFailErrorType, String, Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance$preLogin$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(LoginFailErrorType loginFailErrorType, String str4) {
                        LoginFailErrorType loginStatus = loginFailErrorType;
                        String msg = str4;
                        Intrinsics.checkNotNullParameter(loginStatus, "loginStatus");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C124W c124wLIZ3 = C197349123c.LIZ(str3);
                        if (c124wLIZ3 != null) {
                            c124wLIZ3.LJL("dygame_tech_cg_txlogin_auth_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "outer"), TuplesKt.to("error_code", String.valueOf(loginStatus.getErrorCode())), TuplesKt.to("error_msg", loginStatus.getErrorMsg())));
                        }
                        function2.invoke(loginStatus, msg);
                        doubleBallLoadingDialog.dismiss();
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        };
        companion.getClass();
        CGBaseLifecycleDialog.Companion.LIZ(ctx, cGMidShellCMD, function1);
    }

    public static void LIZ(CGTXLoginBusiness dispose, String gameId, String unifiedGameId, LoginType type, String logId, Function2 result) {
        Intrinsics.checkNotNullParameter(dispose, "dispose");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(unifiedGameId, "unifiedGameId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(result, "result");
        Disposable disposableSubscribe = ((TxLoginApi) C12CK.LIZ().LIZIZ(TxLoginApi.class)).autoLogin(gameId, logId, type.getType(), unifiedGameId).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS164S1100000_39(gameId, (String) result, (Function2<? super Boolean, ? super String, Unit>) 12), 100), new AConsumerS126S0100000_39((Function1) new ALambdaS164S1100000_39(gameId, (String) result, (Function2<? super Boolean, ? super String, Unit>) 13), 100));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        dispose.autoDispose(disposableSubscribe);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e A[PHI: r4
      0x007e: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:25:0x007c, B:23:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.content.Context r10, final java.lang.String r11, final boolean r12, com.bytedance.gamecp.cloudgame_impl.api.LoginInfoResponse r13, java.lang.Boolean r14, final kotlin.jvm.functions.Function0 r15, kotlin.jvm.functions.Function2 r16) {
        /*
            X.09rd r0 = r13.f
            r3 = r15
            if (r0 == 0) goto Le
            boolean r1 = r0.b
            r0 = 1
            if (r1 != r0) goto Le
            r3.invoke()
            return
        Le:
            java.lang.String r1 = "tx_login"
            java.lang.String r0 = "step2 login authorize"
            X.C197347123a.LIZ(r1, r0)
            X.124W r4 = X.C197349123c.LIZ(r11)
            if (r4 == 0) goto L2c
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r1 = "join_mode"
            java.lang.String r0 = "4"
            r2.put(r1, r0)
            java.lang.String r0 = "livesdk_cg_tx_account_bind_authorize_show"
            r4.LJL(r0, r2)
        L2c:
            X.124W r5 = X.C197349123c.LIZ(r11)
            if (r5 == 0) goto L5d
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            com.bytedance.gamecp.cloudgame_impl.track.TraceTxLoginStepEvent r2 = com.bytedance.gamecp.cloudgame_impl.track.TraceTxLoginStepEvent.START_OP_AUTH
            int r0 = r2.getEventType()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "event_type"
            r4.put(r0, r1)
            if (r12 == 0) goto L9c
            java.lang.String r1 = "inner"
        L4a:
            java.lang.String r0 = "scene"
            r4.put(r0, r1)
            java.lang.String r1 = "msg"
            java.lang.String r0 = r2.getDesc()
            r4.put(r1, r0)
            java.lang.String r0 = "dygame_tech_cg_txlogin_event"
            r5.LJL(r0, r4)
        L5d:
            X.124M r2 = X.C197348123b.LIZJ(r11)
            if (r2 == 0) goto L69
            java.lang.String r1 = "start_auth"
            r0 = 0
            r2.LJJIII(r1, r0, r0, r0)
        L69:
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService r2 = r0.getCloudGameService()
            X.09rd r0 = r13.f
            java.lang.String r5 = ""
            if (r0 == 0) goto L7b
            java.lang.String r4 = r0.a
            if (r4 != 0) goto L7e
        L7b:
            r4 = r5
            if (r0 == 0) goto L83
        L7e:
            java.lang.String r0 = r0.c
            if (r0 == 0) goto L83
            r5 = r0
        L83:
            com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance$handleGameAuth$3 r7 = new com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance$handleGameAuth$3
            r7.<init>()
            kotlin.jvm.internal.ALambdaS239S1100000_39 r8 = new kotlin.jvm.internal.ALambdaS239S1100000_39
            r0 = 0
            r1 = r16
            r8.<init>(r11, r1, r0)
            kotlin.jvm.internal.ALambdaS239S1100000_39 r9 = new kotlin.jvm.internal.ALambdaS239S1100000_39
            r0 = 1
            r9.<init>(r11, r1, r0)
            r6 = r14
            r3 = r10
            r2.LJZI(r3, r4, r5, r6, r7, r8, r9)
            return
        L9c:
            java.lang.String r1 = "outer"
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance.LIZIZ(android.content.Context, java.lang.String, boolean, com.bytedance.gamecp.cloudgame_impl.api.LoginInfoResponse, java.lang.Boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2):void");
    }

    public static OpenMicroAppCode LJ(Context context, String gameId, LoginType type, String miniId, String miniPath, String str, Integer num) {
        int iOpenTxQQLogin;
        int iIntValue;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(miniId, "miniId");
        Intrinsics.checkNotNullParameter(miniPath, "miniPath");
        if (context == null) {
            return OpenMicroAppCode.UN_KNOW_FAIL;
        }
        C19641411mD.LIZ(gameId, "cg_tx_login");
        int i = C12BG.LIZIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                iOpenTxQQLogin = OpenMicroAppCode.UN_KNOW_FAIL.getCode();
            } else {
                IHostCloudGameService cloudGameService = HostProxy.getHostService().getCloudGameService();
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                iOpenTxQQLogin = cloudGameService.openTxWechatLogin(context, miniId, miniPath, iIntValue);
            }
        } else {
            iOpenTxQQLogin = HostProxy.getHostService().getCloudGameService().openTxQQLogin(context, miniId, miniPath, str);
        }
        C124W c124wLIZ = C197349123c.LIZ(gameId);
        if (c124wLIZ != null) {
            TraceTxLoginStepEvent traceTxLoginStepEvent = TraceTxLoginStepEvent.LOGIN_JUMP_MINI_APP;
            c124wLIZ.LJL("dygame_tech_cg_txlogin_event", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_type", String.valueOf(traceTxLoginStepEvent.getEventType())), TuplesKt.to("msg", traceTxLoginStepEvent.getDesc()), TuplesKt.to("login_type", type.getTypeName()), TuplesKt.to("error_code", String.valueOf(iOpenTxQQLogin)), TuplesKt.to(MiPushMessage.KEY_EXTRA, miniId)));
        }
        OpenMicroAppCode.Companion.getClass();
        if (iOpenTxQQLogin == -1) {
            int i2 = C12BI.LIZ[type.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    return OpenMicroAppCode.UN_KNOW_FAIL;
                }
                return OpenMicroAppCode.WX_NO_INSTALL;
            }
            return OpenMicroAppCode.QQ_NO_INSTALL;
        }
        for (OpenMicroAppCode openMicroAppCode : OpenMicroAppCode.values()) {
            if (openMicroAppCode.getCode() == iOpenTxQQLogin) {
                return openMicroAppCode;
            }
        }
        return OpenMicroAppCode.UN_KNOW_FAIL;
    }

    public static void LJI(final Context ctx, final String gameId, String unifiedGameId, final LoginType type, final Boolean bool, CGTXLoginBusiness cGTXLoginBusiness, final Function0 function0, final Function2 onJumpFail) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(unifiedGameId, "unifiedGameId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(onJumpFail, "onJumpFail");
        Disposable disposableSubscribe = ((TxLoginApi) C12CK.LIZ().LIZIZ(TxLoginApi.class)).fetchTxLoginInfo(gameId, true, unifiedGameId).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new Function1<C19759412Cn<LoginInfoResponse>, Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance$jumpLogin$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C19759412Cn<LoginInfoResponse> c19759412Cn) {
                final C19759412Cn<LoginInfoResponse> c19759412Cn2 = c19759412Cn;
                Context context = ctx;
                String str = gameId;
                LoginInfoResponse data = c19759412Cn2.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                Boolean bool2 = bool;
                final Context context2 = ctx;
                final String str2 = gameId;
                final LoginType loginType = type;
                final Function0<Unit> function02 = function0;
                final Function2<LoginFailErrorType, String, Unit> function2 = onJumpFail;
                TxLoginInstance.LIZIZ(context, str, true, data, bool2, new Function0<Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance$jumpLogin$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        List<C2546409rf> list;
                        CloudGameLoginInfo cloudGameLoginInfo = c19759412Cn2.LIZIZ.e;
                        C2546409rf c2546409rf = null;
                        if (cloudGameLoginInfo != null && (list = cloudGameLoginInfo.a) != null) {
                            LoginType loginType2 = loginType;
                            Iterator<T> it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                C12BQ c12bq = LoginType.Companion;
                                Integer numValueOf = Integer.valueOf(((C2546409rf) next).a);
                                c12bq.getClass();
                                if (C12BQ.LIZ(numValueOf) == loginType2) {
                                    c2546409rf = next;
                                    break;
                                }
                            }
                            c2546409rf = c2546409rf;
                        }
                        OpenMicroAppCode openMicroAppCodeLIZLLL = TxLoginInstance.LIZLLL(context2, str2, loginType, c2546409rf);
                        if (openMicroAppCodeLIZLLL == OpenMicroAppCode.SUCCESS) {
                            Function0<Unit> function03 = function02;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        } else {
                            function2.invoke(LoginFailErrorType.JUMP_MICRO_APP_FAIL, openMicroAppCodeLIZLLL.getMsg());
                        }
                        return Unit.INSTANCE;
                    }
                }, new ALambdaS976S0100000_39(onJumpFail, (Function2<? super LoginFailErrorType, ? super String, Unit>) 36));
                return Unit.INSTANCE;
            }
        }, 100), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(onJumpFail, (Function2<? super Integer, ? super String, Unit>) 379), 100));
        LIZ = disposableSubscribe;
        if (disposableSubscribe != null) {
            cGTXLoginBusiness.autoDispose(disposableSubscribe);
        }
    }

    public static void LJII(final Context ctx, final String gameId, final String unifiedGameId, C12BW c12bw, final boolean z, final boolean z2, final boolean z3, final Function1 onLoginSuc, final Function2 onLoginFail) {
        String str;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(unifiedGameId, "unifiedGameId");
        Intrinsics.checkNotNullParameter(onLoginSuc, "onLoginSuc");
        Intrinsics.checkNotNullParameter(onLoginFail, "onLoginFail");
        Disposable disposable = LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("step1 login ");
        sb.append(ctx.getClass().getSimpleName());
        C197347123a.LIZ("tx_login", StringBuilderCache.release(sb));
        C124M c124mLIZJ = C197348123b.LIZJ(gameId);
        if (c124mLIZJ != null) {
            Pair[] pairArr = new Pair[1];
            if (z3) {
                str = "inner";
            } else {
                str = "outer";
            }
            pairArr[0] = new Pair("login_from", str);
            c124mLIZJ.LJJIII("request_login_info", MapsKt__MapsKt.mutableMapOf(pairArr), null, null);
        }
        final ALambdaS164S1100000_39 aLambdaS164S1100000_39 = new ALambdaS164S1100000_39(onLoginSuc, (Function1<? super LoginType, Unit>) gameId, (String) 15);
        final ALambdaS239S1100000_39 aLambdaS239S1100000_39 = new ALambdaS239S1100000_39(gameId, (String) onLoginFail, (Function2<? super LoginFailErrorType, ? super String, Unit>) 2);
        Disposable disposableSubscribe = ((TxLoginApi) C12CK.LIZ().LIZIZ(TxLoginApi.class)).fetchTxLoginInfo(gameId, false, unifiedGameId).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new Function1<C19759412Cn<LoginInfoResponse>, Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance$login$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C19759412Cn<LoginInfoResponse> c19759412Cn) {
                String str2;
                boolean z4;
                C2546209rd c2546209rd;
                C19759412Cn<LoginInfoResponse> c19759412Cn2 = c19759412Cn;
                C124M c124mLIZJ2 = C197348123b.LIZJ(gameId);
                if (c124mLIZJ2 != null) {
                    Integer numValueOf = Integer.valueOf(c19759412Cn2.LIZ);
                    RequestError requestError = c19759412Cn2.LJ;
                    String string = null;
                    if (requestError != null) {
                        str2 = requestError.message;
                    } else {
                        str2 = null;
                    }
                    Pair[] pairArr2 = new Pair[2];
                    LoginInfoResponse loginInfoResponse = c19759412Cn2.LIZIZ;
                    if (loginInfoResponse != null) {
                        string = Integer.valueOf(loginInfoResponse.c).toString();
                    }
                    pairArr2[0] = new Pair("login_status", string);
                    LoginInfoResponse loginInfoResponse2 = c19759412Cn2.LIZIZ;
                    if (loginInfoResponse2 != null && (c2546209rd = loginInfoResponse2.f) != null && c2546209rd.b) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    pairArr2[1] = new Pair("is_auth", String.valueOf(z4));
                    c124mLIZJ2.LJJIII("request_login_info_result", MapsKt__MapsKt.mutableMapOf(pairArr2), str2, numValueOf);
                }
                if (!z3) {
                    final Context context = ctx;
                    final String str3 = gameId;
                    final String str4 = unifiedGameId;
                    final boolean z5 = z2;
                    final boolean z6 = z;
                    final boolean z7 = false;
                    LoginInfoResponse data = c19759412Cn2.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(data, "data");
                    final LoginInfoResponse loginInfoResponse3 = data;
                    final Function1<LoginType, Unit> function1 = aLambdaS164S1100000_39;
                    final Function2<LoginFailErrorType, String, Unit> function2 = aLambdaS239S1100000_39;
                    C2546209rd c2546209rd2 = loginInfoResponse3.f;
                    if (c2546209rd2 != null && !c2546209rd2.b) {
                        TxLoginInstance.LIZIZ(context, str3, false, loginInfoResponse3, Boolean.FALSE, new Function0<Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance$handleLoginStatusActionV1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                TxLoginInstance.LIZJ(context, str3, str4, z5, z6, z7, loginInfoResponse3, function1, function2);
                                return Unit.INSTANCE;
                            }
                        }, new ALambdaS976S0100000_39(function2, (Function2<? super LoginFailErrorType, ? super String, Unit>) 35));
                    } else {
                        TxLoginInstance.LIZJ(context, str3, str4, z5, z6, false, loginInfoResponse3, function1, function2);
                    }
                } else {
                    Context context2 = ctx;
                    String str5 = gameId;
                    String str6 = unifiedGameId;
                    boolean z8 = z2;
                    boolean z9 = z;
                    LoginInfoResponse data2 = c19759412Cn2.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    TxLoginInstance.LIZJ(context2, str5, str6, z8, z9, true, data2, onLoginSuc, onLoginFail);
                }
                return Unit.INSTANCE;
            }
        }, 100), new AConsumerS126S0100000_39((Function1) new ALambdaS164S1100000_39(gameId, (String) aLambdaS239S1100000_39, (Function2<? super Boolean, ? super String, Unit>) 14), 100));
        LIZ = disposableSubscribe;
        if (c12bw != null && disposableSubscribe != null) {
            c12bw.autoDispose(disposableSubscribe);
        }
    }

    public static void LIZJ(Context context, String str, String str2, boolean z, boolean z2, boolean z3, LoginInfoResponse loginInfoResponse, Function1 function1, Function2 function2) {
        boolean z4;
        String str3;
        LoginStatus loginStatus;
        C2546409rf c2546409rf;
        String str4;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        String str5;
        C197347123a.LIZ("tx_login", "step3 login status check");
        C124W c124wLIZ = C197349123c.LIZ(str);
        if (c124wLIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TraceTxLoginStepEvent traceTxLoginStepEvent = TraceTxLoginStepEvent.LOGIN_STATUS_REQ;
            linkedHashMap.put("event_type", String.valueOf(traceTxLoginStepEvent.getEventType()));
            if (z3) {
                str5 = "inner";
            } else {
                str5 = "outer";
            }
            linkedHashMap.put(Scene.SCENE_SERVICE, str5);
            linkedHashMap.put("msg", traceTxLoginStepEvent.getDesc());
            linkedHashMap.put("error_code", String.valueOf(loginInfoResponse.c));
            c124wLIZ.LJL("dygame_tech_cg_txlogin_event", linkedHashMap);
        }
        C12BV c12bv = LoginStatus.Companion;
        Integer numValueOf = Integer.valueOf(loginInfoResponse.c);
        c12bv.getClass();
        LoginStatus[] loginStatusArrValues = LoginStatus.values();
        int length = loginStatusArrValues.length;
        int i = 0;
        while (true) {
            z4 = true;
            str3 = null;
            if (i < length) {
                loginStatus = loginStatusArrValues[i];
                int status = loginStatus.getStatus();
                if (numValueOf != null && status == numValueOf.intValue()) {
                    break;
                } else {
                    i++;
                }
            } else {
                loginStatus = LoginStatus.UNKNOWN;
                break;
            }
        }
        int i2 = C12BG.LIZ[loginStatus.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unKnow tx login status ");
                        sb.append(loginInfoResponse.c);
                        C197347123a.LIZJ(StringBuilderCache.release(sb));
                        LoginFailErrorType loginFailErrorType = LoginFailErrorType.UNKNOW;
                        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134c6);
                        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
                        function2.invoke(loginFailErrorType, strLJIIJ);
                        C124M c124mLIZJ = C197348123b.LIZJ(str);
                        if (c124mLIZJ != null) {
                            c124mLIZJ.LJJIII("login_status_unknow", MapsKt__MapsKt.mutableMapOf(new Pair("login_status", String.valueOf(LoginStatus.UNKNOWN.getStatus()))), null, null);
                            return;
                        }
                        return;
                    }
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                        String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f1134ab);
                        Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
                        AntiAddictionDialog antiAddictionDialog = new AntiAddictionDialog(strLJIIJ2);
                        antiAddictionDialog.setContent(C826900WPd.LJIIJ(R.string.__res_0x7f11346e));
                        antiAddictionDialog.setTitle(C826900WPd.LJIIJ(R.string.__res_0x7f11346d));
                        antiAddictionDialog.setOnButtonClickListener(new ALambdaS870S0100000_39(function2, (Function2<? super LoginFailErrorType, ? super String, Unit>) 187));
                        antiAddictionDialog.show(supportFragmentManager, "AntiAddictionDialog");
                    }
                    C124M c124mLIZJ2 = C197348123b.LIZJ(str);
                    if (c124mLIZJ2 == null) {
                        return;
                    }
                    c124mLIZJ2.LJJIII("login_status_unknow", MapsKt__MapsKt.mutableMapOf(new Pair("login_status", String.valueOf(loginStatus.getStatus()))), null, null);
                    return;
                }
                LoginFailErrorType loginFailErrorType2 = LoginFailErrorType.NO_REAL_NAME;
                String strLJIIJ3 = C826900WPd.LJIIJ(R.string.__res_0x7f1134c7);
                Intrinsics.checkNotNullExpressionValue(strLJIIJ3, "getString(...)");
                function2.invoke(loginFailErrorType2, strLJIIJ3);
                if (!z) {
                    return;
                }
                CloudGameLoginInfo cloudGameLoginInfo = loginInfoResponse.e;
                if (cloudGameLoginInfo != null) {
                    c2546409rf = cloudGameLoginInfo.b;
                } else {
                    c2546409rf = null;
                }
                C124M c124mLIZJ3 = C197348123b.LIZJ(str);
                if (c124mLIZJ3 != null) {
                    Pair[] pairArr = new Pair[3];
                    C12BQ c12bq = LoginType.Companion;
                    Integer numValueOf2 = Integer.valueOf(loginInfoResponse.d);
                    c12bq.getClass();
                    pairArr[0] = new Pair("login_type", C12BQ.LIZ(numValueOf2).toString());
                    if (c2546409rf != null) {
                        str4 = c2546409rf.b;
                    } else {
                        str4 = null;
                    }
                    pairArr[1] = new Pair("mini_id", str4);
                    if (c2546409rf != null) {
                        str3 = c2546409rf.c;
                    }
                    pairArr[2] = new Pair("mini_path", str3);
                    c124mLIZJ3.LJJIII("start_tencent_real_name", MapsKt__MapsKt.mutableMapOf(pairArr), null, null);
                }
                OpenMicroAppCode openMicroAppCodeLIZLLL = LIZLLL(context, str, LoginType.WECHAT, c2546409rf);
                OpenMicroAppCode openMicroAppCode = OpenMicroAppCode.WX_NO_INSTALL;
                if (openMicroAppCodeLIZLLL == openMicroAppCode) {
                    ToastUtil.LIZIZ(openMicroAppCode.getMsg(), 0);
                }
                C124M c124mLIZJ4 = C197348123b.LIZJ(str);
                if (c124mLIZJ4 == null) {
                    return;
                }
                Integer numValueOf3 = Integer.valueOf(openMicroAppCodeLIZLLL.getCode());
                String msg = openMicroAppCodeLIZLLL.getMsg();
                Pair[] pairArr2 = new Pair[1];
                if (openMicroAppCodeLIZLLL != OpenMicroAppCode.SUCCESS) {
                    z4 = false;
                }
                pairArr2[0] = new Pair("success", String.valueOf(z4));
                c124mLIZJ4.LJJIII("tencent_real_name_jump_result", MapsKt__MapsKt.mutableMapOf(pairArr2), msg, numValueOf3);
                return;
            }
            if (z2) {
                TxLoginDialog txLoginDialog = new TxLoginDialog(context);
                txLoginDialog.bindJumpInfo(str, str2, loginInfoResponse);
                txLoginDialog.onLoginSuccess(new ALambdaS165S1200000_39(str, (String) loginInfoResponse, (LoginInfoResponse) function1, (Function1<? super LoginType, Unit>) 17));
                txLoginDialog.onLoginStop(function2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(txLoginDialog);
                C124M c124mLIZJ5 = C197348123b.LIZJ(str);
                if (c124mLIZJ5 == null) {
                    return;
                }
                c124mLIZJ5.LJJIII("login_mode_page_show", null, null, null);
                return;
            }
            LoginFailErrorType loginFailErrorType3 = LoginFailErrorType.NO_LOGIN;
            String strLJIIJ4 = C826900WPd.LJIIJ(R.string.__res_0x7f1134c6);
            Intrinsics.checkNotNullExpressionValue(strLJIIJ4, "getString(...)");
            function2.invoke(loginFailErrorType3, strLJIIJ4);
            return;
        }
        C12BQ c12bq2 = LoginType.Companion;
        Integer numValueOf4 = Integer.valueOf(loginInfoResponse.d);
        c12bq2.getClass();
        function1.invoke(C12BQ.LIZ(numValueOf4));
        C124M c124mLIZJ6 = C197348123b.LIZJ(str);
        if (c124mLIZJ6 == null) {
            return;
        }
        c124mLIZJ6.LJJIII("login_status_check_success", null, null, null);
    }
}
