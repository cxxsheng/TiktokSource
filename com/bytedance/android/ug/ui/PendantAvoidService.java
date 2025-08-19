package com.bytedance.android.ug.ui;

import X.C1108360eq7;
import android.graphics.Rect;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public final class PendantAvoidService {
    public static final PendantAvoidService LIZJ = new PendantAvoidService();
    public final ArrayList<Function0<C1108360eq7>> LIZ;
    public final ArrayList<Function0<List<C1108360eq7>>> LIZIZ;

    public PendantAvoidService() {
        ArrayList<Function0<C1108360eq7>> arrayList = new ArrayList<>();
        this.LIZ = arrayList;
        this.LIZIZ = new ArrayList<>();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        arrayList.add(new ALambdaS856S0100000_25(objectRef, (Ref.ObjectRef<Rect>) 28));
        arrayList.add(new ALambdaS856S0100000_25(objectRef2, (Ref.ObjectRef<Rect>) 29));
        arrayList.add(new ALambdaS856S0100000_25(objectRef3, (Ref.ObjectRef<Rect>) 30));
    }

    public static boolean LIZ(ArrayList list, int i, int i2) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            int iIntValue = ((Number) pair.getFirst()).intValue();
            if (i <= ((Number) pair.getSecond()).intValue() && iIntValue <= i) {
                int iIntValue2 = ((Number) pair.getFirst()).intValue();
                if (i2 <= ((Number) pair.getSecond()).intValue() && iIntValue2 <= i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void LIZIZ(ArrayList list, int i, int i2) {
        Intrinsics.checkNotNullParameter(list, "list");
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.ui.pen11", "remlin1in", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeLineIn Exception:");
                sb.append(e.getMessage());
                ALog.e("PendantAvoidService", StringBuilderCache.release(sb));
            }
            if (i3 < list.size()) {
                Object obj = list.get(i3);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                Pair pair = (Pair) obj;
                if (((Number) pair.getFirst()).intValue() < i) {
                    if (((Number) pair.getSecond()).intValue() < i) {
                        continue;
                    } else if (((Number) pair.getSecond()).intValue() <= i2) {
                        list.remove(pair);
                        list.add(i3, new Pair(pair.getFirst(), Integer.valueOf(i)));
                    } else {
                        list.remove(pair);
                        list.add(i3, new Pair(Integer.valueOf(i2), pair.getSecond()));
                        list.add(i3, new Pair(pair.getFirst(), Integer.valueOf(i)));
                        return;
                    }
                } else if (((Number) pair.getFirst()).intValue() <= i2) {
                    if (((Number) pair.getSecond()).intValue() <= i2) {
                        list.remove(pair);
                    } else {
                        list.remove(pair);
                        list.add(i3, new Pair(Integer.valueOf(i2), pair.getSecond()));
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
