package com.bytedance.creativex.litecam;

import X.C1763800vtH;
import X.C1769810w2y;
import X.InterfaceC1763150vsE;
import X.InterfaceC1764440vuJ;
import X.InterfaceC1764610vua;
import X.InterfaceC1764730vum;
import X.InterfaceC1768580w0z;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creativex.litecam.LiteCamRecorderCallbackRegistry;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VERecorder;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LiteCamRecorderCallbackRegistry implements InterfaceC1768580w0z, ByteXGenericLifecycleObserver {
    public final VERecorder a;
    public final InterfaceC1764730vum b;
    public final Function0<Boolean> c;
    public final Function0<InterfaceC1764610vua> d;
    public final Lazy e;
    public final CopyOnWriteArraySet<Function4<Integer, Integer, String, VERecorder, Unit>> f;
    public final Function4<Integer, Integer, String, VERecorder, Unit> g;
    public final C1763800vtH h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC1768580w0z
    public final void LIZIZ() {
        VERecorder vERecorder = this.a;
        vERecorder.LIZIZ.addRecorderStateListener(new InterfaceC1763150vsE() { // from class: X.0vuX
            @Override // X.InterfaceC1763140vsD
            public final void LIZIZ(boolean z) {
                LiteCamRecorderCallbackRegistry liteCamRecorderCallbackRegistry = this.LIZ;
                if (!liteCamRecorderCallbackRegistry.c.invoke().booleanValue()) {
                    Iterator it = ((CopyOnWriteArrayList) liteCamRecorderCallbackRegistry.e.getValue()).iterator();
                    while (it.hasNext()) {
                        InterfaceC1764440vuJ interfaceC1764440vuJ = (InterfaceC1764440vuJ) it.next();
                        if (liteCamRecorderCallbackRegistry.b.LJIIL().invoke().booleanValue()) {
                            interfaceC1764440vuJ.LIZ(!z ? 1 : 0);
                        } else {
                            interfaceC1764440vuJ.LIZ(z ? 1 : 0);
                        }
                    }
                }
            }

            @Override // X.InterfaceC1763140vsD
            public final void LIZJ(int i, String str) {
                LiteCamRecorderCallbackRegistry liteCamRecorderCallbackRegistry = this.LIZ;
                if (!liteCamRecorderCallbackRegistry.c.invoke().booleanValue()) {
                    Iterator it = ((CopyOnWriteArrayList) liteCamRecorderCallbackRegistry.e.getValue()).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1764440vuJ) it.next()).LIZIZ(i);
                    }
                }
            }

            @Override // X.InterfaceC1763150vsE
            public final void onInfo(int i, int i2, String str) {
                LiteCamRecorderCallbackRegistry liteCamRecorderCallbackRegistry = this.LIZ;
                boolean zBooleanValue = liteCamRecorderCallbackRegistry.c.invoke().booleanValue();
                if (i != 1000) {
                    if (i == 1001) {
                        liteCamRecorderCallbackRegistry.d.invoke().LJIIIZ();
                    }
                } else {
                    if (zBooleanValue) {
                        liteCamRecorderCallbackRegistry.b.LJIIJ();
                    }
                    liteCamRecorderCallbackRegistry.d.invoke().LIZ();
                }
                if (!zBooleanValue) {
                    if (i != 1040) {
                    }
                    liteCamRecorderCallbackRegistry.g.invoke(Integer.valueOf(i), Integer.valueOf(i2), str, liteCamRecorderCallbackRegistry.a);
                }
            }
        });
    }

    @Override // X.InterfaceC1768580w0z
    public final void LIZLLL(Function4<? super Integer, ? super Integer, ? super String, ? super VERecorder, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f.remove(callback);
    }

    @Override // X.InterfaceC1768580w0z
    public final void LJFF(Function4<? super Integer, ? super Integer, ? super String, ? super VERecorder, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f.add(callback);
    }

    @Override // X.InterfaceC1768580w0z
    public final void LIZ(InterfaceC1764440vuJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.e.getValue()).add(listener);
    }

    @Override // X.InterfaceC1768580w0z
    public final void LIZJ(C1769810w2y listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1763800vtH c1763800vtH = this.h;
        c1763800vtH.getClass();
        c1763800vtH.LIZJ.remove(listener);
        if (c1763800vtH.LIZJ.isEmpty()) {
            c1763800vtH.LIZ.LIZIZ.setOnInfoListener(null);
        }
    }

    @Override // X.InterfaceC1768580w0z
    public final void LJ(C1769810w2y listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1763800vtH c1763800vtH = this.h;
        c1763800vtH.getClass();
        if (c1763800vtH.LIZJ.isEmpty()) {
            c1763800vtH.LIZ.LIZIZ.setOnInfoListener(c1763800vtH);
        }
        c1763800vtH.LIZJ.add(listener);
    }

    @Override // X.InterfaceC1768580w0z
    public final void LJI(InterfaceC1764440vuJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.e.getValue()).remove(listener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiteCamRecorderCallbackRegistry(final VERecorder recorder, InterfaceC1764730vum recorderContext, final Function0<Boolean> interceptCallbacks, Function0<? extends InterfaceC1764610vua> renderPipelineProvider) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(interceptCallbacks, "interceptCallbacks");
        Intrinsics.checkNotNullParameter(renderPipelineProvider, "renderPipelineProvider");
        this.a = recorder;
        this.b = recorderContext;
        this.c = interceptCallbacks;
        this.d = renderPipelineProvider;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(53));
        this.f = new CopyOnWriteArraySet<>();
        this.g = new Function4<Integer, Integer, String, VERecorder, Unit>() { // from class: com.bytedance.creativex.litecam.LiteCamRecorderCallbackRegistry$externalOnInfoCallback$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, String str, VERecorder vERecorder) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                String str2 = str;
                VERecorder recorder2 = vERecorder;
                Intrinsics.checkNotNullParameter(recorder2, "recorder");
                Iterator<Function4<Integer, Integer, String, VERecorder, Unit>> it = this.this$0.f.iterator();
                while (it.hasNext()) {
                    it.next().invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), str2, recorder2);
                }
                return Unit.INSTANCE;
            }
        };
        this.h = new C1763800vtH(recorder, interceptCallbacks);
        new VECommonCallback(recorder, interceptCallbacks) { // from class: X.0vtD
            public final Function0<Boolean> LIZ;
            public final CopyOnWriteArrayList<VECommonCallback> LIZIZ;

            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            {
                Intrinsics.checkNotNullParameter(recorder, "recorder");
                Intrinsics.checkNotNullParameter(interceptCallbacks, "interceptCallbacks");
                this.LIZ = interceptCallbacks;
                this.LIZIZ = new CopyOnWriteArrayList<>();
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                if (this.LIZ.invoke().booleanValue()) {
                    return;
                }
                Iterator<VECommonCallback> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onCallback(i, i2, f, str);
                }
            }
        };
    }
}
