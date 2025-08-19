package com.ss.android.ugc.aweme.keva;

import X.ActivityC489520J1n;
import X.C0WO2;
import X.C14YV;
import X.C1E8W;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.keva.adapter.KevaSpFastAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.nativegame.UnityDelegateActivity;
import com.bytedance.pangle.g;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.sp.SharedPreferencesManager;
import com.ss.android.ugc.aweme.sp.SpContext;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class KevaSpAopHook {
    public static int sBatch;
    public static boolean sIsOpen;
    public static boolean sNeedBakSp;
    public static File sSpDir;
    public static HashSet<String> sIgnoredSet = new HashSet<>();
    public static HashSet<String> sIgnoredPrefixSet = new HashSet<>();
    public static final String[] IGNORE_PREFIX_SET = {"im_sdk_sp_backup_imsdk_"};
    public static HashSet<String> sMultiProcessSet = new HashSet<>();
    public static final String[] MULTI_PROCESS_LIST = {"Agoo_AppStore", "ACCS_SDK", "mipush_extra", "mipush", "umeng_general_config", "is_allow_oppo_push", "push_multi_process_config", "traffic_monitor_info", "applog_stats", "umeng_general_config", "wschannel_multi_process_config", "device-register-oaid", "device-register-oaid-xiaomi", "device_register_oaid_refine", "device_register_migrate_detector", "com.ss.android.deviceregister.utils.Cdid", "rec_user", "ab_test_mock_config", "ACCS_COOKIE", "ACCS_LOAD_SO", "ACCS_SDK_CHANNEL", "anr_monitor_table", "app_setting", "aweme-abtest-hooker", "gaid_sp_name", "google_ads_flags", "image_opt_table", "KEY_NEED_UPLOAD_LAUNCHLOG", "mipush_account", "mipush_app_info", "plugin_meta_data", "pref_registered_pkg_names", "push_setting", "ss_app_config", "ss_location", "test_setting", "update_params", "use_https", "XMPushServiceConfig", "MiniAppCookiePersistence", "tma_jssdk_info", "mini_app_storage", "appbrand_file", "share_setting_preference", "mipush_oc", "push_switch", SyncSampleEntry.TYPE, "httpdns_config_cache", "sp_client_report_status", "effect_setting", "d_permit", "pushservice_umeng_common_config", "umeng_message_state", "Alvin2", "ContextData", "pushConfig", "MainTabPreferences", "sp_download_info", "TTWebView_Json_Config_Manager", "TeenageModeSetting", "extra_group", "WebViewBytedancePrefs", "aweme_user"};
    public static List<String> sClassBlackList = Arrays.asList("com.bytedance.pangle.e", "com.unity3d.player.UCPlayerBaseActivity", "com.ss.android.ugc.aweme.sp.SpContext");
    public static HashMap<String, Boolean> sSpExistHashMap = new HashMap<>();

    public static Class[] getBlackList() {
        return new Class[]{UnityDelegateActivity.class, g.class, C0WO2.class, ActivityC489520J1n.class, C1E8W.class, SpContext.class};
    }

    public static C14YV watcher() {
        return new C14YV() { // from class: X.0IE1
            @Override // X.C14YV
            public final void change(IESSettingsProxy iESSettingsProxy) {
                KevaSpAopHook.lambda$watcher$0(iESSettingsProxy);
            }
        };
    }

    public static String[] getIgnoredList() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppContextManager.INSTANCE.getApplicationContext().getPackageName());
        sb.append("_preferences");
        return new String[]{"keva_opt", "default_config", "awesome_splash", "splash_ad_sp", "sp_symphony", "ttnetCookieStore", "key_language_sp_key", "applog_stats", "aweme-app", "av_settings", "av_settings.xml", "ab_test_config", "com.ss.spipe_setting", "SP_EXPERIMENT_CACHE", "SP_CLIENT_EXPOSURE_CACHE", "SP_EXPERIMENT_EXPOSURE_CACHE", "CLIENT_EXPERIMENT_CACHE_TAG", StringBuilderCache.release(sb), "rhea.sp", "ttlive_tabs_cache", "ttlive_sdk_shared_pref_cache", "ttlive_sdk_shared_pref_cache_v2_for_mini_process", "ttlive_sdk_shared_pref_cache_v2_flags", "live_sdk_core", "WebViewChromiumPrefs", "miui_app_widget_process_storage", "oscar_sp_file", "sp_app_attach_cost_opt"};
    }

    public static boolean isForcePorted(String str) {
        if ((str.length() & 7) <= sBatch) {
            return true;
        }
        return false;
    }

    public static boolean isLiveSettingSp(String str) {
        if (TextUtils.equals(str, "ttlive_sdk_shared_pref_cache") && AppContextManager.INSTANCE.isDouyinLite()) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void lambda$watcher$0(IESSettingsProxy iESSettingsProxy) {
        boolean z = false;
        SharedPreferences.Editor editorEdit = AppContextManager.INSTANCE.getApplicationContext().getSharedPreferences("keva_switch_repo", 0).edit();
        if (iESSettingsProxy.getKevaSwitch().intValue() == 1) {
            z = true;
        }
        editorEdit.putBoolean("keva_switch", z).putStringSet("keva_blacklist", new HashSet(iESSettingsProxy.getKevaBlacklist())).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008a A[Catch: all -> 0x008e, TRY_ENTER, TryCatch #10 {all -> 0x008e, blocks: (B:38:0x008a, B:22:0x0064), top: B:69:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void setBatch(android.content.Context r11) throws java.lang.Throwable {
        /*
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "1"
            java.lang.String r4 = "sebat"
            java.lang.String r3 = "c.s.a.u.aw.kev.kev1"
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r11)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L16
            r1.mkdirs()
        L16:
            java.io.File r8 = new java.io.File
            java.lang.String r0 = "keva_port_batch_master"
            r8.<init>(r1, r0)
            r10 = 0
            boolean r0 = r8.exists()     // Catch: java.io.IOException -> L71 java.lang.Throwable -> Lac
            if (r0 == 0) goto L2f
            java.io.DataInputStream r7 = new java.io.DataInputStream     // Catch: java.io.IOException -> L71 java.lang.Throwable -> Lac
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.io.IOException -> L71 java.lang.Throwable -> Lac
            r0.<init>(r8)     // Catch: java.io.IOException -> L71 java.lang.Throwable -> Lac
            r7.<init>(r0)     // Catch: java.io.IOException -> L71 java.lang.Throwable -> Lac
            goto L32
        L2f:
            r9 = 0
            r7 = r10
            goto L3c
        L32:
            int r0 = r7.readInt()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6b
            r9 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r9 >> 2
            com.ss.android.ugc.aweme.keva.KevaSpAopHook.sBatch = r0     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6b
        L3c:
            int r1 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.sBatch     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6b
            r0 = 8
            if (r1 >= r0) goto L58
            boolean r0 = com.ss.android.common.util.ToolUtils.isMainProcess(r11)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6b
            if (r0 == 0) goto L58
            java.io.DataOutputStream r2 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6b
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6b
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6b
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6b
            int r0 = r9 + 1
            r2.writeInt(r0)     // Catch: java.io.IOException -> L6e java.lang.Throwable -> L95
            r10 = r2
        L58:
            if (r7 == 0) goto L62
            r7.close()     // Catch: java.lang.Throwable -> L5e
            goto L62
        L5e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
        L62:
            if (r10 == 0) goto L92
            r10.close()     // Catch: java.lang.Throwable -> L8e
            return
        L68:
            r1 = move-exception
            r2 = r10
            goto L96
        L6b:
            r1 = move-exception
            r2 = r10
            goto L6f
        L6e:
            r1 = move-exception
        L6f:
            r10 = r7
            goto L73
        L71:
            r1 = move-exception
            r2 = r10
        L73:
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)     // Catch: java.lang.Throwable -> L93
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r8)     // Catch: java.lang.Throwable -> L93
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L93
            if (r10 == 0) goto L88
            r10.close()     // Catch: java.lang.Throwable -> L84
            goto L88
        L84:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
        L88:
            if (r2 == 0) goto L92
            r2.close()     // Catch: java.lang.Throwable -> L8e
            return
        L8e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
        L92:
            return
        L93:
            r1 = move-exception
            goto L97
        L95:
            r1 = move-exception
        L96:
            r10 = r7
        L97:
            if (r10 == 0) goto La1
            r10.close()     // Catch: java.lang.Throwable -> L9d
            goto La1
        L9d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
        La1:
            if (r2 == 0) goto Lad
            r2.close()     // Catch: java.lang.Throwable -> La7
            throw r1
        La7:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            throw r1
        Lac:
            r1 = move-exception
        Lad:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.KevaSpAopHook.setBatch(android.content.Context):void");
    }

    public static SharedPreferences getSharedPreferencesImpl(Context context, String str) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = SharedPreferencesManager.getInstance().getSharedPreferences(context, str)) == null) {
            return null;
        }
        return sharedPreferences;
    }

    public static boolean isForceUseSp(Context context, String str) {
        if (!sIsOpen || sClassBlackList.contains(context.getClass().getName()) || sIgnoredSet.contains(str)) {
            return true;
        }
        Iterator<String> it = sIgnoredPrefixSet.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (str != null && str.startsWith(next)) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkSpExist(Context context, String str) {
        synchronized (sSpExistHashMap) {
            Boolean bool = sSpExistHashMap.get(str);
            if (bool != null) {
                return bool.booleanValue();
            }
            if (sSpDir == null) {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
                if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.mkdir();
                }
                sSpDir = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getParent(), "shared_prefs");
            }
            File file = sSpDir;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(".xml");
            boolean zExists = new File(file, StringBuilderCache.release(sb)).exists();
            sSpExistHashMap.put(str, Boolean.valueOf(zExists));
            return zExists;
        }
    }

    public static void init(Context context, boolean z) throws Throwable {
        SharedPreferences sharedPreferences = context.getSharedPreferences("keva_switch_repo", 0);
        sIsOpen = sharedPreferences.getBoolean("keva_switch", true);
        sIgnoredSet.addAll(Arrays.asList(getIgnoredList()));
        sIgnoredSet.addAll(sharedPreferences.getStringSet("keva_blacklist", Collections.emptySet()));
        sIgnoredPrefixSet.addAll(Arrays.asList(IGNORE_PREFIX_SET));
        sMultiProcessSet.addAll(Arrays.asList(MULTI_PROCESS_LIST));
        if (!sIsOpen) {
            setBatch(context);
        }
        sNeedBakSp = z;
    }

    public static SharedPreferences getSharedPreferences(Context context, String str, int i) {
        if (context != null) {
            if (isForceUseSp(context, str)) {
                return getFromOrigin(context, str, i);
            }
            if (!isForcePorted(str) && !Keva.isRepoPorted(str) && checkSpExist(context, str)) {
                return getFromOrigin(context, str, i);
            }
            if (sMultiProcessSet.contains(str)) {
                i = 4;
            }
            return KevaSpFastAdapter.getSharedPreferences(context, str, i, sNeedBakSp);
        }
        throw new NullPointerException("Shouldn't pass null context into here, please check caller!");
    }

    public static SharedPreferences getFromOrigin(Context context, String str, int i) {
        if (!TextUtils.equals("sp_app_attach_cost_opt", str) && !TextUtils.equals("plugin_meta_data", str) && !TextUtils.equals("bmd_monitor", str) && !TextUtils.equals("multidex.version", str) && !TextUtils.equals("keva_opt", str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AppContextManager.INSTANCE.getApplicationContext().getPackageName());
            sb.append("_preferences");
            if (!TextUtils.equals(StringBuilderCache.release(sb), str) && !isLiveSettingSp(str)) {
                SharedPreferences sharedPreferencesImpl = getSharedPreferencesImpl(context, str);
                if (sharedPreferencesImpl != null) {
                    return sharedPreferencesImpl;
                }
                return context.getSharedPreferences(str, i);
            }
        }
        return context.getSharedPreferences(str, i);
    }
}
