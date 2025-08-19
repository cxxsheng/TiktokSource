package com.ss.android.ugc.aweme.interest.tab.c2;

import X.C1B8J;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes6.dex */
public final class InterestMobComponent extends C1B8J {
    public ActivityStack.OnAppBackGroundListener b;
    public boolean c;

    @Override // X.C1B8J
    public final void onDestroy() {
        ActivityStack.removeAppBackGroundListener(this.b);
        this.b = null;
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        BuildersKt__Builders_commonKt.launch$default(LJIILIIL().LLJIJIL(), null, null, new InterestMobComponent$onCreate$1(this, null), 3, null);
        if (this.b == null) {
            ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.0LTP
                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppForeground() {
                }

                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppBackground() {
                    this.a.c = true;
                }
            };
            this.b = onAppBackGroundListener;
            ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
        }
    }
}
