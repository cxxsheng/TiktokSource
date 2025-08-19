package com.ss.android.ugc.aweme.tools.infini.editvolume;

import X.C0TM2;
import X.C732160Sh1;
import X.InterfaceC744940T3x;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditVolumeComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function0<C732160Sh1> {
    public InfiniEditVolumeComponent$sceneActions$1$7(Object obj) {
        super(0, obj, InfiniEditVolumeComponent.class, "getSeekBarState", "getSeekBarState()Lcom/ss/android/ugc/aweme/tools/infini/editvolume/SeekBarState;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C732160Sh1 invoke() {
        String path;
        InfiniEditVolumeComponent infiniEditVolumeComponent = (InfiniEditVolumeComponent) this.receiver;
        AVMusic music = ((InfiniAudioModel) infiniEditVolumeComponent.k.getValue()).getMusic();
        if (music != null) {
            path = music.getPath();
        } else {
            path = null;
        }
        boolean z = true;
        if ((CreationReviewerExtKt.LLLI((CreationData) infiniEditVolumeComponent.i.getValue(infiniEditVolumeComponent, InfiniEditVolumeComponent.q[6])) || infiniEditVolumeComponent.s0().kf() || infiniEditVolumeComponent.s0().ur() || C0TM2.LIZJ(infiniEditVolumeComponent.s0())) && !((InfiniAudioModel) infiniEditVolumeComponent.k.getValue()).isMuted()) {
            if (path == null) {
                z = false;
            }
            return new C732160Sh1(z, infiniEditVolumeComponent.p);
        }
        if (infiniEditVolumeComponent.s0().LJJIFFI().getUseMusicBeforeEdit()) {
            if (path == null) {
                z = false;
            }
            return new C732160Sh1(z, false);
        }
        InterfaceC744940T3x interfaceC744940T3xS0 = infiniEditVolumeComponent.s0();
        Intrinsics.checkNotNullParameter(interfaceC744940T3xS0, "<this>");
        if (Intrinsics.areEqual(interfaceC744940T3xS0.getEditReportModel().getShootWay(), "replace_music")) {
            if (path == null) {
                z = false;
            }
            return new C732160Sh1(z, false);
        }
        return new C732160Sh1(true, false);
    }
}
