package kotlin.jvm.internal;

import X.AbstractC333320CvH;
import X.C0DS0;
import X.C0DSC;
import X.C0DVH;
import X.C333640Cvn;
import X.C342200DMx;
import X.C342290DNg;
import X.C343520DRz;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv4.dto.ImageOCRResponseDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryLayerItemStateManager;
import com.bytedance.android.shopping.inflow.common.action.ProductFeedActionHelper;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.product.model.FeedCardCartInfo;
import com.bytedance.android.shopping.inflow.product.model.FeedCardExtra;
import com.bytedance.android.shopping.inflow.theme.viewmodel.ThemeFeedState;
import com.bytedance.android.shopping.inflow.theme.viewmodel.ThemeFeedViewModel;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPhotoDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.IListState;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.ListViewModel;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.ss.android.ugc.aweme.R;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS61S0201000_7 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0201000_7(ListViewModel listViewModel, int i, Object obj, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = listViewModel;
        this.i2 = i;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0201000_7(ListViewModel listViewModel, int i, List list, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = listViewModel;
        this.i2 = i;
        this.l0 = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS61S0201000_7 aLambdaS61S0201000_7, Object obj) {
        ListState it = (ListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS61S0201000_7.i2 >= 0) {
            it.getList().size();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) it.getList());
        mutableList.addAll(aLambdaS61S0201000_7.i2, (List) aLambdaS61S0201000_7.l0);
        ListMiddleware listMiddleware = (ListMiddleware) aLambdaS61S0201000_7.l1;
        listMiddleware.getClass();
        listMiddleware.setSubstate(new ALambdaS480S0200000_7(mutableList, (List<Object>) listMiddleware, (ListMiddleware<State, Object, Payload>) 179));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS61S0201000_7 aLambdaS61S0201000_7, Object obj) {
        ListState it = (ListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS61S0201000_7.i2 >= 0) {
            it.getList().size();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) it.getList());
        mutableList.set(aLambdaS61S0201000_7.i2, aLambdaS61S0201000_7.l0);
        ListMiddleware listMiddleware = (ListMiddleware) aLambdaS61S0201000_7.l1;
        listMiddleware.getClass();
        listMiddleware.setSubstate(new ALambdaS480S0200000_7(mutableList, (List<Object>) listMiddleware, (ListMiddleware<State, Object, Payload>) 179));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS61S0201000_7 aLambdaS61S0201000_7, Object obj) {
        String strLJ;
        ImageOCRResponseDTO imageOCRResponseDTO = (ImageOCRResponseDTO) obj;
        TransitionPhotoDraweeView transitionPhotoDraweeView = ((C0DSC) ((TransitionViewHolder) aLambdaS61S0201000_7.l0)).a;
        C0DVH c0dvh = (C0DVH) aLambdaS61S0201000_7.l1;
        int i = c0dvh.a;
        if (i != 1) {
            if (i != 2) {
                strLJ = "";
            } else {
                strLJ = C333640Cvn.LJ(R.string.__res_0x7f11827f, Integer.valueOf(c0dvh.LLLLIL(aLambdaS61S0201000_7.i2)), imageOCRResponseDTO.getOcrTexts());
            }
        } else {
            strLJ = C333640Cvn.LJ(R.string.__res_0x7f118282, Integer.valueOf(c0dvh.LLLLIL(aLambdaS61S0201000_7.i2)), imageOCRResponseDTO.getOcrTexts());
        }
        transitionPhotoDraweeView.setContentDescription(strLJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS61S0201000_7 aLambdaS61S0201000_7, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        List<AbstractC333320CvH> list = (List) aLambdaS61S0201000_7.l0;
        int i = aLambdaS61S0201000_7.i2;
        GalleryLayerItemStateManager galleryLayerItemStateManager = (GalleryLayerItemStateManager) aLambdaS61S0201000_7.l1;
        for (AbstractC333320CvH abstractC333320CvH : list) {
            if (!abstractC333320CvH.LIZIZ.LIZJ || !abstractC333320CvH.LIZ(i) || !galleryLayerItemStateManager.LIZLLL) {
                if (abstractC333320CvH.LIZ(i)) {
                    View view = abstractC333320CvH.LIZ;
                    galleryLayerItemStateManager.getClass();
                    GalleryLayerItemStateManager.LJIIIZ(view, fFloatValue, 1.0f, abstractC333320CvH);
                } else {
                    galleryLayerItemStateManager.getClass();
                    GalleryLayerItemStateManager.LJIIIZ(abstractC333320CvH.LIZ, 1 - fFloatValue, 0.0f, abstractC333320CvH);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS61S0201000_7 aLambdaS61S0201000_7, Object obj) {
        IListState setState = (IListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List list = setState.getSubstate().getList();
        if (aLambdaS61S0201000_7.i2 >= 0) {
            list.size();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        mutableList.set(aLambdaS61S0201000_7.i2, ((Function1) aLambdaS61S0201000_7.l0).invoke(mutableList.get(aLambdaS61S0201000_7.i2)));
        ListState substate = setState.getSubstate();
        Object objNewSubstate = setState.newSubstate(substate.copy(substate.payload, mutableList, substate.refresh, substate.loadMore, ((ListViewModel) aLambdaS61S0201000_7.l1).createEmpty(setState.getSubstate(), mutableList)));
        Intrinsics.checkNotNull(objNewSubstate, "null cannot be cast to non-null type S of com.bytedance.jedi.arch.ext.list.ListViewModel");
        return (IListState) objNewSubstate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS61S0201000_7 aLambdaS61S0201000_7, Object obj) {
        String strLJ;
        ImageOCRResponseDTO imageOCRResponseDTO = (ImageOCRResponseDTO) obj;
        TransitionPhotoDraweeView transitionPhotoDraweeView = ((C0DSC) ((TransitionViewHolder) aLambdaS61S0201000_7.l0)).a;
        C343520DRz c343520DRz = (C343520DRz) aLambdaS61S0201000_7.l1;
        int i = c343520DRz.a;
        if (i != 1) {
            if (i != 2) {
                strLJ = "";
            } else {
                strLJ = C333640Cvn.LJ(R.string.__res_0x7f11827f, Integer.valueOf(c343520DRz.LLLLIL(aLambdaS61S0201000_7.i2)), imageOCRResponseDTO.getOcrTexts());
            }
        } else {
            strLJ = C333640Cvn.LJ(R.string.__res_0x7f118282, Integer.valueOf(c343520DRz.LLLLIL(aLambdaS61S0201000_7.i2)), imageOCRResponseDTO.getOcrTexts());
        }
        transitionPhotoDraweeView.setContentDescription(strLJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS61S0201000_7 aLambdaS61S0201000_7, Object obj) {
        String strLJ;
        ImageOCRResponseDTO imageOCRResponseDTO = (ImageOCRResponseDTO) obj;
        TransitionPhotoDraweeView transitionPhotoDraweeView = ((C0DSC) ((TransitionViewHolder) aLambdaS61S0201000_7.l0)).a;
        C0DS0 c0ds0 = (C0DS0) aLambdaS61S0201000_7.l1;
        int i = c0ds0.a;
        if (i != 1) {
            if (i != 2) {
                strLJ = "";
            } else {
                strLJ = C333640Cvn.LJ(R.string.__res_0x7f11827f, Integer.valueOf(c0ds0.LLLLIL(aLambdaS61S0201000_7.i2)), imageOCRResponseDTO.getOcrTexts());
            }
        } else {
            strLJ = C333640Cvn.LJ(R.string.__res_0x7f118282, Integer.valueOf(c0ds0.LLLLIL(aLambdaS61S0201000_7.i2)), imageOCRResponseDTO.getOcrTexts());
        }
        transitionPhotoDraweeView.setContentDescription(strLJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS61S0201000_7 aLambdaS61S0201000_7, Object obj) {
        IListState setState = (IListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List list = setState.getSubstate().getList();
        if (aLambdaS61S0201000_7.i2 >= 0) {
            list.size();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        mutableList.add(aLambdaS61S0201000_7.i2, aLambdaS61S0201000_7.l0);
        ListState substate = setState.getSubstate();
        Object objNewSubstate = setState.newSubstate(substate.copy(substate.payload, mutableList, substate.refresh, substate.loadMore, ((ListViewModel) aLambdaS61S0201000_7.l1).createEmpty(setState.getSubstate(), mutableList)));
        Intrinsics.checkNotNull(objNewSubstate, "null cannot be cast to non-null type S of com.bytedance.jedi.arch.ext.list.ListViewModel");
        return (IListState) objNewSubstate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS61S0201000_7 aLambdaS61S0201000_7, Object obj) {
        IListState setState = (IListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List list = setState.getSubstate().getList();
        if (aLambdaS61S0201000_7.i2 >= 0) {
            list.size();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        mutableList.addAll(aLambdaS61S0201000_7.i2, (List) aLambdaS61S0201000_7.l0);
        ListState substate = setState.getSubstate();
        Object objNewSubstate = setState.newSubstate(substate.copy(substate.payload, mutableList, substate.refresh, substate.loadMore, ((ListViewModel) aLambdaS61S0201000_7.l1).createEmpty(setState.getSubstate(), mutableList)));
        Intrinsics.checkNotNull(objNewSubstate, "null cannot be cast to non-null type S of com.bytedance.jedi.arch.ext.list.ListViewModel");
        return (IListState) objNewSubstate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS61S0201000_7 aLambdaS61S0201000_7, Object obj) {
        IListState setState = (IListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List list = setState.getSubstate().getList();
        if (aLambdaS61S0201000_7.i2 >= 0) {
            list.size();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        mutableList.set(aLambdaS61S0201000_7.i2, aLambdaS61S0201000_7.l0);
        ListState substate = setState.getSubstate();
        Object objNewSubstate = setState.newSubstate(substate.copy(substate.payload, mutableList, substate.refresh, substate.loadMore, ((ListViewModel) aLambdaS61S0201000_7.l1).createEmpty(setState.getSubstate(), mutableList)));
        Intrinsics.checkNotNull(objNewSubstate, "null cannot be cast to non-null type S of com.bytedance.jedi.arch.ext.list.ListViewModel");
        return (IListState) objNewSubstate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS61S0201000_7 aLambdaS61S0201000_7, Object obj) {
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        String productId;
        ThemeFeedViewModel themeFeedViewModel;
        C342200DMx c342200DMx;
        String updateProductIdLogExtra;
        String originLogExtra;
        FeedCardExtra extra;
        FeedCardCartInfo cartInfo;
        String cartUrl;
        ThemeFeedState it = (ThemeFeedState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((!it.getFeedCardList().isEmpty()) && (extra = it.getFeedCardList().get(0).getExtra()) != null && (cartInfo = extra.getCartInfo()) != null && (cartUrl = cartInfo.getCartUrl()) != null && cartUrl.length() != 0) {
            Uri.Builder builderBuildUpon = Uri.parse(cartUrl).buildUpon();
            String strLJIIIIZZ = C342290DNg.LJIIIIZZ((BtmItemBuilder) aLambdaS61S0201000_7.l0, null);
            if (strLJIIIIZZ != null && strLJIIIIZZ.length() != 0) {
                builderBuildUpon.appendQueryParameter("source_btm_token", strLJIIIIZZ);
            }
            ProductFeedActionHelper productFeedActionHelper = ((ThemeFeedViewModel) aLambdaS61S0201000_7.l1).b;
            if (productFeedActionHelper != null) {
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ECRouterService.INSTANCE.openSchema(productFeedActionHelper.LIZ, string);
            }
        }
        ThemeFeedViewModel themeFeedViewModel2 = (ThemeFeedViewModel) aLambdaS61S0201000_7.l1;
        C342200DMx c342200DMx2 = themeFeedViewModel2.c;
        String str = "";
        if (c342200DMx2 != null) {
            Pair<String, ? extends Object>[] pairArr = new Pair[1];
            InFeedParams inFeedParams = themeFeedViewModel2.a;
            if (inFeedParams == null || (originLogExtra = inFeedParams.getOriginLogExtra()) == null) {
                originLogExtra = "";
            }
            pairArr[0] = TuplesKt.to("label_info", originLogExtra);
            c342200DMx2.LIZ(pairArr);
        }
        C342200DMx c342200DMx3 = ((ThemeFeedViewModel) aLambdaS61S0201000_7.l1).c;
        if (c342200DMx3 != null) {
            c342200DMx3.LJIIJ(aLambdaS61S0201000_7.i2, (BtmItemBuilder) aLambdaS61S0201000_7.l0);
        }
        int i = aLambdaS61S0201000_7.i2;
        if (i >= 0 && i < it.getFeedCardList().size() && (product = it.getFeedCardList().get(aLambdaS61S0201000_7.i2).getProduct()) != null && (product2 = product.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null && (productId = baseInfo.getProductId()) != null && (c342200DMx = (themeFeedViewModel = (ThemeFeedViewModel) aLambdaS61S0201000_7.l1).c) != null) {
            Pair<String, ? extends Object>[] pairArr2 = new Pair[1];
            InFeedParams inFeedParams2 = themeFeedViewModel.a;
            if (inFeedParams2 != null && (updateProductIdLogExtra = inFeedParams2.getUpdateProductIdLogExtra(productId)) != null) {
                str = updateProductIdLogExtra;
            }
            pairArr2[0] = TuplesKt.to("label_info", str);
            c342200DMx.LIZ(pairArr2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS61S0201000_7(int i, int i2, List<? extends T> list, ListMiddleware<S, T, P> listMiddleware) {
        super(1);
        this.$t = listMiddleware;
        this.i2 = i;
        this.l0 = i2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS61S0201000_7(int i, int i2, T t2, ListMiddleware<S, T, P> listMiddleware) {
        super(1);
        this.$t = listMiddleware;
        this.i2 = i;
        this.l0 = i2;
        this.l1 = t2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0201000_7(BtmItemBuilder btmItemBuilder, ThemeFeedViewModel themeFeedViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = btmItemBuilder;
        this.l1 = themeFeedViewModel;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0201000_7(ListViewModel listViewModel, int i, Function1 function1, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = listViewModel;
        this.i2 = i;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS61S0201000_7(List list, List<? extends AbstractC333320CvH> list2, int i, GalleryLayerItemStateManager galleryLayerItemStateManager) {
        super(1);
        this.$t = galleryLayerItemStateManager;
        this.l0 = list;
        this.i2 = list2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0201000_7(TransitionViewHolder transitionViewHolder, C0DS0 c0ds0, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = transitionViewHolder;
        this.l1 = c0ds0;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0201000_7(TransitionViewHolder transitionViewHolder, C343520DRz c343520DRz, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = transitionViewHolder;
        this.l1 = c343520DRz;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0201000_7(TransitionViewHolder transitionViewHolder, C0DVH c0dvh, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = transitionViewHolder;
        this.l1 = c0dvh;
        this.i2 = i;
    }
}
