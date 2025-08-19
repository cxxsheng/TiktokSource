package com.bytedance.ug.sdk.luckydog.task.keep;

import O.O;
import X.AbstractC20487214zL;
import X.C1127650fLE;
import X.C1153290g0a;
import X.C1162190gEw;
import X.C1222370ho0;
import X.C14VJ;
import X.C20298914Oa;
import X.C20465214vn;
import X.C20473214x5;
import X.C20474714xK;
import X.C20475814xV;
import X.C20475914xW;
import X.C20476114xY;
import X.C20481614yR;
import X.C20481714yS;
import X.C20482014yV;
import X.C20482214yX;
import X.C20482814yd;
import X.C20483314yi;
import X.C20484814yx;
import X.C20484914yy;
import X.C20486514zE;
import X.C462330Hxs;
import X.C960550azi;
import X.InterfaceC20473014x3;
import X.InterfaceC20473114x4;
import X.InterfaceC20477614xn;
import X.InterfaceC20481514yQ;
import X.InterfaceC20484014yp;
import X.InterfaceC2192011Ajs;
import X.InterfaceC470200IPf;
import X.RunnableC20472914x2;
import android.R;
import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IHasActionCallback;
import com.bytedance.ug.sdk.luckydog.api.depend.container.model.ActionCheckModel;
import com.bytedance.ug.sdk.luckydog.api.jsb.bridge.LuckyDogBridgeUtilsKt;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.model.CrossZoneUserType;
import com.bytedance.ug.sdk.luckydog.api.model.LuckyDogCrossType;
import com.bytedance.ug.sdk.luckydog.api.model.LuckyDogSchemaBean;
import com.bytedance.ug.sdk.luckydog.api.model.SchemaAckType;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantModel;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.task.AppActivateManager;
import com.bytedance.ug.sdk.luckydog.task.AppActivateTimerManager;
import com.bytedance.ug.sdk.luckydog.task.CrossZoneUserManager;
import com.bytedance.ug.sdk.luckydog.task.activation.LuckyActivationTask;
import com.bytedance.ug.sdk.luckydog.task.newTimer.LuckyNewTimerManager;
import com.bytedance.ug.sdk.luckydog.task.newTimer.ReShowCallback;
import com.bytedance.ug.sdk.luckydog.task.newTimer.TaskReShowCallback;
import com.bytedance.ug.sdk.luckydog.task.pendant.LuckyDogPendantManager;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.executor.NormalTimerTaskExecutor;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS217S1100000_41;
import kotlin.jvm.internal.ALambdaS27S0401000_41;
import kotlin.jvm.internal.ALambdaS7S1301000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyDogTaskConfig implements ILuckyDogTaskConfig {
    public static final Companion Companion = new Companion();
    public final AtomicBoolean hasInit = new AtomicBoolean(false);
    public final AppLifecycleCallback mCallback = new EmptyLifecycleCallback() { // from class: com.bytedance.ug.sdk.luckydog.task.keep.LuckyDogTaskConfig$mCallback$1
        @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
        public void onEnterBackground(Activity activity) {
            super.onEnterBackground(activity);
            if (C20475814xV.LIZ()) {
                LuckyDogLogger.i("LuckyDogTaskConfig", "onEnterBackground() 为新逻辑，return");
                return;
            }
            AppActivateTimerManager.getInstance().LIZLLL();
            if (this.this$0.useDefaultSceneTimerTask) {
                C20482014yV c20482014yV = C20483314yi.LIZ;
                c20482014yV.getClass();
                LuckyDogLogger.i("LuckyDogSceneTimeManager", "onEnterBackground() on call");
                c20482014yV.LIZIZ = true;
                if (!c20482014yV.LIZJ) {
                    c20482014yV.LIZLLL = false;
                }
                c20482014yV.LIZIZ();
                return;
            }
            AppActivateTimerManager.getInstance().checkUpload(false);
        }

        @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
        public void onEnterForeground(Activity activity) {
            super.onEnterForeground(activity);
            if (C20475814xV.LIZ()) {
                LuckyDogLogger.i("LuckyDogTaskConfig", "onEnterForeground() 为新逻辑，return");
                return;
            }
            if (this.this$0.useDefaultSceneTimerTask) {
                C20482014yV c20482014yV = C20483314yi.LIZ;
                c20482014yV.getClass();
                LuckyDogLogger.i("LuckyDogSceneTimeManager", "onEnterForeground() on call");
                c20482014yV.LIZIZ = false;
                c20482014yV.LIZLLL = true;
                c20482014yV.LIZ();
            }
        }
    };
    public boolean useDefaultSceneTimerTask;

    public static final class Companion {
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public InterfaceC2192011Ajs getLuckyActivationTaskService() {
        return new LuckyActivationTask();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void handleClipboard() throws JSONException {
        AppActivateManager.getInstance().handleClipboard();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public ConcurrentHashMap<String, Class<? extends BaseActionTaskExecutor>> getRegisteredActionExecutor() {
        ConcurrentHashMap<String, Class<? extends BaseActionTaskExecutor>> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.put("lucky_normal_timing_task", NormalTimerTaskExecutor.class);
        return concurrentHashMap;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public List<Class<? extends XBridgeMethod>> getXBridge() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C1162190gEw.class);
        arrayList.add(C1153290g0a.class);
        return arrayList;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void onAccountBindUpdate() {
        C20484914yy.B.getClass();
        C20484914yy.LJJIJIIJIL("account_bind");
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void tryReportAppActivate() {
        AppActivateManager.getInstance().LJFF(false);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void checkUpload() {
        if (C20475814xV.LIZ()) {
            LuckyDogLogger.i("LuckyDogTaskConfig", "checkUpload() 为新逻辑，return");
        } else {
            AppActivateTimerManager.getInstance().checkUpload(false);
        }
    }

    public final void doSilentReport() {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
        if (luckyDogSDKApiManager.LJ()) {
            C20473214x5.c.getClass();
            LuckyDogApiConfigManager.INSTANCE.execute(RunnableC20472914x2.a);
            return;
        }
        LuckyDogLogger.i("LuckyDogTaskConfig", "init() 为新逻辑，没有同意隐私弹窗，pending");
        LuckyDogSDKApiManager luckyDogSDKApiManager2 = LuckyDogSDKApiManager.getInstance();
        InterfaceC20473114x4 interfaceC20473114x4 = new InterfaceC20473114x4() { // from class: com.bytedance.ug.sdk.luckydog.task.keep.LuckyDogTaskConfig.doSilentReport.1
            @Override // X.InterfaceC20473114x4
            public void invoke() {
                C20473214x5.c.getClass();
                LuckyDogApiConfigManager.INSTANCE.execute(RunnableC20472914x2.a);
            }
        };
        if (luckyDogSDKApiManager2.LJJIIJ.contains(interfaceC20473114x4)) {
            return;
        }
        luckyDogSDKApiManager2.LJJIIJ.add(interfaceC20473114x4);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public ActionCheckModel getLastCheckRecord() {
        CrossZoneUserManager.INSTANCE.getClass();
        String cacheStr = SharePrefHelper.getInstance("cross_zone_user_check_config").getPref("last_check_record", "");
        Intrinsics.checkExpressionValueIsNotNull(cacheStr, "cacheStr");
        if (!StringsKt__StringsKt.isBlank(cacheStr)) {
            return (ActionCheckModel) GsonProtectorUtils.fromJson(new Gson(), cacheStr, ActionCheckModel.class);
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public PendantModel getPendantModel() {
        if (!C20475814xV.LIZ()) {
            LuckyDogLogger.i("LuckyDogTaskConfig", "getPendantModel() 走旧的挂件逻辑");
            LuckyDogPendantManager.p.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get pendantModel pendantModel = ");
            sb.append(LuckyDogPendantManager.a);
            LuckyDogLogger.i("LuckyDogPendantManager", StringBuilderCache.release(sb));
            return LuckyDogPendantManager.a;
        }
        return null;
    }

    private final boolean isHasCounterTask() {
        Set<String> setLIZJ = C20465214vn.LIZJ();
        JSONArray jSONArrayLIZIZ = C20465214vn.LIZIZ(setLIZJ);
        int length = jSONArrayLIZIZ.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            try {
                String string = JSONArrayProtectorUtils.getString(jSONArrayLIZIZ, i);
                if (Intrinsics.areEqual("ack_count_type", SharePrefHelper.getInstance().getPref(string, "ack_time_type"))) {
                    ((CopyOnWriteArraySet) setLIZJ).remove(string);
                    z = true;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.keep.LuckyDogTaskConfig", "isHasCounterTask", "org/json/JSONException", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        return z;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void onPrivacyOk() throws JSONException {
        SharePrefHelper sharePrefHelper = C462330Hxs.LIZ;
        LuckyDogLogger.i("AppActivateHelper", "onPrivacyOK onCall");
        C462330Hxs.LIZLLL.set(true);
        if (C462330Hxs.LJ.get()) {
            C462330Hxs.LIZ();
        }
        AppActivateManager appActivateManager = AppActivateManager.getInstance();
        appActivateManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPrivacyOk() on call; mIsPrivacyOk = ");
        sb.append(appActivateManager.f);
        sb.append(" isForeGround: ");
        sb.append(LifecycleSDK.isAppForeground());
        sb.append(" isAppVisible(): ");
        sb.append(LifecycleSDK.isAppVisible());
        LuckyDogLogger.i("AppActivateManager", StringBuilderCache.release(sb));
        if (!appActivateManager.f) {
            appActivateManager.f = true;
            if (appActivateManager.s) {
                appActivateManager.LJFF(false);
                appActivateManager.s = false;
            }
            if (appActivateManager.j) {
                appActivateManager.LJIIIIZZ(appActivateManager.g, appActivateManager.i, appActivateManager.h.booleanValue(), false);
                appActivateManager.j = false;
                appActivateManager.g = "";
                appActivateManager.i = "";
                appActivateManager.h = Boolean.FALSE;
            }
        }
        CrossZoneUserManager crossZoneUserManager = CrossZoneUserManager.INSTANCE;
        crossZoneUserManager.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onPrivacyOk call, isPrivacyOk： ");
        sb2.append(CrossZoneUserManager.LIZJ);
        sb2.append(", pendingToken: ");
        sb2.append(CrossZoneUserManager.LJFF);
        sb2.append(", pendingTaskType: ");
        sb2.append(CrossZoneUserManager.LJI);
        LuckyDogLogger.i("CrossZoneUserManager", StringBuilderCache.release(sb2));
        if (!CrossZoneUserManager.LIZJ) {
            CrossZoneUserManager.LIZJ = true;
            if (CrossZoneUserManager.LIZLLL && !TextUtils.isEmpty(CrossZoneUserManager.LJFF)) {
                crossZoneUserManager.uploadCrossZoneAckAction(CrossZoneUserManager.LJFF, CrossZoneUserManager.LJI);
                CrossZoneUserManager.LIZLLL = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x01a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a9  */
    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void init() {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.task.keep.LuckyDogTaskConfig.init():void");
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void stopTaskTimer(String str) {
        C20484814yx.LJFF.LIZIZ(str);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void onAccountRefresh(boolean z) {
        C20484914yy.B.getClass();
        C20484914yy.LJJIJIIJIL("account_switch");
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void startTaskTimer(String str) {
        C20484814yx c20484814yx = C20484814yx.LJFF;
        synchronized (c20484814yx) {
            c20484814yx.LIZ(-1, str);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void hidePendant(Activity activity) {
        if (!C20475814xV.LIZ()) {
            LuckyDogLogger.i("LuckyDogTaskConfig", "hidePendant() 走旧的挂件逻辑");
            UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(activity, 128));
        } else {
            LuckyDogLogger.i("LuckyDogTaskConfig", "hidePendant() 走新的挂件逻辑，不依赖这个方法");
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void hidePendantInFrameLayout(FrameLayout frameLayout) {
        if (!C20475814xV.LIZ()) {
            LuckyDogLogger.i("LuckyDogTaskConfig", "hidePendantInFrameLayout() 走旧的挂件逻辑");
            UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(frameLayout, 129));
        } else {
            LuckyDogLogger.i("LuckyDogTaskConfig", "hidePendantInFrameLayout() 走新的挂件逻辑，不依赖这个方法");
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void stopTaskById(String str) {
        C20484914yy.B.getClass();
        ActionTaskManager.INSTANCE.getClass();
        BaseActionTaskExecutor baseActionTaskExecutorLJJIJLIJ = ActionTaskManager.LJJIJLIJ(str);
        if ((baseActionTaskExecutorLJJIJLIJ instanceof AbstractC20487214zL) && baseActionTaskExecutorLJJIJLIJ != null) {
            baseActionTaskExecutorLJJIJLIJ.stop();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public boolean isThirdPartyExchangeSchema(String str) {
        Uri uri;
        List<String> list = C20476114xY.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isThirdPartyUnionSchema() on call; schema = ");
        sb.append(str);
        LuckyDogLogger.i("ThirdPartyExchangeManager", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || !Intrinsics.areEqual("luckydog", uri.getHost()) || !Intrinsics.areEqual("/exchange", uri.getPath())) {
            return false;
        }
        return true;
    }

    public boolean enableShowBubble(String str) {
        Gson gson = C14VJ.LIZ;
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            LuckyDogALog.i("WidgetBubbleManager", O.C("enableShowBubble widgetName =", str));
        } else {
            try {
                if (C14VJ.LIZIZ == null) {
                    C14VJ.LIZIZ = (CopyOnWriteArrayList) C14VJ.LIZ.fromJson(SharePrefHelper.getInstance().getPref("lucky_widget_bubble_sp", ""), new TypeToken<CopyOnWriteArrayList<C20298914Oa>>() { // from class: X.14VL
                    }.getType());
                }
                CopyOnWriteArrayList<C20298914Oa> copyOnWriteArrayList = C14VJ.LIZIZ;
                if (copyOnWriteArrayList != null) {
                    Iterator<C20298914Oa> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        C20298914Oa next = it.next();
                        if (Intrinsics.areEqual(next.LIZ, str)) {
                            z = next.LIZJ;
                            return z;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.w.WidgetBubbleManager", "enableShowBubble", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogALog.i("WidgetBubbleManager", O.C("enableShowBubble fail, e=", e.getMessage()));
                return z;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        r0 = r1.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (r0 == null) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getBubbleText(java.lang.String r8) {
        /*
            r7 = this;
            com.google.gson.Gson r0 = X.C14VJ.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            java.lang.String r6 = "WidgetBubbleManager"
            java.lang.String r5 = ""
            if (r0 == 0) goto L16
            java.lang.String r0 = "getBubbleText widgetName ="
            java.lang.String r0 = O.O.C(r0, r8)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog.i(r6, r0)
        L15:
            return r5
        L16:
            java.util.concurrent.CopyOnWriteArrayList<X.14Oa> r0 = X.C14VJ.LIZIZ     // Catch: java.lang.Exception -> L58
            if (r0 != 0) goto L37
            com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper r1 = com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper.getInstance()     // Catch: java.lang.Exception -> L58
            java.lang.String r0 = "lucky_widget_bubble_sp"
            java.lang.String r2 = r1.getPref(r0, r5)     // Catch: java.lang.Exception -> L58
            com.google.gson.Gson r1 = X.C14VJ.LIZ     // Catch: java.lang.Exception -> L58
            X.14VM r0 = new X.14VM     // Catch: java.lang.Exception -> L58
            r0.<init>()     // Catch: java.lang.Exception -> L58
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L58
            java.lang.Object r0 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L58
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0     // Catch: java.lang.Exception -> L58
            X.C14VJ.LIZIZ = r0     // Catch: java.lang.Exception -> L58
        L37:
            java.util.concurrent.CopyOnWriteArrayList<X.14Oa> r0 = X.C14VJ.LIZIZ     // Catch: java.lang.Exception -> L58
            if (r0 == 0) goto L15
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> L58
        L3f:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L58
            if (r0 == 0) goto L15
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Exception -> L58
            X.14Oa r1 = (X.C20298914Oa) r1     // Catch: java.lang.Exception -> L58
            java.lang.String r0 = r1.LIZ     // Catch: java.lang.Exception -> L58
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)     // Catch: java.lang.Exception -> L58
            if (r0 == 0) goto L3f
            java.lang.String r0 = r1.LIZIZ     // Catch: java.lang.Exception -> L58
            if (r0 == 0) goto L15
            return r0
        L58:
            r4 = move-exception
            java.lang.String r3 = "c.b.ug.sd.luc.ta.w.WidgetBubbleManager"
            java.lang.String r2 = "getBubbleText"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "getBubbleText fail, e="
            java.lang.String r0 = r4.getMessage()
            java.lang.String r0 = O.O.C(r1, r0)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog.i(r6, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.task.keep.LuckyDogTaskConfig.getBubbleText(java.lang.String):java.lang.String");
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void onBasicModeRefresh(boolean z) {
        C20484914yy.B.getClass();
        if (z) {
            C20484914yy.LJJIJIIJIL("base_mode");
        }
        if (C20475814xV.LIZ()) {
            LuckyDogLogger.i("LuckyDogTaskConfig", "onBasicModeRefresh LuckyNewTimerAB.isEnableNewTimer() = false");
            LuckyNewTimerManager.LJIILLIIL.getClass();
            LuckyNewTimerManager.LIZJ().a = z;
            Lazy lazy = LuckyNewTimerManager.LJIIJ;
            KProperty[] kPropertyArr = LuckyNewTimerManager.LIZ;
            ((C20481614yR) lazy.getValue()).a = z;
            if (!z) {
                InterfaceC20477614xn interfaceC20477614xn = (InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class);
                if (interfaceC20477614xn != null) {
                    LuckyNewTimerManager.LIZJ().getClass();
                    interfaceC20477614xn.LIZLLL("basic_mode");
                }
            } else {
                InterfaceC20477614xn interfaceC20477614xn2 = (InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class);
                if (interfaceC20477614xn2 != null) {
                    LuckyNewTimerManager.LIZJ().getClass();
                    interfaceC20477614xn2.LJ("basic_mode");
                }
            }
            InterfaceC470200IPf interfaceC470200IPf = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class);
            if (interfaceC470200IPf != null) {
                lazy.getValue().getClass();
                interfaceC470200IPf.LIZ("basic_mode");
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void onTeenModeRefresh(boolean z) {
        C20484914yy.B.getClass();
        if (z) {
            C20484914yy.LJJIJIIJIL("teen_mode");
        }
        if (C20475814xV.LIZ()) {
            LuckyDogLogger.i("LuckyDogTaskConfig", "onTeenModeRefresh LuckyNewTimerAB.isEnableNewTimer() = false");
            LuckyNewTimerManager.LJIILLIIL.getClass();
            LuckyNewTimerManager.LIZLLL().a = z;
            Lazy lazy = LuckyNewTimerManager.LJIIJJI;
            KProperty[] kPropertyArr = LuckyNewTimerManager.LIZ;
            ((C20481714yS) lazy.getValue()).a = z;
            if (!z) {
                InterfaceC20477614xn interfaceC20477614xn = (InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class);
                if (interfaceC20477614xn != null) {
                    LuckyNewTimerManager.LIZLLL().getClass();
                    interfaceC20477614xn.LIZLLL("teen_mode");
                }
            } else {
                InterfaceC20477614xn interfaceC20477614xn2 = (InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class);
                if (interfaceC20477614xn2 != null) {
                    LuckyNewTimerManager.LIZLLL().getClass();
                    interfaceC20477614xn2.LJ("teen_mode");
                }
            }
            InterfaceC470200IPf interfaceC470200IPf = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class);
            if (interfaceC470200IPf != null) {
                lazy.getValue().getClass();
                interfaceC470200IPf.LIZ("teen_mode");
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void startTimer(String str) {
        if (C20475814xV.LIZ()) {
            LuckyDogLogger.i("LuckyDogTaskConfig", "startTimer() 为新逻辑，return");
            return;
        }
        if (this.useDefaultSceneTimerTask) {
            C20482014yV c20482014yV = C20483314yi.LIZ;
            c20482014yV.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startTimer(");
            sb.append(str);
            sb.append(") on call;");
            LuckyDogLogger.i("LuckyDogSceneTimeManager", StringBuilderCache.release(sb));
            c20482014yV.LIZLLL = true;
            c20482014yV.LIZJ = true;
            if (!TextUtils.isEmpty(str)) {
                ((CopyOnWriteArraySet) c20482014yV.LJ).add(str);
            } else {
                ((CopyOnWriteArraySet) c20482014yV.LJ).add("null_read_scene");
            }
            c20482014yV.LIZ();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void stopTimer(String str) {
        if (C20475814xV.LIZ()) {
            LuckyDogLogger.i("LuckyDogTaskConfig", "stopTimer() 为新逻辑，return");
            return;
        }
        if (this.useDefaultSceneTimerTask) {
            C20482014yV c20482014yV = C20483314yi.LIZ;
            c20482014yV.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopTimer(");
            sb.append(str);
            sb.append(") on call;");
            LuckyDogLogger.i("LuckyDogSceneTimeManager", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(str)) {
                ((CopyOnWriteArraySet) c20482014yV.LJ).remove(str);
            } else {
                ((CopyOnWriteArraySet) c20482014yV.LJ).remove("null_read_scene");
            }
            if (((CopyOnWriteArraySet) c20482014yV.LJ).isEmpty()) {
                c20482014yV.LIZJ = false;
                if (c20482014yV.LIZIZ) {
                    c20482014yV.LIZLLL = false;
                }
                c20482014yV.LIZIZ();
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void updateSchemaMap(JSONObject jSONObject) {
        int i;
        AppActivateManager.getInstance().getClass();
        LuckyDogLogger.i("AppActivateManager", "updateSchemaMapSettings onCall");
        if (jSONObject == null) {
            LuckyDogLogger.i("AppActivateManager", "updateSchemaMapSettings()，appSettings is null");
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_key_LuckyDog");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("luckydog_crosszone");
        SharePrefHelper sharePrefHelper = C462330Hxs.LIZ;
        if (jSONObjectOptJSONObject2 == null) {
            return;
        }
        boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("enable_clipboard_read", false);
        boolean zOptBoolean2 = jSONObjectOptJSONObject2.optBoolean("enable_broadcast_send", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSettings onCall, clipboardEnable: ");
        sb.append(zOptBoolean);
        sb.append(", broadcastEnable: ");
        sb.append(zOptBoolean2);
        LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb));
        AtomicInteger atomicInteger = C462330Hxs.LJI;
        int i2 = 1;
        if (zOptBoolean) {
            i = 1;
        } else {
            i = -1;
        }
        atomicInteger.set(i);
        AtomicInteger atomicInteger2 = C462330Hxs.LJII;
        if (!zOptBoolean2) {
            i2 = -1;
        }
        atomicInteger2.set(i2);
        AtomicBoolean atomicBoolean = C462330Hxs.LJFF;
        if (!atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(false);
        C462330Hxs.LIZ();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public boolean handleThirdPartyExchangeSchema(String str) {
        List<String> list = C20476114xY.LIZ;
        LuckyDogLogger.i("ThirdPartyExchangeManager", "handleSchema() on call; schema = " + str);
        boolean zLJIIIIZZ = false;
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("transfer_target");
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = uri.getQueryParameter("luckydog_target_page");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            final JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("transfer_target", queryParameter);
            for (String str2 : queryParameterNames) {
                if (!C20476114xY.LIZ.contains(str2)) {
                    String queryParameter3 = uri.getQueryParameter(str2);
                    if (queryParameter3 == null) {
                        queryParameter3 = "";
                    }
                    jSONObject2.put(str2, queryParameter3);
                }
            }
            jSONObject.put("transfer_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            if (!TextUtils.isEmpty(queryParameter2)) {
                zLJIIIIZZ = LuckyDogSDKApiManager.getInstance().LJIIIIZZ(LuckyDogApiConfigManager.INSTANCE.getAppContext(), queryParameter2, null);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestExternalTransfer() on call; body = ");
            sb.append(jSONObject);
            LuckyDogLogger.i("ThirdPartyExchangeManager", StringBuilderCache.release(sb));
            LuckyDogApiConfigManager.INSTANCE.execute(new Runnable() { // from class: X.0Hxl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        String strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/polaris/task/external/transfer/", jSONObject, true).body();
                        if (TextUtils.isEmpty(strBody)) {
                            LuckyDogLogger.i("ThirdPartyExchangeManager", "transfer request fail, reason: body empty");
                            return;
                        }
                        LuckyDogLogger.i("ThirdPartyExchangeManager", "request finish, code: " + new JSONObject(strBody).optInt("status_code"));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.ThirdPartyExchangeManager$requestExternalTransfer$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        LuckyDogLogger.e("ThirdPartyExchangeManager", th.getLocalizedMessage(), th);
                    }
                }
            });
            C20476114xY.LIZ(queryParameter);
            return zLJIIIIZZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.ThirdPartyExchangeManager", "hsc", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("ThirdPartyExchangeManager", th.getLocalizedMessage(), th);
            return zLJIIIIZZ;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void onDeviceIdUpdate(String str) throws JSONException {
        LuckyDogLogger.i("LuckyDogTaskConfig", "onDeviceIdUpdate onCall, 提示CrossZoneUserManager和AppActivateManager did update");
        CrossZoneUserManager crossZoneUserManager = CrossZoneUserManager.INSTANCE;
        crossZoneUserManager.getClass();
        if (CrossZoneUserManager.LJ && !TextUtils.isEmpty(CrossZoneUserManager.LJFF)) {
            CrossZoneUserManager.LJIIL.compareAndSet(false, true);
            CrossZoneUserManager.LJ = false;
            LuckyDogLogger.i("CrossZoneUserManager", "开始执行被获取did pending的逻辑, 上报 ack_action");
            crossZoneUserManager.uploadCrossZoneAckAction(CrossZoneUserManager.LJFF, CrossZoneUserManager.LJI);
        }
        if (CrossZoneUserManager.LJIIJJI && CrossZoneUserManager.LJII != null && CrossZoneUserManager.LJIIIIZZ != null && CrossZoneUserManager.LJIIIZ != null) {
            CrossZoneUserManager.LJIILIIL.compareAndSet(false, true);
            LuckyDogLogger.i("CrossZoneUserManager", "开始执行被获取did pending的逻辑, 查询 has_action");
            Long l = CrossZoneUserManager.LJII;
            if (l == null) {
                Intrinsics.throwNpe();
            }
            long jLongValue = l.longValue();
            CrossZoneUserType crossZoneUserType = CrossZoneUserManager.LJIIIIZZ;
            if (crossZoneUserType == null) {
                Intrinsics.throwNpe();
            }
            Boolean bool = CrossZoneUserManager.LJIIIZ;
            if (bool == null) {
                Intrinsics.throwNpe();
            }
            crossZoneUserManager.checkIsCrossZoneUser(jLongValue, crossZoneUserType, bool.booleanValue(), CrossZoneUserManager.LJIIJ);
        }
        AppActivateManager appActivateManager = AppActivateManager.getInstance();
        if (appActivateManager.k) {
            appActivateManager.u.compareAndSet(false, true);
            appActivateManager.k = false;
            String str2 = appActivateManager.o;
            str2.getClass();
            switch (str2.hashCode()) {
                case -1986360516:
                    if (str2.equals("case_cross_clipboard_opt")) {
                        appActivateManager.LJI(appActivateManager.l, false);
                        break;
                    }
                    break;
                case -120297629:
                    if (str2.equals("case_schema_reack_install")) {
                        appActivateManager.LJIIIIZZ(appActivateManager.l, appActivateManager.i, appActivateManager.f8130m, false);
                        break;
                    }
                    break;
                case 1122044135:
                    if (str2.equals("case_cross_broadcast_opt")) {
                        appActivateManager.LJII(appActivateManager.l, false);
                        break;
                    }
                    break;
            }
            appActivateManager.l = "";
            appActivateManager.n = "";
            appActivateManager.f8130m = false;
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void handleSchema(String str) throws JSONException {
        TransmitHandler transmitHandler = C20465214vn.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSchema() on call; schema = ");
        sb.append(str);
        LuckyDogLogger.i("TimerTaskHelper", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str)) {
            final LuckyDogSchemaBean luckyDogSchemaBean = LuckyDogSchemaBean.parse(str);
            AppActivateManager.getInstance().getClass();
            SchemaAckType schemaAckType = luckyDogSchemaBean.LJ;
            SchemaAckType schemaAckType2 = SchemaAckType.ACK_TIME;
            if (schemaAckType == schemaAckType2 && !luckyDogSchemaBean.isCrossReackInstall()) {
                AppActivateManager.LIZJ(LuckyDogCrossType.TYPE_CROSS_ACK_TIME, luckyDogSchemaBean);
            } else if (luckyDogSchemaBean.isCrossReackInstall() && luckyDogSchemaBean.LJ != schemaAckType2) {
                AppActivateManager.LIZJ(LuckyDogCrossType.TYPE_CROSS_REACK_INSTALL, luckyDogSchemaBean);
            }
            if (luckyDogSchemaBean.isCrossReackInstall()) {
                C20474714xK.LJIIIIZZ.LIZ("case_schema_reack_install");
                LuckyDogSDKApiManager.getInstance().reportLuckServiceUsed("cross_zone_acquisition_schema", "");
                AppActivateManager.getInstance().LJIIIIZZ(luckyDogSchemaBean.getCrossToken(), luckyDogSchemaBean.LJIIJ, luckyDogSchemaBean.LJIIIZ, false);
            }
            SchemaAckType schemaAckType3 = luckyDogSchemaBean.LJ;
            int i = C20482214yX.LIZ[schemaAckType3.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleSchema() ackType = ");
                    sb2.append(schemaAckType3);
                    LuckyDogLogger.e("TimerTaskHelper", StringBuilderCache.release(sb2));
                } else {
                    LuckyDogLogger.i("TimerTaskHelper", "handleSchema() 走计次逻辑");
                    LuckyNewTimerManager.LJIILLIIL.getClass();
                    LuckyNewTimerManager.LJ(luckyDogSchemaBean, "ack_count_type");
                }
            } else {
                LuckyDogSDKApiManager.getInstance().reportLuckServiceUsed("cross_zone_activation", "");
                C20475914xW.LIZIZ.set(true);
                if (C20475814xV.LIZ()) {
                    LuckyDogLogger.i("TimerTaskHelper", "handleSchema() 走新的计时拆分逻辑");
                    LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                    if (luckyDogApiConfigManager.getAppExtraConfig() == null || !luckyDogApiConfigManager.getAppExtraConfig().isEnableDiversionDelay() || LuckyDogSDKApiManager.getInstance().LJIJJ) {
                        LuckyNewTimerManager.LJIILLIIL.getClass();
                        LuckyNewTimerManager.LJ(luckyDogSchemaBean, "ack_time_type");
                    } else {
                        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
                        luckyDogSDKApiManager.LIZ.put(2, new InterfaceC20484014yp() { // from class: X.14yc
                            @Override // X.InterfaceC20484014yp
                            public final void onFeedLoadFinish() {
                                LuckyDogSchemaBean luckyDogSchemaBean2 = luckyDogSchemaBean;
                                LuckyNewTimerManager.LJIILLIIL.getClass();
                                LuckyNewTimerManager.LJ(luckyDogSchemaBean2, "ack_time_type");
                            }
                        });
                    }
                } else {
                    LuckyDogLogger.i("TimerTaskHelper", "handleSchema() 走旧的导量计时逻辑");
                    AppActivateTimerManager appActivateTimerManager = AppActivateTimerManager.getInstance();
                    appActivateTimerManager.getClass();
                    String crossToken = luckyDogSchemaBean.getCrossToken();
                    String activityId = luckyDogSchemaBean.getActivityId();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("setCrossToken() on call; crossToken = ");
                    sb3.append(crossToken);
                    LuckyDogLogger.i("AppActivateTimerManager", StringBuilderCache.release(sb3));
                    if (!TextUtils.isEmpty(crossToken)) {
                        appActivateTimerManager.LJFF.clear();
                        LuckyDogPendantManager.p.LIZLLL();
                        appActivateTimerManager.LJFF.add(crossToken);
                        C20465214vn.LIZLLL(appActivateTimerManager.LJFF);
                        appActivateTimerManager.LJIIIZ = activityId;
                        appActivateTimerManager.LJIIJ = luckyDogSchemaBean;
                        C20486514zE.LIZJ.LJ(1);
                        appActivateTimerManager.LJI(true);
                    }
                }
            }
            if (luckyDogSchemaBean.isNeedAckAction() && !TextUtils.isEmpty(luckyDogSchemaBean.getCrossToken())) {
                C20474714xK.LJIIIIZZ.LIZ("case_ack_action");
                CrossZoneUserManager.INSTANCE.uploadCrossZoneAckAction(luckyDogSchemaBean.getCrossToken(), luckyDogSchemaBean.getTaskType());
            }
            if (!TextUtils.isEmpty(luckyDogSchemaBean.getTargetPage())) {
                C20465214vn.LIZ.post(new Runnable() { // from class: X.14yb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LuckyDogSDK.openSchema(LuckyDogApiConfigManager.INSTANCE.getAppContext(), luckyDogSchemaBean.getTargetPage());
                    }
                });
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        r3 = r1.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
    
        if (r3 == null) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void tryJumpSecondPage(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.task.keep.LuckyDogTaskConfig.tryJumpSecondPage(java.lang.String):void");
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void updateTaskSettings(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        String string;
        AppActivateManager appActivateManager = AppActivateManager.getInstance();
        appActivateManager.getClass();
        LuckyDogLogger.i("AppActivateManager", "updateClipboardSettings onCall");
        if (jSONObject == null) {
            LuckyDogLogger.i("AppActivateManager", "updateClipboardSettings()，appSettings is null");
        } else {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("sdk_key_LuckyDog");
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("luckydog_clipboard_crosszone_switch")) != null) {
                appActivateManager.mClipboardSwitch.isDisableWrite = jSONObjectOptJSONObject.optBoolean("write_clipboard_disable", false);
                appActivateManager.mClipboardSwitch.isDisableClear = jSONObjectOptJSONObject.optBoolean("clear_clipboard_disable", false);
                appActivateManager.mClipboardSwitch.writeClipboardToast = jSONObjectOptJSONObject.optString("write_clipboard_toast", "");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateClipboardSettings, isDisableWrite: ");
                sb.append(appActivateManager.mClipboardSwitch.isDisableWrite);
                sb.append(" isDisableClear");
                sb.append(appActivateManager.mClipboardSwitch.isDisableClear);
                sb.append(" writeClipboardToast");
                sb.append(appActivateManager.mClipboardSwitch.writeClipboardToast);
                LuckyDogLogger.i("AppActivateManager", StringBuilderCache.release(sb));
            }
        }
        C20473214x5.c.getClass();
        if (jSONObject != null) {
            LuckyDogLogger.i("LuckyTimerNetworkManager", "updateGeneralTimerConfig onCall");
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("sdk_key_LuckyDog");
            if (jSONObjectOptJSONObject3 != null) {
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("general_timer_component_config");
                LuckyDogLogger.i("LuckyTimerNetworkManager", "updateGeneralTimerConfig onCall; configObj = " + jSONObjectOptJSONObject4);
                if (jSONObjectOptJSONObject4 != null) {
                    try {
                        int iOptInt = jSONObjectOptJSONObject4.optInt("silent_timing_request_interval_ts", 0);
                        if (iOptInt <= 0) {
                            iOptInt = 3600;
                        }
                        SharePrefHelper.getInstance().setPref("silent_timing_request_interval_ts", iOptInt);
                        int iOptInt2 = jSONObjectOptJSONObject4.optInt("progress_persist_interval_ts", 0);
                        if (iOptInt2 <= 0) {
                            iOptInt2 = 30;
                        }
                        SharePrefHelper.getInstance().setPref("progress_persist_interval_ts", iOptInt2);
                        float fOptDouble = (float) jSONObjectOptJSONObject4.optDouble("timer_interval_ts", 0.0d);
                        if (fOptDouble <= 0) {
                            fOptDouble = 1.0f;
                        }
                        SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance();
                        if (sharePrefHelper.LIZ != null) {
                            sharePrefHelper.LIZIZ("timer_interval_ts");
                            SharedPreferences.Editor editorEdit = sharePrefHelper.LIZ.edit();
                            editorEdit.putFloat("timer_interval_ts", fOptDouble);
                            editorEdit.apply();
                        }
                        SharePrefHelper.getInstance().setPref("timer_quit_scene_robust", jSONObjectOptJSONObject4.optBoolean("timer_quit_scene_robust", false));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.n.LuckyTimerNetworkManager", "updateGeneralTimerConfig", "java/lang/Throwable", ProfileManager.VERSION);
                        LuckyDogLogger.i("LuckyTimerNetworkManager", th.getLocalizedMessage());
                    }
                }
            }
        }
        C20484914yy.B.getClass();
        if (jSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("sdk_key_LuckyDog");
                if (jSONObjectOptJSONObject5 != null) {
                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject(C20484914yy.e);
                    LuckyDogLogger.i("TimerTaskManager", "updateSettings onCall, configObj = " + jSONObjectOptJSONObject6);
                    if (jSONObjectOptJSONObject6 != null) {
                        String str = C20484914yy.g;
                        boolean zOptBoolean = jSONObjectOptJSONObject6.optBoolean(str);
                        String str2 = C20484914yy.f;
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject6.optJSONArray(str2);
                        if (jSONArrayOptJSONArray != null && (string = jSONArrayOptJSONArray.toString()) != null) {
                            String str3 = C20484914yy.d;
                            SharePrefHelper.getInstance(str3).setPref(str2, string);
                            SharePrefHelper.getInstance(str3).setPref(str, zOptBoolean);
                            if (!C20484914yy.w) {
                                SharePrefHelper.getInstance(str3).setPref(C20484914yy.h, true);
                                C20484914yy.v = (ArrayList) new Gson().fromJson(string, new TypeToken<ArrayList<String>>() { // from class: X.089n
                                }.getType());
                                C20484914yy.x = zOptBoolean;
                                LuckyDogLogger.i("TimerTaskManager", "首次更新settings，更新配置到内存, accountRefreshSwitch: " + C20484914yy.x + ", accountRefreshIdWhiteList: " + C20484914yy.v);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.ta.tasktimer.TimerTaskManager", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.i("TimerTaskManager", th2.getLocalizedMessage(), th2);
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void startTaskTimer(String str, int i) {
        C20484814yx.LJFF.LIZ(i, str);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void createTimerTask(String str, String str2) {
        InterfaceC20473014x3 interfaceC20473014x3 = (InterfaceC20473014x3) C1127650fLE.LIZ(InterfaceC20473014x3.class);
        if (interfaceC20473014x3 != null) {
            interfaceC20473014x3.LIZIZ(str, str2, null, null);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void hideTimerTaskPendant(String str, FrameLayout frameLayout) {
        UIExtKt.ensureMainThread(new ALambdaS217S1100000_41(str, frameLayout, 11));
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void registerBridgeV3(WebView webView, Lifecycle lifecycle) {
        if (webView == null) {
            return;
        }
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0gEx
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @BridgeMethod("luckycatTaskTimer")
            public final void onTaskTimer(@BridgeParam("action") String str, @BridgeParam("task_id") String str2, @BridgeParam("timer_interval") int i, @BridgeContext IBridgeContext iBridgeContext) throws JSONException {
                FrameLayout frameLayout;
                Window window;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                if (iBridgeContext != null) {
                    JSONObject jSONObject = new JSONObject();
                    if (TextUtils.isEmpty(str2)) {
                        jSONObject.put("error_code", -1);
                        jSONObject.put("error_msg", "taskId is empty");
                        iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(0, jSONObject, "failed"));
                        return;
                    }
                    if (str != null) {
                        switch (str.hashCode()) {
                            case -1761413287:
                                if (str.equals("create_pendant")) {
                                    Activity activity = iBridgeContext.getActivity();
                                    if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                                        frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content);
                                    } else {
                                        frameLayout = null;
                                    }
                                    LuckyDogSDK.showTimerTaskPendant(str2, frameLayout, null, -1);
                                    jSONObject.put("error_code", 1);
                                    jSONObject.put("error_msg", "success");
                                    iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, jSONObject, "success"));
                                    break;
                                }
                                break;
                            case -1522868952:
                                if (str.equals("start_timer")) {
                                    if (i > 0) {
                                        LuckyDogSDK.startTaskTimer(str2, i);
                                    } else {
                                        LuckyDogSDK.startTaskTimer(str2);
                                    }
                                    jSONObject.put("error_code", 1);
                                    jSONObject.put("error_msg", "success");
                                    iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, jSONObject, "success"));
                                    break;
                                }
                                break;
                            case -1005786936:
                                if (str.equals("stop_timer")) {
                                    LuckyDogSDK.stopTaskTimer(str2);
                                    jSONObject.put("error_code", 1);
                                    jSONObject.put("error_msg", "success");
                                    iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, jSONObject, "success"));
                                    break;
                                }
                                break;
                            case 1347896753:
                                if (str.equals("finish_task")) {
                                    LuckyDogSDK.stopTaskTimer(str2);
                                    LuckyDogSDK.stopTaskById(str2);
                                    jSONObject.put("error_code", 1);
                                    jSONObject.put("error_msg", "success");
                                    iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, jSONObject, "success"));
                                    break;
                                }
                                break;
                        }
                        return;
                    }
                    jSONObject.put("error_code", -1);
                    jSONObject.put("error_msg", "action is invalid");
                    iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(0, jSONObject, "failed"));
                }
            }
        }, webView);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void setConsumeDuration(String str, int i) {
        int i2;
        if (C20475814xV.LIZ()) {
            LuckyDogLogger.i("LuckyDogTaskConfig", "setConsumeDuration() 为新逻辑，return");
            return;
        }
        if (this.useDefaultSceneTimerTask) {
            C20482014yV c20482014yV = C20483314yi.LIZ;
            c20482014yV.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setConsumeDuration(");
            sb.append(str);
            sb.append(") is called; durationSecond = ");
            sb.append(i);
            LuckyDogLogger.i("LuckyDogSceneTimeManager", StringBuilderCache.release(sb));
            if (i >= 1) {
                c20482014yV.LJFF.clear();
                if (!TextUtils.isEmpty(str) && !"null_read_scene".equals(str)) {
                    c20482014yV.LJFF.put(str, Integer.valueOf(i));
                }
                AppActivateTimerManager appActivateTimerManager = AppActivateTimerManager.getInstance();
                if (c20482014yV.LIZLLL) {
                    i2 = 0;
                } else {
                    i2 = i;
                }
                appActivateTimerManager.LJ(i2, i, c20482014yV.LJFF, true);
            }
        }
    }

    public void setWidgetBubble(String str, String str2, boolean z) {
        C14VJ.LIZ(str, str2, z);
    }

    public void setWidgetSecondJumpStatus(String str, String str2, boolean z) {
        Gson gson = C20482814yd.LIZ;
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setWidgetSecondJumpStatus widgetName =");
            sb.append(str);
            LuckyDogALog.i("WidgetSecondPageShowManager", StringBuilderCache.release(sb));
            return;
        }
        try {
            if (C20482814yd.LIZIZ == null) {
                CopyOnWriteArrayList<C960550azi> copyOnWriteArrayList = (CopyOnWriteArrayList) C20482814yd.LIZ.fromJson(SharePrefHelper.getInstance().getPref("lucky_widget_second_page_sp", ""), new TypeToken<CopyOnWriteArrayList<C960550azi>>() { // from class: X.14yg
                }.getType());
                C20482814yd.LIZIZ = copyOnWriteArrayList;
                if (copyOnWriteArrayList == null) {
                    C20482814yd.LIZIZ = new CopyOnWriteArrayList<>();
                }
            }
            CopyOnWriteArrayList<C960550azi> copyOnWriteArrayList2 = C20482814yd.LIZIZ;
            if (copyOnWriteArrayList2 != null) {
                Iterator<C960550azi> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    C960550azi next = it.next();
                    if (Intrinsics.areEqual(next.LIZ, str)) {
                        next.LIZIZ = str2;
                        next.LIZJ = z;
                        SharePrefHelper.getInstance().setPref("lucky_widget_second_page_sp", C20482814yd.LIZ.toJson(C20482814yd.LIZIZ));
                        return;
                    }
                }
            }
            C960550azi c960550azi = new C960550azi(str, str2, z);
            CopyOnWriteArrayList<C960550azi> copyOnWriteArrayList3 = C20482814yd.LIZIZ;
            if (copyOnWriteArrayList3 != null) {
                copyOnWriteArrayList3.add(c960550azi);
            }
            SharePrefHelper.getInstance().setPref("lucky_widget_second_page_sp", C20482814yd.LIZ.toJson(C20482814yd.LIZIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.w.WidgetSecondPageShowManager", "setWidgetSecondJumpStatus", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setWidgetBubble fail, e=");
            sb2.append(e.getMessage());
            LuckyDogALog.i("WidgetSecondPageShowManager", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void checkIsCrossZoneUser(long j, CrossZoneUserType crossZoneUserType, boolean z, IHasActionCallback iHasActionCallback) {
        CrossZoneUserManager.INSTANCE.checkIsCrossZoneUser(j, crossZoneUserType, z, iHasActionCallback);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void showTimerTaskPendant(String str, FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i) {
        UIExtKt.ensureMainThread(new ALambdaS7S1301000_41(this, str, frameLayout, layoutParams, i, 0));
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void showTimerTaskPendantRobust(String str, FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i) {
        UIExtKt.ensureMainThread(new ALambdaS7S1301000_41(this, str, frameLayout, layoutParams, i, 1));
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void updateDuration(int i, int i2, Map<String, Integer> map, boolean z) {
        if (C20475814xV.LIZ()) {
            LuckyDogLogger.i("LuckyDogTaskConfig", "updateDuration() 为新逻辑，return");
        } else {
            AppActivateTimerManager.getInstance().LJ(i, i2, map, false);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void showPendant(Activity activity, FrameLayout.LayoutParams layoutParams, int i, PendantStyle pendantStyle) {
        if (!C20475814xV.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showPendant() 走旧的挂件逻辑, activity: ");
            sb.append(activity);
            sb.append(", params: ");
            sb.append(layoutParams);
            sb.append(", viewIndex: ");
            sb.append(i);
            LuckyDogLogger.i("LuckyDogTaskConfig", StringBuilderCache.release(sb));
            UIExtKt.ensureMainThread(new ALambdaS27S0401000_41(this, activity, layoutParams, i, pendantStyle, 1));
            return;
        }
        LuckyDogLogger.i("LuckyDogTaskConfig", "showPendant() 走新的挂件逻辑，不依赖这个方法");
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig
    public void showPendantInFrameLayout(FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i, PendantStyle pendantStyle) {
        if (!C20475814xV.LIZ()) {
            LuckyDogLogger.i("LuckyDogTaskConfig", "showPendantInFrameLayout() 走旧的挂件逻辑，showPendant in checkPendantShowerIfNeeded");
            UIExtKt.ensureMainThread(new ALambdaS27S0401000_41(this, frameLayout, layoutParams, i, pendantStyle, 2));
        } else {
            LuckyDogLogger.i("LuckyDogTaskConfig", "showPendantInFrameLayout() 走新的挂件逻辑，不依赖这个方法");
        }
    }

    public final void checkPendantShowerIfNeeded(FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i, PendantStyle pendantStyle) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("root", frameLayout);
            jSONObject.put("params", layoutParams);
            jSONObject.put("viewIndex", i);
            jSONObject.put("style", pendantStyle);
            InterfaceC20481514yQ interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class);
            if (interfaceC20481514yQ != null) {
                LuckyDogPendantManager luckyDogPendantManager = LuckyDogPendantManager.p;
                luckyDogPendantManager.getClass();
                if (LuckyDogPendantManager.n.get()) {
                    interfaceC20481514yQ.LIZJ("old_pendant", new C1222370ho0(null, jSONObject, 4));
                    luckyDogPendantManager.LJJ(false, null);
                    return;
                }
            }
            LuckyDogLogger.i("LuckyDogTaskConfig", "checkPendantShowerIfNeeded service is null");
            LuckyDogPendantManager luckyDogPendantManager2 = LuckyDogPendantManager.p;
            ReShowCallback reShowCallback = new ReShowCallback(new WeakReference(frameLayout), layoutParams, i, pendantStyle);
            synchronized (luckyDogPendantManager2) {
                LuckyDogPendantManager.l = reShowCallback;
                LuckyDogPendantManager.f8135m = true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.keep.LuckyDogTaskConfig", "checkPendantShowerIfNeeded", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogTaskConfig", "checkPendantShowerIfNeeded() 有异常", th);
        }
    }

    public final void checkTaskPendantShowerIfNeeded(String str, FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkTaskPendantShowerIfNeeded onCall, sceneId: ");
        sb.append(str);
        sb.append(", root: ");
        sb.append(frameLayout);
        sb.append(", viewIndex: ");
        sb.append(i);
        sb.append(", from: ");
        sb.append(str2);
        LuckyDogLogger.i("LuckyDogTaskConfig", StringBuilderCache.release(sb));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sceneId", str);
            jSONObject.put("root", frameLayout);
            jSONObject.put("params", layoutParams);
            jSONObject.put("viewIndex", i);
            jSONObject.put("from", str2);
            InterfaceC20481514yQ interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class);
            if (interfaceC20481514yQ != null) {
                C20484914yy c20484914yy = C20484914yy.B;
                c20484914yy.getClass();
                if (C20484914yy.z.get()) {
                    interfaceC20481514yQ.LIZJ("task_pendant", new C1222370ho0(null, jSONObject, 4));
                    c20484914yy.LJJIIZI(str, false, null);
                    return;
                }
            }
            LuckyDogLogger.i("LuckyDogTaskConfig", "TimerTaskManager.setHasShow: true");
            C20484914yy.B.LJJIIZI(str, true, new TaskReShowCallback(str, new WeakReference(frameLayout), layoutParams, i, str2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.keep.LuckyDogTaskConfig", "checkTaskPendantShowerIfNeeded", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogTaskConfig", "checkTaskPendantShowerIfNeeded error", th);
        }
    }
}
