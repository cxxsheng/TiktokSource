package com.ss.android.ugc.aweme.toolbar.optimize;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public final /* synthetic */ class OptimizedRecordToolbarCreator$buildComponentConf$componentConf$1 extends FunctionReferenceImpl implements Function2<Integer, Boolean, Integer> {
    public OptimizedRecordToolbarCreator$buildComponentConf$componentConf$1(Object obj) {
        super(2, obj, OptimizedRecordToolbarCreator.class, "calVisibleCount", "calVisibleCount(IZ)I", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Integer invoke(Integer num, Boolean bool) {
        return invoke(num.intValue(), bool.booleanValue());
    }

    public final Integer invoke(int i, boolean z) {
        OptimizedRecordToolbarCreator optimizedRecordToolbarCreator = (OptimizedRecordToolbarCreator) this.receiver;
        if (optimizedRecordToolbarCreator.LJIIIZ()) {
            i = UserPublishActiveness.INVALID_VALUE;
        } else if (!z) {
            int iLJI = optimizedRecordToolbarCreator.LJI();
            if (iLJI <= 2) {
                iLJI = 8;
            }
            if (i <= 0) {
                i = 0;
            } else if (i >= 3) {
                if (i <= iLJI) {
                    i--;
                } else {
                    i = iLJI;
                }
            }
        }
        return Integer.valueOf(i);
    }
}
