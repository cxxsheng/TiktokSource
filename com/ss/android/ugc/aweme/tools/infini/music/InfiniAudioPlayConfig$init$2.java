package com.ss.android.ugc.aweme.tools.infini.music;

import X.C0SIQ;
import X.C0SIR;
import X.C0SIS;
import X.C0SIT;
import X.InterfaceC725630SRq;
import com.ss.android.ugc.aweme.tools.infini.core.audio.GenericTemplatePlayStrategy;
import com.ss.android.ugc.aweme.tools.infini.core.audio.PackMusicPlayStrategy;
import com.ss.android.ugc.aweme.tools.infini.core.audio.ProjectMusicPlayerStrategy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioPlayConfig$init$2 extends FunctionReferenceImpl implements Function1<C0SIQ, InterfaceC725630SRq> {
    public InfiniAudioPlayConfig$init$2(Object obj) {
        super(1, obj, InfiniAudioPlayConfig.class, "generateMusicStrategy", "generateMusicStrategy(Lcom/ss/android/ugc/aweme/tools/infini/core/audio/IMusicPlayStrategy$Type;)Lcom/ss/android/ugc/aweme/tools/infini/core/audio/IMusicPlayStrategy;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final InterfaceC725630SRq invoke(C0SIQ p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniAudioPlayConfig infiniAudioPlayConfig = (InfiniAudioPlayConfig) this.receiver;
        infiniAudioPlayConfig.getClass();
        if (Intrinsics.areEqual(p0, C0SIR.LIZ)) {
            return new GenericTemplatePlayStrategy(infiniAudioPlayConfig.LIZ, new InfiniAudioPlayConfig$generateMusicStrategy$1(infiniAudioPlayConfig), new InfiniAudioPlayConfig$generateMusicStrategy$2(infiniAudioPlayConfig));
        }
        if (Intrinsics.areEqual(p0, C0SIS.LIZ)) {
            return new PackMusicPlayStrategy(infiniAudioPlayConfig.LIZ, new InfiniAudioPlayConfig$generateMusicStrategy$3(infiniAudioPlayConfig), new InfiniAudioPlayConfig$generateMusicStrategy$4(infiniAudioPlayConfig));
        }
        if (Intrinsics.areEqual(p0, C0SIT.LIZ)) {
            return new ProjectMusicPlayerStrategy(infiniAudioPlayConfig.LIZ);
        }
        throw new NoWhenBranchMatchedException();
    }
}
