package kotlin.jvm.internal;

import X.C112J;
import X.C15PA;
import X.C15Q7;
import X.C15RP;
import X.C15SC;
import X.C15SE;
import X.C15SF;
import X.C15UM;
import X.C15WU;
import X.C1747110vSM;
import X.C20537415Ht;
import X.C20643915jW;
import X.C20660015m7;
import X.C20661015mH;
import X.C460020Hu9;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.ExtendTag;
import com.bytedance.android.ec.model.response.PromotionCommentTagsDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.comment.view.CommentFragment;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.monitor.CommentPerformanceMonitor;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentSliceComponent;
import com.bytedance.android.shopping.commentv3.uitree.list.rvkit.viewholder.FilterCardViewHolder;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodSharePosterTemplateView;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.legou.biz.api.FontModeSyncServiceDefaultImpl;
import com.ss.android.ugc.aweme.nunki.NunkiDegradeV5ExpKt;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.unionview.UnselectUnionDialogFragment;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.activity.ElderModeSettingFragment;
import com.ss.ugc.aweme.large_font_mode_impl.cache.FontUserSetting;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class ALambdaS618S0200000_42 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS618S0200000_42(C20537415Ht c20537415Ht, C112J c112j, int i) {
        super(2);
        this.$t = i;
        this.l1 = c20537415Ht;
        this.l0 = c112j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS618S0200000_42(ElderModeSettingFragment elderModeSettingFragment, FragmentActivity fragmentActivity, int i) {
        super(2);
        this.$t = i;
        this.l1 = elderModeSettingFragment;
        this.l0 = fragmentActivity;
    }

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
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS618S0200000_42(Function2 function2, Function2<? super V1, ? super V, Boolean> function22, Function2<? super V1, ? super V, ? extends V1> function23) {
        super(2);
        this.$t = function23;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS618S0200000_42(ImageView imageView, UnselectUnionDialogFragment unselectUnionDialogFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = imageView;
        this.l1 = unselectUnionDialogFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS618S0200000_42 aLambdaS618S0200000_42, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ((ImageView) aLambdaS618S0200000_42.l0).setImageBitmap(C460020Hu9.LIZLLL(bitmap));
        }
        ((UnselectUnionDialogFragment) aLambdaS618S0200000_42.l1).requestNotificationPermissionBySysAlertInternal();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS618S0200000_42(Function3 function3, Function3<? super Boolean, ? super String, ? super Bundle, Unit> function32, C20660015m7 c20660015m7) {
        super(2);
        this.$t = c20660015m7;
        this.l0 = function3;
        this.l1 = function32;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS618S0200000_42 aLambdaS618S0200000_42, Object obj, Object obj2) {
        List curV = (List) obj2;
        Intrinsics.checkNotNullParameter(curV, "curV");
        Function2 function2 = (Function2) aLambdaS618S0200000_42.l0;
        Function2 function22 = (Function2) aLambdaS618S0200000_42.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(curV, 10));
        for (Object objInvoke : curV) {
            if (((Boolean) function2.invoke(objInvoke, obj)).booleanValue()) {
                objInvoke = function22.invoke(objInvoke, obj);
            }
            arrayList.add(objInvoke);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS618S0200000_42 aLambdaS618S0200000_42, Object obj, Object obj2) {
        List curV = (List) obj2;
        Intrinsics.checkNotNullParameter(curV, "curV");
        Function2 function2 = (Function2) aLambdaS618S0200000_42.l0;
        Function2 function22 = (Function2) aLambdaS618S0200000_42.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(curV, 10));
        for (Object objInvoke : curV) {
            if (((Boolean) function2.invoke(objInvoke, obj)).booleanValue()) {
                objInvoke = function22.invoke(objInvoke, obj);
            }
            arrayList.add(objInvoke);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS618S0200000_42 aLambdaS618S0200000_42, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        C20537415Ht c20537415Ht = (C20537415Ht) aLambdaS618S0200000_42.l1;
        ((C112J) aLambdaS618S0200000_42.l0).LIZJ();
        c20537415Ht.getClass();
        C1747110vSM c1747110vSM = new C1747110vSM();
        new ALambdaS926S0100000_42(dialogInterface, 317);
        DefaultIMOpenPushService.LJIILIIL().LJIIIIZZ(c1747110vSM);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS618S0200000_42(CommentRefreshFrom commentRefreshFrom, C15SF c15sf, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentRefreshFrom;
        this.l1 = c15sf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS618S0200000_42 aLambdaS618S0200000_42, Object obj, Object obj2) {
        String tagName;
        Long lValueOf;
        StatTagItem statItem = (StatTagItem) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(statItem, "statItem");
        ((CommentFragment) aLambdaS618S0200000_42.l1).L.LIZ(statItem);
        C15UM c15um = C15UM.LIZ;
        Context context = ((CommentFragment) aLambdaS618S0200000_42.l1).getContext();
        int i = iIntValue + 1;
        String strLJJJJIZL = ((CommentFragment) aLambdaS618S0200000_42.l1).u.LJJJJIZL();
        if (strLJJJJIZL == null) {
            strLJJJJIZL = "";
        }
        c15um.getClass();
        C15UM.LJIJJ(statItem, context, i, "", false, "0", strLJJJJIZL, null);
        StatTagItem statTagItem = (StatTagItem) CollectionsKt___CollectionsKt.getOrNull(((C15Q7) aLambdaS618S0200000_42.l0).LIZLLL, iIntValue);
        if (statTagItem != null) {
            tagName = statTagItem.getTagName();
        } else {
            tagName = null;
        }
        StatTagItem statTagItem2 = (StatTagItem) CollectionsKt___CollectionsKt.getOrNull(((C15Q7) aLambdaS618S0200000_42.l0).LIZLLL, iIntValue);
        if (statTagItem2 != null) {
            lValueOf = Long.valueOf(statTagItem2.getCount());
        } else {
            lValueOf = null;
        }
        C15UM.LJ("click_comment_tab", tagName, lValueOf, Integer.valueOf(i), ((CommentFragment) aLambdaS618S0200000_42.l1).getContext(), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS618S0200000_42 aLambdaS618S0200000_42, Object obj, Object obj2) {
        String str;
        UrlModel urlModelLJJLJ;
        List<String> urlList;
        UrlModel urlModelLJJLJ2;
        List<String> urlList2;
        QRCodeInfo qRCodeInfo = (QRCodeInfo) obj2;
        if (((Boolean) obj).booleanValue()) {
            GoodSharePosterTemplateView goodSharePosterTemplateView = (GoodSharePosterTemplateView) aLambdaS618S0200000_42.l0;
            String str2 = null;
            if (qRCodeInfo != null && (urlModelLJJLJ2 = qRCodeInfo.LJJLJ()) != null && (urlList2 = urlModelLJJLJ2.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
            } else {
                str = null;
            }
            GoodSharePosterTemplateView.LJJI(goodSharePosterTemplateView, str);
            Bundle extras = ((SharePackage) aLambdaS618S0200000_42.l1).getExtras();
            if (qRCodeInfo != null && (urlModelLJJLJ = qRCodeInfo.LJJLJ()) != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            }
            extras.putString("qr_code_url", str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS618S0200000_42 aLambdaS618S0200000_42, Object obj, Object obj2) {
        String strLJIIJJI;
        C20661015mH c20661015mHLIZ;
        ((Boolean) obj).booleanValue();
        String path = (String) obj2;
        Intrinsics.checkNotNullParameter(path, "path");
        Bundle bundle = new Bundle();
        C20660015m7 c20660015m7 = (C20660015m7) aLambdaS618S0200000_42.l1;
        if (c20660015m7 != null && (c20661015mHLIZ = c20660015m7.LIZ()) != null) {
            strLJIIJJI = c20661015mHLIZ.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        bundle.putString("share_id", strLJIIJJI);
        if (StringUtilKt.isNotNullOrEmpty(path)) {
            Function3 function3 = (Function3) aLambdaS618S0200000_42.l0;
            if (function3 != null) {
                function3.invoke(Boolean.TRUE, path, bundle);
            }
        } else {
            Function3 function32 = (Function3) aLambdaS618S0200000_42.l0;
            if (function32 != null) {
                function32.invoke(Boolean.FALSE, path, bundle);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS618S0200000_42(GoodSharePosterTemplateView goodSharePosterTemplateView, SharePackage sharePackage, int i) {
        super(2);
        this.$t = i;
        this.l0 = goodSharePosterTemplateView;
        this.l1 = sharePackage;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS618S0200000_42 aLambdaS618S0200000_42, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        int i = C20643915jW.LIZ;
        ElderModeSettingFragment elderModeSettingFragment = (ElderModeSettingFragment) aLambdaS618S0200000_42.l1;
        Keva keva = FontUserSetting.LIZ;
        boolean z = FontUserSetting.LJFF;
        elderModeSettingFragment.getClass();
        ElderModeSettingFragment elderModeSettingFragment2 = (ElderModeSettingFragment) aLambdaS618S0200000_42.l1;
        int i2 = !FontUserSetting.LJFF ? 1 : 0;
        elderModeSettingFragment2.getClass();
        C20643915jW.LIZJ(z ? 1 : 0, i2, "elder_mode_launch_confirmed", "elder_mode_settings_page", "v2");
        FontUserSetting.LIZLLL(!FontUserSetting.LJFF);
        NunkiDegradeV5ExpKt.LIZ().storeBoolean("font_scale_change_flag", true);
        FontModeSyncServiceDefaultImpl.LJFF().LIZJ(FontUserSetting.LJFF);
        if (FontUserSetting.LJFF) {
            ILargeFontModeService iLargeFontModeService = (ILargeFontModeService) ((ElderModeSettingFragment) aLambdaS618S0200000_42.l1).d.getValue();
            if (iLargeFontModeService != null) {
                iLargeFontModeService.updateUserSettingFontConfig(FontUserSetting.LIZ(FontMode.LargeFont130V2));
            }
        } else {
            ILargeFontModeService iLargeFontModeService2 = (ILargeFontModeService) ((ElderModeSettingFragment) aLambdaS618S0200000_42.l1).d.getValue();
            if (iLargeFontModeService2 != null) {
                iLargeFontModeService2.updateUserSettingFontConfig(FontUserSetting.LIZ(FontUserSetting.LJII));
            }
        }
        final ElderModeSettingFragment elderModeSettingFragment3 = (ElderModeSettingFragment) aLambdaS618S0200000_42.l1;
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS618S0200000_42.l0;
        ThreadUtils.LIZJ(300L, new Runnable() { // from class: X.0LvT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ILargeFontModeService iLargeFontModeService3 = (ILargeFontModeService) elderModeSettingFragment3.d.getValue();
                if (iLargeFontModeService3 != null) {
                    iLargeFontModeService3.restartApp(fragmentActivity);
                }
            }
        });
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS618S0200000_42 aLambdaS618S0200000_42, Object obj, Object obj2) {
        boolean z;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PromotionCommentTagsDTO promotionCommentTagsDTO = (PromotionCommentTagsDTO) obj2;
        Lazy<Map<String, CommentPerformanceMonitor>> lazy = CommentPerformanceMonitor.LJIIJ;
        C15SC.LIZ(((CommentRefreshFrom) aLambdaS618S0200000_42.l0).getPerfMobKey()).LJ = System.currentTimeMillis();
        if (zBooleanValue && promotionCommentTagsDTO != null) {
            List<StatTagItem> listLIZ = C15WU.LIZ(promotionCommentTagsDTO);
            List<StatTagItem> listLIZIZ = C15WU.LIZIZ(promotionCommentTagsDTO);
            C15SF c15sf = (C15SF) aLambdaS618S0200000_42.l1;
            CommentViewModelV2 commentViewModelV2 = c15sf.LIZ;
            StatTagItem statTagItem = commentViewModelV2.i;
            StatTagItem statTagItem2 = commentViewModelV2.j;
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZIZ);
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ);
            List<ExtendTag> extendTags = promotionCommentTagsDTO.getExtendTags();
            ExtendTag extendTag = null;
            if (extendTags != null) {
                Iterator<T> it = extendTags.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (StringsKt__StringsJVMKt.equals$default(((ExtendTag) next).getTagCode(), "meaningless", false, 2, null)) {
                        extendTag = next;
                        break;
                    }
                }
                extendTag = extendTag;
            }
            if (promotionCommentTagsDTO.getSkuInfo() != null && (!r0.isEmpty())) {
                z = true;
            } else {
                z = false;
            }
            c15sf.LJ = new C15Q7(statTagItem, statTagItem2, mutableList, mutableList2, extendTag, z, promotionCommentTagsDTO.getProductName(), promotionCommentTagsDTO.getLogMap());
            C15SF c15sf2 = (C15SF) aLambdaS618S0200000_42.l1;
            c15sf2.LIZ.LJJJJL(c15sf2.LJ);
            C15SF c15sf3 = (C15SF) aLambdaS618S0200000_42.l1;
            c15sf3.LJIJ = true;
            if (c15sf3.LJIIL) {
                List<PromotionProductSkuStruct> skuInfo = promotionCommentTagsDTO.getSkuInfo();
                if (skuInfo == null) {
                    skuInfo = new ArrayList<>();
                }
                CommentViewModelV2 commentViewModelV22 = ((C15SF) aLambdaS618S0200000_42.l1).LIZ;
                C15PA c15pa = new C15PA(skuInfo);
                commentViewModelV22.getClass();
                commentViewModelV22.w.postValue(c15pa);
            }
            ((C15SF) aLambdaS618S0200000_42.l1).LJII((CommentRefreshFrom) aLambdaS618S0200000_42.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS618S0200000_42 aLambdaS618S0200000_42, Object obj, Object obj2) {
        int i;
        String businessType;
        String str;
        CommentParams commentParams;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        FilterCardViewHolder filterCardViewHolder = (FilterCardViewHolder) aLambdaS618S0200000_42.l1;
        filterCardViewHolder.j = zBooleanValue;
        filterCardViewHolder.k = iIntValue;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt((iIntValue - filterCardViewHolder.m2(4)) / filterCardViewHolder.m2(40));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (filterCardViewHolder.j) {
            i = 3;
        } else {
            i = iRoundToInt;
        }
        linkedHashMap.put("fold_lines", String.valueOf(i));
        linkedHashMap.put("expand_lines", String.valueOf(iRoundToInt));
        C15RP c15rp = filterCardViewHolder.d;
        if (c15rp == null || (commentParams = c15rp.LIZ) == null || (businessType = commentParams.getBusinessType()) == null) {
            businessType = "";
        }
        linkedHashMap.put("business_type", businessType);
        if (filterCardViewHolder.j) {
            if (!filterCardViewHolder.f7100m.LIZ) {
                str = "expand";
            } else {
                str = "close";
            }
        } else {
            str = "none";
        }
        linkedHashMap.put("component_type", str);
        C15RP c15rp2 = filterCardViewHolder.d;
        if (c15rp2 != null) {
            c15rp2.LJ = linkedHashMap;
        }
        final FilterCardViewHolder filterCardViewHolder2 = (FilterCardViewHolder) aLambdaS618S0200000_42.l1;
        View view = filterCardViewHolder2.itemView;
        final CommentSliceComponent commentSliceComponent = (CommentSliceComponent) aLambdaS618S0200000_42.l0;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.15Rq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup.LayoutParams layoutParams;
                SliceCardView slicecardview = filterCardViewHolder2.b;
                if (slicecardview != 0 && (layoutParams = slicecardview.getLayoutParams()) != null) {
                    FilterCardViewHolder filterCardViewHolder3 = filterCardViewHolder2;
                    layoutParams.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(filterCardViewHolder3.b, layoutParams);
                }
                filterCardViewHolder2.l2(commentSliceComponent);
                FilterCardViewHolder filterCardViewHolder4 = filterCardViewHolder2;
                SliceCardView slicecardview2 = filterCardViewHolder4.b;
                if (slicecardview2 != 0) {
                    TimonTransmit.android_view_View_post(slicecardview2, new RunnableC20563215Rr(filterCardViewHolder4));
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS618S0200000_42(StatTagItem statTagItem, C15SE c15se, int i) {
        super(2);
        this.$t = i;
        this.l0 = statTagItem;
        this.l1 = c15se;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS618S0200000_42 aLambdaS618S0200000_42, Object obj, Object obj2) {
        boolean z;
        PromotionCommentTagsDTO promotionCommentTagsDTO = (PromotionCommentTagsDTO) obj2;
        if (((Boolean) obj).booleanValue() && promotionCommentTagsDTO != null) {
            List<StatTagItem> listLIZIZ = C15WU.LIZIZ(promotionCommentTagsDTO);
            List<StatTagItem> listLIZ = C15WU.LIZ(promotionCommentTagsDTO);
            StatTagItem statTagItem = (StatTagItem) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
            if (statTagItem == null) {
                statTagItem = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
            }
            if (((StatTagItem) aLambdaS618S0200000_42.l0).getId() != -1 && ((StatTagItem) aLambdaS618S0200000_42.l0).getId() != 1) {
                statTagItem = (StatTagItem) aLambdaS618S0200000_42.l0;
            }
            C15SE c15se = (C15SE) aLambdaS618S0200000_42.l1;
            if (statTagItem == null) {
                statTagItem = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
            }
            c15se.getClass();
            c15se.LJII = statTagItem;
            C15SE c15se2 = (C15SE) aLambdaS618S0200000_42.l1;
            StatTagItem statTagItem2 = c15se2.LJII;
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZIZ);
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ);
            List<ExtendTag> extendTags = promotionCommentTagsDTO.getExtendTags();
            ExtendTag extendTag = null;
            if (extendTags != null) {
                Iterator<T> it = extendTags.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (StringsKt__StringsJVMKt.equals$default(((ExtendTag) next).getTagCode(), "meaningless", false, 2, null)) {
                        extendTag = next;
                        break;
                    }
                }
                extendTag = extendTag;
            }
            if (promotionCommentTagsDTO.getSkuInfo() != null && (!r4.isEmpty())) {
                z = true;
            } else {
                z = false;
            }
            c15se2.LJ = new C15Q7(new StatTagItem(1L, -1L, "", "全部", -2L, true, "", 0L), statTagItem2, mutableList, mutableList2, extendTag, z, promotionCommentTagsDTO.getProductName(), null);
            C15SE c15se3 = (C15SE) aLambdaS618S0200000_42.l1;
            c15se3.LIZ.g.postValue(c15se3.LJ);
            C15SE c15se4 = (C15SE) aLambdaS618S0200000_42.l1;
            c15se4.LJIILIIL = true;
            if (c15se4.LJIIIIZZ) {
                List<PromotionProductSkuStruct> skuInfo = promotionCommentTagsDTO.getSkuInfo();
                if (skuInfo == null) {
                    skuInfo = new ArrayList<>();
                }
                CommentViewModel commentViewModel = ((C15SE) aLambdaS618S0200000_42.l1).LIZ;
                C15PA c15pa = new C15PA(skuInfo);
                commentViewModel.getClass();
                commentViewModel.h.postValue(c15pa);
            }
            ((C15SE) aLambdaS618S0200000_42.l1).LJIIIIZZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS618S0200000_42(FilterCardViewHolder filterCardViewHolder, CommentSliceComponent commentSliceComponent, int i) {
        super(2);
        this.$t = i;
        this.l1 = filterCardViewHolder;
        this.l0 = commentSliceComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS618S0200000_42(CommentFragment commentFragment, C15Q7 c15q7, int i) {
        super(2);
        this.$t = i;
        this.l1 = commentFragment;
        this.l0 = c15q7;
    }
}
