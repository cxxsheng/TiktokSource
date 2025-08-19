package com.bytedance.creativex.camerakit.camera.session.builder;

import X.C0RA8;
import X.C704580Rdd;
import X.InterfaceC700340RSj;
import X.InterfaceC704660Rdl;
import com.bytedance.creativex.camerakit.camera.recorder.factory.IRecorderFactory;
import com.bytedance.creativex.camerakit.camera.recorder.lifecycle.IPlatformLifecycleObserverFactory;
import com.bytedance.creativex.camerakit.camera.session.context.CaptureGlobalContext;
import java.lang.Enum;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public interface ICaptureServiceBuilder<KEY extends Enum<KEY>> {
    void LIZ(Function1<? super CaptureGlobalContext, Unit> function1);

    void LIZIZ(C0RA8<KEY> c0ra8, boolean z, Function1<? super C704580Rdd, ? extends InterfaceC700340RSj<KEY>> function1, Function1<? super IStrategicalContextBuilder<KEY>, Unit> function12);

    void LIZJ(Function0<? extends InterfaceC704660Rdl<KEY>> function0);

    void lifecycleObserverFactory(Function0<? extends IPlatformLifecycleObserverFactory> function0);

    void recorderFactory(Function0<? extends IRecorderFactory> function0);
}
