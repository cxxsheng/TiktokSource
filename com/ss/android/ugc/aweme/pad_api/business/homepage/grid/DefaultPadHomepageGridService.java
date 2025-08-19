package com.ss.android.ugc.aweme.pad_api.business.homepage.grid;

import X.C817380VvB;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DefaultPadHomepageGridService implements IPadHomepageGridService {
    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final void LIZ(Fragment fragment, String eventType, Function1 listener) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final boolean LIZJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final void LIZLLL(QContext qContext, Fragment fragment, String eventType, boolean z, Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final boolean LJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final C817380VvB LIZIZ(PadHomepageGridStyle gridStyle, int i, boolean z, Context context, BreakPointClass breakPointClass) {
        Intrinsics.checkNotNullParameter(gridStyle, "gridStyle");
        return new C817380VvB(0);
    }
}
