package com.bytedance.android.shopping.new_cart.slice.widgets;

import X.C0XNL;
import X.C357620DtN;
import X.C358900DvR;
import X.C360400Dxr;
import X.C360930Dyi;
import X.C361160Dz5;
import android.content.Context;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.new_cart.slice.widgets.CounterView;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes53.dex */
public final class CounterView extends SlcRoundFrameLayout implements View.OnClickListener {
    public final C357620DtN c;
    public final Lazy d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public String i;
    public String j;
    public String k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final View f7198m;
    public final TextView n;
    public final View o;
    public final ImageView p;
    public final ImageView q;
    public final EditText r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7199t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

    public final C357620DtN getActions() {
        return this.c;
    }

    public final String getMaxLimitToast() {
        return this.j;
    }

    public final int getMaxQuantity() {
        return this.h;
    }

    public final String getMinLimitToast() {
        return this.i;
    }

    public final int getMinQuantity() {
        return this.g;
    }

    public final String getProductId() {
        return this.k;
    }

    public final int getQuantity() {
        return this.f;
    }

    private final List<Integer> getBtnDecreaseHitSlop() {
        return (List) this.v.getValue();
    }

    private final List<Integer> getBtnIncreaseHitSlop() {
        return (List) this.w.getValue();
    }

    private final List<Integer> getNormalHitSlop() {
        return (List) this.u.getValue();
    }

    private final float getShrinkScale() {
        return ((Number) this.x.getValue()).floatValue();
    }

    public final CartViewModel getCartVM() {
        return (CartViewModel) this.d.getValue();
    }

    public final void setActive(boolean z) {
        this.e = z;
    }

    public final void setMaxQuantity(int i) {
        this.h = i;
    }

    public final void setMinQuantity(int i) {
        this.g = i;
    }

