package com.ss.android.ugc.aweme.service;

import X.C055H;
import X.C1141670fhq;
import X.C1157360g79;
import X.C1250004o3;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RelationDebugServiceImpl implements C055H {
    public static final RelationDebugServiceImpl LIZ = new RelationDebugServiceImpl();

    @Override // X.C055H
    public final List<C1250004o3> LIZ(LifecycleOwner lifecycleOwner) {
        FragmentActivity fragmentActivity;
        Object objLJI;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ArrayList arrayList = new ArrayList();
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
            arrayList.add(new C1250004o3("通讯录-清空冷启弹窗记录", AFLambdaS323S0000000_25.get$arr$(439)));
            long serverTime = C1157360g79.LIZ().getServerTime();
            if (serverTime > 0) {
                objLJI = C1141670fhq.LIZ.LJI(serverTime);
            } else {
                objLJI = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("抖一抖活动-当前server时间：");
            sb.append(objLJI);
            arrayList.add(new C1250004o3(StringBuilderCache.release(sb), AFLambdaS323S0000000_25.get$arr$(440)));
            arrayList.add(new C1250004o3("圈人解析", new ALambdaS856S0100000_25(fragmentActivity, 309)));
            arrayList.add(new C1250004o3("user表写拼音字段", AFLambdaS304S0000000_8.get$arr$(322)));
            arrayList.add(new C1250004o3("user表删拼音字段", AFLambdaS304S0000000_8.get$arr$(323)));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new C1250004o3("崩溃模拟", new ALambdaS856S0100000_25(lifecycleOwner, 310)));
            arrayList.addAll(arrayList2);
            arrayList.add(new C1250004o3("打印activity栈", AFLambdaS323S0000000_25.get$arr$(438)));
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
