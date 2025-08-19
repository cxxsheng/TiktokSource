package com.bytedance.android.shopping.anchorv3.commentv2.model;

import X.C0DMN;
import X.C0DU5;
import X.C0DU7;
import X.C15PA;
import X.C15SI;
import X.C15SJ;
import X.C15SK;
import X.C15SL;
import X.C15SN;
import X.C15SR;
import X.C15T5;
import X.C15WU;
import X.C20565815Sr;
import X.C20566115Su;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.response.ExtendTag;
import com.bytedance.android.ec.model.response.LynxCellData;
import com.bytedance.android.ec.model.response.NoticePopUp;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.comment.LoadState;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentMeaninglessUiVersion;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.commentv2.api.CommentResponse;
import com.bytedance.android.shopping.anchorv3.commentv2.api.SliceCellData;
import com.bytedance.android.shopping.anchorv3.commentv2.api.TabModel;
import com.bytedance.android.shopping.anchorv3.commentv2.api.ToastData;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes38.dex */
public final class CommentDataManagerNew {
    public static final /* synthetic */ int LJJ = 0;
    public final CommentViewModelV2 LIZ;
    public String LIZIZ;
    public SliceCellData LIZJ;
    public C15SI LIZLLL;
    public C15SI LJ;
    public CommentCacheManagerNew LJFF;
    public String LJI;
    public NoticePopUp LJII;
    public String LJIIIIZZ;
    public LynxCellData LJIIIZ;
    public LynxCellData LJIIJ;
    public final MutableLiveData<C15SJ> LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public String LJIJI;
    public String LJIJJ;
    public long LJIJJLI;
    public long LJIL;

    public final boolean LJI() {
        int dataType = this.LIZ.getDataType();
        if (dataType != 0) {
            if (dataType != 1) {
                if (dataType == 2) {
                    if (LJIILIIL()) {
                        if (this.LJIIZILJ || this.LJIJ) {
                            return true;
                        }
                        return false;
                    }
                    return this.LJIIZILJ;
                }
                return false;
            }
            return this.LJIJ;
        }
        return this.LJIIZILJ;
    }

    public final boolean LJIILIIL() {
        if (this.LIZ.LJJJI().isEmpty() && this.LIZ.f7014t.getId() == 1 && this.LIZ.f7014t.isStat() && this.LIZ.h == 0) {
            return true;
        }
        return false;
    }

    public CommentDataManagerNew(CommentViewModelV2 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LJIIJJI = new MutableLiveData<>();
        this.LJIIL = true;
        this.LJIILIIL = true;
        this.LJIILJJIL = true;
        this.LJIIZILJ = true;
        this.LJIJ = true;
        this.LJIJI = "";
        this.LJIJJ = "";
    }

    public final List<C0DU7> LIZIZ(List<? extends C0DU7> list) {
        List arrayList;
        if (this.LIZ.LJIIL()) {
            arrayList = C15SK.LJI(list);
        } else {
            arrayList = new ArrayList();
        }
        if (this.LIZ.LJIIL()) {
            return C15SK.LJII(arrayList);
        }
        return new ArrayList();
    }

    public final void LJIIIZ(List list) {
        if ((!list.isEmpty()) && !LJI()) {
            C0DU7 c0du7 = (C0DU7) CollectionsKt___CollectionsKt.last(list);
            if (c0du7 instanceof CommentNodeVO) {
                ((ArrayList) list).add(new C0DU7() { // from class: X.15SS
                });
            } else {
                if (!(c0du7 instanceof C0DU5) || !((C0DU5) c0du7).a.isNewNps()) {
                    return;
                }
                ((ArrayList) list).add(new C0DU7() { // from class: X.15SS
                });
            }
        }
    }

