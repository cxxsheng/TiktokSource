package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.source;

import X.C897600Z3b;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.UiInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes15.dex */
public final class SearchAiDataUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FeedStructModel parentStruct, C897600Z3b c897600Z3b) {
        Intrinsics.checkNotNullParameter(parentStruct, "parentStruct");
        parentStruct.traverseLeafNode(new ALambdaS905S0100000_21(c897600Z3b, 150));
    }

    public static void LIZIZ(FeedStructModel feedStructModel, C897600Z3b c897600Z3b) {
        UiInfo uiInfoLIZLLL;
        UiInfo uiInfoLIZLLL2;
        UiInfo uiInfoLIZLLL3;
        UiInfo uiInfoLIZLLL4;
        int i;
        RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
        if (renderInfoItem != null && (uiInfoLIZLLL4 = renderInfoItem.LIZLLL()) != null) {
            if (c897600Z3b != null) {
                i = c897600Z3b.LIZLLL;
            } else {
                i = R.color.__res_0x7f060114;
            }
            uiInfoLIZLLL4.LJIILJJIL(Integer.valueOf(i));
        }
        RenderInfoItem renderInfoItem2 = feedStructModel.getRenderInfoItem();
        if (renderInfoItem2 != null && (uiInfoLIZLLL3 = renderInfoItem2.LIZLLL()) != null) {
            uiInfoLIZLLL3.LJIJI(4);
        }
        RenderInfoItem renderInfoItem3 = feedStructModel.getRenderInfoItem();
        if (renderInfoItem3 != null && (uiInfoLIZLLL2 = renderInfoItem3.LIZLLL()) != null) {
            uiInfoLIZLLL2.LJIJJLI(true);
        }
        RenderInfoItem renderInfoItem4 = feedStructModel.getRenderInfoItem();
        if (renderInfoItem4 != null && (uiInfoLIZLLL = renderInfoItem4.LIZLLL()) != null) {
            uiInfoLIZLLL.LJIILL(true);
        }
    }

    public static void LIZJ(FeedStructModel parentStruct, final C897600Z3b c897600Z3b) {
        final int iIntValue;
        Intrinsics.checkNotNullParameter(parentStruct, "parentStruct");
        if (AnswerUtilsKt.LJII(parentStruct)) {
            parentStruct.traverseLeafNode(new ALambdaS905S0100000_21(c897600Z3b, 151));
            if (c897600Z3b != null && c897600Z3b.LIZ == 0) {
                return;
            }
            Integer leafCount = parentStruct.getLeafCount();
            if (leafCount != null && (iIntValue = leafCount.intValue()) > 1) {
                final Ref.IntRef intRef = new Ref.IntRef();
                parentStruct.traverseLeafNodeOrder(new Function1<FeedStructModel, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.source.SearchAiDataUtil$updateFusionStyleData$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FeedStructModel feedStructModel) {
                        UiInfo uiInfoLIZLLL;
                        UiInfo uiInfoLIZLLL2;
                        UiInfo uiInfoLIZLLL3;
                        UiInfo uiInfoLIZLLL4;
                        UiInfo uiInfoLIZLLL5;
                        UiInfo uiInfoLIZLLL6;
                        boolean z;
                        FeedStructModel it = feedStructModel;
                        Intrinsics.checkNotNullParameter(it, "it");
                        Integer layoutType = it.getLayoutType();
                        if (layoutType == null || layoutType.intValue() != 2) {
                            int i = intRef.element;
                            boolean z2 = false;
                            if (i == 0) {
                                RenderInfoItem renderInfoItem = it.getRenderInfoItem();
                                if (renderInfoItem != null && (uiInfoLIZLLL6 = renderInfoItem.LIZLLL()) != null) {
                                    C897600Z3b c897600Z3b2 = c897600Z3b;
                                    if (c897600Z3b2 != null && c897600Z3b2.LIZIZ) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    uiInfoLIZLLL6.LJIJJLI(!z);
                                }
                                RenderInfoItem renderInfoItem2 = it.getRenderInfoItem();
                                if (renderInfoItem2 != null && (uiInfoLIZLLL5 = renderInfoItem2.LIZLLL()) != null) {
                                    uiInfoLIZLLL5.LJIILL(false);
                                }
                            } else if (i == iIntValue - 1) {
                                RenderInfoItem renderInfoItem3 = it.getRenderInfoItem();
                                if (renderInfoItem3 != null && (uiInfoLIZLLL4 = renderInfoItem3.LIZLLL()) != null) {
                                    uiInfoLIZLLL4.LJIJJLI(false);
                                }
                                RenderInfoItem renderInfoItem4 = it.getRenderInfoItem();
                                if (renderInfoItem4 != null && (uiInfoLIZLLL3 = renderInfoItem4.LIZLLL()) != null) {
                                    C897600Z3b c897600Z3b3 = c897600Z3b;
                                    if (c897600Z3b3 != null && c897600Z3b3.LIZJ) {
                                        z2 = true;
                                    }
                                    uiInfoLIZLLL3.LJIILL(!z2);
                                }
                            } else {
                                RenderInfoItem renderInfoItem5 = it.getRenderInfoItem();
                                if (renderInfoItem5 != null && (uiInfoLIZLLL2 = renderInfoItem5.LIZLLL()) != null) {
                                    uiInfoLIZLLL2.LJIJJLI(false);
                                }
                                RenderInfoItem renderInfoItem6 = it.getRenderInfoItem();
                                if (renderInfoItem6 != null && (uiInfoLIZLLL = renderInfoItem6.LIZLLL()) != null) {
                                    uiInfoLIZLLL.LJIILL(false);
                                }
                            }
                        }
                        intRef.element++;
                        return Unit.INSTANCE;
                    }
                });
            } else {
                parentStruct.traverseLeafNode(new ALambdaS905S0100000_21(c897600Z3b, 152));
            }
        }
    }
}
