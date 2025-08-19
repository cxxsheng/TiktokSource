package com.ss.android.ugc.aweme.following.recent;

import X.C1115400f1T;
import X.C19456510xU;
import X.InterfaceC1659530tB6;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SpecialFollowChangedToastFeedComponent extends AutoNextBaseComponent {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f10222m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SpecialFollowChangedToastFeedComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecialFollowChangedToastFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Integer numValueOf;
        User author;
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            Integer num = this.f10222m;
            if (num != null && num.intValue() == 1 && (((author = currentAweme.getAuthor()) == null || author.specialFollowStatus != 1) && !this.l && Intrinsics.areEqual(this.k, "DOWN"))) {
                String string = LJJLIIJ().getString(R.string.__res_0x7f11326e, C1115400f1T.LIZ());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DuxToast.showText(LJJLIIJ(), string);
                C19456510xU.LIZIZ.LIZLLL(string);
                this.l = true;
            }
            User author2 = currentAweme.getAuthor();
            if (author2 != null) {
                numValueOf = Integer.valueOf(author2.specialFollowStatus);
            } else {
                numValueOf = null;
            }
            this.f10222m = numValueOf;
        }
    }
}
