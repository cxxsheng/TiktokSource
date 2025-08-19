package com.bytedance.sonic.permission;

import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.SonicService;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class SonicPermissionService implements SonicService {
    public abstract boolean isDevicesOccupied(int i, List<? extends SonicDeviceType> list);

    public abstract boolean requestGranted(List<? extends PermissionType> list);

    public abstract void requestPermission(List<? extends PermissionType> list, Function1<? super Boolean, Unit> function1);

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onDestroy() {
        SonicService.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onPause() {
        SonicService.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onResume() {
        SonicService.DefaultImpls.onResume(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onInit(SonicApp sonicApp) {
        Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
        SonicService.DefaultImpls.onInit(this, sonicApp);
    }
}
