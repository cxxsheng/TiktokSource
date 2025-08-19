package com.ss.android.ugc.aweme.search.entrance.visual.lpp;

import X.C1213980haT;
import X.C1214040haZ;
import X.C1214050haa;
import Y.AContinuationS674S0100000_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchLongPressTextStrategyForCommon;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchVideoLongpressRequestTagExperiment;
import com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.tag.network.api.SearchLongpressTagApi;
import com.ss.android.ugc.aweme.search.tag.network.model.request.SearchLongpressTagRequest;
import com.ss.android.ugc.aweme.search.tag.network.repo.SearchVTagRepository;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.VisualSearchStructV3;
import java.io.ByteArrayOutputStream;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public abstract class LPSVisualSearchBaseModule extends LongPressPanelAbsModule {
    public Bitmap g;
    public Integer h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy((LPSVisualSearchBaseModule$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPSVisualSearchBaseModule$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LPSVisualSearchBaseModule$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public DuxRadiusImageView j;
    public DuxRadiusImageView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f12114m;
    public View n;
    public DuxImageView o;
    public SearchVTagInfo p;
    public String q;
    public String r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12115t;
    public Bitmap u;
    public View v;

    public abstract boolean LJJJIL();

    public Integer LJJJJI() {
        return null;
    }

    public abstract String LJJJJL();

    public abstract String LJJJJLL(Aweme aweme);

    public abstract String LJJJJZ(Aweme aweme);

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public void LJJIJIIJIL() {
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null) {
            iSearchServiceLIZIZ.LLLLIILL();
        }
    }

    public final String LJJJJLI() {
        String strLJJJJLL = LJJJJLL(getAweme());
        if (strLJJJJLL == null) {
            return C1213980haT.LIZ(null, getAweme());
        }
        return strLJJJJLL;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public void LJJIIJ() {
        View viewLLZLLLL;
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        Bitmap bitmapLLILLIZIL = null;
        if (iSearchServiceLIZIZ != null) {
            viewLLZLLLL = iSearchServiceLIZIZ.LLZLLLL();
        } else {
            viewLLZLLLL = null;
        }
        this.v = viewLLZLLLL;
        ISearchService iSearchServiceLIZIZ2 = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ2 != null) {
            bitmapLLILLIZIL = iSearchServiceLIZIZ2.LLILLIZIL();
        }
        this.u = bitmapLLILLIZIL;
    }

    public final void LJJJZ() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        View view = this.f12114m;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null) {
            viewPropertyAnimatorAlpha.setListener(new AnimatorListenerAdapter() { // from class: X.0hhD
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    DuxRadiusImageView duxRadiusImageView = this.a.k;
                    if (duxRadiusImageView != null) {
                        duxRadiusImageView.setVisibility(8);
                    }
                }
            });
            viewPropertyAnimatorAlpha.setDuration(200L);
            viewPropertyAnimatorAlpha.start();
        }
    }

    public final void LJJIL() {
        LppAdaptLargeFontModeExp.LIZ.getClass();
        if (LppAdaptLargeFontModeExp.LIZLLL()) {
            LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
            DuxRadiusImageView duxRadiusImageView = this.k;
            longPressPanelUtils.getClass();
            LongPressPanelUtils.LJIJ(longPressPanelUtils, duxRadiusImageView, Integer.valueOf(LongPressPanelUtils.LJI()), null, null, 12);
            LongPressPanelUtils.LJIILLIIL(this.l, Float.valueOf(LongPressPanelUtils.LIZJ()));
            LongPressPanelUtils.LJIJ(longPressPanelUtils, this.j, Integer.valueOf(LongPressPanelUtils.LJI()), null, null, 12);
            LongPressPanelUtils.LJIJ(longPressPanelUtils, this.o, Integer.valueOf(LongPressPanelUtils.LIZLLL()), null, null, 12);
            return;
        }
        LongPressPanelUtils longPressPanelUtils2 = LongPressPanelUtils.LIZ;
        DuxRadiusImageView duxRadiusImageView2 = this.k;
        longPressPanelUtils2.getClass();
        LongPressPanelUtils.LJIJ(longPressPanelUtils2, duxRadiusImageView2, Integer.valueOf(LongPressPanelUtils.LJFF()), null, null, 12);
        LongPressPanelUtils.LJIILLIIL(this.l, Float.valueOf(((Number) LongPressPanelUtils.LJIIIIZZ.getValue()).intValue()));
        LongPressPanelUtils.LJIJ(longPressPanelUtils2, this.j, Integer.valueOf(LongPressPanelUtils.LJFF()), null, null, 12);
        LongPressPanelUtils.LJIJ(longPressPanelUtils2, this.o, Integer.valueOf(LongPressPanelUtils.LIZJ()), null, null, 12);
    }

    public final void LJJJLL() {
        String str;
        String string;
        Integer numValueOf;
        String aid;
        Aweme aweme = getAweme();
        String str2 = LJIL().b;
        String strLJJJJL = LJJJJL();
        String str3 = this.r;
        SearchVTagInfo searchVTagInfo = this.p;
        String authorUid = null;
        if (searchVTagInfo != null) {
            str = searchVTagInfo.tagUid;
        } else {
            str = null;
        }
        String str4 = this.q;
        Bundle extras = LJIL().getExtras();
        if (extras != null) {
            string = extras.getString("column_type");
        } else {
            string = null;
        }
        Bundle extras2 = LJIL().getExtras();
        if (extras2 != null) {
            numValueOf = Integer.valueOf(extras2.getInt("click_trans_video_time"));
        } else {
            numValueOf = null;
        }
        Integer numLJJJJI = LJJJJI();
        Pair[] pairArr = new Pair[5];
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[0] = TuplesKt.to("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        pairArr[1] = TuplesKt.to("author_id", authorUid);
        pairArr[2] = TuplesKt.to("enter_from", str2);
        pairArr[3] = TuplesKt.to("enter_method", strLJJJJL);
        pairArr[4] = TuplesKt.to("has_picture", ProfileManager.VERSION);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (str3 != null && str3.length() != 0) {
            mapMutableMapOf.put("reality_tag_name", str3);
        }
        if (str != null && str.length() != 0) {
            mapMutableMapOf.put("tag_uid", str);
        }
        if (str4 != null && str4.length() != 0) {
            mapMutableMapOf.put("intent", str4);
        }
        if (string != null && string.length() != 0) {
            mapMutableMapOf.put("column_type", string);
        }
        if (numValueOf != null) {
            mapMutableMapOf.put("click_trans_video_time", numValueOf.toString());
        }
        if (numLJJJJI != null) {
            mapMutableMapOf.put("click_trans_play_pic", numLJJJJI.toString());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search_icon_reality_tag", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker", "com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker", "trackSearchIconRealityTag", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "0");
    }

    public final void LJJJLZIJ() {
        Aweme aweme;
        VisualSearchStructV3 visualSearchStructV3;
        String aid;
        float f;
        TypedByteArray typedByteArray;
        Bitmap bitmap = this.g;
        if (bitmap != null && !bitmap.isRecycled()) {
            if (((Boolean) VisionSearchVideoLongpressRequestTagExperiment.LIZ.getValue()).booleanValue() && (aweme = getAweme()) != null && (visualSearchStructV3 = aweme.visualSearchInfo) != null && visualSearchStructV3.visualSearchLongpress == 1 && LJJJIL()) {
                View view = this.f12114m;
                if (view != null) {
                    view.setAlpha(0.0f);
                }
                SearchVTagRepository searchVTagRepository = SearchVTagRepository.INSTANCE;
                SearchLongpressTagRequest searchLongpressTagRequest = new SearchLongpressTagRequest();
                String authorUid = null;
                if (((Boolean) VisionSearchVideoLongpressRequestTagExperiment.LIZIZ.getValue()).booleanValue()) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = this.g;
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap == null) {
                        typedByteArray = null;
                    } else {
                        int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                        int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                        if (width > height) {
                            f = height;
                        } else {
                            f = width;
                        }
                        float f2 = 720.0f / f;
                        if (f2 <= 1.0f && f2 < 1.0f) {
                            Matrix matrix = new Matrix();
                            matrix.postScale(f2, f2);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, width, height, matrix, true);
                            Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        }
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.JPEG, 95, byteArrayOutputStream);
                        typedByteArray = new TypedByteArray("image/jpeg", byteArrayOutputStream.toByteArray(), "image");
                    }
                    searchLongpressTagRequest.imageBytes = typedByteArray;
                }
                Aweme aweme2 = LJIL().getAweme();
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                searchLongpressTagRequest.awemeId = aid;
                Aweme aweme3 = LJIL().getAweme();
                if (aweme3 != null) {
                    authorUid = aweme3.getAuthorUid();
                }
                searchLongpressTagRequest.authorId = authorUid;
                searchLongpressTagRequest.frameTime = this.h;
                searchVTagRepository.getClass();
                Object value = SearchLongpressTagApi.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((SearchLongpressTagApi.RealApi) value).fetchSearchLongpressTag(searchLongpressTagRequest.imageBytes, searchLongpressTagRequest.awemeId, searchLongpressTagRequest.authorId, searchLongpressTagRequest.frameTime).continueWith(new AContinuationS674S0100000_26(this, 9), Task.UI_THREAD_EXECUTOR);
                return;
            }
            LJJLI(false);
            return;
        }
        DuxRadiusImageView duxRadiusImageView = this.k;
        if (duxRadiusImageView != null) {
            duxRadiusImageView.setVisibility(8);
        }
    }

    public final void LJJJLIIL(FeedSearchPictureTracker.UnShownReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        FeedSearchPictureTracker.LIZ(getAweme(), LJIL().b, LJJJJL(), reason);
    }

    public final void LJJLI(boolean z) {
        boolean z2;
        this.r = null;
        this.q = null;
        DuxTextView duxTextView = this.l;
        if (duxTextView != null) {
            duxTextView.setText("");
        }
        Bitmap bitmap = this.g;
        if (bitmap != null && bitmap.isRecycled()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            DuxRadiusImageView duxRadiusImageView = this.j;
            if (duxRadiusImageView != null) {
                duxRadiusImageView.setVisibility(8);
                return;
            }
            return;
        }
        DuxRadiusImageView duxRadiusImageView2 = this.j;
        if (duxRadiusImageView2 != null) {
            duxRadiusImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        DuxRadiusImageView duxRadiusImageView3 = this.j;
        if (duxRadiusImageView3 != null) {
            duxRadiusImageView3.setImageBitmap(this.g);
        }
        if (z) {
            LJJJZ();
        } else {
            DuxRadiusImageView duxRadiusImageView4 = this.k;
            if (duxRadiusImageView4 != null) {
                duxRadiusImageView4.setVisibility(8);
            }
        }
        if (this.s) {
            LJJJLL();
        } else {
            this.f12115t = true;
        }
    }

    public final String LJJJJZI(String originText) {
        VisualSearchStructV3 visualSearchStructV3;
        String strLIZIZ;
        String desc;
        String strLIZ;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(originText, "originText");
        String strLJJJJZ = LJJJJZ(getAweme());
        if (strLJJJJZ != null) {
            return strLJJJJZ;
        }
        C1214040haZ c1214040haZ = (C1214040haZ) VisionSearchLongPressTextStrategyForCommon.LIZIZ.getValue();
        String strLIZ2 = c1214040haZ.LIZ();
        if (strLIZ2 != null && strLIZ2.length() != 0) {
            if (!c1214040haZ.LIZJ()) {
                String strLIZ3 = c1214040haZ.LIZ();
                if (strLIZ3 != null) {
                    return strLIZ3;
                }
                return originText;
            }
            Aweme aweme = getAweme();
            if (aweme != null && (desc = aweme.getDesc()) != null) {
                if (StringsKt__StringsKt.contains$default((CharSequence) desc, (CharSequence) "壁纸", false, 2, (Object) null)) {
                    C1214050haa c1214050haaLIZIZ = c1214040haZ.LIZIZ();
                    if (c1214050haaLIZIZ != null && (strLIZJ = c1214050haaLIZIZ.LIZJ()) != null) {
                        return strLIZJ;
                    }
                    return originText;
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) desc, (CharSequence) "头像", false, 2, (Object) null)) {
                    C1214050haa c1214050haaLIZIZ2 = c1214040haZ.LIZIZ();
                    if (c1214050haaLIZIZ2 != null && (strLIZ = c1214050haaLIZIZ2.LIZ()) != null) {
                        return strLIZ;
                    }
                    return originText;
                }
            }
            Aweme aweme2 = getAweme();
            if (aweme2 != null && (visualSearchStructV3 = aweme2.visualSearchInfo) != null && visualSearchStructV3.isEcomImg) {
                C1214050haa c1214050haaLIZIZ3 = c1214040haZ.LIZIZ();
                if (c1214050haaLIZIZ3 != null && (strLIZIZ = c1214050haaLIZIZ3.LIZIZ()) != null) {
                    return strLIZIZ;
                }
                return originText;
            }
            String strLIZ4 = c1214040haZ.LIZ();
            if (strLIZ4 != null) {
                return strLIZ4;
            }
            return originText;
        }
        return originText;
    }

    public static Bitmap LJJIZ(Context context, Bitmap bitmap) {
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            RenderScript renderScriptCreate = RenderScript.create(context);
            Intrinsics.checkNotNullExpressionValue(renderScriptCreate, "create(...)");
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Intrinsics.checkNotNullExpressionValue(scriptIntrinsicBlurCreate, "create(...)");
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
            Intrinsics.checkNotNullExpressionValue(allocationCreateFromBitmap, "createFromBitmap(...)");
            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Intrinsics.checkNotNullExpressionValue(allocationCreateFromBitmap2, "createFromBitmap(...)");
            scriptIntrinsicBlurCreate.setRadius(20.0f);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.visual.lpp.lp", "blubit", "java/lang/Exception", ProfileManager.VERSION);
            return bitmap;
        }
    }

    public static Bitmap LJJJJIZL(Bitmap bitmap, RectF rectF, int i, int i2) {
        float f;
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f2 = 1.0f;
        if (fWidth > 0.0f) {
            f = (i * 1.0f) / fWidth;
        } else {
            f = 1.0f;
        }
        if (fHeight > 0.0f) {
            f2 = (i2 * 1.0f) / fHeight;
        }
        if (f > f2) {
            f = f2;
        }
        float fWidth2 = rectF.left + rectF.width();
        float fHeight2 = rectF.top + rectF.height();
        if (fWidth2 > bitmap.getWidth()) {
            rectF.right = bitmap.getWidth();
        }
        if (fHeight2 > bitmap.getHeight()) {
            rectF.bottom = bitmap.getHeight();
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height(), matrix, false);
    }
}
