package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C2268221DjV;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationQueueKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(507));

    public static Keva LIZJ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZLLL() {
        return C2268221DjV.LIZ().getAccountService().getCurrentUserID();
    }

    public static AICreationTaskInfo LIZ(String taskId) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        List listLIZIZ = LIZIZ(null);
        List list = CollectionsKt___CollectionsKt.toList(listLIZIZ);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AICreationTaskInfo) it.next()).getTaskId());
        }
        if (listLIZIZ.isEmpty() || taskId.length() == 0 || arrayList.isEmpty() || !arrayList.contains(taskId) || (iIndexOf = arrayList.indexOf(taskId)) < 0 || iIndexOf >= listLIZIZ.size()) {
            return null;
        }
        return (AICreationTaskInfo) listLIZIZ.get(iIndexOf);
    }

    public static List LIZIZ(Integer num) {
        boolean z;
        Type type = new TypeToken<List<? extends AICreationTaskInfo>>() { // from class: X.0GJg
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Keva kevaLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ai_creation_queue_task_info-");
        sb.append(LIZLLL());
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
                return (List) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.aic5", "gaicretainf1", "java/lang/Exception", ProfileManager.VERSION);
                if (num != null && num.intValue() == 0) {
                    AICreationQueueMobHelper.LJIIJ(null, false);
                }
                return new ArrayList();
            }
        }
        return new ArrayList();
    }
}
