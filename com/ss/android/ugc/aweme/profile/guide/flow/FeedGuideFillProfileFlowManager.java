package com.ss.android.ugc.aweme.profile.guide.flow;

import O.O;
import X.C1323880kRj;
import X.C1323900kRl;
import X.C1324090kS4;
import X.C430701fC;
import X.InterfaceC1327290kXE;
import X.InterfaceC1327330kXI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FeedGuideFillProfileFlowManager extends AbsGuideFillFlowManager {
    public final C430701fC LIZJ;
    public final Lazy LIZLLL;

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final List<InterfaceC1327290kXE> LIZ() {
        return (List) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final boolean LJI() {
        if (!ArraysKt___ArraysKt.contains((String[]) FeedGuideFillProfileFlowShowTag.LIZIZ.getValue(), this.LIZ.getTag())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shouldShowFlowSub: 实验判断未生效，mTag=");
            sb.append(this.LIZ.getTag());
            C1323900kRl.LIZ(StringBuilderCache.release(sb));
            return false;
        }
        this.LIZJ.getClass();
        if (C430701fC.LIZ().getLong("key_long_last_not_complete_timestamp", 0L) + TimeUnit.DAYS.toMillis(3L) >= System.currentTimeMillis()) {
            C1323900kRl.LIZ("FeedGuideFillProfileFlowKeva.isEnable: 距离上次未完成 flow 时间不长");
            return false;
        }
        int i = C430701fC.LIZ().getInt("key_int_not_filling_any_item_times", 0);
        if (i < ((Number) FeedGuideFillProfileFlowNeverShowAgainAfterNotFillingAnyItemForYTimes.LIZ.getValue()).longValue()) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("FeedGuideFillProfileFlowKeva.isEnable: 累计");
        sb2.append(i);
        sb2.append("次都没有填写，不再出");
        C1323900kRl.LIZ(StringBuilderCache.release(sb2));
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedGuideFillProfileFlowManager(InterfaceC1327330kXI scene) {
        super(scene);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = C430701fC.LIZ;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 577));
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final String LIZJ(List<? extends InterfaceC1327290kXE> delegates) {
        String str;
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        ArrayList arrayList = (ArrayList) delegates;
        if (arrayList.size() == 1) {
            Object obj = arrayList.get(0);
            if (obj instanceof C1323880kRj) {
                str = "昵称";
            } else {
                if (!(obj instanceof C1324090kS4)) {
                    return null;
                }
                str = "头像";
            }
        } else {
            if (arrayList.size() != 2 || delegates.isEmpty()) {
                return null;
            }
            Iterator<? extends InterfaceC1327290kXE> it = delegates.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof C1323880kRj) {
                    if (delegates.isEmpty()) {
                        return null;
                    }
                    Iterator<? extends InterfaceC1327290kXE> it2 = delegates.iterator();
                    while (it2.hasNext()) {
                        if (it2.next() instanceof C1324090kS4) {
                            str = "昵称和头像";
                        }
                    }
                    return null;
                }
            }
            return null;
        }
        String tag = this.LIZ.getTag();
        int iHashCode = tag.hashCode();
        if (iHashCode != -1268958287) {
            if (iHashCode != 3321751) {
                if (iHashCode != 950398559 || !tag.equals(UGCMonitor.EVENT_COMMENT)) {
                    return null;
                }
                return O.C("设置", str, "，更好地表达你的意见");
            }
            if (!tag.equals("like")) {
                return null;
            }
            return O.C("设置", str, "，更好地表达你的喜爱");
        }
        if (!tag.equals("follow")) {
            return null;
        }
        return O.C("设置", str, "，更好地表达你的支持");
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final void LJ(boolean z, boolean z2) {
        C430701fC c430701fC = this.LIZJ;
        if (!z) {
            c430701fC.getClass();
            C430701fC.LIZ().storeInt("key_int_not_filling_any_item_times", C430701fC.LIZ().getInt("key_int_not_filling_any_item_times", 0) + 1);
        }
        if (!z2) {
            c430701fC.getClass();
            C430701fC.LIZ().storeLong("key_long_last_not_complete_timestamp", System.currentTimeMillis());
        } else {
            c430701fC.getClass();
        }
    }
}
