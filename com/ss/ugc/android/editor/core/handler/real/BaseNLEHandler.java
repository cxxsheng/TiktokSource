package com.ss.ugc.android.editor.core.handler.real;

import X.C0SHX;
import X.C0SHZ;
import X.C722920SHf;
import X.InterfaceC723030SHq;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class BaseNLEHandler {
    public final C0SHZ a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final TransmitHandler e;
    public final InterfaceC723030SHq f;

    public final NLETrack LJJLIIIJ() {
        return this.a.getSelectedTrack();
    }

    public final NLETrackSlot LJJLIIIJILLIZJL() {
        return this.a.getSelectedTrackSlot();
    }

    public final NLEModel LJJIIJZLJL() {
        return (NLEModel) this.b.getValue();
    }

    public final NLETrack LJJLI() {
        return (NLETrack) C722920SHf.LJIILIIL(this.a, "selected_video_cover_track");
    }

    public final NLETrackSlot LJJLIIIIJ() {
        return (NLETrackSlot) C722920SHf.LJIILIIL(this.a, "selected_video_cover_track_slot");
    }

    public BaseNLEHandler(C0SHZ editorContext) {
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        this.a = editorContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1378));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1377));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1379));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseNLEHandler_<init>_mainHandler");
        this.e = transmitHandler;
        this.f = editorContext.getPlayer();
    }

    public final void LJJL(CommitLevel commitLevel, String str) {
        if (commitLevel != null) {
            int i = C0SHX.LIZ[commitLevel.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                } else {
                    C722920SHf.LJI(this.a, str);
                    return;
                }
            }
            C722920SHf.LJ(this.a);
        }
    }
}
