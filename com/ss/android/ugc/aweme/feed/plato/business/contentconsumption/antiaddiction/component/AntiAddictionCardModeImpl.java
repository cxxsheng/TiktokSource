package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.component;

import X.C03VX;
import X.C787702vg;
import X.C8232033j;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.common.pure_card.PureCardModeContributor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AntiAddictionCardModeImpl implements PureCardModeContributor {
    public static volatile AntiAddictionCardModeImpl a;

    public static AntiAddictionCardModeImpl LJJIIJ() {
        if (a == null) {
            synchronized (AntiAddictionCardModeImpl.class) {
                if (a == null) {
                    a = new AntiAddictionCardModeImpl();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.pure_card.PureCardModeContributor
    public final C8232033j wd(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C8232033j c8232033j = new C8232033j();
        c8232033j.LIZ = true;
        return c8232033j;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.pure_card.PureCardModeContributor
    public final boolean vd(Aweme aweme, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return C03VX.LIZ(aweme);
    }
}
