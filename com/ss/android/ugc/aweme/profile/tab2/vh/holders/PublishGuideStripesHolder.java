package com.ss.android.ugc.aweme.profile.tab2.vh.holders;

import X.C098S;
import X.C11EO;
import X.C11ER;
import X.C11ET;
import X.C1218250hhM;
import X.C1258404pP;
import X.C19287610Rb;
import X.C19290810Sh;
import X.C19295510Uc;
import X.C2227308hI;
import X.C368260EPd;
import X.C511440Jut;
import X.C851710XMo;
import X.InterfaceC2262711Dac;
import X.RunnableC19509411Ej;
import Y.AConsumerS125S0100000_38;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.profile.experiment.PostTabPublishBannerOpt;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.ui.ProfileTipManager;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PublishGuideStripesHolder extends RecyclerView.ViewHolder {
    public final InterfaceC2262711Dac a;
    public final PostAwemeAdapter b;
    public final SmartImageView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final DmtTextView f;
    public final ImageView g;
    public final View h;
    public final View i;
    public int j;
    public Disposable k;
    public C11ET l;

    /* renamed from: m, reason: collision with root package name */
    public int f11879m;
    public boolean n;
    public boolean o;
    public long p;
    public boolean q;

    public final void i2() {
        int iRoundToInt;
        ConstraintLayout constraintLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.itemView;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        gradientDrawable.setStroke(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0600f2));
        view.setBackground(gradientDrawable);
        if (C098S.LIZIZ(Boolean.valueOf(this.b.LLZ()))) {
            iRoundToInt = 0;
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        float f = 16;
        float f2 = 12;
        ViewExtensionFunctionsKt.setMargin(this.itemView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iRoundToInt);
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            float f3 = (float) 6.7d;
            marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, marginLayoutParams);
        }
        UtilsKt.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), this.g);
        View view2 = this.itemView;
        if ((view2 instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) view2) != null) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.clear(R.id.iv_close, 4);
            constraintSet.connect(R.id._2te_res_0x7f0abb1b, 7, 0, 7, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet.constrainWidth(R.id.tv_title, 0);
            constraintSet.constrainWidth(R.id.tv_content, 0);
            constraintSet.connect(R.id.tv_title, 7, R.id._2te_res_0x7f0abb1b, 6);
            constraintSet.connect(R.id.tv_content, 7, R.id._2te_res_0x7f0abb1b, 6);
            float f4 = 24;
            constraintSet.setMargin(R.id.tv_title, 7, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet.setMargin(R.id.tv_content, 7, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet.applyTo(constraintLayout);
        }
    }

    public final void h2(int i, C11ET c11et) {
        UrlModel urlModelLJIIJ;
        MyProfileGuideWidget myProfileGuideWidget;
        String strLJFF;
        JSONObject jSONObjectLJJIIJZLJL;
        String strLJFF2;
        JSONObject jSONObjectLJJIIJZLJL2;
        MyPandaFragment myPandaFragment;
        PandaMyRoot pandaMyRoot;
        Disposable disposableLIZIZ;
        if (c11et == null) {
            return;
        }
        this.l = c11et;
        this.j = i;
        this.d.setText(c11et.LJIIZILJ());
        DmtTextView dmtTextView = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("主标题");
        sb.append(c11et.LJIIZILJ());
        dmtTextView.setContentDescription(StringBuilderCache.release(sb));
        if (StringUtilsKt.isNonNullOrEmpty(c11et.LJIILL()) && StringUtilsKt.isNonNullOrEmpty(c11et.LJIILJJIL())) {
            if (TiktokSkinHelper.isNightMode()) {
                disposableLIZIZ = C1218250hhM.LIZIZ(this.e, c11et.LJIILJJIL());
            } else {
                disposableLIZIZ = C1218250hhM.LIZIZ(this.e, c11et.LJIILL());
            }
            this.k = disposableLIZIZ;
        } else {
            String strLJIILIIL = c11et.LJIILIIL();
            if (strLJIILIIL != null && strLJIILIIL.length() != 0) {
                this.e.setText(c11et.LJIILIIL());
                DmtTextView dmtTextView2 = this.e;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("副标题");
                sb2.append(c11et.LJIILIIL());
                dmtTextView2.setContentDescription(StringBuilderCache.release(sb2));
                DmtTextView dmtTextView3 = this.e;
                if (dmtTextView3 != null) {
                    dmtTextView3.setVisibility(0);
                }
            } else {
                DmtTextView dmtTextView4 = this.e;
                if (dmtTextView4 != null) {
                    dmtTextView4.setVisibility(8);
                }
            }
        }
        if (TiktokSkinHelper.isNightMode() && c11et.LJ() != null) {
            urlModelLJIIJ = c11et.LJ();
        } else {
            urlModelLJIIJ = c11et.LJIIJ();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLJIIJ));
        lightenImageRequestBuilderLoad.into(this.c);
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.f11879m, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        lightenImageRequestBuilderLoad.circle(builder.build());
        lightenImageRequestBuilderLoad.display();
        this.f.setText(c11et.LIZJ());
        DmtTextView dmtTextView5 = this.f;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("按钮");
        sb3.append(c11et.LIZJ());
        dmtTextView5.setContentDescription(StringBuilderCache.release(sb3));
        this.g.setContentDescription("关闭");
        DrawableCompat.setTint(this.g.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.g.getContext(), R.color.__res_0x7f060187));
        C11ET c11etLIZ = C11ER.LIZ(this.b.I);
        C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this.b.I);
        if (c19290810ShLIZIZ != null && (pandaMyRoot = (PandaMyRoot) c19290810ShLIZIZ.LIZIZ(PandaMyRoot.class)) != null) {
            myProfileGuideWidget = pandaMyRoot.x;
        } else {
            myProfileGuideWidget = null;
        }
        long jLongValue = 0;
        if (!this.n) {
            Long lLIZIZ = C11ER.LIZIZ(this.b.I);
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            }
            this.p = jLongValue;
            if (c11etLIZ != null && Intrinsics.areEqual(c11etLIZ.LJIIIZ(), Boolean.TRUE) && (strLJFF2 = c11etLIZ.LJFF()) != null && (jSONObjectLJJIIJZLJL2 = CommonUtilsKt.LJJIIJZLJL(strLJFF2)) != null) {
                String strOptString = jSONObjectLJJIIJZLJL2.optString("homepage_publish_guide_id");
                String strOptString2 = jSONObjectLJJIIJZLJL2.optString("homepage_publish_guide_type");
                Lazy<Keva> lazy = ProfileTipManager.LIZLLL;
                Intrinsics.checkNotNull(strOptString);
                Intrinsics.checkNotNull(strOptString2);
                C11EO.LIZ(myProfileGuideWidget, strOptString, strOptString2);
                AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 755), 122));
                C19290810Sh c19290810ShLIZIZ2 = C19287610Rb.LIZIZ(this.b.I);
                if (c19290810ShLIZIZ2 != null && (myPandaFragment = c19290810ShLIZIZ2.c) != null) {
                    ((PandaEventViewModel) C851710XMo.LIZIZ(ViewModelProvider.Companion, myPandaFragment).get(Reflection.getOrCreateKotlinClass(PandaEventViewModel.class))).a.observe(myPandaFragment.getViewLifecycleOwner(), new C511440Jut(new ALambdaS511S0200000_38(this, myProfileGuideWidget, 123)));
                }
            }
            InterfaceC2262711Dac interfaceC2262711Dac = this.a;
            if (interfaceC2262711Dac != null) {
                interfaceC2262711Dac.eV(1, c11etLIZ);
            }
            this.n = true;
            return;
        }
        Long lLIZIZ2 = C11ER.LIZIZ(this.b.I);
        if (lLIZIZ2 != null) {
            jLongValue = lLIZIZ2.longValue();
        }
        if (this.p == jLongValue) {
            return;
        }
        this.p = jLongValue;
        if (c11etLIZ != null && Intrinsics.areEqual(c11etLIZ.LJIIIZ(), Boolean.TRUE)) {
            C11ET c11etLIZ2 = C11ER.LIZ(this.b.I);
            if (c11etLIZ2 != null && (strLJFF = c11etLIZ2.LJFF()) != null && (jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(strLJFF)) != null) {
                String strOptString3 = jSONObjectLJJIIJZLJL.optString("homepage_publish_guide_id");
                String strOptString4 = jSONObjectLJJIIJZLJL.optString("homepage_publish_guide_type");
                Lazy<Keva> lazy2 = ProfileTipManager.LIZLLL;
                Intrinsics.checkNotNull(strOptString3);
                Intrinsics.checkNotNull(strOptString4);
                C11EO.LIZ(myProfileGuideWidget, strOptString3, strOptString4);
            }
            InterfaceC2262711Dac interfaceC2262711Dac2 = this.a;
            if (interfaceC2262711Dac2 == null) {
                return;
            }
            interfaceC2262711Dac2.eV(1, c11etLIZ2);
            return;
        }
        InterfaceC2262711Dac interfaceC2262711Dac3 = this.a;
        if (interfaceC2262711Dac3 == null) {
            return;
        }
        interfaceC2262711Dac3.eV(1, c11etLIZ);
    }

    public final void j2(View view, int i, InterfaceC2262711Dac interfaceC2262711Dac, C11ET c11et) {
        String strLIZ;
        if (i != 2) {
            if (i != 7) {
                strLIZ = "";
            } else {
                strLIZ = C19295510Uc.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{c11et.LJIIL(), c11et.LJIIJJI()}));
            }
        } else {
            strLIZ = C19295510Uc.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{c11et.LJIIJJI(), c11et.LJIIL()}));
        }
        SmartRouter.buildRoute(view.getContext(), strLIZ).open();
        C368260EPd c368260EPdLIZLLL = c11et.LIZLLL();
        if (c368260EPdLIZLLL == null || !c368260EPdLIZLLL.LIZIZ()) {
            this.b.G2 = false;
            TimonTransmit.android_view_View_postDelayed(view, new RunnableC19509411Ej(this), 300L);
        }
        if (interfaceC2262711Dac != null) {
            interfaceC2262711Dac.eV(i, c11et);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishGuideStripesHolder(final View itemView, C11ET c11et, InterfaceC2262711Dac interfaceC2262711Dac, PostAwemeAdapter postAwemeAdapter) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ConstraintLayout.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        int i;
        ConstraintLayout.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ConstraintLayout.LayoutParams layoutParams4;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(postAwemeAdapter, "postAwemeAdapter");
        this.a = interfaceC2262711Dac;
        this.b = postAwemeAdapter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.d = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = dmtTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2te_res_0x7f0abb1b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DmtTextView dmtTextView3 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.f = dmtTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.g = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dxe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.l = c11et;
        this.f11879m = 4;
        this.o = true;
        this.q = true;
        setIsRecyclable(false);
        if (PostTabPublishBannerOpt.LIZJ) {
            i2();
            ViewGroup.LayoutParams layoutParams5 = dmtTextView.getLayoutParams();
            if (layoutParams5 instanceof ConstraintLayout.LayoutParams) {
                layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams5;
            } else {
                layoutParams3 = null;
            }
            if (layoutParams3 != null) {
                layoutParams3.endToStart = R.id._2te_res_0x7f0abb1b;
                ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
                layoutParams3.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams3);
            }
            ViewGroup.LayoutParams layoutParams6 = dmtTextView2.getLayoutParams();
            if ((layoutParams6 instanceof ConstraintLayout.LayoutParams) && (layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams6) != null) {
                layoutParams4.endToStart = R.id._2te_res_0x7f0abb1b;
                ((ViewGroup.MarginLayoutParams) layoutParams4).width = 0;
                layoutParams4.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams4);
            }
            ViewGroup.LayoutParams layoutParams7 = imageView.getLayoutParams();
            if ((layoutParams7 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams7) != null) {
                float f = 5;
                marginLayoutParams3.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                marginLayoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, marginLayoutParams3);
            }
            ViewExKt.updateMarginRight(dmtTextView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 29, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            float f2 = 5;
            dmtTextView3.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            dmtTextView3.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            ViewGroup.LayoutParams layoutParams8 = dmtTextView3.getLayoutParams();
            if ((layoutParams8 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams8) != null) {
                marginLayoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams2.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView3, marginLayoutParams2);
            }
            this.f11879m = 2;
            float f3 = 40;
            IndicatorExternalsKt.LIZ(smartImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            PandaViewUtils.LJIILIIL(smartImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            float f4 = 6;
            UIUtils.updateLayoutMargin(smartImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            dmtTextView.setTextSize(2, 14);
        } else if (PostTabPublishBannerOpt.LIZLLL) {
            ViewGroup.LayoutParams layoutParams9 = dmtTextView.getLayoutParams();
            if ((layoutParams9 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams9) != null) {
                layoutParams2.endToStart = R.id._2te_res_0x7f0abb1b;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                layoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams2);
            }
            ViewGroup.LayoutParams layoutParams10 = dmtTextView2.getLayoutParams();
            if ((layoutParams10 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams10) != null) {
                layoutParams.endToStart = R.id._2te_res_0x7f0abb1b;
                ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
                layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams);
            }
            float f5 = 5;
            dmtTextView3.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            dmtTextView3.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            ViewGroup.LayoutParams layoutParams11 = dmtTextView3.getLayoutParams();
            if ((layoutParams11 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams11) != null) {
                marginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView3, marginLayoutParams);
            }
            float f6 = 40;
            IndicatorExternalsKt.LIZ(smartImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            PandaViewUtils.LJIILIIL(smartImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            float f7 = 16;
            float f8 = 12;
            UIUtils.updateLayoutMargin(smartImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            dmtTextView.setTextSize(2, 14);
            ViewExKt.updateMarginRight(imageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            i2();
        }
        TimonTransmit.android_view_View_post(itemView, new Runnable() { // from class: X.11Ee
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtTextView dmtTextView4 = this.a.f;
                C563590Lwo.LIZ(dmtTextView4, 0.0f, (itemView.getHeight() - this.a.f.getTop()) - this.a.f.getHeight(), 0, dmtTextView4.getTop());
            }
        });
        boolean z = PostTabPublishBannerOpt.LIZIZ;
        C1258404pP.LIZJ(z ? itemView : viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ALambdaS922S0100000_38(this, 752));
        if (TiktokSkinHelper.isNightMode()) {
            i = 872295509;
        } else {
            i = 268315733;
        }
        dmtTextView3.setBackground(PandaViewUtils.LJIIJJI(4.0f, i));
        C1258404pP.LIZJ(dmtTextView3, new ALambdaS922S0100000_38(this, 753));
        C1258404pP.LIZJ(z ? imageView : viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ALambdaS922S0100000_38(this, 754));
        ProfileLargeFontModeUtil.LIZ.getClass();
        dmtTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
        dmtTextView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        dmtTextView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
        IndicatorExternalsKt.LIZ(smartImageView, ProfileLargeFontModeUtil.LJIIZILJ(40));
        PandaViewUtils.LJIILIIL(smartImageView, ProfileLargeFontModeUtil.LJIIZILJ(40));
        IndicatorExternalsKt.LIZ(imageView, ProfileLargeFontModeUtil.LJIIZILJ(12));
        PandaViewUtils.LJIILIIL(imageView, ProfileLargeFontModeUtil.LJIIZILJ(12));
    }
}
