package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import X.InterfaceC2237951Cbm;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS13S0000001_48;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes44.dex */
public /* synthetic */ class InfiniVoiceCloneComponent$sceneActions$1$13 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniVoiceCloneComponent$sceneActions$1$13(Object obj) {
        super(0, obj, InfiniVoiceCloneComponent.class, "initPreviewAudioPlayer", "initPreviewAudioPlayer()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneComponent$initPreviewAudioPlayer$3] */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        final InfiniVoiceCloneComponent infiniVoiceCloneComponent = (InfiniVoiceCloneComponent) this.receiver;
        String str = infiniVoiceCloneComponent.n;
        VoiceClonePreviewMusicPlayer voiceClonePreviewMusicPlayer = 0;
        voiceClonePreviewMusicPlayer = 0;
        if (str != null && StringExtKt.isNotNullOrEmpty(str)) {
            voiceClonePreviewMusicPlayer = new VoiceClonePreviewMusicPlayer(str);
        }
        infiniVoiceCloneComponent.v = voiceClonePreviewMusicPlayer;
        if (voiceClonePreviewMusicPlayer != 0) {
            voiceClonePreviewMusicPlayer.LIZJ(new InterfaceC2237951Cbm() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneComponent$initPreviewAudioPlayer$3
                @Override // X.InterfaceC2237951Cbm
                public final void LIZ() {
                    infiniVoiceCloneComponent.setState(AFLambdaS407S0000000_48.get$arr$(173));
                }

                @Override // X.InterfaceC2237951Cbm
                public final void onProgressChange(float f) {
                    infiniVoiceCloneComponent.setState(new ALambdaS13S0000001_48(f, 1));
                }
            });
        }
    }
}
