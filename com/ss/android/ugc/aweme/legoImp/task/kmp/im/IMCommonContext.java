package com.ss.android.ugc.aweme.legoImp.task.kmp.im;

import com.bytedance.kmp.im.context.IIMCommonContext;

/* loaded from: classes12.dex */
public final class IMCommonContext implements IIMCommonContext {
    public static volatile IMCommonContext LIZ;

    public static IMCommonContext LJJLIIJ() {
        if (LIZ == null) {
            synchronized (IMCommonContext.class) {
                if (LIZ == null) {
                    LIZ = new IMCommonContext();
                }
            }
        }
        return LIZ;
    }
}
