package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.InterfaceC724950SPa;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorTrackPanelComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<NLETrackSlot, Unit> {
    public ADVEditorTrackPanelComponent$sceneActions$1$5(Object obj) {
        super(1, obj, ADVEditorTrackPanelComponent.class, "onAudioCollectionTrackClick", "onAudioCollectionTrackClick(Lcom/bytedance/ies/nle/editor_jni/NLETrackSlot;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NLETrackSlot nLETrackSlot) {
        invoke2(nLETrackSlot);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(NLETrackSlot p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ADVEditorTrackPanelComponent aDVEditorTrackPanelComponent = (ADVEditorTrackPanelComponent) this.receiver;
        aDVEditorTrackPanelComponent.getClass();
        aDVEditorTrackPanelComponent.oh1(EditMode.MUSIC_SPLIT);
        InterfaceC724950SPa interfaceC724950SPaE0 = aDVEditorTrackPanelComponent.E0();
        if (interfaceC724950SPaE0 != null) {
            interfaceC724950SPaE0.Pr(BottomBarMenu.MUSIC, null);
        }
        aDVEditorTrackPanelComponent.I0().Fy().LIZLLL(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("material_type", "mix"), TuplesKt.to("material_duration", String.valueOf(p0.getDuration() / 1000))));
    }
}
