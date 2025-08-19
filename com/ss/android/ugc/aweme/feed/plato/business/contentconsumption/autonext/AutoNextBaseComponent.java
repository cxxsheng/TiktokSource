package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class AutoNextBaseComponent extends AbsFeedComponent {
    public int j;
    public String k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onPageSelected(int i) {
        super.onPageSelected(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoNextBaseComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = -1;
        this.k = "NONE";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onPageScrollStateChanged(int i) {
        this.j = i;
        if (i == 0) {
            this.k = "NONE";
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onPageScrolled(int i, float f, int i2) {
        String str;
        if (this.j == 1) {
            if (i == LJJLIL() && f > 0.0f) {
                str = "DOWN";
            } else if (i < LJJLIL()) {
                str = "UP";
            } else {
                str = "NONE";
            }
            this.k = str;
        }
    }
}
