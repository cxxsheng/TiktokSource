package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import X.C0SK6;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$17 extends FunctionReferenceImpl implements Function2<String, Boolean, Unit> {
    public InfiniAudioEffectViewComponent$sceneActions$1$17(Object obj) {
        super(2, obj, InfiniAudioEffectViewComponent.class, "sendFavoriteRequest", "sendFavoriteRequest(Ljava/lang/String;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool) {
        invoke(str, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(String p0, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        AudioEffectManager audioEffectManagerLIZ = C0SK6.LIZ();
        IModFavoriteList iModFavoriteList = new IModFavoriteList() { // from class: X.0SJ7
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList
            public final void onFail(ExceptionResult exceptionResult) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final /* bridge */ /* synthetic */ void onSuccess(List<String> list) {
            }
        };
        audioEffectManagerLIZ.getClass();
        AudioEffectManager.LJ(p0, z, iModFavoriteList);
    }
}
