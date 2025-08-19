package com.ss.android.ugc.aweme.sticker.prop.presenter;

import X.C433060Grl;
import android.view.View;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS129S0101000_28;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS36S0010000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class StickerPropDetailViewModel extends JediViewModel<StickerPropDetailState> {
    public FollowShotDetailParam a;

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new StickerPropDetailState(null, null, null, null, null, null, null, null, null);
    }

    public final void el1() {
        setState(AFLambdaS386S0000000_28.get$arr$(152));
    }

    public final void al1(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        setState(new ALambdaS912S0100000_28(view, 378));
    }

    public final void bl1(NewFaceStickerBean newFaceStickerBean) {
        setState(new ALambdaS912S0100000_28(newFaceStickerBean, 379));
    }

    public final void cl1(AiPortraitModelListResponse aiPortraitModelListResponse) {
        setState(new ALambdaS912S0100000_28(aiPortraitModelListResponse, 380));
    }

    public final void dl1(C433060Grl c433060Grl) {
        setState(new ALambdaS912S0100000_28(c433060Grl, 381));
    }

    public final void gl1(boolean z) {
        setState(new ALambdaS36S0010000_28(z, 2));
    }

    public final void Zk1(final String jumpUrl, final boolean z) {
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        setState(new Function1<StickerPropDetailState, StickerPropDetailState>() { // from class: com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailViewModel$clickStickerMakerEntrance$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ StickerPropDetailState invoke(StickerPropDetailState stickerPropDetailState) {
                StickerPropDetailState setState = stickerPropDetailState;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return setState.copy(setState.shareEnable, setState.shareClickedEvent, new JediPairEvent<>(TuplesKt.to(Boolean.valueOf(z), jumpUrl)), setState.favoriteClickedEvent, setState.favoriteStateChangedEvent, setState.currentSelectedSticker, setState.currentProfilePortraitData, setState.multiPortraitDataList, setState.customButtonClickedEvent);
            }
        });
    }

    public final void fl1(int i, NewFaceStickerBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        setState(new ALambdaS129S0101000_28(i, bean, 10));
    }

    public final void Yk1(String jumpUrl, NewFaceStickerBean bean) {
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(bean, "bean");
        setState(new ALambdaS153S1100000_28(jumpUrl, bean, 15));
    }
}
