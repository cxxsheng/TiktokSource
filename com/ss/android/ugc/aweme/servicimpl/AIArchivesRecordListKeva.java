package com.ss.android.ugc.aweme.servicimpl;

import X.C0GPL;
import X.C0GPN;
import X.C2268221DjV;
import X.C417920GKd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.port.in.aigc.RecordListType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIArchivesRecordListKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(463));

    public static Keva LIZJ() {
        return (Keva) LIZ.getValue();
    }

    public static String LJ() {
        return C2268221DjV.LIZ().getAccountService().getCurrentUserID();
    }

    public static String LIZLLL(RecordListType recordListType) {
        int i = C0GPN.LIZ[recordListType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "unread_fail_record_info";
                }
                throw new NoWhenBranchMatchedException();
            }
            return "unread_complete_record_info";
        }
        return "unread_record_info";
    }

    public static Map LIZIZ(RecordListType listType) {
        boolean z;
        Intrinsics.checkNotNullParameter(listType, "listType");
        Type type = new TypeToken<Map<String, C0GPL>>() { // from class: X.0GPO
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        String strLIZLLL = LIZLLL(listType);
        Keva kevaLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZLLL);
        sb.append('-');
        sb.append(LJ());
        String string = kevaLIZJ.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                Object objFromJson = GsonUtil.getGson().fromJson(string, type);
                Intrinsics.checkNotNull(objFromJson);
                return (Map) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.AIArchivesRecordListKeva", "getAIUnreadRecordInfos", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getAIUnreadRecordInfos onFailure listType: ");
                sb2.append(listType);
                sb2.append(" msg: ");
                sb2.append(e.getMessage());
                C417920GKd.LJI("AIArchivesRecordListKeva", StringBuilderCache.release(sb2));
                return new LinkedHashMap();
            }
        }
        return new LinkedHashMap();
    }

    public static void LIZ(List taskIdList, RecordListType listType) {
        Intrinsics.checkNotNullParameter(taskIdList, "taskIdList");
        Intrinsics.checkNotNullParameter(listType, "listType");
        if (taskIdList.isEmpty()) {
            return;
        }
        Map mapLIZIZ = LIZIZ(listType);
        String strLIZLLL = LIZLLL(listType);
        try {
            Iterator it = taskIdList.iterator();
            boolean z = false;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (mapLIZIZ.containsKey(str)) {
                    mapLIZIZ.remove(str);
                    z = true;
                }
            }
            if (z) {
                Keva kevaLIZJ = LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZLLL);
                sb.append('-');
                sb.append(LJ());
                kevaLIZJ.storeString(StringBuilderCache.release(sb), GsonUtil.toJson(mapLIZIZ));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.AIArchivesRecordListKeva", "clearAIUnreadRecordInfo", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("queryAndClearAIUnreadRecordInfo onFailure taskStatus: ");
            sb2.append(listType);
            sb2.append(" msg: ");
            sb2.append(e.getMessage());
            C417920GKd.LJI("AIArchivesRecordListKeva", StringBuilderCache.release(sb2));
        }
    }
}
