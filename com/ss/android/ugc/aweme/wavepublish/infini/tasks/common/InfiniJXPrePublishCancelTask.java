package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.AbstractC745160T4t;
import X.AbstractC753930Tb2;
import X.C0G5Q;
import X.C0R93;
import X.C0T42;
import X.C0T4Z;
import X.C0T5N;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniJXPrePublishCancelTask extends AbstractC753930Tb2 {
    public VideoCreation a;
    public C0T5N b;

    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        VideoCreation videoCreation;
        String materialId;
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0T5N c0t5n = this.b;
        if (c0t5n != null && !c0t5n.LIZ && (videoCreation = this.a) != null && (materialId = videoCreation.getMaterialId()) != null) {
            C0G5Q.LIZ(materialId, AFLambdaS375S0000000_18.get$arr$(345), AFLambdaS375S0000000_18.get$arr$(346));
        }
        super.LIZ(cause, callback);
        return false;
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Object obj;
        Object next;
        VideoCreation videoCreation;
        Object next2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0T4Z) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0T4Z)) {
            next = null;
        }
        C0T4Z c0t4z = (C0T4Z) next;
        if (c0t4z != null) {
            videoCreation = c0t4z.LIZ;
        } else {
            videoCreation = null;
        }
        this.a = videoCreation;
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0T5N) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof C0T5N) {
            obj = next2;
        }
        C0T5N c0t5n = (C0T5N) obj;
        this.b = c0t5n;
        if (c0t5n != null) {
            c0t5n.LIZIZ(new ALambdaS849S0100000_18(nodeCallback, 920));
        }
    }
}
