package com.bytedance.ies.ugc.aweme.hangout.feed.panel.ui;

import X.C0XNL;
import X.C1317804yz;
import X.C1317904z0;
import X.C1327810kY4;
import X.C1AIX;
import X.C1AIY;
import X.C1ANA;
import X.C2181371AIq;
import X.C2181391AIs;
import X.C2181401AIt;
import X.InterpolatorC699100RNp;
import Y.ACListenerS40S0100000_2;
import android.R;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.category.view.RoundStateButton;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutLongPressPanelAB;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutLongPressPanelConfig;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutLongPressPanelTexts;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.FeedDislikeParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.feed.panel.ui.ActionPanel;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.FeedActionViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class ActionPanel extends FrameLayout {
    public static final int E = UnitUtils.dp2px(16);
    public static final int F = UnitUtils.dp2px(268);
    public static final int G = UnitUtils.dp2px(6);
    public static final int H = UnitUtils.dp2px(15);
    public static final int I = UnitUtils.dp2px(26);

    /* renamed from: J, reason: collision with root package name */
    public static final int f7685J = UnitUtils.dp2px(20);
    public static final int K = UnitUtils.dp2px(233);
    public static final float L = ViewUtilsKt.LIZ(12.0f);
    public float A;
    public boolean B;
    public boolean C;
    public int D;
    public boolean a;
    public final FeedScene b;
    public final C1327810kY4 c;
    public final boolean d;
    public int e;
    public int f;
    public View g;
    public View h;
    public ActionAnchor i;
    public ActionAnchor j;
    public View k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f7686m;
    public DuxTextView n;
    public RecyclerView o;
    public final List<C2181391AIs> p;
    public final List<C2181391AIs> q;
    public final Lazy r;
    public Aweme s;

    /* renamed from: t, reason: collision with root package name */
    public final Rect f7687t;
    public final Point u;
    public Function0<Unit> v;
    public final int w;
    public C2181401AIt x;
    public final Lazy y;
    public float z;

    private final int getActionHeight() {
        return this.e + I;
    }

    private final InterpolatorC699100RNp getInterpolator() {
        return (InterpolatorC699100RNp) this.y.getValue();
    }

    public final FeedActionViewModel getActionVM() {
        return (FeedActionViewModel) this.r.getValue();
    }

    public final void LIZ() {
        if (getParent() != null) {
            this.v.invoke();
            LIZJ(new ALambdaS877S0100000_46(this, 54), false);
        }
    }

    public final View getPreContentView() {
        View view;
        Object parent = getParent();
        if (!(parent instanceof ViewGroup) || (view = (View) parent) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
    }

    public final void setFocus(boolean z) {
        if (this.a ^ z) {
            setFocusable(z);
            setFocusableInTouchMode(z);
            if (z) {
                requestFocus();
            } else {
                clearFocus();
            }
            this.a = z;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.f.pa.ui.ActionPanel", "com_bytedance_ies_ugc_aweme_hangout_feed_panel_ui_ActionPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(final Function0 function0, boolean z) {
        float f;
        float f2;
        float f3;
        if (z) {
            if (this.B) {
                return;
            }
        } else if (this.C) {
            return;
        }
        this.B = z;
        this.C = !z;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, 1.0f - f);
        alphaAnimation.setDuration(200L);
        if (z) {
            f2 = 0.7f;
            f3 = 1.0f;
        } else {
            f2 = 1.0f;
            f3 = 0.7f;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(f2, f3, f2, f3, 1, this.z, 1, this.A);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(200L);
        animationSet.setInterpolator(getInterpolator());
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.1AND
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                ActionPanel actionPanel = this.a;
                actionPanel.B = false;
                actionPanel.C = false;
                function0.invoke();
            }
        });
        View view = this.g;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            view = null;
        }
        view.startAnimation(alphaAnimation);
        View view3 = this.h;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionRoot");
        } else {
            view2 = view3;
        }
        view2.startAnimation(animationSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionPanel(C1AIX feedContext, int i) throws Throwable {
        int i2;
        String btnUncomfortable;
        String btnSex;
        String btnSimilar;
        String btnAdvertising;
        String btnAuthor;
        String btnItem;
        super(feedContext.getFragment().requireContext());
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.b = feedContext.getScene();
        this.c = feedContext.LIZ();
        Lazy lazy = HangoutLongPressPanelAB.LIZJ;
        boolean zBooleanValue = ((Boolean) lazy.getValue()).booleanValue();
        this.d = zBooleanValue;
        this.e = K;
        if (zBooleanValue) {
            i2 = i - (E * 2);
        } else {
            i2 = F;
        }
        this.f = i2;
        HangoutLongPressPanelTexts texts = ((HangoutLongPressPanelConfig) HangoutLongPressPanelAB.LIZIZ.getValue()).getTexts();
        final ArrayList arrayList = new ArrayList();
        arrayList.add(new C2181391AIs(FeedDislikeParam.DislikeType.DISLIKE_ITEM, (texts == null || (btnItem = texts.getBtnItem()) == null) ? C1ANA.LIZIZ : btnItem));
        arrayList.add(new C2181391AIs(FeedDislikeParam.DislikeType.DISLIKE_AUTHOR, (texts == null || (btnAuthor = texts.getBtnAuthor()) == null) ? C1ANA.LIZJ : btnAuthor));
        this.p = arrayList;
        C2181391AIs[] c2181391AIsArr = new C2181391AIs[4];
        c2181391AIsArr[0] = new C2181391AIs(FeedDislikeParam.FeedbackType.AD, (texts == null || (btnAdvertising = texts.getBtnAdvertising()) == null) ? C1ANA.LJ : btnAdvertising);
        c2181391AIsArr[1] = new C2181391AIs(FeedDislikeParam.FeedbackType.SIMILAR, (texts == null || (btnSimilar = texts.getBtnSimilar()) == null) ? C1ANA.LJFF : btnSimilar);
        c2181391AIsArr[2] = new C2181391AIs(FeedDislikeParam.FeedbackType.SEX, (texts == null || (btnSex = texts.getBtnSex()) == null) ? C1ANA.LJI : btnSex);
        c2181391AIsArr[3] = new C2181391AIs(FeedDislikeParam.FeedbackType.UNCOMFORTABLE, (texts == null || (btnUncomfortable = texts.getBtnUncomfortable()) == null) ? C1ANA.LJII : btnUncomfortable);
        final List<C2181391AIs> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c2181391AIsArr);
        this.q = listMutableListOf;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46((C1AIY) feedContext, 53));
        this.f7687t = new Rect();
        this.u = new Point();
        this.v = AFLambdaS344S0000000_46.get$arr$(18);
        this.w = f7685J;
        this.x = new C2181401AIt("");
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(17));
        this.D = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d150c, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.mask_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.uo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id._0vh_res_0x7f0aaed8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (ActionAnchor) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.b3__res_0x7f0a11b2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.j = (ActionAnchor) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.content_root);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id._0og_res_0x7f0aadac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.l = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.wm9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.f7686m = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id._0om_res_0x7f0aadb2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.n = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.wnp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.o = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        DuxTextView duxTextView = this.l;
        RecyclerView recyclerView = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleDislike");
            duxTextView = null;
        }
        duxTextView.getPaint().setFakeBoldText(true);
        DuxTextView duxTextView2 = this.n;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleFeedback");
            duxTextView2 = null;
        }
        duxTextView2.getPaint().setFakeBoldText(true);
        View view = this.k;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRoot");
            view = null;
        }
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(view);
        c1317904z0LIZ.LIZ(com.ss.android.ugc.aweme.R.color.BGPrimary);
        c1317904z0LIZ.LIZJ.setCornerRadius(L);
        c1317904z0LIZ.LIZJ();
        View view2 = this.g;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 1111));
        if (((Boolean) lazy.getValue()).booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.iv_close);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10);
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, new ACListenerS40S0100000_2(this, 1112));
        }
        setOnKeyListener(new View.OnKeyListener() { // from class: X.1ANE
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view3, int i3, KeyEvent keyEvent) {
                if (i3 != 4 || keyEvent == null || keyEvent.getAction() != 1) {
                    return false;
                }
                this.a.LIZ();
                return true;
            }
        });
        View view3 = this.k;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRoot");
            view3 = null;
        }
        TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.1ANB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ActionPanel actionPanel = this.a;
                View view4 = actionPanel.k;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentRoot");
                    view4 = null;
                }
                actionPanel.e = view4.getHeight();
            }
        });
        if (zBooleanValue) {
            View view4 = this.h;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionRoot");
                view4 = null;
            }
            ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
            if (layoutParams != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.width = this.f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams2);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
        }
        RecyclerView recyclerView2 = this.f7686m;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvDislike");
            recyclerView2 = null;
        }
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView2.setLayoutManager(new WrapGridLayoutManager(context) { // from class: X.1ANF
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, 2);
                Intrinsics.checkNotNullParameter(context, "context");
            }
        });
        RecyclerView recyclerView3 = this.f7686m;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvDislike");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(new RecyclerView.Adapter<C2181371AIq>(this, arrayList) { // from class: X.1AIr
            public final List<C2181391AIs> a;
            public final /* synthetic */ ActionPanel b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(arrayList, "items");
                this.b = this;
                this.a = arrayList;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                ActionPanel actionPanel = this.b;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d150a, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C2181371AIq(actionPanel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
                CharSequence charSequenceRelease;
                C2181371AIq holder = (C2181371AIq) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C2181391AIs item = this.a.get(i3);
                holder.getClass();
                Intrinsics.checkNotNullParameter(item, "item");
                holder.b = item;
                RoundStateButton roundStateButton = holder.a;
                if (item.LIZIZ.length() > 6) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) item.LIZIZ.subSequence(0, 6));
                    sb.append((char) 8230);
                    charSequenceRelease = StringBuilderCache.release(sb);
                } else {
                    charSequenceRelease = item.LIZIZ;
                }
                roundStateButton.setText(charSequenceRelease);
                holder.a.setContentDescription(holder.c.getContext().getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11385b, item.LIZIZ));
            }
        });
        RecyclerView recyclerView4 = this.o;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFeedback");
            recyclerView4 = null;
        }
        final Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        recyclerView4.setLayoutManager(new WrapGridLayoutManager(context2) { // from class: X.1ANF
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context2, 2);
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        RecyclerView recyclerView5 = this.o;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFeedback");
        } else {
            recyclerView = recyclerView5;
        }
        recyclerView.setAdapter(new RecyclerView.Adapter<C2181371AIq>(this, listMutableListOf) { // from class: X.1AIr
            public final List<C2181391AIs> a;
            public final /* synthetic */ ActionPanel b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(listMutableListOf, "items");
                this.b = this;
                this.a = listMutableListOf;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                ActionPanel actionPanel = this.b;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d150a, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C2181371AIq(actionPanel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
                CharSequence charSequenceRelease;
                C2181371AIq holder = (C2181371AIq) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C2181391AIs item = this.a.get(i3);
                holder.getClass();
                Intrinsics.checkNotNullParameter(item, "item");
                holder.b = item;
                RoundStateButton roundStateButton = holder.a;
                if (item.LIZIZ.length() > 6) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) item.LIZIZ.subSequence(0, 6));
                    sb.append((char) 8230);
                    charSequenceRelease = StringBuilderCache.release(sb);
                } else {
                    charSequenceRelease = item.LIZIZ;
                }
                roundStateButton.setText(charSequenceRelease);
                holder.a.setContentDescription(holder.c.getContext().getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11385b, item.LIZIZ));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C2181431AIw r13, X.C2181401AIt r14) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.feed.panel.ui.ActionPanel.LIZIZ(X.1AIw, X.1AIt):void");
    }
}
