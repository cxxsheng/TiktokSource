package com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.longpress;

import X.C0K2U;
import X.C1008703qE;
import X.C1044620dBJ;
import X.C1052020dNF;
import X.C14BS;
import X.C2226908hE;
import X.InterfaceC1050680dL5;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentMultiImagesBugfixSettings;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchLongPressForPicCommentInner;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchLongPressForPicCommentOuter;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchLongPressTextStrategyForPicComment;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.longpress.VisualSearchActionItem;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class VisualSearchActionItem extends CommentLongPressItemModel {

    /* renamed from: m, reason: collision with root package name */
    public final CommentActionParams f12113m;
    public Bitmap n;

    @Override // X.InterfaceC1064760dhn
    public final String getTag() {
        return "visual_search";
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final Drawable LJIIZILJ() {
        LJIILJJIL(this.j.LJFF);
        if (LJIJJ()) {
            return null;
        }
        return CommentColorUtil.LIZJ(R.drawable.__res_0x7f082eaf, R.color.TextReverse, getActivity());
    }

    public final String LJJIII() {
        if (TextUtils.equals(this.j.LJIIIZ, "comment_board")) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // X.InterfaceC1064760dhn
    /* renamed from: LJJIIJ, reason: merged with bridge method [inline-methods] */
    public final StringBuilder getTitle() {
        Lazy lazy = VisionSearchLongPressTextStrategyForPicComment.LIZ;
        Object value = VisionSearchLongPressTextStrategyForPicComment.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return new StringBuilder((String) value);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJI() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        List<CommentImageStruct> imageList;
        Comment comment;
        String text;
        Aweme awemeLIZIZ;
        CommentRoot<?> commentRoot = this.j.LJI;
        if (commentRoot != null && C1052020dNF.LJIILJJIL(commentRoot) && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && awemeLIZIZ.isAwemeFromXiGua()) {
            z = true;
        } else {
            z = false;
        }
        if (C1044620dBJ.LJJIJ(this.j.LJIIIIZZ) && C1044620dBJ.LJJJJLI(this.j.LJIIIIZZ)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C1044620dBJ.LJJI(this.j.LJIIIIZZ) && ((comment = this.j.LJIIIIZZ) == null || (text = comment.getText()) == null || text.length() == 0)) {
            z3 = true;
        } else {
            z3 = false;
        }
        Comment comment2 = this.j.LJIIIIZZ;
        if (comment2 != null && (imageList = comment2.getImageList()) != null) {
            z4 = !imageList.isEmpty();
        } else {
            z4 = false;
        }
        if (z2 || z3 || z) {
            return false;
        }
        CommentActionParams commentActionParams = this.j;
        String str = commentActionParams.LJIIIZ;
        boolean z5 = commentActionParams.LJIIJJI;
        if (Intrinsics.areEqual(str, "landscape_mode") || z5 || !z4) {
            return false;
        }
        if ((Intrinsics.areEqual(this.j.LJIIIZ, "comment_board") || !((Boolean) VisionSearchLongPressForPicCommentOuter.LIZ.getValue()).booleanValue()) && (!Intrinsics.areEqual(this.j.LJIIIZ, "comment_board") || !((Boolean) VisionSearchLongPressForPicCommentInner.LIZ.getValue()).booleanValue())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final void LJIL(DuxTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        new MutableLiveData().observe(this.f12113m.LJFF, new C0K2U(new ALambdaS485S0200000_12(textView, this, 264)));
    }

    @Override // X.InterfaceC1064760dhn
    public final void onShow(int i) {
        String aid;
        String authorUid;
        Aweme awemeLIZIZ;
        Aweme awemeLIZIZ2;
        Aweme awemeLIZIZ3;
        Pair[] pairArr = new Pair[7];
        CommentRoot<?> commentRoot = this.j.LJI;
        Integer numValueOf = null;
        if (commentRoot != null && (awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot)) != null) {
            aid = awemeLIZIZ3.getAid();
        } else {
            aid = null;
        }
        pairArr[0] = TuplesKt.to("group_id", aid);
        CommentRoot<?> commentRoot2 = this.j.LJI;
        if (commentRoot2 != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot2)) != null) {
            authorUid = awemeLIZIZ2.getAuthorUid();
        } else {
            authorUid = null;
        }
        pairArr[1] = TuplesKt.to("author_id", authorUid);
        CommentRoot<?> commentRoot3 = this.j.LJI;
        if (commentRoot3 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot3)) != null) {
            numValueOf = Integer.valueOf(awemeLIZIZ.getAwemeType());
        }
        pairArr[2] = TuplesKt.to("aweme_type", String.valueOf(numValueOf));
        pairArr[3] = TuplesKt.to("enter_from", this.j.LJIIIZ);
        pairArr[4] = TuplesKt.to("enter_method", "pic_visual_longpress");
        pairArr[5] = TuplesKt.to("words_content", getTitle().toString());
        pairArr[6] = TuplesKt.to("is_pic_inflow", LJJIII());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search_icon", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.longpress.VisualSearchActionItem", "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.longpress.VisualSearchActionItem", "onShow", "(I)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final void LJJ(int i) {
        Aweme awemeLIZIZ;
        String aid;
        String authorUid;
        List<CommentImageStruct> imageList;
        CommentImageStruct commentImageStruct;
        UrlModel originUrl;
        List<String> urlList;
        String str;
        Aweme awemeLIZIZ2;
        Aweme awemeLIZIZ3;
        Aweme awemeLIZIZ4;
        C14BS c14bs = C14BS.LIZIZ;
        Fragment fragmentLJIJ = c14bs.LIZLLL().LJIJ();
        if (fragmentLJIJ != null) {
            c14bs.LJIIJJI().LJFF(fragmentLJIJ);
            super.LJJ(i);
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(UGFileUtilsKt.getContext())) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, UGFileUtilsKt.getContext(), "目前无网络可用", null, null, 0, false, null, false, 236, null);
            super.LJJ(i);
            return;
        }
        Bitmap bitmap = this.n;
        if (bitmap != null && !bitmap.isRecycled()) {
            CommentRoot<?> commentRoot = this.j.LJI;
            Integer numValueOf = null;
            if (commentRoot != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
            } else {
                awemeLIZIZ = null;
            }
            AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
            asyncServiceFrom.withDialog(getActivity());
            asyncServiceFrom.execute(new ALambdaS497S0200000_24(this, awemeLIZIZ, 134)).onFailure(AFLambdaS377S0000000_19.get$arr$(454));
            Pair[] pairArr = new Pair[7];
            CommentRoot<?> commentRoot2 = this.j.LJI;
            if (commentRoot2 != null && (awemeLIZIZ4 = C1052020dNF.LIZIZ(commentRoot2)) != null) {
                aid = awemeLIZIZ4.getAid();
            } else {
                aid = null;
            }
            pairArr[0] = TuplesKt.to("group_id", aid);
            CommentRoot<?> commentRoot3 = this.j.LJI;
            if (commentRoot3 != null && (awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot3)) != null) {
                authorUid = awemeLIZIZ3.getAuthorUid();
            } else {
                authorUid = null;
            }
            pairArr[1] = TuplesKt.to("author_id", authorUid);
            CommentRoot<?> commentRoot4 = this.j.LJI;
            if (commentRoot4 != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot4)) != null) {
                numValueOf = Integer.valueOf(awemeLIZIZ2.getAwemeType());
            }
            pairArr[2] = TuplesKt.to("aweme_type", String.valueOf(numValueOf));
            pairArr[3] = TuplesKt.to("enter_from", this.j.LJIIIZ);
            pairArr[4] = TuplesKt.to("enter_method", "pic_visual_longpress");
            pairArr[5] = TuplesKt.to("is_pic_inflow", LJJIII());
            pairArr[6] = TuplesKt.to("words_content", getTitle().toString());
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            Comment comment = this.j.LJIIIIZZ;
            if (comment != null && (imageList = comment.getImageList()) != null && (commentImageStruct = imageList.get(0)) != null && (originUrl = commentImageStruct.getOriginUrl()) != null && (urlList = originUrl.getUrlList()) != null && (str = urlList.get(0)) != null) {
                mapMutableMapOf.put("pic_id", str);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_search_icon", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.longpress.VisualSearchActionItem", "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.longpress.VisualSearchActionItem", "mobVSearchClick", "()V", "0");
            super.LJJ(i);
            return;
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, UGFileUtilsKt.getContext(), "目前无图片可用", null, null, 0, false, null, false, 236, null);
        super.LJJ(i);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJII(FrameLayout customTail) throws Throwable {
        int i;
        List<CommentImageStruct> imageList;
        CommentImageStruct commentImageStruct;
        UrlModel originUrl;
        Intrinsics.checkNotNullParameter(customTail, "customTail");
        if (CommentMultiImagesBugfixSettings.LIZ()) {
            i = this.f12113m.LJIILL;
        } else {
            i = 0;
        }
        Comment comment = this.j.LJIIIIZZ;
        if (comment == null || (imageList = comment.getImageList()) == null || (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList, i)) == null || (originUrl = commentImageStruct.getOriginUrl()) == null) {
            return false;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getActivity()), R.layout.__res_0x7f0d0945, customTail, true);
        final DuxRadiusImageView duxRadiusImageView = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m9__res_0x7f0a58e3);
        int i2 = 8;
        ViewExtensionFunctionsKt.setMargin(duxRadiusImageView, -1, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1);
        ImageView tail = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m_a_res_0x7f0a58e6);
        final DuxRadiusImageView duxRadiusImageView2 = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m9__res_0x7f0a58e5);
        if (NetworkUtils.isNetworkAvailable(UGFileUtilsKt.getContext())) {
            i2 = 0;
        }
        duxRadiusImageView2.setVisibility(i2);
        Intrinsics.checkNotNull(tail);
        Intrinsics.checkNotNullParameter(tail, "tail");
        tail.setVisibility(0);
        float f = 12;
        C1044620dBJ.LJJJZ(tail, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        C1044620dBJ.LJJJLL(tail, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ViewExtensionFunctionsKt.setMargin(tail, -1, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 19, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1);
        C1008703qE.LIZ(tail, R.drawable.__res_0x7f082a00, null);
        tail.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(tail.getContext(), R.color.TextReverse3)));
        LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
        longPressPanelUtils.getClass();
        LongPressPanelUtils.LJIJ(longPressPanelUtils, duxRadiusImageView2, Integer.valueOf(LongPressPanelUtils.LJIIJ(LongPressPanelUtils.LJ())), null, null, 12);
        LongPressPanelUtils.LJIJ(longPressPanelUtils, tail, Integer.valueOf(LongPressPanelUtils.LJIIJ(LongPressPanelUtils.LIZIZ())), null, null, 12);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(originUrl.getUri(), originUrl.getUrlList()));
        lightenImageRequestBuilderLoad.with(UGFileUtilsKt.getContext());
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0dhp
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                String aid;
                List<CommentImageStruct> imageList2;
                CommentImageStruct commentImageStruct2;
                UrlModel originUrl2;
                List<String> urlList;
                String str;
                Aweme awemeLIZIZ;
                Aweme awemeLIZIZ2;
                Aweme awemeLIZIZ3;
                if (bitmap != null) {
                    VisualSearchActionItem visualSearchActionItem = this.a;
                    DuxRadiusImageView duxRadiusImageView3 = duxRadiusImageView;
                    DuxRadiusImageView duxRadiusImageView4 = duxRadiusImageView2;
                    visualSearchActionItem.n = bitmap.copy(Bitmap.Config.RGB_565, true);
                    duxRadiusImageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    LongPressPanelUtils longPressPanelUtils2 = LongPressPanelUtils.LIZ;
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    longPressPanelUtils2.getClass();
                    String authorUid = null;
                    LongPressPanelUtils.LJIJ(longPressPanelUtils2, duxRadiusImageView3, Integer.valueOf(LongPressPanelUtils.LJIIJ(iRoundToInt)), null, null, 12);
                    duxRadiusImageView3.setImageBitmap(visualSearchActionItem.n);
                    Pair[] pairArr = new Pair[7];
                    CommentRoot<?> commentRoot = visualSearchActionItem.j.LJI;
                    Integer numValueOf = null;
                    if (commentRoot != null && (awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot)) != null) {
                        aid = awemeLIZIZ3.getAid();
                    } else {
                        aid = null;
                    }
                    pairArr[0] = TuplesKt.to("group_id", aid);
                    CommentRoot<?> commentRoot2 = visualSearchActionItem.j.LJI;
                    if (commentRoot2 != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot2)) != null) {
                        authorUid = awemeLIZIZ2.getAuthorUid();
                    }
                    pairArr[1] = TuplesKt.to("author_id", authorUid);
                    CommentRoot<?> commentRoot3 = visualSearchActionItem.j.LJI;
                    if (commentRoot3 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot3)) != null) {
                        numValueOf = Integer.valueOf(awemeLIZIZ.getAwemeType());
                    }
                    pairArr[2] = TuplesKt.to("aweme_type", String.valueOf(numValueOf));
                    pairArr[3] = TuplesKt.to("enter_from", visualSearchActionItem.j.LJIIIZ);
                    pairArr[4] = TuplesKt.to("enter_method", "pic_visual_longpress");
                    pairArr[5] = TuplesKt.to("has_picture", ProfileManager.VERSION);
                    pairArr[6] = TuplesKt.to("is_pic_inflow", visualSearchActionItem.LJJIII());
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    Comment comment2 = visualSearchActionItem.j.LJIIIIZZ;
                    if (comment2 != null && (imageList2 = comment2.getImageList()) != null && (commentImageStruct2 = imageList2.get(0)) != null && (originUrl2 = commentImageStruct2.getOriginUrl()) != null && (urlList = originUrl2.getUrlList()) != null && (str = urlList.get(0)) != null) {
                        mapMutableMapOf.put("pic_id", str);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search_icon_reality_tag", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.longpress.VisualSearchActionItem", "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.longpress.VisualSearchActionItem", "mobSearchTag", "()V", "0");
                    duxRadiusImageView4.setVisibility(8);
                }
            }
        });
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSearchActionItem(CommentActionParams actionParams, InterfaceC1050680dL5 interfaceC1050680dL5) {
        super(actionParams, interfaceC1050680dL5);
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        this.f12113m = actionParams;
    }
}
