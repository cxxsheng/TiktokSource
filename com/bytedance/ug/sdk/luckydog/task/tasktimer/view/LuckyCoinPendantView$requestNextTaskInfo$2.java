package com.bytedance.ug.sdk.luckydog.task.tasktimer.view;

import X.AnonymousClass1503;
import X.C01JX;
import X.C633202Sh;
import X.InterfaceC20470814wh;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes37.dex */
public final class LuckyCoinPendantView$requestNextTaskInfo$2 implements InterfaceC20470814wh {
    public final /* synthetic */ LuckyCoinPendantView LIZ;

    public LuckyCoinPendantView$requestNextTaskInfo$2(LuckyCoinPendantView luckyCoinPendantView) {
        this.LIZ = luckyCoinPendantView;
    }

    @Override // X.InterfaceC20470814wh
    public final void LIZ(C01JX c01jx) throws JSONException {
        AnonymousClass1503 anonymousClass1503;
        C633202Sh c633202Sh;
        List<AnonymousClass1503> listLIZ;
        Object next;
        Integer numLJ;
        String strLIZLLL;
        HashMap<String, C633202Sh> mapLIZ = c01jx.LIZ();
        Integer numLJ2 = null;
        if (mapLIZ != null && (c633202Sh = mapLIZ.get(this.LIZ.getSceneId())) != null && (listLIZ = c633202Sh.LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    AnonymousClass1503 anonymousClass15032 = (AnonymousClass1503) next;
                    if (anonymousClass15032 != null) {
                        strLIZLLL = anonymousClass15032.LIZLLL();
                    } else {
                        strLIZLLL = null;
                    }
                    if (Intrinsics.areEqual(strLIZLLL, this.LIZ.getTaskID())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            anonymousClass1503 = (AnonymousClass1503) next;
            if (anonymousClass1503 != null && (numLJ = anonymousClass1503.LJ()) != null) {
                if (numLJ.intValue() == 3) {
                    this.LIZ.b = TimerTaskRepeatPendantState.FINISHED;
                    UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(this, 136));
                    return;
                } else if (numLJ.intValue() == 1) {
                    if (this.LIZ.k) {
                        this.LIZ.LJFF(anonymousClass1503);
                    }
                    LuckyCoinPendantView luckyCoinPendantView = this.LIZ;
                    luckyCoinPendantView.d = anonymousClass1503;
                    luckyCoinPendantView.j = true;
                    return;
                }
            }
        } else {
            anonymousClass1503 = null;
        }
        this.LIZ.b = TimerTaskRepeatPendantState.FINISHED;
        UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(this, 137));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task status error, ");
        if (anonymousClass1503 != null) {
            numLJ2 = anonymousClass1503.LJ();
        }
        sb.append(numLJ2);
        LuckyDogALog.e("LuckyCoinPendantView", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC20470814wh
    public final void onFail(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestTaskViewInfo fail, errCode= ");
        sb.append(i);
        sb.append(", errMsg=");
        sb.append(str);
        LuckyDogALog.e("LuckyCoinPendantView", StringBuilderCache.release(sb));
        this.LIZ.b = TimerTaskRepeatPendantState.FINISHED;
        UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(this, 135));
    }
}
