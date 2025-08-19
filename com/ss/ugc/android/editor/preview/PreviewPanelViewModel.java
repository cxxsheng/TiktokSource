package com.ss.ugc.android.editor.preview;

import X.C01I9;
import X.C730210Sds;
import X.C730340Se5;
import X.InterfaceC730200Sdr;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.editor.preview.material.coordinate.CoordinateRotateMode;
import com.ss.ugc.android.editor.preview.material.coordinate.CoordinateXTypeEnum;
import com.ss.ugc.android.editor.preview.material.coordinate.CoordinateYTypeEnum;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PreviewPanelViewModel extends ViewModel {
    public final MutableLiveData<NLEModel> a = new MutableLiveData<>();
    public final MutableLiveData<Long> b = new MutableLiveData<>();
    public final MutableLiveData<Pair<Float, Float>> c;
    public final MutableLiveData<Pair<Float, Float>> d;
    public C01I9 e;
    public final MutableLiveData<Pair<Float, Float>> f;
    public final MutableLiveData<Unit> g;
    public final MutableLiveData h;
    public final MutableLiveData<Triple<NLETrack, NLETrackSlot, Integer>> i;
    public final MutableLiveData j;
    public NLEEditor k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f14141m;
    public boolean n;
    public Integer o;
    public Integer p;
    public final TransmitHandler q;
    public long r;

    public final void al1() {
        NLEEditor nLEEditor = this.k;
        if (nLEEditor != null) {
            QmiHandler.removeCallbacksAndMessages2(this.q, null);
            nLEEditor.LJIILL("only_update_preview_panel", "FALSE");
            NLEEditor nLEEditor2 = this.k;
            if (nLEEditor2 != null) {
                nLEEditor2.LIZJ();
            }
        }
    }

    public PreviewPanelViewModel() {
        MutableLiveData<Pair<Float, Float>> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        this.f = new MutableLiveData<>();
        MutableLiveData<Unit> mutableLiveData2 = new MutableLiveData<>();
        this.g = mutableLiveData2;
        this.h = mutableLiveData2;
        MutableLiveData<Triple<NLETrack, NLETrackSlot, Integer>> mutableLiveData3 = new MutableLiveData<>();
        this.i = mutableLiveData3;
        this.j = mutableLiveData3;
        this.o = 0;
        this.p = 0;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreviewPanelViewModel_<init>_handler");
        this.q = transmitHandler;
    }

    public final void el1(Triple<? extends NLETrack, ? extends NLETrackSlot, Integer> triple) {
        this.i.setValue(triple);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yk1(android.view.View r5) {
        /*
            r4 = this;
            java.lang.String r0 = "viewParent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            androidx.lifecycle.MutableLiveData<com.bytedance.ies.nle.editor_jni.NLEModel> r0 = r4.a
            java.lang.Object r0 = r0.getValue()
            com.bytedance.ies.nle.editor_jni.NLEModel r0 = (com.bytedance.ies.nle.editor_jni.NLEModel) r0
            if (r0 == 0) goto L61
            float r2 = r0.LJJJJLI()
        L13:
            X.01I9 r3 = new X.01I9
            int r1 = r5.getMeasuredWidth()
            int r0 = r5.getMeasuredHeight()
            r3.<init>(r1, r0, r2)
            r4.e = r3
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Float, java.lang.Float>> r0 = r4.f
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L52
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Float, java.lang.Float>> r0 = r4.f
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L50
            java.lang.Object r1 = r0.getFirst()
            java.lang.Float r1 = (java.lang.Float) r1
        L3a:
            r0 = 0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L52
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Float, java.lang.Float>> r0 = r4.f
            java.lang.Object r1 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
        L4a:
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Float, java.lang.Float>> r0 = r4.c
            r0.setValue(r1)
            return
        L50:
            r1 = 0
            goto L3a
        L52:
            int r0 = r5.getMeasuredWidth()
            float r1 = (float) r0
            int r0 = r5.getMeasuredHeight()
            float r0 = (float) r0
            kotlin.Pair r1 = Zk1(r2, r1, r0)
            goto L4a
        L61:
            r2 = 1058013184(0x3f100000, float:0.5625)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.preview.PreviewPanelViewModel.Yk1(android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Float, java.lang.Float> cl1(android.view.View r4) {
        /*
            r3 = this;
            java.lang.String r0 = "viewParent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Float, java.lang.Float>> r0 = r3.d
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            androidx.lifecycle.MutableLiveData<com.bytedance.ies.nle.editor_jni.NLEModel> r0 = r3.a
            java.lang.Object r0 = r0.getValue()
            com.bytedance.ies.nle.editor_jni.NLEModel r0 = (com.bytedance.ies.nle.editor_jni.NLEModel) r0
            if (r0 == 0) goto L5f
            float r2 = r0.LJJJJLI()
        L1e:
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Float, java.lang.Float>> r0 = r3.f
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L50
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Float, java.lang.Float>> r0 = r3.f
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L4e
            java.lang.Object r1 = r0.getFirst()
            java.lang.Float r1 = (java.lang.Float) r1
        L36:
            r0 = 0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L50
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Float, java.lang.Float>> r0 = r3.f
            java.lang.Object r1 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            kotlin.Pair r1 = (kotlin.Pair) r1
        L48:
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Float, java.lang.Float>> r0 = r3.c
            r0.setValue(r1)
            return r1
        L4e:
            r1 = 0
            goto L36
        L50:
            int r0 = r4.getMeasuredWidth()
            float r1 = (float) r0
            int r0 = r4.getMeasuredHeight()
            float r0 = (float) r0
            kotlin.Pair r1 = Zk1(r2, r1, r0)
            goto L48
        L5f:
            r2 = 1058013184(0x3f100000, float:0.5625)
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.preview.PreviewPanelViewModel.cl1(android.view.View):kotlin.Pair");
    }

    public static Pair Zk1(float f, float f2, float f3) {
        float f4 = f2 / f3;
        Float fValueOf = Float.valueOf(1280.0f);
        Float fValueOf2 = Float.valueOf(720.0f);
        if (f4 > f) {
            float f5 = f * f3;
            if (!Float.isInfinite(f5) && !Float.isNaN(f5) && !Float.isInfinite(f3) && !Float.isNaN(f3)) {
                return new Pair(Float.valueOf(f5), Float.valueOf(f3));
            }
            return new Pair(fValueOf2, fValueOf);
        }
        float f6 = f2 / f;
        if (!Float.isInfinite(f2) && !Float.isNaN(f2) && !Float.isInfinite(f6) && !Float.isNaN(f6)) {
            return new Pair(Float.valueOf(f2), Float.valueOf(f6));
        }
        return new Pair(fValueOf2, fValueOf);
    }

    public static void bl1(PreviewPanelViewModel previewPanelViewModel, final NLEEditor nleEditor, final Function0 function0) {
        previewPanelViewModel.getClass();
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        if (previewPanelViewModel.r == 0) {
            previewPanelViewModel.r = SystemClock.elapsedRealtime();
            function0.invoke();
            nleEditor.LIZJ();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - previewPanelViewModel.r;
        if (j < 0) {
            return;
        }
        long j2 = 16;
        if (j >= j2) {
            previewPanelViewModel.r = jElapsedRealtime;
            function0.invoke();
            nleEditor.LIZJ();
        } else {
            previewPanelViewModel.r = (jElapsedRealtime + j2) - j;
            final Function0 function02 = null;
            previewPanelViewModel.q.postDelayed(new Runnable() { // from class: X.0Rqu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                    nleEditor.LIZJ();
                    Function0<Unit> function04 = function02;
                    if (function04 != null) {
                        function04.invoke();
                    }
                }
            }, j2 - j);
        }
    }

    public final C730210Sds dl1(InterfaceC730200Sdr material, View view, NLETrackSlot nLETrackSlot) {
        Float fValueOf;
        float fLJIIL;
        float fLJIILIIL;
        float fLJIIIZ;
        Intrinsics.checkNotNullParameter(material, "material");
        NLEModel value = this.a.getValue();
        if (value != null) {
            fValueOf = Float.valueOf(value.LJJJJLI());
        } else {
            fValueOf = null;
        }
        if (nLETrackSlot == null || view == null || fValueOf == null) {
            return null;
        }
        Intrinsics.areEqual(fValueOf, 0.0f);
        Pair<Float, Float> pairCl1 = cl1(view);
        float fFloatValue = pairCl1.getFirst().floatValue();
        float fFloatValue2 = pairCl1.getSecond().floatValue();
        if (material.LJIJJLI() == CoordinateXTypeEnum.RIGHT) {
            fLJIIL = nLETrackSlot.LJIIL();
        } else {
            fLJIIL = -nLETrackSlot.LJIIL();
        }
        if (material.LJIILIIL() == CoordinateYTypeEnum.DOWN) {
            fLJIILIIL = nLETrackSlot.LJIILIIL();
        } else {
            fLJIILIIL = -nLETrackSlot.LJIILIIL();
        }
        float fLJJIFFI = ((fFloatValue * fLJIIL) / material.LJJIFFI()) + (view.getMeasuredWidth() * 0.5f);
        float fLJJIFFI2 = ((fFloatValue2 * fLJIILIIL) / material.LJJIFFI()) + (view.getMeasuredHeight() * 0.5f);
        Pair<Float, Float> pairLJII = material.LJII(nLETrackSlot);
        if (material.LJIIJ() == CoordinateRotateMode.ANTICLOCKWISE) {
            fLJIIIZ = -nLETrackSlot.LJIIIZ();
        } else {
            fLJIIIZ = nLETrackSlot.LJIIIZ();
        }
        return new C730210Sds(pairLJII.getFirst().floatValue() * nLETrackSlot.LJIIJ(), pairLJII.getSecond().floatValue() * nLETrackSlot.LJIIJ(), fLJJIFFI, fLJJIFFI2, (int) fLJIIIZ);
    }

    public final void fl1(NLETrackSlot slot, int i, RefreshLevel commitNleModel, boolean z, Function0<Unit> function0) {
        NLEModel nLEModelLJIIIZ;
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(commitNleModel, "commitNleModel");
        NLEEditor nLEEditor = this.k;
        if (nLEEditor != null) {
            slot.LJJIJIL((slot.LJIIIZ() + i) % 360.0f);
            int i2 = C730340Se5.LIZ[commitNleModel.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        if (z) {
                            bl1(this, nLEEditor, new ALambdaS848S0100000_17(function0, (Function0<Unit>) 1384));
                            return;
                        }
                        if (function0 != null) {
                            function0.invoke();
                        }
                        nLEEditor.LIZJ();
                        return;
                    }
                    return;
                }
                nLEEditor.LJIILL("only_update_preview_panel", "TRUE");
                if (z) {
                    bl1(this, nLEEditor, new ALambdaS848S0100000_17(function0, (Function0<Unit>) 1383));
                    return;
                }
                if (function0 != null) {
                    function0.invoke();
                }
                nLEEditor.LIZJ();
                return;
            }
            MutableLiveData<NLEModel> mutableLiveData = this.a;
            NLEEditor nLEEditor2 = this.k;
            if (nLEEditor2 != null) {
                nLEModelLJIIIZ = nLEEditor2.LJIIIZ();
            } else {
                nLEModelLJIIIZ = null;
            }
            mutableLiveData.setValue(nLEModelLJIIIZ);
        }
    }

    public final void gl1(NLETrackSlot slot, float f, RefreshLevel commitNleModel, boolean z, Function0<Unit> function0) {
        NLEModel nLEModelLJIIIZ;
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(commitNleModel, "commitNleModel");
        NLEEditor nLEEditor = this.k;
        if (nLEEditor != null) {
            slot.LJJIJL(slot.LJIIJ() * f);
            int i = C730340Se5.LIZ[commitNleModel.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (z) {
                            bl1(this, nLEEditor, new ALambdaS848S0100000_17(function0, (Function0<Unit>) 1386));
                            return;
                        }
                        if (function0 != null) {
                            function0.invoke();
                        }
                        nLEEditor.LIZJ();
                        return;
                    }
                    return;
                }
                nLEEditor.LJIILL("only_update_preview_panel", "TRUE");
                if (z) {
                    bl1(this, nLEEditor, new ALambdaS848S0100000_17(function0, (Function0<Unit>) 1385));
                    return;
                }
                if (function0 != null) {
                    function0.invoke();
                }
                nLEEditor.LIZJ();
                return;
            }
            MutableLiveData<NLEModel> mutableLiveData = this.a;
            NLEEditor nLEEditor2 = this.k;
            if (nLEEditor2 != null) {
                nLEModelLJIIIZ = nLEEditor2.LJIIIZ();
            } else {
                nLEModelLJIIIZ = null;
            }
            mutableLiveData.setValue(nLEModelLJIIIZ);
        }
    }

    public final void hl1(NLETrackSlot slot, float f, float f2, RefreshLevel commitNleModel, boolean z, Function0<Unit> function0) {
        NLEModel nLEModelLJIIIZ;
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(commitNleModel, "commitNleModel");
        NLEEditor nLEEditor = this.k;
        if (nLEEditor != null) {
            slot.LJJIL(slot.LJIIL() + f);
            slot.LJJIZ(slot.LJIILIIL() + f2);
            int i = C730340Se5.LIZ[commitNleModel.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (z) {
                            bl1(this, nLEEditor, new ALambdaS848S0100000_17(function0, (Function0<Unit>) 1388));
                            return;
                        }
                        if (function0 != null) {
                            function0.invoke();
                        }
                        nLEEditor.LIZJ();
                        return;
                    }
                    return;
                }
                nLEEditor.LJIILL("only_update_preview_panel", "TRUE");
                if (z) {
                    bl1(this, nLEEditor, new ALambdaS848S0100000_17(function0, (Function0<Unit>) 1387));
                    return;
                }
                if (function0 != null) {
                    function0.invoke();
                }
                nLEEditor.LIZJ();
                return;
            }
            MutableLiveData<NLEModel> mutableLiveData = this.a;
            NLEEditor nLEEditor2 = this.k;
            if (nLEEditor2 != null) {
                nLEModelLJIIIZ = nLEEditor2.LJIIIZ();
            } else {
                nLEModelLJIIIZ = null;
            }
            mutableLiveData.setValue(nLEModelLJIIIZ);
        }
    }
}
