package com.bytedance.livesdk.preview.enter;

import X.AbstractC921960ZzT;
import X.InterfaceC921980ZzV;
import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class EnterRoomManager {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(624));
    public AbstractC921960ZzT LIZIZ;

    public final ExecuteManager LIZ() {
        return new ExecuteManager(this);
    }

    public static final class ExecuteManager {
        public final EnterRoomManager LIZ;
        public final Lazy LIZIZ;

        public ExecuteManager(EnterRoomManager manager) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            this.LIZ = manager;
            this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(623));
        }

        public final void LIZIZ(InterfaceC921980ZzV processor) {
            Intrinsics.checkNotNullParameter(processor, "processor");
            ((List) this.LIZIZ.getValue()).add(processor);
        }

        public final boolean LIZ(AbstractC921960ZzT abstractC921960ZzT) {
            if (abstractC921960ZzT == null) {
                abstractC921960ZzT = this.LIZ.LIZIZ;
                if (abstractC921960ZzT != null) {
                    abstractC921960ZzT.LIZ = new Bundle();
                } else {
                    return false;
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(((Map) this.LIZ.LIZ.getValue()).values());
            arrayList.addAll((List) this.LIZIZ.getValue());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC921980ZzV interfaceC921980ZzV = (InterfaceC921980ZzV) it.next();
                interfaceC921980ZzV.LIZ(abstractC921960ZzT.LIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("deal with ");
                sb.append(interfaceC921980ZzV.tag());
                ALogger.i("EnterRoomManager", StringBuilderCache.release(sb));
            }
            abstractC921960ZzT.LIZ();
            return true;
        }
    }

    public final void LIZIZ(InterfaceC921980ZzV processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        ((Map) this.LIZ.getValue()).put(processor.tag(), processor);
    }
}
