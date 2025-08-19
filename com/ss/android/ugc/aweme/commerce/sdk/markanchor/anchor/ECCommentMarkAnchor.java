package com.ss.android.ugc.aweme.commerce.sdk.markanchor.anchor;

import X.C1028480clH;
import X.C1028800cln;
import X.C1031970cqu;
import X.C1052020dNF;
import X.C1994307ko;
import X.C562730LvQ;
import X.InterfaceC1028780cll;
import X.InterfaceC1028790clm;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.IMarkAnchorService;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.btm.BtmPointConst;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ECCommentMarkAnchor implements ICommentAnchorService {
    public static volatile ECCommentMarkAnchor LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(253));

    public static ECCommentMarkAnchor LJIIJ() {
        if (LIZIZ == null) {
            synchronized (ECCommentMarkAnchor.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECCommentMarkAnchor();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.EC_MARK_ANCHOR;
    }

    public final String LJIIJJI(C1031970cqu c1031970cqu) {
        VideoCommentPageParam videoCommentPageParam;
        String eventType;
        InterfaceC1028790clm interfaceC1028790clm = c1031970cqu.LIZJ;
        if (!(interfaceC1028790clm instanceof VideoCommentPageParam) || (videoCommentPageParam = (VideoCommentPageParam) interfaceC1028790clm) == null || (eventType = videoCommentPageParam.getEventType()) == null) {
            return "";
        }
        return eventType;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LIZIZ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZLLL(c1031970cqu, commonAnchorStruct);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJII(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LJFF(c1031970cqu, commonAnchorStruct);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZJ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZ(c1031970cqu, commonAnchorStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZLLL(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZIZ(c1031970cqu, commonAnchorStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LJ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZJ(c1031970cqu, commonAnchorStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJI(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo, boolean z) {
        String str;
        Aweme awemeLIZIZ;
        AnchorAction anchorAction;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Context context = serviceParam.LIZIZ;
        if (context == null) {
            return;
        }
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = anchorInfo.basicInfo;
        View view = null;
        if (commonAnchorBasicInfoStruct != null && (anchorAction = commonAnchorBasicInfoStruct.action) != null) {
            str = anchorAction.schema;
        } else {
            str = null;
        }
        CommentRoot<?> commentRoot = serviceParam.LIZ;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        C1994307ko.b.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(context);
        C1028480clH.LIZ.getClass();
        Long lLIZJ = C1028480clH.LIZJ(str);
        if (lLIZJ != null) {
            ((IMarkAnchorService) this.LIZ.getValue()).LIZ(lLIZJ.longValue());
        }
        Fragment fragment = serviceParam.LJFF;
        if (fragment != null) {
            view = fragment.getView();
        }
        LJIIL("product_entrance_show", feedParamLIZ, awemeLIZIZ, view, serviceParam);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJFF(C1031970cqu serviceParam, CommentAnchorViewTag viewTag, CommonAnchorStruct anchorInfo, InterfaceC1028780cll anchorAction) {
        String str;
        Aweme awemeLIZIZ;
        View view;
        AnchorAction anchorAction2;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(anchorAction, "anchorAction");
        Context context = serviceParam.LIZIZ;
        if (context == null) {
            return false;
        }
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = anchorInfo.basicInfo;
        View view2 = null;
        if (commonAnchorBasicInfoStruct != null && (anchorAction2 = commonAnchorBasicInfoStruct.action) != null) {
            str = anchorAction2.schema;
        } else {
            str = null;
        }
        CommentRoot<?> commentRoot = serviceParam.LIZ;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        C1994307ko.b.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(context);
        IMarkAnchorService iMarkAnchorService = (IMarkAnchorService) this.LIZ.getValue();
        C1028480clH c1028480clH = C1028480clH.LIZ;
        String btm = BtmPointConst.COMMENT_MARK_ANCHOR.getBtm();
        Fragment fragment = serviceParam.LJFF;
        if (fragment != null) {
            view = fragment.getView();
        } else {
            view = null;
        }
        c1028480clH.getClass();
        String strLIZIZ = C1028480clH.LIZIZ(view, btm);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ecom_entrance_form", "comment_cart_tag");
        linkedHashMap.put("enter_from", LJIIJJI(serviceParam));
        linkedHashMap.put("source_page", LJIIJJI(serviceParam));
        iMarkAnchorService.LIZJ(context, str, feedParamLIZ, awemeLIZIZ, null, strLIZIZ, linkedHashMap);
        Fragment fragment2 = serviceParam.LJFF;
        if (fragment2 != null) {
            view2 = fragment2.getView();
        }
        LJIIL("product_entrance_click", feedParamLIZ, awemeLIZIZ, view2, serviceParam);
        return true;
    }

    public final void LJIIL(String str, FeedParam feedParam, Aweme aweme, View view, C1031970cqu c1031970cqu) {
        String str2;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAction anchorAction;
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (anchorAction = commonAnchorBasicInfoStruct.action) != null) {
            str2 = anchorAction.schema;
        } else {
            str2 = null;
        }
        C1028480clH c1028480clH = C1028480clH.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ecom_entrance_form", "comment_cart_tag");
        linkedHashMap.put("enter_from", LJIIJJI(c1031970cqu));
        linkedHashMap.put("source_page", LJIIJJI(c1031970cqu));
        String btm = BtmPointConst.COMMENT_MARK_ANCHOR.getBtm();
        c1028480clH.getClass();
        linkedHashMap.putAll(C1028480clH.LIZ(btm, view));
        C1028480clH.LJ(str, str2, feedParam, aweme, linkedHashMap);
    }
}
