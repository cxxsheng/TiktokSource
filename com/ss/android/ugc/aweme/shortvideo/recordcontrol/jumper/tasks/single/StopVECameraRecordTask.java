package com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.single;

import X.AbstractC753930Tb2;
import X.C0R50;
import X.C0R51;
import X.C0R5R;
import X.C0R5Z;
import X.C0R93;
import X.C0RXM;
import X.C0T42;
import X.C1G59;
import X.InterfaceC687550QrG;
import X.InterfaceC694270R5a;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS28S0500000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StopVECameraRecordTask extends AbstractC753930Tb2 {
    public final Function0<InterfaceC687550QrG> a;
    public final RecordControlCoreComponent<?> b;
    public boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public StopVECameraRecordTask(Function0<? extends InterfaceC687550QrG> cameraApi, RecordControlCoreComponent<?> recordControlCoreComponent) {
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(recordControlCoreComponent, "recordControlCoreComponent");
        this.a = cameraApi;
        this.b = recordControlCoreComponent;
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0R5R) {
                if (next != null) {
                    C0R5R c0r5r = (C0R5R) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C0R50) {
                            if (next2 != null) {
                                C0R50 c0r50 = (C0R50) next2;
                                C0R5Z c0r5z = new C0R5Z(c0r5r);
                                if (!c0r5r.LIZJ) {
                                    InterfaceC694270R5a.LIZ.LIZ(this.a.invoke().l0(), new ALambdaS28S0500000_16(this, c0r5r, c0r5z, c0r50, nodeCallback, 6));
                                    if (c0r5r.LIZ) {
                                        C1G59.LIZJ(C0RXM.LIZIZ, "stopRecordAsyncWrapped | nodeName: StopVECameraRecordTask by isQuitGame}");
                                        this.b.X0(true);
                                        c0r5z.LIZ = true;
                                        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(c0r5z, false);
                                        this.c = true;
                                        return;
                                    }
                                    return;
                                }
                                C1G59.LIZJ(C0RXM.LIZIZ, "stopRecordAsyncWrapped | nodeName: StopVECameraRecordTask by isStoped}");
                                this.b.X0(true);
                                RecordControlCoreComponent<?> recordControlCoreComponent = this.b;
                                recordControlCoreComponent.f.post(new C0R51(recordControlCoreComponent));
                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(c0r5z, false);
                                this.c = true;
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.creativex.recorder.camera.api.StopRecordingCommandEvent");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.single.VideoRecordReadyStopTask.RecordPreStopParams");
    }
}
