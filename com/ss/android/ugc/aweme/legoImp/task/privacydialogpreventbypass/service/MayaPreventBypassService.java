package com.ss.android.ugc.aweme.legoImp.task.privacydialogpreventbypass.service;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MayaPreventBypassService implements IPreventBypassService {
    @Override // com.ss.android.ugc.aweme.legoImp.task.privacydialogpreventbypass.service.IPreventBypassService
    public void addExemptClass(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "set");
        set.add("com.ss.android.ugc.aweme.account.business.login.DYLoginActivity");
        set.add("com.ss.android.ugc.aweme.login.DuoshanPreLoginActivity");
    }
}
