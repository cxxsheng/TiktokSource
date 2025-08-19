package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.cover;

import X.AbstractC2204171B8i;
import X.C2204461B9l;
import X.InterfaceC534800KrT;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.c2feed.helper.DataUtils;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2LightenResizeSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CoverLoadPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 189));
    public final boolean b = C2LightenResizeSetting.LIZ();
    public final WeakHashMap<Aweme, C2204461B9l> c = new WeakHashMap<>();
    public long d = -1;
    public final HashMap<String, Long> e = new HashMap<>();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(53));
    public int g = 1;

    public final SmartImageView LIZIZ() {
        return (SmartImageView) this.a.getValue();
    }

    public final String LIZ() {
        Lazy lazy = DataUtils.LIZ;
        return DataUtils.LIZJ(getPageContext().getScene().getValue());
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        super.onViewRecycled();
        final SmartImageView smartImageViewLIZIZ = LIZIZ();
        if (smartImageViewLIZIZ != null) {
            getPageContext().M70(new InterfaceC534800KrT(smartImageViewLIZIZ) { // from class: X.0L6f
                public final SmartImageView LIZ;

                public final int hashCode() {
                    return Objects.hash(this.LIZ);
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("CoverRecycleEvent:%s", this.LIZ);
                }

                {
                    Intrinsics.checkNotNullParameter(smartImageViewLIZIZ, "imageView");
                    this.LIZ = smartImageViewLIZIZ;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C541700L6f)) {
                        return false;
                    }
                    return CheckNpe.checkEqual(new Object[]{((C541700L6f) obj).LIZ}, new Object[]{this.LIZ});
                }
            }, IDispatcher.EventType.NONE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0375 A[Catch: all -> 0x03a0, TryCatch #0 {all -> 0x03a0, blocks: (B:125:0x0371, B:127:0x0375, B:129:0x037d, B:130:0x0383, B:133:0x038a, B:134:0x038e, B:136:0x0392, B:137:0x0396), top: B:226:0x0371 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0392 A[Catch: all -> 0x03a0, TryCatch #0 {all -> 0x03a0, blocks: (B:125:0x0371, B:127:0x0375, B:129:0x037d, B:130:0x0383, B:133:0x038a, B:134:0x038e, B:136:0x0392, B:137:0x0396), top: B:226:0x0371 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0485 A[PHI: r1
      0x0485: PHI (r1v28 java.lang.Integer) = (r1v27 java.lang.Integer), (r1v32 java.lang.Integer) binds: [B:177:0x0480, B:179:0x0483] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0513 A[PHI: r1
      0x0513: PHI (r1v20 java.lang.Integer) = (r1v19 java.lang.Integer), (r1v24 java.lang.Integer) binds: [B:207:0x050e, B:209:0x0511] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0542 A[PHI: r1
      0x0542: PHI (r1v23 java.lang.Integer) = (r1v20 java.lang.Integer), (r1v20 java.lang.Integer), (r1v24 java.lang.Integer) binds: [B:211:0x0517, B:213:0x0523, B:209:0x0511] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0544 A[PHI: r1
      0x0544: PHI (r1v31 java.lang.Integer) = (r1v28 java.lang.Integer), (r1v28 java.lang.Integer), (r1v32 java.lang.Integer) binds: [B:181:0x0489, B:183:0x0495, B:179:0x0483] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02dc  */
    @Override // X.AbstractC2204171B8i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(com.ss.android.ugc.aweme.feed.model.Aweme r32) {
        /*
            Method dump skipped, instructions count: 1373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.cover.CoverLoadPresenter.onBindData(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
