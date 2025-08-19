package com.ss.android.ugc.aweme.lancet;

import android.content.Intent;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class PushCrashFixLancet {
    public void onHandleIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        Origin.callVoid();
    }
}
