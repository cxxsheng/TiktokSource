package com.bytedance.bdp.app.miniapp.pkg.config;

import X.C0IVH;
import X.C0IXX;
import X.C0IXY;
import X.C472230IXa;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AppConfigParser {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new AppConfigParser();
    }

    @JvmStatic
    public static final AppConfig LJ(MiniAppMetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        AppConfig appConfig = new AppConfig(new JSONObject(), null, null, metaInfo);
        appConfig.LJII = metaInfo.appConfig;
        return appConfig;
    }

    @JvmStatic
    public static final String LJII(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        if (StringsKt__StringsJVMKt.startsWith$default(pageUrl, "./", false, 2, null)) {
            String strSubstring = pageUrl.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(pageUrl, "/", false, 2, null)) {
            return pageUrl;
        }
        String strSubstring2 = pageUrl.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    @JvmStatic
    public static final String cutHtmlSuffix(String str) {
        if (str == null) {
            return "";
        }
        if (!TextUtils.isEmpty(str) && StringsKt__StringsJVMKt.endsWith$default(str, ".html", false, 2, null)) {
            String strSubstring = str.substring(0, str.length() - 5);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return str;
    }

    @JvmStatic
    public static final String getPagePath(String str) {
        String pageUrl = str;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        if (pageUrl.length() == 0) {
            return pageUrl;
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) pageUrl, "?", 0, false, 6, (Object) null);
        if (iIndexOf$default > 0) {
            pageUrl = pageUrl.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(pageUrl, "substring(...)");
        }
        return cutHtmlSuffix(LJII(pageUrl));
    }

    @JvmStatic
    public static final long LIZIZ(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        int i = 0;
        if (version.length() > 0) {
            String[] strArr = (String[]) new Regex("\\.").split(version, 0).toArray(new String[0]);
            if (strArr != null && strArr.length != 0) {
                int length = strArr.length;
                try {
                    int length2 = strArr.length;
                    int i2 = 0;
                    for (int i3 = 0; i3 < length2; i3++) {
                        i2 += (Integer.parseInt(strArr[i3]) * ((int) Math.pow(100.0d, length - 1))) / ((int) Math.pow(100.0d, i3));
                    }
                    i = i2;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.con1.app18", "gint3fstr2", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                }
            }
            return i;
        }
        return -1L;
    }

    @JvmStatic
    public static final String[] getPagePathAndQuery(String pageUrl) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        List<String> listSplit = new Regex("\\?").split(pageUrl, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        String[] strArr2 = new String[2];
        for (int i = 0; i < 2; i++) {
            strArr2[i] = "";
        }
        if (strArr.length > 1) {
            strArr2[0] = cutHtmlSuffix(strArr[0]);
            strArr2[1] = strArr[1];
        } else if (strArr.length != 0) {
            strArr2[0] = cutHtmlSuffix(strArr[0]);
            strArr2[1] = "";
            return strArr2;
        }
        return strArr2;
    }

    @JvmStatic
    public static final AppConfig LJFF(String appJson, MiniAppMetaInfo metaInfo) {
        boolean z;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(appJson, "appJson");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        String str = metaInfo.mExtJson;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.con1.app18", "paappcon", "org/json/JSONException", ProfileManager.VERSION);
            }
        } else {
            jSONObject = null;
        }
        return new AppConfig(new JSONObject(appJson), jSONObject, null, metaInfo);
    }

    @JvmStatic
    public static final C0IXY LIZJ(AppConfig appConfig, String str) {
        C0IXX c0ixx;
        C0IXX c0ixx2;
        C0IXX c0ixx3;
        String strRelease;
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        if (str != null && str.length() != 0) {
            String[] pagePathAndQuery = getPagePathAndQuery(str);
            String str2 = pagePathAndQuery[0];
            String str3 = pagePathAndQuery[1];
            if (appConfig.isPagePathValid(str2)) {
                String strLJI = LJI(appConfig, str2);
                if (Intrinsics.areEqual(strLJI, str2)) {
                    c0ixx3 = C472230IXa.LIZIZ;
                } else {
                    c0ixx3 = new C0IXX() { // from class: X.0IXc
                    };
                }
                if (str3.length() == 0) {
                    strRelease = strLJI;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLJI);
                    sb.append('?');
                    sb.append(str3);
                    strRelease = StringBuilderCache.release(sb);
                }
                return new C0IXY(strLJI, strRelease, c0ixx3);
            }
            BdpLogger.i("AppConfig", "path invalid :", str);
            String strLJI2 = LJI(appConfig, appConfig.getEntryPath());
            if (Intrinsics.areEqual(strLJI2, appConfig.getEntryPath())) {
                c0ixx2 = new C0IXX() { // from class: X.0IXb
                };
            } else {
                c0ixx2 = new C0IXX() { // from class: X.0IXc
                };
            }
            return new C0IXY(strLJI2, strLJI2, c0ixx2);
        }
        String strLJI3 = LJI(appConfig, appConfig.getEntryPath());
        if (Intrinsics.areEqual(strLJI3, appConfig.getEntryPath())) {
            c0ixx = new C0IXX() { // from class: X.0IXZ
            };
        } else {
            c0ixx = new C0IXX() { // from class: X.0IXc
            };
        }
        return new C0IXY(strLJI3, strLJI3, c0ixx);
    }

    @JvmStatic
    public static final String LJI(AppConfig appConfig, String path) {
        String versionCode;
        boolean z;
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        Intrinsics.checkNotNullParameter(path, "path");
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        if (hostInfo == null || (versionCode = hostInfo.getVersionCode()) == null) {
            versionCode = "";
        }
        Object value = appConfig.LJIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-redirectMap>(...)");
        C0IVH c0ivh = (C0IVH) ((Map) value).get(path);
        if (c0ivh != null) {
            if (LIZIZ(versionCode) >= LIZIZ(c0ivh.LIZIZ)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("compareVersion success,hostVersion:");
                sb.append(versionCode);
                sb.append(",supported minVersion:");
                sb.append(c0ivh.LIZIZ);
                BdpLogger.i("AppConfig", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("redirect path success: old path:");
                sb2.append(path);
                sb2.append(", new path:");
                sb2.append(c0ivh.LIZ);
                BdpLogger.i("AppConfig", StringBuilderCache.release(sb2));
                return c0ivh.LIZ;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("compareVersion failed,hostVersion:");
            sb3.append(versionCode);
            sb3.append(",supported minVersion:");
            sb3.append(c0ivh.LIZIZ);
            BdpLogger.i("AppConfig", StringBuilderCache.release(sb3));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(path);
        sb4.append(" doesn't need to redirect");
        BdpLogger.i("AppConfig", StringBuilderCache.release(sb4));
        return path;
    }

    @JvmStatic
    public static final String LIZ(String schema, String appId, IBaseBundleVersionInfo iBaseBundleVersionInfo) {
        String strRelease;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (iBaseBundleVersionInfo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tma_lynx_component=1&tma_version=");
            sb.append(iBaseBundleVersionInfo.getUpdateVersionStr());
            sb.append("&annie_tma_version=");
            sb.append(iBaseBundleVersionInfo.getAnnieUpdateVersionStr());
            sb.append("&mp_id=");
            sb.append(appId);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tma_lynx_component=1&mp_id=");
            sb2.append(appId);
            strRelease = StringBuilderCache.release(sb2);
        }
        if (StringsKt__StringsKt.indexOf$default((CharSequence) schema, "?", 0, false, 6, (Object) null) > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(schema);
            sb3.append('&');
            sb3.append(strRelease);
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(schema);
        sb4.append('?');
        sb4.append(strRelease);
        return StringBuilderCache.release(sb4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        if (r15 == null) goto L17;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZLLL(java.lang.String r14, java.lang.Object r15, java.lang.String r16, java.lang.Object r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser.LIZLLL(java.lang.String, java.lang.Object, java.lang.String, java.lang.Object):java.lang.Object");
    }
}
