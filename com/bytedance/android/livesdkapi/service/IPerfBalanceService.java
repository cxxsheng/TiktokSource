package com.bytedance.android.livesdkapi.service;

import X.InterfaceC282230Av4;
import X.InterfaceC282240Av5;
import com.bytedance.android.live.base.IService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes27.dex */
public interface IPerfBalanceService extends IService {
    float getHeartEffect();

    float getSpeedEffect();

    float getTimeEffect();

    boolean registerAtomicAbility(String str, String str2, InterfaceC282230Av4 interfaceC282230Av4);

    boolean registerAtomicAbility(String str, String str2, InterfaceC282240Av5 interfaceC282240Av5);

    void subscribePerfCode(Function2<? super Integer, ? super Integer, Unit> function2);

    void subscribeProcess(Function1<? super Integer, Unit> function1);

    void updateFastModePermission(int i);
}
