package kotlin.jvm.internal;

import X.C0DSK;
import X.C15SC;
import X.C15SE;
import X.C15SF;
import X.C15SI;
import X.C15WU;
import com.bytedance.android.ec.model.response.LynxCellData;
import com.bytedance.android.ec.model.response.NoticePopUp;
import com.bytedance.android.ec.model.response.PromotionCommentsDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.comment.LoadState;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.shopping.anchorv3.commentv2.monitor.CommentPerformanceMonitor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes38.dex */
public class ALambdaS104S0210000_42 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.Collection] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS104S0210000_42 aLambdaS104S0210000_42, Object obj, Object obj2) {
        ?? EmptyList;
        String str;
        C15SI c15si;
        List<CommentNodeVO> list;
        PromotionCommentsDTO promotionCommentsDTO = (PromotionCommentsDTO) obj2;
        if (((Boolean) obj).booleanValue() && promotionCommentsDTO != null) {
            C15SE c15se = (C15SE) aLambdaS104S0210000_42.l1;
            boolean z = aLambdaS104S0210000_42.z2;
            StatTagItem statTagItem = (StatTagItem) aLambdaS104S0210000_42.l0;
            PromotionProductCommentSurveyDTO surveyV2 = null;
            if (z) {
                c15se.LIZLLL = null;
            } else {
                c15se.getClass();
            }
            ArrayList arrayList = new ArrayList();
            if (!z && (c15si = c15se.LIZLLL) != null && (list = c15si.LIZ) != null) {
                arrayList.addAll(list);
            }
            List<PromotionProductCommentDTO> comments = promotionCommentsDTO.getComments();
            if (comments != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(comments, 10));
                for (PromotionProductCommentDTO promotionProductCommentDTO : comments) {
                    Map<String, String> extraInfo = promotionCommentsDTO.getExtraInfo();
                    if (extraInfo != null) {
                        str = extraInfo.get("gold_card_schema");
                    } else {
                        str = null;
                    }
                    EmptyList.add(C15WU.LIZJ(promotionProductCommentDTO, true, 0, 0, str));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(EmptyList);
            if (!z) {
                C15SI c15si2 = c15se.LIZLLL;
                if (c15si2 != null) {
                    surveyV2 = c15si2.LJFF;
                }
            } else {
                surveyV2 = promotionCommentsDTO.getSurveyV2();
            }
            c15se.LIZLLL = new C15SI(arrayList, promotionCommentsDTO.getHasMore(), LoadState.LOADED, 1, null, statTagItem.isStat(), 0, surveyV2, 0L, 1700);
            c15se.LJIIZILJ += c15se.LIZ.v;
            c15se.LJIILL = promotionCommentsDTO.getHasMore();
            c15se.LJIIL = true;
            c15se.LJIIIIZZ();
        } else {
            ((C15SE) aLambdaS104S0210000_42.l1).LJFF(true, aLambdaS104S0210000_42.z2, (StatTagItem) aLambdaS104S0210000_42.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fb  */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.Collection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS104S0210000_42 r19, java.lang.Object r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS104S0210000_42.invoke$0(kotlin.jvm.internal.ALambdaS104S0210000_42, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014e  */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS104S0210000_42 r16, java.lang.Object r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS104S0210000_42.invoke$2(kotlin.jvm.internal.ALambdaS104S0210000_42, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS104S0210000_42 aLambdaS104S0210000_42, Object obj, Object obj2) {
        ?? EmptyList;
        int size;
        String str;
        C15SI c15si;
        List<CommentNodeVO> list;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PromotionCommentsDTO promotionCommentsDTO = (PromotionCommentsDTO) obj2;
        Lazy<Map<String, CommentPerformanceMonitor>> lazy = CommentPerformanceMonitor.LJIIJ;
        C15SC.LIZ(((CommentRefreshFrom) aLambdaS104S0210000_42.l0).getPerfMobKey()).LJIIIIZZ = System.currentTimeMillis();
        if (zBooleanValue && promotionCommentsDTO != null) {
            C15SF c15sf = (C15SF) aLambdaS104S0210000_42.l1;
            boolean z = aLambdaS104S0210000_42.z2;
            CommentRefreshFrom commentRefreshFrom = (CommentRefreshFrom) aLambdaS104S0210000_42.l0;
            PromotionProductCommentSurveyDTO surveyV2 = null;
            if (z) {
                c15sf.LIZLLL = null;
                LynxCellData commentNpsData = promotionCommentsDTO.getCommentNpsData();
                if (commentNpsData != null) {
                    c15sf.LJIIJ = commentNpsData;
                }
            } else {
                c15sf.getClass();
            }
            String noticeDesc = promotionCommentsDTO.getNoticeDesc();
            if (noticeDesc != null && AnchorV3ParamKt.isNotNullOrEmpty(noticeDesc)) {
                c15sf.LJI = noticeDesc;
            }
            NoticePopUp noticePopUp = promotionCommentsDTO.getNoticePopUp();
            if (noticePopUp != null) {
                c15sf.LJII = noticePopUp;
            }
            ArrayList arrayList = new ArrayList();
            if (!z && (c15si = c15sf.LIZLLL) != null && (list = c15si.LIZ) != null) {
                arrayList.addAll(list);
            }
            List<PromotionProductCommentDTO> comments = promotionCommentsDTO.getComments();
            if (comments != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(comments, 10));
                for (PromotionProductCommentDTO promotionProductCommentDTO : comments) {
                    Map<String, String> extraInfo = promotionCommentsDTO.getExtraInfo();
                    if (extraInfo != null) {
                        str = extraInfo.get("gold_card_schema");
                    } else {
                        str = null;
                    }
                    EmptyList.add(C15WU.LIZJ(promotionProductCommentDTO, true, 0, 0, str));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(EmptyList);
            if (!z) {
                C15SI c15si2 = c15sf.LIZLLL;
                if (c15si2 != null) {
                    surveyV2 = c15si2.LJFF;
                }
            } else {
                surveyV2 = promotionCommentsDTO.getSurveyV2();
            }
            c15sf.LIZLLL = new C15SI(arrayList, promotionCommentsDTO.getHasMore(), LoadState.LOADED, 1, commentRefreshFrom, false, 0, surveyV2, 0L, 1732);
            if (C0DSK.LIZJ()) {
                long j = c15sf.LJIL;
                List<PromotionProductCommentDTO> comments2 = promotionCommentsDTO.getComments();
                if (comments2 != null) {
                    size = comments2.size();
                } else {
                    size = 0;
                }
                c15sf.LJIL = j + size;
            } else {
                c15sf.LJIL += c15sf.LIZ.g;
            }
            c15sf.LJIILJJIL = false;
            c15sf.LJIJJ = promotionCommentsDTO.getHasMore();
            c15sf.LJIIZILJ = true;
            c15sf.LJII(commentRefreshFrom);
        } else {
            ((C15SF) aLambdaS104S0210000_42.l1).LJFF(true, aLambdaS104S0210000_42.z2, (CommentRefreshFrom) aLambdaS104S0210000_42.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0210000_42(C15SE c15se, boolean z, StatTagItem statTagItem, int i) {
        super(2);
        this.$t = i;
        this.l1 = c15se;
        this.z2 = z;
        this.l0 = statTagItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0210000_42(CommentRefreshFrom commentRefreshFrom, C15SF c15sf, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentRefreshFrom;
        this.l1 = c15sf;
        this.z2 = z;
    }
}
