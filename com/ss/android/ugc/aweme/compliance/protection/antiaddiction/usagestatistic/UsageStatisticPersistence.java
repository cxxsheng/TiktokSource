package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic;

import X.C1316590kFy;
import X.InterfaceC1317520kHT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS79S1000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes22.dex */
public final class UsageStatisticPersistence implements InterfaceC1317520kHT {
    public final Keva LIZ;

    public UsageStatisticPersistence(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anti_addiction_usage_static_");
        sb.append(tag);
        this.LIZ = Keva.getRepo(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1317520kHT
    public final void LIZIZ(C1316590kFy session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZ.storeLong(String.valueOf(session.LIZLLL()), session.LJ());
    }

    @Override // X.InterfaceC1317520kHT
    public final void LIZJ(long j) {
        Map<String, ?> all = this.LIZ.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            try {
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                if (Long.parseLong(key) < j) {
                    this.LIZ.erase(entry.getKey());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.usa2.usa4", "clerecbe", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1317520kHT
    public final Sequence<C1316590kFy> LIZ(String tag, final Function2<? super Long, ? super Long, Boolean> function2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Map<String, ?> all = this.LIZ.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        return SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.filter(MapsKt___MapsKt.asSequence(all), new Function1<Map.Entry<? extends String, ? extends Object>, Boolean>() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.UsageStatisticPersistence$getStatisticRecords$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<? extends String, ? extends Object> entry) throws NumberFormatException {
                Map.Entry<? extends String, ? extends Object> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                boolean z = false;
                try {
                    String key = it.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    long j = Long.parseLong(key);
                    Object value = it.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue = ((Long) value).longValue();
                    Function2<Long, Long, Boolean> function22 = function2;
                    if (function22 != null) {
                        if (!function22.invoke(Long.valueOf(j), Long.valueOf(jLongValue)).booleanValue()) {
                            z = true;
                        }
                    }
                    z = !z;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.usa2.UsageStatisticPersistence$getStatisticRecords$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
                return Boolean.valueOf(z);
            }
        }), new ALambdaS79S1000000_28(tag, 0));
    }
}
