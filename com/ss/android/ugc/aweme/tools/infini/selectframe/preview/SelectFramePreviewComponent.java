package com.ss.android.ugc.aweme.tools.infini.selectframe.preview;

import X.C677930Qbk;
import X.C678010Qbs;
import X.C680150QfK;
import X.C680170QfM;
import X.C766730Tvg;
import X.InterfaceC680210QfQ;
import X.InterfaceC766750Tvi;
import androidx.lifecycle.Lifecycle;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.selectframe.SelectFrameEditData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS23S0000100_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class SelectFramePreviewComponent extends UISlotComponent<InterfaceC766750Tvi, SelectFramePreviewScene, C766730Tvg, C677930Qbk> implements InterfaceC680210QfQ, INLEListenerFirstFrame, InterfaceC766750Tvi {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final Lazy b;
    public final C680150QfK c;
    public NLEMediaSessionPublic d;

    @Override // X.InterfaceC766750Tvi
    public final NLEMediaSessionPublic C41() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C766730Tvg> getDefaultStates() {
        return new ALambdaS849S0100000_18(this, 759);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C677930Qbk> getSceneActions() {
        return new ALambdaS849S0100000_18(this, 760);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<SelectFramePreviewScene> getSceneInstance() {
        return new ALambdaS849S0100000_18(this, 761);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame
    public final void LJIILLIIL() {
        postState(AFLambdaS375S0000000_18.get$arr$(272));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SelectFramePreviewComponent.class, "selectFrameEditData", "getSelectFrameEditData()Lcom/ss/android/ugc/aweme/shortvideo/selectframe/SelectFrameEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC766750Tvi
    public final List<NLETrackSlot> RU0() {
        NLEModel nLEModel;
        NLETrack nLETrackLJJJLL;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.d;
        if (nLEMediaSessionPublic != null && (nLEModel = nLEMediaSessionPublic.LJ) != null && (nLETrackLJJJLL = nLEModel.LJJJLL()) != null && (arrayListLJJLIIJ = nLETrackLJJJLL.LJJLIIJ()) != null) {
            return arrayListLJJLIIJ;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.selectframe.preview.SelectFramePreviewComponent.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Long.valueOf(((C766730Tvg) obj).LIZ);
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS902S0100000_18(this, 752));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        super.onDestroy();
        NLEMediaSessionPublic nLEMediaSessionPublic = this.d;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).destroy();
        }
    }

    @Override // X.InterfaceC766750Tvi
    public final void seek(long j) {
        postState(new ALambdaS23S0000100_18(j, 6));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectFramePreviewComponent(C678010Qbs parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(658));
        this.c = C680170QfM.LIZ(diContainer, SelectFrameEditData.class);
    }
}
