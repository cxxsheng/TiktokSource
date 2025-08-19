package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import X.C1380100luP;
import X.C1380200luZ;
import X.C2274291DtI;
import X.C739390Ssg;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class StickerPanelUIComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function3<C1380200luZ, Integer, Function0<? extends Unit>, Unit> {
    public StickerPanelUIComponent$sceneActions$1$8(Object obj) {
        super(3, obj, StickerPanelUIComponent.class, "onClickSearchItem", "onClickSearchItem(Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/feature/model/InfoStickerEffectContentModel;ILkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(C1380200luZ c1380200luZ, Integer num, Function0<? extends Unit> function0) {
        invoke(c1380200luZ, num.intValue(), (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    public final void invoke(C1380200luZ p0, int i, Function0<Unit> p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p2, "p2");
        StickerPanelUIComponent stickerPanelUIComponent = (StickerPanelUIComponent) this.receiver;
        stickerPanelUIComponent.s0().G00("search", LiveAudienceAvatarConfig.DEFAULT, "search", i, true, p0.LIZ.getId(), null, null, false);
        if (!NetworkUtils.isNetworkAvailable(C2274291DtI.LJFF(stickerPanelUIComponent))) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(stickerPanelUIComponent), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
        } else {
            stickerPanelUIComponent.B0().yD(p0, i, new C1380100luP(p0, p2, stickerPanelUIComponent));
        }
    }
}
