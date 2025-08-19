package com.ss.android.ugc.aweme.shortvideo.cocreate.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes2.dex */
public final class CoCreatorUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        int i = calendar.get(2);
        int i2 = calendar.get(1);
        Calendar calendar2 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
        calendar2.set(i2, i, 1);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM.dd");
        String str = simpleDateFormat.format(calendar2.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Calendar calendar3 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar3, "getInstance(...)");
        calendar3.set(i2, i + 1, 0);
        String str2 = simpleDateFormat.format(calendar3.getTime());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 65288);
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        sb.append((char) 65289);
        return StringBuilderCache.release(sb);
    }

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.d("cocreate", msg);
    }

    public static String LIZJ(List list) {
        String strJoinToString$default;
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(338), 30, null)) == null) {
            return "";
        }
        return strJoinToString$default;
    }

    public static String LIZIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CoCreatorModel coCreatorModel = (CoCreatorModel) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(coCreatorModel.getUserId());
            sb.append("_0_");
            sb.append(coCreatorModel.getRoleId());
            arrayList.add(StringBuilderCache.release(sb));
        }
        String string = new JSONArray((Collection) arrayList).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
