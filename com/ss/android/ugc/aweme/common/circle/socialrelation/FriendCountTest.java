package com.ss.android.ugc.aweme.common.circle.socialrelation;

import X.C055D;
import X.C1DCZ;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FriendCountTest implements C055D {
    public static final FriendCountTest LIZ = new FriendCountTest();

    @Override // X.C055D
    public final String LIZ() {
        return "FriendCount";
    }

    @Override // X.C055D
    public final void LIZIZ(int i, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (i != 1) {
            if (i == 7) {
                C1DCZ.LIZIZ.LIZLLL().LIZ("debug_view").LIZ(lifecycleOwner, (FriendCountTest$trigger$1) new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.common.circle.socialrelation.FriendCountTest$trigger$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        int iIntValue = num.intValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("count change:");
                        sb.append(iIntValue);
                        StringBuilderCache.release(sb);
                        return Unit.INSTANCE;
                    }
                });
            }
        } else {
            int iIntValue = C1DCZ.LIZIZ.LIZLLL().LIZ("test").value().intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("内存读 朋友数，");
            sb.append(iIntValue);
            StringBuilderCache.release(sb);
        }
    }
}
