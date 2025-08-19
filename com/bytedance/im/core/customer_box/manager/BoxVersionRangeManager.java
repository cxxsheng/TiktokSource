package com.bytedance.im.core.customer_box.manager;

import X.C20405914mE;
import X.InterfaceC20413314nQ;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.customer_box.CSBSpUtils;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.BaseVersionRangeManager;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxVersionRangeManager extends BaseVersionRangeManager {
    public final BusinessBoxType b;

    @Override // com.bytedance.im.core.model.BaseVersionRangeManager
    public final void o3(int i) {
        execute("storeBusinessBoxVersionRange", new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.manager.BoxVersionRangeManager$persistenceRangeList$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                try {
                    String json = GsonUtil.getGson().toJson(this.a.a);
                    if (json == null) {
                        json = "";
                    }
                    CSBSpUtils.Companion companion = CSBSpUtils.a;
                    IMSdkContext iMSdkContext = this.a.imSdkContext;
                    companion.getClass();
                    CSBSpUtils.Companion.LIZ(iMSdkContext).r3(this.a.b, json);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.man.BoxVersionRangeManager$persistenceRangeList$1", "oru", "java/lang/Throwable", ProfileManager.VERSION);
                    InterfaceC20413314nQ cSBBoxBridge = this.a.getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge != null) {
                        C20405914mE.LIZIZ(cSBBoxBridge, "persistenceBusinessBoxRangeList failed!", th, 4);
                        return Unit.INSTANCE;
                    }
                    return null;
                }
            }
        });
    }

    @Override // com.bytedance.im.core.model.BaseVersionRangeManager
    public final ArrayList<Range> n3(int i) {
        CSBSpUtils.Companion companion = CSBSpUtils.a;
        IMSdkContext iMSdkContext = this.imSdkContext;
        companion.getClass();
        String strL3 = CSBSpUtils.Companion.LIZ(iMSdkContext).l3(this.b);
        if (TextUtils.isEmpty(strL3)) {
            return new ArrayList<>();
        }
        try {
            ArrayList arrayList = (ArrayList) GsonUtil.getGson().fromJson(strL3, new TypeToken<ArrayList<Range>>() { // from class: com.bytedance.im.core.customer_box.manager.BoxVersionRangeManager$loadRangeList$rangeList$1
            }.getType());
            if (arrayList != null) {
                this.a.addAll(arrayList);
            }
            InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadBusinessBoxRangeList success, rangeList:");
                sb.append(this.a);
                C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
            }
            return new ArrayList<>(this.a);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.man.BoxVersionRangeManager", "loranli", "java/lang/Throwable", ProfileManager.VERSION);
            InterfaceC20413314nQ cSBBoxBridge2 = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadBusinessBoxRangeList failed! json:");
                sb2.append(strL3);
                C20405914mE.LIZIZ(cSBBoxBridge2, StringBuilderCache.release(sb2), th, 4);
            }
            return new ArrayList<>();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxVersionRangeManager(IMSdkContext imSdkContext, BusinessBoxType boxType) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        this.b = boxType;
    }
}
