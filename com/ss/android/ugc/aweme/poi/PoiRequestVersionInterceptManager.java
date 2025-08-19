package com.ss.android.ugc.aweme.poi;

import X.C0M06;
import X.C1GFB;
import X.C2069307wu;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.api.model.GeckoInfo;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes6.dex */
public final class PoiRequestVersionInterceptManager {
    public static final ConcurrentHashMap<String, C2069307wu> LIZ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<String> LIZIZ = new CopyOnWriteArrayList<>();
    public static final int LIZJ = 864000000;
    public static final Keva LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_gecko_custom_version", 1);
    public static volatile AtomicBoolean LJ = new AtomicBoolean(false);

    public static void LIZIZ() {
        ALog.i("PoiVersionIntercept", "checkAndInitReadVersionTask  check");
        if (!LJ.get()) {
            LJ.set(true);
            BuildersKt__Builders_commonKt.launch$default(C0M06.LIZ, null, null, new PoiRequestVersionInterceptManager$checkAndInitReadVersionTask$1(null), 3, null);
        }
    }

    public static void LJ() {
        boolean z;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cleanKevaTask start,清理前count=");
            Keva keva = LIZLLL;
            sb.append(keva.count());
            ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList();
            String string = keva.getString("total_channel_with_geckoId", "");
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList2 = new ArrayList();
            Intrinsics.checkNotNull(string);
            if (string.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new char[]{'+'}, false, 0, 6, (Object) null);
                arrayList2.addAll(listSplit$default);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cleanKevaTask 需要判断的key：");
                sb2.append(FormatExtensionKtKt.toJSONString(listSplit$default));
                ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb2));
                if (listSplit$default != null) {
                    for (String str : listSplit$default) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str);
                        sb3.append("timestamp");
                        String strRelease = StringBuilderCache.release(sb3);
                        Keva keva2 = LIZLLL;
                        if (keva2.contains(strRelease)) {
                            long j = keva2.getLong(strRelease, 0L);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("cleanKevaTask 包含timestamp，key=");
                            sb4.append(strRelease);
                            sb4.append(",timestamp = ");
                            sb4.append(j);
                            sb4.append("，当前时间，");
                            sb4.append(jCurrentTimeMillis);
                            sb4.append(" ,时间差：");
                            long j2 = jCurrentTimeMillis - j;
                            sb4.append(j2);
                            ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb4));
                            if (Long.valueOf(j) != null && j2 > LIZJ) {
                                arrayList.add(str);
                            }
                        }
                    }
                }
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("cleanKevaTask 需要清除的key：");
            sb5.append(FormatExtensionKtKt.toJSONString(arrayList));
            ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb5));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                Keva keva3 = LIZLLL;
                if (keva3.contains(str2)) {
                    keva3.erase(str2);
                    arrayList2.remove(str2);
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(str2);
                sb6.append("_custom_version");
                if (keva3.contains(StringBuilderCache.release(sb6))) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(str2);
                    sb7.append("_custom_version");
                    keva3.erase(StringBuilderCache.release(sb7));
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(str2);
                sb8.append("timestamp");
                if (keva3.contains(StringBuilderCache.release(sb8))) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(str2);
                    sb9.append("timestamp");
                    keva3.erase(StringBuilderCache.release(sb9));
                }
            }
            if (arrayList2.isEmpty()) {
                LIZLLL.storeString("total_channel_with_geckoId", "");
            } else {
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "+", null, null, 0, null, null, 62, null);
                LIZLLL.storeString("total_channel_with_geckoId", strJoinToString$default);
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("cleanKevaTask end,清理后geckoidstr=");
                sb10.append(strJoinToString$default);
                ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb10));
            }
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("cleanKevaTask end,清理后count=");
            sb11.append(LIZLLL.count());
            ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb11));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.poi61", "cle1keta", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "PoiRequestVersionInterceptManager cleanKevaTask failed");
        }
    }

    public static void LJFF(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("readSingleChannelVersion  start read channel，channel=");
        sb.append(channel);
        ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(C0M06.LIZ, null, null, new PoiRequestVersionInterceptManager$readSingleChannelVersion$1(channel, null), 3, null);
    }

    public static boolean LIZJ(Uri originSchemaUri, HashMap paramsMap) {
        String bundle;
        Intrinsics.checkNotNullParameter(originSchemaUri, "originSchemaUri");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        String queryParameter = originSchemaUri.getQueryParameter("request_version");
        String str = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        C1GFB c1gfb = C1GFB.LIZ;
        String string = originSchemaUri.toString();
        c1gfb.getClass();
        GeckoInfo geckoInfo = GeckoInfo.Companion.parse(string);
        if (geckoInfo == null || (bundle = geckoInfo.getBundle()) == null) {
            bundle = "";
        }
        String queryParameter2 = originSchemaUri.getQueryParameter("channel");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        String queryParameter3 = originSchemaUri.getQueryParameter("request_version_bizcode");
        if (queryParameter3 != null) {
            str = queryParameter3;
        }
        paramsMap.put("bundle", bundle);
        paramsMap.put("channel", queryParameter2);
        paramsMap.put("request_version", queryParameter);
        paramsMap.put("request_version_bizcode", str);
        try {
            return LIZLLL(queryParameter2, bundle, queryParameter, str, paramsMap);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.poi61", "chlocvelestha2reve", "java/lang/Exception", ProfileManager.VERSION);
            paramsMap.put("error", e.toString());
            return false;
        }
    }

    public static void LJI(String str, long j, CustomVersionReadStatus customVersionReadStatus) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(j);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("storeCustomVersionFileStatus key=");
        sb2.append(strRelease);
        sb2.append(" ，状态:");
        sb2.append(customVersionReadStatus.getStatus());
        ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb2));
        Keva keva = LIZLLL;
        keva.storeInt(strRelease, customVersionReadStatus.getStatus());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("timestamp");
        keva.storeLong(StringBuilderCache.release(sb3), System.currentTimeMillis());
    }

    public static void LIZ(long j, String str, Map map) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(j);
        String strRelease2 = StringBuilderCache.release(sb);
        if (!((HashMap) map).isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease2);
            sb2.append("_custom_version");
            String strRelease3 = StringBuilderCache.release(sb2);
            String jSONString = FormatExtensionKtKt.toJSONString(map);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("addChannelCustomVersionInfo,kevakey=");
            sb3.append(strRelease3);
            sb3.append(",channel自定义版本信息:");
            sb3.append(jSONString);
            ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb3));
            Keva keva = LIZLLL;
            String string = keva.getString("total_channel_with_geckoId", "");
            Intrinsics.checkNotNull(string);
            if (string.length() > 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(string);
                sb4.append('+');
                sb4.append(strRelease2);
                strRelease = StringBuilderCache.release(sb4);
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(string);
                sb5.append(strRelease2);
                strRelease = StringBuilderCache.release(sb5);
            }
            keva.storeString("total_channel_with_geckoId", strRelease);
            keva.storeString(strRelease3, jSONString);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease2);
            sb6.append("timestamp");
            keva.storeLong(StringBuilderCache.release(sb6), System.currentTimeMillis());
            LIZ.put(strRelease2, new C2069307wu(str, map));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.HashMap r26) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.PoiRequestVersionInterceptManager.LIZLLL(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.HashMap):boolean");
    }
}
