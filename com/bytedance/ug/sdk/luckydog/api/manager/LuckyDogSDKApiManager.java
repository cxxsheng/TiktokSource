package com.bytedance.ug.sdk.luckydog.api.manager;

import O.O;
import X.AnonymousClass1523;
import X.C1153630g18;
import X.C1153660g1B;
import X.C1153690g1E;
import X.C1155650g4O;
import X.C1155670g4Q;
import X.C1155680g4R;
import X.C1157350g78;
import X.C1157390g7C;
import X.C1161230gDO;
import X.C1161250gDQ;
import X.C1162100gEn;
import X.C1162180gEv;
import X.C151N;
import X.C151T;
import X.C151U;
import X.C152H;
import X.C152N;
import X.C152R;
import X.C20476014xX;
import X.C204944151f;
import X.C204946151h;
import X.C204953151o;
import X.C204968152d;
import X.C204969152e;
import X.InterfaceC20473114x4;
import X.InterfaceC20484014yp;
import X.InterfaceC204967152c;
import X.InterfaceC204970152f;
import X.InterfaceC204979152o;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.service.IContainerService;
import com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogSDKInitCallback;
import com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogTabStatusObserver;
import com.bytedance.ug.sdk.luckydog.api.config.LuckyDogConfig;
import com.bytedance.ug.sdk.luckydog.api.device.DeviceDialogManager;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.DependManager;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.api.model.DeepLinkType;
import com.bytedance.ug.sdk.luckydog.api.model.LuckyDogSchemaBean;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.PollingTrigger;
import com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig;
import com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.bytedance.ug.sdk.luckydog.api.util.SchemaUtils;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.luckydog.tokenunion.TokenUnionSDK;
import com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenInitListener;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;
import com.bytedance.ug.sdk.service.IUgService;
import com.bytedance.ug.sdk.service.UgServiceListener;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class LuckyDogSDKApiManager implements ITokenInitListener {
    public static volatile AtomicBoolean LJJIIJZLJL = new AtomicBoolean(false);
    public static volatile AtomicBoolean LJJIIZ = new AtomicBoolean(false);
    public volatile Application LIZIZ;
    public volatile long LIZJ;
    public String LIZLLL;
    public IOpenSchemaCallback LJ;
    public volatile boolean LJFF;
    public volatile int LJI;
    public volatile String LJII;
    public volatile ILuckyDogTabStatusObserver LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public volatile JSONObject LJIIJ;
    public volatile LuckyDogConfig LJIIL;
    public WeakReference<ILuckyDogSDKInitCallback> LJIILIIL;
    public volatile boolean LJIILLIIL;
    public final ConcurrentSkipListMap<Integer, InterfaceC20484014yp> LIZ = new ConcurrentSkipListMap<>();
    public int LJIIJJI = -1;
    public volatile AtomicBoolean LJIILJJIL = new AtomicBoolean(false);
    public volatile AtomicBoolean LJIILL = new AtomicBoolean(false);
    public volatile boolean LJIIZILJ = true;
    public final AtomicBoolean LJIJ = new AtomicBoolean(false);
    public boolean LJIJI = false;
    public volatile boolean LJIJJ = false;
    public volatile boolean LJIJJLI = false;
    public volatile boolean LJIL = true;
    public volatile boolean LJJ = true;
    public volatile boolean LJJI = false;
    public final AtomicBoolean LJJIFFI = new AtomicBoolean(false);
    public final AtomicBoolean LJJII = new AtomicBoolean(false);
    public final AtomicBoolean LJJIII = new AtomicBoolean(false);
    public volatile CopyOnWriteArrayList<InterfaceC20473114x4> LJJIIJ = new CopyOnWriteArrayList<>();

    public void clearPendingAppSettings() {
        this.LJIIJ = null;
    }

    public void clearPendingTokenSuccess() {
        this.LJIIJJI = -1;
    }

    @Override // com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenInitListener
    public final void onSettingsStatusCallback(boolean z, JSONObject jSONObject) {
    }

    public static LuckyDogSDKApiManager getInstance() {
        return C152R.LIZ;
    }

    public Application getApplication() {
        return this.LIZIZ;
    }

    public boolean getEnableContainer() {
        return this.LJIJI;
    }

    public IOpenSchemaCallback getOpenSchemaCallback() {
        return this.LJ;
    }

    public JSONObject getPendingAppSettings() {
        return this.LJIIJ;
    }

    public String getPendingSchema() {
        return this.LIZLLL;
    }

    public ILuckyDogTabStatusObserver getPendingTabObserver() {
        return this.LJIIIIZZ;
    }

    public int getPendingTokenSuccess() {
        return this.LJIIJJI;
    }

    public long getRegisterTimestamp() {
        return this.LIZJ;
    }

    public boolean isPendingLowUpdate() {
        return this.LJIIIZ;
    }

    public final boolean LJ() {
        return this.LJIILL.get();
    }

    public static boolean LIZ() {
        if (LJJIIZ != null && LJJIIZ.get()) {
            return true;
        }
        return false;
    }

    public static ILuckyDogCommonSettingsService LIZIZ() {
        return (ILuckyDogCommonSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
    }

    public boolean getDebugToolStatus() {
        return SharePrefHelper.getInstance().getPref("show_debug_tools", Boolean.FALSE);
    }

    public void showDebugTool() {
        SharePrefHelper.getInstance().setPref("show_debug_tools", true);
    }

    @Override // com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenInitListener
    public final void onCommonPramsFirstSuccess() {
        LuckyDogLogger.i("LuckyDogSDKApiManager", "onCommonPramsFirstSuccess() on call");
        DeviceDialogManager deviceDialogManager = DeviceDialogManager.getInstance();
        deviceDialogManager.getClass();
        LuckyDogLogger.i("DeviceDialogManager", "onCommonPramsFirstSuccess() called;");
        if (!TextUtils.isEmpty(deviceDialogManager.LIZ)) {
            LuckyDogLogger.i("DeviceDialogManager", "onCommonPramsFirstSuccess() 获取到通参，且pending不为空，执行");
            deviceDialogManager.LIZ(deviceDialogManager.LIZ);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenInitListener
    public final void onUpdateCommonPrams() {
        Map<String, String> accountAllData = TokenUnionSDK.getAccountAllData();
        HashMap map = new HashMap();
        map.put("common_params", accountAllData);
        Event event = new Event("luckydogActCommonDidupdate", System.currentTimeMillis(), null);
        event.setMapParams(map);
        EventCenter.enqueueEvent(event);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("luckydogActCommonDidupdate :");
        sb.append(event.toString());
        LuckyDogLogger.d("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
    }

    public static List LIZJ() {
        List<Class<? extends XBridgeMethod>> xBridge;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C1162100gEn.class);
        arrayList.add(C1153630g18.class);
        arrayList.add(C1153660g1B.class);
        arrayList.add(C1157390g7C.class);
        arrayList.add(C1153690g1E.class);
        arrayList.add(C1161230gDO.class);
        arrayList.add(C1161250gDQ.class);
        arrayList.add(C1157350g78.class);
        ArrayList arrayList2 = new ArrayList(arrayList);
        LuckyDogTaskManager.INSTANCE.getClass();
        ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
        if (luckyDogTaskImpl != null && (xBridge = luckyDogTaskImpl.getXBridge()) != null) {
            arrayList2.addAll(xBridge);
        }
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            arrayList2.addAll(luckyDogSDKImpl.getXBridge());
        }
        return arrayList2;
    }

    public static void LJI() {
        LuckyDogALog.i("LuckyDogSDKApiManager", "notifyStaticSettingsUpdateToContainer");
        IContainerService iContainerService = (IContainerService) UgServiceMgr.get(IContainerService.class);
        if (iContainerService != null) {
            LuckyDogALog.i("LuckyDogSDKApiManager", "containerService is not null");
            iContainerService.onDogSettingUpdate();
        } else {
            LuckyDogALog.i("LuckyDogSDKApiManager", "containerService is null, add service register listener");
            UgServiceMgr.addListener(IContainerService.class, new UgServiceListener<IContainerService>() { // from class: X.0gEO
                @Override // com.bytedance.ug.sdk.service.UgServiceListener
                public final void serviceChange(Class cls, IUgService iUgService) {
                    boolean z;
                    IContainerService iContainerService2 = (IContainerService) iUgService;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("container service change, service is null ? ");
                    if (iContainerService2 == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    LuckyDogALog.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
                    if (iContainerService2 != null) {
                        iContainerService2.onDogSettingUpdate();
                    }
                    UgServiceMgr.removeListener(this);
                }
            });
        }
        ILuckyDogContainerService iLuckyDogContainerService = (ILuckyDogContainerService) UgServiceMgr.get(ILuckyDogContainerService.class);
        if (iLuckyDogContainerService != null) {
            LuckyDogALog.i("LuckyDogSDKApiManager", "luckyDogContainerService is not null");
            iLuckyDogContainerService.onDogStaticSettingUpdate();
        } else {
            LuckyDogALog.i("LuckyDogSDKApiManager", "luckyDogContainerService is null, add service register listener");
            UgServiceMgr.addListener(ILuckyDogContainerService.class, new UgServiceListener<ILuckyDogContainerService>() { // from class: X.0gEQ
                @Override // com.bytedance.ug.sdk.service.UgServiceListener
                public final void serviceChange(Class cls, IUgService iUgService) {
                    boolean z;
                    ILuckyDogContainerService iLuckyDogContainerService2 = (ILuckyDogContainerService) iUgService;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dog container service change, service is null ? ");
                    if (iLuckyDogContainerService2 == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    LuckyDogALog.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
                    if (iLuckyDogContainerService2 != null) {
                        iLuckyDogContainerService2.onDogStaticSettingUpdate();
                    }
                    UgServiceMgr.removeListener(this);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2 A[Catch: all -> 0x00a6, PHI: r0
      0x00a2: PHI (r0v17 com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogSDKDebugApi) = 
      (r0v16 com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogSDKDebugApi)
      (r0v21 com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogSDKDebugApi)
     binds: [B:24:0x0083, B:29:0x00a0] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x00a6, blocks: (B:21:0x0079, B:23:0x0081, B:25:0x0085, B:27:0x0097, B:28:0x009a, B:30:0x00a2), top: B:40:0x0079 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() {
        /*
            r5 = this;
            com.bytedance.ug.sdk.luckydog.api.config.LuckyDogConfig r0 = r5.LJIIL
            r1 = 1
            if (r0 != 0) goto Lf
            r5.LJIILLIIL = r1
            java.lang.String r1 = "LuckyDogSDKApiManager"
            java.lang.String r0 = "onDogPluginReady() dogConfig为空，return"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r1, r0)
            return
        Lf:
            java.lang.String r0 = "onDogPluginReady"
            X.C204946151h.LJ(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager.LJJIIZ
            r0.set(r1)
            com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi r2 = com.bytedance.ug.sdk.luckydog.api.manager.DependManager.getLuckyDogSDKImpl()
            if (r2 == 0) goto L2e
            com.bytedance.ug.sdk.luckydog.api.config.LuckyDogConfig r1 = r5.LJIIL
            java.lang.ref.WeakReference<com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogSDKInitCallback> r0 = r5.LJIILIIL
            if (r0 == 0) goto L54
            java.lang.Object r0 = r0.get()
            com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogSDKInitCallback r0 = (com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogSDKInitCallback) r0
        L2b:
            r2.onDogPluginReady(r1, r0)
        L2e:
            com.bytedance.ug.sdk.luckydog.api.window.LuckyDogRainDialogUtils r0 = com.bytedance.ug.sdk.luckydog.api.window.LuckyDogRainDialogUtils.INSTANCE
            r0.getClass()
            java.lang.String r2 = "DialogALog"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "LuckyDogRainDialogUtils onDogPluginReady size = "
            r1.append(r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, com.bytedance.ug.sdk.luckydog.api.window.PopupModel> r3 = com.bytedance.ug.sdk.luckydog.api.window.LuckyDogRainDialogUtils.LJI
            java.util.Collection r0 = r3.values()
            int r0 = r0.size()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r2, r0)
            monitor-enter(r3)
            goto L56
        L54:
            r0 = 0
            goto L2b
        L56:
            java.util.Collection r1 = r3.values()     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r0 = "pluginNotReadyList.values"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> Lc1
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Throwable -> Lc1
        L63:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Lc1
            if (r0 == 0) goto L78
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> Lc1
            com.bytedance.ug.sdk.luckydog.api.window.PopupModel r1 = (com.bytedance.ug.sdk.luckydog.api.window.PopupModel) r1     // Catch: java.lang.Throwable -> Lc1
            com.bytedance.ug.sdk.luckydog.api.window.LuckyDogRainDialogUtils r0 = com.bytedance.ug.sdk.luckydog.api.window.LuckyDogRainDialogUtils.INSTANCE     // Catch: java.lang.Throwable -> Lc1
            r0.getClass()     // Catch: java.lang.Throwable -> Lc1
            com.bytedance.ug.sdk.luckydog.api.window.LuckyDogRainDialogUtils.LJI(r1)     // Catch: java.lang.Throwable -> Lc1
            goto L63
        L78:
            monitor-exit(r3)
            com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager r0 = com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager.INSTANCE     // Catch: java.lang.Throwable -> La6
            boolean r0 = r0.isDebug()     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto Lbb
            com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogSDKDebugApi r0 = X.C1161950gEY.LIZ     // Catch: java.lang.Throwable -> La6
            if (r0 != 0) goto La2
            com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager r1 = getInstance()     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = "LuckyDogSDKApiManager.getInstance()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> La6
            r1.getClass()     // Catch: java.lang.Throwable -> La6
            boolean r0 = LIZ()     // Catch: java.lang.Throwable -> La6
            if (r0 != 0) goto L9a
            com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogSDKDebugApi r0 = X.C1161950gEY.LIZ     // Catch: java.lang.Throwable -> La6
            goto La0
        L9a:
            com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogSDKDebugApi r0 = com.bytedance.ug.sdk.luckydog.debug.api.manager.DependManager.getLuckyDogDebugImpl()     // Catch: java.lang.Throwable -> La6
            X.C1161950gEY.LIZ = r0     // Catch: java.lang.Throwable -> La6
        La0:
            if (r0 == 0) goto Lbb
        La2:
            r0.registerDebugExecutor()     // Catch: java.lang.Throwable -> La6
            goto Lbb
        La6:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ug.sd.luc.api.man.luc1"
            java.lang.String r0 = "regdeexe4"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "LuckyDogSDKApiManager"
            java.lang.String r0 = r4.getLocalizedMessage()
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e(r1, r0, r4)
        Lbb:
            java.lang.String r0 = "onDogPluginReady"
            X.C204946151h.LIZLLL(r0)
            return
        Lc1:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager.LJII():void");
    }

    public void onPrivacyOk() {
        C151U c151u;
        this.LJIILL.set(true);
        if (this.LJIILJJIL.get() && !LuckyDogApiConfigManager.INSTANCE.isForbidden()) {
            LuckyDogLogger.i("LuckyDogSDKApiManager", "onPrivacyOk() 同意隐私弹窗后触发");
            C151U c151u2 = C151N.LIZ;
            LuckyDogLogger.i("LuckyDogCommonSettingsManager", "onPrivacyOk, start add trigger for static settings");
            if (!C151N.LJ.getAndSet(true) && (c151u = C151N.LIZ) != null) {
                CopyOnWriteArrayList<AnonymousClass1523> copyOnWriteArrayList = C151N.LIZLLL;
                PollingTrigger pollingTrigger = new PollingTrigger(ILuckyDogCommonSettingsService.Channel.STATIC, c151u.LJI());
                pollingTrigger.observer(c151u);
                copyOnWriteArrayList.add(pollingTrigger);
                C204953151o c204953151o = new C204953151o();
                c204953151o.observer(c151u);
                copyOnWriteArrayList.add(c204953151o);
                C204969152e c204969152e = new C204969152e();
                c204969152e.observer(c151u);
                copyOnWriteArrayList.add(c204969152e);
            }
            LuckyDogTaskManager.INSTANCE.getClass();
            ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
            if (luckyDogTaskImpl != null) {
                luckyDogTaskImpl.onPrivacyOk();
            }
            C1162180gEv.LIZIZ();
            DeviceDialogManager deviceDialogManager = DeviceDialogManager.getInstance();
            if (!TextUtils.isEmpty(deviceDialogManager.LIZ)) {
                LuckyDogLogger.i("DeviceDialogManager", "onPrivacyOk() 隐私弹窗同意，且mPendingSchema不为空，执行");
                deviceDialogManager.LIZ(deviceDialogManager.LIZ);
            }
            C152H c152h = C204944151f.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPrivacyOk call, isPrivacyOk： ");
            sb.append(C204944151f.LJIIIZ);
            LuckyDogLogger.i("LuckyDogResourceManager", StringBuilderCache.release(sb));
            if (!C204944151f.LJIIIZ) {
                C204944151f.LJIIIZ = true;
                if (C204944151f.LJI && !TextUtils.isEmpty(C204944151f.LJIIIIZZ)) {
                    C204944151f.LJI = false;
                    C204944151f.LIZIZ(C204944151f.LJIIIIZZ);
                }
            }
            if (!this.LJJIIJ.isEmpty()) {
                Iterator<InterfaceC20473114x4> it = this.LJJIIJ.iterator();
                while (it.hasNext()) {
                    it.next().invoke();
                }
            }
            this.LJJIIJ.clear();
        }
    }

    public void setOpenSchemaCallback(IOpenSchemaCallback iOpenSchemaCallback) {
        this.LJ = iOpenSchemaCallback;
    }

    public void setPendingLowUpdate(boolean z) {
        this.LJIIIZ = z;
    }

    public void setPendingSchema(String str) {
        this.LIZLLL = str;
    }

    public void setPendingTabObserver(ILuckyDogTabStatusObserver iLuckyDogTabStatusObserver) {
        this.LJIIIIZZ = iLuckyDogTabStatusObserver;
    }

    public final void LJIILIIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDialogQueueStart enterFrom = ");
        sb.append(str);
        LuckyDogALog.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        this.LJJII.set(false);
    }

    public static void LJIIJJI(ILuckyDogCommonSettingsService.Channel channel) {
        int i;
        if (channel == ILuckyDogCommonSettingsService.Channel.STATIC) {
            i = 0;
        } else if (channel == ILuckyDogCommonSettingsService.Channel.DYNAMIC) {
            i = 1;
        } else {
            i = 2;
        }
        HashMap map = new HashMap();
        map.put("type", Integer.valueOf(i));
        Event event = new Event("luckycatSettingsUpdated", System.currentTimeMillis(), null);
        event.setMapParams(map);
        EventCenter.enqueueEvent(event);
    }

    public final void LJIILL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTimer is called, sceneId = ");
        sb.append(str);
        LuckyDogLogger.d("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        if (!this.LJIILJJIL.get()) {
            this.LJFF = true;
            this.LJII = str;
        } else if (!LuckyDogApiConfigManager.INSTANCE.isForbidden()) {
            LuckyDogTaskManager.INSTANCE.getClass();
            ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
            if (luckyDogTaskImpl != null) {
                luckyDogTaskImpl.startTimer(str);
            }
        }
    }

    public final boolean LJFF(String str) {
        try {
            LuckyDogLogger.i("LuckyDogSDKApiManager", O.C("isLuckyDogSchema(), schema = ", str));
            if (this.LJIJI && SchemaUtils.isLuckyDogContainerSchema(str)) {
                LuckyDogLogger.i("LuckyDogSDKApiManager", "is luckydog container schema");
                return true;
            }
            if ("luckydog".equals(Uri.parse(str).getHost())) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.luc1", "isluc1dogsc", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogSDKApiManager", th.getMessage());
            return false;
        }
    }

    public void onBasicModeRefresh(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBasicModeRefresh is called, isBasicMode is ");
        sb.append(z);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        if (this.LJIILJJIL.get()) {
            C151U c151u = C151N.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("basic mode refresh, isBasicMode: ");
            sb2.append(z);
            LuckyDogLogger.d("LuckyDogCommonSettingsManager", StringBuilderCache.release(sb2));
            Iterator<AnonymousClass1523> it = C151N.LIZLLL.iterator();
            while (it.hasNext()) {
                AnonymousClass1523 next = it.next();
                if (next instanceof C204969152e) {
                    next.postValue("teen_mode");
                }
            }
            LuckyDogTaskManager.INSTANCE.getClass();
            ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
            if (luckyDogTaskImpl != null) {
                luckyDogTaskImpl.onBasicModeRefresh(z);
            }
        }
    }

    public void onTeenModeRefresh(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTeenModeRefresh is called, isTeenMode is ");
        sb.append(z);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        if (this.LJIILJJIL.get()) {
            C151U c151u = C151N.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("teen mode refresh, isTeenMode: ");
            sb2.append(z);
            LuckyDogLogger.d("LuckyDogCommonSettingsManager", StringBuilderCache.release(sb2));
            Iterator<AnonymousClass1523> it = C151N.LIZLLL.iterator();
            while (it.hasNext()) {
                AnonymousClass1523 next = it.next();
                if (next instanceof C204969152e) {
                    next.postValue("teen_mode");
                }
            }
            LuckyDogTaskManager.INSTANCE.getClass();
            ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
            if (luckyDogTaskImpl != null) {
                luckyDogTaskImpl.onTeenModeRefresh(z);
            }
        }
    }

    public static void LJIILLIIL(JSONObject jSONObject) {
        LuckyDogLogger.i("LuckyDogSDKApiManager", "updateDialogFeedShow");
        if (jSONObject == null) {
            LuckyDogLogger.i("LuckyDogSDKApiManager", "updateDialogFeedShow appSettings = null");
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_key_LuckyDog");
        if (jSONObjectOptJSONObject == null) {
            LuckyDogLogger.i("LuckyDogSDKApiManager", "updateDialogFeedShow dogSettingsData = null");
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("crossover_timer_abtest");
        if (jSONObjectOptJSONObject2 != null) {
            boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("use_general_timer_component", false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateEnable() called; enable = ");
            sb.append(zOptBoolean);
            LuckyDogLogger.i("LuckyNewTimerAB", StringBuilderCache.release(sb));
            SharePrefHelper.getInstance().setPref("sp_key_new_timer", zOptBoolean);
        }
        boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("lucky_dialog_feed_optimize", false);
        SharePrefHelper.getInstance().setPref("dialog_use_feed_show", zOptBoolean2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateDialogFeedShow useFeedShow = ");
        sb2.append(zOptBoolean2);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb2));
        boolean zOptBoolean3 = jSONObjectOptJSONObject.optBoolean("lucky_notification_feed_optimize", true);
        SharePrefHelper.getInstance().setPref("notification_use_feed_show", zOptBoolean3);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("updateDialogFeedShow notificationUseFeedShow = ");
        sb3.append(zOptBoolean3);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb3));
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("luckydog_popup_config");
        if (jSONObjectOptJSONObject3 == null) {
            LuckyDogLogger.i("LuckyDogSDKApiManager", "updateDialogFeedShow popUpConfig = null");
            SharePrefHelper.getInstance().setPref("dialog_optimize_v2", true);
            return;
        }
        boolean zOptBoolean4 = jSONObjectOptJSONObject3.optBoolean("disableDialogQueuePaused", false);
        SharePrefHelper.getInstance().setPref("disable_dialog_queue_paused", zOptBoolean4);
        boolean zOptBoolean5 = jSONObjectOptJSONObject3.optBoolean("dialog_optimize_v2", true);
        SharePrefHelper.getInstance().setPref("dialog_optimize_v2", zOptBoolean5);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("updateDialogFeedShow disableDialogQueuePaused = ");
        sb4.append(zOptBoolean4);
        sb4.append(" , dialogOptimizeV2 = ");
        sb4.append(zOptBoolean5);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb4));
    }

    public void onAccountRefresh(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAccountRefresh is called, isLogin is ");
        sb.append(z);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        if (this.LJIILJJIL.get()) {
            TokenUnionSDK.onAccountRefresh(z);
            C151U c151u = C151N.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("account refresh, isLogin:  ");
            sb2.append(z);
            LuckyDogLogger.d("LuckyDogCommonSettingsManager", StringBuilderCache.release(sb2));
            Iterator<AnonymousClass1523> it = C151N.LIZLLL.iterator();
            while (it.hasNext()) {
                AnonymousClass1523 next = it.next();
                if (next instanceof C204968152d) {
                    next.postValue("login");
                }
            }
            HashMap map = new HashMap();
            map.put("is_login", Integer.valueOf(z ? 1 : 0));
            Event event = new Event("luckycatLoginStatusChange", System.currentTimeMillis(), null);
            event.setMapParams(map);
            EventCenter.enqueueEvent(event);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("luckycatLoginStatusChange :");
            sb3.append(event.toString());
            LuckyDogLogger.d("LuckyDogSDKApiManager", StringBuilderCache.release(sb3));
            LuckyDogTaskManager.INSTANCE.getClass();
            ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
            if (luckyDogTaskImpl != null) {
                luckyDogTaskImpl.onAccountRefresh(z);
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            InterfaceC204967152c interfaceC204967152cLIZ = DependManager.LIZ();
            if (interfaceC204967152cLIZ != null) {
                interfaceC204967152cLIZ.onAccountRefresh(boolValueOf);
            }
            Iterator<InterfaceC204970152f> it2 = C20476014xX.LIZ.iterator();
            while (it2.hasNext()) {
                it2.next().onAccountRefresh(z);
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenInitListener
    public final void onTokenSuccess(boolean z) {
        boolean zIsEnableAppActiveDelayReport;
        boolean z2;
        C151T c151t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTokenSuccess() on call; isFirst = ");
        sb.append(z);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        C151U c151u = C151N.LIZ;
        LuckyDogLogger.i("LuckyDogCommonSettingsManager", "onTokenSuccess, start add trigger for dynamic settings");
        if (!C151N.LJFF.getAndSet(true) && (c151t = C151N.LIZIZ) != null) {
            CopyOnWriteArrayList<AnonymousClass1523> copyOnWriteArrayList = C151N.LIZLLL;
            PollingTrigger pollingTrigger = new PollingTrigger(ILuckyDogCommonSettingsService.Channel.DYNAMIC, c151t.LJI());
            pollingTrigger.observer(c151t);
            copyOnWriteArrayList.add(pollingTrigger);
            C204953151o c204953151o = new C204953151o();
            c204953151o.observer(c151t);
            copyOnWriteArrayList.add(c204953151o);
            C204969152e c204969152e = new C204969152e();
            c204969152e.observer(c151t);
            copyOnWriteArrayList.add(c204969152e);
            C204968152d c204968152d = new C204968152d();
            c204968152d.observer(c151t);
            copyOnWriteArrayList.add(c204968152d);
        }
        if (C204946151h.LJIIIZ) {
            z2 = C204946151h.LJIIIIZZ;
        } else {
            C204946151h.LJIIIZ = true;
            AppExtraConfig appExtraConfig = LuckyDogApiConfigManager.INSTANCE.getAppExtraConfig();
            if (appExtraConfig != null) {
                zIsEnableAppActiveDelayReport = appExtraConfig.isEnableAppActiveDelayReport();
            } else {
                zIsEnableAppActiveDelayReport = false;
            }
            C204946151h.LJIIIIZZ = zIsEnableAppActiveDelayReport;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enableAppActiveDelayReport: ");
            sb2.append(C204946151h.LJIIIIZZ);
            LuckyDogALog.i("AppLaunchOptimizeManager", StringBuilderCache.release(sb2));
            z2 = C204946151h.LJIIIIZZ;
        }
        if (z2) {
            InterfaceC204979152o interfaceC204979152o = new InterfaceC204979152o() { // from class: X.1529
                @Override // X.InterfaceC204979152o
                public final void LIZ() {
                    LuckyDogTaskManager.INSTANCE.getClass();
                    ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
                    if (luckyDogTaskImpl != null) {
                        luckyDogTaskImpl.tryReportAppActivate();
                    }
                }
            };
            if (C152N.LIZIZ) {
                interfaceC204979152o.LIZ();
            } else {
                ((ArrayList) C152N.LIZ).add(interfaceC204979152o);
            }
        } else {
            LuckyDogTaskManager.INSTANCE.getClass();
            ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
            if (luckyDogTaskImpl != null) {
                luckyDogTaskImpl.tryReportAppActivate();
            }
        }
        LuckyDogTaskManager.INSTANCE.getClass();
        ILuckyDogTaskConfig luckyDogTaskImpl2 = DependManager.getLuckyDogTaskImpl();
        if (luckyDogTaskImpl2 != null) {
            luckyDogTaskImpl2.checkUpload();
        }
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            luckyDogSDKImpl.onTokenSuccess(z);
        } else {
            this.LJIIJJI = z ? 1 : 0;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(60:232|7|(2:17|(10:234|19|(14:21|(1:23)|24|(1:26)(1:41)|27|(1:29)(1:40)|30|(1:32)(1:39)|33|(1:35)|36|(1:38)|(4:43|45|(1:47)(1:57)|48)|49)(1:44)|50|(58:52|(4:54|(1:63)(2:62|64)|65|(3:67|(1:71)(2:70|73)|74)(0))(0)|10|(1:12)(1:14)|13|238|85|(3:89|(1:91)|92)|95|(1:97)|98|(1:100)|101|(1:103)|104|230|105|(1:109)|112|(1:114)|115|(1:120)|119|228|121|(1:123)|124|(1:126)|127|130|(1:148)(4:134|(1:136)|137|(0)(1:141))|142|(1:144)|145|(2:242|149)|152|(1:154)(1:166)|155|(1:157)(1:165)|158|(1:160)|161|(1:163)|164|226|167|(3:169|170|(2:172|(1:176))(1:177))|225|180|236|181|(7:183|(1:185)|186|(1:188)(1:193)|189|(1:191)|192)|196|(1:207)(3:240|200|(2:204|(1:206)))|210|(1:212)(1:217)|213|(2:215|216)(2:218|219))(1:72)|75|(1:77)|78|(1:80)(1:82)|81))|83|10|(0)(0)|13|238|85|(4:87|89|(0)|92)|95|(0)|98|(0)|101|(0)|104|230|105|(2:107|109)|112|(0)|115|(2:117|120)(0)|119|228|121|(0)|124|(0)|127|130|(2:132|148)(0)|142|(0)|145|(0)|152|(0)(0)|155|(0)(0)|158|(0)|161|(0)|164|226|167|(0)|225|180|236|181|(0)|196|(2:198|207)(0)|210|(0)(0)|213|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x036b, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x036c, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.ug.sd.luc.api.ta.taskmanager.DoActionManager", "updateUrlWithSettings", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e("DoActionManager", "updateUrlWithSettings error: " + r4.getLocalizedMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0433, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0434, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.ug.sd.luc.api.eventsample.LuckyEventSampleManager", "uset1", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e(com.bytedance.ug.sdk.luckydog.api.eventsample.LuckyEventSampleManager.LJ, r4.getLocalizedMessage(), r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x05b3, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x05b4, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, "c.b.ug.sd.luc.api.uti.FallbackConfigDataManager", "uset1", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i("FallbackConfigDataManager", r7.getLocalizedMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0647, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0648, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.ug.sd.luc.api.ta.taskmanager.TaskFullPathManager", "uset1", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e("TaskFullPathManager", r4.getLocalizedMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02d7, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02d8, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.ug.sd.luc.api.man.CommonDimensionWhiteManager", "initWhite", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4);
        com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog.e("CommonDimensionWhiteManager", "excetion: " + r4.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03e4 A[Catch: all -> 0x0433, TryCatch #1 {all -> 0x0433, blocks: (B:121:0x03dc, B:123:0x03e4, B:124:0x03e9, B:126:0x03f1, B:127:0x03f6), top: B:228:0x03dc }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03f1 A[Catch: all -> 0x0433, TryCatch #1 {all -> 0x0433, blocks: (B:121:0x03dc, B:123:0x03e4, B:124:0x03e9, B:126:0x03f1, B:127:0x03f6), top: B:228:0x03dc }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0579 A[Catch: all -> 0x05b3, TRY_LEAVE, TryCatch #0 {all -> 0x05b3, blocks: (B:167:0x0571, B:169:0x0579, B:172:0x0585, B:174:0x058b, B:176:0x0593, B:177:0x05a4), top: B:226:0x0571 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x05d4 A[Catch: all -> 0x0647, TryCatch #5 {all -> 0x0647, blocks: (B:181:0x05cc, B:183:0x05d4, B:185:0x05dc, B:186:0x05e1, B:188:0x0604, B:189:0x0608, B:191:0x060e, B:192:0x0612, B:193:0x0640), top: B:236:0x05cc }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02bf A[Catch: Exception -> 0x02d7, TryCatch #6 {Exception -> 0x02d7, blocks: (B:85:0x02ad, B:87:0x02b1, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca), top: B:238:0x02ad }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x030b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(org.json.JSONObject r19) {
        /*
            Method dump skipped, instructions count: 1866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager.LJIIZILJ(org.json.JSONObject):void");
    }

    public final void LJIIIZ(Application application, boolean z) {
        LJJIIJZLJL.compareAndSet(false, true);
        this.LIZIZ = application;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register() called with: application = [");
        sb.append(application);
        sb.append("]");
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        LifecycleSDK.register(application, z);
        C152H c152h = C204944151f.LIZ;
        LifecycleSDK.registerAppLifecycleCallback(C204944151f.LIZ);
        this.LIZJ = System.currentTimeMillis();
        TokenUnionSDK.LIZ();
    }

    public void reportLuckServiceUsed(String str, String str2) {
        LuckyDogLogger.i("LuckyDogSDKApiManager", String.format("reportLuckServiceUsed call, type: %s, schema: %s", str, str2));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", str);
            LuckyDogAppLog.onAppLogEvent("luckydog_service_rate", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.luc1", "rluc2seruse2", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogSDKApiManager", th.getLocalizedMessage(), th);
        }
    }

    public final void LJIIL(String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setConsumeDuration is called, sceneId = ");
        sb.append(str);
        sb.append(",durationSec = ");
        sb.append(i);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        if (!this.LJIILJJIL.get()) {
            this.LJII = str;
            this.LJI = i;
        } else if (!LuckyDogApiConfigManager.INSTANCE.isForbidden()) {
            LuckyDogTaskManager.INSTANCE.getClass();
            ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
            if (luckyDogTaskImpl != null) {
                luckyDogTaskImpl.setConsumeDuration(str, i);
            }
        }
    }

    public final boolean LJIIIIZZ(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback) {
        boolean z;
        IOpenSchemaCallback iOpenSchemaCallback2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSchema(), schema = ");
        sb.append(str);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        boolean zHandleThirdPartyExchangeSchema = false;
        if (iOpenSchemaCallback instanceof C1155650g4O) {
            iOpenSchemaCallback2 = iOpenSchemaCallback;
        } else {
            C1155650g4O c1155650g4O = new C1155650g4O(iOpenSchemaCallback);
            LuckyRouteRequest.Builder builder = new LuckyRouteRequest.Builder(context, str);
            if (iOpenSchemaCallback != null) {
                z = true;
            } else {
                z = false;
            }
            builder.setAsync(z);
            builder.setRequestTimeMillis(System.currentTimeMillis());
            c1155650g4O.LIZIZ = builder.build();
            iOpenSchemaCallback2 = c1155650g4O;
        }
        if (TextUtils.isEmpty(str)) {
            LuckyDogLogger.i("LuckyDogSDKApiManager", "openSchema(), schema is empty!");
            iOpenSchemaCallback2.onFail("schema is empty");
            return false;
        }
        if (!this.LJIILJJIL.get()) {
            LuckyDogLogger.i("LuckyDogSDKApiManager", "openSchema(), mSdkInit is false!");
            this.LIZLLL = str;
            this.LJ = iOpenSchemaCallback2;
            iOpenSchemaCallback2.onFail("sdk not init,begin delay");
            return false;
        }
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (!luckyDogApiConfigManager.isTeenMode() && !luckyDogApiConfigManager.isBasicMode()) {
            if (LJFF(str)) {
                new JSONObject();
                if (LuckyDogSchemaBean.LIZ(str)) {
                    DeviceDialogManager.getInstance().LIZ(str);
                    LuckyDogTaskManager.INSTANCE.getClass();
                    ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
                    if (luckyDogTaskImpl != null) {
                        luckyDogTaskImpl.handleSchema(str);
                    }
                    iOpenSchemaCallback2.onSuccess();
                    return true;
                }
                ActionTaskManager actionTaskManager = ActionTaskManager.INSTANCE;
                if (actionTaskManager.isActivityTaskSchema(str)) {
                    actionTaskManager.handleSchema(str);
                    reportLuckServiceUsed("task_manager", "");
                    iOpenSchemaCallback2.onSuccess();
                    return true;
                }
                if (C204944151f.LIZJ(str)) {
                    if (TextUtils.isEmpty(str)) {
                        LuckyDogLogger.i("LuckyDogResourceManager", "handleSchema, schema is empty");
                        getInstance().LJIILIIL("LuckyDogResourceManager.handleSchema");
                    } else if (!C204944151f.LJIIIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleSchema, isPrivacyOk： ");
                        sb2.append(C204944151f.LJIIIZ);
                        LuckyDogLogger.i("LuckyDogResourceManager", StringBuilderCache.release(sb2));
                        C204944151f.LJIIIIZZ = str;
                        C204944151f.LJI = true;
                    } else if (TextUtils.isEmpty(luckyDogApiConfigManager.getDeviceId())) {
                        LuckyDogLogger.i("LuckyDogResourceManager", "handleSchema, did为空");
                        C204944151f.LJIIIIZZ = str;
                        C204944151f.LJII = true;
                    } else {
                        C204944151f.LIZIZ(str);
                    }
                    iOpenSchemaCallback2.onSuccess();
                    return true;
                }
                if (this.LJIJI && SchemaUtils.isLuckyDogContainerSchema(str)) {
                    ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
                    if (luckyDogSDKImpl != null) {
                        return luckyDogSDKImpl.openSchema(context, str, iOpenSchemaCallback2);
                    }
                    this.LIZLLL = str;
                    this.LJ = iOpenSchemaCallback2;
                    iOpenSchemaCallback2.onSuccess();
                    return true;
                }
                LuckyDogTaskManager.INSTANCE.getClass();
                ILuckyDogTaskConfig luckyDogTaskImpl2 = DependManager.getLuckyDogTaskImpl();
                if (luckyDogTaskImpl2 != null && luckyDogTaskImpl2.isThirdPartyExchangeSchema(str)) {
                    ILuckyDogTaskConfig luckyDogTaskImpl3 = DependManager.getLuckyDogTaskImpl();
                    if (luckyDogTaskImpl3 != null && (zHandleThirdPartyExchangeSchema = luckyDogTaskImpl3.handleThirdPartyExchangeSchema(str))) {
                        iOpenSchemaCallback2.onSuccess();
                        return zHandleThirdPartyExchangeSchema;
                    }
                    iOpenSchemaCallback2.onFail("luckydog exchange handle fail");
                    return zHandleThirdPartyExchangeSchema;
                }
                iOpenSchemaCallback2.onFail("dog not handle schema");
                return false;
            }
            LuckyDogLogger.i("LuckyDogSDKApiManager", "openSchema() called; but host is not luckydog");
            if (iOpenSchemaCallback != null) {
                luckyDogApiConfigManager.openHostSchema(luckyDogApiConfigManager.getAppContext(), str, iOpenSchemaCallback);
                if (!SchemaUtils.isLuckyDogContainerSchema(str)) {
                    iOpenSchemaCallback2.onSuccess();
                }
                return true;
            }
            boolean zOpenHostSchema = luckyDogApiConfigManager.openHostSchema(luckyDogApiConfigManager.getAppContext(), str);
            if (!SchemaUtils.isLuckyDogContainerSchema(str)) {
                if (zOpenHostSchema) {
                    iOpenSchemaCallback2.onSuccess();
                } else {
                    iOpenSchemaCallback2.onFail("host open fail");
                    return zOpenHostSchema;
                }
            }
            return zOpenHostSchema;
        }
        LuckyDogLogger.i("LuckyDogSDKApiManager", "openSchema() called; but is forbidden");
        LJIILIIL("LuckyDogSDKApiManager.openSchema");
        iOpenSchemaCallback2.onFail("dog forbidden");
        C1162180gEv.LIZ(str, DeepLinkType.TYPE_FORBIDDEN);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f7  */
    /* JADX WARN: Type inference failed for: r10v1, types: [X.151l, java.util.TimerTask] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.app.Application r16, com.bytedance.ug.sdk.luckydog.api.config.LuckyDogConfig r17, com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogSDKInitCallback r18) {
        /*
            Method dump skipped, instructions count: 1445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager.LIZLLL(android.app.Application, com.bytedance.ug.sdk.luckydog.api.config.LuckyDogConfig, com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogSDKInitCallback):void");
    }

    public static void LJIILJJIL(Activity activity, FrameLayout.LayoutParams layoutParams, int i, PendantStyle pendantStyle) {
        ILuckyDogTaskConfig luckyDogTaskImpl;
        LuckyDogTaskManager.INSTANCE.getClass();
        if (activity != null && (luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl()) != null) {
            luckyDogTaskImpl.showPendant(activity, layoutParams, i, pendantStyle);
        }
    }

    public static void LJIIJ(long j, String str, String str2, String str3, boolean z) {
        C1155670g4Q c1155670g4Q = new C1155670g4Q();
        c1155670g4Q.LIZIZ("popupId", String.valueOf(j));
        c1155670g4Q.LIZIZ(MiPushCommandMessage.KEY_REASON, str3);
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("pop_type", str);
        }
        map.put("status", Boolean.valueOf(z));
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("DialogALog", str2, map, c1155670g4Q);
    }
}
