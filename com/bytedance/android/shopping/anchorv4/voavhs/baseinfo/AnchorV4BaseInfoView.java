package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import X.C0CWW;
import X.C0XNL;
import X.C323760Cfr;
import X.C323770Cfs;
import X.C323820Cfx;
import X.C357840Dtj;
import X.InterfaceC318230CSs;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.opt.ab.ShoppingDetailPageOptimizeAB;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.commerce.base.drawable.model.Size;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4BaseInfoView extends LinearLayout implements SecKillCountDownTimer.CountDownTimerListener {
    public Map<Integer, View> a;
    public boolean b;
    public View c;
    public C0CWW d;
    public final List<LongContentLabelComponentView> e;
    public final List<LongContentLabelComponentView> f;
    public C323760Cfr g;
    public TagsScrollBoxComponentView h;
    public PriceAndSalesLayout i;

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onFinish() {
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    public final TagsScrollBoxComponentView getLikeView() {
        return this.h;
    }

    public final PriceAndSalesLayout getPriceAndSalesLayout() {
        return this.i;
    }

    public final C323760Cfr getSkuView() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (BusinessSample.getIESEC_NEW_GOODS_DETAIL_VIEW_CACHE()) {
            C323820Cfx.LIZIZ(this, C323820Cfx.LIZ(this));
        }
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        TextWithOneIconElementView textWithOneIconElementView;
        TextElementView textElementView;
        UICountDown.Companion companion = UICountDown.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UICountDown countDown = companion.getCountDown(context, j, false);
        View view = this.c;
        if ((view instanceof TextWithOneIconElementView) && (textWithOneIconElementView = (TextWithOneIconElementView) view) != null && (textElementView = textWithOneIconElementView.getTextElementView()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(countDown.getMinuteString());
            sb.append(':');
            sb.append(countDown.getSecondString());
            textElementView.setText(StringBuilderCache.release(sb));
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.bas45.AnchorV4BaseInfoView", "com_bytedance_android_shopping_anchorv4_voavhs_baseinfo_AnchorV4BaseInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AnchorV4BaseInfoView(Context context) {
        super(context, null, 0);
        this.a = new LinkedHashMap();
        if (context != null) {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d33fa, this, true);
        }
        setOrientation(1);
        ((LinearLayout) LIZ(R.id.bp__res_0x7f0a0f72)).setShowDividers(2);
        ((LinearLayout) LIZ(R.id.bp__res_0x7f0a0f72)).setDividerDrawable(DrawableDslKt.shapeDrawable((AnonymousClass2) new Function1<IGradientDrawable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoView.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IGradientDrawable iGradientDrawable) {
                IGradientDrawable shapeDrawable = iGradientDrawable;
                Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
                shapeDrawable.size((AnonymousClass1) new Function1<Size, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoView.2.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                        Size size2 = size;
                        Intrinsics.checkNotNullParameter(size2, "$this$size");
                        size2.setHeight(C357840Dtj.LIZIZ(10));
                        return Unit.INSTANCE;
                    }
                });
                shapeDrawable.setSolidColor(0);
                return Unit.INSTANCE;
            }
        }));
        ((ViewGroup) LIZ(R.id.bp__res_0x7f0a0f72)).setOnHierarchyChangeListener(new BaseInfoLayoutOnHierarchyChangeListener());
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    public static final class BaseInfoLayoutOnHierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {
        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            if ((view2 instanceof LongContentLabelComponentView) && (view instanceof ViewGroup)) {
                C323770Cfs.LIZ((LongContentLabelComponentView) view2, (ViewGroup) view);
                return;
            }
            if (!(view2 instanceof C323760Cfr) || !(view instanceof ViewGroup) || ShoppingDetailPageOptimizeAB.getENABLE_DETAIL_OPTIMIZE() != 1) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ExtensionsKt.LIZJ((ViewGroup) view2, arrayList, new AnchorV4BaseInfoView$BaseInfoLayoutOnHierarchyChangeListener$onChildViewRemoved$$inlined$cacheSimpleDraweeView$1());
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof MediaBoxElementView) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((InterfaceC318230CSs) it2.next()).LIZ();
            }
        }
    }
}
