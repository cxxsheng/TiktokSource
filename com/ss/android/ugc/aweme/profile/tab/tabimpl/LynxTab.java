package com.ss.android.ugc.aweme.profile.tab.tabimpl;

import X.AbstractC19287710Rc;
import X.C10QZ;
import X.C19288010Rf;
import X.C19288110Rg;
import android.net.Uri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes33.dex */
public final class LynxTab implements IProfileTab {
    public static volatile LynxTab LIZIZ;
    public final String LIZ;

    public static LynxTab LIZ() {
        if (LIZIZ == null) {
            synchronized (LynxTab.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LynxTab();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean isProfileTabV3() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean shouldAddWhenInit(User user, IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final String tabName(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return "";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final int tabType() {
        return -1;
    }

    public LynxTab() {
    }

    public LynxTab(String str) {
        this();
        this.LIZ = str;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final AbstractC19287710Rc createFragment(IProfileTabManager profileTabManager) {
        String authority;
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        Uri uri = Uri.parse(this.LIZ);
        if (uri != null && (authority = uri.getAuthority()) != null && StringsKt__StringsJVMKt.startsWith$default(authority, "hunter_lynxview", false, 2, null)) {
            return new C19288010Rf();
        }
        String str = this.LIZ;
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://webcast_lynxview", false, 2, null)) {
            return new C19288110Rg();
        }
        return new C10QZ();
    }
}
