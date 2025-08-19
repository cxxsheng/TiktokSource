package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import X.C14IP;
import X.C14IU;
import X.C1DQ2;
import X.C620802Nn;
import X.InterfaceC2237951Cbm;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes44.dex */
public /* synthetic */ class InfiniVoiceCloneComponent$sceneActions$1$12 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniVoiceCloneComponent$sceneActions$1$12(Object obj) {
        super(0, obj, InfiniVoiceCloneComponent.class, "clickPreviewAudioBtn", "clickPreviewAudioBtn()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniVoiceCloneComponent infiniVoiceCloneComponent = (InfiniVoiceCloneComponent) this.receiver;
        int i = infiniVoiceCloneComponent.getState().LJ;
        if (i == PreviewAudioPlayState.STOP.getValue()) {
            final VoiceClonePreviewMusicPlayer voiceClonePreviewMusicPlayer = infiniVoiceCloneComponent.v;
            if (voiceClonePreviewMusicPlayer != null && voiceClonePreviewMusicPlayer.LIZ() != null) {
                voiceClonePreviewMusicPlayer.LIZ().LJII(new C14IU() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceClonePreviewMusicPlayer$playMusic$1
                    @Override // X.C14IU
                    public final void LJJIFFI() {
                    }

                    @Override // X.C14IU
                    public final void LJJII() {
                    }

                    @Override // X.C14IU
                    public final void LJJIL(int i2) {
                    }

                    @Override // X.C14IU
                    public final void LJJIZ(int i2, Object obj) {
                    }

                    @Override // X.C14IU
                    public final void onPrepared() {
                    }

                    @Override // X.C14IU
                    public final void onPlayCompleted() {
                        InterfaceC2237951Cbm interfaceC2237951Cbm = voiceClonePreviewMusicPlayer.LIZJ;
                        if (interfaceC2237951Cbm != null) {
                            interfaceC2237951Cbm.LIZ();
                        }
                        voiceClonePreviewMusicPlayer.LIZ().pause();
                    }

                    @Override // X.C14IU
                    public final void LJJIJLIJ(final float f, int i2) {
                        final VoiceClonePreviewMusicPlayer voiceClonePreviewMusicPlayer2 = voiceClonePreviewMusicPlayer;
                        C620802Nn.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceClonePreviewMusicPlayer$playMusic$1$onProgressChange$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                InterfaceC2237951Cbm interfaceC2237951Cbm = voiceClonePreviewMusicPlayer2.LIZJ;
                                if (interfaceC2237951Cbm != null) {
                                    interfaceC2237951Cbm.onProgressChange(f);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
                C1DQ2 c1dq2LIZ = voiceClonePreviewMusicPlayer.LIZ();
                C14IP c14ip = new C14IP();
                c14ip.LIZ = voiceClonePreviewMusicPlayer.LIZ;
                c1dq2LIZ.LJI(c14ip, false);
            }
            infiniVoiceCloneComponent.setState(AFLambdaS407S0000000_48.get$arr$(166));
            return;
        }
        if (i == PreviewAudioPlayState.PLAYING.getValue()) {
            VoiceClonePreviewMusicPlayer voiceClonePreviewMusicPlayer2 = infiniVoiceCloneComponent.v;
            if (voiceClonePreviewMusicPlayer2 != null && voiceClonePreviewMusicPlayer2.LIZ() != null) {
                voiceClonePreviewMusicPlayer2.LIZ().LIZIZ();
            }
            infiniVoiceCloneComponent.setState(AFLambdaS407S0000000_48.get$arr$(167));
            return;
        }
        VoiceClonePreviewMusicPlayer voiceClonePreviewMusicPlayer3 = infiniVoiceCloneComponent.v;
        if (voiceClonePreviewMusicPlayer3 != null && voiceClonePreviewMusicPlayer3.LIZ() != null) {
            voiceClonePreviewMusicPlayer3.LIZ().resume();
        }
        infiniVoiceCloneComponent.setState(AFLambdaS407S0000000_48.get$arr$(168));
    }
}