    public final void setQuantity(int i) {
        this.f = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void setMaxLimitToast(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.j = str;
    }

    public final void setMinLimitToast(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.i = str;
    }

    public final void setProductId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.k = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, CounterView.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.sl.wid.CounterView", "com_bytedance_android_shopping_new_cart_slice_widgets_CounterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(int i) {
        this.r.setText(String.valueOf(i));
        this.r.setSelection(String.valueOf(i).length());
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        EditText editText = this.r;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("商品个数,");
        sb.append(i);
        C360400Dxr.LJII(editText, "input", StringBuilderCache.release(sb), false);
        TextView textView = this.n;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('x');
        sb2.append(i);
        textView.setText(StringBuilderCache.release(sb2));
        TextView textView2 = this.n;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("数量");
        sb3.append(i);
        C360400Dxr.LJII(textView2, "input", StringBuilderCache.release(sb3), false);
    }

    public final void LIZLLL(SlcDisplayMetrics displayMetrics) {
        Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
        ImageView imageView = this.p;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.height = SlcDimensExtensionsKt.slcDp((Number) 24, displayMetrics);
        layoutParams.width = SlcDimensExtensionsKt.slcDp((Number) 24, displayMetrics);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        ImageView imageView2 = this.q;
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        layoutParams2.height = SlcDimensExtensionsKt.slcDp((Number) 24, displayMetrics);
        layoutParams2.width = SlcDimensExtensionsKt.slcDp((Number) 24, displayMetrics);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams2);
        EditText editText = this.r;
        ViewGroup.LayoutParams layoutParams3 = editText.getLayoutParams();
        layoutParams3.height = SlcDimensExtensionsKt.slcDp((Number) 24, displayMetrics);
        layoutParams3.width = SlcDimensExtensionsKt.slcDp((Number) 40, displayMetrics);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(editText, layoutParams3);
        this.r.setTextSize(0, SlcDimensExtensionsKt.slcSpFloat((Number) 14, displayMetrics) * getShrinkScale());
        TextView textView = this.n;
        ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
        layoutParams4.height = SlcDimensExtensionsKt.slcDp((Number) 24, displayMetrics);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams4);
        this.n.setPadding(SlcDimensExtensionsKt.slcDp((Number) 5, displayMetrics), 0, SlcDimensExtensionsKt.slcDp((Number) 5, displayMetrics), 0);
        this.n.setTextSize(0, SlcDimensExtensionsKt.slcSpFloat((Number) 14, displayMetrics) * getShrinkScale());
    }

    public final void LJ(int i) {
        if (i < this.g) {
            CartViewModel cartVM = getCartVM();
            if (cartVM != null) {
                cartVM.Zk1("cart_list_toast_show", null, MapsKt__MapsKt.mapOf(TuplesKt.to("toast_word", this.i), TuplesKt.to("product_id", this.k)));
            }
            ECToast eCToast = ECToast.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ECToast.showToast$default(eCToast, context, this.i, 0, null, 8, null);
            LJFF(this.g);
            i = this.g;
        } else if (i > this.h) {
            CartViewModel cartVM2 = getCartVM();
            if (cartVM2 != null) {
                cartVM2.Zk1("cart_list_toast_show", null, MapsKt__MapsKt.mapOf(TuplesKt.to("toast_word", this.j), TuplesKt.to("product_id", this.k)));
            }
            ECToast eCToast2 = ECToast.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ECToast.showToast$default(eCToast2, context2, this.j, 0, null, 8, null);
            LJFF(this.h);
            i = this.h;
        }
        if (i == this.f) {
            return;
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("quantity", Integer.valueOf(i)));
        ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(this);
        if (slcViewManager != null) {
            slcViewManager.getTemplateContext().dispatchAction(new SlcCommonAction("cartChangeQuantity", mapMapOf), this, slcViewManager.getDataCtx(), null);
        }
    }

    public final void LIZJ(C361160Dz5 viewManager) {
        boolean z;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        Integer num9;
        Integer num10;
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        View view = this.f7198m;
        List<Integer> normalHitSlop = getNormalHitSlop();
        if (normalHitSlop.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            num = normalHitSlop.get(0);
        } else {
            num = 12;
        }
        int iSlcDp = SlcDimensExtensionsKt.slcDp(num, viewManager.getTemplateContext().getTemplateDisplayMetrics());
        List<Integer> normalHitSlop2 = getNormalHitSlop();
        if (1 < normalHitSlop2.size()) {
            num2 = normalHitSlop2.get(1);
        } else {
            num2 = 12;
        }
        int iSlcDp2 = SlcDimensExtensionsKt.slcDp(num2, viewManager.getTemplateContext().getTemplateDisplayMetrics());
        List<Integer> normalHitSlop3 = getNormalHitSlop();
        if (2 < normalHitSlop3.size()) {
            num3 = normalHitSlop3.get(2);
        } else {
            num3 = 12;
        }
        int iSlcDp3 = SlcDimensExtensionsKt.slcDp(num3, viewManager.getTemplateContext().getTemplateDisplayMetrics());
        List<Integer> normalHitSlop4 = getNormalHitSlop();
        if (3 < normalHitSlop4.size()) {
            num4 = normalHitSlop4.get(3);
        } else {
            num4 = 12;
        }
        viewManager.slcHandleHitSlopDelegate(view, iSlcDp, iSlcDp2, iSlcDp3, SlcDimensExtensionsKt.slcDp(num4, viewManager.getTemplateContext().getTemplateDisplayMetrics()));
        ImageView imageView = this.p;
        List<Integer> btnDecreaseHitSlop = getBtnDecreaseHitSlop();
        if (btnDecreaseHitSlop.size() > 0) {
            num5 = btnDecreaseHitSlop.get(0);
        } else {
            num5 = 12;
        }
        int iSlcDp4 = SlcDimensExtensionsKt.slcDp(num5, viewManager.getTemplateContext().getTemplateDisplayMetrics());
        List<Integer> btnDecreaseHitSlop2 = getBtnDecreaseHitSlop();
        if (1 < btnDecreaseHitSlop2.size()) {
            num6 = btnDecreaseHitSlop2.get(1);
        } else {
            num6 = 12;
        }
        int iSlcDp5 = SlcDimensExtensionsKt.slcDp(num6, viewManager.getTemplateContext().getTemplateDisplayMetrics());
        List<Integer> btnDecreaseHitSlop3 = getBtnDecreaseHitSlop();
        if (3 < btnDecreaseHitSlop3.size()) {
            num7 = btnDecreaseHitSlop3.get(3);
        } else {
            num7 = 12;
        }
        viewManager.slcHandleHitSlopDelegate(imageView, iSlcDp4, iSlcDp5, 0, SlcDimensExtensionsKt.slcDp(num7, viewManager.getTemplateContext().getTemplateDisplayMetrics()));
        ImageView imageView2 = this.q;
        List<Integer> btnIncreaseHitSlop = getBtnIncreaseHitSlop();
        if (1 < btnIncreaseHitSlop.size()) {
            num8 = btnIncreaseHitSlop.get(1);
        } else {
            num8 = 12;
        }
        int iSlcDp6 = SlcDimensExtensionsKt.slcDp(num8, viewManager.getTemplateContext().getTemplateDisplayMetrics());
        List<Integer> btnIncreaseHitSlop2 = getBtnIncreaseHitSlop();
        if (2 < btnIncreaseHitSlop2.size()) {
            num9 = btnIncreaseHitSlop2.get(2);
        } else {
            num9 = 12;
        }
        int iSlcDp7 = SlcDimensExtensionsKt.slcDp(num9, viewManager.getTemplateContext().getTemplateDisplayMetrics());
        List<Integer> btnIncreaseHitSlop3 = getBtnIncreaseHitSlop();
        if (3 < btnIncreaseHitSlop3.size()) {
            num10 = btnIncreaseHitSlop3.get(3);
        } else {
            num10 = 12;
        }
        viewManager.slcHandleHitSlopDelegate(imageView2, 0, iSlcDp6, iSlcDp7, SlcDimensExtensionsKt.slcDp(num10, viewManager.getTemplateContext().getTemplateDisplayMetrics()));
    }

    public static void LIZIZ(CounterView counterView, View v) {
        counterView.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - counterView.s;
        counterView.s = jUptimeMillis;
        if (j > 0) {
            int id = v.getId();
            if (id == R.id.cg4) {
                counterView.r.clearFocus();
                C358900DvR.LIZJ(counterView.r);
                counterView.LJ(counterView.f - 1);
                CartViewModel cartVM = counterView.getCartVM();
                if (cartVM != null) {
                    cartVM.Zk1("click_edit_product_num", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "sub")));
                }
            } else if (id == R.id.cjc) {
                counterView.r.clearFocus();
                C358900DvR.LIZJ(counterView.r);
                counterView.LJ(counterView.f + 1);
                CartViewModel cartVM2 = counterView.getCartVM();
                if (cartVM2 != null) {
                    cartVM2.Zk1("click_edit_product_num", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "add")));
                }
            } else if (id == R.id._22p_res_0x7f0abc91 && counterView.l == 0) {
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("counter_active", Boolean.TRUE));
                ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(counterView);
                if (slcViewManager != null) {
                    slcViewManager.getTemplateContext().dispatchAction(new SlcCommonAction("cartCounterActive", mapMapOf), counterView, slcViewManager.getDataCtx(), null);
                }
                CartViewModel cartVM3 = counterView.getCartVM();
                if (cartVM3 != null) {
                    cartVM3.Zk1("cart_list_tab_click", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_name", "stepper")));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + counterView.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.sl.wid.CounterView", "com_bytedance_android_shopping_new_cart_slice_widgets_CounterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CounterView(Context context, C357620DtN c357620DtN, C360930Dyi c360930Dyi) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = c357620DtN;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(c360930Dyi, 729));
        this.i = "";
        this.j = "";
        this.k = "";
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(445));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(443));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(444));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(446));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d0c68, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ph1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cg4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.p = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hx8);
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0Dz8
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                CartViewModel cartVM = this.a.getCartVM();
                if (cartVM != null) {
                    cartVM.Zk1("click_edit_product_num", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "input")));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
        this.r = editText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cjc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.q = imageView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d0c69, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._22p_res_0x7f0abc91);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f7198m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "null cannot be cast to non-null type android.widget.TextView");
        this.n = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, this);
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0Dz7
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView v, int i, KeyEvent keyEvent) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (i == 6) {
                    v.clearFocus();
                    C358900DvR.LIZJ(v);
                    Integer numLIZ = C358900DvR.LIZ(v.getText().toString());
                    if (numLIZ != null) {
                        this.a.LJ(numLIZ.intValue());
                        return true;
                    }
                    return true;
                }
                return false;
            }
        });
        editText.addTextChangedListener(new TextWatcher() { // from class: X.0Dz6
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Integer intOrNull;
                if (this.a.r.hasFocus() && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(String.valueOf(editable))) != null) {
                    CounterView counterView = this.a;
                    int iIntValue = intOrNull.intValue();
                    if (iIntValue < counterView.getMinQuantity()) {
                        CartViewModel cartVM = counterView.getCartVM();
                        if (cartVM != null) {
                            cartVM.Zk1("cart_list_toast_show", null, MapsKt__MapsKt.mapOf(TuplesKt.to("toast_word", counterView.getMinLimitToast()), TuplesKt.to("product_id", counterView.getProductId())));
                        }
                        ECToast eCToast = ECToast.INSTANCE;
                        Context context2 = counterView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        ECToast.showToast$default(eCToast, context2, counterView.getMinLimitToast(), 0, null, 8, null);
                        counterView.LJFF(counterView.getMinQuantity());
                        return;
                    }
                    if (iIntValue <= counterView.getMaxQuantity()) {
                        return;
                    }
                    CartViewModel cartVM2 = counterView.getCartVM();
                    if (cartVM2 != null) {
                        cartVM2.Zk1("cart_list_toast_show", null, MapsKt__MapsKt.mapOf(TuplesKt.to("toast_word", counterView.getMaxLimitToast()), TuplesKt.to("product_id", counterView.getProductId())));
                    }
                    ECToast eCToast2 = ECToast.INSTANCE;
                    Context context3 = counterView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    ECToast.showToast$default(eCToast2, context3, counterView.getMaxLimitToast(), 0, null, 8, null);
                    counterView.LJFF(counterView.getMaxQuantity());
                }
            }
        });
    }
}
