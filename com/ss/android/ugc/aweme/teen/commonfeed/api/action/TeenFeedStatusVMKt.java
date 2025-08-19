package com.ss.android.ugc.aweme.teen.commonfeed.api.action;

import androidx.lifecycle.LiveData;
import kotlin.Pair;

/* loaded from: classes45.dex */
public final class TeenFeedStatusVMKt {
    public static final boolean isInCleanMode(TeenFeedStatusVM teenFeedStatusVM) {
        LiveData<Pair<Integer, Boolean>> cleanModeEvent;
        Pair<Integer, Boolean> value;
        if (teenFeedStatusVM == null || (cleanModeEvent = teenFeedStatusVM.getCleanModeEvent()) == null || (value = cleanModeEvent.getValue()) == null || !value.getSecond().booleanValue()) {
            return false;
        }
        return true;
    }
}
