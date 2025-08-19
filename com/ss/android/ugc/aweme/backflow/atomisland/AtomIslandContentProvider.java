package com.ss.android.ugc.aweme.backflow.atomisland;

import X.C0HI4;
import X.C441120HBj;
import X.C447300HZd;
import X.C462790Hyc;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.CrossProcessCursorWrapper;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.alliance.SmpProcessInitCallback;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AtomIslandContentProvider extends ContentProvider {
    public static final Uri CACHE_AWEME_URI;
    public static final Uri CHECK_CONTENT_URI;
    public static final Uri CLIPBOARD_CONTENT_URI;
    public static final Uri DRAG_CONTENT_URI;
    public long createTime;
    public static final C462790Hyc Companion = new Object() { // from class: X.0Hyc
    };
    public static String AUTHORITY = "com.ss.android.ugc.aweme.atomisland.provider";

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    private final boolean isVIVODevice() throws Throwable {
        boolean zIsVivoRom = RomUtils.isVivoRom();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isVIVODevice:");
        sb.append(zIsVivoRom);
        ALog.i("atom_island", StringBuilderCache.release(sb));
        return zIsVivoRom;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.createTime = SystemClock.elapsedRealtime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate time: ");
        sb.append(this.createTime);
        ALog.i("atom_island", StringBuilderCache.release(sb));
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Hyc] */
    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content://");
        sb.append(AUTHORITY);
        sb.append("/clipboard");
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        CLIPBOARD_CONTENT_URI = uri;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("content://");
        sb2.append(AUTHORITY);
        sb2.append("/drag");
        Uri uri2 = Uri.parse(StringBuilderCache.release(sb2));
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
        DRAG_CONTENT_URI = uri2;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("content://");
        sb3.append(AUTHORITY);
        sb3.append("/check");
        Uri uri3 = Uri.parse(StringBuilderCache.release(sb3));
        Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
        CHECK_CONTENT_URI = uri3;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("content://");
        sb4.append(AUTHORITY);
        sb4.append("/cache_aweme");
        Uri uri4 = Uri.parse(StringBuilderCache.release(sb4));
        Intrinsics.checkNotNullExpressionValue(uri4, "parse(...)");
        CACHE_AWEME_URI = uri4;
    }

    public final Map<String, String> getHttpCommonParams() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String packageName;
        HashMap map = new HashMap();
        C441120HBj.LIZIZ().LIZJ(map);
        HashMap map2 = new HashMap();
        map2.put("push_sdk_version", "30917");
        map2.put("push_sdk_version_name", "3.9.17-rc.0-bugfix");
        String str = (String) map.get("install_id");
        boolean z7 = true;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            map2.put("iid", str);
        }
        String str2 = (String) map.get("device_id");
        if (str2 != null && str2.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            map2.put("device_id", str2);
        }
        String str3 = (String) map.get(MiPushMessage.KEY_ALIAS);
        if (str3 != null && str3.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            map2.put(MiPushMessage.KEY_ALIAS, str3);
        }
        String networkAccessType = NetworkUtils.getNetworkAccessType(getContext());
        if (networkAccessType != null && networkAccessType.length() != 0) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z4) {
            map2.put("ac", networkAccessType);
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        map2.put("aid", String.valueOf(appContextManager.getAppId()));
        String appName = appContextManager.getAppName();
        if (appName != null && appName.length() != 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5) {
            map2.put("app_name", appName);
        }
        map2.put("version_code", String.valueOf(appContextManager.getVersionCode()));
        String versionName = appContextManager.getVersionName();
        if (versionName != null && versionName.length() != 0) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (!z6) {
            map2.put("version_name", versionName);
        }
        map2.put("update_version_code", String.valueOf(appContextManager.getUpdateVersionCode()));
        map2.put("device_type", Build.MODEL);
        map2.put("device_brand", Build.BRAND);
        map2.put("device_manufacturer", Build.MANUFACTURER);
        map2.put("language", Locale.getDefault().getLanguage());
        map2.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        map2.put("channel", appContextManager.getChannel());
        try {
            String strSubstring = Build.VERSION.RELEASE;
            if (strSubstring != null && strSubstring.length() > 10) {
                strSubstring = strSubstring.substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            map2.put("os_version", strSubstring);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.ato5.ato6", "getHttpCommonParams", "java/lang/Exception", ProfileManager.VERSION);
        }
        int dpi = UIUtils.getDpi(ApplicationHolder.getApplication());
        if (dpi > 0) {
            map2.put("dpi", String.valueOf(dpi));
        }
        map2.put("rom", ToolUtils.LJIILL());
        String str4 = "android";
        map2.put("os", "android");
        Context context = getContext();
        if (context != null) {
            packageName = context.getPackageName();
        } else {
            packageName = null;
        }
        if (packageName != null && packageName.length() != 0) {
            z7 = false;
        }
        if (!z7) {
            map2.put("package", packageName);
        }
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        if (timeZone != null) {
            map2.put("tz_offset", String.valueOf(timeZone.getOffset(ToolUtils.LJFF()) / 1000));
            map2.put("tz_name", timeZone.getID());
        }
        String language = Locale.getDefault().getLanguage();
        if (!StringUtils.isEmpty(language)) {
            map2.put("language", language);
        }
        String country = Locale.getDefault().getCountry();
        if (!StringUtils.isEmpty(country)) {
            Intrinsics.checkNotNull(country);
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = country.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            map2.put("region", lowerCase);
        }
        try {
            map2.put("rom_version", C0HI4.LIZJ);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bac.ato5.ato6", "getHttpCommonParams", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (C0HI4.LJIIIIZZ()) {
            str4 = "harmony";
        }
        map2.put("os_detail_type", str4);
        String strLIZ = C0HI4.LIZ();
        if (!TextUtils.isEmpty(strLIZ)) {
            map2.put("extra_rom_version", strLIZ);
        }
        return map2;
    }

    public final CrossProcessCursorWrapper getCrossProcessCursor(final Cursor cursor) {
        return new CrossProcessCursorWrapper(cursor) { // from class: X.0Hyb
            public final Object a = new Object();

            @Override // android.database.CursorWrapper, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                synchronized (this.a) {
                    super.close();
                }
            }

            @Override // android.database.CursorWrapper, android.database.Cursor
            public final boolean moveToPosition(int i) {
                boolean zMoveToPosition;
                synchronized (this.a) {
                    zMoveToPosition = super.moveToPosition(i);
                }
                return zMoveToPosition;
            }
        };
    }

    public String com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider__getType$___twin___(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtomIslandContentProvider getType:");
        sb.append(uri);
        ALog.i("atom_island", StringBuilderCache.release(sb));
        return null;
    }

    private final String checkUriValid(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zLJIJI = CommandServiceImpl.LIZJ().LJIJI(str);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkUriValid result:");
        sb.append(zLJIJI);
        sb.append(", time taken: ");
        sb.append(jElapsedRealtime2);
        sb.append("ms");
        ALog.i("atom_island", StringBuilderCache.release(sb));
        return String.valueOf(zLJIJI);
    }

    public final String parseArrayToString(String[] strArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(ArraysKt___ArraysKt.joinToString$default(strArr, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static String com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(AtomIslandContentProvider atomIslandContentProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, atomIslandContentProvider.getClass().getCanonicalName());
        return atomIslandContentProvider.com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider__getType$___twin___(uri);
    }

    public Uri com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        String asString;
        Intrinsics.checkNotNullParameter(uri, "uri");
        PushImpl pushImpl = C447300HZd.LIZ;
        Context context = getContext();
        AnonymousClass1 anonymousClass1 = new SmpProcessInitCallback() { // from class: com.ss.android.ugc.aweme.backflow.atomisland.AtomIslandContentProvider.insert.1
            @Override // com.bytedance.android.service.manager.alliance.SmpProcessInitCallback
            public final void onFinishInit() {
                ALog.i("atom_island", "onSmpProcessStart success");
            }
        };
        pushImpl.getClass();
        PushServiceManager.get().getIAllianceService().onSmpProcessStart(context, this, "vivo_atom_island_insert", anonymousClass1);
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insert uri:");
            sb.append(uri);
            ALog.i("atom_island", StringBuilderCache.release(sb));
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.createTime;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Time from onCreate to insert: ");
            sb2.append(jElapsedRealtime);
            sb2.append("ms");
            ALog.i("atom_island", StringBuilderCache.release(sb2));
            if (isVIVODevice()) {
                if (contentValues != null && (asString = contentValues.getAsString(MiPushMessage.KEY_CONTENT)) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("insert content:");
                    sb3.append(asString);
                    ALog.i("atom_island", StringBuilderCache.release(sb3));
                    if (Intrinsics.areEqual(uri, CHECK_CONTENT_URI)) {
                        Uri uriWithAppendedPath = Uri.withAppendedPath(uri, checkUriValid(asString));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("return url:");
                        sb4.append(uriWithAppendedPath);
                        ALog.i("atom_island", StringBuilderCache.release(sb4));
                        return uriWithAppendedPath;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("insert uri invalid:");
                    sb5.append(uri);
                    ALog.w("atom_island", StringBuilderCache.release(sb5));
                }
                return null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.ato5.ato6", "com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider__insert$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("AtomIslandContentProvider insert error:");
            sb6.append(e.getMessage());
            ALog.e("atom_island", StringBuilderCache.release(sb6));
        }
        ALog.w("atom_island", "return null url");
        return null;
    }

    public static Uri com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(AtomIslandContentProvider atomIslandContentProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, atomIslandContentProvider.getClass().getCanonicalName());
        return atomIslandContentProvider.com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider__insert$___twin___(uri, contentValues);
    }

    public int com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtomIslandContentProvider delete:");
        sb.append(uri);
        ALog.i("atom_island", StringBuilderCache.release(sb));
        return 0;
    }

    public static int com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(AtomIslandContentProvider atomIslandContentProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, atomIslandContentProvider.getClass().getCanonicalName());
        return atomIslandContentProvider.com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider__delete$___twin___(uri, str, strArr);
    }

    public int com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtomIslandContentProvider update:");
        sb.append(uri);
        ALog.i("atom_island", StringBuilderCache.release(sb));
        return 0;
    }

    public static int com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(AtomIslandContentProvider atomIslandContentProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, atomIslandContentProvider.getClass().getCanonicalName());
        return atomIslandContentProvider.com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.database.Cursor com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider__query$___twin___(android.net.Uri r16, java.lang.String[] r17, java.lang.String r18, java.lang.String[] r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.atomisland.AtomIslandContentProvider.com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider__query$___twin___(android.net.Uri, java.lang.String[], java.lang.String, java.lang.String[], java.lang.String):android.database.Cursor");
    }

    public static Cursor com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(AtomIslandContentProvider atomIslandContentProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, atomIslandContentProvider.getClass().getCanonicalName());
        return atomIslandContentProvider.com_ss_android_ugc_aweme_backflow_atomisland_AtomIslandContentProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
