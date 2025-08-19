package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import X.C712700Rqj;
import X.InterfaceC432190GqM;
import com.GlobalProxyLancet;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.FitMainTrackOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation.GenericTemplateAddMusicOperation;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes10.dex */
public final class NLEModelStrategy implements InterfaceC432190GqM {
    public final NLEModel LIZ;
    public final CoroutineScope LIZIZ;

    @Override // X.InterfaceC432190GqM
    public final void Z4() {
        new FitMainTrackOperation().LIZJ(this.LIZ);
    }

    public NLEModelStrategy(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        this.LIZ = nleModel;
        this.LIZIZ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    @Override // X.InterfaceC432190GqM
    public final Job LIZIZ(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NLEModelStrategy$launchCoroutine$1(block, null), 2, null);
    }

    @Override // X.InterfaceC432190GqM
    public final void LIZ(AVMusic aVMusic, NPPreset nPPreset) {
        C712700Rqj c712700Rqj;
        if (aVMusic == null) {
            c712700Rqj = null;
        } else {
            c712700Rqj = new C712700Rqj(aVMusic.path, aVMusic.musicName, aVMusic.mid, aVMusic.duration);
        }
        new GenericTemplateAddMusicOperation(c712700Rqj, nPPreset).LIZJ(this.LIZ);
    }
}
