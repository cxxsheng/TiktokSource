package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard;

import X.C1010780cIj;
import X.C1010920cIx;
import X.C1010950cJ0;
import X.C1010960cJ1;
import X.C1010980cJ3;
import X.C1044620dBJ;
import X.InterfaceC2154508Pk;
import X.ViewOnClickListenerC1010790cIk;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.RecommendInfoStruct;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MainPoiViewHolder {
    public final View LIZ;
    public final UsingViews LIZIZ;
    public final C1010920cIx LIZJ;
    public InterfaceC2154508Pk LIZLLL;
    public FeedShopCardStruct LJ;

    public static boolean LIZIZ(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public final void LIZJ(String str) {
        TextView textView = this.LIZIZ.LJIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 165);
        sb.append(str);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(DuxUnitExtensionKt.dp2px(11)), 0, 1, 17);
        textView.setText(spannableString);
    }

    public static final class UsingViews {
        public final View LIZ;
        public final TextView LIZIZ;
        public final TextView LIZJ;
        public final ViewGroup LIZLLL;
        public final C1010980cJ3 LJ;
        public final C1010980cJ3 LJFF;
        public final C1010980cJ3 LJI;
        public final View LJII;
        public final ViewGroup LJIIIIZZ;
        public final SmartImageView LJIIIZ;
        public final ViewGroup LJIIJ;
        public final TextView LJIIJJI;
        public final TextView LJIIL;
        public final TextView LJIILIIL;
        public final TextView LJIILJJIL;
        public final ViewGroup LJIILL;
        public final Lazy LJIILLIIL;

        public UsingViews(View rootView) {
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            this.LIZ = rootView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.LIZIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._23f_res_0x7f0abcaf);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.LIZJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4al_res_0x7f0ac4c1);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.LIZLLL = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mvo);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._15y_res_0x7f0ab6c5);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.LJ = new C1010980cJ3((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mvp);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._15z_res_0x7f0ab6c6);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            this.LJFF = new C1010980cJ3((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mvq);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._150_res_0x7f0ab6c7);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
            this.LJI = new C1010980cJ3((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4qz_res_0x7f0ac753);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
            this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4am_res_0x7f0ac4c2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
            this.LJIIIIZZ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.nkd);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
            this.LJIIIZ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4ao_res_0x7f0ac4c4);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
            this.LJIIJ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._3ag_res_0x7f0abe6c);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
            this.LJIIJJI = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._2___res_0x7f0abe65);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
            this.LJIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._3ad_res_0x7f0abe69);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
            this.LJIILIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._3ab_res_0x7f0abe67);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
            this.LJIILJJIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4ar_res_0x7f0ac4c7);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
            this.LJIILL = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
            this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 286));
        }
    }

    public MainPoiViewHolder(Context context, boolean z) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d26b0, null, false);
        this.LIZ = rootView;
        Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
        UsingViews usingViews = new UsingViews(rootView);
        if (z) {
            C1010960cJ1 c1010960cJ1 = (C1010960cJ1) usingViews.LJIILLIIL.getValue();
            C1044620dBJ.LJJJLL(c1010960cJ1.LIZ, DuxUnitExtensionKt.dp2px(42));
            C1044620dBJ.LJJJLL(c1010960cJ1.LIZIZ, 0);
            C1044620dBJ.LJJJLL(c1010960cJ1.LIZJ, DuxUnitExtensionKt.dp2px(8));
            C1044620dBJ.LJJJLL(c1010960cJ1.LIZLLL, DuxUnitExtensionKt.dp2px(12));
            C1044620dBJ.LJJJLL(c1010960cJ1.LJ, DuxUnitExtensionKt.dp2px(12));
            C1044620dBJ.LJJJLL(c1010960cJ1.LJFF, DuxUnitExtensionKt.dp2px(12));
            C1044620dBJ.LJJJLL(c1010960cJ1.LJI, DuxUnitExtensionKt.dp2px(16));
        }
        ViewOnClickListenerC1010790cIk viewOnClickListenerC1010790cIk = new ViewOnClickListenerC1010790cIk(this);
        TextView textView = usingViews.LIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, viewOnClickListenerC1010790cIk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, viewOnClickListenerC1010790cIk);
        TextView textView2 = usingViews.LIZJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, viewOnClickListenerC1010790cIk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView2, viewOnClickListenerC1010790cIk);
        ViewGroup viewGroup = usingViews.LIZLLL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, viewOnClickListenerC1010790cIk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewGroup, viewOnClickListenerC1010790cIk);
        ViewGroup viewGroup2 = usingViews.LJIIIIZZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, viewOnClickListenerC1010790cIk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewGroup2, viewOnClickListenerC1010790cIk);
        ViewGroup viewGroup3 = usingViews.LJIILL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, viewOnClickListenerC1010790cIk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewGroup3, viewOnClickListenerC1010790cIk);
        this.LIZIZ = usingViews;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1010950cJ0(usingViews.LIZIZ, CameraPositionSearchWaitTime.DEFAULT, LivePhotoEditExperiments.DEFAULT));
        arrayList.add(new C1010950cJ0(usingViews.LIZJ, CameraPositionSearchWaitTime.DEFAULT, LivePhotoEditExperiments.DEFAULT));
        arrayList.add(new C1010950cJ0(usingViews.LIZLLL, CameraPositionSearchWaitTime.DEFAULT, LivePhotoEditExperiments.DEFAULT));
        arrayList.add(new C1010950cJ0(usingViews.LJII, CameraPositionSearchWaitTime.DEFAULT, LivePhotoEditExperiments.DEFAULT));
        arrayList.add(new C1010950cJ0(usingViews.LJIIIIZZ, 250, 550));
        arrayList.add(new C1010950cJ0(usingViews.LJIILL, 300, 600));
        this.LIZJ = new C1010920cIx(arrayList);
    }

    public static void LIZ(C1010980cJ3 c1010980cJ3, RecommendInfoStruct recommendInfoStruct, boolean z) {
        if (z) {
            ViewUtils.LJIILIIL(c1010980cJ3.LIZIZ, 0);
            c1010980cJ3.LIZIZ.setText(recommendInfoStruct.getDishName());
        } else {
            ViewUtils.LJIILIIL(c1010980cJ3.LIZIZ, 8);
        }
        UrlModel headImage = recommendInfoStruct.getHeadImage();
        if (headImage != null) {
            C1010780cIj c1010780cIj = C1010780cIj.LIZ;
            SmartImageView smartImageView = c1010980cJ3.LIZ;
            c1010780cIj.getClass();
            C1010780cIj.LIZLLL(smartImageView, headImage);
        }
    }
}
