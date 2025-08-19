package com.bytedance.locallife.host.btm;

import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SaasPageFinder {
    public String LIZ;
    public Object LIZIZ;
    public View LIZJ;
    public Fragment LIZLLL;

    static {
        new Companion();
    }

    public final boolean isEmpty() {
        if (this.LIZIZ == null && this.LIZJ == null && this.LIZLLL == null && TextUtils.isEmpty(this.LIZ)) {
            return true;
        }
        return false;
    }

    public static final class Companion {
        public final SaasPageFinder via(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            SaasPageFinder saasPageFinder = new SaasPageFinder();
            saasPageFinder.LIZJ = view;
            return saasPageFinder;
        }

        public final SaasPageFinder via(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            SaasPageFinder saasPageFinder = new SaasPageFinder();
            saasPageFinder.LIZLLL = fragment;
            return saasPageFinder;
        }

        public final SaasPageFinder via(Object page) {
            Intrinsics.checkNotNullParameter(page, "page");
            SaasPageFinder saasPageFinder = new SaasPageFinder();
            saasPageFinder.LIZIZ = page;
            return saasPageFinder;
        }

        public final SaasPageFinder via(String btmPageId) {
            Intrinsics.checkNotNullParameter(btmPageId, "btmPageId");
            SaasPageFinder saasPageFinder = new SaasPageFinder();
            saasPageFinder.LIZ = btmPageId;
            return saasPageFinder;
        }
    }
}
