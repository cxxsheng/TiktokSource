package com.ss.android.ugc.aweme.search.feedback;

import X.InterfaceC869950Xxm;
import X.InterfaceC887030YkE;
import android.content.Context;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.aweme.search.model.card.FeedbackData;
import com.ss.android.ugc.aweme.search.settings.SearchFeedbackTips;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class IFeedbackEntrance implements InterfaceC887030YkE {
    public final InterfaceC869950Xxm LIZ;

    public abstract boolean LIZJ();

    public abstract void LIZLLL(FeedbackData feedbackData);

    public IFeedbackEntrance(InterfaceC869950Xxm interfaceC869950Xxm) {
        this.LIZ = interfaceC869950Xxm;
    }

    public static final class Event extends BaseSearchMobEvent<Event> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Event(String event) {
            super(event);
            Intrinsics.checkNotNullParameter(event, "event");
        }
    }

    public boolean LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!SearchFeedbackTips.LIZ()) {
            return false;
        }
        return LIZJ();
    }
}
