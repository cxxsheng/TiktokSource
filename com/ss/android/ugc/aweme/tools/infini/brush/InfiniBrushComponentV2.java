package com.ss.android.ugc.aweme.tools.infini.brush;

import X.AbstractC2274651Dts;
import X.C0S0J;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC717540RyX;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.ies.nle.editor_jni.NLEBrushStickerState;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentBrushSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniBrushComponentV2 extends UIGroupLogicComponent<InterfaceC717540RyX> implements InterfaceC717540RyX, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final C680150QfK j;
    public final int k;
    public AbstractC2274651Dts l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f13199m;
    public final String n;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.k;
    }

    @Override // X.InterfaceC717540RyX
    public final LiveData<Boolean> LIZLLL() {
        return this.f13199m;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.n;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC717540RyX
    public final void Rr0() {
        this.f13199m.setValue(Boolean.FALSE);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniBrushComponentV2.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        o = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC717540RyX
    public final void F8() {
        ObjectContainer objectContainerLJIIIIZZ;
        show();
        AbstractC2274651Dts abstractC2274651Dts = this.l;
        if (abstractC2274651Dts != null && (objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(abstractC2274651Dts)) != null) {
            ((C0S0J) objectContainerLJIIIIZZ.LJII(null, C0S0J.class)).F8();
        }
        this.f13199m.setValue(Boolean.TRUE);
    }

    @Override // X.InterfaceC717540RyX
    public final boolean Pb() {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        NLEModel nLEModelLJIIIZ = ((InfiniWindowsPreviewApi) this.j.getValue(this, o[0])).r5().getEditor().LIZ.LJIIIZ();
        if (nLEModelLJIIIZ == null || (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) == null) {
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

    @Override // X.InterfaceC717540RyX
    public final boolean UM0() {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLENode nLENodeLJJLIIIJILLIZJL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLENode nLENode;
        NLEBrushStickerState nLEBrushStickerStateLJJJJJL;
        NLEModel nLEModelLJIIIZ = ((InfiniWindowsPreviewApi) this.j.getValue(this, o[0])).r5().getEditor().LIZ.LJIIIZ();
        if (nLEModelLJIIIZ == null || (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) == null) {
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
        if (nLETrack == null || (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) == null || (nLENode = (NLENode) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJLLLLLLLZ, 0)) == null || (nLEBrushStickerStateLJJJJJL = ((InfiniWindowsPreviewApi) this.j.getValue(this, o[0])).r5().getEditor().LJIJJ.invoke().LIZ().LJJJJJL(nLENode.getUUID())) == null || nLEBrushStickerStateLJJJJJL.LJ() <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        this.l = childComponentsContainer;
        C2274291DtI.LIZIZ(childComponentsContainer, true, AFLambdaS373S0000000_17.get$arr$(148), 1);
        AlsDSLKt.LIZIZ(childComponentsContainer, new ALambdaS901S0100000_17(childComponentsContainer, 414));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniBrushComponentV2(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.j = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.k = R.layout.__res_0x7f0d2e0c;
        this.f13199m = new MutableLiveData<>(Boolean.FALSE);
        this.n = "InfiniBrushComponentV2";
    }
}
