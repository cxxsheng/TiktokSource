package com.bytedance.oscar.module.director.business;

import O.O;
import X.AbstractC372720Ecd;
import X.AbstractC810620VkH;
import X.C0HPS;
import X.C0HQ0;
import X.C0WE2;
import X.C0WE9;
import X.C0WTJ;
import X.C2220921BpP;
import X.C629820OgL;
import X.C823920WDr;
import X.C823930WDs;
import X.C857760Xe7;
import X.C857790XeA;
import X.C857850XeG;
import X.C857860XeH;
import X.InterfaceC810640VkJ;
import X.InterfaceC856790XcY;
import X.InterfaceC857810XeC;
import X.InterfaceC857830XeE;
import Y.AConsumerS107S0100000_20;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.oscar.api.director.AccountInfo;
import com.bytedance.oscar.api.director.DirectorModuleApi;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.oscar.channel.LoadingDialog;
import com.bytedance.oscar.channel.model.BDRRUIGesture;
import com.bytedance.oscar.channel.model.OptionModel;
import com.bytedance.oscar.channel.model.ServerCmd;
import com.bytedance.oscar.channel.model.ServerCmdData;
import com.bytedance.oscar.channel.model.UploadGestures;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.oscar.common.service.ScreenRecorderActivity;
import com.bytedance.oscar.common.service.ScreenRecorderService;
import com.bytedance.oscar.filecache.extension.FileExtensionKt;
import com.bytedance.oscar.filecache.service.FileCacheService;
import com.bytedance.oscar.filecache.strategy.CleanStrategies;
import com.bytedance.oscar.filecache.strategy.TriggerType;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.module.director.business.DirectorTask;
import com.bytedance.oscar.module.portal.BasePortalModule;
import com.bytedance.oscar.reporter.OkHttpReporter;
import com.bytedance.oscar.threads.OscarDispatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS78S1000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class DirectorModule extends BasePortalModule implements DirectorModuleApi {
    public static final C857850XeG Companion = new Object() { // from class: X.0XeG
    };
    public InterfaceC857810XeC curCaseAIDirMgr;
    public boolean isCapturing;

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public String saveToLocal(String str, String str2, String str3, String str4, boolean z) {
        return null;
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public boolean isCapturing() {
        return this.isCapturing;
    }

    @Override // com.bytedance.oscar.module.portal.BasePortalModule
    public AbstractC810620VkH reporter() {
        return new OkHttpReporter() { // from class: X.0Vlm
        };
    }

    @Override // com.bytedance.oscar.module.portal.BasePortalModule, X.InterfaceC856930Xcm
    public InterfaceC856790XcY taskFactory() {
        return new InterfaceC856790XcY() { // from class: X.0Xcn
            public final C827700WSf a = new C827700WSf("DIRECTOR");

            @Override // X.C0WT6
            public final C827700WSf getProperty() {
                return this.a;
            }

            @Override // X.InterfaceC856790XcY
            public final InterfaceC856780XcX LJFF() {
                return new DirectorTask(this.a);
            }
        };
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public void deleteRecordPermission() {
        CmdManager.LJJI.getClass();
        CmdManager.LJIIJJI().deleteRecordPermission();
    }

    public final void doKillApp() {
        CmdManager.LJJI.getClass();
        CmdManager.LJIIJJI().LJIILJJIL();
    }

    public String getMrId() {
        CmdManager.LJJI.getClass();
        return CmdManager.LJIIJJI().LJIIL();
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public AccountInfo getPublicAccountList() {
        CmdManager.LJJI.getClass();
        return CmdManager.LJIIJJI().getPublicAccountList();
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public String getUserAccountName() {
        CmdManager.LJJI.getClass();
        CmdManager.LJIIJJI().getUserAccountName();
        return "linzhonglong";
    }

    @Override // com.bytedance.oscar.module.portal.BasePortalModule, X.InterfaceC856930Xcm
    public void install() {
        LLog.LIZIZ("DirectorModule", "DirectorModule onInstall", new Object[0]);
    }

    public void prepareMrRecord() {
        CmdManager.LJJI.getClass();
        CmdManager.LJIIJJI().LJII();
    }

    @Override // com.bytedance.oscar.module.portal.BasePortalModule
    public InterfaceC857810XeC fileCacheDir() {
        InterfaceC857810XeC interfaceC857810XeCLIZ = FileCacheService.LIZ(FileCacheService.LJI, "director", C2220921BpP.LIZIZ(TriggerType.BOTH, 1, false, 12));
        FileExtensionKt.LIZ(interfaceC857810XeCLIZ.toFile());
        return interfaceC857810XeCLIZ;
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public void startRecord() {
        AppLifeCircleMgr.g.getClass();
        Activity topActivity = AppLifeCircleMgr.getTopActivity();
        C0WE9 c0we9 = ScreenRecorderService.Companion;
        if (topActivity != null) {
            c0we9.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(topActivity, new Intent(topActivity, (Class<?>) ScreenRecorderActivity.class));
        }
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public void addKillAppGesture() throws InterruptedException {
        CmdManager cmdManager = CmdManager.LJJI;
        AppLifeCircleMgr.g.getClass();
        Activity topActivity = AppLifeCircleMgr.getTopActivity();
        if (topActivity == null) {
            Intrinsics.throwNpe();
        }
        Window window = topActivity.getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "AppLifeCircleMgr.topActivity!!.window");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "AppLifeCircleMgr.topActivity!!.window.decorView");
        View rootView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView();
        Intrinsics.checkExpressionValueIsNotNull(rootView, "AppLifeCircleMgr.topActi…window.decorView.rootView");
        C0WTJ c0wtj = new C0WTJ() { // from class: X.0XeB
            @Override // X.C0WTJ
            public void onGestureEvent(BDRRUIGesture bDRRUIGesture) {
                CmdManager.LJJI.getClass();
                CmdManager.LJI.add(bDRRUIGesture);
                this.LIZ.cacheDataBeforeRestart();
                this.LIZ.doKillApp();
            }
        };
        cmdManager.getClass();
        CmdManager.LJIIIZ(rootView, 3, c0wtj);
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public void startCapture() {
        if (this.isCapturing) {
            C823920WDr.LIZ("正在录制");
            return;
        }
        CmdManager.LJJI.getClass();
        CmdManager.LJIIJ.clear();
        CmdManager.LJI.clear();
        CmdManager.LJIILIIL.clear();
        CmdManager.LJFF.clear();
        this.isCapturing = true;
        LLog.LIZIZ("DirectorModule", "startCapture", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.oscar.api.director.DirectorModuleApi.CaptureType finishCapture() throws java.lang.InterruptedException {
        /*
            r3 = this;
            boolean r0 = r3.isCapturing
            if (r0 != 0) goto Lc
            java.lang.String r0 = "还没开始录制"
            X.C823920WDr.LIZ(r0)
            com.bytedance.oscar.api.director.DirectorModuleApi$CaptureType r0 = com.bytedance.oscar.api.director.DirectorModuleApi.CaptureType.ERROR
            return r0
        Lc:
            com.bytedance.oscar.channel.CmdManager r2 = com.bytedance.oscar.channel.CmdManager.LJJI
            X.0zcd r0 = com.bytedance.oscar.common.view.AppWindows.LJ()
            if (r0 == 0) goto L42
            android.view.Window r1 = r0.b
            if (r1 != 0) goto L1b
        L18:
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L1b:
            r2.getClass()
            boolean r0 = com.bytedance.oscar.channel.CmdManager.LJJIFFI()
            if (r0 == 0) goto L3f
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r1)
            java.lang.String r0 = "window.decorView"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            android.view.View r2 = r1.getRootView()
            java.lang.String r0 = "window.decorView.rootView"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            X.0WTQ r1 = new X.0WTQ
            r1.<init>()
            r0 = 3
            com.bytedance.oscar.channel.CmdManager.LJIIIZ(r2, r0, r1)
        L3f:
            com.bytedance.oscar.api.director.DirectorModuleApi$CaptureType r0 = com.bytedance.oscar.api.director.DirectorModuleApi.CaptureType.CASEAI
            return r0
        L42:
            r1 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.oscar.module.director.business.DirectorModule.finishCapture():com.bytedance.oscar.api.director.DirectorModuleApi$CaptureType");
    }

    public void restartApp() {
        Object objInvoke;
        DirectorModuleApi directorModuleApi;
        Object objInvoke2;
        Object obj = null;
        if (C0WE2.LIZ) {
            Function0<Object> function0 = C823930WDs.LIZ.get(DirectorModuleApi.class);
            if (function0 != null) {
                objInvoke2 = function0.invoke();
            } else {
                objInvoke2 = null;
            }
            if (objInvoke2 instanceof DirectorModuleApi) {
                obj = objInvoke2;
            }
            directorModuleApi = (DirectorModuleApi) obj;
            if (directorModuleApi == null) {
                throw new RuntimeException(O.C("get ", DirectorModuleApi.class.getName(), " before init, please check your init logic, and ensure deploy by reflect in SpearCollector"));
            }
        } else {
            try {
                Function0<Object> function02 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                if (function02 != null) {
                    objInvoke = function02.invoke();
                } else {
                    objInvoke = null;
                }
                if (!(objInvoke instanceof DirectorModuleApi)) {
                    objInvoke = null;
                }
                directorModuleApi = (DirectorModuleApi) objInvoke;
                if (directorModuleApi != null) {
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.mod.director.bu.DirectorModule", "res12app", "java/lang/Throwable", ProfileManager.VERSION);
            }
            CmdManager cmdManager = CmdManager.LJJI;
            CmdManager.LJIIJJI().restartApp();
        }
        if (directorModuleApi.isCapturing()) {
            OscarDispatcher oscarDispatcher = OscarDispatcher.LJI;
            OscarDispatcher.LIZ().execute(new Runnable() { // from class: X.0XeF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    OptionModel optionModel = new OptionModel();
                    optionModel.setOperationType("launch_app");
                    optionModel.setDelay(5);
                    CmdManager.LJJI.getClass();
                    CmdManager.LJIILIIL.add(optionModel);
                }
            });
        }
        CmdManager cmdManager2 = CmdManager.LJJI;
        CmdManager.LJIIJJI().restartApp();
    }

    public final void cacheDataBeforeRestart() {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorPutString2;
        SharedPreferences.Editor editorPutString3;
        SharedPreferences.Editor editorPutString4;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences.Editor editorPutString5;
        SharedPreferences.Editor editorPutLong;
        Gson gson = C857760Xe7.LIZ;
        CmdManager.LJJI.getClass();
        String strLIZIZ = C857760Xe7.LIZIZ(CmdManager.LJI);
        String strLIZIZ2 = C857760Xe7.LIZIZ(CmdManager.LJIILIIL);
        String strLIZIZ3 = C857760Xe7.LIZIZ(CmdManager.LJIIJ);
        String strLIZIZ4 = C857760Xe7.LIZIZ(CmdManager.LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheDataBeforeRestart startCaptureTime=");
        sb.append(CmdManager.LJIJ);
        LLog.LIZJ("DirectorModule", StringBuilderCache.release(sb), new Object[0]);
        Context context = C0WE2.LIZIZ;
        if (context != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "oscar_sp_file", 0)) != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("caseaiRecord_gestureJson", strLIZIZ)) != null && (editorPutString2 = editorPutString.putString("caseaiRecord_optionJson", strLIZIZ2)) != null && (editorPutString3 = editorPutString2.putString("caseaiRecord_netJson", strLIZIZ3)) != null && (editorPutString4 = editorPutString3.putString("caseaiRecord", strLIZIZ4)) != null && (editorPutBoolean = editorPutString4.putBoolean("caseaiRecord_record_kill_app", true)) != null && (editorPutString5 = editorPutBoolean.putString("caseaiAB_settings", CmdManager.LJIL)) != null && (editorPutLong = editorPutString5.putLong("caseaiRecord_start_capture_time", (long) CmdManager.LJIJ)) != null) {
            editorPutLong.commit();
        }
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public void uploadGestureData() {
        String path;
        this.isCapturing = false;
        LLog.LIZIZ("DirectorModule", "finishCapture", new Object[0]);
        FileCacheService fileCacheService = FileCacheService.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("director/caseai_");
        LLog.LJIIIZ.getClass();
        sb.append(LLog.LIZJ.LIZ(System.currentTimeMillis()));
        String strRelease = StringBuilderCache.release(sb);
        Lazy lazy = CleanStrategies.LIZIZ;
        KProperty[] kPropertyArr = CleanStrategies.LIZ;
        InterfaceC857810XeC interfaceC857810XeCLIZ = FileCacheService.LIZ(fileCacheService, strRelease, (AbstractC372720Ecd) lazy.getValue());
        FileExtensionKt.LIZ(interfaceC857810XeCLIZ.toFile());
        this.curCaseAIDirMgr = interfaceC857810XeCLIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("录制数据保存在:");
        InterfaceC857810XeC interfaceC857810XeC = this.curCaseAIDirMgr;
        if (interfaceC857810XeC != null) {
            path = interfaceC857810XeC.getPath();
        } else {
            path = null;
        }
        sb2.append(path);
        LLog.LIZIZ("DirectorModule", StringBuilderCache.release(sb2), new Object[0]);
        AppLifeCircleMgr.g.getClass();
        Activity topActivity = AppLifeCircleMgr.getTopActivity();
        if (topActivity == null) {
            Intrinsics.throwNpe();
        }
        LoadingDialog loadingDialog = new LoadingDialog(topActivity, "上报中...");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(loadingDialog);
        Observable.create(new ObservableOnSubscribe<String>() { // from class: com.bytedance.oscar.module.director.business.DirectorModule$uploadGestureData$disposable$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<String> observableEmitter) throws Throwable {
                String sessionId;
                String caseId;
                String caseVersion;
                String strRelease2;
                List listSplit$default;
                ServerCmdData data;
                ServerCmdData data2;
                ServerCmdData data3;
                Gson gson = C857760Xe7.LIZ;
                CmdManager.LJJI.getClass();
                CmdManager.OscarGestureCopyOnWriteArrayList oscarGestureCopyOnWriteArrayList = CmdManager.LJI;
                String strLIZIZ = C857760Xe7.LIZIZ(oscarGestureCopyOnWriteArrayList);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("gestureArrJson length:");
                sb3.append(oscarGestureCopyOnWriteArrayList.size());
                LLog.LIZIZ("DirectorModule", StringBuilderCache.release(sb3), new Object[0]);
                ServerCmd serverCmd = CmdManager.LIZIZ;
                String str = null;
                if (serverCmd != null && (data3 = serverCmd.getData()) != null) {
                    sessionId = data3.getSessionId();
                } else {
                    sessionId = null;
                }
                if (TextUtils.isEmpty(sessionId)) {
                    observableEmitter.onNext("sessionId为空");
                    return;
                }
                ServerCmd serverCmd2 = CmdManager.LIZIZ;
                if (serverCmd2 != null && (data2 = serverCmd2.getData()) != null) {
                    caseId = data2.getCaseId();
                } else {
                    caseId = null;
                }
                if (TextUtils.isEmpty(caseId)) {
                    observableEmitter.onNext("caseId为空");
                    return;
                }
                ServerCmd serverCmd3 = CmdManager.LIZIZ;
                if (serverCmd3 != null && (data = serverCmd3.getData()) != null) {
                    caseVersion = data.getCaseVersion();
                } else {
                    caseVersion = null;
                }
                if (TextUtils.isEmpty(caseVersion)) {
                    observableEmitter.onNext("caseVersion为空");
                    return;
                }
                InterfaceC857810XeC interfaceC857810XeC2 = this.LIZ.curCaseAIDirMgr;
                if (interfaceC857810XeC2 == null) {
                    Intrinsics.throwNpe();
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(sessionId);
                sb4.append('_');
                sb4.append(caseId);
                sb4.append('_');
                sb4.append(caseVersion);
                sb4.append("_GestureArr.json");
                File fileLIZ = C857790XeA.LIZ(interfaceC857810XeC2, StringBuilderCache.release(sb4));
                FileExtensionKt.LIZIZ(fileLIZ, new ALambdaS78S1000000_27(strLIZIZ, 2));
                if (fileLIZ.exists() && fileLIZ.length() != 0) {
                    InterfaceC857810XeC interfaceC857810XeC3 = this.LIZ.curCaseAIDirMgr;
                    if (interfaceC857810XeC3 == null) {
                        Intrinsics.throwNpe();
                    }
                    File fileLIZ2 = C857790XeA.LIZ(interfaceC857810XeC3, "record_ab_data.json");
                    InterfaceC857810XeC interfaceC857810XeC4 = this.LIZ.curCaseAIDirMgr;
                    if (interfaceC857810XeC4 == null) {
                        Intrinsics.throwNpe();
                    }
                    File fileLIZ3 = C857790XeA.LIZ(interfaceC857810XeC4, "mock_ab_data.json");
                    FileExtensionKt.LIZIZ(fileLIZ2, AFLambdaS385S0000000_27.get$arr$(8));
                    StringBuilder sb5 = StringBuilderCache.get();
                    String parent = fileLIZ2.getParent();
                    if (parent == null) {
                        Intrinsics.throwNpe();
                    }
                    sb5.append(parent);
                    sb5.append("/mockData.zip");
                    String strRelease3 = StringBuilderCache.release(sb5);
                    File file = new File(strRelease3);
                    C0HQ0.LIZ(strRelease3, CollectionsKt__CollectionsKt.listOf((Object[]) new File[]{fileLIZ2, fileLIZ3}));
                    if (file.exists() && file.length() != 0) {
                        InterfaceC857810XeC interfaceC857810XeC5 = this.LIZ.curCaseAIDirMgr;
                        if (interfaceC857810XeC5 == null) {
                            Intrinsics.throwNpe();
                        }
                        File fileLIZ4 = C857790XeA.LIZ(interfaceC857810XeC5, "NetArr.json");
                        FileExtensionKt.LIZIZ(fileLIZ4, new ALambdaS78S1000000_27(GsonProtectorUtils.toJson(C857760Xe7.LIZ, CmdManager.LJIIJ), 3));
                        if (fileLIZ4.exists() && fileLIZ4.length() != 0) {
                            LLog.LJIIIZ.getClass();
                            String strLIZLLL = LLog.LIZLLL();
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(fileLIZ.getParent());
                            sb6.append('/');
                            sb6.append(LLog.LIZJ.LIZ(System.currentTimeMillis()));
                            sb6.append(".log");
                            String strRelease4 = StringBuilderCache.release(sb6);
                            C0HPS.LIZ(strLIZLLL, strRelease4);
                            File fileLIZJ = C0HPS.LIZJ(strLIZLLL);
                            if (fileLIZJ != null) {
                                if (fileLIZJ.isDirectory()) {
                                    C0HPS.LIZIZ(fileLIZJ);
                                } else if (fileLIZJ.exists() && fileLIZJ.isFile()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZJ);
                                }
                            }
                            File file2 = new File(strRelease4);
                            if (file2.exists() && file2.length() != 0) {
                                ScreenRecorderService.Companion.getClass();
                                C629820OgL c629820OgL = ScreenRecorderService.recorder;
                                if (c629820OgL != null) {
                                    str = c629820OgL.LJIIIZ;
                                }
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("screenRecordFilePath:");
                                sb7.append(str);
                                LLog.LIZIZ("DirectorModule", StringBuilderCache.release(sb7), new Object[0]);
                                if (str != null) {
                                    int i = 0;
                                    while (true) {
                                        if ((new File(str).exists() && new File(str).length() != 0) || i == 2) {
                                            break;
                                        }
                                        LLog.LIZIZ("DirectorModule", "screenRecordFile loop get!", new Object[0]);
                                        Thread.sleep(2000L);
                                        i++;
                                    }
                                }
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append(fileLIZ.getParent());
                                sb8.append('/');
                                if (str == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null)) == null || (strRelease2 = (String) CollectionsKt___CollectionsKt.lastOrNull(listSplit$default)) == null) {
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    LLog.LJIIIZ.getClass();
                                    sb9.append(LLog.LIZJ.LIZ(System.currentTimeMillis()));
                                    sb9.append(".mp4");
                                    strRelease2 = StringBuilderCache.release(sb9);
                                }
                                sb8.append(strRelease2);
                                String strRelease5 = StringBuilderCache.release(sb8);
                                C0HPS.LIZ(str, strRelease5);
                                File fileLIZJ2 = C0HPS.LIZJ(str);
                                if (fileLIZJ2 != null) {
                                    if (fileLIZJ2.isDirectory()) {
                                        C0HPS.LIZIZ(fileLIZJ2);
                                    } else if (fileLIZJ2.exists() && fileLIZJ2.isFile()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZJ2);
                                    }
                                }
                                File file3 = new File(strRelease5);
                                if (!file3.exists() || file3.length() == 0) {
                                    observableEmitter.onNext("录屏文件为null");
                                }
                                StringBuilder sb10 = StringBuilderCache.get();
                                sb10.append("target dir=");
                                sb10.append(file3.getParent());
                                LLog.LIZIZ("DirectorModule", StringBuilderCache.release(sb10), new Object[0]);
                                DirectorModule directorModule = this.LIZ;
                                Context context = C0WE2.LIZIZ;
                                if (context == null) {
                                    Intrinsics.throwNpe();
                                }
                                InterfaceC857810XeC interfaceC857810XeC6 = this.LIZ.curCaseAIDirMgr;
                                if (interfaceC857810XeC6 == null) {
                                    Intrinsics.throwNpe();
                                }
                                String strUploadHistoryGesture = directorModule.uploadHistoryGesture(context, interfaceC857810XeC6.getPath());
                                DirectorModule directorModule2 = this.LIZ;
                                Context context2 = C0WE2.LIZIZ;
                                if (context2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                directorModule2.deleteAllFilesInDirector(context2);
                                StringBuilder sb11 = StringBuilderCache.get();
                                sb11.append("上报手势Gestures结束:");
                                sb11.append(strUploadHistoryGesture);
                                observableEmitter.onNext(StringBuilderCache.release(sb11));
                                return;
                            }
                            observableEmitter.onNext("日志文件为null");
                            return;
                        }
                        observableEmitter.onNext("网络文件为null");
                        return;
                    }
                    observableEmitter.onNext("Mock文件为null");
                    return;
                }
                observableEmitter.onNext("手势文件为null");
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20(loadingDialog, 14));
    }

    @Override // com.bytedance.oscar.module.portal.BasePortalModule
    public InterfaceC810640VkJ createInfo(File file) {
        return new InterfaceC810640VkJ() { // from class: X.0Xew
        };
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public AccountInfo getPersonalAccountList(String str) {
        CmdManager.LJJI.getClass();
        return CmdManager.LJIIJJI().getPersonalAccountList(str);
    }

    public final void deleteAllFilesInDirector(Context context) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null), "director");
        LLog.LIZIZ("DirectorModule", "prepare 2 delete all director files!", new Object[0]);
        if (file.exists() && file.isDirectory()) {
            FilesKt__UtilsKt.deleteRecursively(file);
        }
    }

    public String uploadHistoryGesture(Context context, String str) {
        String str2;
        String str3;
        String str4;
        String strLJIILIIL;
        String strLJIILIIL2;
        String strLJIILIIL3;
        String strLJIILIIL4;
        int i;
        Integer numValueOf;
        Integer numValueOf2;
        boolean z;
        File file = new File(str);
        if (file.exists()) {
            Iterator it = ((ArrayList) C0HPS.LIZLLL(file, new C857860XeH(), false)).iterator();
            File file2 = null;
            File file3 = null;
            File file4 = null;
            File file5 = null;
            File file6 = null;
            while (it.hasNext()) {
                File file7 = (File) it.next();
                Intrinsics.checkExpressionValueIsNotNull(file7, "file");
                String name = file7.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
                String name2 = file7.getName();
                Intrinsics.checkExpressionValueIsNotNull(name2, "file.name");
                String strSubstring = name.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) name2, ".", 0, false, 6, (Object) null) + 1);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                if (Intrinsics.areEqual(strSubstring, "mp4")) {
                    file3 = file7;
                } else if (Intrinsics.areEqual(strSubstring, "log")) {
                    file4 = file7;
                } else {
                    String name3 = file7.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name3, "file.name");
                    if (StringsKt__StringsJVMKt.endsWith$default(name3, "GestureArr.json", false, 2, null)) {
                        file2 = file7;
                    } else {
                        String name4 = file7.getName();
                        Intrinsics.checkExpressionValueIsNotNull(name4, "file.name");
                        if (StringsKt__StringsJVMKt.endsWith$default(name4, "mockData.zip", false, 2, null)) {
                            file5 = file7;
                        } else {
                            String name5 = file7.getName();
                            Intrinsics.checkExpressionValueIsNotNull(name5, "file.name");
                            if (StringsKt__StringsJVMKt.endsWith$default(name5, "NetArr.json", false, 2, null)) {
                                file6 = file7;
                            }
                        }
                    }
                }
            }
            String strLJIILIIL5 = "";
            if (file2 == null) {
                str2 = "";
                str3 = "";
                str4 = "";
            } else {
                String name6 = file2.getName();
                Intrinsics.checkExpressionValueIsNotNull(name6, "gestureFile.name");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) name6, new String[]{"_"}, false, 0, 6, (Object) null);
                str3 = (String) listSplit$default.get(0);
                str4 = (String) listSplit$default.get(1);
                str2 = (String) listSplit$default.get(2);
            }
            if (file3 == null) {
                strLJIILIIL = "";
            } else {
                CmdManager.LJJI.getClass();
                strLJIILIIL = CmdManager.LJIIJJI().LJIILIIL(file3);
            }
            if (file4 == null) {
                strLJIILIIL2 = "";
            } else {
                CmdManager.LJJI.getClass();
                strLJIILIIL2 = CmdManager.LJIIJJI().LJIILIIL(file4);
            }
            if (file2 == null) {
                strLJIILIIL3 = "";
            } else {
                CmdManager.LJJI.getClass();
                strLJIILIIL3 = CmdManager.LJIIJJI().LJIILIIL(file2);
            }
            if (file5 == null) {
                strLJIILIIL4 = "";
            } else {
                CmdManager.LJJI.getClass();
                strLJIILIIL4 = CmdManager.LJIIJJI().LJIILIIL(file5);
            }
            if (file6 != null) {
                CmdManager.LJJI.getClass();
                strLJIILIIL5 = CmdManager.LJIIJJI().LJIILIIL(file6);
            }
            if (!TextUtils.isEmpty(strLJIILIIL2) && !TextUtils.isEmpty(strLJIILIIL3) && !TextUtils.isEmpty(strLJIILIIL4) && !TextUtils.isEmpty(strLJIILIIL5)) {
                UploadGestures uploadGestures = new UploadGestures();
                uploadGestures.setLogs(new UploadGestures.Logs());
                uploadGestures.setSessionInfo(new UploadGestures.SessionInfo());
                UploadGestures.SessionInfo sessionInfo = uploadGestures.getSessionInfo();
                if (sessionInfo != null) {
                    sessionInfo.setSessionId(str3);
                }
                UploadGestures.Logs logs = uploadGestures.getLogs();
                if (logs != null) {
                    logs.setSdklog(strLJIILIIL2);
                }
                uploadGestures.setScreenRecordURL(strLJIILIIL);
                uploadGestures.setExtra(new UploadGestures.Extra());
                uploadGestures.setMockUrl(strLJIILIIL4);
                uploadGestures.setAppInfo(new UploadGestures.AppInfo());
                UploadGestures.AppInfo appInfo = uploadGestures.getAppInfo();
                if (appInfo != null) {
                    CmdManager.LJJI.getClass();
                    CmdManager.LJIIJJI().LJJIIJ();
                    appInfo.setPlatformName("Android");
                }
                UploadGestures.AppInfo appInfo2 = uploadGestures.getAppInfo();
                if (appInfo2 != null) {
                    CmdManager.LJJI.getClass();
                    appInfo2.setVersionName(CmdManager.LJIIJJI().versionName());
                }
                UploadGestures.AppInfo appInfo3 = uploadGestures.getAppInfo();
                if (appInfo3 != null) {
                    CmdManager.LJJI.getClass();
                    appInfo3.setBundleVersion(CmdManager.LJIIJJI().updateVersionCode());
                }
                UploadGestures.AppInfo appInfo4 = uploadGestures.getAppInfo();
                if (appInfo4 != null) {
                    CmdManager.LJJI.getClass();
                    appInfo4.setAppName(CmdManager.LJIIJJI().appName());
                }
                UploadGestures.AppInfo appInfo5 = uploadGestures.getAppInfo();
                if (appInfo5 != null) {
                    CmdManager.LJJI.getClass();
                    appInfo5.setAppID(CmdManager.LJIIJJI().appId());
                }
                UploadGestures.AppInfo appInfo6 = uploadGestures.getAppInfo();
                if (appInfo6 != null) {
                    CmdManager.LJJI.getClass();
                    CmdManager.LJIIJJI().LIZ();
                    appInfo6.setProductId(11);
                }
                UploadGestures.AppInfo appInfo7 = uploadGestures.getAppInfo();
                if (appInfo7 != null) {
                    CmdManager.LJJI.getClass();
                    appInfo7.setBundleIdentifier(CmdManager.LJIIJJI().LJIJJ());
                }
                UploadGestures.AppInfo appInfo8 = uploadGestures.getAppInfo();
                if (appInfo8 != null) {
                    CmdManager.LJJI.getClass();
                    appInfo8.setCurrentChannel(CmdManager.LJIIJJI().LJJIII());
                }
                UploadGestures.AppInfo appInfo9 = uploadGestures.getAppInfo();
                if (appInfo9 != null) {
                    CmdManager.LJJI.getClass();
                    appInfo9.setAppDisplayName(CmdManager.LJIIJJI().LJFF());
                }
                uploadGestures.setTosGestureUrl(strLJIILIIL3);
                uploadGestures.setDeviceInfo(new UploadGestures.DeviceInfo());
                UploadGestures.DeviceInfo deviceInfo = uploadGestures.getDeviceInfo();
                if (deviceInfo != null) {
                    CmdManager.LJJI.getClass();
                    CmdManager.LJIIJJI().LJJIIJ();
                    deviceInfo.setPlatformName("Android");
                }
                UploadGestures.DeviceInfo deviceInfo2 = uploadGestures.getDeviceInfo();
                if (deviceInfo2 != null) {
                    CmdManager.LJJI.getClass();
                    deviceInfo2.setPlatformString(CmdManager.LJIIJJI().LJIIJ());
                }
                UploadGestures.DeviceInfo deviceInfo3 = uploadGestures.getDeviceInfo();
                if (deviceInfo3 != null) {
                    CmdManager.LJJI.getClass();
                    deviceInfo3.setDid(CmdManager.LJIIJJI().LJJII());
                }
                UploadGestures.DeviceInfo deviceInfo4 = uploadGestures.getDeviceInfo();
                if (deviceInfo4 != null) {
                    CmdManager.LJJI.getClass();
                    deviceInfo4.setOSVersion(CmdManager.LJIIJJI().LJIJJLI());
                }
                UploadGestures.DeviceInfo deviceInfo5 = uploadGestures.getDeviceInfo();
                if (deviceInfo5 != null) {
                    CmdManager.LJJI.getClass();
                    deviceInfo5.setPlatform(CmdManager.LJIIJJI().LIZLLL());
                }
                UploadGestures.DeviceInfo deviceInfo6 = uploadGestures.getDeviceInfo();
                if (deviceInfo6 != null) {
                    CmdManager.LJJI.getClass();
                    deviceInfo6.setUdid(CmdManager.LJIIJJI().LJJIIJZLJL());
                }
                UploadGestures.DeviceInfo deviceInfo7 = uploadGestures.getDeviceInfo();
                if (deviceInfo7 != null) {
                    CmdManager.LJJI.getClass();
                    deviceInfo7.setResolutionString(CmdManager.LJIIJJI().LJIIZILJ());
                }
                UploadGestures.DeviceInfo deviceInfo8 = uploadGestures.getDeviceInfo();
                if (deviceInfo8 != null) {
                    CmdManager.LJJI.getClass();
                    CmdManager.LJIIJJI().LJIIJJI();
                    deviceInfo8.setIPhoneXSeries("FALSE");
                }
                CmdManager.LJJI.getClass();
                Iterator<OptionModel> it2 = CmdManager.LJIILIIL.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    OptionModel next = it2.next();
                    if (CollectionsKt__CollectionsJVMKt.listOf("input_text").contains(next.getOperationType()) && i2 - 1 >= 0) {
                        OptionModel.Data data = next.getData();
                        if (data != null) {
                            numValueOf = Integer.valueOf(data.getId());
                        } else {
                            numValueOf = null;
                        }
                        CmdManager.OscarOptionCopyOnWriteArrayList oscarOptionCopyOnWriteArrayList = CmdManager.LJIILIIL;
                        OptionModel.Data data2 = oscarOptionCopyOnWriteArrayList.get(i).getData();
                        if (data2 != null) {
                            numValueOf2 = Integer.valueOf(data2.getId());
                        } else {
                            numValueOf2 = null;
                        }
                        if (Intrinsics.areEqual(numValueOf, numValueOf2) && Intrinsics.areEqual(next.getOperationType(), oscarOptionCopyOnWriteArrayList.get(i).getOperationType())) {
                            Iterator<BDRRUIGesture> it3 = CmdManager.LJI.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    BDRRUIGesture next2 = it3.next();
                                    if (next2.getBeginTime() > CmdManager.LJIILIIL.get(i).getTimestamp() && next2.getBeginTime() < next.getTimestamp()) {
                                        z = false;
                                        break;
                                    }
                                } else {
                                    z = true;
                                    break;
                                }
                            }
                            OptionModel.Data data3 = CmdManager.LJIILIIL.get(i).getData();
                            if (data3 != null) {
                                data3.setDuplicate(z);
                            }
                        }
                    }
                    i2++;
                }
                for (int size = CmdManager.LJIILIIL.size() - 1; size >= 0; size--) {
                    CmdManager.OscarOptionCopyOnWriteArrayList oscarOptionCopyOnWriteArrayList2 = CmdManager.LJIILIIL;
                    OptionModel.Data data4 = oscarOptionCopyOnWriteArrayList2.get(size).getData();
                    if (data4 != null && data4.getDuplicate()) {
                        oscarOptionCopyOnWriteArrayList2.remove(size);
                    }
                }
                CmdManager.LJJI.getClass();
                uploadGestures.setOperations(CmdManager.LJIILIIL);
                uploadGestures.setTosNetworkUrl(strLJIILIIL5);
                InterfaceC857830XeE interfaceC857830XeELJIIJJI = CmdManager.LJIIJJI();
                String strLIZIZ = C857760Xe7.LIZIZ(uploadGestures);
                if (strLIZIZ == null) {
                    Intrinsics.throwNpe();
                }
                if (interfaceC857830XeELJIIJJI.LJIJ(strLIZIZ, str4, str2)) {
                    LLog.LIZIZ("DirectorModule", "上报成功，删除文件夹", new Object[0]);
                    return "上报成功!";
                }
                return "上报文件夹不存在";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\n上传失败:\nscreenRecordUrl:");
            sb.append(strLJIILIIL);
            sb.append("\nlogUrl:");
            sb.append(strLJIILIIL2);
            sb.append("\ngestureUrl:");
            sb.append(strLJIILIIL3);
            sb.append("\nabSettingsUrl:");
            sb.append(strLJIILIIL4);
            sb.append("\nnetUrl:");
            sb.append(strLJIILIIL5);
            return StringBuilderCache.release(sb);
        }
        return "上报文件夹不存在";
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public boolean saveAccountInfo(String str, String str2, String str3, String str4, int i) {
        CmdManager.LJJI.getClass();
        return CmdManager.LJIIJJI().saveAccountInfo(str, str2, str3, str4, i);
    }
}
