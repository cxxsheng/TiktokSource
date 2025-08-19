package com.ss.android.ugc.aweme.legoImp.task.privacydialogpreventbypass.service;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DefaultPreventBypassService implements IPreventBypassService {
    public static volatile DefaultPreventBypassService LIZ;

    public static DefaultPreventBypassService LIZ() {
        if (LIZ == null) {
            synchronized (DefaultPreventBypassService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultPreventBypassService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.privacydialogpreventbypass.service.IPreventBypassService
    public final void addExemptClass(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "set");
    }
}
