package com.ss.android.ad.splash.core.realtime.kv;

import X.C1358780lM1;
import X.C18WZ;
import X.C18YD;
import X.C21340918Wu;
import X.InterfaceC21332018Tj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfo;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashAdRealtimeRepertory implements InterfaceC21332018Tj {
    public final Calendar LIZ = Calendar.getInstance();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(149));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(150));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(151));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(98));

    public final Keva LIZLLL() {
        return (Keva) this.LIZIZ.getValue();
    }

    public final Keva LJ() {
        return (Keva) this.LIZJ.getValue();
    }

    public final C1358780lM1 LJIIIZ() {
        return (C1358780lM1) this.LIZLLL.getValue();
    }

    public final InterfaceC21332018Tj LIZ() {
        if (Intrinsics.areEqual("1128", C18WZ.LIZ().LIZIZ())) {
            LIZLLL().storeInt("splash_realtime_refresh_count", LIZLLL().getInt("splash_realtime_refresh_count", 0) + 1);
        }
        return this;
    }

    public final List<SplashAdRealtimeInfo> LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("splash_realtime_info");
        sb.append(LJII(System.currentTimeMillis()));
        List<SplashAdRealtimeInfo> listLJI = LJI(StringBuilderCache.release(sb));
        String[] strArrLIZIZ = LIZIZ();
        if (strArrLIZIZ != null) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) listLJI, (Function1) new ALambdaS893S0100000_9(strArrLIZIZ, 31));
        }
        return listLJI;
    }

    public final String[] LIZIZ() {
        List listEmptyList;
        String string = LIZLLL().getString("last_request_show_ads", "");
        Intrinsics.checkNotNullExpressionValue(string, "realtimeInfoKv.getString…AST_REQUEST_SHOW_ADS, \"\")");
        if (string.length() == 0) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplashAdRealtimeRepertory: getLastRequestShowAds");
        sb.append(string);
        C21340918Wu.LIZ(StringBuilderCache.release(sb));
        List<String> listSplit = new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(string, 0);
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
        return (String[]) listEmptyList.toArray(new String[0]);
    }

    public final int LJFF() {
        this.LIZ.setTimeInMillis(System.currentTimeMillis());
        String str = this.LIZ.get(1) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.LIZ.get(2) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.LIZ.get(5);
        Intrinsics.checkNotNullExpressionValue(str, "sv.toString()");
        if (Intrinsics.areEqual(str, LIZLLL().getString("splash_realtime_day", ""))) {
            return LIZLLL().getInt("splash_realtime_refresh_count", 0);
        }
        LIZLLL().storeString("splash_realtime_day", str);
        LIZLLL().storeInt("splash_realtime_refresh_count", 0);
        return 0;
    }

    public final long LJII(long j) {
        if (j <= 0) {
            return 0L;
        }
        this.LIZ.setTimeInMillis(j);
        this.LIZ.set(11, 0);
        this.LIZ.set(12, 0);
        this.LIZ.set(13, 0);
        this.LIZ.set(14, 0);
        return this.LIZ.getTimeInMillis();
    }

    public final C18YD LIZJ(String id) {
        boolean z;
        Intrinsics.checkNotNullParameter(id, "id");
        String stringJustDisk = LJ().getStringJustDisk(id, "");
        if (stringJustDisk != null && stringJustDisk.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        C18YD c18yd = new C18YD();
        try {
            c18yd.LJJIJIIJIL(new JSONObject(stringJustDisk), 0L, true);
            return c18yd;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.rea11.kv.SplashAdRealtimeRepertory", "getModelById", "java/lang/Exception", ProfileManager.VERSION);
            SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("实时model解析出错");
            sb.append(e.getMessage());
            splashAdLogger.aLogD("SplashAdRealtimeRepertory", StringBuilderCache.release(sb), 0L);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfo> LJI(java.lang.String r8) {
        /*
            r7 = this;
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            com.bytedance.keva.Keva r3 = r7.LIZLLL()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r0 = "-parcel"
            java.lang.String r1 = O.O.C(r8, r0)
            r2 = 0
            byte[] r0 = new byte[r2]
            byte[] r1 = r3.getBytes(r1, r0)
            if (r1 == 0) goto L43
            int r0 = r1.length
            if (r0 != 0) goto L31
            r0 = 1
        L21:
            r0 = r0 ^ 1
            if (r0 == 0) goto L43
            android.os.Parcel r5 = android.os.Parcel.obtain()
            int r0 = r1.length
            r5.unmarshall(r1, r2, r0)
            r5.setDataPosition(r2)
            goto L33
        L31:
            r0 = 0
            goto L21
        L33:
            java.lang.Class<com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfoWrapper> r0 = com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfoWrapper.class
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.Throwable -> L48
            android.os.Parcelable r1 = r5.readParcelable(r0)     // Catch: java.lang.Throwable -> L48
            com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfoWrapper r1 = (com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfoWrapper) r1     // Catch: java.lang.Throwable -> L48
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L48
            goto L5b
        L43:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            goto L7c
        L48:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.ad.spl.co.rea11.kv.SplashAdRealtimeRepertory"
            java.lang.String r2 = "getSplashRealtimeInfo"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L5b:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 == 0) goto L66
            java.lang.String r0 = "实时数据解析parcel出错"
            X.C21340918Wu.LIZ(r0)
        L66:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L6d
            r1 = 0
        L6d:
            com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfoWrapper r1 = (com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfoWrapper) r1
            r5.recycle()
            if (r1 == 0) goto L78
            java.util.List<com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfo> r0 = r1.a
            if (r0 != 0) goto L7c
        L78:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L7c:
            r6.addAll(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ad.splash.core.realtime.kv.SplashAdRealtimeRepertory.LJI(java.lang.String):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC21332018Tj LJIIJ(java.lang.String r10) {
        /*
            r9 = this;
            r8 = 0
            if (r10 == 0) goto L80
            int r0 = r10.length()
            if (r0 == 0) goto L80
            r0 = 0
        La:
            r1 = 0
            java.lang.String r5 = "SplashAdRealtimeRepertory"
            if (r0 != 0) goto Lba
            java.lang.String r4 = ","
            r3 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r10, r4, r8, r3, r0)
            if (r0 != 0) goto Lba
            com.bytedance.keva.Keva r3 = r9.LIZLLL()
            java.lang.String r6 = "last_request_show_ads"
            java.lang.String r0 = ""
            java.lang.String r7 = r3.getString(r6, r0)
            java.lang.String r0 = "realtimeInfoKv.getString…AST_REQUEST_SHOW_ADS, \"\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            int r0 = r7.length()
            if (r0 <= 0) goto L9d
            kotlin.text.Regex r0 = new kotlin.text.Regex
            r0.<init>(r4)
            java.util.List r4 = r0.split(r7, r8)
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L7b
            int r0 = r4.size()
            java.util.ListIterator r3 = r4.listIterator(r0)
        L48:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r3.previous()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 == 0) goto L48
            int r0 = r3.nextIndex()
            int r0 = r0 + 1
            java.util.List r3 = kotlin.collections.CollectionsKt.take(r4, r0)
        L64:
            java.lang.String[] r0 = new java.lang.String[r8]
            java.lang.Object[] r4 = r3.toArray(r0)
            java.lang.String[] r4 = (java.lang.String[]) r4
            int r3 = r4.length
        L6d:
            if (r8 >= r3) goto L82
            r0 = r4[r8]
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            if (r0 == 0) goto L78
            return r9
        L78:
            int r8 = r8 + 1
            goto L6d
        L7b:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
            goto L64
        L80:
            r0 = 1
            goto La
        L82:
            com.bytedance.keva.Keva r4 = r9.LIZLLL()
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            r3.append(r7)
            r0 = 44
            r3.append(r0)
            r3.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r4.storeString(r6, r0)
            goto La4
        L9d:
            com.bytedance.keva.Keva r0 = r9.LIZLLL()
            r0.storeString(r6, r10)
        La4:
            com.ss.android.ad.splash.utils.SplashAdLogger r4 = com.ss.android.ad.splash.utils.SplashAdLogger.PICK
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "saveLastRequestShowAds，存入"
            r3.append(r0)
            r3.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r4.aLogI(r5, r0, r1)
            return r9
        Lba:
            com.ss.android.ad.splash.utils.SplashAdLogger r3 = com.ss.android.ad.splash.utils.SplashAdLogger.PICK
            java.lang.String r0 = "saveLastRequestShowAds，ID非法"
            r3.aLogI(r5, r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ad.splash.core.realtime.kv.SplashAdRealtimeRepertory.LJIIJ(java.lang.String):X.18Tj");
    }
}
