package com.ss.android.ugc.aweme.feed.extend;

import X.C1328480kZ9;
import X.InterfaceC1659530tB6;
import X.InterfaceC1669210tQi;
import X.InterfaceC860503Hs;
import X.InterfaceC861103Hy;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class IExtendBusinessFeedComponent<A extends InterfaceC861103Hy, E extends InterfaceC860503Hs> extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    public A LJJZ() {
        return null;
    }

    public abstract Class<A> LJL();

    public abstract Class<E> LJLIL();

    public final List<E> LJLJI() {
        List<E> listLIZJ;
        Fragment fragment = getFragment();
        if (fragment == null || (listLIZJ = C1328480kZ9.LIZ(fragment).LIZJ((Class) this.l.getValue())) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onDestroy() {
        Fragment fragment;
        if (this.j.getValue() != null && (fragment = getFragment()) != null) {
            C1328480kZ9.LIZ(fragment).LIZ((Class) this.k.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IExtendBusinessFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 305));
        this.k = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 306));
        this.l = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 307));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onCreate(Bundle bundle) {
        Fragment fragment;
        super.onCreate(bundle);
        if (this.j.getValue() != null && (fragment = getFragment()) != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            Class cls = (Class) this.k.getValue();
            InterfaceC861103Hy interfaceC861103Hy = (InterfaceC861103Hy) this.j.getValue();
            Intrinsics.checkNotNull(interfaceC861103Hy);
            interfaceC1669210tQiLIZ.LJ(cls, interfaceC861103Hy);
        }
    }
}
