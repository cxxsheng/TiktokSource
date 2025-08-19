package com.ss.android.ugc.aweme.jsb;

import X.AbstractC1106090emS;
import X.AbstractC1122990fDi;
import X.C0L29;
import X.C0L2B;
import X.C0W32;
import X.C0W3K;
import X.C1106080emR;
import X.C1106100emT;
import X.C1106130emW;
import X.C1106140emX;
import X.C1117440f4l;
import X.C1140120ffL;
import X.C1142340fiv;
import X.C1143800flH;
import X.C1145630foE;
import X.C1145830foY;
import X.C1145880fod;
import X.C1145950fok;
import X.C1146230fpC;
import X.C1146250fpE;
import X.C1146860fqD;
import X.C1150120fvT;
import X.C1150310fvm;
import X.C1156380g5Z;
import X.C1280830jKI;
import X.C19343610fH;
import X.C19512111Fk;
import X.C404790FnG;
import X.C430710Gny;
import X.C522350KTu;
import X.C817760Vvn;
import X.InterfaceC1142920fjr;
import X.InterfaceC1145690foK;
import X.InterfaceC1145930foi;
import X.InterfaceC1146120fp1;
import X.InterfaceC1150150fvW;
import X.InterfaceC19353310gq;
import X.RunnableC1146030fos;
import X.RunnableC1146040fot;
import X.RunnableC436420GxB;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.timon.calendar.TimonCalendarManager;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.calendar.CalendarReminderManagerProxyNew;
import com.ss.android.ugc.aweme.goldbooster.manager.RecommendTaskManager;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.IRealNameService;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.RealNameDummyServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.model.EditAvatarNameConfig;
import com.ss.android.ugc.aweme.goldbooster_api.model.RecommendConfig;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.jsb.LuckyCatJsBridgeModule;
import com.ss.android.ugc.aweme.jsb.utils.ClearOpenRedPacketUtils;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.permission.Permissions;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener;
import com.ss.android.ugc.aweme.service.RelationServiceImpl;
import com.ss.android.ugc.aweme.task.UnLoginAwardTask;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import com.ss.android.ugc.aweme.utils.PolarisToastUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS42S2100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatJsBridgeModule {
    public static final /* synthetic */ int LIZ = 0;

    @BridgeMethod(sync = "ASYNC", value = "getChannelInfo")
    public final void getChannelInfo(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("channel") String channel) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @BridgeMethod(sync = "ASYNC", value = "activate_task_page")
    public final void activateTaskPage(@BridgeContext IBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        bridgeContext.callback(C1145950fok.LIZIZ(1, null, "success"));
    }

    @BridgeMethod(sync = "ASYNC", value = "active_user")
    public final void activeUser(@BridgeContext IBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        bridgeContext.callback(C1145950fok.LIZIZ(1, null, "success"));
    }

    @BridgeMethod(sync = "ASYNC", value = "close_task_tab")
    public final void closeTaskTab(@BridgeContext IBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        C1145950fok.LIZ();
        bridgeContext.callback(C1145950fok.LIZIZ(1, null, "success"));
    }

    @BridgeMethod(sync = "ASYNC", value = "luckycatContactsAccessStatus")
    public final void luckycatContactsAccessStatus(@BridgeContext IBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        new C1117440f4l().LIZ(bridgeContext, new JSONObject());
    }

    @BridgeMethod(sync = "ASYNC", value = "receiveAward")
    public final void receiveAward(@BridgeContext IBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        C1143800flH c1143800flH = new C1143800flH();
        c1143800flH.LJI();
        UnLoginAwardTask.LIZJ(c1143800flH);
        bridgeContext.callback(C1145950fok.LIZIZ(1, null, "success"));
    }

    public static List LIZIZ(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArray.optString(i);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0foM] */
    @BridgeMethod(sync = "ASYNC", value = "dyLiteOpenPushPermission")
    public final void luckycatPushPermission(@BridgeContext final IBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        new AbstractC1106090emS() { // from class: X.0foh
        }.getClass();
        Activity activity = bridgeContext.getActivity();
        final ?? r2 = new InterfaceC1145690foK() { // from class: X.0foM
            @Override // X.InterfaceC1145690foK
            public final void LIZ(int i, String dataMsg) throws JSONException {
                Intrinsics.checkNotNullParameter(dataMsg, "dataMsg");
                IBridgeContext iBridgeContext = bridgeContext;
                if (iBridgeContext != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("success_code", i);
                    jSONObject.put("message", dataMsg);
                    iBridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject, "success"));
                }
            }
        };
        if (activity != null && (activity instanceof FragmentActivity)) {
            C0L29.LIZ(activity, new C0L2B() { // from class: X.0foN
                @Override // X.C0L2B
                public final void onPermissionDenied() {
                    InterfaceC1145690foK interfaceC1145690foK = r2;
                    if (interfaceC1145690foK != null) {
                        interfaceC1145690foK.LIZ(0, "");
                    }
                }

                @Override // X.C0L2B
                public final void onPermissionGranted() {
                    InterfaceC1145690foK interfaceC1145690foK = r2;
                    if (interfaceC1145690foK != null) {
                        interfaceC1145690foK.LIZ(1, "");
                    }
                }
            });
        } else {
            bridgeContext.callback(C1145950fok.LIZIZ(0, null, "fail"));
        }
    }

    @BridgeMethod(sync = "ASYNC", value = "scanQrcode")
    public final void scanQrcode(@BridgeContext final IBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        try {
            GoldBoosterDowngradeImpl.LIZ().setLuckyCatScanCallback(new InterfaceC1142920fjr() { // from class: X.0fjb
                @Override // X.InterfaceC1142920fjr
                public final void LIZ(final String str, final boolean z) {
                    final IBridgeContext iBridgeContext = bridgeContext;
                    Worker.postMain(new Runnable() { // from class: X.0fix
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ boolean a = false;
                        public final /* synthetic */ String b = "";

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("is_plugin_install", 1);
                                if (!this.a) {
                                    jSONObject.put("is_need_jump", 0);
                                    jSONObject.put("data", str);
                                } else {
                                    jSONObject.put("is_need_jump", 1);
                                    jSONObject.put("data", this.b);
                                }
                                if (z) {
                                    iBridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject, "success"));
                                } else {
                                    iBridgeContext.callback(C1145950fok.LIZIZ(0, jSONObject, "fail"));
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.js.LuckyCatJsBridgeModule$scanQrcode$luckyCatScanCallback$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            });
            QrCodeImpl.LJIIJJI().openQRCodeScanActivity(AppMonitor.INSTANCE.getCurrentActivity(), true, 4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.luc23", "scaqrc", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod(sync = "ASYNC", value = "webviewStorage")
    public final void webviewStorage(@BridgeContext IBridgeContext bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Map<String, String> map = C522350KTu.LIZ;
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject, "success"));
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0foc] */
    @BridgeMethod(sync = "ASYNC", value = "luckycatApplyContactsPermission")
    public final void luckycatApplyContactsPermission(@BridgeContext final IBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        new AbstractC1106090emS() { // from class: X.0fog
        }.getClass();
        final Activity activity = bridgeContext.getActivity();
        final ?? r6 = new InterfaceC1145690foK() { // from class: X.0foc
            @Override // X.InterfaceC1145690foK
            public final void LIZ(int i, String dataMsg) {
                Intrinsics.checkNotNullParameter(dataMsg, "dataMsg");
                IBridgeContext iBridgeContext = bridgeContext;
                if (iBridgeContext != null) {
                    iBridgeContext.callback(C1145950fok.LIZIZ(1, C1145890foe.LIZ(i, dataMsg, new JSONObject()), "success"));
                }
            }
        };
        if (activity != null && (activity instanceof FragmentActivity)) {
            C0W3K c0w3kLIZIZ = C19343610fH.LIZIZ.LIZIZ();
            TokenCert tokenCertWith = TokenCert.Companion.with("bpea-contact_lucky_cat_request_permission");
            C1146250fpE c1146250fpE = new C1146250fpE();
            c1146250fpE.LIZJ("js_bridge");
            C0W32 c0w32 = new C0W32(activity, tokenCertWith, c1146250fpE.LIZ());
            c0w32.LJI = false;
            c0w32.LJFF = false;
            c0w32.LIZLLL = 2;
            c0w32.LJ = new InterfaceC19353310gq() { // from class: X.0fp6
                @Override // X.InterfaceC19353310gq
                public final void onSuccess() {
                    InterfaceC1145690foK interfaceC1145690foK = r6;
                    if (interfaceC1145690foK != null) {
                        interfaceC1145690foK.LIZ(1, "");
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
                @Override // X.InterfaceC19353310gq
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onFail() {
                    /*
                        r13 = this;
                        android.content.Context r9 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r0)
                        android.app.Activity r9 = (android.app.Activity) r9
                        r1 = 102609(0x190d1, float:1.43786E-40)
                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9)
                        java.lang.String r3 = "android.permission.READ_CONTACTS"
                        if (r0 != 0) goto L73
                        r0 = 1
                        java.lang.Object[] r10 = new java.lang.Object[r0]
                        r4 = 0
                        r10[r4] = r3
                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9, r10)
                        if (r0 != 0) goto L73
                        com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
                        r5.<init>()
                        com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
                        java.lang.String r0 = "(Ljava/lang/String;)Z"
                        r12.<init>(r4, r0)
                        r2 = 2071647171(0x7b7ad3c3, float:1.30236925E36)
                        java.lang.String r1 = java.lang.String.valueOf(r2)
                        java.lang.String r0 = "auto_cert_"
                        java.lang.String r0 = r0.concat(r1)
                        r12.proxyCallerToken = r0
                        r12.setHashTokenValue(r2)
                        r12.psm = r4
                        r6 = 102609(0x190d1, float:1.43786E-40)
                        java.lang.String r7 = "android/app/Activity"
                        java.lang.String r8 = "shouldShowRequestPermissionRationale"
                        java.lang.String r11 = "boolean"
                        com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
                        boolean r0 = r1.isIntercept()
                        if (r0 == 0) goto L73
                        java.lang.Object r0 = r1.getReturnValue()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                    L5d:
                        java.lang.String r2 = ""
                        if (r0 == 0) goto L6a
                        X.0foK r1 = r1
                        if (r1 == 0) goto L69
                        r0 = 2
                        r1.LIZ(r0, r2)
                    L69:
                        return
                    L6a:
                        X.0foK r1 = r1
                        if (r1 == 0) goto L69
                        r0 = 3
                        r1.LIZ(r0, r2)
                        return
                    L73:
                        boolean r0 = r9.shouldShowRequestPermissionRationale(r3)
                        goto L5d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1146170fp6.onFail():void");
                }
            };
            c0w3kLIZIZ.LJI(c0w32.LIZ());
            return;
        }
        bridgeContext.callback(C1145950fok.LIZIZ(0, null, "fail"));
    }

    @BridgeMethod(sync = "ASYNC", value = "luckycatOpenSysPermissionPage")
    public final void luckycatOpenSysPermissionPage(@BridgeContext IBridgeContext bridgeContext) throws JSONException {
        boolean zLJ;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Activity activity = bridgeContext.getActivity();
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        if (activity == null) {
            zLJ = false;
        } else {
            FactoryPermissionUtils.LIZIZ(activity);
            if (!FactoryPermissionUtils.LIZLLL(activity) && !FactoryPermissionUtils.LIZJ(activity)) {
                zLJ = FactoryPermissionUtils.LJ(activity);
            } else {
                zLJ = true;
            }
        }
        if (zLJ) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data_msg", "success");
            jSONObject.put("data_code", 1);
            bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject, ""));
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("data_msg", "fail");
        jSONObject2.put("data_code", 0);
        bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject2, ""));
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Intrinsics.checkNotNull(activity);
        toastUtils.showToast(activity, "请到系统设置中手动打开", 1);
    }

    @BridgeMethod(sync = "ASYNC", value = "uploadInviteCode")
    public final void updateInviteCode(@BridgeContext final IBridgeContext bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        if (AccountProxyService.userService().isLogin()) {
            C1146860fqD.LIZ.LIZIZ(new InterfaceC1150150fvW() { // from class: X.0foZ
                @Override // X.InterfaceC1150150fvW
                public final void onFailed() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    C1140120ffL.LIZ.getClass();
                    if (!TextUtils.isEmpty(C1150120fvT.LIZIZ())) {
                        jSONObject.put("haveInviteCode", 1);
                    } else {
                        jSONObject.put("haveInviteCode", 0);
                    }
                    bridgeContext.callback(C1145950fok.LIZIZ(0, jSONObject, "fail"));
                }

                @Override // X.InterfaceC1150150fvW
                public final void onSuccess() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    C1140120ffL.LIZ.getClass();
                    if (!TextUtils.isEmpty(C1150120fvT.LIZIZ())) {
                        jSONObject.put("haveInviteCode", 1);
                    } else {
                        jSONObject.put("haveInviteCode", 0);
                    }
                    bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject, "success"));
                }
            }, true);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C1140120ffL.LIZ.getClass();
        if (!TextUtils.isEmpty(C1150120fvT.LIZIZ())) {
            jSONObject.put("haveInviteCode", 1);
        } else {
            jSONObject.put("haveInviteCode", 0);
        }
        bridgeContext.callback(C1145950fok.LIZIZ(0, jSONObject, "fail"));
    }

    @BridgeMethod(sync = "ASYNC", value = "luckycatApplyAlbumPermission")
    public final void luckycatApplyAlbumPermission(@BridgeContext final IBridgeContext bridgeContext) throws JSONException {
        String[] strArr;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
        } else if (i >= 33) {
            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
        } else {
            strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
        }
        int length = strArr.length;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                if (ContextCompat.checkSelfPermission(AppContextManager.INSTANCE.getApplicationContext(), strArr[i2]) != 0) {
                    break;
                } else {
                    i2++;
                }
            } else {
                z = true;
                break;
            }
        }
        if (z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("message", C817760Vvn.LJFF(R.string.__res_0x7f113784));
            bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject, C817760Vvn.LJFF(R.string.__res_0x7f113784)));
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject2.put("message", C817760Vvn.LJFF(R.string.__res_0x7f113785));
            bridgeContext.callback(C1145950fok.LIZIZ(1, null, C817760Vvn.LJFF(R.string.__res_0x7f113785)));
            return;
        }
        Permissions.requestPermissions(bridgeContext.getActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new Permissions.Callback() { // from class: X.0foa
            @Override // com.ss.android.ugc.aweme.permission.Permissions.Callback
            public final void onRequestPermissionResult(String[] strArr2, int[] grantResults) throws JSONException {
                Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                if (grantResults.length != 0) {
                    int i3 = grantResults[0];
                    if (i3 == 0) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("success", true);
                        jSONObject3.put("message", C817760Vvn.LJFF(R.string.__res_0x7f113785));
                        bridgeContext.callback(C1145950fok.LIZIZ(1, null, C817760Vvn.LJFF(R.string.__res_0x7f113785)));
                        return;
                    }
                    if (i3 != -1) {
                        return;
                    }
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("success", false);
                    jSONObject4.put("message", C817760Vvn.LJFF(R.string.__res_0x7f113786));
                    bridgeContext.callback(C1145950fok.LIZIZ(0, null, C817760Vvn.LJFF(R.string.__res_0x7f113786)));
                }
            }
        });
    }

    @BridgeMethod(sync = "ASYNC", value = "preloadMiniApp")
    public final void preloadMiniApp(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("miniapp_schema") String miniSchema) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(miniSchema, "miniSchema");
        bridgeContext.callback(C1145950fok.LIZIZ(1, null, "success"));
    }

    @BridgeMethod(sync = "ASYNC", value = "update_task_tab_close_status")
    public final void updateTaskTabCloseStatus(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("show_white") boolean z) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        bridgeContext.callback(C1145950fok.LIZIZ(1, null, "success"));
    }

    @BridgeMethod(sync = "ASYNC", value = "checkCalendarEventV2")
    public final void checkCalendarEventV2(@BridgeContext final IBridgeContext bridgeContext, @BridgeParam("remind_tag") String reminderTag) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(reminderTag, "reminderTag");
        Activity activity = bridgeContext.getActivity();
        if (activity != null) {
            RunnableC436420GxB.LIZ(new RunnableC1146030fos(new CalendarReminderManagerProxyNew(activity), activity, reminderTag, new InterfaceC1146120fp1() { // from class: X.0fnk
                @Override // X.InterfaceC1146120fp1
                public final void onResult(int i) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                bridgeContext.callback(C1145950fok.LIZIZ(0, null, C817760Vvn.LJFF(R.string.__res_0x7f113659)));
                                return;
                            }
                            return;
                        }
                        bridgeContext.callback(C1145950fok.LIZIZ(0, null, "false"));
                        return;
                    }
                    bridgeContext.callback(C1145950fok.LIZIZ(1, null, "true"));
                }
            }));
        }
    }

    @BridgeMethod(sync = "ASYNC", value = "deleteCalendarEventV2")
    public final void deleteCalendarEventV2(@BridgeContext final IBridgeContext bridgeContext, @BridgeParam("remind_tag") String remindTag) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(remindTag, "remindTag");
        Activity activity = bridgeContext.getActivity();
        if (activity != null) {
            CalendarReminderManagerProxyNew calendarReminderManagerProxyNew = new CalendarReminderManagerProxyNew(activity);
            Activity activity2 = bridgeContext.getActivity();
            Intrinsics.checkNotNull(activity2);
            InterfaceC1146120fp1 interfaceC1146120fp1 = new InterfaceC1146120fp1() { // from class: X.0fnl
                @Override // X.InterfaceC1146120fp1
                public final void onResult(int i) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                bridgeContext.callback(C1145950fok.LIZIZ(0, null, C817760Vvn.LJFF(R.string.__res_0x7f113659)));
                                return;
                            }
                            return;
                        }
                        bridgeContext.callback(C1145950fok.LIZIZ(0, null, "failed"));
                        return;
                    }
                    bridgeContext.callback(C1145950fok.LIZIZ(1, null, "success"));
                }
            };
            Intrinsics.checkNotNullParameter(activity2, "activity");
            RunnableC436420GxB.LIZ(new RunnableC1146040fot(calendarReminderManagerProxyNew, activity2, remindTag, interfaceC1146120fp1));
        }
    }

    @BridgeMethod(sync = "ASYNC", value = "getStorageItem")
    public final void getStorageItem(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("key") String key) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", key);
        C1106080emR c1106080emR = C1106080emR.LIZ;
        c1106080emR.getClass();
        JSONObject jSONObject2 = new JSONObject();
        c1106080emR.LIZ(null, jSONObject, jSONObject2);
        bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject2, "success"));
    }

    @BridgeMethod(sync = "ASYNC", value = "invokeCastNative")
    public final void invokeCastNative(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("__all_params__") JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        if (jSONObject != null) {
            CastSourceUIManager.INSTANCE.sendWebCastEvent(jSONObject);
            bridgeContext.callback(C1145950fok.LIZIZ(1, null, "success"));
        } else {
            bridgeContext.callback(C1145950fok.LIZIZ(0, null, "params is null"));
        }
    }

    @BridgeMethod(sync = "ASYNC", value = "luckycatLeavePageResultBridge")
    public final void luckycatLeavePageResultBridge(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("leave") boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("leave", z);
        C1145880fod c1145880fod = C1145880fod.LIZ;
        c1145880fod.getClass();
        JSONObject jSONObject2 = new JSONObject();
        c1145880fod.LIZ(null, jSONObject, jSONObject2);
        bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject2, "success"));
    }

    @BridgeMethod(sync = "ASYNC", value = "preloadTimor")
    public final void preloadTimor(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("schema") String schema) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (TextUtils.isEmpty(schema)) {
            bridgeContext.callback(C1145950fok.LIZIZ(0, null, "schema is null"));
        } else {
            MiniAppServiceProxy.inst().getService().preloadMiniApp(schema);
            bridgeContext.callback(C1145950fok.LIZIZ(1, null, "success"));
        }
    }

    @BridgeMethod(sync = "ASYNC", value = "removeStorageItem")
    public final void removeStorageItem(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("key") String key) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", key);
        C1106130emW c1106130emW = C1106130emW.LIZ;
        c1106130emW.getClass();
        JSONObject jSONObject2 = new JSONObject();
        c1106130emW.LIZ(null, jSONObject, jSONObject2);
        bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject2, "success"));
    }

    @BridgeMethod(sync = "ASYNC", value = "toast")
    public final void toast(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("text") String text) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(text, "text");
        if (!TextUtils.isEmpty(text)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), text, 0));
            bridgeContext.callback(C1145950fok.LIZIZ(1, null, "success"));
        } else {
            bridgeContext.callback(C1145950fok.LIZIZ(0, null, "fail"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @BridgeMethod(sync = "ASYNC", value = "prefetchGifUrl")
    public final void prefetchGifUrl(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("gif_url") JSONObject gifUrl) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(gifUrl, "gifUrl");
        try {
            new JSONObject();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.luc23", "pre3gifur", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(gifUrl.optString("uri"));
        Object obj = gifUrl.optJSONArray("middle").get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(obj));
        bridgeContext.callback(C1145950fok.LIZIZ(1, null, "success"));
    }

    @BridgeMethod(sync = "ASYNC", value = "registerBtmPage")
    public final void registerBtmPage(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("btm") String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            bridgeContext.callback(C1145950fok.LIZIZ(0, null, "success"));
            return;
        }
        WebView webView = bridgeContext.getWebView();
        if (webView == null) {
            bridgeContext.callback(C1145950fok.LIZIZ(0, null, "Hybrid view is null"));
        } else if (BtmSDK.INSTANCE.registerBtmPage(webView, str, null)) {
            bridgeContext.callback(C1145950fok.LIZIZ(1, new JSONObject().put("code", 1), null));
        } else {
            bridgeContext.callback(C1145950fok.LIZIZ(0, null, "register btm page failed"));
        }
    }

    @BridgeMethod(sync = "ASYNC", value = "showRewardedVideoAd")
    public final void showRewardedVideoAd(@BridgeContext final IBridgeContext bridgeContext, @BridgeParam("data") JSONObject data) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(data, "data");
        C1156380g5Z.onAppLogEvent("show_rewarded_video_ad_jsb_invoke", data);
        String strOptString = data.optString("ad_from");
        String strOptString2 = data.optString("creator_id");
        if (strOptString != null && strOptString.length() != 0 && strOptString2 != null && strOptString2.length() != 0) {
            RewardedAdSdkService.LIZ().loadAndShowRewardedVideoAd(bridgeContext.getActivity(), strOptString, strOptString2, data, new RewardedVideoAdListener() { // from class: X.0fo4
                @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
                public final void onSuccess() {
                }

                @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
                public final void onError(int i, String str, JSONObject jSONObject) throws JSONException {
                    IBridgeContext iBridgeContext = bridgeContext;
                    LuckyCatJsBridgeModule luckyCatJsBridgeModule = this;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("error_code", i);
                    jSONObject2.put("error_msg", str);
                    luckyCatJsBridgeModule.getClass();
                    iBridgeContext.callback(LuckyCatJsBridgeModule.LIZ(0, str, jSONObject2));
                }

                @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
                public final void onComplete(int i, int i2, int i3) {
                    if (i >= i2) {
                        IBridgeContext iBridgeContext = bridgeContext;
                        this.getClass();
                        iBridgeContext.callback(LuckyCatJsBridgeModule.LIZ(1, "finish", null));
                    } else {
                        IBridgeContext iBridgeContext2 = bridgeContext;
                        this.getClass();
                        iBridgeContext2.callback(LuckyCatJsBridgeModule.LIZ(2, "unfinish", null));
                    }
                }
            });
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", 0);
        jSONObject.put("error_msg", "data's keys is empty");
        bridgeContext.callback(LIZ(0, "data's keys is empty", jSONObject));
    }

    @BridgeMethod(sync = "ASYNC", value = "requestCalendarAuthority")
    public final void requestCalendarAuthority(@BridgeContext final IBridgeContext bridgeContext, @BridgeParam("if_guide") int i) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        final Activity activity = bridgeContext.getActivity();
        if (activity == null) {
            bridgeContext.callback(C1145950fok.LIZIZ(0, null, "bridgeContext activity is null"));
            return;
        }
        if (i != 0) {
            if (i == 1) {
                TimonCalendarManager.INSTANCE.getClass();
                if (TimonCalendarManager.LIZ(activity)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("opened", 1);
                    bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject, "success"));
                    return;
                } else {
                    EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-dylite-ug-write-calender-event"));
                    ezPermissionRequestBuilderWith.permissions("android.permission.WRITE_CALENDAR");
                    ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0fp5
                        /* JADX WARN: Removed duplicated region for block: B:17:0x00a1  */
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onResult(boolean r19, java.util.List<java.lang.String> r20, java.util.List<java.lang.String> r21) throws org.json.JSONException {
                            /*
                                r18 = this;
                                java.lang.String r0 = "grantedList"
                                r1 = r20
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                                java.lang.String r0 = "deniedList"
                                r1 = r21
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                                java.lang.String r4 = "success"
                                java.lang.String r5 = "opened"
                                r3 = 1
                                r1 = r18
                                if (r19 == 0) goto L29
                                org.json.JSONObject r0 = new org.json.JSONObject
                                r0.<init>()
                                r0.put(r5, r3)
                                com.bytedance.sdk.bridge.model.IBridgeContext r1 = r1
                                com.bytedance.sdk.bridge.model.BridgeResult r0 = X.C1145950fok.LIZIZ(r3, r0, r4)
                                r1.callback(r0)
                                return
                            L29:
                                android.app.Activity r14 = r2
                                r2 = 102609(0x190d1, float:1.43786E-40)
                                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r14)
                                java.lang.String r6 = "android.permission.WRITE_CALENDAR"
                                if (r0 != 0) goto La1
                                java.lang.Object[] r15 = new java.lang.Object[r3]
                                r9 = 0
                                r15[r9] = r6
                                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r14, r15)
                                if (r0 != 0) goto La1
                                com.bytedance.helios.statichook.api.HeliosApiHook r10 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                r10.<init>()
                                com.bytedance.helios.statichook.api.ExtraInfo r7 = new com.bytedance.helios.statichook.api.ExtraInfo
                                java.lang.String r0 = "(Ljava/lang/String;)Z"
                                r7.<init>(r9, r0)
                                r8 = 1797138395(0x6b1e27db, float:1.911985E26)
                                java.lang.String r2 = java.lang.String.valueOf(r8)
                                java.lang.String r0 = "auto_cert_"
                                java.lang.String r0 = r0.concat(r2)
                                r7.proxyCallerToken = r0
                                r7.setHashTokenValue(r8)
                                r7.psm = r9
                                r11 = 102609(0x190d1, float:1.43786E-40)
                                java.lang.String r12 = "android/app/Activity"
                                java.lang.String r13 = "shouldShowRequestPermissionRationale"
                                java.lang.String r16 = "boolean"
                                r17 = r7
                                com.bytedance.helios.statichook.api.Result r2 = r10.preInvoke(r11, r12, r13, r14, r15, r16, r17)
                                boolean r0 = r2.isIntercept()
                                if (r0 == 0) goto La1
                                java.lang.Object r0 = r2.getReturnValue()
                                java.lang.Boolean r0 = (java.lang.Boolean) r0
                                boolean r0 = r0.booleanValue()
                            L80:
                                r7 = 2131834758(0x7f113786, float:1.9302635E38)
                                java.lang.String r6 = "error_message"
                                if (r0 != 0) goto La6
                                org.json.JSONObject r2 = new org.json.JSONObject
                                r2.<init>()
                                r0 = 3
                                r2.put(r5, r0)
                                java.lang.String r0 = X.C817760Vvn.LJFF(r7)
                                r2.put(r6, r0)
                                com.bytedance.sdk.bridge.model.IBridgeContext r1 = r1
                                com.bytedance.sdk.bridge.model.BridgeResult r0 = X.C1145950fok.LIZIZ(r3, r2, r4)
                                r1.callback(r0)
                                return
                            La1:
                                boolean r0 = r14.shouldShowRequestPermissionRationale(r6)
                                goto L80
                            La6:
                                org.json.JSONObject r2 = new org.json.JSONObject
                                r2.<init>()
                                r0 = 2
                                r2.put(r5, r0)
                                java.lang.String r0 = X.C817760Vvn.LJFF(r7)
                                r2.put(r6, r0)
                                com.bytedance.sdk.bridge.model.IBridgeContext r1 = r1
                                com.bytedance.sdk.bridge.model.BridgeResult r0 = X.C1145950fok.LIZIZ(r3, r2, r4)
                                r1.callback(r0)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1146160fp5.onResult(boolean, java.util.List, java.util.List):void");
                        }
                    });
                    return;
                }
            }
            return;
        }
        TimonCalendarManager.INSTANCE.getClass();
        if (TimonCalendarManager.LIZ(activity)) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("opened", 1);
            bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject2, "success"));
        } else {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("opened", 0);
            bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject3, "success"));
        }
    }

    public static BridgeResult LIZ(int i, String str, JSONObject jSONObject) {
        BridgeResult bridgeResultLIZIZ = C1145950fok.LIZIZ(i, jSONObject, str);
        C1156380g5Z.onAppLogEvent("show_rewarded_video_ad_jsb_callback", bridgeResultLIZIZ.toJSON());
        return bridgeResultLIZIZ;
    }

    @BridgeMethod(sync = "ASYNC", value = "openChatRoom")
    public final void openChatRoom(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("enter_from") String str, @BridgeParam("uid") String str2) {
        IExternalConversationService conversationService;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (conversationService = iIMServiceCreateIIMServicebyMonsterPlugin.getConversationService()) != null) {
            conversationService.LJJI(str, str2, new ALambdaS909S0100000_25(bridgeContext, 132));
        }
    }

    @BridgeMethod(sync = "ASYNC", value = "luckycatShowRewardToast")
    public final void luckycatOpenRewardVideoAd(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("text") String str, @BridgeParam("amount") Integer num) throws JSONException {
        int iIntValue;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        AbstractC1122990fDi abstractC1122990fDi = new AbstractC1122990fDi() { // from class: X.0fIi
            @Override // X.AbstractC1122990fDi
            public final void LIZIZ(Context context, JSONObject jSONObject, Function3<? super Integer, ? super String, ? super JSONObject, Unit> callback) throws JSONException {
                InterfaceC1126030fIc toastService;
                C1126060fIf c1126060fIfLIZ;
                Intrinsics.checkNotNullParameter(callback, "callback");
                JSONObject jSONObject2 = new JSONObject();
                String strOptString = jSONObject.optString("text");
                int iOptInt = jSONObject.optInt("amount", 0);
                if (strOptString != null && strOptString.length() != 0) {
                    if (iOptInt > 0 && !TextUtils.isEmpty(strOptString)) {
                        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                        if (iGoldBoosterServiceLIZ != null && (toastService = iGoldBoosterServiceLIZ.getToastService()) != null && (c1126060fIfLIZ = toastService.LIZ()) != null) {
                            c1126060fIfLIZ.LIZJ(iOptInt, strOptString);
                            return;
                        }
                        return;
                    }
                    PolarisToastUtils.LIZJ(1, context, strOptString);
                    return;
                }
                JSONObject jSONObjectPut = jSONObject2.put("err_code", 3).put("err_message", "input_params_empty");
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                callback.invoke(1, "success", jSONObjectPut);
            }
        };
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("text", str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        jSONObject.put("amount", iIntValue);
        abstractC1122990fDi.LIZ(bridgeContext, jSONObject);
    }

    @BridgeMethod(sync = "ASYNC", value = "updateGecko")
    public final void updateGecko(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("group") String group, @BridgeParam("channel") String channel) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (SystemClock.elapsedRealtime() - 0 < 600000) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorCode", 1);
            bridgeContext.callback(C1145950fok.LIZIZ(0, jSONObject, "interval"));
        } else {
            TextUtils.isEmpty(group);
            GoldBoosterDowngradeImpl.LIZ();
        }
    }

    @BridgeMethod(sync = "ASYNC", value = "openRedPacket")
    public final void openRedPacket(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("store_key") String storeKey, @BridgeParam("enter_from") String enterFrom) throws JSONException {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(storeKey, "storeKey");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRedPacket Call key = ");
        sb.append(storeKey);
        sb.append(" enterFrom = ");
        sb.append(enterFrom);
        ALog.d("OpenRedPacket", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(storeKey)) {
            str = "default_store_key";
        } else {
            str = storeKey;
        }
        if (TextUtils.isEmpty(enterFrom)) {
            str2 = "h5";
        } else {
            str2 = enterFrom;
        }
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null && iGoldBoosterServiceLIZ.checkAndTryInit()) {
            Lazy lazy = ClearOpenRedPacketUtils.LIZ;
            if (((Boolean) ClearOpenRedPacketUtils.LIZ.getValue()).booleanValue()) {
                ((CopyOnWriteArrayList) ClearOpenRedPacketUtils.LIZIZ.getValue()).add(str);
            }
            if (C1150310fvm.LIZ().LIZLLL(str, Boolean.FALSE)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("back_code", -2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Store Key [");
                sb2.append(str);
                sb2.append("] has been used");
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Store Key [");
                sb3.append(str);
                sb3.append("] has been used");
                bridgeContext.callback(C1145950fok.LIZIZ(0, jSONObject, StringBuilderCache.release(sb3)));
                ALog.d("OpenRedPacket", "return by step 2");
                return;
            }
            C1142340fiv.LIZ(str2, false).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS42S2100000_25(bridgeContext, enterFrom, storeKey, 0), 80), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(bridgeContext, 133), 80));
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("back_code", -1);
        jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, "LuckyCat SDK has not init.");
        bridgeContext.callback(C1145950fok.LIZIZ(0, jSONObject2, "LuckyCat SDK has not init."));
        ALog.d("OpenRedPacket", "return by step 1");
    }

    @BridgeMethod(sync = "ASYNC", value = "luckycatContactsAuthAlert")
    public final void luckycatContactsAuthAlert(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("enter_from") String enterFrom, @BridgeParam("enter_method") String enterMethod, @BridgeParam(Scene.SCENE_SERVICE) String scene) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(scene, "scene");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", enterFrom);
        jSONObject.put("enter_method", enterMethod);
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        new C1146230fpC().LIZ(bridgeContext, jSONObject);
    }

    @BridgeMethod(sync = "ASYNC", value = "setStorageItem")
    public final void setStorageItem(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("key") String key, @BridgeParam("value") String value, @BridgeParam("expired") long j) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", key);
        jSONObject.put("value", value);
        jSONObject.put("expired", j);
        C1106100emT c1106100emT = C1106100emT.LIZ;
        c1106100emT.getClass();
        JSONObject jSONObject2 = new JSONObject();
        c1106100emT.LIZ(null, jSONObject, jSONObject2);
        bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject2, "success"));
    }

    @BridgeMethod(sync = "ASYNC", value = "realNameAuth")
    public final void realNameAuth(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("button_text") String buttonText, @BridgeParam("desc") String desc, @BridgeParam("position") String position, @BridgeParam(MiPushMessage.KEY_TITLE) String title) throws JSONException {
        IRealNameService iRealNameServiceLIZ;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(title, "title");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("button_text", buttonText);
        jSONObject.put("desc", desc);
        jSONObject.put("position", position);
        jSONObject.put(MiPushMessage.KEY_TITLE, title);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRealNameService.class, false);
        if (serviceFromMap != null) {
            iRealNameServiceLIZ = (IRealNameService) serviceFromMap;
        } else {
            iRealNameServiceLIZ = RealNameDummyServiceImpl.LIZ();
        }
        if (iRealNameServiceLIZ.showRealNameDialogWithIcon(jSONObject)) {
            bridgeContext.callback(C1145950fok.LIZIZ(1, null, "show dialog success"));
        } else {
            bridgeContext.callback(C1145950fok.LIZIZ(0, null, "show dialog fail"));
        }
    }

    @BridgeMethod(sync = "ASYNC", value = "luckycatRecommendFriends")
    public final void luckycatRecommendFriends(@BridgeContext final IBridgeContext bridgeContext, @BridgeParam("status_extra") String str, @BridgeParam("task_id") String str2, @BridgeParam("task_name") String str3, @BridgeParam("task_key") String str4) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_extra", str);
        jSONObject.put("task_id", str2);
        jSONObject.put("task_name", str3);
        jSONObject.put("task_key", str4);
        new AbstractC1106090emS() { // from class: X.0foR
        }.getClass();
        String strLIZ = null;
        Activity activity = bridgeContext.getActivity();
        InterfaceC1145690foK interfaceC1145690foK = new InterfaceC1145690foK() { // from class: X.0fob
            @Override // X.InterfaceC1145690foK
            public final void LIZ(int i, String dataMsg) {
                Intrinsics.checkNotNullParameter(dataMsg, "dataMsg");
                IBridgeContext iBridgeContext = bridgeContext;
                if (iBridgeContext != null) {
                    iBridgeContext.callback(C1145950fok.LIZIZ(1, C1145890foe.LIZ(i, dataMsg, new JSONObject()), "success"));
                }
            }
        };
        if (activity != null && (activity instanceof FragmentActivity)) {
            RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getRecommendDialogService();
            String strOptString = jSONObject.optString("status_extra");
            if (!TextUtils.isEmpty(strOptString)) {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                if (jSONObject2.length() != 0) {
                    Lazy lazy = RecommendTaskManager.LIZ;
                    jSONObject2.optBoolean("task_complete");
                    String strOptString2 = jSONObject2.optString("follow_tip_text");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    RecommendTaskManager.LIZIZ(strOptString2);
                    strLIZ = RecommendTaskManager.LIZ(jSONObject2);
                    ALog.d("RecommendDialog", "not empty");
                } else {
                    ALog.d("RecommendDialog", "empty");
                }
            }
            String strOptString3 = jSONObject.optString("task_id");
            String strOptString4 = jSONObject.optString("task_name");
            String strOptString5 = jSONObject.optString("task_key");
            if (strLIZ != null) {
                z = true;
            } else {
                z = false;
            }
            Intrinsics.checkNotNull(strOptString3);
            Intrinsics.checkNotNull(strOptString5);
            Intrinsics.checkNotNull(strOptString4);
            new RecommendConfig(z, strLIZ, strOptString3, strOptString5, strOptString4);
            interfaceC1145690foK.LIZ(3, "网络错误");
            return;
        }
        bridgeContext.callback(C1145950fok.LIZIZ(0, null, "fail"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @BridgeMethod(sync = "ASYNC", value = "shareVideoTaskWeekly")
    public final void shareVideoTaskWeekly(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("gif_url") JSONObject gifUrl, @BridgeParam("download_url") JSONObject downloadUrl, @BridgeParam("share_desc") String shareDesc, @BridgeParam("success_toast") String shareToast) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(gifUrl, "gifUrl");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(shareDesc, "shareDesc");
        Intrinsics.checkNotNullParameter(shareToast, "shareToast");
        if (bridgeContext.getActivity() != null && (bridgeContext.getActivity() instanceof FragmentActivity)) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(gifUrl.optString("uri"));
            Object obj = gifUrl.optJSONArray("middle").get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(obj));
            UrlModel urlModel2 = new UrlModel();
            urlModel2.setUri(downloadUrl.optString("uri"));
            Object obj2 = downloadUrl.optJSONArray("url_list").get(0);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            urlModel2.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(obj2));
            bridgeContext.callback(C1145950fok.LIZIZ(1, null, "success"));
            return;
        }
        bridgeContext.callback(C1145950fok.LIZIZ(0, null, "bridgeContext activity is null"));
    }

    @BridgeMethod(sync = "ASYNC", value = "luckycatEditAvatarName")
    public final void luckycatEditAvatarName(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("avatar_desc") String str, @BridgeParam("config") JSONObject jSONObject, @BridgeParam("finish_button") String str2, @BridgeParam("name_desc") String str3, @BridgeParam("type") String str4) throws JSONException {
        String strLIZ;
        Map<String, C404790FnG> mapLIZIZ;
        String strLIZLLL;
        Map<String, C404790FnG> mapLIZIZ2;
        String strLJ;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("avatar_desc", str);
        jSONObject2.put("config", jSONObject);
        jSONObject2.put("finish_button", str2);
        jSONObject2.put("name_desc", str3);
        jSONObject2.put("type", str4);
        new AbstractC1106090emS() { // from class: X.0fof
        }.getClass();
        String strLIZJ = null;
        Activity activity = bridgeContext.getActivity();
        if (activity != null && (activity instanceof FragmentActivity)) {
            C1145830foY c1145830foY = (C1145830foY) GsonProtectorUtils.fromJson(new Gson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), C1145830foY.class);
            if (c1145830foY != null) {
                strLIZ = c1145830foY.LIZ();
                mapLIZIZ = c1145830foY.LIZIZ();
            } else {
                strLIZ = null;
                mapLIZIZ = null;
            }
            SpannableStringBuilder spannableStringBuilderLIZ = C430710Gny.LIZ(strLIZ, mapLIZIZ);
            if (c1145830foY != null) {
                strLIZLLL = c1145830foY.LIZLLL();
                mapLIZIZ2 = c1145830foY.LIZIZ();
            } else {
                strLIZLLL = null;
                mapLIZIZ2 = null;
            }
            SpannableStringBuilder spannableStringBuilderLIZ2 = C430710Gny.LIZ(strLIZLLL, mapLIZIZ2);
            if (c1145830foY != null) {
                strLIZJ = c1145830foY.LIZJ();
                strLJ = c1145830foY.LJ();
            } else {
                strLJ = null;
            }
            new EditAvatarNameConfig(spannableStringBuilderLIZ, strLIZJ, spannableStringBuilderLIZ2, strLJ);
            InterfaceC1145930foi editAvatarNameDialogService = C19512111Fk.LIZIZ.getEditAvatarNameDialogService();
            if (editAvatarNameDialogService != null) {
                editAvatarNameDialogService.show((FragmentActivity) activity);
                return;
            }
            return;
        }
        bridgeContext.callback(C1145950fok.LIZIZ(0, null, "fail"));
    }

    @BridgeMethod(sync = "ASYNC", value = "ttpay")
    public final void ttpay(@BridgeContext final IBridgeContext bridgeContext, @BridgeParam("sdk_info") JSONObject jSONObject, @BridgeParam("service") int i, @BridgeParam("sub_way") String str, @BridgeParam("ext") String str2, @BridgeParam("referer") String str3) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttpay sdk_info=");
        sb.append(jSONObject);
        sb.append(", service=");
        sb.append(i);
        sb.append(", sub_way=");
        sb.append(str);
        sb.append(", ext=");
        sb.append(str2);
        sb.append(", referer=");
        sb.append(str3);
        ALog.d("LuckyCatJsBridgeModule", StringBuilderCache.release(sb));
        TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
        companion.setContext(ActivityStack.getTopActivity());
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        companion.setAid(String.valueOf(appContextManager.getAppId()));
        companion.setDid(DeviceRegisterManager.getDeviceId());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("channel", appContextManager.getChannel());
        linkedHashMap.put("iid", DeviceRegisterManager.getInstallId());
        companion.setRiskInfoParams(linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("sessionid", C1280830jKI.LIZLLL());
        companion.setLoginToken(linkedHashMap2);
        companion.setObserver(new TTCJPayObserver() { // from class: X.0WAA
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onMonitor(String str4, int i2, JSONObject jSONObject2) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onPayCallback(TTCJPayResult tTCJPayResult) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onWebViewInit(WeakReference<WebView> weakReference) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onEvent(String str4, Map<String, String> map) {
                Map<String, String> linkedHashMap3 = map;
                if (str4 != null) {
                    if (linkedHashMap3 == null) {
                        linkedHashMap3 = new LinkedHashMap<>();
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str4, linkedHashMap3, "com.ss.android.ugc.aweme.jsb.LuckyCatJsBridgeModule", "com.ss.android.ugc.aweme.jsb.LuckyCatJsBridgeModule$ttpay$1", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                }
            }
        });
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        companion.pay(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, i, str, str3, str2, new IH5PayCallback() { // from class: X.0foX
            @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
            public final void onResult(int i2, String str4) throws JSONException {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ttpay onResult, code=");
                sb2.append(i2);
                sb2.append(", msg=");
                sb2.append(str4);
                ALog.d("LuckyCatJsBridgeModule", StringBuilderCache.release(sb2));
                IBridgeContext iBridgeContext = bridgeContext;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", i2);
                jSONObject2.put("msg", str4);
                iBridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject2, "show dialog success"));
                TTCJPayUtils.Companion.getInstance().releaseAll();
            }
        });
    }

    @BridgeMethod(sync = "ASYNC", value = "luckycatShareVideoRedpacket")
    public final void luckycatShareVideoRedpacket(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("redpacket_num") String str, @BridgeParam("item_id") String str2, @BridgeParam("schema") String str3, @BridgeParam("schema_type") String str4, @BridgeParam("object_id") String str5, @BridgeParam("extra_params") String str6) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("redpacket_num", str);
        jSONObject.put("item_id", str2);
        jSONObject.put("schema", str3);
        jSONObject.put("schema_type", str4);
        jSONObject.put("object_id", str5);
        jSONObject.put("extra_params", str6);
        C1145630foE c1145630foE = C1145630foE.LIZ;
        c1145630foE.getClass();
        JSONObject jSONObject2 = new JSONObject();
        if (c1145630foE.LIZ(bridgeContext.getActivity(), jSONObject, jSONObject2)) {
            bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject2, "success"));
        } else {
            bridgeContext.callback(C1145950fok.LIZIZ(0, jSONObject2, "fail"));
        }
    }

    @BridgeMethod(sync = "ASYNC", value = "addCalendarEventV2")
    public final void addCalendarEventV2(@BridgeContext final IBridgeContext bridgeContext, @BridgeParam("remind_tag") String reminderTag, @BridgeParam("remind_title") String remindTitle, @BridgeParam("remind_time") int i, @BridgeParam("duration_minutes") int i2, @BridgeParam("remind_count") int i3, @BridgeParam("begin_day") int i4, @BridgeParam("remind_alarm_time") int i5) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(reminderTag, "reminderTag");
        Intrinsics.checkNotNullParameter(remindTitle, "remindTitle");
        Activity activity = bridgeContext.getActivity();
        if (activity != null) {
            CalendarReminderManagerProxyNew calendarReminderManagerProxyNew = new CalendarReminderManagerProxyNew(activity);
            Activity activity2 = bridgeContext.getActivity();
            Intrinsics.checkNotNull(activity2);
            calendarReminderManagerProxyNew.LIZJ(activity2, reminderTag, remindTitle, i, i2, i3, i4, i5, new InterfaceC1146120fp1() { // from class: X.0fnj
                @Override // X.InterfaceC1146120fp1
                public final void onResult(int i6) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 == 3) {
                                bridgeContext.callback(C1145950fok.LIZIZ(0, null, C817760Vvn.LJFF(R.string.__res_0x7f113659)));
                                return;
                            }
                            return;
                        }
                        bridgeContext.callback(C1145950fok.LIZIZ(0, null, "failed"));
                        return;
                    }
                    bridgeContext.callback(C1145950fok.LIZIZ(1, null, "success"));
                }
            });
        }
    }

    @BridgeMethod(sync = "ASYNC", value = "shareTeachVideo")
    public final void shareTeachVideo(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("aid") String aid, @BridgeParam("coinCount") int i, @BridgeParam("countDownDuration") int i2, @BridgeParam("desc") String desc, @BridgeParam("downloadUrl") JSONArray downloadUrlArray, @BridgeParam("playUrl") JSONArray playUrlArray, @BridgeParam("enter_from") String enterFrom, @BridgeParam("isPrefetch") int i3) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(downloadUrlArray, "downloadUrlArray");
        Intrinsics.checkNotNullParameter(playUrlArray, "playUrlArray");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        JSONObject jSONObject = new JSONObject();
        LIZIZ(downloadUrlArray);
        if (CollectionUtils.isEmpty(LIZIZ(playUrlArray))) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("message", "play_url is empty");
            bridgeContext.callback(C1145950fok.LIZIZ(0, jSONObject2, "play_url is empty"));
        } else {
            if (i3 != 0) {
                if (i3 != 1) {
                    jSONObject.put("is_prefetch", -1);
                } else {
                    jSONObject.put("is_prefetch", 1);
                }
            } else {
                jSONObject.put("is_prefetch", 0);
            }
            bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject, "success"));
        }
    }

    @BridgeMethod(sync = "ASYNC", value = "luckycatTopMessage")
    public final void luckycatTopMessageBridge(@BridgeContext IBridgeContext bridgeContext, @BridgeParam("icon") String icon, @BridgeParam("schema") String schema, @BridgeParam("btn_text") String btnText, @BridgeParam("duration") long j, @BridgeParam("activity_name") String activityName, @BridgeParam("position") String position, @BridgeParam(MiPushMessage.KEY_TITLE) String title, @BridgeParam("title_config") JSONObject titleConfig, @BridgeParam(MiPushMessage.KEY_CONTENT) String content, @BridgeParam("content_config") JSONObject contentConfig) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleConfig, "titleConfig");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(contentConfig, "contentConfig");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("icon", icon);
        jSONObject.put("schema", schema);
        jSONObject.put("btn_text", btnText);
        jSONObject.put("duration", j);
        jSONObject.put("activity_name", activityName);
        jSONObject.put("position", position);
        jSONObject.put(MiPushMessage.KEY_TITLE, title);
        jSONObject.put("title_config", titleConfig);
        jSONObject.put(MiPushMessage.KEY_CONTENT, content);
        jSONObject.put("content_config", contentConfig);
        C1106140emX c1106140emX = C1106140emX.LIZ;
        c1106140emX.getClass();
        JSONObject jSONObject2 = new JSONObject();
        if (c1106140emX.LIZ(bridgeContext.getActivity(), jSONObject, jSONObject2)) {
            bridgeContext.callback(C1145950fok.LIZIZ(1, jSONObject2, "success"));
        } else {
            bridgeContext.callback(C1145950fok.LIZIZ(0, jSONObject2, "fail"));
        }
    }
}
