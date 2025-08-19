package com.bytedance.ug.sdk.luckycat.container;

import X.AbstractC1161020gD3;
import X.InterfaceC1161120gDD;
import com.bytedance.ies.bullet.service.base.init.TaskStyle;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;

/* loaded from: classes19.dex */
public final class LuckyCatBulletDogEnvWaitTask extends AbstractC1161020gD3 {
    @Override // X.AbstractC1161020gD3
    public final String LIZLLL() {
        return "LuckyCatBulletDogEnvWaitTask";
    }

    @Override // X.AbstractC1161020gD3
    public final TaskStyle LIZIZ() {
        return TaskStyle.Sync;
    }

    @Override // X.AbstractC1161020gD3
    public final Function1<InterfaceC1161120gDD, Unit> LIZ() {
        return AFLambdaS383S0000000_25.get$arr$(228);
    }

    @Override // X.AbstractC1161020gD3
    public final Boolean LIZJ() {
        boolean z;
        if (UgServiceMgr.get(ILuckyDogService.class) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
