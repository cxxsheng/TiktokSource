package com.bytedance.android.shopping.anchorv4.voavhs.shop;

import X.C0XNL;
import X.C337460D4r;
import X.C357840Dtj;
import X.InterfaceC319430CXi;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.view.AnchorV3RecInShopBoxView;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.IconsWithSpaceElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.LynxCardView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ImageExtensionsKt;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV4ShopAndStoreView extends LinearLayout implements ActionHubAccessor {
    public TextElementView A;
    public LongContentLabelComponentView B;
    public TagsScrollBoxComponentView C;
    public LongContentLabelComponentView D;
    public TextElementView E;
    public TextWithOneIconElementView F;
    public TextWithOneIconElementView G;
    public SimpleDraweeView H;
    public TagsScrollBoxComponentView H0;
    public ConstraintLayout I;

    /* renamed from: J, reason: collision with root package name */
    public final C337460D4r f7072J;
    public AnchorV4VM K;
    public LinearLayout L;
    public TextWithOneIconElementView L0;
    public LinearLayout M;
    public LinearLayout N;

    /* renamed from: O, reason: collision with root package name */
    public LinearLayout f7073O;
    public View P;
    public View P0;
    public View Q;
    public RoundedFrameLayout R;
    public TextWithOneIconElementView S;
    public AnchorV4ShopAndStoreMeta T;
    public ECDraweeView U;
    public View V;
    public View V0;
    public TextWithOneIconElementView W;
    public InterfaceC319430CXi a;
    public LinearLayout b;
    public View b1;
    public ConstraintLayout c;
    public LinearLayout d;
    public MediaBoxElementView e;
    public TextWithOneIconElementView f;
    public View g;
    public Boolean g1;
    public TextWithOneIconElementView h;
    public TextWithOneIconElementView i;
    public TextWithOneIconElementView j;
    public IconsWithSpaceElementView k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public View f7074m;
    public TextElementView n;
    public TextElementView o;
    public View p;
    public LynxCardView q;
    public TextElementView r;
    public LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public View f7075t;
    public TextElementView u;
    public LongContentLabelComponentView v;
    public LongContentLabelComponentView w;
    public LongContentLabelComponentView x;
    public AnchorV3RecInShopBoxView y;
    public TextWithOneIconElementView z;

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Action associatedAction() {
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Object descriptionVO() {
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final InterfaceC319430CXi actionHub() {
        return this.a;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StarType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StarType[] $VALUES;
        public static final StarType BLANK;
        public static final StarType FULL;
        public static final StarType HALF;

        public static EnumEntries<StarType> getEntries() {
            return $ENTRIES;
        }

        public static StarType[] values() {
            return (StarType[]) $VALUES.clone();
        }

        static {
            StarType starType = new StarType("FULL", 0);
            FULL = starType;
            StarType starType2 = new StarType("HALF", 1);
            HALF = starType2;
            StarType starType3 = new StarType("BLANK", 2);
            BLANK = starType3;
            StarType[] starTypeArr = {starType, starType2, starType3};
            $VALUES = starTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(starTypeArr);
        }

        public static StarType valueOf(String str) {
            return (StarType) Enum.valueOf(StarType.class, str);
        }

        public StarType(String str, int i) {
        }
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final String getOnLimitClickBindKey(Action action) {
        return ActionHubAccessor.DefaultImpls.LIZJ(action);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public void setActionHub(InterfaceC319430CXi hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.a = hub;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.f7072J.LJ(canvas);
        super.draw(canvas);
        this.f7072J.LIZLLL(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.sho1.anc97", "com_bytedance_android_shopping_anchorv4_voavhs_shop_AnchorV4ShopAndStoreView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4ShopAndStoreView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = null;
        C337460D4r c337460D4r = new C337460D4r(this);
        this.f7072J = c337460D4r;
        LIZLLL(R.layout.__res_0x7f0d0ce6);
        ActionHubAccessor.DefaultImpls.LIZ(this, this, new Action("root", null, null, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("check_login", true))));
        c337460D4r.LJFF(new Radius(8, 8, 8, 8));
    }

    public final void LIZIZ(AnchorV4ShopAndStoreDisplay anchorV4ShopAndStoreDisplay) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        AnchorV4ShopAmbient shopAmbient = anchorV4ShopAndStoreDisplay.getShopAmbient();
        if (shopAmbient != null) {
            LinearLayout linearLayout = this.d;
            SimpleDraweeView simpleDraweeView = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llShopExtra");
                linearLayout = null;
            }
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
            }
            LinearLayout linearLayout2 = this.d;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llShopExtra");
                linearLayout2 = null;
            }
            linearLayout2.setBackground(DrawableDslKt.shapeDrawable((AnchorV4ShopAndStoreView$bindShopAmbient$1$2) new Function1<IGradientDrawable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreView$bindShopAmbient$1$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IGradientDrawable iGradientDrawable) {
                    IGradientDrawable shapeDrawable = iGradientDrawable;
                    Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
                    shapeDrawable.corners(AFLambdaS359S0000000_7.get$arr$(145));
                    shapeDrawable.setSolidColor(-1);
                    return Unit.INSTANCE;
                }
            }));
            LinearLayout linearLayout3 = this.b;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llShopInfo");
                linearLayout3 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = linearLayout3.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(14);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, marginLayoutParams2);
            }
            ConstraintLayout constraintLayout = this.I;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shopContainer");
                constraintLayout = null;
            }
            ExtensionsKt.LJIIIZ(constraintLayout, shopAmbient.getBackGround());
            TextWithOneIconElement title = shopAmbient.getTitle();
            if (title != null) {
                TextWithOneIconElementView textWithOneIconElementView = this.F;
                if (textWithOneIconElementView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shopAmbientTitle");
                    textWithOneIconElementView = null;
                }
                textWithOneIconElementView.setVisibility(0);
                TextWithOneIconElementView textWithOneIconElementView2 = this.F;
                if (textWithOneIconElementView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shopAmbientTitle");
                    textWithOneIconElementView2 = null;
                }
                TextWithOneIconElementView.LIZ(textWithOneIconElementView2, title, null, false, null, 14);
            } else {
                TextWithOneIconElementView textWithOneIconElementView3 = this.F;
                if (textWithOneIconElementView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shopAmbientTitle");
                    textWithOneIconElementView3 = null;
                }
                textWithOneIconElementView3.setVisibility(8);
            }
            TextWithOneIconElement slogan = shopAmbient.getSlogan();
            if (slogan != null) {
                TextWithOneIconElementView textWithOneIconElementView4 = this.G;
                if (textWithOneIconElementView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shopAmbientSlogan");
                    textWithOneIconElementView4 = null;
                }
                textWithOneIconElementView4.setVisibility(0);
                TextWithOneIconElementView textWithOneIconElementView5 = this.G;
                if (textWithOneIconElementView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shopAmbientSlogan");
                    textWithOneIconElementView5 = null;
                }
                TextWithOneIconElementView.LIZ(textWithOneIconElementView5, slogan, null, false, null, 14);
            } else {
                TextWithOneIconElementView textWithOneIconElementView6 = this.G;
                if (textWithOneIconElementView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shopAmbientSlogan");
                    textWithOneIconElementView6 = null;
                }
                textWithOneIconElementView6.setVisibility(8);
            }
            ImageModel shading = shopAmbient.getShading();
            if (shading != null) {
                SimpleDraweeView simpleDraweeView2 = this.H;
                if (simpleDraweeView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shopAmbientShading");
                    simpleDraweeView2 = null;
                }
                simpleDraweeView2.setVisibility(0);
                SimpleDraweeView simpleDraweeView3 = this.H;
                if (simpleDraweeView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shopAmbientShading");
                    simpleDraweeView3 = null;
                }
                ImageExtensionsKt.LIZLLL(simpleDraweeView3, shading, null);
                return;
            }
            SimpleDraweeView simpleDraweeView4 = this.H;
            if (simpleDraweeView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shopAmbientShading");
            } else {
                simpleDraweeView = simpleDraweeView4;
            }
            simpleDraweeView.setVisibility(8);
        }
    }

    public final void LIZ(AnchorV4ShopAndStoreDisplay anchorV4ShopAndStoreDisplay) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        AnchorV4ShopDetailMainInfo shopDetailMainInfo = anchorV4ShopAndStoreDisplay.getShopDetailMainInfo();
        View view = null;
        if (shopDetailMainInfo != null) {
            LinearLayout linearLayout = this.l;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llScore");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            TextWithOneIconElement shopRating = shopDetailMainInfo.getShopRating();
            if (shopRating != null) {
                TextWithOneIconElementView textWithOneIconElementView = this.S;
                if (textWithOneIconElementView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainInfoScore");
                    textWithOneIconElementView = null;
                }
                textWithOneIconElementView.setVisibility(0);
                TextWithOneIconElementView textWithOneIconElementView2 = this.S;
                if (textWithOneIconElementView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainInfoScore");
                    textWithOneIconElementView2 = null;
                }
                TextWithOneIconElementView.LIZ(textWithOneIconElementView2, shopRating, null, false, null, 14);
            } else {
                TextWithOneIconElementView textWithOneIconElementView3 = this.S;
                if (textWithOneIconElementView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainInfoScore");
                    textWithOneIconElementView3 = null;
                }
                textWithOneIconElementView3.setVisibility(8);
            }
            List<TextElement> textArray = shopDetailMainInfo.getTextArray();
            if (textArray != null && (!textArray.isEmpty())) {
                View view2 = this.f7074m;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llFollowAndSales");
                    view2 = null;
                }
                view2.setVisibility(0);
                TextElementView textElementView = this.n;
                if (textElementView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tivFollow");
                    textElementView = null;
                }
                textElementView.LJIJJ((TextElement) CollectionsKt___CollectionsKt.getOrNull(textArray, 0));
                TextElementView textElementView2 = this.o;
                if (textElementView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tivSales");
                    textElementView2 = null;
                }
                textElementView2.LJIJJ((TextElement) CollectionsKt___CollectionsKt.getOrNull(textArray, 1));
                if (textArray.size() <= 1) {
                    View view3 = this.p;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followDivider");
                    } else {
                        view = view3;
                    }
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            View view4 = this.f7074m;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llFollowAndSales");
            } else {
                view = view4;
            }
            view.setVisibility(8);
            return;
        }
        List<TextElement> followAndSellInfo = anchorV4ShopAndStoreDisplay.getFollowAndSellInfo();
        if (followAndSellInfo == null) {
            return;
        }
        if (followAndSellInfo.isEmpty()) {
            View view5 = this.f7074m;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llFollowAndSales");
            } else {
                view = view5;
            }
            view.setVisibility(8);
            return;
        }
        TextElementView textElementView3 = this.n;
        if (textElementView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tivFollow");
            textElementView3 = null;
        }
        ViewGroup.LayoutParams layoutParams = textElementView3.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = C357840Dtj.LIZIZ(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textElementView3, marginLayoutParams);
        }
        TextElementView textElementView4 = this.n;
        if (textElementView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tivFollow");
            textElementView4 = null;
        }
        textElementView4.LJIJJ((TextElement) CollectionsKt___CollectionsKt.getOrNull(followAndSellInfo, 0));
        TextElementView textElementView5 = this.o;
        if (textElementView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tivSales");
            textElementView5 = null;
        }
        textElementView5.LJIJJ((TextElement) CollectionsKt___CollectionsKt.getOrNull(followAndSellInfo, 1));
        if (followAndSellInfo.size() <= 1) {
            View view6 = this.p;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followDivider");
                view6 = null;
            }
            view6.setVisibility(8);
        }
        View view7 = this.f7074m;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llFollowAndSales");
        } else {
            view = view7;
        }
        view.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreDisplay r17) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreView.LIZJ(com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreDisplay):void");
    }

    public final void LIZLLL(int i) {
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.get(context).getView(i, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.at6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.auq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.at3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.atd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (MediaBoxElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.auu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.auv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aut);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.atl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.k = (IconsWithSpaceElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.at2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.l = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.as2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.f7074m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ast);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.n = (TextElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.o = (TextElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ass);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y74);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.q = (LynxCardView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.r = (TextElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.at__res_0x7f0a09c0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.s = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aus);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.f7075t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.u = (TextElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.auz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        this.v = (LongContentLabelComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.auy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.w = (LongContentLabelComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.au4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "findViewById(...)");
        this.x = (LongContentLabelComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ary);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, "findViewById(...)");
        this.y = (AnchorV3RecInShopBoxView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25, "findViewById(...)");
        this.z = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26, "findViewById(...)");
        this.A = (TextElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.atj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27, "findViewById(...)");
        this.C = (TagsScrollBoxComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.at5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28, "findViewById(...)");
        this.L = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.at8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29, "findViewById(...)");
        this.M = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.at9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30, "findViewById(...)");
        this.N = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.at7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31, "findViewById(...)");
        this.f7073O = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.au5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32, "findViewById(...)");
        this.P = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.au6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33, "findViewById(...)");
        this.Q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.arn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34, "findViewById(...)");
        this.R = (RoundedFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.au1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35, "findViewById(...)");
        this.B = (LongContentLabelComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36, "findViewById(...)");
        this.D = (LongContentLabelComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById37 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById37, "findViewById(...)");
        this.E = (TextElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById37;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById38 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aup);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById38, "findViewById(...)");
        this.F = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById38;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById39 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.auo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById39, "findViewById(...)");
        this.G = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById39;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById40 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aun);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById40, "findViewById(...)");
        this.H = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById40;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById41 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aur);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById41, "findViewById(...)");
        this.I = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById41;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById42 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById42, "findViewById(...)");
        this.S = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById42;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById43 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.atg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById43, "findViewById(...)");
        this.U = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById43;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById44 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ate);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById44, "findViewById(...)");
        this.V = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById44;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById45 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ath);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById45, "findViewById(...)");
        this.W = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById45;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById46 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.au7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById46, "findViewById(...)");
        this.H0 = (TagsScrollBoxComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById46;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById47 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.au__res_0x7f0a09e7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById47, "findViewById(...)");
        this.L0 = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById47;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById48 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.au2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById48, "findViewById(...)");
        this.P0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById48;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById49 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.au0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById49, "findViewById(...)");
        this.V0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById49;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById50 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.at4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById50, "findViewById(...)");
        this.b1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById50;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f7072J.LIZJ(i, i2);
    }
}
