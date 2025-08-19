package com.ss.android.ugc.aweme.c2recommend.newarchitecture.card.presenter;

import X.AbstractC2204171B8i;
import X.C1BB9;
import X.C2205101BBx;
import X.C2205191BCg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.c2feed.exp.C2CardAnimCoveredOpt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;

/* loaded from: classes42.dex */
public final class CardShownOptPresenter extends AbstractC2204171B8i {
    public final List<String> a = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"0", ProfileManager.VERSION, "3"});
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 270));

    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        if (C2CardAnimCoveredOpt.LIZ() && this.a.contains(String.valueOf(C1BB9.LIZIZ(getCardContext().j)))) {
            ((C2205101BBx) this.b.getValue()).b.setValue(new C2205191BCg(getRootView(), getAweme(), String.valueOf(C1BB9.LIZIZ(getCardContext().j))));
        }
    }
}
