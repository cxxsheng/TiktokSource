package com.ss.android.ugc.aweme.plugin.xground.player.api.function.location;

import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* loaded from: classes4.dex */
public interface CloudGameLocationListener {
    void onRequestCurrentLocation(Function4<? super Integer, ? super CloudGameLocation, ? super String, ? super String, Unit> function4);
}
