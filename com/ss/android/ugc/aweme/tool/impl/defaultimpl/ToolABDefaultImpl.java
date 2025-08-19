package com.ss.android.ugc.aweme.tool.impl.defaultimpl;

import com.ss.android.ugc.aweme.service.IToolAB;

/* loaded from: classes12.dex */
public final class ToolABDefaultImpl implements IToolAB {
    public static volatile ToolABDefaultImpl LIZ;

    public static ToolABDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (ToolABDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new ToolABDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IToolAB
    public final void showEntrance() {
    }

    @Override // com.ss.android.ugc.aweme.service.IToolAB
    public final void showPlusEntrance() {
    }
}
