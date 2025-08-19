package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.C0X5B;
import X.C124W;
import X.C12BF;
import X.C12BN;
import X.C12BO;
import X.C12BQ;
import X.C12BW;
import X.C1478570oTE;
import X.C1921680zzv;
import X.C197347123a;
import X.C197348123b;
import X.C197349123c;
import X.C197407125i;
import X.C461940HxF;
import X.C826900WPd;
import X.C936210aMS;
import X.C962150b2I;
import X.InterfaceC197421125w;
import Y.AConsumerS126S0100000_39;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.gamecp.cloudgame_impl.api.LoginType;
import com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.LoginFailErrorType;
import com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance;
import com.bytedance.gamecp.cloudgame_impl.dialog.DoubleBallLoadingDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameToastController;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.track.TraceTxLoginStepEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CGTXLoginBusiness extends AbstractC197420125v implements C12BW {
    public final /* synthetic */ C0X5B c;
    public DoubleBallLoadingDialog d;
    public LoginType e;
    public LoginFailErrorType f;
    public final TransmitHandler g;
    public boolean h;
    public final Lazy i;
    public final C12BN j;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.c.autoDispose(disposable);
    }

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        LJIIJJI();
        this.c.LIZ();
        Application application = C936210aMS.LIZ;
        if (application != null) {
            application.registerActivityLifecycleCallbacks((C12BO) this.i.getValue());
        }
    }

    public final void LJIIJJI() {
        DoubleBallLoadingDialog doubleBallLoadingDialog = this.d;
        if (doubleBallLoadingDialog != null) {
            doubleBallLoadingDialog.dismiss();
            QmiHandler.removeCallbacks2(this.g, this.j);
            this.d = null;
        }
    }

    public final void LJIILL() {
        Context context;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (context = interfaceC197421125w.context()) != null) {
            if (this.d == null) {
                DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(context, "");
                doubleBallLoadingDialog.shouldShowBackground(false);
                this.d = doubleBallLoadingDialog;
            }
            DoubleBallLoadingDialog doubleBallLoadingDialog2 = this.d;
            if (doubleBallLoadingDialog2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallLoadingDialog2);
            }
        }
    }

    @Override // X.AbstractC197420125v
    public final void LIZLLL() {
        Context context;
        DoubleBallLoadingDialog doubleBallLoadingDialog;
        String strLJIJI;
        boolean z;
        C124W c124wLIZJ;
        CloudGameInternalDataProvider cloudGameInternalDataProvider;
        C124W c124wLIZJ2;
        C124W c124wLIZJ3;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (context = interfaceC197421125w.context()) != null && (doubleBallLoadingDialog = this.d) != null && doubleBallLoadingDialog.isShowing()) {
            InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
            if (interfaceC197421125w2 != null && (c124wLIZJ3 = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("join_mode", "4");
                linkedHashMap.put("bind_type", this.e.getTypeName());
                c124wLIZJ3.LJL("livesdk_cg_tx_llk_back", linkedHashMap);
            }
            InterfaceC197421125w interfaceC197421125w3 = this.a.LIZ;
            if (interfaceC197421125w3 != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
                TraceTxLoginStepEvent traceTxLoginStepEvent = TraceTxLoginStepEvent.LOGIN_REFRESH;
                c124wLIZJ2.LJL("dygame_tech_cg_txlogin_event", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_type", String.valueOf(traceTxLoginStepEvent.getEventType())), TuplesKt.to("msg", traceTxLoginStepEvent.getDesc()), TuplesKt.to(Scene.SCENE_SERVICE, "inner"), TuplesKt.to("login_type", this.e.getTypeName())));
            }
            this.g.postDelayed(this.j, 5000L);
            C197347123a.LIZLLL("CGTXLoginBusiness", "onResume checkLoginResult");
            InterfaceC197421125w interfaceC197421125w4 = this.a.LIZ;
            if (interfaceC197421125w4 == null || (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w4)) == null || (cloudGameInternalDataProvider = c124wLIZJ.d) == null || (strLJIJI = cloudGameInternalDataProvider.LJIJI()) == null) {
                strLJIJI = "";
            }
            String str = this.a.LJJII;
            if (this.f != LoginFailErrorType.NO_REAL_NAME) {
                z = true;
            } else {
                z = false;
            }
            TxLoginInstance.LJII(context, str, strLJIJI, this, false, z, true, new ALambdaS923S0100000_39(this, 389), new ALambdaS976S0100000_39(this, 38));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL() {
        /*
            r18 = this;
            r4 = r18
            com.bytedance.gamecp.cloudgame_impl.dialog.DoubleBallLoadingDialog r0 = r4.d
            r8 = 1
            r3 = 0
            if (r0 == 0) goto Le5
            boolean r0 = r0.isShowing()
            if (r0 != r8) goto Le5
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostAppService r0 = r0.getHostAppService()
            android.app.Activity r14 = r0.getTopActivity()
            X.1258 r0 = r4.a
            java.lang.String r7 = r0.LJJII
            X.125w r0 = r0.LIZ
            if (r0 == 0) goto Lca
            android.content.Context r1 = r0.context()
        L26:
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto Lc7
            android.app.Activity r1 = (android.app.Activity) r1
            if (r1 == 0) goto Lc7
            int r2 = r1.getTaskId()
        L32:
            X.1258 r0 = r4.a
            X.125w r1 = r0.LIZ
            if (r1 == 0) goto Lc4
            java.lang.Class<X.125d> r0 = X.C197402125d.class
            X.129V r0 = r1.LJIJ(r0)
            X.125d r0 = (X.C197402125d) r0
            if (r0 == 0) goto Lc4
            com.bytedance.android.gamecp.base.core.service.depend.GameOrientation r6 = r0.b
        L44:
            X.1258 r0 = r4.a
            com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam r0 = r0.LJJJJ
            if (r0 == 0) goto Lc2
            boolean r0 = r0.LIZIZ()
            if (r0 != r8) goto Lc2
            r5 = 1
        L51:
            java.lang.String r0 = "gameId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            if (r14 == 0) goto Le5
            r1 = 102608(0x190d0, float:1.43784E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r14)
            java.lang.String r4 = "android.permission.REORDER_TASKS"
            if (r0 != 0) goto Lbd
            java.lang.Object[] r15 = new java.lang.Object[r8]
            r15[r3] = r4
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r14, r15)
            if (r0 != 0) goto Lbd
            com.bytedance.helios.statichook.api.HeliosApiHook r10 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r10.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r1 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r1.<init>(r3, r0)
            r9 = 1893648637(0x70dec8fd, float:5.515892E29)
            java.lang.String r8 = java.lang.String.valueOf(r9)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r8)
            r1.proxyCallerToken = r0
            r1.setHashTokenValue(r9)
            r1.psm = r3
            r11 = 102608(0x190d0, float:1.43784E-40)
            java.lang.String r12 = "android/app/Activity"
            java.lang.String r13 = "checkSelfPermission"
            java.lang.String r16 = "int"
            r17 = r1
            com.bytedance.helios.statichook.api.Result r1 = r10.preInvoke(r11, r12, r13, r14, r15, r16, r17)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto Lbd
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        Lac:
            if (r0 != 0) goto Le2
            java.lang.String r0 = "activity"
            java.lang.Object r1 = r14.getSystemService(r0)
            boolean r0 = r1 instanceof android.app.ActivityManager
            if (r0 == 0) goto Le5
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1
            if (r1 == 0) goto Le5
            goto Lcd
        Lbd:
            int r0 = r14.checkSelfPermission(r4)
            goto Lac
        Lc2:
            r5 = 0
            goto L51
        Lc4:
            r6 = 0
            goto L44
        Lc7:
            r2 = 0
            goto L32
        Lca:
            r1 = 0
            goto L26
        Lcd:
            r1.moveTaskToFront(r2, r3)     // Catch: java.lang.Throwable -> Ld1
            goto Le1
        Ld1:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.g.cl.act.clo79"
            java.lang.String r0 = "hotstgaaty"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.gamecp.cloudgame_impl.activity.CloudGameHostMiddleActivity.Companion.LIZJ(r14, r7, r6, r5)
            return
        Le1:
            return
        Le2:
            com.bytedance.gamecp.cloudgame_impl.activity.CloudGameHostMiddleActivity.Companion.LIZJ(r14, r7, r6, r5)
        Le5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.helper.CGTXLoginBusiness.LJIILJJIL():void");
    }

    public static boolean LJIILIIL(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://dummy.com/?");
        sb.append(str);
        return Intrinsics.areEqual(Uri.parse(StringBuilderCache.release(sb)).getQueryParameter("type"), "loginLauncherWithBind");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.12BN] */
    public CGTXLoginBusiness(final AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = new C0X5B();
        this.e = LoginType.UNKNOWN;
        this.f = LoginFailErrorType.UNKNOW;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CGTXLoginBusiness_<init>_mainHandler");
        this.g = transmitHandler;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 197));
        this.i = lazy;
        if (!C1921680zzv.LIZ.getValue().booleanValue()) {
            Disposable disposableSubscribe = C1478570oTE.LIZ().LIZJ(C461940HxF.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 390), 103), new AConsumerS126S0100000_39((Function1) AFLambdaS383S0000000_25.get$arr$(201), 103));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
            Application application = C936210aMS.LIZ;
            if (application != null) {
                application.registerActivityLifecycleCallbacks((C12BO) lazy.getValue());
            }
        }
        this.j = new Runnable() { // from class: X.12BN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DoubleBallLoadingDialog doubleBallLoadingDialog = this.a.d;
                if (doubleBallLoadingDialog != null && doubleBallLoadingDialog.isShowing()) {
                    CloudGameToastController cloudGameToastController = middleWire.LJIJJLI;
                    String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134c6);
                    Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
                    cloudGameToastController.LJIIL(PageSessionHandleDelay.DEFAULT, strLJIIJ);
                    DoubleBallLoadingDialog doubleBallLoadingDialog2 = this.a.d;
                    if (doubleBallLoadingDialog2 != null) {
                        doubleBallLoadingDialog2.dismiss();
                    }
                }
            }
        };
    }

    public final void LJIIL(JSONObject msg) {
        Object objCreateFailure;
        LoginType loginType;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        C124W c124wLIZJ;
        C124W c124wLIZJ2;
        LoginType loginType2;
        C124W c124wLIZJ3;
        C197407125i c197407125iLIZ;
        C124W c124wLIZJ4;
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String message = null;
        try {
            String strOptString = msg.optString("cmd");
            Intrinsics.checkNotNull(strOptString);
            C197347123a.LIZLLL("CGTXLoginBusiness", strOptString);
            String str2 = "inner";
            if (!Intrinsics.areEqual(strOptString, "CMD_LOGIN_REQUEST")) {
                if (Intrinsics.areEqual(strOptString, "CMD_LOGIN_RESULT")) {
                    JSONObject jSONObject = new JSONObject(msg.optString("loginRet"));
                    boolean zOptBoolean = jSONObject.optBoolean("login_result");
                    C12BQ c12bq = LoginType.Companion;
                    String strOptString2 = jSONObject.optString("login_channel");
                    c12bq.getClass();
                    if (Intrinsics.areEqual(strOptString2, "QQ")) {
                        loginType2 = LoginType.QQ;
                    } else if (Intrinsics.areEqual(strOptString2, "WeChat")) {
                        loginType2 = LoginType.WECHAT;
                    } else {
                        loginType2 = LoginType.UNKNOWN;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CMD_LOGIN_RESULT  ");
                    sb.append(zOptBoolean);
                    C197347123a.LIZLLL("CGTXLoginBusiness", StringBuilderCache.release(sb));
                    LJIIJJI();
                    if (!zOptBoolean) {
                        return;
                    }
                    InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
                    if (interfaceC197421125w != null && (c124wLIZJ4 = C197349123c.LIZJ(interfaceC197421125w)) != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("join_mode", "4");
                        linkedHashMap.put("login_mode", "rtc_message");
                        if (this.h) {
                            str = "no_login";
                        } else {
                            str = "need_login";
                        }
                        linkedHashMap.put("login_type", str);
                        linkedHashMap.put("tx_login_type", loginType2.getTypeName());
                        c124wLIZJ4.LJL("livesdk_cg_authority_login", linkedHashMap);
                    }
                    InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
                    if (interfaceC197421125w2 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w2)) != null) {
                        c197407125iLIZ.LJJIII("data_channel_login_result", MapsKt__MapsKt.mutableMapOf(new Pair("login_channel", String.valueOf(loginType2.getType()))), null, null);
                    }
                    InterfaceC197421125w interfaceC197421125w3 = this.a.LIZ;
                    if (interfaceC197421125w3 != null && (c124wLIZJ3 = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
                        Pair[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("login_type", loginType2.getTypeName());
                        if (this.h) {
                            str2 = "outer";
                        }
                        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, str2);
                        c124wLIZJ3.LJL("dygame_tech_cg_txlogin_login_result", MapsKt__MapsKt.mutableMapOf(pairArr));
                        objCreateFailure = Unit.INSTANCE;
                    } else {
                        objCreateFailure = null;
                    }
                } else {
                    objCreateFailure = Unit.INSTANCE;
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleTxCMD：");
                sb2.append(msg);
                sb2.append(' ');
                C197347123a.LIZ("CGTXLoginBusiness", StringBuilderCache.release(sb2));
                this.h = false;
                this.f = LoginFailErrorType.UNKNOW;
                String strOptString3 = new JSONObject(msg.optString("loginRequest")).optString("login_type");
                if (Intrinsics.areEqual(strOptString3, "qq")) {
                    loginType = LoginType.QQ;
                } else if (Intrinsics.areEqual(strOptString3, "wechat")) {
                    loginType = LoginType.WECHAT;
                } else {
                    CloudGameToastController cloudGameToastController = this.a.LJIJJLI;
                    String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134c6);
                    Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
                    cloudGameToastController.LJIIL(PageSessionHandleDelay.DEFAULT, strLJIIJ);
                    return;
                }
                LJIILL();
                InterfaceC197421125w interfaceC197421125w4 = this.a.LIZ;
                if (interfaceC197421125w4 != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w4)) != null) {
                    c124wLIZJ2.LJL("dygame_tech_cg_txlogin_auth_start", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "inner"), TuplesKt.to("cmd_login_type", loginType.getTypeName())));
                }
                InterfaceC197421125w interfaceC197421125w5 = this.a.LIZ;
                if (interfaceC197421125w5 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w5)) != null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("join_mode", "4");
                    linkedHashMap2.put("bind_type", loginType.getTypeName());
                    c124wLIZJ.LJL("livesdk_cg_tx_account_bind_click", linkedHashMap2);
                }
                ALambdaS564S0200000_39 aLambdaS564S0200000_39 = new ALambdaS564S0200000_39(this, loginType, 53);
                ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(this, 195);
                InterfaceC197421125w interfaceC197421125w6 = this.a.LIZ;
                if (interfaceC197421125w6 != null && (iXPlayApiForLiveLJFF = interfaceC197421125w6.LJFF()) != null) {
                    iXPlayApiForLiveLJFF.auth(new CGTXLoginBusiness$auth$1(this, aLambdaS564S0200000_39, aLambdaS870S0100000_39, false));
                }
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.cgt", "htxcmd", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            StringBuilder sb3 = new StringBuilder("handle CMD faile ");
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                message = thM1869exceptionOrNullimpl.getMessage();
            }
            sb3.append(message);
            C197347123a.LIZLLL("CGTXLoginBusiness", sb3.toString());
            LJIIJJI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, com.bytedance.gamecp.cloudgame_impl.api.LoginType] */
    public static void LJIIJ(final CGTXLoginBusiness cGTXLoginBusiness, boolean z, LoginType loginType, Function1 function1, int i) {
        final String strLJIJI;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        C124W c124wLIZJ;
        CloudGameInternalDataProvider cloudGameInternalDataProvider;
        C124W c124wLIZJ2;
        String str;
        String str2;
        Integer numValueOf;
        Integer numValueOf2;
        final Function1 function12 = function1;
        final boolean z2 = z;
        if ((i & 1) != 0) {
            z2 = false;
        }
        T t2 = loginType;
        if ((i & 2) != 0) {
            t2 = 0;
        }
        if ((i & 4) != 0) {
            function12 = null;
        }
        if (z2) {
            CloudGameStartParam cloudGameStartParam = cGTXLoginBusiness.a.LJJJJ;
            if (cloudGameStartParam == null || !cloudGameStartParam.LIZJ()) {
                if (function12 == null) {
                    return;
                }
                function12.invoke(Boolean.FALSE);
                return;
            }
        } else {
            cGTXLoginBusiness.getClass();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkToTxLogin ");
        sb.append(z2);
        sb.append(' ');
        sb.append(t2);
        C197347123a.LIZLLL("CGTXLoginBusiness", StringBuilderCache.release(sb));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = t2;
        if (t2 == 0) {
            C962150b2I c962150b2ILIZIZ = C12BF.LIZIZ(cGTXLoginBusiness.a.LJJII);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkToTxLogin get cache ");
            if (c962150b2ILIZIZ != null) {
                numValueOf = Integer.valueOf(c962150b2ILIZIZ.LIZIZ);
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            C197347123a.LIZLLL("CGTXLoginBusiness", StringBuilderCache.release(sb2));
            C12BQ c12bq = LoginType.Companion;
            if (c962150b2ILIZIZ != null) {
                numValueOf2 = Integer.valueOf(c962150b2ILIZIZ.LIZIZ);
            } else {
                numValueOf2 = null;
            }
            c12bq.getClass();
            objectRef.element = C12BQ.LIZ(numValueOf2);
        }
        T t3 = objectRef.element;
        if (t3 == LoginType.UNKNOWN) {
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        cGTXLoginBusiness.e = (LoginType) t3;
        InterfaceC197421125w interfaceC197421125w = cGTXLoginBusiness.a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            Pair[] pairArr = new Pair[3];
            if (z2) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[0] = TuplesKt.to("is_auto_login", str);
            pairArr[1] = TuplesKt.to("login_type", ((LoginType) objectRef.element).getTypeName());
            if (z2) {
                str2 = "outer";
            } else {
                str2 = "inner";
            }
            pairArr[2] = TuplesKt.to(Scene.SCENE_SERVICE, str2);
            c124wLIZJ2.LJL("dygame_tech_cg_txlogin_login_req", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        InterfaceC197421125w interfaceC197421125w2 = cGTXLoginBusiness.a.LIZ;
        if (interfaceC197421125w2 == null || (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) == null || (cloudGameInternalDataProvider = c124wLIZJ.d) == null || (strLJIJI = cloudGameInternalDataProvider.LJIJI()) == null) {
            strLJIJI = "";
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CGTXLoginBusiness$checkToTxLogin$autologinAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String initLogId;
                IXPlayApiForLive iXPlayApiForLiveLJFF2;
                IXPlayApiForLive.CloudGameState cloudGameState;
                CGTXLoginBusiness cGTXLoginBusiness2 = this.this$0;
                AnonymousClass1258 anonymousClass1258 = cGTXLoginBusiness2.a;
                String str3 = anonymousClass1258.LJJII;
                String str4 = strLJIJI;
                LoginType loginType2 = objectRef.element;
                InterfaceC197421125w interfaceC197421125w3 = anonymousClass1258.LIZ;
                if (interfaceC197421125w3 == null || (iXPlayApiForLiveLJFF2 = interfaceC197421125w3.LJFF()) == null || (cloudGameState = iXPlayApiForLiveLJFF2.getCloudGameState()) == null || (initLogId = cloudGameState.getInitLogId()) == null) {
                    initLogId = "";
                }
                final CGTXLoginBusiness cGTXLoginBusiness3 = this.this$0;
                final boolean z3 = z2;
                final Ref.ObjectRef<LoginType> objectRef2 = objectRef;
                final Function1<Boolean, Unit> function13 = function12;
                TxLoginInstance.LIZ(cGTXLoginBusiness2, str3, str4, loginType2, initLogId, new Function2<Boolean, String, Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CGTXLoginBusiness$checkToTxLogin$autologinAction$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str5) {
                        C124W c124wLIZJ3;
                        String str6;
                        String str7;
                        boolean zBooleanValue = bool.booleanValue();
                        String msg = str5;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        if (!zBooleanValue) {
                            InterfaceC197421125w interfaceC197421125w4 = cGTXLoginBusiness3.a.LIZ;
                            if (interfaceC197421125w4 != null && (c124wLIZJ3 = C197349123c.LIZJ(interfaceC197421125w4)) != null) {
                                Pair[] pairArr2 = new Pair[5];
                                pairArr2[0] = TuplesKt.to("error_msg", msg);
                                pairArr2[1] = TuplesKt.to("error_code", GeckoXAdapter.INVALID_BUCKET_ID);
                                if (z3) {
                                    str6 = ProfileManager.VERSION;
                                } else {
                                    str6 = "0";
                                }
                                pairArr2[2] = TuplesKt.to("is_auto_login", str6);
                                pairArr2[3] = TuplesKt.to("login_type", objectRef2.element.getTypeName());
                                if (z3) {
                                    str7 = "outer";
                                } else {
                                    str7 = "inner";
                                }
                                pairArr2[4] = TuplesKt.to(Scene.SCENE_SERVICE, str7);
                                c124wLIZJ3.LJL("dygame_tech_cg_txlogin_login_req", MapsKt__MapsKt.mutableMapOf(pairArr2));
                            }
                            C12BF.LIZ(cGTXLoginBusiness3.a.LJJII);
                        }
                        if (z3) {
                            cGTXLoginBusiness3.h = true;
                        }
                        Function1<Boolean, Unit> function14 = function13;
                        if (function14 != null) {
                            function14.invoke(Boolean.valueOf(zBooleanValue));
                        }
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        };
        if (z2) {
            InterfaceC197421125w interfaceC197421125w3 = cGTXLoginBusiness.a.LIZ;
            if (interfaceC197421125w3 == null || (iXPlayApiForLiveLJFF = interfaceC197421125w3.LJFF()) == null) {
                return;
            }
            iXPlayApiForLiveLJFF.auth(new CGTXLoginBusiness$auth$1(cGTXLoginBusiness, function0, null, true));
            return;
        }
        function0.invoke();
    }
}
