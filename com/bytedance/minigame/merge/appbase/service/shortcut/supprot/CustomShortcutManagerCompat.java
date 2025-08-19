package com.bytedance.minigame.merge.appbase.service.shortcut.supprot;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutEntity;
import com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutInfoCompat;
import com.bytedance.minigame.merge.appbase.service.shortcut.util.ShortcutPermissionUtil;
import com.bytedance.minigame.merge.appbase.util.RomUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class CustomShortcutManagerCompat {

    public interface PermissionResultCallback {
        void onDenied(int i);

        void onGranted();

        void onUncertain();
    }

    public static class ShortcutStatus {
        public boolean exist;
        public boolean needUpdate;
    }

    /* renamed from: com_bytedance_minigame_merge_appbase_service_shortcut_supprot_CustomShortcutManagerCompat_-1524839926_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m603x34c05e70(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1524839926);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static boolean isRequestPinShortcutSupported(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).isRequestPinShortcutSupported();
        }
        if (ContextCompat.checkSelfPermission(context, "com.android.launcher.permission.INSTALL_SHORTCUT") != 0) {
            return false;
        }
        return true;
    }

    public static String getShortcutIdentify(ShortcutEntity shortcutEntity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(shortcutEntity.getId());
        sb.append(shortcutEntity.getIcon());
        sb.append(shortcutEntity.getLabel());
        return CharacterUtils.md5Hex(StringBuilderCache.release(sb));
    }

    public static String getLauncherAuthority(Context context) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        PackageManager packageManager = context.getPackageManager();
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        if (resolveInfoResolveActivity == null) {
            AppBrandLogger.i("CustomShortcutManagerCompat", "resolveInfo not found");
            return "";
        }
        ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
        List<ProviderInfo> listQueryContentProviders = packageManager.queryContentProviders(activityInfo.packageName, activityInfo.applicationInfo.uid, 8);
        if (listQueryContentProviders == null) {
            AppBrandLogger.i("CustomShortcutManagerCompat", "providerInfoList not found");
            return "";
        }
        for (ProviderInfo providerInfo : listQueryContentProviders) {
            if (!TextUtils.isEmpty(providerInfo.readPermission) && Pattern.matches(".*launcher.*READ_SETTINGS", providerInfo.readPermission)) {
                return providerInfo.authority;
            }
        }
        return "";
    }

    public static ShortcutStatus getShortcutState(Context context, ShortcutEntity shortcutEntity) {
        ShortcutStatus shortcutStatus = new ShortcutStatus();
        if (context != null && shortcutEntity != null) {
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                AppBrandLogger.e("CustomShortcutManagerCompat", "should not query in main thread");
            }
            if (Build.VERSION.SDK_INT > 25) {
                return getShortcutStatusOver25(context, shortcutEntity);
            }
            queryLauncher(context, shortcutEntity, shortcutStatus);
            return shortcutStatus;
        }
        AppBrandLogger.e("CustomShortcutManagerCompat", "query params error");
        return shortcutStatus;
    }

    public static CustomShortcutInfoCompat buildShortcutInfo(Context context, ShortcutEntity shortcutEntity) {
        Intent intent = new Intent();
        String shortcutIdentify = getShortcutIdentify(shortcutEntity);
        intent.putExtra("key_shortcut_id", shortcutIdentify);
        intent.setData(Uri.parse(shortcutEntity.getLaunchScheme()));
        intent.setAction("android.intent.action.VIEW");
        try {
            intent.setClass(context, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(shortcutEntity.getLaunchClassName()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.sup3.cus28", "busho8i", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("CustomShortcutManagerCompat", "shortcut launch class not found:", e);
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("key_shortcut_id", shortcutIdentify);
        CustomShortcutInfoCompat.Builder builder = new CustomShortcutInfoCompat.Builder(context, shortcutEntity.getId());
        builder.setIcon(CustomIconCompat.createWithUrl(shortcutEntity.getIcon()));
        builder.setShortLabel(shortcutEntity.getLabel());
        builder.setExtra(persistableBundle);
        builder.setIntent(intent);
        return builder.build();
    }

    public static ShortcutStatus getShortcutStatusOver25(Context context, ShortcutEntity shortcutEntity) {
        ShortcutStatus shortcutStatus = new ShortcutStatus();
        ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
        if (shortcutManager == null) {
            return shortcutStatus;
        }
        Iterator<ShortcutInfo> it = shortcutManager.getPinnedShortcuts().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ShortcutInfo next = it.next();
            if (TextUtils.equals(next.getId(), shortcutEntity.getId())) {
                shortcutStatus.exist = true;
                PersistableBundle extras = next.getExtras();
                if (extras != null) {
                    if (!TextUtils.equals(getShortcutIdentify(shortcutEntity), extras.getString("key_shortcut_id"))) {
                        shortcutStatus.needUpdate = true;
                    }
                }
            }
        }
        return shortcutStatus;
    }

    public static void checkRomPermission(Context context, RomUtil.RomEntity romEntity, PermissionResultCallback permissionResultCallback) {
        int iIsRomPermissionGranted = ShortcutPermissionUtil.isRomPermissionGranted(context, romEntity);
        if (iIsRomPermissionGranted != 0) {
            if (iIsRomPermissionGranted != 1) {
                if (permissionResultCallback != null) {
                    permissionResultCallback.onUncertain();
                    return;
                }
                return;
            } else {
                if (permissionResultCallback == null) {
                    return;
                }
                permissionResultCallback.onGranted();
                return;
            }
        }
        if (permissionResultCallback == null) {
            return;
        }
        permissionResultCallback.onDenied(1);
    }

    public static void checkShortcutPermission(Activity activity, RomUtil.RomEntity romEntity, PermissionResultCallback permissionResultCallback) {
        if (((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().hasPermission(activity, "com.android.launcher.permission.INSTALL_SHORTCUT")) {
            checkRomPermission(activity, romEntity, permissionResultCallback);
        } else {
            requestShortcutPermission(activity, romEntity, permissionResultCallback);
        }
    }

    public static void deleteShortcut(Context context, String str, String str2) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setComponent(new ComponentName(context.getPackageName(), str2));
        Intent intent2 = new Intent("com.android.launcher.action.UNINSTALL_SHORTCUT");
        intent2.putExtra("android.intent.extra.shortcut.NAME", str);
        intent2.putExtra("android.intent.extra.shortcut.INTENT", intent);
        intent2.putExtra("duplicate", true);
        context.sendBroadcast(intent2);
    }

    public static boolean requestPinShortcut(Context context, CustomShortcutInfoCompat customShortcutInfoCompat, final IntentSender intentSender) {
        if (Build.VERSION.SDK_INT >= 26) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).requestPinShortcut(customShortcutInfoCompat.toShortcutInfo(), intentSender);
        }
        if (!isRequestPinShortcutSupported(context)) {
            return false;
        }
        Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
        customShortcutInfoCompat.addToIntent(intent);
        if (intentSender == null) {
            context.sendBroadcast(intent);
            return true;
        }
        context.sendOrderedBroadcast(intent, null, new BroadcastReceiver() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat.1
            public AsyncContext _async_context;

            public void com_bytedance_minigame_merge_appbase_service_shortcut_supprot_CustomShortcutManagerCompat$1_fork_by_transmit_onReceive(Context context2, Intent intent2) throws IntentSender.SendIntentException {
                com_bytedance_minigame_merge_appbase_service_shortcut_supprot_CustomShortcutManagerCompat$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context2, intent2);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_bytedance_minigame_merge_appbase_service_shortcut_supprot_CustomShortcutManagerCompat$1_fork_by_transmit_onReceive(context2, intent2);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_bytedance_minigame_merge_appbase_service_shortcut_supprot_CustomShortcutManagerCompat$1__onReceive$___twin___(Context context2, Intent intent2) throws IntentSender.SendIntentException {
                try {
                    intentSender.sendIntent(context2, 0, null, null, null);
                } catch (IntentSender.SendIntentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.sup3.CustomShortcutManagerCompat$1", "com_bytedance_minigame_merge_appbase_service_shortcut_supprot_CustomShortcutManagerCompat$1__onReceive$___twin___", "android/content/IntentSender$SendIntentException", ProfileManager.VERSION);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_supprot_CustomShortcutManagerCompat$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context2, Intent intent2) throws IntentSender.SendIntentException {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent2);
                LocationManagerLancet.dealWithLocationEnableChanged(intent2);
                com_bytedance_minigame_merge_appbase_service_shortcut_supprot_CustomShortcutManagerCompat$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context2, intent2);
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_supprot_CustomShortcutManagerCompat$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context2, Intent intent2) throws IntentSender.SendIntentException {
                if (!AppMonitor.INSTANCE.isAppBackground() && intent2 != null && !JatoBoostLancet.ignoreActionList.contains(intent2.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                anonymousClass1.com_bytedance_minigame_merge_appbase_service_shortcut_supprot_CustomShortcutManagerCompat$1__onReceive$___twin___(context2, intent2);
            }
        }, null, -1, null, null);
        return true;
    }

    public static void requestShortcutPermission(final Activity activity, final RomUtil.RomEntity romEntity, final PermissionResultCallback permissionResultCallback) {
        IPrivacyPermission permissionDelegate = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate();
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.android.launcher.permission.INSTALL_SHORTCUT");
        permissionDelegate.requestPermissions(activity, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.sho.game"), (String[]) arrayList.toArray(new String[0]), new AbsPermitListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat.3
            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public void onGranted() {
                CustomShortcutManagerCompat.checkRomPermission(activity, romEntity, permissionResultCallback);
            }

            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public void onDenied(List<PermitResult> list) {
                PermissionResultCallback permissionResultCallback2 = permissionResultCallback;
                if (permissionResultCallback2 != null) {
                    permissionResultCallback2.onDenied(0);
                }
            }
        });
    }

    public static boolean updateShortcut(final Context context, final CustomShortcutInfoCompat customShortcutInfoCompat, String str) {
        if (Build.VERSION.SDK_INT >= 25) {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
            if (shortcutManager == null) {
                return false;
            }
            return shortcutManager.updateShortcuts(Collections.singletonList(customShortcutInfoCompat.toShortcutInfo()));
        }
        deleteShortcut(context, customShortcutInfoCompat.getShortLabel().toString(), str);
        BdpPool.postMain(500L, new Runnable() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                CustomShortcutManagerCompat.requestPinShortcut(context, customShortcutInfoCompat, null);
            }
        });
        return false;
    }

    public static void queryLauncher(Context context, ShortcutEntity shortcutEntity, ShortcutStatus shortcutStatus) {
        String launcherAuthority = getLauncherAuthority(context);
        if (TextUtils.isEmpty(launcherAuthority)) {
            AppBrandLogger.e("CustomShortcutManagerCompat", "launcherAuthority not found");
            launcherAuthority = "com.android.launcher3.settings";
        }
        StringBuffer stringBuffer = new StringBuffer("content://");
        stringBuffer.append(launcherAuthority);
        stringBuffer.append("/favorites?notify=true");
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            try {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse(stringBuffer.toString()), null, "title=? ", new String[]{shortcutEntity.getLabel()}, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.sup3.cus28", "qlau2", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("CustomShortcutManagerCompat", e);
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null || cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                    return;
                }
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    shortcutStatus.exist = true;
                    Intent uri = Intent.parseUri(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(m603x34c05e70(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "intent")), 0);
                    if (!TextUtils.equals(uri.getStringExtra("key_shortcut_id"), getShortcutIdentify(shortcutEntity))) {
                        shortcutStatus.needUpdate = true;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get shortcut intent");
                    sb.append(uri);
                    AppBrandLogger.e("CustomShortcutManagerCompat", StringBuilderCache.release(sb));
                    if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    }
                }
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                    return;
                }
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
        } catch (Throwable th) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && !cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            throw th;
        }
    }
}
