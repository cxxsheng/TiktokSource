package com.bytedance.locallife.aweme.groupon.basic.cacheability;

import X.C021S;
import X.C021T;
import X.C029S;
import X.C029T;
import X.C029U;
import X.C5635021m;
import X.C5661022m;
import X.InterfaceC5831029a;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GrouponCacheAbilityImpl implements InterfaceC5831029a {
    public static final GrouponCacheAbilityImpl LIZ = new GrouponCacheAbilityImpl();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((GrouponCacheAbilityImpl$repo$2) new Function0<Keva>() { // from class: com.bytedance.locallife.aweme.groupon.basic.cacheability.GrouponCacheAbilityImpl$repo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("life_groupon_cache_ability_repo");
        }
    });

    public static Keva LJFF() {
        return (Keva) LIZJ.getValue();
    }

    @Override // X.InterfaceC5831029a
    public final String LIZJ(String schema) {
        boolean z;
        Object objCreateFailure;
        CacheData cacheData;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Pair pairLIZ = C5635021m.LIZ(schema);
        String str = (String) pairLIZ.getFirst();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = (String) pairLIZ.getSecond();
        if (str3 == null) {
            str3 = "";
        }
        String strLIZ = LIZ(str, str3);
        String string = LJFF().getString(strLIZ, "");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String str4 = (String) pairLIZ.getFirst();
            if (str4 == null) {
                str4 = "";
            }
            String str5 = (String) pairLIZ.getSecond();
            if (str5 != null) {
                str2 = str5;
            }
            C5661022m.LIZ("get_data", str4, str2, "cache_not_exist", false);
            return null;
        }
        try {
            cacheData = (CacheData) C021T.LIZ(string, CacheData.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.cacheability.GrouponCacheAbilityImpl", "gca", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (LIZIZ(cacheData.getSchema(), schema, (String) pairLIZ.getFirst(), (String) pairLIZ.getSecond(), cacheData.getCheckParams())) {
            CacheData cacheDataCopy = cacheData.copy(cacheData.channel, cacheData.bundle, cacheData.schema, cacheData.checkParams, cacheData.rawData, Long.valueOf(System.currentTimeMillis()));
            LJFF().storeString(strLIZ, C021S.LJIIIIZZ(cacheDataCopy));
            String str6 = (String) pairLIZ.getFirst();
            if (str6 == null) {
                str6 = "";
            }
            String str7 = (String) pairLIZ.getSecond();
            if (str7 == null) {
                str7 = "";
            }
            C5661022m.LIZ("get_data", str6, str7, null, true);
            return cacheDataCopy.getRawData();
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String str8 = (String) pairLIZ.getFirst();
            if (str8 == null) {
                str8 = "";
            }
            String str9 = (String) pairLIZ.getSecond();
            if (str9 != null) {
                str2 = str9;
            }
            C5661022m.LIZ("get_data", str8, str2, String.valueOf(thM1869exceptionOrNullimpl.getMessage()), false);
        }
        return null;
    }

    public static String LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cache_key_");
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC5831029a
    public final void LJ(String schema, C029U c029u) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Pair pairLIZ = C5635021m.LIZ(schema);
        String str = (String) pairLIZ.getFirst();
        if (str == null) {
            str = "";
        }
        String str2 = (String) pairLIZ.getSecond();
        if (str2 == null) {
            str2 = "";
        }
        String strLIZ = LIZ(str, str2);
        LJFF().erase(strLIZ);
        c029u.LIZ(schema);
        C5661022m.LIZ("delete_data", strLIZ, "", strLIZ, true);
    }

    @Override // X.InterfaceC5831029a
    public final void LIZLLL(String schema, String cacheData, List list, C029T c029t) {
        List listEmptyList = list;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(cacheData, "cacheData");
        Pair pairLIZ = C5635021m.LIZ(schema);
        if (pairLIZ.getFirst() == null && pairLIZ.getSecond() == null) {
            c029t.LIZ();
            return;
        }
        String str = (String) pairLIZ.getFirst();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = (String) pairLIZ.getSecond();
        if (str3 == null) {
            str3 = "";
        }
        String strLIZ = LIZ(str, str3);
        if (pairLIZ.getFirst() == null && pairLIZ.getSecond() == null) {
            return;
        }
        String str4 = (String) pairLIZ.getFirst();
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) pairLIZ.getSecond();
        if (str5 == null) {
            str5 = "";
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LJFF().storeString(strLIZ, C021S.LJIIIIZZ(new CacheData(str4, str5, schema, listEmptyList, cacheData, Long.valueOf(System.currentTimeMillis()))));
        c029t.LIZIZ(schema);
        LIZIZ.set(true);
        Task.callInBackground(C029S.a);
        String str6 = (String) pairLIZ.getFirst();
        if (str6 == null) {
            str6 = "";
        }
        String str7 = (String) pairLIZ.getSecond();
        if (str7 != null) {
            str2 = str7;
        }
        C5661022m.LIZ("cache_data", str6, str2, null, true);
    }

    public static boolean LIZIZ(String str, String str2, String str3, String str4, List list) {
        boolean z;
        boolean z2;
        boolean z3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compareSchema: ");
        if (str == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("   ");
        if (str2 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append("  ");
        if (list != null && !list.isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        sb.append(z3);
        StringBuilderCache.release(sb);
        if (str == null || str2 == null) {
            return false;
        }
        if (list == null || list.isEmpty()) {
            return true;
        }
        try {
            Uri uri = Uri.parse(str);
            Uri uri2 = Uri.parse(str2);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str5 = (String) it.next();
                String queryParameter = uri.getQueryParameter(str5);
                String queryParameter2 = uri2.getQueryParameter(str5);
                if (!TextUtils.equals(queryParameter, queryParameter2)) {
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (str4 == null) {
                        str4 = "";
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("schema_mismatch_key:_");
                    sb2.append(str5);
                    sb2.append('_');
                    sb2.append(queryParameter);
                    sb2.append('_');
                    sb2.append(queryParameter2);
                    C5661022m.LIZ("get_data", str3, str4, StringBuilderCache.release(sb2), false);
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.cacheability.GrouponCacheAbilityImpl", "compareSchema", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }
}
