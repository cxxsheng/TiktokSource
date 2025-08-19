package com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource;

import X.C0R4U;
import X.C0R4W;
import X.C0R4Y;
import X.C683600Qkt;
import X.C694010R4a;
import X.C694030R4c;
import X.InterfaceC690800QwV;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CameraShootSource {
    public static final /* synthetic */ int LJ = 0;
    public final ObjectContainer LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public final boolean LIZIZ() {
        if (((Boolean) this.LIZLLL.getValue()).booleanValue() && !this.LIZIZ.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        InterfaceC690800QwV interfaceC690800QwVLIZ;
        if (!((Boolean) this.LIZLLL.getValue()).booleanValue() || (interfaceC690800QwVLIZ = C683600Qkt.LIZ(this.LIZ)) == null) {
            return false;
        }
        interfaceC690800QwVLIZ.JN(C694010R4a.LIZ);
        return true;
    }

    public final boolean LIZLLL() {
        InterfaceC690800QwV interfaceC690800QwVLIZ;
        if (!LIZIZ() || (interfaceC690800QwVLIZ = C683600Qkt.LIZ(this.LIZ)) == null) {
            return false;
        }
        interfaceC690800QwVLIZ.JN(C0R4Y.LIZ);
        return true;
    }

    public final boolean LJ() {
        if (!LIZIZ()) {
            return false;
        }
        final String str = "VIEW_DISABLE";
        CreativeMonitorExperiment.LJII("tool_performance_press_record_button", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource$onRejected$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", "failed");
                creativeMobEvent.appendParam(MiPushCommandMessage.KEY_REASON, str);
                return Unit.INSTANCE;
            }
        });
        return true;
    }

    public final boolean LJFF() {
        InterfaceC690800QwV interfaceC690800QwV;
        if (!LIZIZ()) {
            return false;
        }
        ObjectContainer objectContainer = this.LIZ;
        if (objectContainer != null && (interfaceC690800QwV = (InterfaceC690800QwV) ObjectContainerExtensionsKt.LIZ(objectContainer, InterfaceC690800QwV.class)) != null) {
            interfaceC690800QwV.JN(C0R4U.LIZ);
            return true;
        }
        return true;
    }

    public final boolean LJI() {
        InterfaceC690800QwV interfaceC690800QwVLIZ;
        if (!LIZIZ() || (interfaceC690800QwVLIZ = C683600Qkt.LIZ(this.LIZ)) == null) {
            return false;
        }
        interfaceC690800QwVLIZ.JN(C694030R4c.LIZ);
        return true;
    }

    public final boolean LIZ(int i) {
        InterfaceC690800QwV interfaceC690800QwVLIZ;
        if (!LIZIZ() || (interfaceC690800QwVLIZ = C683600Qkt.LIZ(this.LIZ)) == null) {
            return false;
        }
        C0R4W c0r4w = C0R4W.LIZ;
        c0r4w.getClass();
        C0R4W.LIZIZ = i;
        interfaceC690800QwVLIZ.JN(c0r4w);
        return true;
    }

    public CameraShootSource(ObjectContainer diContainer, Function0<Boolean> filter) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.LIZ = diContainer;
        this.LIZIZ = filter;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 499));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    }
}
