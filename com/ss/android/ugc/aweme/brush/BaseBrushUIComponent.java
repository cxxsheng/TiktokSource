package com.ss.android.ugc.aweme.brush;

import X.AbstractC2274651Dts;
import X.C0GR3;
import X.C0GU1;
import X.C0GX3;
import X.C1096380eWn;
import X.C1396120mKF;
import X.C1396130mKG;
import X.C1396230mKQ;
import X.C1396240mKR;
import X.C1396290mKW;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C768060Txp;
import X.InterfaceC1396280mKV;
import X.InterfaceC680210QfQ;
import X.InterfaceC717540RyX;
import X.InterfaceC744940T3x;
import Y.AObjectS166S0100000_29;
import android.content.ComponentCallbacks2;
import android.os.Handler;
import android.view.KeyEvent;
import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEBrushRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.NLEBrushStickerState;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentBrushSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.brush.BrushEffectDownload;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS19S1110000_29;
import kotlin.jvm.internal.ALambdaS4S1002000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public abstract class BaseBrushUIComponent extends UISlotComponent<InterfaceC717540RyX, BrushScene, C1396230mKQ, C1396130mKG> implements InterfaceC680210QfQ, InterfaceC717540RyX {
    public final ObjectContainer a;
    public final String b;
    public final String c;
    public final String d;
    public InterfaceC1396280mKV e;
    public boolean f;
    public boolean g;
    public final BrushEffectDownload h;
    public boolean i;
    public final Lazy j;
    public final Lazy k;
    public final BaseBrushUIComponent$onKeyDownListener$1 l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f8773m;
    public final Function0<C1396230mKQ> n;
    public final Function0<C1396130mKG> o;
    public final Function0<BrushScene> p;

    public abstract InterfaceC744940T3x A0();

    public int B0() {
        return -1;
    }

    public abstract NLEEditor D0();

    public abstract INLEMediaSession F0();

    @Override // X.InterfaceC717540RyX
    public final void Rr0() {
    }

    public abstract C1396240mKR T0();

    public void c1(NLEBrushStickerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    public abstract EditReportModel getEditReportModel();

    public abstract void vx0(boolean z);

    public boolean E0() {
        return this.f;
    }

    @Override // X.InterfaceC717540RyX
    public final LiveData<Boolean> LIZLLL() {
        return this.f8773m;
    }

    public boolean Q0() {
        return this.g;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1396230mKQ> getDefaultStates() {
        return this.n;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1396130mKG> getSceneActions() {
        return this.o;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<BrushScene> getSceneInstance() {
        return this.p;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    public String t0() {
        return this.b;
    }

    public String u0() {
        return this.c;
    }

    public String x0() {
        return this.d;
    }

    public InterfaceC1396280mKV z0() {
        return this.e;
    }

    @Override // X.InterfaceC717540RyX
    public final void F8() {
        show();
        this.f8773m.setValue(Boolean.TRUE);
    }

    public void P0() {
        this.h.LIZLLL.observe(this, (Observer) this.j.getValue());
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void show() {
        super.show();
        a1();
        V0(true);
    }

    public void s0() {
        FileUtils.LJIJJLI(t0(), new Function() { // from class: X.10kt
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Boolean.TRUE;
            }
        });
        FileUtils.LJIJJLI(u0(), new Function() { // from class: X.10ku
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Boolean.TRUE;
            }
        });
        FileUtils.LJIJJLI(x0(), new Function() { // from class: X.10kv
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Boolean.TRUE;
            }
        });
    }

    public void N0() {
        InterfaceC1396280mKV interfaceC1396280mKVZ0 = z0();
        if (interfaceC1396280mKVZ0 != null) {
            interfaceC1396280mKVZ0.LJIJJLI();
        }
        vx0(true);
        BrushEffectDownload brushEffectDownload = this.h;
        QmiHandler.removeCallbacksAndMessages2((Handler) brushEffectDownload.LJ.getValue(), null);
        brushEffectDownload.LJFF = true;
        setState(AFLambdaS387S0000000_29.get$arr$(36));
        super.hide();
    }

    public final void O0() {
        MutableLiveData mutableLiveDataLJFF;
        INLEMediaSession iNLEMediaSessionF0 = F0();
        NLEEditor nLEEditorD0 = D0();
        if (iNLEMediaSessionF0 != null && nLEEditorD0 != null) {
            W0(new C1096380eWn(nLEEditorD0, iNLEMediaSessionF0, new ALambdaS913S0100000_29(this, 89)));
        }
        InterfaceC1396280mKV interfaceC1396280mKVZ0 = z0();
        if (interfaceC1396280mKVZ0 != null && (mutableLiveDataLJFF = interfaceC1396280mKVZ0.LJFF()) != null) {
            mutableLiveDataLJFF.observe(this, new AObjectS166S0100000_29(this, 55));
        }
        s0();
    }

    @Override // X.InterfaceC717540RyX
    public final boolean Pb() {
        NLEModel nLEModelLJIIIZ;
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        NLEEditor nLEEditorD0 = D0();
        if (nLEEditorD0 == null || (nLEModelLJIIIZ = nLEEditorD0.LJIIIZ()) == null || (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) == null) {
            return false;
        }
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it.next().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJLLLLLLLZ, 0);
            if (nLETrackSlot != null) {
                nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
            } else {
                nLESegmentLJJLIIIJILLIZJL = null;
            }
            NLESegmentBrushSticker nLESegmentBrushStickerLJIIIZ = NLESegmentBrushSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL);
            if (nLESegmentBrushStickerLJIIIZ != null) {
                if (nLESegmentBrushStickerLJIIIZ.LJIILLIIL() <= 0) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void U0() {
        int i;
        String extra;
        int i2;
        NLEEditor nLEEditorD0 = D0();
        if (nLEEditorD0 == null) {
            return;
        }
        NLEModel nLEModelLJIIIZ = nLEEditorD0.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        NLETrackSlot nLETrackSlotLIZ = C768060Txp.LIZ(nLEModelLJIIIZ);
        if (nLETrackSlotLIZ == null) {
            return;
        }
        if (nLETrackSlotLIZ.hasExtra("extra_brush_color")) {
            String extra2 = nLETrackSlotLIZ.getExtra("extra_brush_color");
            Intrinsics.checkNotNullExpressionValue(extra2, "getExtra(...)");
            i = Integer.parseInt(extra2);
        } else {
            i = -1;
        }
        if (nLETrackSlotLIZ.hasExtra("extra_paint_name")) {
            extra = nLETrackSlotLIZ.getExtra("extra_paint_name");
        } else {
            extra = "PENCIL";
        }
        if (nLETrackSlotLIZ.hasExtra("extra_stroke_progress")) {
            String extra3 = nLETrackSlotLIZ.getExtra("extra_stroke_progress");
            Intrinsics.checkNotNullExpressionValue(extra3, "getExtra(...)");
            i2 = Integer.parseInt(extra3);
        } else {
            i2 = 20;
        }
        setState(new ALambdaS4S1002000_29(extra, i2, i, 0));
    }

    @Override // X.InterfaceC717540RyX
    public final boolean UM0() {
        NLEModel nLEModelLJIIIZ;
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLENode nLENodeLJJLIIIJILLIZJL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLENode nLENode;
        INLEMediaSession iNLEMediaSessionF0;
        INLEBrushRuntime iNLEBrushRuntimeLJIIL;
        NLEBrushStickerState nLEBrushStickerStateLJJJJJL;
        NLEEditor nLEEditorD0 = D0();
        if (nLEEditorD0 == null || (nLEModelLJIIIZ = nLEEditorD0.LJIIIZ()) == null || (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) == null) {
            return false;
        }
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            nLENodeLJJLIIIJILLIZJL = null;
            if (!it.hasNext()) {
                break;
            }
            NLETrack next = it.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = next.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
            NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJLLLLLLLZ2, 0);
            if (nLETrackSlot != null) {
                nLENodeLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
            }
            if (NLESegmentBrushSticker.LJIIIZ(nLENodeLJJLIIIJILLIZJL) != null) {
                nLENodeLJJLIIIJILLIZJL = next;
                break;
            }
        }
        NLETrack nLETrack = (NLETrack) nLENodeLJJLIIIJILLIZJL;
        if (nLETrack == null || (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) == null || (nLENode = (NLENode) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJLLLLLLLZ, 0)) == null || (iNLEMediaSessionF0 = F0()) == null || (iNLEBrushRuntimeLJIIL = iNLEMediaSessionF0.LJIIL()) == null || (nLEBrushStickerStateLJJJJJL = iNLEBrushRuntimeLJIIL.LJJJJJL(nLENode.getUUID())) == null || nLEBrushStickerStateLJJJJJL.LJ() <= 0) {
            return false;
        }
        return true;
    }

    public void a1() {
        INLEMediaSettings iNLEMediaSettingsLJFF;
        INLEMediaRuntime iNLEMediaRuntimeLJI;
        vx0(false);
        C1396240mKR c1396240mKRT0 = T0();
        setState(new ALambdaS913S0100000_29(c1396240mKRT0, 91));
        INLEMediaSession iNLEMediaSessionF0 = F0();
        if (iNLEMediaSessionF0 != null && (iNLEMediaRuntimeLJI = iNLEMediaSessionF0.LJI()) != null) {
            iNLEMediaRuntimeLJI.LJJJ(c1396240mKRT0.LIZIZ, c1396240mKRT0.LIZJ);
        }
        INLEMediaSession iNLEMediaSessionF02 = F0();
        if (iNLEMediaSessionF02 != null && (iNLEMediaSettingsLJFF = iNLEMediaSessionF02.LJFF()) != null) {
            iNLEMediaSettingsLJFF.LJJLJ(60);
        }
        if (Q0()) {
            X0(false);
            final BrushEffectDownload brushEffectDownload = this.h;
            ((C0GU1) brushEffectDownload.LIZJ.getValue()).LJJLIIIJ(brushEffectDownload.LIZIZ, new IFetchEffectChannelListener() { // from class: X.0mKI
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                public final void onFail(ExceptionResult exceptionResult) {
                    BrushEffectDownload brushEffectDownload2 = brushEffectDownload;
                    brushEffectDownload2.LJI = true;
                    ((C0GDR) brushEffectDownload2.LIZJ.getValue()).LJIILL(brushEffectDownload2.LIZIZ, true, new C1396160mKJ(brushEffectDownload2));
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                    List<Effect> allCategoryEffects;
                    EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                    if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
                        brushEffectDownload.getClass();
                        brushEffectDownload.LIZLLL.setValue(BrushEffectDownload.LIZ(allCategoryEffects));
                        BrushEffectDownload brushEffectDownload2 = brushEffectDownload;
                        brushEffectDownload2.LJI = false;
                        ((C0GDR) brushEffectDownload2.LIZJ.getValue()).LJIILL(brushEffectDownload2.LIZIZ, true, new C1396160mKJ(brushEffectDownload2));
                    }
                }
            });
            P0();
            O0();
            InterfaceC1396280mKV interfaceC1396280mKVZ0 = z0();
            if (interfaceC1396280mKVZ0 != null && interfaceC1396280mKVZ0.LJJI()) {
                U0();
                return;
            }
            return;
        }
        if (z0() == null) {
            O0();
            if (this.i) {
                Map<String, C1396120mKF> value = this.h.LIZLLL.getValue();
                if (value == null) {
                    value = MapsKt__MapsKt.emptyMap();
                }
                b1(value);
            }
        }
        if (this.i) {
            InterfaceC1396280mKV interfaceC1396280mKVZ02 = z0();
            if (interfaceC1396280mKVZ02 == null) {
                return;
            }
            interfaceC1396280mKVZ02.LJJII();
            return;
        }
        this.h.LIZIZ();
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public void hide() {
        INLEMediaRuntime iNLEMediaRuntimeLJI;
        NLEModel nLEModelLJIIIZ;
        INLEMediaSettings iNLEMediaSettingsLJFF;
        if (E0()) {
            InterfaceC1396280mKV interfaceC1396280mKVZ0 = z0();
            if (interfaceC1396280mKVZ0 != null) {
                interfaceC1396280mKVZ0.LIZLLL(u0());
            }
            Z0(false);
            getEditReportModel().setPainted(ProfileManager.VERSION);
        }
        N0();
        V0(false);
        NLEEditor nLEEditorD0 = D0();
        if (nLEEditorD0 != null && (nLEModelLJIIIZ = nLEEditorD0.LJIIIZ()) != null) {
            long jLJJLIIIJILLIZJL = nLEModelLJIIIZ.LJJLIIIJILLIZJL();
            INLEMediaSession iNLEMediaSessionF0 = F0();
            if (iNLEMediaSessionF0 != null && (iNLEMediaSettingsLJFF = iNLEMediaSessionF0.LJFF()) != null) {
                iNLEMediaSettingsLJFF.LJJLJ((int) (jLJJLIIIJILLIZJL / 1000));
            }
        }
        InterfaceC1396280mKV interfaceC1396280mKVZ02 = z0();
        if (interfaceC1396280mKVZ02 != null) {
            interfaceC1396280mKVZ02.LJIIJ(-1.0f, 0.0f, 0.0f);
        }
        INLEMediaSession iNLEMediaSessionF02 = F0();
        if (iNLEMediaSessionF02 != null && (iNLEMediaRuntimeLJI = iNLEMediaSessionF02.LJI()) != null) {
            iNLEMediaRuntimeLJI.LJJIIZ(1.0f, 1.0f, 0.0f, 0, 0);
        }
        if (!Pb()) {
            InterfaceC1396280mKV interfaceC1396280mKVZ03 = z0();
            if (interfaceC1396280mKVZ03 != null) {
                interfaceC1396280mKVZ03.release();
            }
            W0(null);
        }
        this.f8773m.setValue(Boolean.FALSE);
    }

    public void W0(C1096380eWn c1096380eWn) {
        this.e = c1096380eWn;
    }

    public void X0(boolean z) {
        this.g = false;
    }

    public void Z0(boolean z) {
        this.f = z;
    }

    private final void V0(boolean z) {
        C0GX3 c0gx3;
        C0GX3 c0gx32;
        if (z) {
            ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
            if ((componentCallbacks2LJ instanceof C0GX3) && (c0gx32 = (C0GX3) componentCallbacks2LJ) != null) {
                c0gx32.LJJLIL(this.l);
                return;
            }
            return;
        }
        ComponentCallbacks2 componentCallbacks2LJ2 = C2274291DtI.LJ(this);
        if (!(componentCallbacks2LJ2 instanceof C0GX3) || (c0gx3 = (C0GX3) componentCallbacks2LJ2) == null) {
            return;
        }
        c0gx3.LJJIJIIJIL(this.l);
    }

    public final void b1(Map<String, C1396120mKF> map) {
        String str;
        boolean zLIZIZ;
        Intrinsics.checkNotNullParameter(map, "map");
        C1396230mKQ state = getSceneStatesContainer().getState();
        String str2 = state.LIZLLL;
        int i = state.LJFF;
        int i2 = state.LJI;
        C1396120mKF c1396120mKF = map.get(str2);
        if (c1396120mKF == null || (str = c1396120mKF.LIZIZ) == null) {
            str = "";
        }
        boolean zAreEqual = Intrinsics.areEqual(str2, "HIGHLIGHT");
        C1396240mKR c1396240mKR = state.LIZJ;
        InterfaceC1396280mKV interfaceC1396280mKVZ0 = z0();
        if (interfaceC1396280mKVZ0 != null) {
            interfaceC1396280mKVZ0.LJIILLIIL(u0());
        }
        InterfaceC1396280mKV interfaceC1396280mKVZ02 = z0();
        if (interfaceC1396280mKVZ02 != null) {
            interfaceC1396280mKVZ02.LJIL(Integer.valueOf(c1396240mKR.LIZIZ), Integer.valueOf(c1396240mKR.LIZJ), I0(i, str2), i2, zAreEqual, t0(), str);
        }
        InterfaceC1396280mKV interfaceC1396280mKVZ03 = z0();
        if (interfaceC1396280mKVZ03 != null) {
            zLIZIZ = interfaceC1396280mKVZ03.LIZIZ();
        } else {
            zLIZIZ = false;
        }
        setState(new ALambdaS19S1110000_29((Map) map, (Map<String, C1396120mKF>) str2, (String) zLIZIZ, false));
        InterfaceC1396280mKV interfaceC1396280mKVZ04 = z0();
        if (interfaceC1396280mKVZ04 != null) {
            interfaceC1396280mKVZ04.LJJII();
        }
    }

    public final int I0(int i, String str) {
        for (C1396290mKW c1396290mKW : (C1396290mKW[]) this.k.getValue()) {
            if (Intrinsics.areEqual(c1396290mKW.LIZ(), str)) {
                return (int) (r4.LIZJ() + ((r4.LIZIZ() - r4.LIZJ()) * (i / 100.0f)));
            }
        }
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.ss.android.ugc.aweme.brush.BaseBrushUIComponent$onKeyDownListener$1] */
    public BaseBrushUIComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("brushUndoRedoCache");
        this.c = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("brushDraft");
        this.d = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("brushImage");
        this.f = true;
        this.g = true;
        this.h = new BrushEffectDownload(diContainer);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 132));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(168));
        this.l = new C0GR3() { // from class: com.ss.android.ugc.aweme.brush.BaseBrushUIComponent$onKeyDownListener$1
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    if (((Boolean) this.a.get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BaseBrushUIComponent$onKeyDownListener$1.1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return Boolean.valueOf(((C1396230mKQ) obj).LJII);
                        }
                    }).getValue()).booleanValue()) {
                        InterfaceC1396280mKV interfaceC1396280mKVZ0 = this.a.z0();
                        if (interfaceC1396280mKVZ0 != null) {
                            interfaceC1396280mKVZ0.LJ();
                            return true;
                        }
                        return true;
                    }
                    this.a.hide();
                    return true;
                }
                return false;
            }
        };
        this.f8773m = new MutableLiveData<>(Boolean.FALSE);
        this.n = new ALambdaS860S0100000_29(this, 131);
        this.o = new ALambdaS860S0100000_29(this, 133);
        this.p = new ALambdaS860S0100000_29(this, 135);
    }
}