    public static List LIZJ(List commentList) {
        Intrinsics.checkNotNullParameter(commentList, "commentList");
        if (((ArrayList) commentList).isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C15T5(null, false));
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : commentList) {
            if (obj instanceof CommentNodeVO) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            Iterator it = commentList.iterator();
            while (it.hasNext()) {
                C0DU7 c0du7 = (C0DU7) it.next();
                if (c0du7 instanceof C15SL) {
                    arrayList2.add(c0du7);
                }
                if (c0du7 instanceof C20565815Sr) {
                    arrayList2.add(new C15T5((C20565815Sr) c0du7, true));
                    return arrayList2;
                }
            }
            arrayList2.add(new C15T5(null, false));
            return arrayList2;
        }
        return commentList;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom r11) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.commentv2.model.CommentDataManagerNew.LIZ(com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom):void");
    }

    public final void LJIIJJI(List list, C15SR c15sr) {
        C20566115Su c20566115SuLIZ = C15SN.LIZ(this.LJI, this.LJII);
        if (c20566115SuLIZ != null) {
            ((ArrayList) list).add(c20566115SuLIZ);
            c15sr.LIZ++;
        }
    }

    public final void LJIIL(List list, C15SR c15sr) {
        SliceCellData sliceCellData = this.LIZJ;
        if (sliceCellData != null) {
            c15sr.LIZ++;
            ((ArrayList) list).add(new C15SL(sliceCellData));
        }
    }

    public final void LJIIJ(List list, C15SI c15si) {
        PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO;
        C15SI c15si2;
        C15SI c15si3;
        if (c15si != null && (promotionProductCommentSurveyDTO = c15si.LJFF) != null && this.LIZ.k && (((c15si2 = this.LIZLLL) != null && c15si2.LJFF != null) || ((c15si3 = this.LJ) != null && c15si3.LJFF != null))) {
            C15SK.LIZJ(list, promotionProductCommentSurveyDTO);
        }
        LynxCellData lynxCellData = this.LJIIJ;
        if (lynxCellData != null) {
            CommentViewModelV2 commentViewModelV2 = this.LIZ;
            if (commentViewModelV2.l) {
                C15SK.LIZIZ(list, lynxCellData, commentViewModelV2.u);
            }
        }
    }

    public final void LJII(List list, C15SR c15sr) {
        long j;
        LynxCellData lynxCellData = this.LJIIIZ;
        if (lynxCellData != null && lynxCellData.dataValid()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C15SI c15si = this.LIZLLL;
            if (c15si != null) {
                j = c15si.LJII;
            } else {
                j = 0;
            }
            linkedHashMap.put("total_count", String.valueOf(j));
            linkedHashMap.put("data_type", String.valueOf(this.LIZ.getDataType()));
            ((ArrayList) list).add(new C0DU5(lynxCellData, linkedHashMap));
            c15sr.LIZ++;
        }
    }

    public final C20565815Sr LJFF(boolean z, CommentMeaninglessUiVersion uiVersion) {
        int i;
        Long lValueOf;
        long jLongValue;
        boolean z2;
        int iIntValue;
        long jLongValue2;
        long j;
        long j2;
        String string;
        String string2;
        String shopId;
        Long longOrNull;
        CommentViewModelV2 commentViewModelV2 = this.LIZ;
        Context context = commentViewModelV2.o;
        C15SI c15si = this.LIZLLL;
        if (c15si != null) {
            i = c15si.LJ;
        } else {
            i = 0;
        }
        if (context != null && i > 0) {
            TabModel tabModel = commentViewModelV2.f7014t;
            String productId = commentViewModelV2.getProductId();
            if (productId != null) {
                lValueOf = Long.valueOf(Long.parseLong(productId));
            } else {
                lValueOf = null;
            }
            long id = tabModel.getId();
            long tagType = tabModel.getTagType();
            ExtendTag extendTag = new ExtendTag();
            extendTag.setCounter(Integer.valueOf(i));
            String strLJJJJIZL = this.LIZ.LJJJJIZL();
            C0DMN.LIZ.getClass();
            boolean z3 = !C0DMN.LIZIZ();
            CommentParams commentParams = this.LIZ.u;
            if (commentParams != null && (shopId = commentParams.getShopId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(shopId)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            CommentViewModelV2 commentViewModelV22 = this.LIZ;
            boolean z4 = commentViewModelV22.D;
            CommentParams commentParams2 = commentViewModelV22.u;
            if (commentParams2 != null && commentParams2.enableTagRevision()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Intrinsics.checkNotNullParameter(uiVersion, "uiVersion");
            Integer counter = extendTag.getCounter();
            if (counter != null && (iIntValue = counter.intValue()) > 0) {
                Bundle bundle = new Bundle();
                if (lValueOf != null) {
                    jLongValue2 = lValueOf.longValue();
                } else {
                    jLongValue2 = 0;
                }
                bundle.putLong("product_id", jLongValue2);
                CommentTabTypeEnum commentTabTypeEnum = CommentTabTypeEnum.STAT;
                if (tagType == commentTabTypeEnum.getType()) {
                    j = id;
                } else {
                    j = -1;
                }
                bundle.putLong("stat_id", j);
                if (tagType == CommentTabTypeEnum.TAG.getType()) {
                    j2 = id;
                } else {
                    j2 = -1;
                }
                bundle.putLong("tag_id", j2);
                bundle.putString("sku_request_param", strLJJJJIZL);
                bundle.putBoolean("is_shop", z3);
                bundle.putLong("shop_id", jLongValue);
                bundle.putBoolean("need_adapt_addr", z4);
                if (id == CommentStatIdEnum.ALL.getStatId() && tagType == commentTabTypeEnum.getType()) {
                    string = ResourceHelper.Companion.getString(context, R.string.__res_0x7f112879, Integer.valueOf(iIntValue));
                } else {
                    string = ResourceHelper.Companion.getString(context, R.string.__res_0x7f11287a, new Object[0]);
                }
                HashMap map = new HashMap();
                if (lValueOf == null || (string2 = lValueOf.toString()) == null) {
                    string2 = "";
                }
                map.put("product_id", string2);
                map.put("num", String.valueOf(iIntValue));
                return new C20565815Sr(string, bundle, z, map, null, null, iIntValue, z2, id, uiVersion, 48);
            }
            return null;
        }
        return null;
    }

    public static void LJIIIIZZ(List list, C15SR c15sr, C15SI c15si, boolean z) {
        List<CommentNodeVO> list2;
        if (c15si != null && (list2 = c15si.LIZ) != null) {
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                CommentNodeVO commentNodeVO = (CommentNodeVO) obj;
                commentNodeVO.setSameComment(z);
                commentNodeVO.setCommentIndex(c15sr.LIZIZ);
                commentNodeVO.setCommentRank(i + c15sr.LIZ);
                c15sr.LIZIZ++;
                ((ArrayList) list).add(commentNodeVO);
                i = i2;
            }
        }
    }

    public final void LIZLLL(boolean z, long j, boolean z2, CommentRefreshFrom commentRefreshFrom) {
        int dataType = this.LIZ.getDataType();
        if (dataType != 0) {
            if (dataType != 1) {
                if (dataType == 2) {
                    if (this.LJIILJJIL) {
                        this.LJIILJJIL = false;
                        LJ(z, j, z2, false, commentRefreshFrom);
                        LJ(z, j, z2, true, commentRefreshFrom);
                        return;
                    } else if (this.LJIIZILJ) {
                        LJ(z, j, z2, false, commentRefreshFrom);
                        return;
                    } else {
                        if (this.LJIJ) {
                            LJ(z, j, z2, true, commentRefreshFrom);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (this.LJIJ) {
                LJ(z, j, z2, true, commentRefreshFrom);
                return;
            }
            return;
        }
        if (this.LJIIZILJ) {
            LJ(z, j, z2, false, commentRefreshFrom);
        }
    }

    public final void LJIILJJIL(C15SI c15si, List<? extends C0DU7> list, CommentRefreshFrom commentRefreshFrom, List<? extends C0DU7> list2) {
        LoadState loadState;
        if (c15si != null) {
            MutableLiveData<C15SJ> mutableLiveData = this.LJIIJJI;
            boolean zLJIIL = this.LIZ.LJIIL();
            if (this.LIZ.getDataType() == 2) {
                if (this.LJIIZILJ) {
                    C15SI c15si2 = this.LIZLLL;
                    if (c15si2 != null) {
                        loadState = c15si2.LIZJ;
                        if (loadState == null) {
                        }
                    }
                    loadState = LoadState.LOADED;
                } else {
                    if (this.LJIJ) {
                        C15SI c15si3 = this.LJ;
                        if (c15si3 != null) {
                            loadState = c15si3.LIZJ;
                        }
                        loadState = LoadState.LOADED;
                    } else {
                        loadState = LoadState.LOADED;
                    }
                    if (loadState == null) {
                        loadState = LoadState.LOADED;
                    }
                }
            } else {
                loadState = c15si.LIZJ;
            }
            mutableLiveData.postValue(new C15SJ(list, null, list2, false, loadState, commentRefreshFrom, c15si.LIZLLL, LJI(), c15si.LJFF, zLJIIL, MessageConstant.MessageType.MESSAGE_SMS_DATA));
        }
    }

    public final List<CommentNodeVO> LJIILL(boolean z, C15SI c15si, CommentResponse commentResponse, boolean z2) {
        List<PromotionProductCommentDTO> comments;
        String str;
        List<CommentNodeVO> list;
        if (commentResponse != null) {
            String noticeDesc = commentResponse.getNoticeDesc();
            if (noticeDesc != null && AnchorV3ParamKt.isNotNullOrEmpty(noticeDesc)) {
                this.LJI = noticeDesc;
            }
            NoticePopUp noticePopUp = commentResponse.getNoticePopUp();
            if (noticePopUp != null) {
                this.LJII = noticePopUp;
            }
            String productName = commentResponse.getProductName();
            if (productName != null && AnchorV3ParamKt.isNotNullOrEmpty(productName)) {
                this.LIZIZ = productName;
            }
            List<PromotionProductSkuStruct> skuInfo = commentResponse.getSkuInfo();
            if (skuInfo != null && (!skuInfo.isEmpty())) {
                CommentViewModelV2 commentViewModelV2 = this.LIZ;
                C15PA c15pa = new C15PA(skuInfo);
                commentViewModelV2.getClass();
                commentViewModelV2.w.postValue(c15pa);
            }
            ToastData toastData = commentResponse.getToastData();
            if (toastData != null) {
                CommentViewModelV2 commentViewModelV22 = this.LIZ;
                commentViewModelV22.getClass();
                commentViewModelV22.x.postValue(toastData);
            }
            List<PromotionProductCommentDTO> comments2 = commentResponse.getComments();
            if (comments2 != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = comments2.iterator();
                while (it.hasNext()) {
                    Long id = ((PromotionProductCommentDTO) it.next()).getId();
                    if (id != null) {
                        arrayList.add(id);
                    }
                }
                if (z2) {
                    this.LJIJJ = arrayList.toString();
                } else {
                    this.LJIJI = arrayList.toString();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (!z && c15si != null && (list = c15si.LIZ) != null) {
            arrayList2.addAll(list);
        }
        if (commentResponse != null && (comments = commentResponse.getComments()) != null) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(comments, 10));
            for (PromotionProductCommentDTO promotionProductCommentDTO : comments) {
                Map<String, String> extraInfo = commentResponse.getExtraInfo();
                if (extraInfo != null) {
                    str = extraInfo.get("gold_card_schema");
                } else {
                    str = null;
                }
                arrayList3.add(C15WU.LIZJ(promotionProductCommentDTO, true, 0, 0, str));
            }
            arrayList2.addAll(arrayList3);
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015c A[PHI: r24
      0x015c: PHI (r24v1 boolean) = (r24v9 boolean), (r24v10 boolean) binds: [B:91:0x0154, B:10:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(final boolean r30, long r31, boolean r33, final boolean r34, final com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom r35) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.commentv2.model.CommentDataManagerNew.LJ(boolean, long, boolean, boolean, com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom):void");
    }
}
