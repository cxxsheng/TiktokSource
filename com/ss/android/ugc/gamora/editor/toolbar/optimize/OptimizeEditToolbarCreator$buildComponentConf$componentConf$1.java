package com.ss.android.ugc.gamora.editor.toolbar.optimize;

import X.C721840SDb;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.toolbar.ToolbarOptimizeEditMaxItemCount;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public final /* synthetic */ class OptimizeEditToolbarCreator$buildComponentConf$componentConf$1 extends FunctionReferenceImpl implements Function2<Integer, Boolean, Integer> {
    public OptimizeEditToolbarCreator$buildComponentConf$componentConf$1(Object obj) {
        super(2, obj, C721840SDb.class, "calVisibleCount", "calVisibleCount(IZ)I", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Integer invoke(Integer num, Boolean bool) {
        return invoke(num.intValue(), bool.booleanValue());
    }

    public final Integer invoke(int i, boolean z) {
        int iLIZ;
        this.receiver.getClass();
        if (!C721840SDb.LIZJ) {
            i = UserPublishActiveness.INVALID_VALUE;
        } else if (!z) {
            if (ToolbarOptimizeEditMaxItemCount.LIZ() <= 2) {
                iLIZ = 8;
            } else {
                iLIZ = ToolbarOptimizeEditMaxItemCount.LIZ();
            }
            if (i <= 0) {
                i = 0;
            } else if (i >= 3) {
                if (i <= iLIZ) {
                    i--;
                } else {
                    i = iLIZ;
                }
            }
        }
        return Integer.valueOf(i);
    }
}
