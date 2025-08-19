package com.ss.android.ugc.aweme.simradar.lancet;

import android.content.Context;
import android.content.Intent;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class ReceiverLancet {
    public void onReceive(Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        Origin.callVoid();
    }
}
