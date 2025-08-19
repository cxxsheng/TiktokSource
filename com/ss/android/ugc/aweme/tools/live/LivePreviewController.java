package com.ss.android.ugc.aweme.tools.live;

import X.C1770480w43;
import X.C1G59;
import X.C530450KkS;
import X.InterfaceC687550QrG;
import X.InterfaceC694690R6q;
import X.InterfaceC694730R6u;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.vesdk.VECameraSettings;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LivePreviewController implements InterfaceC694730R6u, ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final InterfaceC694690R6q b;
    public final InterfaceC687550QrG c;
    public final Function1<Object, Unit> d;
    public final Function1<Object, Unit> e;
    public final AtomicBoolean f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13610m;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            realOnResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            realOnDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void realOnDestroy() {
        LJ().onDestroy();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CameraType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CameraType[] $VALUES;
        public static final CameraType Camera1;
        public static final CameraType Camera2;
        public static final CameraType Unknown;

        public static EnumEntries<CameraType> getEntries() {
            return $ENTRIES;
        }

        public static CameraType[] values() {
            return (CameraType[]) $VALUES.clone();
        }

        static {
            CameraType cameraType = new CameraType("Camera1", 0);
            Camera1 = cameraType;
            CameraType cameraType2 = new CameraType("Camera2", 1);
            Camera2 = cameraType2;
            CameraType cameraType3 = new CameraType("Unknown", 2);
            Unknown = cameraType3;
            CameraType[] cameraTypeArr = {cameraType, cameraType2, cameraType3};
            $VALUES = cameraTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cameraTypeArr);
        }

        public static CameraType valueOf(String str) {
            return (CameraType) Enum.valueOf(CameraType.class, str);
        }

        public CameraType(String str, int i) {
        }
    }

    @Override // X.InterfaceC694730R6u
    public final void LIZJ() {
        LJ().onFinishReleaseLiveCore("onCloseRecording", true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void realOnResume() {
        if (this.f13610m) {
            LJ().onResume();
        }
    }

    @Override // X.InterfaceC694730R6u
    public final void LIZ() {
        C1G59.LIZJ(C530450KkS.LIZIZ, "LivePreviewController:stopLivePreview");
        this.f.set(false);
        LJ().LIZIZ();
    }

    @Override // X.InterfaceC694730R6u
    public final void LIZLLL() {
        C1G59.LIZJ(C530450KkS.LIZIZ, "LivePreviewController:startLivePreview");
        this.f.set(true);
        LJ().LIZ();
    }

    @Override // X.InterfaceC694730R6u
    public final int getCameraType() {
        VECameraSettings.CAMERA_TYPE cameraType;
        int i;
        CameraType cameraType2;
        VECameraSettings vECameraSettings = this.c.l0().getCameraController().LLJJI().a;
        if (vECameraSettings != null) {
            cameraType = vECameraSettings.getCameraType();
        } else {
            cameraType = null;
        }
        if (cameraType == null) {
            i = -1;
        } else {
            i = C1770480w43.LIZIZ[cameraType.ordinal()];
        }
        if (i != -1) {
            if (i != 1 && i != 2) {
                cameraType2 = CameraType.Camera1;
            } else {
                cameraType2 = CameraType.Camera2;
            }
        } else {
            cameraType2 = CameraType.Unknown;
        }
        int i2 = C1770480w43.LIZ[cameraType2.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    return 2;
                }
                throw new NoWhenBranchMatchedException();
            }
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1776170wDE LJ() {
        /*
            r6 = this;
            X.0QrG r0 = r6.c
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r0.l0()
            com.ss.android.ugc.asve.recorder.camera.ICameraController r0 = r0.getCameraController()
            com.ss.android.vesdk.VECameraCapture r0 = r0.LLJJI()
            com.ss.android.vesdk.VECameraSettings r0 = r0.a
            r4 = 0
            if (r0 == 0) goto La4
            com.ss.android.vesdk.VECameraSettings$CAMERA_TYPE r0 = r0.getCameraType()
        L17:
            r2 = -1
            if (r0 != 0) goto L9a
            r0 = -1
        L1b:
            r5 = 2
            r3 = 1
            if (r0 == r2) goto L97
            if (r0 == r3) goto L94
            if (r0 == r5) goto L94
            com.ss.android.ugc.aweme.tools.live.LivePreviewController$CameraType r0 = com.ss.android.ugc.aweme.tools.live.LivePreviewController.CameraType.Camera1
        L25:
            int[] r1 = X.C1770480w43.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r2 = 0
            if (r1 == r3) goto L8b
            if (r1 == r5) goto L82
            r0 = 3
            if (r1 != r0) goto Laa
            X.0QrG r1 = r6.c
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.LivePreviewEnableCamera2Feature.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L79
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r1.l0()
            com.ss.android.ugc.asve.recorder.camera.ICameraController r0 = r0.getCameraController()
            com.ss.android.vesdk.VECameraCapture r0 = r0.LLJJI()
            com.ss.android.vesdk.VECameraSettings r0 = r0.a
            if (r0 == 0) goto L59
            com.ss.android.vesdk.VECameraSettings$CAMERA_TYPE r4 = r0.getCameraType()
        L59:
            com.ss.android.vesdk.VECameraSettings$CAMERA_TYPE r0 = com.ss.android.vesdk.VECameraSettings.CAMERA_TYPE.TYPE2
            if (r4 != r0) goto L79
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L79
            kotlin.Lazy r0 = r6.k
            java.lang.Object r1 = r0.getValue()
            X.0wDI r1 = (X.AbstractC1776210wDI) r1
        L6b:
            boolean r0 = r1 instanceof X.C1776180wDF
            if (r0 != 0) goto La7
            boolean r0 = r6.l
            if (r0 == 0) goto L78
            r1.LIZJ()
            r6.l = r2
        L78:
            return r1
        L79:
            kotlin.Lazy r0 = r6.j
            java.lang.Object r1 = r0.getValue()
            X.0wDI r1 = (X.AbstractC1776210wDI) r1
            goto L6b
        L82:
            kotlin.Lazy r0 = r6.i
            java.lang.Object r1 = r0.getValue()
            X.0wDI r1 = (X.AbstractC1776210wDI) r1
            goto L6b
        L8b:
            kotlin.Lazy r0 = r6.h
            java.lang.Object r1 = r0.getValue()
            X.0wDF r1 = (X.C1776180wDF) r1
            goto L6b
        L94:
            com.ss.android.ugc.aweme.tools.live.LivePreviewController$CameraType r0 = com.ss.android.ugc.aweme.tools.live.LivePreviewController.CameraType.Camera2
            goto L25
        L97:
            com.ss.android.ugc.aweme.tools.live.LivePreviewController$CameraType r0 = com.ss.android.ugc.aweme.tools.live.LivePreviewController.CameraType.Unknown
            goto L25
        L9a:
            int[] r1 = X.C1770480w43.LIZIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            goto L1b
        La4:
            r0 = r4
            goto L17
        La7:
            r6.l = r3
            return r1
        Laa:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.live.LivePreviewController.LJ():X.0wDE");
    }

    @Override // X.InterfaceC694730R6u
    public final void LIZIZ(boolean z) {
        this.f13610m = z;
    }

    public LivePreviewController(RecordLiveScene context, InterfaceC694690R6q liveModule, InterfaceC687550QrG cameraApiComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveModule, "liveModule");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        this.a = context;
        this.b = liveModule;
        this.c = cameraApiComponent;
        this.d = null;
        this.e = null;
        this.f = new AtomicBoolean(false);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1074));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(248));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 306));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 307));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 308));
        this.f13610m = true;
        context.getLifecycle().addObserver(this);
    }
}
