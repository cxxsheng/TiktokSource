package com.minigame.merge.miniapp.inner;

import X.C0H3S;
import X.C0J4D;
import X.C0J9U;
import X.C483410Iqm;
import X.C484090Irs;
import X.C485620IuL;
import X.C486640Ivz;
import X.C491060J7l;
import X.C491120J7r;
import X.C491130J7s;
import X.C491140J7t;
import X.C491150J7u;
import X.RunnableC485680IuR;
import android.app.Activity;
import android.database.Cursor;
import android.os.Bundle;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.domains.DomainService;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.business.block.contextservice.BlockPageManager;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.appbase.base.language.LanguageUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.extraWeb.control.ModalWebViewControl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class InnerServiceImpl extends InnerService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void sendMsgToJsCore(String str, String str2) {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public JSONObject getNetCommonParams() {
        return C485620IuL.LJ();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public List<String> getCanJumpOtherMiniAppList() {
        Map<String, List<String>> domainMap = ((DomainService) getAppContext().getService(DomainService.class)).getDomainMap();
        if (domainMap != null) {
            return domainMap.get("appids");
        }
        return null;
    }

    public InnerServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public boolean closeModalWebView(int i) {
        return ((ModalWebViewControl) getAppContext().getService(ModalWebViewControl.class)).closeModalWebView(i);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void reportJsRuntimeError(InnerService.JsRuntimeError jsRuntimeError) {
        int type;
        C491130J7s c491130J7s = C491140J7t.LIZ;
        BdpAppContext appContext = getAppContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\nextend:");
        sb.append(jsRuntimeError.getExtend());
        BdpLogger.e("JsRuntimeErrorReporter", "js runtime error, \nerrorType:", jsRuntimeError.getErrorType(), "\nmessage:", jsRuntimeError.getMessage(), "\nstack:", jsRuntimeError.getStack(), StringBuilderCache.release(sb));
        if (appContext != null && appContext.getAppInfo() != null) {
            type = appContext.getAppInfo().getType();
        } else {
            type = -1;
        }
        int i = c491130J7s.LIZ;
        c491130J7s.LIZ = i + 1;
        if (i <= 0) {
            C486640Ivz.LIZJ(appContext, null, null, "mp_js_runtime_error", type, jsRuntimeError.getOriginParam());
            BdpAppMonitor.flush();
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public List<InnerService.MiniAppUsageRecordInfo> getMiniAppUsageRecordList(List<String> list) {
        ArrayList arrayList = new ArrayList();
        C0H3S c0h3s = C491150J7u.LIZ.LIZ;
        c0h3s.getClass();
        ArrayList arrayList2 = new ArrayList();
        if (list != null && !list.isEmpty()) {
            try {
                try {
                    c0h3s.LIZIZ = c0h3s.LIZ.getReadableDatabase();
                    c0h3s.LIZJ = c0h3s.LIZIZ.rawQuery(String.format("select appID,startTime,duration,scene,subScene from %s where startTime>?", "TB_USAGE_RECODR"), new String[]{String.valueOf(System.currentTimeMillis() - 172800000)});
                    while (c0h3s.LIZJ.moveToNext()) {
                        Cursor cursor = c0h3s.LIZJ;
                        String string = cursor.getString(C0H3S.LIZJ(cursor, "appID"));
                        if (list.contains(string)) {
                            C491120J7r c491120J7r = new C491120J7r();
                            c491120J7r.LIZ = string;
                            Cursor cursor2 = c0h3s.LIZJ;
                            c491120J7r.LIZIZ = Long.valueOf(cursor2.getLong(C0H3S.LIZJ(cursor2, "startTime")));
                            Cursor cursor3 = c0h3s.LIZJ;
                            c491120J7r.LIZJ = Long.valueOf(cursor3.getLong(C0H3S.LIZJ(cursor3, "duration")));
                            Cursor cursor4 = c0h3s.LIZJ;
                            c491120J7r.LIZLLL = cursor4.getString(C0H3S.LIZJ(cursor4, Scene.SCENE_SERVICE));
                            Cursor cursor5 = c0h3s.LIZJ;
                            c491120J7r.LJ = cursor5.getString(C0H3S.LIZJ(cursor5, "subScene"));
                            arrayList2.add(c491120J7r);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.dat1.usa.usa3", "gava3usarecili", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("UsageRecordDao", e);
                }
            } finally {
                Cursor cursor6 = c0h3s.LIZJ;
                if (cursor6 != null) {
                    cursor6.close();
                    c0h3s.LIZJ = null;
                }
                c0h3s.LIZIZ.close();
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C491120J7r c491120J7r2 = (C491120J7r) it.next();
            InnerService.MiniAppUsageRecordInfo miniAppUsageRecordInfo = new InnerService.MiniAppUsageRecordInfo();
            miniAppUsageRecordInfo.setAppID(c491120J7r2.LIZ);
            miniAppUsageRecordInfo.setStartTime(c491120J7r2.LIZIZ);
            miniAppUsageRecordInfo.setDuration(c491120J7r2.LIZJ);
            miniAppUsageRecordInfo.setScene(c491120J7r2.LIZLLL);
            miniAppUsageRecordInfo.setSubScene(c491120J7r2.LJ);
            arrayList.add(miniAppUsageRecordInfo);
        }
        return arrayList;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void preloadMiniProgram(String str, final InnerService.ICallbackResult iCallbackResult) {
        BdpPool.execute(BdpTask.TaskType.IO, new RunnableC485680IuR(str, new IpcBaseCallback<Bundle>() { // from class: com.minigame.merge.miniapp.inner.InnerServiceImpl.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str2, Bundle bundle) {
                if (i == 100) {
                    if (bundle != null) {
                        if (bundle.getBoolean("preload_app_result")) {
                            iCallbackResult.onSuccess(null);
                            return;
                        } else {
                            iCallbackResult.onFail(0, bundle.getString("preload_app_failed_message", "ipc fail"));
                            return;
                        }
                    }
                    iCallbackResult.onFail(0, "ipc fail");
                    return;
                }
                iCallbackResult.onFail(0, "ipc fail");
            }
        }));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void openModalWebView(String str, InnerService.ICallbackResult iCallbackResult) throws JSONException, IOException {
        ModalWebViewControl modalWebViewControl = (ModalWebViewControl) getAppContext().getService(ModalWebViewControl.class);
        modalWebViewControl.openModalWebView(str, new C0J4D(this, iCallbackResult, modalWebViewControl));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void operateModalWebViewShowState(Integer num, boolean z, InnerService.ICallbackResult iCallbackResult) {
        ((ModalWebViewControl) getAppContext().getService(ModalWebViewControl.class)).operateModalWebViewShowState(num.intValue(), z, new C491060J7l(iCallbackResult));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void showErrorPage(String str, final boolean z, boolean z2) {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        if ("appblock".equals(str)) {
            ((BlockPageManager) getAppContext().getService(BlockPageManager.class)).handleErrorPage();
        }
        C484090Irs.LIZ = "others";
        C484090Irs.LIZIZ = true;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || !((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).handleAppDisablePage(currentActivity, schemeInfo.toSchema())) {
            BdpRouterService bdpRouterService = (BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C483410Iqm.LIZ().LIZ);
            sb.append("/");
            sb.append(str);
            sb.append("?");
            sb.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
            bdpRouterService.jumpToWebView(currentActivity, StringBuilderCache.release(sb), null, true);
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0J7n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    ((LaunchScheduler) this.b.getAppContext().getService(LaunchScheduler.class)).tryFinishApp(CameraPositionSearchWaitTime.DEFAULT, ExitReason.API, "showErrorPage close");
                } else {
                    ((LaunchScheduler) this.b.getAppContext().getService(LaunchScheduler.class)).tryFinishApp(100, ExitReason.API, "showErrorPage");
                }
            }
        }, true);
    }
}
