package com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage;

import X.AnonymousClass0333;
import X.C0LMM;
import X.C1104540ejx;
import X.C1164580gIn;
import X.C1166530gLw;
import X.C1166560gLz;
import X.C1166630gM6;
import X.C1217680hgR;
import X.C1217750hgY;
import X.C1217780hgb;
import X.C1217790hgc;
import X.C1217830hgg;
import X.C2002607m9;
import X.C2019407or;
import X.HandlerC1217720hgV;
import Y.AObjectS144S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.DetailSearchBarAndBoxFixExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInnerPageLargeFontExp;
import com.ss.android.ugc.aweme.search.entrance.detailpage.ECommodityFeedSearchBarConfig;
import com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarConfig;
import com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarDefaultWordExperiment;
import com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarSetting;
import com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarViewVisModel;
import com.ss.android.ugc.aweme.search.entrance.detailpage.VideoPhData;
import com.ss.android.ugc.aweme.search.entrance.detailpage.VisualSearchDetailTopBarPictureConfigExp;
import com.ss.android.ugc.aweme.search.entrance.detailpage.VisualSearchDetailTopBarScanConfigExp;
import com.ss.android.ugc.aweme.search.entrance.detailpage.VisualSearchDetailTopBarShootConfigExp;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes20.dex */
public final class SearchBarViewHolder implements C0LMM {
    public static final String LJJII;
    public static final String LJJIII;
    public static final Lazy<HandlerC1217720hgV> LJJIIJ;
    public static final String LJJIIJZLJL;
    public static final int LJJIIZ;
    public final Activity LIZ;
    public View LIZIZ;
    public View LIZJ;
    public TextView LIZLLL;
    public View LJ;
    public VisualSearchBarBtn LJFF;
    public LinearLayout LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final C1217790hgc LJIIJ;
    public ImageView LJIIJJI;
    public TextView LJIIL;
    public LinearLayout LJIILIIL;
    public String LJIILJJIL;
    public FeedParam LJIILL;
    public Aweme LJIILLIIL;
    public String LJIIZILJ;
    public VideoPhData LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public int LJIJJLI;
    public final FeedSearchBarViewVisModel LJIL;
    public final Lazy LJJ;
    public Aweme LJJI;
    public final Lazy LJJIFFI;

    @Override // X.C0LMM
    public final int LIZ() {
        return this.LJIJJLI;
    }

    @Override // X.C0LMM
    public final VideoPhData LJFF() {
        return this.LJIJ;
    }

