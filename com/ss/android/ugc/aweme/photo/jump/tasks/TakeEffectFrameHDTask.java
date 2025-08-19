package com.ss.android.ugc.aweme.photo.jump.tasks;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C1339120kqJ;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHdCloseCameraTimeout;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public final class TakeEffectFrameHDTask extends AbstractC753930Tb2 {
    public final ICameraController a;
    public final Function0<InterfaceC687550QrG> b;
    public final Function0<InterfaceC688630Qt0> c;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        InterfaceC687550QrG interfaceC687550QrGInvoke = this.b.invoke();
        if (interfaceC687550QrGInvoke != null) {
            interfaceC687550QrGInvoke.Y51(((Number) ToolsRecordTakePhotoHdCloseCameraTimeout.LIZ.getValue()).intValue());
        }
        InterfaceC688630Qt0 interfaceC688630Qt0Invoke = this.c.invoke();
        if (interfaceC688630Qt0Invoke != null) {
            interfaceC688630Qt0Invoke.ga(((Number) ToolsRecordTakePhotoHdCloseCameraTimeout.LIZ.getValue()).intValue());
        }
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "PhotoShoot", "TakeEffectFrameHDTask start pictureTake");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new TakeEffectFrameHDTask$run$1(this, nodeCallback, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TakeEffectFrameHDTask(ICameraController iCameraController, Function0<? extends InterfaceC687550QrG> cameraApi, Function0<? extends InterfaceC688630Qt0> stickerApi) {
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        this.a = iCameraController;
        this.b = cameraApi;
        this.c = stickerApi;
    }
}
