package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.InterfaceC741680SwN;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniNoteThumbnailComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function1<InterfaceC741680SwN, Unit> {
    public InfiniNoteThumbnailComponent$sceneActions$1$6(Object obj) {
        super(1, obj, InfiniNoteThumbnailComponent.class, "onPlayClick", "onPlayClick(Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPack;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC741680SwN interfaceC741680SwN) {
        invoke2(interfaceC741680SwN);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a9  */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke2(X.InterfaceC741680SwN r6) {
        /*
            r5 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r3 = r5.receiver
            com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailComponent r3 = (com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailComponent) r3
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r3.s0()
            boolean r0 = r0.isPlaying()
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = r3.s0()
            X.1Iu4 r0 = X.C2402171Iu4.LIZIZ
            r1.mj(r0)
            java.lang.String r4 = "stop"
        L1e:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.utils.InfiniMobUtils$Companion$EventBuilder r2 = com.ss.android.ugc.aweme.shortvideo.infini.utils.InfiniMobUtils.Companion.LIZ(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.utils.InfiniMobUtils.Companion.EventBuilder.LIZLLL(r2)
            r2.LIZ()
            r2.LIZIZ()
            r2.LJ()
            r2.LJIIIIZZ()
            X.0Tfu r0 = r3.vd0()
            java.util.List r0 = r0.LJJIJLIJ()
            int r0 = r0.indexOf(r6)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "material_location"
            r2.LJI(r1, r0)
            java.lang.String r0 = "type"
            r2.LJII(r0, r4)
            java.lang.String r0 = "slides_click_play_btn"
            r2.LJFF(r0)
            return
        L55:
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = r3.s0()
            X.1Iu4 r0 = X.C2402171Iu4.LIZIZ
            r1.rW(r0)
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r3.s0()
            androidx.lifecycle.MutableLiveData r0 = r0.Nm()
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto Lab
            java.lang.Object r1 = r0.getFirst()
        L72:
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi$LoopMode r0 = com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi.LoopMode.SINGLE
            if (r1 != r0) goto L9c
            X.0Tfu r0 = r3.vd0()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getData()
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel r0 = r0.getAudioData()
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel r0 = r0.getMusicBeatModel()
            if (r0 == 0) goto La9
            boolean r1 = r0.isUseMusicBeat()
            r0 = 1
            if (r1 != r0) goto La9
        L8f:
            java.lang.String r2 = "thumbs_player_click"
            if (r0 == 0) goto L9f
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = r3.s0()
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi$LoopMode r0 = com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi.LoopMode.BEATS
            r1.Mc0(r0, r2)
        L9c:
            java.lang.String r4 = "play"
            goto L1e
        L9f:
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = r3.s0()
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi$LoopMode r0 = com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi.LoopMode.VIEWPAGER
            r1.Mc0(r0, r2)
            goto L9c
        La9:
            r0 = 0
            goto L8f
        Lab:
            r1 = 0
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailComponent$sceneActions$1$6.invoke2(X.0SwN):void");
    }
}
