package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentFeedInsertComponentFactory extends BaseMomentComponentFactory {
    public static volatile MomentFeedInsertComponentFactory a;

    public static MomentFeedInsertComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (MomentFeedInsertComponentFactory.class) {
                if (a == null) {
                    a = new MomentFeedInsertComponentFactory();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentComponentFactory, com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "MomentFeedInsertComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MomentFeedInsertComponent(context);
    }
}
