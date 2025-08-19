package com.tt.miniapp.entity;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.helper.SettingsHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.manager.HostActivityManager;
import com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.miniapphost.AppbrandSupport;
import com.tt.miniapphost.entity.AppRunningEntity;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AppJumpListManager {
    public static final LinkedHashMap<String, AppRunningEntity> applist = new LinkedHashMap<>();
    public static volatile String currentForegroundAppId;
    public static volatile String needKillAppId;

    public static void init() {
        MiniAppLaunchInfoPool.getAppXProcessMonitor().addStatusListener(new ProcessStatusListener() { // from class: com.tt.miniapp.entity.AppJumpListManager.4
            @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
            public void onAlive(ProcessMonitor processMonitor) {
            }

            @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
            public void onDied(final List<String> list, ProcessMonitor processMonitor) {
                AppJumpListManager.notifyUpdateAppJumpList(processMonitor, list);
                if (list.size() > 0) {
                    BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.entity.AppJumpListManager.4.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                HostActivityManager.closeOpenSchemaHostStackRelayActivity((String) it.next());
                            }
                        }
                    });
                }
            }
        });
    }

    public static void clearAppList() {
        BdpLogger.i("AppJumpListManager", "clearAppList");
        LinkedHashMap<String, AppRunningEntity> linkedHashMap = applist;
        if (linkedHashMap.size() <= 0) {
            return;
        }
        synchronized (AppJumpListManager.class) {
            linkedHashMap.clear();
        }
        currentForegroundAppId = "";
    }

    public static void clearCurrentForegroundAppId() {
        if (!TextUtils.isEmpty(currentForegroundAppId)) {
            BdpLogger.i("AppJumpListManager", "clearCurrentForegroundAppId");
        }
        synchronized (AppJumpListManager.class) {
            currentForegroundAppId = "";
        }
    }

    public static void killPreAppIfNeed() {
        if (!TextUtils.isEmpty(needKillAppId)) {
            BdpLogger.w("AppJumpListManager", "exitPreAppIfNeed ", needKillAppId);
            LaunchInfo bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(needKillAppId);
            if (bindLaunchInfo != null) {
                bindLaunchInfo.forceRelease();
            }
            needKillAppId = null;
        }
    }

    public static String getNeedKillAppId() {
        int i;
        SparseArray sparseArray = new SparseArray();
        Iterator<String> it = applist.keySet().iterator();
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (it.hasNext()) {
                String next = it.next();
                if (i3 < 3) {
                    AppRunningEntity appRunningEntity = applist.get(next);
                    if (appRunningEntity.isSpecial()) {
                        i4 = 10;
                    }
                    if (appRunningEntity.isGame()) {
                        i = i4 * 5;
                    } else {
                        i = i4 * 10;
                    }
                    int i5 = i + i3;
                    if (i2 == -1 || i2 > i5) {
                        i2 = i5;
                    }
                    sparseArray.put(i5, appRunningEntity.getAppId());
                    i3++;
                }
            } else {
                String str = (String) sparseArray.get(i2);
                BdpLogger.i("AppJumpListManager", "getNeedKillAppId: ", str);
                return str;
            }
        }
    }

    public static void notifyUpdateSnapshot(String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("AppJumpListManager", "notifyUpdateSnapshot appId:", str);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        InnerMiniAppProcessBridge.notifyUpdateSnapshotEvent(str);
    }

    public static synchronized AppRunningEntity getPreAppRunningEntity(String str) {
        LinkedHashMap<String, AppRunningEntity> linkedHashMap = applist;
        if (linkedHashMap.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        AppRunningEntity appRunningEntity = linkedHashMap.get(str);
        if (appRunningEntity == null) {
            return null;
        }
        return linkedHashMap.get(appRunningEntity.getPreAppId());
    }

    public static synchronized boolean isInAppJumpList(String str) {
        LinkedHashMap<String, AppRunningEntity> linkedHashMap = applist;
        AppRunningEntity appRunningEntity = linkedHashMap.get(str);
        if (appRunningEntity == null) {
            return false;
        }
        if (!TextUtils.isEmpty(appRunningEntity.getPreAppId())) {
            return true;
        }
        for (AppRunningEntity appRunningEntity2 : linkedHashMap.values()) {
            if (appRunningEntity2 != null && TextUtils.equals(appRunningEntity2.getPreAppId(), str)) {
                return true;
            }
        }
        return false;
    }

    public static synchronized AppRunningEntity removeApp(String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("AppJumpListManager", "removeApp() called with: appId = [", str, "]", "applist:", applist);
        }
        LinkedHashMap<String, AppRunningEntity> linkedHashMap = applist;
        AppRunningEntity appRunningEntityRemove = linkedHashMap.remove(str);
        if (appRunningEntityRemove != null) {
            if (TextUtils.equals(currentForegroundAppId, str)) {
                currentForegroundAppId = appRunningEntityRemove.getPreAppId();
            } else {
                Iterator<String> it = linkedHashMap.keySet().iterator();
                while (it.hasNext()) {
                    AppRunningEntity appRunningEntity = applist.get(it.next());
                    if (appRunningEntity != null && TextUtils.equals(str, appRunningEntity.getPreAppId())) {
                        appRunningEntity.setPreAppId(appRunningEntityRemove.getPreAppId());
                        notifyUpdateSnapshot(appRunningEntity.getAppId());
                    }
                }
            }
            return appRunningEntityRemove;
        }
        return null;
    }

    public static void notifyUpdateAppJumpList(ProcessMonitor processMonitor, List<String> list) {
        if (ProcessUtil.checkProcessExist(BdpBaseApp.getApplication(), processMonitor.processName)) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                removeApp(it.next());
            }
        }
    }

    public static void jumpToApp(String str, String str2, boolean z) {
        jumpToAppWithExtra(str, str2, z, null);
    }

    public static synchronized void addToList(String str, String str2, boolean z) {
        boolean z2;
        if (TextUtils.isEmpty(str)) {
            BdpLogger.e("AppJumpListManager", "addToList() called with: appId isEmpty");
            return;
        }
        if (TextUtils.equals(str, str2)) {
            str2 = "";
            z2 = true;
        } else {
            z2 = false;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("AppJumpListManager", "addToList() called with: appId = [", str, "], preAppId = [", str2, "] , applist:", applist);
        }
        AppRunningEntity appRunningEntityRemoveApp = removeApp(str);
        if (appRunningEntityRemoveApp != null) {
            if (!z2) {
                appRunningEntityRemoveApp.setPreAppId(str2);
            }
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("AppJumpListManager", "addToList() updateEntity entity:", appRunningEntityRemoveApp);
            }
            applist.put(str, appRunningEntityRemoveApp);
            currentForegroundAppId = str;
            return;
        }
        if (z) {
            final String appId = null;
            int i = 0;
            for (String str3 : applist.keySet()) {
                LinkedHashMap<String, AppRunningEntity> linkedHashMap = applist;
                if (linkedHashMap.get(str3).isGame()) {
                    i++;
                    if (appId == null) {
                        appId = linkedHashMap.get(str3).getAppId();
                    }
                }
            }
            if (i >= 3) {
                BdpPool.postMain(300L, new Runnable() { // from class: com.tt.miniapp.entity.AppJumpListManager.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(appId);
                        if (bindLaunchInfo != null) {
                            bindLaunchInfo.forceRelease();
                        }
                    }
                });
            }
        }
        if (applist.size() >= 4) {
            final String needKillAppId2 = getNeedKillAppId();
            BdpPool.postMain(300L, new Runnable() { // from class: com.tt.miniapp.entity.AppJumpListManager.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(needKillAppId2);
                    if (bindLaunchInfo != null) {
                        bindLaunchInfo.forceRelease();
                    }
                }
            });
        }
        addAppToList(str, str2, z, false);
    }

    public static void addAppToList(String str, String str2, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            BdpLogger.e("AppJumpListManager", "addAppToList() called with: appId isEmpty");
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("AppJumpListManager", "addAppToList() called with: appId = [", str, "], preAppId = [", str2, "]");
        }
        AppRunningEntity appRunningEntity = new AppRunningEntity();
        appRunningEntity.setAppId(str);
        appRunningEntity.setPreAppId(str2);
        appRunningEntity.setGame(z);
        appRunningEntity.setSpecial(z2);
        applist.put(str, appRunningEntity);
        currentForegroundAppId = str;
    }

    public static void jumpToAppWithExtra(String str, String str2, boolean z, Bundle bundle) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("AppJumpListManager", "jumpToApp() called with: schema = [", str, "], preAppId = [", str2, "], extraBundle = [", bundle, "]");
        }
        String queryParameter = Uri.parse(str).getQueryParameter(Constants.APP_ID);
        if (Uri.parse(str).getBooleanQueryParameter("killCurrentProcess", false)) {
            needKillAppId = str2;
        }
        addToList(queryParameter, str2, z);
        if (z) {
            ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), str);
        } else {
            AppbrandSupport.inst().openAppbrand(str, bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0190 A[Catch: all -> 0x0202, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000e, B:7:0x003a, B:9:0x0040, B:11:0x0044, B:13:0x0050, B:15:0x0056, B:18:0x0063, B:20:0x0073, B:23:0x0084, B:26:0x0091, B:28:0x0097, B:30:0x009d, B:31:0x00b0, B:33:0x00bc, B:37:0x00ca, B:40:0x00d7, B:42:0x00fa, B:43:0x00fc, B:45:0x0105, B:47:0x010b, B:48:0x0116, B:51:0x013c, B:54:0x015a, B:55:0x015f, B:58:0x017c, B:60:0x0190, B:61:0x01b0, B:57:0x0168, B:53:0x0146, B:49:0x0137, B:64:0x01b9, B:66:0x01bd, B:68:0x01cc, B:70:0x01d2, B:72:0x01d6, B:73:0x01e3, B:74:0x01e7, B:76:0x01ee, B:77:0x01f9), top: B:83:0x0003, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b0 A[Catch: all -> 0x0202, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000e, B:7:0x003a, B:9:0x0040, B:11:0x0044, B:13:0x0050, B:15:0x0056, B:18:0x0063, B:20:0x0073, B:23:0x0084, B:26:0x0091, B:28:0x0097, B:30:0x009d, B:31:0x00b0, B:33:0x00bc, B:37:0x00ca, B:40:0x00d7, B:42:0x00fa, B:43:0x00fc, B:45:0x0105, B:47:0x010b, B:48:0x0116, B:51:0x013c, B:54:0x015a, B:55:0x015f, B:58:0x017c, B:60:0x0190, B:61:0x01b0, B:57:0x0168, B:53:0x0146, B:49:0x0137, B:64:0x01b9, B:66:0x01bd, B:68:0x01cc, B:70:0x01d2, B:72:0x01d6, B:73:0x01e3, B:74:0x01e7, B:76:0x01ee, B:77:0x01f9), top: B:83:0x0003, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean backToApp(final java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.entity.AppJumpListManager.backToApp(java.lang.String, java.lang.String, boolean, boolean):boolean");
    }

    public static synchronized void updateJumpList(String str, String str2, boolean z, boolean z2, boolean z3) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("AppJumpListManager", "updateJumpList() called with: appId:", str, "onForeground:", Boolean.valueOf(z), "isGame:", Boolean.valueOf(z2), "isSpecial:", Boolean.valueOf(z3));
        }
        LinkedHashMap<String, AppRunningEntity> linkedHashMap = applist;
        if (!linkedHashMap.containsKey(str)) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("AppJumpListManager", "!applist.containsKey(appId) appId:", str, "currentForegroundAppId:", currentForegroundAppId, "applist:", linkedHashMap);
            }
            String str3 = currentForegroundAppId;
            addToList(str, currentForegroundAppId, z2);
            if (!TextUtils.isEmpty(str3)) {
                BdpLogger.e("AppJumpListManager", "applist invalid", linkedHashMap);
                notifyUpdateSnapshot(str);
            }
        }
        AppRunningEntity appRunningEntity = linkedHashMap.get(str);
        if (appRunningEntity != null) {
            appRunningEntity.setUniqueId(str2);
        }
        if (z) {
            currentForegroundAppId = str;
        }
        for (String str4 : linkedHashMap.keySet()) {
            if (TextUtils.equals(str, str4)) {
                LinkedHashMap<String, AppRunningEntity> linkedHashMap2 = applist;
                if (linkedHashMap2.get(str4) != null) {
                    linkedHashMap2.get(str4).setSpecial(z3);
                }
            }
        }
    }

    public static void jumpToApp(String str, String str2, String str3, String str4, boolean z, String str5, String str6, int i, String str7) {
        SchemaInfo.Host host;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("AppJumpListManager", "jumpToApp() called with: appId = [", str, "], startPage = [", str2, "], query = [", str3, "], refererInfo = [", str4, "], isGame = [", Boolean.valueOf(z), "], versionType = [", str5, "], preAppId = [", str6, "]");
        }
        addToList(str, str6, z);
        String sdkInnerSceneByLaunchFrom = SettingsHelper.INSTANCE.getSdkInnerSceneByLaunchFrom(SettingsDAO.getSettingsJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()), "in_mp");
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(str);
        builder.versionType(SchemaInfo.VersionType.Companion.from(str5, SchemaInfo.VersionType.current));
        builder.scene(sdkInnerSceneByLaunchFrom);
        if (z) {
            host = SchemaInfo.Host.MICROGAME;
        } else {
            host = SchemaInfo.Host.MICROAPP;
        }
        builder.host(host);
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str4)) {
            try {
                jSONObject = new JSONObject(str4);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ent1.app19", "jutapp", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AppJumpListManager", e);
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("launch_from", "in_mp");
            jSONObject2.put("entrance_form", "in_mp");
            jSONObject2.put("enter_from_merge", "in_mp");
            jSONObject2.put("enter_position", "in_mp");
            jSONObject2.put("from_mp_id", jSONObject.opt("appId"));
            jSONObject2.put("from_mp_name", jSONObject.remove("appName"));
            jSONObject2.put("from_mp_path", jSONObject.remove(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH));
            builder.bdpLog(jSONObject2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.ent1.app19", "jutapp", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("AppJumpListManager", e2);
        }
        builder.refererInfo(jSONObject);
        if (z) {
            if (!TextUtils.isEmpty(str3)) {
                try {
                    builder.query(new JSONObject(Uri.decode(str3)));
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.tt.m.ent1.app19", "jutapp", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("AppJumpListManager", e3);
                }
            }
        } else if (!TextUtils.isEmpty(str2)) {
            builder.startPage(str2);
        }
        if (!TextUtils.isEmpty(str7)) {
            builder.customField("origin_entrance", str7);
        }
        String schema = builder.build().toSchema();
        BdpLogger.i("AppJumpListManager", "jumpToApp schema:", schema);
        ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), schema);
    }
}
