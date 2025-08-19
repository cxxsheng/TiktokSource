package com.bytedance.android.shopping.anchorv4.vm;

import X.C332350Cti;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class AnchorV4VM$showSku$1 extends Lambda implements Function1<AnchorV4State, AnchorV4State> {
    public final /* synthetic */ C332350Cti $actionParams;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4VM$showSku$1(C332350Cti c332350Cti) {
        super(1);
        this.$actionParams = c332350Cti;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ AnchorV4State invoke(AnchorV4State anchorV4State) {
        BottomButtonVO bottomButtonVOCopy;
        AnchorV4State setState = anchorV4State;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        BottomButtonVO bottomButtonVO = setState.getBottomButtonVO();
        if (bottomButtonVO != null) {
            bottomButtonVOCopy = bottomButtonVO.copy(bottomButtonVO.leftItems, bottomButtonVO.rightButtons, bottomButtonVO.rightButtonsSmallMode, bottomButtonVO.rightButtonDivider, bottomButtonVO.tipVO, bottomButtonVO.lynxTip, bottomButtonVO.superMarketVO, bottomButtonVO.bottomValidHeightRatio, bottomButtonVO.bottomButtonConfig, new Action<>(this.$actionParams), bottomButtonVO.component);
        } else {
            bottomButtonVOCopy = null;
        }
        return setState.copy(setState.componentVOS, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, bottomButtonVOCopy, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, setState.pendantContainerVO, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, setState.loadingMore, setState.hasMore, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
    }
}
