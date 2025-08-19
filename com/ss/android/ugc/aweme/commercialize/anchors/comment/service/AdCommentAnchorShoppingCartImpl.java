package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import X.C1031970cqu;
import X.C1052020dNF;
import X.C19818112Zc;
import X.InterfaceC1028780cll;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class AdCommentAnchorShoppingCartImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorShoppingCartImpl LIZIZ;

    public static AdCommentAnchorShoppingCartImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorShoppingCartImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorShoppingCartImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.AD_SHOPPING_CART_ANCHOR_TYPE;
    }

    @Override // X.AbstractC1076340e0T, com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJFF(C1031970cqu serviceParam, CommentAnchorViewTag viewTag, CommonAnchorStruct anchorInfo, InterfaceC1028780cll anchorAction) throws JSONException {
        int rit;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(anchorAction, "anchorAction");
        super.LJFF(serviceParam, viewTag, anchorInfo, anchorAction);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(C1052020dNF.LIZIZ(serviceParam.LIZ));
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("comment_ad", awemeRawAdLIZIZ, "click_product", null);
        if (awemeRawAdLIZIZ != null) {
            rit = awemeRawAdLIZIZ.getRit();
        } else {
            rit = -1;
        }
        c19818112ZcLJ.LIZJ(Integer.valueOf(rit), "ad_rit");
        c19818112ZcLJ.LJIIIZ();
        return true;
    }
}
