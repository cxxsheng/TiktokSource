package com.bytedance.im.core.model;

import O.O;
import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseInboxTypeRangeManager extends MultiInstanceBaseObject {
    public final SparseArray<RangeList> a;

    public abstract String i3(int i);

    public abstract String k3();

    public abstract void o3(int i, String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInboxTypeRangeManager(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new SparseArray<>();
    }

    public final synchronized void g3(int i) {
        j3(i).ranges.clear();
        n3(i);
    }

    public final synchronized ArrayList<Range> h3(int i) {
        return new ArrayList<>(j3(i).ranges);
    }

    public final synchronized RangeList j3(int i) {
        RangeList rangeList = this.a.get(i);
        if (rangeList != null) {
            return rangeList;
        }
        RangeList rangeList2 = new RangeList(l3(i));
        this.a.put(i, rangeList2);
        return rangeList2;
    }

    public final synchronized ArrayList<Range> l3(int i) {
        boolean z;
        String strI3 = i3(i);
        if (strI3.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new ArrayList<>();
        }
        try {
            ArrayList<Range> arrayList = (ArrayList) GsonUtil.getGson().fromJson(strI3, new TypeToken<ArrayList<Range>>() { // from class: com.bytedance.im.core.model.BaseInboxTypeRangeManager$loadRangeList$rangeList$1
            }.getType());
            logi(k3(), "loadRangeList success, rangeList:" + arrayList);
            Intrinsics.checkNotNull(arrayList);
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.mo.BaseInboxTypeRangeManager", "loranli", "java/lang/Throwable", ProfileManager.VERSION);
            loge(k3() + " loadRangeList failed! json:" + strI3, th);
            return new ArrayList<>();
        }
    }

    public final synchronized void n3(int i) {
        try {
            try {
                String json = GsonUtil.getGson().toJson(new ArrayList(j3(i).ranges));
                if (json == null) {
                    json = "";
                }
                o3(i, json);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.mo.BaseInboxTypeRangeManager", "per6ranli", "java/lang/Throwable", ProfileManager.VERSION);
                new StringBuilder();
                loge(O.C(k3(), " inner persistenceRangeList failed!"), th);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.i.co.mo.BaseInboxTypeRangeManager", "per6ranli", "java/lang/Throwable", ProfileManager.VERSION);
            new StringBuilder();
            loge(O.C(k3(), " persistenceRangeList failed!"), th2);
        }
    }

    public final synchronized void m3(int i, Range range) {
        Intrinsics.checkNotNullParameter(range, "range");
        j3(i).merge(range);
    }
}
