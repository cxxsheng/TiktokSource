package com.ss.android.ugc.aweme.shortvideo.flowcontrol;

import X.C0R1H;
import X.C0R44;
import X.C0R45;
import X.C0R46;
import X.C0R4D;
import X.C1339120kqJ;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694010R4a;
import X.C694030R4c;
import X.C694040R4d;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC690800QwV;
import X.InterfaceC690810QwW;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootmode.RecordFlowControlShootMode;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class AwemeRecordFlowControlComponent extends LogicComponent<InterfaceC690800QwV> implements InterfaceC690800QwV, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final AwemeRecordFlowControlComponent b;
    public C0R44 c;
    public RecordFlowControlShootMode d;
    public final C680150QfK e;
    public final C680160QfL f;
    public Function6<? super Boolean, ? super String, ? super Float, ? super Boolean, ? super Boolean, ? super Integer, Unit> g;
    public RecordFlowControlShootMode h;
    public final Lazy i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        RecordFlowControlShootMode recordFlowControlShootMode = this.h;
        if (recordFlowControlShootMode != null) {
            ve1(recordFlowControlShootMode, false);
        }
    }

    public final C0R45 s0() {
        C0R44 c0r44 = this.c;
        if (c0r44 != null) {
            return c0r44.getContext();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AwemeRecordFlowControlComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AwemeRecordFlowControlComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InterfaceC687510QrC.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC687510QrC.class, new ALambdaS900S0100000_16(this, 481));
        }
        ((C0R1H) this.e.getValue(this, j[0])).IW().observe(this, new AObjectS286S0100000_16(this, 194));
        if (this.a.LIZLLL(C0R1H.class)) {
            whenReadyOrThrowInternal(this.a, C0R1H.class, new ALambdaS900S0100000_16(this, 482));
        }
    }

    @Override // X.InterfaceC690800QwV
    public final void ix(Function6<? super Boolean, ? super String, ? super Float, ? super Boolean, ? super Boolean, ? super Integer, Unit> shootScreenByPhotoModule) {
        Intrinsics.checkNotNullParameter(shootScreenByPhotoModule, "shootScreenByPhotoModule");
        this.g = shootScreenByPhotoModule;
    }

    public AwemeRecordFlowControlComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC692890Qzs.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 473));
    }

    @Override // X.InterfaceC690800QwV
    public final C0R4D JN(InterfaceC690810QwW event) {
        C692300Qyv c692300QyvIsRecording;
        C0R4D c0r4d;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C694040R4d) {
            C0R45 c0r45S0 = s0();
            if (c0r45S0 != null) {
                c0r45S0.LIZLLL = false;
            }
            RecordFlowControlShootMode recordFlowControlShootMode = this.d;
            if (recordFlowControlShootMode == RecordFlowControlShootMode.PHOTO || recordFlowControlShootMode == RecordFlowControlShootMode.LIVE_PHOTO) {
                ve1(RecordFlowControlShootMode.QUICK_VIDEO, true);
            }
        } else if (event instanceof C694010R4a) {
            C0R45 c0r45S02 = s0();
            if (c0r45S02 != null) {
                c0r45S02.LIZLLL = false;
            }
            if (this.d != RecordFlowControlShootMode.SPLIT_VIDEO && ((C0R1H) this.e.getValue(this, j[0])).l0().getMediaController().LJJIZ() / 1000 < 1000) {
                ve1(RecordFlowControlShootMode.PHOTO, true);
            }
        } else if (event instanceof C694030R4c) {
            C0R45 c0r45S03 = s0();
            if (c0r45S03 != null) {
                c0r45S03.LIZLLL = false;
            }
            if (this.d == RecordFlowControlShootMode.QUICK_VIDEO) {
                C680160QfL c680160QfL = this.f;
                KProperty<?>[] kPropertyArr = j;
                InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) c680160QfL.getValue(this, kPropertyArr[1]);
                if (interfaceC692890Qzs != null && (c692300QyvIsRecording = interfaceC692890Qzs.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording.getValue(), Boolean.TRUE)) {
                    long jLJJIZ = ((C0R1H) this.e.getValue(this, kPropertyArr[0])).l0().getMediaController().LJJIZ() / 1000;
                    if (1 <= jLJJIZ && jLJJIZ < 1000) {
                        ve1(RecordFlowControlShootMode.PHOTO, true);
                    }
                }
            }
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process event ");
        sb.append(event);
        sb.append(", currentMode ");
        sb.append(this.d);
        sb.append(", currentState ");
        C0R45 c0r45S04 = s0();
        C0R4D c0r4dLIZIZ = null;
        if (c0r45S04 != null) {
            c0r4d = c0r45S04.LIZIZ;
        } else {
            c0r4d = null;
        }
        sb.append(c0r4d);
        ToolsLogUtil.i(c1339120kqJ, "AwemeCameraFlowControlComponent", StringBuilderCache.release(sb));
        C0R44 c0r44 = this.c;
        if (c0r44 != null) {
            c0r4dLIZIZ = c0r44.LIZIZ(event, new ALambdaS900S0100000_16(this, 483));
        }
        C0R45 c0r45S05 = s0();
        if (c0r45S05 != null) {
            c0r45S05.LIZIZ = c0r4dLIZIZ;
        }
        return c0r4dLIZIZ;
    }

    @Override // X.InterfaceC690800QwV
    public final void ve1(RecordFlowControlShootMode shootMode, boolean z) {
        C0R46 c0r46;
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        if (!z) {
            this.h = shootMode;
        }
        C0R45 c0r45S0 = s0();
        if (c0r45S0 != null) {
            c0r45S0.LIZLLL = z;
        }
        C0R44 c0r44 = this.c;
        if (c0r44 != null) {
            c0r44.onExit();
        }
        Lazy lazy = (Lazy) ((Map) this.i.getValue()).get(shootMode);
        if (lazy != null && (c0r46 = (C0R46) lazy.getValue()) != null) {
            this.d = shootMode;
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change mode to ");
            sb.append(shootMode);
            ToolsLogUtil.i(c1339120kqJ, "AwemeCameraFlowControlComponent", StringBuilderCache.release(sb));
            this.c = c0r46;
            C0R45 c0r45S02 = s0();
            if (c0r45S02 != null) {
                c0r45S02.LIZLLL = z;
            }
            c0r46.LJII();
        }
    }
}
