package com.ss.android.ugc.aweme.tools.infini.music;

import X.C0SIQ;
import X.C0SIR;
import X.C0SIS;
import X.C0SIT;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPacType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioPlayConfig$init$1 extends FunctionReferenceImpl implements Function0<C0SIQ> {
    public InfiniAudioPlayConfig$init$1(Object obj) {
        super(0, obj, InfiniAudioPlayConfig.class, "generateMusicStrategyType", "generateMusicStrategyType()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/IMusicPlayStrategy$Type;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C0SIQ invoke() {
        InfiniAudioPlayConfig infiniAudioPlayConfig = (InfiniAudioPlayConfig) this.receiver;
        if (infiniAudioPlayConfig.LIZLLL() && CreationReviewerExtKt.LLIILII(infiniAudioPlayConfig.LIZIZ) && !CreationReviewerExtKt.J0(infiniAudioPlayConfig.LIZIZ)) {
            return C0SIR.LIZ;
        }
        if (infiniAudioPlayConfig.LIZLLL()) {
            return C0SIS.LIZ;
        }
        if (infiniAudioPlayConfig.LIZJ.r5().getData().getPackType() == InfiniPacType.MEMORIES_MUSIC_BEAT) {
            return C0SIS.LIZ;
        }
        return C0SIT.LIZ;
    }
}
