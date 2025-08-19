package com.ss.android.newmedia.redbadge;

import O.O;
import X.AbstractC440760H9z;
import X.C0H62;
import X.C0H63;
import X.C0H64;
import X.C0H66;
import X.C0H67;
import X.C0H68;
import X.C0H69;
import X.C0H6A;
import X.C0H6B;
import X.C0H6C;
import X.C0H6D;
import X.C0H6F;
import X.C0H6G;
import X.C0H6H;
import X.C0H6I;
import X.C0H6J;
import X.C0H6K;
import X.C0H6L;
import X.C0H6M;
import X.C0H6N;
import X.C0HA0;
import X.C0HA3;
import X.C0HA6;
import X.C0HAB;
import X.C0HBG;
import X.C0HBV;
import X.C0HTK;
import X.C0HZA;
import X.C440750H9y;
import X.C441030HBa;
import X.C441100HBh;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService;
import com.bytedance.android.service.manager.redbadge.IRedBadgeExternalService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.newmedia.redbadge.RedBadgerException;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RedBadgeServiceProvider implements IRedBadgeExternalService {
    public static final List<Class<? extends C0HA0>> BADGERS;
    public static volatile RedBadgeServiceProvider sInstance;
    public ComponentName mComponentName;
    public volatile C0HA0 mRedBadger;
    public final String TAG = "RedBadgeServiceProvider";
    public long MAX_RED_BADGE_SHOW_HISTORY_TIME = 86400000;
    public int mBadgeCountWhenAppLaunch = -2;

    @Override // com.bytedance.android.service.manager.redbadge.IRedBadgeService
    public boolean isSupportGetCurRedBadgeNumber() {
        if (!(this.mRedBadger instanceof AbstractC440760H9z)) {
            return false;
        }
        this.mRedBadger.getClass();
        return !(r0 instanceof C440750H9y);
    }

    static {
        LinkedList linkedList = new LinkedList();
        BADGERS = linkedList;
        linkedList.add(C0H6A.class);
        linkedList.add(C0H68.class);
        linkedList.add(C0H6B.class);
        linkedList.add(C0H63.class);
        linkedList.add(C0H62.class);
        linkedList.add(C0H6D.class);
        linkedList.add(C0H69.class);
        linkedList.add(C0H6M.class);
        linkedList.add(C0H6N.class);
        linkedList.add(C0H6L.class);
        linkedList.add(C0H6K.class);
        linkedList.add(C440750H9y.class);
        linkedList.add(C0H6I.class);
        linkedList.add(C0H6J.class);
        linkedList.add(C0H66.class);
        linkedList.add(C0H64.class);
        linkedList.add(C0H6C.class);
        linkedList.add(C0H6G.class);
        linkedList.add(C0H6H.class);
        linkedList.add(C0H6F.class);
    }

    @Override // com.bytedance.android.service.manager.redbadge.IRedBadgeExternalService
    public void startOnWorkerProcess(C0HA6 c0ha6) {
        C0HBV.LJ(c0ha6);
    }

    @Override // com.bytedance.android.service.manager.redbadge.IRedBadgeService
    public boolean removeCount(Context context) {
        return applyCount(context, 0);
    }

    public void removeCountOrThrow(Context context) throws RedBadgerException {
        applyCountOrThrow(context, 0);
    }

    @Override // com.bytedance.android.service.manager.redbadge.IRedBadgeExternalService
    public List<Long> getRedBadgeShowHistoryList(Context context) {
        return ToolUtils.LJJIZ(getRedBadgeShowHistoryStr(context));
    }

    @Override // com.bytedance.android.service.manager.redbadge.IRedBadgeExternalService
    public String getRedBadgeShowHistoryStr(Context context) {
        return C441030HBa.LIZ(context).LIZ.LJ("red_badge_show_history", "");
    }

    @Override // com.bytedance.android.service.manager.redbadge.IRedBadgeService
    public boolean isSupportReduceRedBadgeNumber(int i) {
        if (!(this.mRedBadger instanceof AbstractC440760H9z)) {
            return false;
        }
        this.mRedBadger.getClass();
        return true;
    }

    @Override // com.bytedance.android.service.manager.redbadge.IRedBadgeExternalService
    public int getBadgeNumberWhenAppLaunch(Context context) {
        try {
            int i = this.mBadgeCountWhenAppLaunch;
            if (i != -2) {
                return i;
            }
            return getCurRedBadgeNumber(context);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeServiceProvider", "getBadgeNumberWhenAppLaunch", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("RedBadgerManager", "Unable to getBadgeNumberWhenAppLaunch ", th);
            return -1;
        }
    }

    @Override // com.bytedance.android.service.manager.redbadge.IRedBadgeService
    public boolean isSupportAddRedBadgeNumber(int i) {
        if (!(this.mRedBadger instanceof AbstractC440760H9z)) {
            return false;
        }
        return ((AbstractC440760H9z) this.mRedBadger).LJ(i);
    }

    @Override // com.bytedance.android.service.manager.redbadge.IRedBadgeService
    public int getCurRedBadgeNumber(Context context) {
        IPushSdkMonitorService pushSdkMonitorService = PushServiceManager.get().getPushExternalService().getPushSdkMonitorService();
        if (this.mRedBadger == null && !initBadger(context)) {
            C0HZA.LJ("RedBadgeServiceProvider", "No default launcher available");
            pushSdkMonitorService.onBadgeOperateFailed(2, null, "No default launcher available");
            return -1;
        }
        if (!(this.mRedBadger instanceof AbstractC440760H9z)) {
            pushSdkMonitorService.onBadgeOperateFailed(2, null, "not support");
            return -1;
        }
        AbstractC440760H9z abstractC440760H9z = (AbstractC440760H9z) this.mRedBadger;
        abstractC440760H9z.getClass();
        if (!(!(abstractC440760H9z instanceof C440750H9y))) {
            return -1;
        }
        try {
            int iLIZLLL = abstractC440760H9z.LIZLLL(this.mComponentName, context);
            pushSdkMonitorService.onBadgeOperateSuccess(2, null);
            return iLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.redbadge.RedBadgeServiceProvider", "getCurRedBadgeNumber", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when getCurRedBadgeNumber:");
            sb.append(e.getLocalizedMessage());
            C0HZA.LJ("RedBadgeServiceProvider", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error when getCurRedBadgeNumber:");
            sb2.append(e.getLocalizedMessage());
            pushSdkMonitorService.onBadgeOperateFailed(2, null, StringBuilderCache.release(sb2));
            return -1;
        }
    }

    private boolean initBadger(Context context) {
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage;
        ActivityInfo activityInfo;
        C0HA0 c0ha0NewInstance;
        boolean z = false;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.redbadge.RedBadgeServiceProvider", "initBadger", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (context == null) {
            return false;
        }
        try {
            intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), context.getPackageName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeServiceProvider", "initBadger", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage == null) {
            C0HZA.LIZIZ("RedBadgerManager", O.C("Unable to find launch intent for package ", context.getPackageName()));
            return false;
        }
        this.mComponentName = intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.getComponent();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null && !TextUtils.isEmpty(activityInfo.name) && !resolveInfoResolveActivity.activityInfo.name.toLowerCase().contains("resolver")) {
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            Iterator<Class<? extends C0HA0>> it = BADGERS.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                try {
                    c0ha0NewInstance = it.next().newInstance();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.new3.redbadge.RedBadgeServiceProvider", "initBadger", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
                if (c0ha0NewInstance != null && c0ha0NewInstance.LIZ().contains(str)) {
                    this.mRedBadger = c0ha0NewInstance;
                    z = true;
                    break;
                }
            }
            if (this.mRedBadger == null) {
                String str2 = Build.MANUFACTURER;
                if (!str2.equalsIgnoreCase("OPPO") && !str2.equalsIgnoreCase("OnePlus")) {
                    if (str2.equalsIgnoreCase("VIVO")) {
                        this.mRedBadger = new AbstractC440760H9z() { // from class: X.0H9y
                            public static ContentProviderClient LJI(ContentResolver contentResolver, Uri uri) {
                                if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
                                    return contentResolver.acquireUnstableContentProviderClient(uri);
                                }
                                Object[] objArr = {uri};
                                if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
                                    return contentResolver.acquireUnstableContentProviderClient(uri);
                                }
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
                                extraInfo.setHashTokenValue(47070562);
                                extraInfo.psm = 0;
                                Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
                                return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
                            }

                            public static ContentProviderClient LJII(ContentResolver contentResolver, Uri uri) {
                                if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
                                    return contentResolver.acquireUnstableContentProviderClient(uri);
                                }
                                Object[] objArr = {uri};
                                if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
                                    return contentResolver.acquireUnstableContentProviderClient(uri);
                                }
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
                                extraInfo.setHashTokenValue(704183645);
                                extraInfo.psm = 0;
                                Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
                                return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
                            }

                            @Override // X.AbstractC440760H9z
                            public final int LIZLLL(ComponentName componentName, Context context2) {
                                return -1;
                            }

                            @Override // X.C0HA0
                            public final List<String> LIZ() {
                                return Arrays.asList("com.vivo.launcher", "com.bbk.launcher2");
                            }

                            @Override // X.AbstractC440760H9z
                            public final boolean LJ(int i) {
                                if (i <= 1) {
                                    return true;
                                }
                                C0HZA.LIZIZ("VivoHomeBadger", "vv brand only support add 1,but count > 1");
                                return false;
                            }

                            @Override // X.C0HA0
                            public final void LIZIZ(ComponentName componentName, int i, Context context2) throws RedBadgerException {
                                if (context2 != null && componentName != null) {
                                    if (i < 0) {
                                        i = 0;
                                    }
                                    try {
                                        Intent intent2 = new Intent("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");
                                        intent2.putExtra("packageName", context2.getPackageName());
                                        intent2.putExtra("className", componentName.getClassName());
                                        intent2.putExtra("notificationNum", i);
                                        if (Build.VERSION.SDK_INT >= 26) {
                                            intent2.addFlags(ViewCompat.MEASURED_STATE_TOO_SMALL);
                                        }
                                        context2.sendBroadcast(intent2);
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.new3.redbadge.im.VivoHomeBadger", "executeBadge", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                                        throw new RedBadgerException(th3.getMessage());
                                    }
                                }
                            }

                            @Override // X.AbstractC440760H9z
                            public final boolean LIZJ(ComponentName componentName, int i, Context context2) {
                                boolean z2 = false;
                                if (context2 != null && componentName != null) {
                                    if (i <= 0) {
                                        C0HZA.LIZIZ("VivoHomeBadger", "count must bigger than 0");
                                        return false;
                                    }
                                    if (i != 1) {
                                        C0HZA.LJIIIZ("VivoHomeBadger", "vv only support add 1");
                                    }
                                    Uri uri = Uri.parse("content://com.vivo.abe.provider.launcher.notification.num");
                                    Bundle bundle = new Bundle();
                                    bundle.putString("package", context2.getPackageName());
                                    bundle.putString("class", componentName.getClassName());
                                    int i2 = Build.VERSION.SDK_INT;
                                    ContentProviderClient contentProviderClientLJII = LJII(context2.getContentResolver(), uri);
                                    if (contentProviderClientLJII != null) {
                                        try {
                                            try {
                                                Bundle bundleCall = contentProviderClientLJII.call("add_badge", null, bundle);
                                                if (bundleCall != null) {
                                                    if (bundleCall.getInt("result") == 0) {
                                                        z2 = true;
                                                    }
                                                }
                                                if (i2 >= 24) {
                                                    contentProviderClientLJII.close();
                                                    return z2;
                                                }
                                                contentProviderClientLJII.release();
                                                return z2;
                                            } catch (RemoteException e2) {
                                                CatcherTrace.reportThrowable(e2, "c.s.a.new3.redbadge.im.VivoHomeBadger", "addRedBadgeNumber", "android/os/RemoteException", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                                if (Build.VERSION.SDK_INT >= 24) {
                                                    contentProviderClientLJII.close();
                                                } else {
                                                    contentProviderClientLJII.release();
                                                    return false;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            if (Build.VERSION.SDK_INT >= 24) {
                                                contentProviderClientLJII.close();
                                                throw th3;
                                            }
                                            contentProviderClientLJII.release();
                                            throw th3;
                                        }
                                    }
                                    return false;
                                }
                                C0HZA.LIZIZ("VivoHomeBadger", "args is null");
                                return false;
                            }

                            @Override // X.AbstractC440760H9z
                            public final boolean LJFF(ComponentName componentName, int i, Context context2) {
                                boolean z2 = false;
                                if (context2 != null && componentName != null) {
                                    if (i <= 0) {
                                        C0HZA.LIZIZ("VivoHomeBadger", "count must bigger than 0");
                                        return false;
                                    }
                                    Uri uri = Uri.parse("content://com.vivo.abe.provider.launcher.notification.num");
                                    Bundle bundle = new Bundle();
                                    bundle.putString("package", context2.getPackageName());
                                    bundle.putString("class", componentName.getClassName());
                                    bundle.putInt("badgenumber", i);
                                    int i2 = Build.VERSION.SDK_INT;
                                    ContentProviderClient contentProviderClientLJI = LJI(context2.getContentResolver(), uri);
                                    if (contentProviderClientLJI != null) {
                                        try {
                                            try {
                                                Bundle bundleCall = contentProviderClientLJI.call("reduce_badge", null, bundle);
                                                if (bundleCall != null) {
                                                    if (bundleCall.getInt("result") == 0) {
                                                        z2 = true;
                                                    }
                                                }
                                                if (i2 >= 24) {
                                                    contentProviderClientLJI.close();
                                                    return z2;
                                                }
                                                contentProviderClientLJI.release();
                                                return z2;
                                            } catch (RemoteException e2) {
                                                CatcherTrace.reportThrowable(e2, "c.s.a.new3.redbadge.im.VivoHomeBadger", "reduceRedBadgeNumber", "android/os/RemoteException", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                                if (Build.VERSION.SDK_INT >= 24) {
                                                    contentProviderClientLJI.close();
                                                } else {
                                                    contentProviderClientLJI.release();
                                                    return false;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            if (Build.VERSION.SDK_INT >= 24) {
                                                contentProviderClientLJI.close();
                                                throw th3;
                                            }
                                            contentProviderClientLJI.release();
                                            throw th3;
                                        }
                                    }
                                    return false;
                                }
                                C0HZA.LIZIZ("VivoHomeBadger", "args is null");
                                return false;
                            }
                        };
                        return true;
                    }
                    if (str2.equalsIgnoreCase("Xiaomi")) {
                        this.mRedBadger = new C0HA0() { // from class: X.0H6D
                            @Override // X.C0HA0
                            public final List<String> LIZ() {
                                return Arrays.asList("com.miui.miuilite", "com.miui.home", "com.miui.miuihome", "com.miui.miuihome2", "com.miui.mihome", "com.miui.mihome2", "com.i.miui.launcher");
                            }

                            /* JADX WARN: Removed duplicated region for block: B:34:0x00ed  */
                            @Override // X.C0HA0
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZIZ(android.content.ComponentName r24, int r25, android.content.Context r26) throws com.ss.android.newmedia.redbadge.RedBadgerException {
                                /*
                                    Method dump skipped, instructions count: 282
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0H6D.LIZIZ(android.content.ComponentName, int, android.content.Context):void");
                            }
                        };
                        return true;
                    }
                    if (str2.equalsIgnoreCase("ZUK")) {
                        this.mRedBadger = new C0HA0() { // from class: X.0H6J
                            public final Uri LIZ = Uri.parse("content://com.android.badge/badge");

                            @Override // X.C0HA0
                            public final List<String> LIZ() {
                                return Collections.singletonList("com.zui.launcher");
                            }

                            @Override // X.C0HA0
                            public final void LIZIZ(ComponentName componentName, int i, Context context2) throws RedBadgerException {
                                if (context2 != null && componentName != null) {
                                    if (i < 0) {
                                        i = 0;
                                    }
                                    try {
                                        Bundle bundle = new Bundle();
                                        bundle.putInt("app_badge_count", i);
                                        GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context2.getContentResolver(), this.LIZ, "setAppBadgeCount", null, bundle);
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.new3.redbadge.im.ZukHomeBadger", "executeBadge", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                                        throw new RedBadgerException(th3.getMessage());
                                    }
                                }
                            }
                        };
                        return true;
                    }
                    if (str2.equalsIgnoreCase("ZTE")) {
                        this.mRedBadger = new C0HA0() { // from class: X.0H6I
                            @Override // X.C0HA0
                            public final List<String> LIZ() {
                                return new ArrayList(0);
                            }

                            @Override // X.C0HA0
                            public final void LIZIZ(ComponentName componentName, int i, Context context2) throws RedBadgerException {
                                if (context2 != null && componentName != null) {
                                    if (i < 0) {
                                        i = 0;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("app_badge_count", i);
                                    bundle.putString("app_badge_component_name", componentName.flattenToString());
                                    try {
                                        GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context2.getContentResolver(), Uri.parse("content://com.android.launcher3.cornermark.unreadbadge"), "setAppUnreadCount", null, bundle);
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.new3.redbadge.im.ZTEHomeBadger", "executeBadge", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                                        throw new RedBadgerException(th3.getMessage());
                                    }
                                }
                            }
                        };
                        return true;
                    }
                    if (str2.equalsIgnoreCase("SONY")) {
                        this.mRedBadger = new C0HA0() { // from class: X.0H62
                            public final Uri LIZ = Uri.parse("content://com.sonymobile.home.resourceprovider/badge");
                            public C435690Gw0 LIZIZ;

                            @Override // X.C0HA0
                            public final List<String> LIZ() {
                                return Arrays.asList("com.sonyericsson.home", "com.sonymobile.home");
                            }

                            @Override // X.C0HA0
                            public final void LIZIZ(ComponentName componentName, int i, Context context2) throws RedBadgerException {
                                if (context2 != null && componentName != null) {
                                    if (i < 0) {
                                        i = 0;
                                    }
                                    try {
                                        if (context2.getPackageManager().resolveContentProvider("com.sonymobile.home.resourceprovider", 0) != null) {
                                            LIZLLL(componentName, i, context2);
                                        } else {
                                            LIZJ(componentName, i, context2);
                                        }
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.new3.redbadge.im.SonyHomeBadger", "executeBadge", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                                        throw new RedBadgerException(th3.getMessage());
                                    }
                                }
                            }

                            /* JADX WARN: Removed duplicated region for block: B:15:0x008a  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public static void LIZJ(android.content.ComponentName r12, int r13, android.content.Context r14) {
                                /*
                                    android.content.Intent r0 = new android.content.Intent
                                    java.lang.String r1 = "com.sonyericsson.home.action.UPDATE_BADGE"
                                    r0.<init>(r1)
                                    r3 = 101322(0x18bca, float:1.41982E-40)
                                    r8 = r12
                                    boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r8)
                                    r1 = 1
                                    r12 = 0
                                    if (r2 != 0) goto L8a
                                    java.lang.Object[] r9 = new java.lang.Object[r12]
                                    boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r8, r9)
                                    if (r2 != 0) goto L8a
                                    com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                    r4.<init>()
                                    com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
                                    java.lang.String r2 = "()Ljava/lang/String;"
                                    r11.<init>(r12, r2)
                                    r2 = -2098126412(0xffffffff82f121b4, float:-3.5431112E-37)
                                    r11.setHashTokenValue(r2)
                                    r11.psm = r1
                                    r5 = 101322(0x18bca, float:1.41982E-40)
                                    java.lang.String r6 = "android/content/ComponentName"
                                    java.lang.String r7 = "getPackageName"
                                    java.lang.String r10 = "java.lang.String"
                                    com.bytedance.helios.statichook.api.Result r3 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
                                    boolean r2 = r3.isIntercept()
                                    if (r2 == 0) goto L77
                                    java.lang.String r6 = "android/content/ComponentName"
                                    java.lang.String r7 = "getPackageName"
                                    java.lang.Object r10 = r3.getReturnValue()
                                    r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
                                    java.lang.Object r2 = r3.getReturnValue()
                                    java.lang.String r2 = (java.lang.String) r2
                                L53:
                                    java.lang.String r3 = "com.sonyericsson.home.intent.extra.badge.PACKAGE_NAME"
                                    r0.putExtra(r3, r2)
                                    java.lang.String r3 = "com.sonyericsson.home.intent.extra.badge.ACTIVITY_NAME"
                                    java.lang.String r2 = r8.getClassName()
                                    r0.putExtra(r3, r2)
                                    java.lang.String r3 = "com.sonyericsson.home.intent.extra.badge.MESSAGE"
                                    java.lang.String r2 = java.lang.String.valueOf(r13)
                                    r0.putExtra(r3, r2)
                                    if (r13 > 0) goto L6d
                                    r1 = 0
                                L6d:
                                    java.lang.String r2 = "com.sonyericsson.home.intent.extra.badge.SHOW_MESSAGE"
                                    r0.putExtra(r2, r1)
                                    r1 = r14
                                    r1.sendBroadcast(r0)
                                    return
                                L77:
                                    java.lang.String r2 = r8.getPackageName()
                                    java.lang.String r6 = "android/content/ComponentName"
                                    java.lang.String r7 = "getPackageName"
                                    r4 = r4
                                    r5 = r5
                                    r8 = r8
                                    r9 = r9
                                    r10 = r2
                                    r11 = r11
                                    r12 = r1
                                    r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
                                    goto L53
                                L8a:
                                    java.lang.String r2 = r8.getPackageName()
                                    goto L53
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0H62.LIZJ(android.content.ComponentName, int, android.content.Context):void");
                            }

                            /* JADX WARN: Removed duplicated region for block: B:17:0x00a3  */
                            /* JADX WARN: Type inference failed for: r2v5, types: [X.0Gw0] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZLLL(android.content.ComponentName r22, int r23, android.content.Context r24) {
                                /*
                                    r21 = this;
                                    if (r23 >= 0) goto L3
                                    return
                                L3:
                                    r0 = r21
                                    X.0Gw0 r1 = r0.LIZIZ
                                    if (r1 != 0) goto L18
                                    X.0Gw0 r2 = new X.0Gw0
                                    android.content.Context r1 = r24.getApplicationContext()
                                    android.content.ContentResolver r1 = r1.getContentResolver()
                                    r2.<init>(r1)
                                    r0.LIZIZ = r2
                                L18:
                                    r2 = 101322(0x18bca, float:1.41982E-40)
                                    r7 = r22
                                    boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7)
                                    r11 = 0
                                    if (r1 != 0) goto La3
                                    java.lang.Object[] r8 = new java.lang.Object[r11]
                                    boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7, r8)
                                    if (r1 != 0) goto La3
                                    com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                    r3.<init>()
                                    com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
                                    java.lang.String r1 = "()Ljava/lang/String;"
                                    r10.<init>(r11, r1)
                                    r1 = -2088690115(0xffffffff83811e3d, float:-7.588881E-37)
                                    r10.setHashTokenValue(r1)
                                    r1 = 1
                                    r10.psm = r1
                                    r4 = 101322(0x18bca, float:1.41982E-40)
                                    java.lang.String r5 = "android/content/ComponentName"
                                    java.lang.String r6 = "getPackageName"
                                    java.lang.String r9 = "java.lang.String"
                                    com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
                                    boolean r1 = r2.isIntercept()
                                    if (r1 == 0) goto L8b
                                    java.lang.String r5 = "android/content/ComponentName"
                                    java.lang.String r6 = "getPackageName"
                                    java.lang.Object r9 = r2.getReturnValue()
                                    r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
                                    java.lang.Object r1 = r2.getReturnValue()
                                    java.lang.String r1 = (java.lang.String) r1
                                L65:
                                    java.lang.String r5 = r7.getClassName()
                                    android.content.ContentValues r4 = new android.content.ContentValues
                                    r4.<init>()
                                    java.lang.String r3 = "badge_count"
                                    java.lang.Integer r2 = java.lang.Integer.valueOf(r23)
                                    r4.put(r3, r2)
                                    java.lang.String r2 = "package_name"
                                    r4.put(r2, r1)
                                    java.lang.String r1 = "activity_name"
                                    r4.put(r1, r5)
                                    X.0Gw0 r2 = r0.LIZIZ
                                    r1 = 0
                                    android.net.Uri r0 = r0.LIZ
                                    r2.startInsert(r11, r1, r0, r4)
                                    return
                                L8b:
                                    java.lang.String r1 = r7.getPackageName()
                                    java.lang.String r14 = "android/content/ComponentName"
                                    java.lang.String r15 = "getPackageName"
                                    r20 = 1
                                    r12 = r3
                                    r13 = r4
                                    r16 = r7
                                    r17 = r8
                                    r18 = r1
                                    r19 = r10
                                    r12.postInvoke(r13, r14, r15, r16, r17, r18, r19, r20)
                                    goto L65
                                La3:
                                    java.lang.String r1 = r7.getPackageName()
                                    goto L65
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0H62.LIZLLL(android.content.ComponentName, int, android.content.Context):void");
                            }
                        };
                        return true;
                    }
                    if (str2.equalsIgnoreCase("Samsung")) {
                        this.mRedBadger = new C0HA0() { // from class: X.0H66
                            public static final String[] LIZIZ = {"_id", "class"};
                            public final C0H67 LIZ = new C0H67();

                            public static String LIZJ(ComponentName componentName) {
                                if (HeliosOptimize.shouldSkip(101322, componentName)) {
                                    return componentName.getPackageName();
                                }
                                Object[] objArr = new Object[0];
                                if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
                                    return componentName.getPackageName();
                                }
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                                extraInfo.setHashTokenValue(-971169567);
                                extraInfo.psm = 1;
                                Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
                                if (resultPreInvoke.isIntercept()) {
                                    heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                    return (String) resultPreInvoke.getReturnValue();
                                }
                                String packageName = componentName.getPackageName();
                                heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
                                return packageName;
                            }

                            public static int LIZLLL(Cursor cursor) {
                                if (HeliosOptimize.shouldSkip(104503, cursor)) {
                                    return cursor.getColumnIndex("class");
                                }
                                Object[] objArr = {"class"};
                                if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                                    return cursor.getColumnIndex("class");
                                }
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                                extraInfo.setHashTokenValue(-971169567);
                                extraInfo.psm = 0;
                                Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                                if (resultPreInvoke.isIntercept()) {
                                    heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                    return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                                }
                                int columnIndex = cursor.getColumnIndex("class");
                                heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                                return columnIndex;
                            }

                            @Override // X.C0HA0
                            public final List<String> LIZ() {
                                return Arrays.asList("com.sec.android.app.launcher", "com.sec.android.app.twlauncher");
                            }

                            /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public static android.content.ContentValues LJ(android.content.ComponentName r11, int r12, boolean r13) {
                                /*
                                    android.content.ContentValues r0 = new android.content.ContentValues
                                    r0.<init>()
                                    if (r13 == 0) goto L63
                                    r3 = 101322(0x18bca, float:1.41982E-40)
                                    r7 = r11
                                    boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
                                    if (r1 != 0) goto L7a
                                    r2 = 0
                                    java.lang.Object[] r8 = new java.lang.Object[r2]
                                    boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
                                    if (r1 != 0) goto L7a
                                    com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                    r3.<init>()
                                    com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
                                    java.lang.String r1 = "()Ljava/lang/String;"
                                    r10.<init>(r2, r1)
                                    r1 = -2040702584(0xffffffff865d5988, float:-4.1631257E-35)
                                    r10.setHashTokenValue(r1)
                                    r1 = 1
                                    r10.psm = r1
                                    r4 = 101322(0x18bca, float:1.41982E-40)
                                    java.lang.String r5 = "android/content/ComponentName"
                                    java.lang.String r6 = "getPackageName"
                                    java.lang.String r9 = "java.lang.String"
                                    com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
                                    boolean r1 = r2.isIntercept()
                                    if (r1 == 0) goto L6d
                                    java.lang.String r5 = "android/content/ComponentName"
                                    java.lang.String r6 = "getPackageName"
                                    java.lang.Object r9 = r2.getReturnValue()
                                    r11 = 0
                                    r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
                                    java.lang.Object r9 = r2.getReturnValue()
                                    java.lang.String r9 = (java.lang.String) r9
                                L54:
                                    java.lang.String r1 = "package"
                                    r0.put(r1, r9)
                                    java.lang.String r2 = "class"
                                    java.lang.String r1 = r7.getClassName()
                                    r0.put(r2, r1)
                                L63:
                                    java.lang.String r2 = "badgecount"
                                    java.lang.Integer r1 = java.lang.Integer.valueOf(r12)
                                    r0.put(r2, r1)
                                    return r0
                                L6d:
                                    java.lang.String r9 = r7.getPackageName()
                                    java.lang.String r5 = "android/content/ComponentName"
                                    java.lang.String r6 = "getPackageName"
                                    r11 = 1
                                    r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
                                    goto L54
                                L7a:
                                    java.lang.String r9 = r7.getPackageName()
                                    goto L54
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0H66.LJ(android.content.ComponentName, int, boolean):android.content.ContentValues");
                            }

                            @Override // X.C0HA0
                            public final void LIZIZ(ComponentName componentName, int i, Context context2) throws RedBadgerException {
                                int i2 = i;
                                if (context2 != null && componentName != null) {
                                    if (i2 < 0) {
                                        i2 = 0;
                                    }
                                    if (this.LIZ != null && C0H6E.LIZ(context2, new Intent("android.intent.action.BADGE_COUNT_UPDATE"))) {
                                        this.LIZ.LIZIZ(componentName, i2, context2);
                                        return;
                                    }
                                    Uri uri = Uri.parse("content://com.sec.badge/apps?notify=true");
                                    ContentResolver contentResolver = context2.getContentResolver();
                                    Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
                                    try {
                                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, uri, LIZIZ, "package=?", new String[]{LIZJ(componentName)}, null);
                                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                                            return;
                                        }
                                        String className = componentName.getClassName();
                                        boolean z2 = false;
                                        while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                                            GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(contentResolver, uri, LJ(componentName, i2, false), "_id=?", new String[]{String.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(0))});
                                            if (className.equals(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LIZLLL(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query)))) {
                                                z2 = true;
                                            }
                                        }
                                        if (!z2) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, uri, LJ(componentName, i2, true));
                                        }
                                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                            return;
                                        }
                                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                    } catch (Throwable th3) {
                                        try {
                                            CatcherTrace.reportThrowable(th3, "c.s.a.new3.redbadge.im.SamsungHomeBadger", "executeBadge", "java/lang/Throwable", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                                            throw new RedBadgerException(th3.getMessage());
                                        } catch (Throwable th4) {
                                            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && !cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                            }
                                            throw th4;
                                        }
                                    }
                                }
                            }
                        };
                        return true;
                    }
                    if (str2.equalsIgnoreCase("HUAWEI")) {
                        this.mRedBadger = new AbstractC440760H9z() { // from class: X.0H6M
                            @Override // X.C0HA0
                            public final List<String> LIZ() {
                                return Arrays.asList("com.huawei.android.launcher");
                            }

                            @Override // X.AbstractC440760H9z
                            public final int LIZLLL(ComponentName componentName, Context context2) {
                                if (context2 != null && componentName != null) {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("package", context2.getPackageName());
                                    bundle.putString("class", componentName.getClassName());
                                    try {
                                        Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context2.getContentResolver(), Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "getbadgeNumber", null, bundle);
                                        if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call != null) {
                                            return bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getInt("badgenumber");
                                        }
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.new3.redbadge.im.HWHomeBadger", "getCurRedBadgeNumber", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                                    }
                                    return -1;
                                }
                                C0HZA.LIZIZ("HWHomeBadger", "args is null");
                                return -1;
                            }

                            @Override // X.C0HA0
                            public final void LIZIZ(ComponentName componentName, int i, Context context2) throws RedBadgerException {
                                if (context2 != null && componentName != null) {
                                    if (i < 0) {
                                        i = 0;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putString("package", context2.getPackageName());
                                    bundle.putString("class", componentName.getClassName());
                                    bundle.putInt("badgenumber", i);
                                    try {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("set badge number to ");
                                        sb.append(i);
                                        C0HZA.LIZIZ("HWHomeBadger", StringBuilderCache.release(sb));
                                        GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context2.getContentResolver(), Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", null, bundle);
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.new3.redbadge.im.HWHomeBadger", "executeBadge", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                                        throw new RedBadgerException(th3.getMessage());
                                    }
                                }
                            }
                        };
                        return true;
                    }
                    if (str2.equalsIgnoreCase("HONOR")) {
                        this.mRedBadger = new AbstractC440760H9z() { // from class: X.0H6N
                            @Override // X.C0HA0
                            public final List<String> LIZ() {
                                return Arrays.asList("com.hihonor.android.launcher");
                            }

                            @Override // X.AbstractC440760H9z
                            public final int LIZLLL(ComponentName componentName, Context context2) {
                                C0HZA.LIZIZ("HonorHomeBadger", "getCurRedBadgeNumber");
                                if (context2 != null && componentName != null) {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("package", context2.getPackageName());
                                    bundle.putString("class", componentName.getClassName());
                                    try {
                                        Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context2.getContentResolver(), Uri.parse("content://com.hihonor.android.launcher.settings/badge/"), "getbadgeNumber", null, bundle);
                                        if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call != null) {
                                            return bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getInt("badgenumber");
                                        }
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.new3.redbadge.im.HonorHomeBadger", "getCurRedBadgeNumber", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                                    }
                                    return -1;
                                }
                                C0HZA.LIZIZ("HonorHomeBadger", "args is null");
                                return -1;
                            }

                            @Override // X.C0HA0
                            public final void LIZIZ(ComponentName componentName, int i, Context context2) throws RedBadgerException {
                                if (context2 != null && componentName != null) {
                                    if (i < 0) {
                                        i = 0;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putString("package", context2.getPackageName());
                                    bundle.putString("class", componentName.getClassName());
                                    bundle.putInt("badgenumber", i);
                                    try {
                                        Uri uri = Uri.parse("content://com.hihonor.android.launcher.settings/badge/");
                                        if (TextUtils.isEmpty(context2.getContentResolver().getType(uri))) {
                                            uri = Uri.parse("content://com.huawei.android.launcher.settings/badge/");
                                        }
                                        GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context2.getContentResolver(), uri, "change_badge", null, bundle);
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.new3.redbadge.im.HonorHomeBadger", "executeBadge", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                                        throw new RedBadgerException(th3.getMessage());
                                    }
                                }
                            }
                        };
                        return true;
                    }
                    this.mRedBadger = new C0H67();
                    return true;
                }
                if (((PushOnlineSettings) C0HTK.LIZ(context, PushOnlineSettings.class)).LJJZZIII()) {
                    this.mRedBadger = new AbstractC440760H9z() { // from class: X.0H6L
                        public int LIZ = Integer.MIN_VALUE;

                        @Override // X.C0HA0
                        public final List<String> LIZ() {
                            String str3 = Build.MANUFACTURER;
                            if (C0HI4.LJFF() || (!TextUtils.isEmpty(str3) && str3.contains("realme"))) {
                                return Arrays.asList("com.oppo.launcher", "com.android.launcher");
                            }
                            return Collections.singletonList("com.oppo.launcher");
                        }

                        @Override // X.AbstractC440760H9z
                        public final int LIZLLL(ComponentName componentName, Context context2) {
                            if (context2 != null && componentName != null) {
                                Bundle bundle = new Bundle();
                                bundle.putString("app_badge_packageName", context2.getPackageName());
                                Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context2.getContentResolver(), Uri.parse("content://com.android.badge/badge"), "getAppBadgeCount", null, bundle);
                                if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call == null) {
                                    return -1;
                                }
                                return bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getInt("app_badge_count");
                            }
                            C0HZA.LIZIZ("OPPOHomeBader", "args is null");
                            return -1;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
                        @Override // X.C0HA0
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZIZ(android.content.ComponentName r13, int r14, android.content.Context r15) throws com.ss.android.newmedia.redbadge.RedBadgerException {
                            /*
                                r12 = this;
                                if (r15 == 0) goto Le6
                                r7 = r13
                                if (r7 == 0) goto Le6
                                int r1 = r12.LIZ
                                r0 = 99
                                if (r1 <= r0) goto Le
                                if (r14 <= r0) goto Le
                                return
                            Le:
                                r12.LIZ = r14
                                android.content.Intent r0 = new android.content.Intent
                                java.lang.String r1 = "com.oppo.unsettledevent"
                                r0.<init>(r1)
                                r3 = 101322(0x18bca, float:1.41982E-40)
                                boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
                                if (r1 != 0) goto L90
                                r2 = 0
                                java.lang.Object[] r8 = new java.lang.Object[r2]
                                boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
                                if (r1 != 0) goto L90
                                com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                r3.<init>()
                                com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
                                java.lang.String r1 = "()Ljava/lang/String;"
                                r10.<init>(r2, r1)
                                r1 = -1654237336(0xffffffff9d665768, float:-3.0485435E-21)
                                r10.setHashTokenValue(r1)
                                r1 = 1
                                r10.psm = r1
                                r4 = 101322(0x18bca, float:1.41982E-40)
                                java.lang.String r5 = "android/content/ComponentName"
                                java.lang.String r6 = "getPackageName"
                                java.lang.String r9 = "java.lang.String"
                                com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
                                boolean r1 = r2.isIntercept()
                                if (r1 == 0) goto L83
                                java.lang.String r5 = "android/content/ComponentName"
                                java.lang.String r6 = "getPackageName"
                                java.lang.Object r9 = r2.getReturnValue()
                                r11 = 0
                                r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
                                java.lang.Object r9 = r2.getReturnValue()
                                java.lang.String r9 = (java.lang.String) r9
                            L63:
                                java.lang.String r1 = "pakeageName"
                                r0.putExtra(r1, r9)
                                java.lang.String r1 = "number"
                                r0.putExtra(r1, r14)
                                java.lang.String r1 = "upgradeNumber"
                                r0.putExtra(r1, r14)
                                boolean r1 = X.C0H6E.LIZ(r15, r0)
                                java.lang.String r9 = "1"
                                java.lang.String r8 = "java/lang/Throwable"
                                java.lang.String r7 = "executeBadge"
                                java.lang.String r6 = "c.s.a.new3.redbadge.im.OPPOHomeBaderV2"
                                if (r1 == 0) goto Lab
                                goto L95
                            L83:
                                java.lang.String r9 = r7.getPackageName()
                                java.lang.String r5 = "android/content/ComponentName"
                                java.lang.String r6 = "getPackageName"
                                r11 = 1
                                r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
                                goto L63
                            L90:
                                java.lang.String r9 = r7.getPackageName()
                                goto L63
                            L95:
                                r15.sendBroadcast(r0)     // Catch: java.lang.Throwable -> L99
                                goto Laa
                            L99:
                                r0 = move-exception
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)
                                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                                com.ss.android.newmedia.redbadge.RedBadgerException r1 = new com.ss.android.newmedia.redbadge.RedBadgerException
                                java.lang.String r0 = r0.getMessage()
                                r1.<init>(r0)
                                throw r1
                            Laa:
                                return
                            Lab:
                                android.os.Bundle r5 = new android.os.Bundle     // Catch: java.lang.Throwable -> Lc7
                                r5.<init>()     // Catch: java.lang.Throwable -> Lc7
                                java.lang.String r1 = "app_badge_count"
                                r5.putInt(r1, r14)     // Catch: java.lang.Throwable -> Lc7
                                android.content.ContentResolver r4 = r15.getContentResolver()     // Catch: java.lang.Throwable -> Lc7
                                java.lang.String r1 = "content://com.android.badge/badge"
                                android.net.Uri r3 = android.net.Uri.parse(r1)     // Catch: java.lang.Throwable -> Lc7
                                java.lang.String r2 = "setAppBadgeCount"
                                r1 = 0
                                com.GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(r4, r3, r2, r1, r5)     // Catch: java.lang.Throwable -> Lc7
                                return
                            Lc7:
                                r1 = move-exception
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r8, r9)
                                com.ss.android.newmedia.redbadge.RedBadgerException r3 = new com.ss.android.newmedia.redbadge.RedBadgerException
                                java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r1 = "unable to resolve intent: "
                                r2.append(r1)
                                java.lang.String r0 = r0.toString()
                                r2.append(r0)
                                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                                r3.<init>(r0)
                                throw r3
                            Le6:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C0H6L.LIZIZ(android.content.ComponentName, int, android.content.Context):void");
                        }
                    };
                    return true;
                }
                this.mRedBadger = new C0HA0() { // from class: X.0H6K
                    public int LIZ = Integer.MIN_VALUE;

                    @Override // X.C0HA0
                    public final List<String> LIZ() {
                        if (C0HI4.LJFF()) {
                            return Arrays.asList("com.oppo.launcher", "com.android.launcher");
                        }
                        return Collections.singletonList("com.oppo.launcher");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
                    @Override // X.C0HA0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZIZ(android.content.ComponentName r13, int r14, android.content.Context r15) throws com.ss.android.newmedia.redbadge.RedBadgerException {
                        /*
                            r12 = this;
                            if (r15 == 0) goto Le6
                            r7 = r13
                            if (r7 == 0) goto Le6
                            int r1 = r12.LIZ
                            r0 = 99
                            if (r1 <= r0) goto Le
                            if (r14 <= r0) goto Le
                            return
                        Le:
                            r12.LIZ = r14
                            android.content.Intent r0 = new android.content.Intent
                            java.lang.String r1 = "com.oppo.unsettledevent"
                            r0.<init>(r1)
                            r3 = 101322(0x18bca, float:1.41982E-40)
                            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
                            if (r1 != 0) goto L90
                            r2 = 0
                            java.lang.Object[] r8 = new java.lang.Object[r2]
                            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
                            if (r1 != 0) goto L90
                            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
                            r3.<init>()
                            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
                            java.lang.String r1 = "()Ljava/lang/String;"
                            r10.<init>(r2, r1)
                            r1 = -770855284(0xffffffffd20dae8c, float:-1.521297E11)
                            r10.setHashTokenValue(r1)
                            r1 = 1
                            r10.psm = r1
                            r4 = 101322(0x18bca, float:1.41982E-40)
                            java.lang.String r5 = "android/content/ComponentName"
                            java.lang.String r6 = "getPackageName"
                            java.lang.String r9 = "java.lang.String"
                            com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
                            boolean r1 = r2.isIntercept()
                            if (r1 == 0) goto L83
                            java.lang.String r5 = "android/content/ComponentName"
                            java.lang.String r6 = "getPackageName"
                            java.lang.Object r9 = r2.getReturnValue()
                            r11 = 0
                            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
                            java.lang.Object r9 = r2.getReturnValue()
                            java.lang.String r9 = (java.lang.String) r9
                        L63:
                            java.lang.String r1 = "pakeageName"
                            r0.putExtra(r1, r9)
                            java.lang.String r1 = "number"
                            r0.putExtra(r1, r14)
                            java.lang.String r1 = "upgradeNumber"
                            r0.putExtra(r1, r14)
                            boolean r1 = X.C0H6E.LIZ(r15, r0)
                            java.lang.String r9 = "1"
                            java.lang.String r8 = "java/lang/Throwable"
                            java.lang.String r7 = "executeBadge"
                            java.lang.String r6 = "c.s.a.new3.redbadge.im.OPPOHomeBader"
                            if (r1 == 0) goto Lab
                            goto L95
                        L83:
                            java.lang.String r9 = r7.getPackageName()
                            java.lang.String r5 = "android/content/ComponentName"
                            java.lang.String r6 = "getPackageName"
                            r11 = 1
                            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
                            goto L63
                        L90:
                            java.lang.String r9 = r7.getPackageName()
                            goto L63
                        L95:
                            r15.sendBroadcast(r0)     // Catch: java.lang.Throwable -> L99
                            goto Laa
                        L99:
                            r0 = move-exception
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                            com.ss.android.newmedia.redbadge.RedBadgerException r1 = new com.ss.android.newmedia.redbadge.RedBadgerException
                            java.lang.String r0 = r0.getMessage()
                            r1.<init>(r0)
                            throw r1
                        Laa:
                            return
                        Lab:
                            android.os.Bundle r5 = new android.os.Bundle     // Catch: java.lang.Throwable -> Lc7
                            r5.<init>()     // Catch: java.lang.Throwable -> Lc7
                            java.lang.String r1 = "app_badge_count"
                            r5.putInt(r1, r14)     // Catch: java.lang.Throwable -> Lc7
                            android.content.ContentResolver r4 = r15.getContentResolver()     // Catch: java.lang.Throwable -> Lc7
                            java.lang.String r1 = "content://com.android.badge/badge"
                            android.net.Uri r3 = android.net.Uri.parse(r1)     // Catch: java.lang.Throwable -> Lc7
                            java.lang.String r2 = "setAppBadgeCount"
                            r1 = 0
                            com.GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(r4, r3, r2, r1, r5)     // Catch: java.lang.Throwable -> Lc7
                            return
                        Lc7:
                            r1 = move-exception
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r8, r9)
                            com.ss.android.newmedia.redbadge.RedBadgerException r3 = new com.ss.android.newmedia.redbadge.RedBadgerException
                            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r1 = "unable to resolve intent: "
                            r2.append(r1)
                            java.lang.String r0 = r0.toString()
                            r2.append(r0)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                            r3.<init>(r0)
                            throw r3
                        Le6:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0H6K.LIZIZ(android.content.ComponentName, int, android.content.Context):void");
                    }
                };
                return true;
            }
            return z;
        }
        return false;
    }

    @Override // com.bytedance.android.service.manager.redbadge.IRedBadgeExternalService
    public JSONObject getRedBadgeRequestBody(Context context, boolean z) {
        C0HAB.LIZ().LJIILL();
        return C0HBV.LJ(C0HA3.LIZ).LIZJ(context, z);
    }

    @Override // com.bytedance.android.service.manager.redbadge.IRedBadgeService
    public boolean applyCount(Context context, int i) {
        try {
            C0HZA.LIZIZ("RedBadgerManager", "applyCount " + i + " from " + Log.getStackTraceString(new Throwable()));
            applyCountOrThrow(context, i);
            return true;
        } catch (RedBadgerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.redbadge.RedBadgeServiceProvider", "applyCount", "com/ss/android/newmedia/redbadge/RedBadgerException", ProfileManager.VERSION);
            if (C0HZA.LIZ) {
                C0HZA.LIZJ("RedBadgerManager", "Unable to execute badge", e);
                return false;
            }
            return false;
        }
    }

    @Override // com.bytedance.android.service.manager.redbadge.IRedBadgeService
    public boolean addRedBadgeNumber(Context context, int i) {
        IPushSdkMonitorService pushSdkMonitorService = PushServiceManager.get().getPushExternalService().getPushSdkMonitorService();
        if (this.mRedBadger == null && !initBadger(context)) {
            pushSdkMonitorService.onBadgeOperateFailed(3, Integer.valueOf(i), "No default launcher available");
            return false;
        }
        if (!(this.mRedBadger instanceof AbstractC440760H9z)) {
            return false;
        }
        AbstractC440760H9z abstractC440760H9z = (AbstractC440760H9z) this.mRedBadger;
        if (!abstractC440760H9z.LJ(i)) {
            pushSdkMonitorService.onBadgeOperateFailed(3, Integer.valueOf(i), "not support");
            return false;
        }
        try {
            boolean zLIZJ = abstractC440760H9z.LIZJ(this.mComponentName, i, context);
            if (zLIZJ) {
                pushSdkMonitorService.onBadgeOperateSuccess(3, Integer.valueOf(i));
                return zLIZJ;
            }
            pushSdkMonitorService.onBadgeOperateFailed(3, Integer.valueOf(i), "return false");
            return zLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.redbadge.RedBadgeServiceProvider", "addRedBadgeNumber", "java/lang/Exception", ProfileManager.VERSION);
            Integer numValueOf = Integer.valueOf(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when addRedBadgeNumber:");
            sb.append(e.getLocalizedMessage());
            pushSdkMonitorService.onBadgeOperateFailed(3, numValueOf, StringBuilderCache.release(sb));
            return false;
        }
    }

    public void applyCountOrThrow(Context context, int i) throws RedBadgerException {
        IPushSdkMonitorService pushSdkMonitorService = PushServiceManager.get().getPushExternalService().getPushSdkMonitorService();
        if (this.mRedBadger == null && !initBadger(context)) {
            pushSdkMonitorService.onBadgeOperateFailed(1, Integer.valueOf(i), "No default launcher available");
            throw new RedBadgerException("No default launcher available");
        }
        try {
            if (!C0HBG.LIZLLL() && this.mBadgeCountWhenAppLaunch == -2) {
                this.mBadgeCountWhenAppLaunch = getBadgeNumberWhenAppLaunch(context);
            }
            this.mRedBadger.LIZIZ(this.mComponentName, i, context);
            pushSdkMonitorService.onBadgeOperateSuccess(1, Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.redbadge.RedBadgeServiceProvider", "applyCountOrThrow", "java/lang/Exception", ProfileManager.VERSION);
            pushSdkMonitorService.onBadgeOperateFailed(1, Integer.valueOf(i), e.getLocalizedMessage());
            throw new RedBadgerException("Unable to execute badge", e);
        }
    }

    @Override // com.bytedance.android.service.manager.redbadge.IRedBadgeService
    public boolean reduceRedBadgeNumber(Context context, int i) {
        IPushSdkMonitorService pushSdkMonitorService = PushServiceManager.get().getPushExternalService().getPushSdkMonitorService();
        if (this.mRedBadger == null && !initBadger(context)) {
            pushSdkMonitorService.onBadgeOperateFailed(4, Integer.valueOf(i), "No default launcher available");
            return false;
        }
        if (!(this.mRedBadger instanceof AbstractC440760H9z)) {
            return false;
        }
        AbstractC440760H9z abstractC440760H9z = (AbstractC440760H9z) this.mRedBadger;
        abstractC440760H9z.getClass();
        try {
            boolean zLJFF = abstractC440760H9z.LJFF(this.mComponentName, i, context);
            if (zLJFF) {
                pushSdkMonitorService.onBadgeOperateSuccess(4, Integer.valueOf(i));
                return zLJFF;
            }
            pushSdkMonitorService.onBadgeOperateFailed(4, Integer.valueOf(i), "return false");
            return zLJFF;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.redbadge.RedBadgeServiceProvider", "reduceRedBadgeNumber", "java/lang/Exception", ProfileManager.VERSION);
            Integer numValueOf = Integer.valueOf(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when reduceRedBadgeNumber:");
            sb.append(e.getLocalizedMessage());
            pushSdkMonitorService.onBadgeOperateFailed(4, numValueOf, StringBuilderCache.release(sb));
            return false;
        }
    }

    private void onRedBadgeShow(Context context, int i) {
        if (i > 0) {
            String strLJ = C441030HBa.LIZ(context).LIZ.LJ("red_badge_show_history", "");
            List<Long> arrayList = new ArrayList();
            if (!TextUtils.isEmpty(strLJ)) {
                arrayList = ToolUtils.LJJIZ(strLJ);
            }
            LinkedList linkedList = new LinkedList();
            for (Long l : arrayList) {
                if (ToolUtils.LJFF() - l.longValue() <= this.MAX_RED_BADGE_SHOW_HISTORY_TIME) {
                    linkedList.add(l);
                }
            }
            linkedList.add(Long.valueOf(ToolUtils.LJFF()));
            StringBuilder sb = new StringBuilder();
            if (!linkedList.isEmpty()) {
                int size = linkedList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    sb.append(linkedList.get(i2));
                    if (i2 < size - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
            String string = sb.toString();
            C441100HBh c441100HBhLIZ = C441030HBa.LIZ(context).LIZ.LIZ();
            c441100HBhLIZ.LIZIZ.put("red_badge_show_history", string);
            c441100HBhLIZ.LIZ();
        }
    }
}
