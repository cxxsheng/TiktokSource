package com.ss.android.ugc.aweme.tools.infini.music.edit;

import X.C0S0Z;
import X.C2274291DtI;
import X.InterfaceC703660Rc9;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleActionSheetFactory;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniMusicEntranceComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniMusicEntranceComponent$sceneActions$1$2(Object obj) {
        super(0, obj, InfiniMusicEntranceComponent.class, "onCloseMusic", "onCloseMusic()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniMusicEntranceComponent infiniMusicEntranceComponent = (InfiniMusicEntranceComponent) this.receiver;
        InfiniMusicPreloadApi infiniMusicPreloadApiX0 = infiniMusicEntranceComponent.x0();
        if (infiniMusicPreloadApiX0 != null) {
            infiniMusicPreloadApiX0.m0();
        }
        if (EnableEditKitAudio.LIZ() && infiniMusicEntranceComponent.getCreationData().getAdvanceEditorModel().getShowAudioEditTip() && StringExtKt.isNotNullOrEmpty(infiniMusicEntranceComponent.getCreationData().getAdvanceEditorModel().getAudioEditTipTitle()) && infiniMusicEntranceComponent.E0()) {
            C0S0Z c0s0z = new C0S0Z();
            c0s0z.LIZ.LIZIZ = C2274291DtI.LJ(infiniMusicEntranceComponent).getString(R.string.__res_0x7f11035a);
            c0s0z.LIZ(C2274291DtI.LJ(infiniMusicEntranceComponent).getString(R.string.__res_0x7f110355), true, new ALambdaS900S0100000_16(infiniMusicEntranceComponent, 1079));
            InterfaceC703660Rc9 interfaceC703660Rc9LIZ = CreativeStyleActionSheetFactory.LIZ(4041, c0s0z);
            Activity activityLJ = C2274291DtI.LJ(infiniMusicEntranceComponent);
            Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) activityLJ).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            interfaceC703660Rc9LIZ.show(supportFragmentManager, "delete_adv_music");
            return;
        }
        infiniMusicEntranceComponent.t0();
    }
}
