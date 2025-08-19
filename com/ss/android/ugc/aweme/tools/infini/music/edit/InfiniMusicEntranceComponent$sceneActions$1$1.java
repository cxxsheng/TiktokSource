package com.ss.android.ugc.aweme.tools.infini.music.edit;

import X.C0S9R;
import X.C0T61;
import X.C680160QfL;
import X.C703630Rc6;
import X.InterfaceC703640Rc7;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniMusicEntranceComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniMusicEntranceComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniMusicEntranceComponent.class, "onEntranceClick", "onEntranceClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        IEditPageEventsDelegate iEditPageEventsDelegate;
        C0S9R c0s9rLJ;
        InfiniMusicEntranceComponent infiniMusicEntranceComponent = (InfiniMusicEntranceComponent) this.receiver;
        C680160QfL c680160QfL = infiniMusicEntranceComponent.o;
        KProperty<?>[] kPropertyArr = InfiniMusicEntranceComponent.x;
        InterfaceC703640Rc7 interfaceC703640Rc7 = (InterfaceC703640Rc7) c680160QfL.getValue(infiniMusicEntranceComponent, kPropertyArr[10]);
        boolean z = false;
        if (interfaceC703640Rc7 != null && interfaceC703640Rc7.isShowing()) {
            return;
        }
        InfiniMusicPreloadApi infiniMusicPreloadApiX0 = infiniMusicEntranceComponent.x0();
        if (infiniMusicPreloadApiX0 != null) {
            infiniMusicPreloadApiX0.m0();
        }
        if (CreationReviewerExtKt.LLLLLLLLL(infiniMusicEntranceComponent.getCreationData())) {
            ((InfiniMusicPanelComponentApi) infiniMusicEntranceComponent.d.getValue(infiniMusicEntranceComponent, kPropertyArr[0])).h4(true);
            return;
        }
        ((InfiniMusicPanelComponentApi) infiniMusicEntranceComponent.d.getValue(infiniMusicEntranceComponent, kPropertyArr[0])).show();
        String uploadPath = infiniMusicEntranceComponent.getCreationData().getEditorData().getAudioData().getMusicModel().getUploadPath();
        if (uploadPath == null || uploadPath.length() == 0) {
            z = true;
        }
        CreativeMonitorExperiment.LJFF("click_music_entrance", C0T61.LIZJ(infiniMusicEntranceComponent.getCreationData()), new ALambdaS86S0110000_16(infiniMusicEntranceComponent, !z, 40));
        if (!C703630Rc6.LIZ() || (iEditPageEventsDelegate = (IEditPageEventsDelegate) infiniMusicEntranceComponent.f13427m.getValue()) == null || (c0s9rLJ = iEditPageEventsDelegate.LJ()) == null) {
            return;
        }
        c0s9rLJ.T6();
    }
}
