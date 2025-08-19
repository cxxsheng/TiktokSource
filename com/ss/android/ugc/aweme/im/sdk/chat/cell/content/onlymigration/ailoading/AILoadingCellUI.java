package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.ailoading;

import X.C05I4;
import X.C568860MCr;
import X.C571770MNw;
import X.C571810MOa;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.im.infra.utils.LayoutParamsExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AILoadingCellUI extends TextOnlyCellUI {
    public static final C571810MOa Companion = new Object() { // from class: X.0MOa
    };
    public final Lazy lottieView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 537));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public void resetItemViewLayoutParams(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public int textContainerResId() {
        return R.layout.__res_0x7f0d193c;
    }

    private final LottieAnimationView getLottieView() {
        return (LottieAnimationView) this.lottieView$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getLottieView().pauseAnimation();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id._0a4_res_0x7f0aab8e, false, false, 6);
    }

    private final void updateMsgTimeLine() {
        TimeCellLogic timeCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (timeCellLogic = (TimeCellLogic) cellInteractLIZ.LJIJI(TimeCellLogic.class)) != null) {
            timeCellLogic.hideTime();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        String str;
        super.onAttachedToWindow();
        LottieAnimationView lottieView = getLottieView();
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            str = "ai_response_loading_night.json";
        } else {
            str = "ai_response_loading.json";
        }
        lottieView.setAnimation(str);
        getLottieView().playAnimation();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        ViewGroup textContentContainer = getTextContentContainer();
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LayoutParamsExtKt.LJFF(textContentContainer, C568860MCr.LIZ(context, 65.0d));
        ViewGroup textContentContainer2 = getTextContentContainer();
        Context context2 = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        LayoutParamsExtKt.LIZIZ(textContentContainer2, C568860MCr.LIZ(context2, 40.0d));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextOnlyState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public void onBindState(TextOnlyState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState(state, i, payloads);
        updateMsgTimeLine();
    }
}
