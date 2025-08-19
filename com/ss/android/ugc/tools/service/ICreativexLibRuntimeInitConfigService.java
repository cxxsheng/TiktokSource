package com.ss.android.ugc.tools.service;

import X.C1FCZ;
import X.InterfaceC2313291Fa0;
import X.InterfaceC2313331Fa4;
import X.InterfaceC2314331Fbg;
import X.InterfaceC700950RUs;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public interface ICreativexLibRuntimeInitConfigService {
    Function1<InterfaceC2313291Fa0, Unit> getIAppLaunchHandlerBlock();

    Function1<InterfaceC700950RUs, Unit> getILogLaunchHandlerBlock();

    Function1<InterfaceC2313331Fa4, Unit> getIModelLaunchHandlerBlock();

    InterfaceC2314331Fbg getIPerformanceExperimentDepend();

    Function1<C1FCZ, Unit> getIStyleLaunchHandlerBlock();
}
