package com.tt.miniapp.audio.audiocontext;

import com.tt.miniapp.audio.report.StreamAudioReport;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes30.dex */
public /* synthetic */ class StreamAudio$buildTTVideoEngine$1$2 extends FunctionReferenceImpl implements Function6<Integer, Boolean, Integer, Integer, Integer, Integer, Unit> {
    public StreamAudio$buildTTVideoEngine$1$2(Object obj) {
        super(6, obj, StreamAudioReport.class, "reportAddAudio", "reportAddAudio(Ljava/lang/Integer;ZIIII)V", 0);
    }

    public final void invoke(Integer num, boolean z, int i, int i2, int i3, int i4) {
        ((StreamAudioReport) this.receiver).reportAddAudio(num, z, i, i2, i3, i4);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool, Integer num2, Integer num3, Integer num4, Integer num5) {
        invoke(num, bool.booleanValue(), num2.intValue(), num3.intValue(), num4.intValue(), num5.intValue());
        return Unit.INSTANCE;
    }
}
