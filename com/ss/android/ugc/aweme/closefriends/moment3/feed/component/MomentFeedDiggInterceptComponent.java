package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C1402880mV9;
import X.C982903m4;
import X.InterfaceC1400690mRc;
import X.InterfaceC1659530tB6;
import android.view.MotionEvent;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurManager;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentFeedDiggInterceptComponent extends MomentBaseFeedComponent {
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentFeedDiggInterceptComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFeedDiggInterceptComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean WI(MotionEvent preUpEvent, MotionEvent curDownEvent) {
        InterfaceC1400690mRc value;
        C982903m4<InterfaceC1400690mRc> c982903m4Ek0;
        Intrinsics.checkNotNullParameter(preUpEvent, "preUpEvent");
        Intrinsics.checkNotNullParameter(curDownEvent, "curDownEvent");
        String str = GaussianBlurManager.LIZ;
        C1402880mV9 c1402880mV9LJJLI = LJJLI();
        if (c1402880mV9LJJLI != null && (c982903m4Ek0 = c1402880mV9LJJLI.Ek0()) != null) {
            value = c982903m4Ek0.getValue();
        } else {
            value = null;
        }
        if (GaussianBlurManager.LIZLLL(value)) {
            return true;
        }
        super.WI(preUpEvent, curDownEvent);
        return false;
    }
}
