package com.ss.android.ugc.aweme.profile.cardentry.component;

import X.C1036120cxb;
import X.C19409410pt;
import X.C858703Ha;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.profile.cardentry.Event;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CardEntryInsertParamsAbility extends C1036120cxb {
    @Override // X.C1036120cxb
    public final void LIZIZ(C19409410pt context) {
        LiveData<Pair<Event, Map<String, Object>>> liveData;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZIZ(context);
        FragmentActivity fragmentActivity = context.LIZIZ;
        if (fragmentActivity != null && (liveData = context.LJIIJ) != null) {
            liveData.observe(fragmentActivity, new C858703Ha(new ALambdaS922S0100000_38(context, 659)));
        }
    }
}
