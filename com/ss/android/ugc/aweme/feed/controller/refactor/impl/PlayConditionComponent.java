package com.ss.android.ugc.aweme.feed.controller.refactor.impl;

import X.C1328480kZ9;
import X.C1670170tSG;
import X.C1679300tgz;
import X.InterfaceC1659530tB6;
import X.InterfaceC20106713f4;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayConditionComponent extends AbsFeedComponent {
    public static boolean k;
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayConditionComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC20106713f4.class, (C1679300tgz) this.j.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayConditionComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 298));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZIZ(InterfaceC20106713f4.class, (C1679300tgz) this.j.getValue());
        }
    }

    public static boolean LJL(Aweme aweme, String str) {
        AwemeStatus status;
        AwemeStatus status2;
        AwemeStatus status3;
        if (Intrinsics.areEqual(str, "recent_delete")) {
            if (aweme != null && (status2 = aweme.getStatus()) != null && status2.isDelete() && ((status3 = aweme.getStatus()) == null || status3.deleteStatus != 26)) {
                return true;
            }
        } else if (aweme != null && (status = aweme.getStatus()) != null && status.isDelete()) {
            return true;
        }
        return false;
    }

    public final boolean LJJZ(int i, Aweme aweme) {
        boolean zLJIILIIL = this.a.feedPlayerContext().LIZ.LJIILIIL();
        if (i == 1) {
            zLJIILIIL = true;
        }
        return C1670170tSG.LIZ(aweme, getFragment(), zLJIILIIL, LJJLIIJ(), getEventType());
    }
}
