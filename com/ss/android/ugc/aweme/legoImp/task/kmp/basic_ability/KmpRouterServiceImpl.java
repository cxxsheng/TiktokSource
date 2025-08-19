package com.ss.android.ugc.aweme.legoImp.task.kmp.basic_ability;

import com.bytedance.kmp.router.IRouterService;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* loaded from: classes12.dex */
public final class KmpRouterServiceImpl implements IRouterService {
    public static volatile KmpRouterServiceImpl LIZ;

    public static KmpRouterServiceImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (KmpRouterServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new KmpRouterServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.router.IRouterService
    public final void back() {
        ActivityStack.getTopActivity().finish();
    }
}