    @Override // X.C0LMM
    public final boolean LIZJ() {
        ImageView imageView = this.LJIIJJI;
        if (imageView == null || imageView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final void LJIIIIZZ() {
        if (!C1104540ejx.LIZ()) {
            return;
        }
        this.LJIJJLI = 0;
        LJIIIZ();
        TextView textView = this.LJIIL;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public final void LJIIIZ() {
        LinearLayout linearLayout = this.LJIILIIL;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ImageView imageView = this.LJIIJJI;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // X.C0LMM
    public final void onResume() {
        AsyncService.Companion.from(ISearchService.class).execute(new ALambdaS910S0100000_26(this, 521));
    }

    static {
        String strLIZ = ((AnonymousClass0333) FeedSearchBarSetting.LIZJ.getValue()).LIZ();
        if (strLIZ == null) {
            Lazy lazy = FeedSearchBarDefaultWordExperiment.LIZ;
            strLIZ = "搜索";
        } else {
            String str = (String) FeedSearchBarDefaultWordExperiment.LIZ.getValue();
            if (str != null) {
                strLIZ = str;
            }
        }
        LJJII = strLIZ;
        LJJIII = "related_search";
        LJJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(725));
        LJJIIJZLJL = "可得";
        LJJIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000");
    }

    @Override // X.C0LMM
    public final void LJ() {
        MutableLiveData<List<C2002607m9>> mutableLiveDataYk1;
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        C1217780hgb c1217780hgb = DetailSearchBarAndBoxFixExp.LIZ;
        FeedSearchBarViewVisModel feedSearchBarViewVisModel = this.LJIL;
        if (feedSearchBarViewVisModel != null && (mutableLiveDataYk1 = feedSearchBarViewVisModel.Yk1()) != null) {
            mutableLiveDataYk1.removeObserver((AObjectS144S0100000_4) this.LJJIFFI.getValue());
        }
    }

    @Override // X.C0LMM
    public final void onAttach() {
        MutableLiveData<List<C2002607m9>> mutableLiveDataYk1;
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        if (this.LIZ instanceof FragmentActivity) {
            C1217780hgb c1217780hgb = DetailSearchBarAndBoxFixExp.LIZ;
            FeedSearchBarViewVisModel feedSearchBarViewVisModel = this.LJIL;
            if (feedSearchBarViewVisModel != null && (mutableLiveDataYk1 = feedSearchBarViewVisModel.Yk1()) != null) {
                mutableLiveDataYk1.observe((LifecycleOwner) this.LIZ, (AObjectS144S0100000_4) this.LJJIFFI.getValue());
            }
        }
    }

    public final String LJII(Integer num) {
        if (num != null && num.intValue() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJJIIJZLJL);
            sb.append(num);
            return StringBuilderCache.release(sb);
        }
        LJIIIIZZ();
        return "";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchGoldChangeEvent(C1166560gLz searchGoldChangeEvent) {
        Intrinsics.checkNotNullParameter(searchGoldChangeEvent, "searchGoldChangeEvent");
        if (!C1104540ejx.LIZ()) {
            return;
        }
        C1166630gM6 c1166630gM6 = searchGoldChangeEvent.LIZ;
        if (c1166630gM6 != null && !C1164580gIn.LIZ(c1166630gM6)) {
            return;
        }
        LJIIIIZZ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchGoldFinishEvent(C1166530gLw searchGoldFinishEvent) {
        Intrinsics.checkNotNullParameter(searchGoldFinishEvent, "searchGoldFinishEvent");
        if (C1104540ejx.LIZ() && Intrinsics.areEqual(searchGoldFinishEvent.LIZ, this.LJIIZILJ)) {
            LJIIIIZZ();
        }
    }

    public SearchBarViewHolder(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LJIIIZ = ComplianceServiceProvider.businessService().isGuestMode();
        this.LJIIJ = new C1217790hgc();
        this.LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(727));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(726));
        this.LJIL = C2019407or.LIZ(activity);
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 872));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 641));
    }

    @Override // X.C0LMM
    public final void LIZLLL(Aweme aweme) {
        String aid;
        String aid2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("box onPrePageSelected");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        C1217780hgb c1217780hgb = DetailSearchBarAndBoxFixExp.LIZ;
        this.LJJI = null;
        FeedSearchBarViewVisModel feedSearchBarViewVisModel = this.LJIL;
        if (feedSearchBarViewVisModel != null && feedSearchBarViewVisModel.b) {
            List<C2002607m9> value = feedSearchBarViewVisModel.Yk1().getValue();
            if (value != null && (!(value instanceof Collection) || !value.isEmpty())) {
                for (C2002607m9 c2002607m9 : value) {
                    if (aweme != null) {
                        aid2 = aweme.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (Intrinsics.areEqual(aid2, c2002607m9.LIZ)) {
                    }
                }
            }
            this.LJJI = aweme;
            return;
        }
        LJIIJ(aweme);
    }

    public final void LJIIL(String str) {
        ImageView imageView;
        LinearLayout linearLayout = null;
        if (!C1104540ejx.LIZ() && Intrinsics.areEqual(str, LJJII)) {
            ISearchGoldService.Companion.getClass();
            LJIIJJI(ISearchGoldService.Companion.LIZ(), null, null);
        }
        if (this.LJIIJJI == null) {
            View view = this.LIZJ;
            if (view != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_s);
            } else {
                imageView = null;
            }
            this.LJIIJJI = imageView;
            if (imageView != null) {
                imageView.setImageResource(ISearchGoldService.Companion.getGoldCoinIconId());
            }
        }
        if (this.LJIILIIL == null) {
            View view2 = this.LIZJ;
            if (view2 != null) {
                linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.w52);
            }
            this.LJIILIIL = linearLayout;
        }
        LinearLayout linearLayout2 = this.LJIILIIL;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        ImageView imageView2 = this.LJIIJJI;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01cd A[LOOP:3: B:93:0x01c7->B:95:0x01cd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(final com.ss.android.ugc.aweme.feed.model.Aweme r44) {
        /*
            Method dump skipped, instructions count: 1548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.SearchBarViewHolder.LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006b A[PHI: r2
      0x006b: PHI (r2v9 android.view.ViewGroup$LayoutParams) = (r2v1 android.view.ViewGroup$LayoutParams), (r2v18 android.view.ViewGroup$LayoutParams) binds: [B:28:0x006a, B:98:0x0151] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0153  */
    @Override // X.C0LMM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.ss.android.ugc.aweme.feed.model.Aweme r21, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.SearchBarViewHolder.LJI(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
        /*
            r1 = this;
            android.widget.TextView r0 = r1.LIZLLL
            if (r0 == 0) goto L7
            r0.setText(r2)
        L7:
            r1.LJIIZILJ = r2
            if (r2 == 0) goto L4c
            int r0 = r2.length()
            if (r0 == 0) goto L4c
            java.lang.String r0 = com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.SearchBarViewHolder.LJJII
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L4c
            com.ss.android.ugc.aweme.service.lite.ISearchGoldService$Companion r0 = com.ss.android.ugc.aweme.service.lite.ISearchGoldService.Companion
            r0.getClass()
            java.lang.String r0 = com.ss.android.ugc.aweme.service.lite.ISearchGoldService.Companion.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L4c
            com.ss.android.ugc.aweme.search.entrance.detailpage.VideoPhData r0 = new com.ss.android.ugc.aweme.search.entrance.detailpage.VideoPhData
            r0.<init>()
            r0.setVideoPhWord(r2)
            r0.setVideoPhWordId(r3)
            r0.setVideoPhWordLogId(r4)
            r1.LJIJ = r0
        L38:
            if (r2 == 0) goto L48
            int r0 = r2.length()
            if (r0 == 0) goto L48
            java.lang.String r0 = com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.SearchBarViewHolder.LJJII
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L4b
        L48:
            r1.LJIIIIZZ()
        L4b:
            return
        L4c:
            r0 = 0
            r1.LJIJ = r0
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.SearchBarViewHolder.LJIIJJI(java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // X.C0LMM
    public final void LIZIZ(final View rootView, FeedParam param, boolean z) {
        String eventType;
        String eventType2;
        FeedSearchBarConfig feedSearchBarConfig;
        Drawable drawableMutate;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view;
        Drawable background;
        Drawable drawableMutate2;
        Drawable drawableMutate3;
        ImageView imageView;
        String eventType3;
        ConstraintLayout constraintLayout;
        String eventType4;
        C1217680hgR c1217680hgR;
        C1217680hgR c1217680hgR2;
        View view2;
        Float fValueOf;
        int i;
        FontMode fontMode;
        ViewGroup.LayoutParams layoutParams4;
        Drawable background2;
        Drawable drawableMutate4;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(param, "param");
        this.LJIILL = param;
        this.LJIIIIZZ = z;
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.root_layout);
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ogy);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.et_search_kw);
        this.LIZLLL = textView;
        if (textView != null) {
            ViewCompat.setAccessibilityDelegate(textView, new AccessibilityDelegateCompat() { // from class: X.0hEO
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setTooltipText(rootView.getContext().getString(R.string.__res_0x7f112c40));
                }
            });
        }
        C1217780hgb c1217780hgb = DetailSearchBarAndBoxFixExp.LIZ;
        this.LJI = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.pq0);
        FeedParam feedParam = this.LJIILL;
        if (feedParam != null) {
            eventType = feedParam.getEventType();
        } else {
            eventType = null;
        }
        if (C1217830hgg.LIZ(eventType)) {
            ECommodityFeedSearchBarConfig eCommodityFeedSearchBarConfig = new ECommodityFeedSearchBarConfig();
            eCommodityFeedSearchBarConfig.setSearchBarStyle(1);
            eCommodityFeedSearchBarConfig.setSearchBarHeight(40.0f);
            eCommodityFeedSearchBarConfig.setSearchBarAlpha(0.3f);
            eCommodityFeedSearchBarConfig.setSearchBarBorderStyle(0);
            eCommodityFeedSearchBarConfig.setSuggestWordFontSize(15.0f);
            eCommodityFeedSearchBarConfig.setSuggestWordFontColor("#C0FFFFFF");
            eCommodityFeedSearchBarConfig.setSearchBtnFontSize(15.0f);
            eCommodityFeedSearchBarConfig.setSearchBtnFontColor("#E6FFFFFF");
            eCommodityFeedSearchBarConfig.setSearchFontShadow(1);
            eCommodityFeedSearchBarConfig.setSearchBtnShow(1);
            eCommodityFeedSearchBarConfig.setSearchIconShow(1);
            eCommodityFeedSearchBarConfig.setSearchCameraShow(1);
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.nhb);
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            View view3 = this.LIZJ;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.__res_0x7f081b7e);
            }
            View view4 = this.LIZJ;
            if (view4 != null && (layoutParams4 = view4.getLayoutParams()) != null) {
                layoutParams4.height = DimensUtilKt.getDp(Float.valueOf(eCommodityFeedSearchBarConfig.getSearchBarHeight()));
            } else {
                layoutParams4 = null;
            }
            UIUtils.updateLayoutMargin(this.LIZJ, 0, 0, (int) UIUtils.dip2Px(this.LIZ, 16.0f), 0);
            View view5 = this.LIZJ;
            if (view5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams4);
            }
            View view6 = this.LIZJ;
            if (view6 != null && (background2 = view6.getBackground()) != null && (drawableMutate4 = background2.mutate()) != null) {
                drawableMutate4.setAlpha((int) (eCommodityFeedSearchBarConfig.getSearchBarAlpha() * 255));
            }
            TextView textView2 = this.LIZLLL;
            if (textView2 != null) {
                textView2.setTextSize(eCommodityFeedSearchBarConfig.getSuggestWordFontSize());
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(eCommodityFeedSearchBarConfig.getSuggestWordFontColor()));
                textView2.setShadowLayer(2.0f, 0.0f, 0.0f, LJJIIZ);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.pqz);
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._28q_res_0x7f0abd86);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            textView3.setTextSize(eCommodityFeedSearchBarConfig.getSearchBtnFontSize());
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(eCommodityFeedSearchBarConfig.getSearchBtnFontColor()));
            textView3.setShadowLayer(2.0f, 0.0f, 0.0f, LJJIIZ);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, UnitUtils.dp2px(12.0d), 0);
            ViewCompat.setAccessibilityDelegate(textView3, new AccessibilityDelegateCompat() { // from class: X.0hgW
                public final /* synthetic */ String a = "按钮";
                public final /* synthetic */ String b = "搜索";

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setTooltipText(this.a);
                    host.setContentDescription(this.b);
                }
            });
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hdy);
            this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
        } else {
            FeedParam feedParam2 = this.LJIILL;
            if (feedParam2 != null) {
                eventType2 = feedParam2.getEventType();
            } else {
                eventType2 = null;
            }
            if (!C1217830hgg.LIZ(eventType2) && (feedSearchBarConfig = C1217750hgY.LIZ) != null) {
                if (feedSearchBarConfig.getSearchIconShow() == 0 && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.nhb)) != null) {
                    imageView.setVisibility(8);
                }
                int searchBarStyle = feedSearchBarConfig.getSearchBarStyle();
                if (searchBarStyle != 1) {
                    if (searchBarStyle != 2) {
                        View view7 = this.LIZJ;
                        if (view7 != null) {
                            view7.setBackgroundResource(R.drawable.__res_0x7f08174d);
                        }
                    } else {
                        View view8 = this.LIZJ;
                        if (view8 != null) {
                            Context context = view8.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f081756);
                            if (drawable != null) {
                                DrawableCompat.wrap(drawable);
                                drawableMutate3 = drawable.mutate();
                                Intrinsics.checkNotNullExpressionValue(drawableMutate3, "mutate(...)");
                                DrawableCompat.setTint(drawableMutate3, -1);
                            } else {
                                drawableMutate3 = null;
                            }
                            view8.setBackground(drawableMutate3);
                        }
                    }
                } else {
                    View view9 = this.LIZJ;
                    if (view9 != null) {
                        Context context2 = view9.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        Drawable drawable2 = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f081754);
                        if (drawable2 != null) {
                            DrawableCompat.wrap(drawable2);
                            drawableMutate = drawable2.mutate();
                            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                            DrawableCompat.setTint(drawableMutate, -1);
                        } else {
                            drawableMutate = null;
                        }
                        view9.setBackground(drawableMutate);
                    }
                }
                View view10 = this.LIZJ;
                if (view10 != null && (layoutParams = view10.getLayoutParams()) != null) {
                    layoutParams.height = DimensUtilKt.getDp(Float.valueOf(feedSearchBarConfig.getSearchBarHeight()));
                } else {
                    layoutParams = null;
                }
                View view11 = this.LIZJ;
                if (view11 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view11, layoutParams);
                }
                View view12 = this.LIZJ;
                if (view12 != null && (background = view12.getBackground()) != null && (drawableMutate2 = background.mutate()) != null) {
                    drawableMutate2.setAlpha((int) (feedSearchBarConfig.getSearchBarAlpha() * 255));
                }
                int searchBarBorderStyle = feedSearchBarConfig.getSearchBarBorderStyle();
                if (searchBarBorderStyle != 1) {
                    if (searchBarBorderStyle == 2 && (view = this.LIZJ) != null) {
                        view.setBackgroundResource(R.drawable.__res_0x7f081757);
                    }
                } else {
                    View view13 = this.LIZJ;
                    if (view13 != null) {
                        view13.setBackgroundResource(R.drawable.__res_0x7f081758);
                    }
                }
                TextView textView4 = this.LIZLLL;
                if (textView4 != null) {
                    textView4.setTextSize(feedSearchBarConfig.getSuggestWordFontSize());
                    textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(feedSearchBarConfig.getSuggestWordFontColor()));
                    if (feedSearchBarConfig.getSearchFontShadow() == 1) {
                        textView4.setShadowLayer(2.0f, 0.0f, 0.0f, LJJIIZ);
                    }
                }
                if (feedSearchBarConfig.getSearchBtnShow() == 1) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.pqz);
                    TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._28q_res_0x7f0abd86);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                    textView5.setTextSize(feedSearchBarConfig.getSearchBtnFontSize());
                    textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(feedSearchBarConfig.getSearchBtnFontColor()));
                    if (feedSearchBarConfig.getSearchFontShadow() == 1) {
                        textView5.setShadowLayer(2.0f, 0.0f, 0.0f, LJJIIZ);
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(0, 0, UnitUtils.dp2px(12.0d), 0);
                    ViewCompat.setAccessibilityDelegate(textView5, new AccessibilityDelegateCompat() { // from class: X.0hgW
                        public final /* synthetic */ String a = "按钮";
                        public final /* synthetic */ String b = "搜索";

                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            info.setTooltipText(this.a);
                            host.setContentDescription(this.b);
                        }
                    });
                }
                ImageView imageView3 = this.LJIIJJI;
                if (imageView3 != null && (layoutParams2 = imageView3.getLayoutParams()) != null) {
                    layoutParams2.width = DimensUtilKt.getDp(16);
                    layoutParams2.height = DimensUtilKt.getDp(16);
                } else {
                    layoutParams2 = null;
                }
                ImageView imageView4 = this.LJIIJJI;
                if (imageView4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView4, layoutParams2);
                }
                TextView textView6 = this.LIZLLL;
                if (textView6 != null) {
                    layoutParams3 = textView6.getLayoutParams();
                } else {
                    layoutParams3 = null;
                }
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams.setMargins(DimensUtilKt.getDp(4), 0, DimensUtilKt.getDp(3), 0);
                } else {
                    marginLayoutParams = null;
                }
                TextView textView7 = this.LIZLLL;
                if (textView7 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView7, marginLayoutParams);
                }
            }
        }
        if (this.LJIIIIZZ && (view2 = this.LIZJ) != null && ((Boolean) SearchInnerPageLargeFontExp.LIZ.getValue()).booleanValue()) {
            ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
            if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
                fValueOf = Float.valueOf(fontMode.getFontScale());
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(fValueOf, FontMode.LargeFont130.getFontScale())) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nhb);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n_s);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hdz);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    i = -1;
                    ViewExtensionsKt.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, FontMode.LargeFont115.getFontScale(), -1);
                } else {
                    i = -1;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                    ViewExtensionsKt.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, FontMode.LargeFont115.getFontScale(), i);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                    ViewExtensionsKt.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, FontMode.LargeFont115.getFontScale(), i);
                }
            }
        }
        if (this.LJIIIIZZ && !this.LJIIIZ && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            C1217680hgR c1217680hgRLIZ = VisualSearchDetailTopBarPictureConfigExp.LIZ();
            if (c1217680hgRLIZ != null && c1217680hgRLIZ.LJII() == 0 && (c1217680hgR = (C1217680hgR) VisualSearchDetailTopBarScanConfigExp.LIZIZ.getValue()) != null && c1217680hgR.LJII() == 0 && (c1217680hgR2 = (C1217680hgR) VisualSearchDetailTopBarShootConfigExp.LIZIZ.getValue()) != null && c1217680hgR2.LJII() == 0) {
                return;
            }
            FeedParam feedParam3 = this.LJIILL;
            if (feedParam3 != null) {
                eventType3 = feedParam3.getEventType();
            } else {
                eventType3 = null;
            }
            if (!Intrinsics.areEqual(eventType3, "general_search")) {
                FeedParam feedParam4 = this.LJIILL;
                if (feedParam4 != null) {
                    eventType4 = feedParam4.getEventType();
                } else {
                    eventType4 = null;
                }
                if (!Intrinsics.areEqual(eventType4, "trending_page")) {
                    return;
                }
            }
            View view14 = this.LIZJ;
            if (!(view14 instanceof ConstraintLayout) || (constraintLayout = (ConstraintLayout) view14) == null) {
                return;
            }
            this.LJFF = new VisualSearchBarBtn(this.LIZ, constraintLayout, this.LJIILL);
        }
    }
}
