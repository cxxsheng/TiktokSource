package com.ss.android.ugc.aweme.legou.biz.api;

import X.C1290040jZ9;
import X.InterfaceC1270430j3W;
import X.InterfaceC1292220jcf;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public interface ILegouColdStartLauncherService {
    InterfaceC1292220jcf getUndertakeMonitorHandler();

    boolean isFirstColdLaunch();

    boolean isRaceSuccess(C1290040jZ9 c1290040jZ9);

    InterfaceC1270430j3W materialAbAbility();

    String materialColdStartType();

    String materialCreativeType();

    void materialLaunch(Context context, Function0<Unit> function0);
}
