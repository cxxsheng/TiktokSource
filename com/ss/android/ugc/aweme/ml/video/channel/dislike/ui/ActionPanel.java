package com.ss.android.ugc.aweme.ml.video.channel.dislike.ui;

import X.C0XNL;
import X.C0YXC;
import X.C0YXE;
import X.C1686390tsQ;
import X.C1AU7;
import X.C1AU8;
import X.C1AU9;
import X.C1AUA;
import X.C1AUB;
import X.C1BG0;
import X.C1DEE;
import X.C2203401B5j;
import X.C2252511CzG;
import X.InterpolatorC699100RNp;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.ActionPanel;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.vm.MLChannelDislikeVM;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class ActionPanel extends FrameLayout implements C1DEE {
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f11337J;
    public static final int K;
    public static final int L;
    public ActionPanel$show$1 A;
    public final Lazy B;
    public Function0<Unit> C;
    public float D;
    public float E;
    public boolean F;
    public boolean G;
    public final C1AUA a;
    public final boolean b;
    public Aweme c;
    public Integer d;
    public boolean e;
    public int f;
    public View g;
    public View h;
    public ActionAnchor i;
    public ActionAnchor j;
    public View k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f11338m;
    public DuxTextView n;
    public ImageView o;
    public RecyclerView p;
    public RoundedLinearLayout q;
    public final List<C1AU8> r;
    public final List<C1AU8> s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11339t;
    public final Lazy u;
    public final Rect v;
    public final Point w;
    public final Lazy x;
    public C1AU9 y;
    public View z;

    @Override // X.C1DEE
    public final Object za() {
        return this;
    }

    public final C1AUA getFeedContext() {
        return this.a;
    }

    public final boolean getUseFormatFeedBack() {
        return this.b;
    }

    public final class ActionItemsAdapter extends RecyclerView.Adapter<C1AU7> {
        public final List<C1AU8> a;
        public final Lazy b;
        public final /* synthetic */ ActionPanel c;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.a.size();
        }

        public ActionItemsAdapter(ActionPanel actionPanel, List<C1AU8> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.c = actionPanel;
            this.a = items;
            this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(762));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            C1AU7 holder = (C1AU7) viewHolder;
            Intrinsics.checkNotNullParameter(holder, "holder");
            C1AU8 item = this.a.get(i);
            holder.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            holder.b = item;
            RoundStateButton roundStateButton = holder.a;
            if (roundStateButton != null) {
                roundStateButton.setText(item.LIZIZ);
            }
            RoundStateButton roundStateButton2 = holder.a;
            if (roundStateButton2 != null) {
                roundStateButton2.setContentDescription(holder.c.getContext().getString(R.string.__res_0x7f115da0, item.LIZIZ));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
            RoundStateButton roundStateButton;
            Intrinsics.checkNotNullParameter(parent, "parent");
            ActionPanel actionPanel = this.c;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d25cd, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            C1AU7 c1au7 = new C1AU7(actionPanel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            if (C1BG0.LIZ()) {
                View view = c1au7.itemView;
                if ((view instanceof RoundStateButton) && (roundStateButton = (RoundStateButton) view) != null) {
                    roundStateButton.setTextDpSize(14 * ((Number) this.b.getValue()).floatValue());
                }
            }
            return c1au7;
        }
    }

    private final int getActionHeight() {
        return this.f + f11337J;
    }

    private final int getAnchorMinX() {
        return ((Number) this.x.getValue()).intValue();
    }

    private final InterpolatorC699100RNp getInterpolator() {
        return (InterpolatorC699100RNp) this.B.getValue();
    }

    public final C0YXE getCardViewModel() {
        return (C0YXE) this.u.getValue();
    }

    public final MLChannelDislikeVM getDislikeVM() {
        return (MLChannelDislikeVM) this.f11339t.getValue();
    }

    @Override // X.C1DEE
    public final boolean isShowing() {
        if (getParent() != null) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        String aid;
        if (getParent() != null) {
            QArchLiveData<Pair<String, Boolean>> qArchLiveData = getCardViewModel().h;
            Aweme aweme = this.c;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            qArchLiveData.setValue(new Pair<>(aid, Boolean.FALSE));
            LIZLLL(new ALambdaS877S0100000_46(this, 896), false);
        }
    }

    @Override // X.C1DEE
    public Activity getOwnerActivity() {
        ContextWrapper contextWrapper;
        if (getContext() instanceof Activity) {
            Context context = getContext();
            if (!(context instanceof Activity)) {
                return null;
            }
            return (Activity) context;
        }
        Context context2 = getContext();
        while (context2 != null) {
            if (context2 instanceof Activity) {
                return (Activity) context2;
            }
            if ((context2 instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context2) != null) {
                context2 = contextWrapper.getBaseContext();
            } else {
                return null;
            }
        }
        return null;
    }

    static {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 268, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        H = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f = 20;
        I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        f11337J = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        K = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        L = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 204, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        UtilsKt.LIZ(12.0f);
    }

    public final void setOnDismissListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.C = listener;
    }

    public final void setFocus(boolean z) {
        if (this.e ^ z) {
            setFocusable(z);
            setFocusableInTouchMode(z);
            if (z) {
                requestFocus();
            } else {
                clearFocus();
            }
            this.e = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.dis1.ui.ActionPanel", "com_ss_android_ugc_aweme_ml_video_channel_dislike_ui_ActionPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(final Function0 function0, boolean z) {
        float f;
        float f2;
        float f3;
        if (z) {
            if (this.F) {
                return;
            }
        } else if (this.G) {
            return;
        }
        this.F = z;
        this.G = !z;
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
        ScaleAnimation scaleAnimation = new ScaleAnimation(f2, f3, f2, f3, 1, this.D, 1, this.E);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(200L);
        animationSet.setInterpolator(getInterpolator());
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.1AUF
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                ActionPanel actionPanel = this.a;
                actionPanel.F = false;
                actionPanel.G = false;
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

    public final void LIZIZ(Rect rect, Point point) {
        boolean z;
        int actionHeight;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iCoerceAtMost;
        ActionAnchor actionAnchor;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        if (Intrinsics.areEqual(this.v, rect) && Intrinsics.areEqual(this.w, point)) {
            return;
        }
        this.v.set(rect);
        this.w.set(point.x, point.y);
        boolean z2 = true;
        if (point.x <= rect.centerX()) {
            z = true;
        } else {
            z = false;
        }
        if (point.y > rect.centerY()) {
            z2 = false;
        }
        int iLJ = ExtKt.LJ(16);
        if (z2) {
            actionHeight = this.w.y - H;
        } else {
            actionHeight = (this.w.y - getActionHeight()) + H;
        }
        View view = this.h;
        ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionRoot");
            view = null;
        }
        View view2 = this.h;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionRoot");
            view2 = null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMargins(ExtKt.LJ(16), actionHeight, ExtKt.LJ(16), marginLayoutParams.bottomMargin);
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        float f = this.w.x - iLJ;
        int i = I;
        int i2 = (int) (f - (i / 2.0f));
        if (z) {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtLeast(i2, getAnchorMinX());
        } else {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2, ((this.v.right - ExtKt.LJ(32)) - i) - getAnchorMinX());
        }
        if (z2) {
            ActionAnchor actionAnchor2 = this.i;
            if (actionAnchor2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topAnchor");
                actionAnchor2 = null;
            }
            ViewExtensionsKt.LJIIIIZZ(actionAnchor2);
            ActionAnchor actionAnchor3 = this.j;
            if (actionAnchor3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomAnchor");
                actionAnchor3 = null;
            }
            ViewExtensionsKt.makeGone(actionAnchor3);
            actionAnchor = this.i;
            if (actionAnchor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topAnchor");
                actionAnchor = null;
            }
        } else {
            ActionAnchor actionAnchor4 = this.i;
            if (actionAnchor4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topAnchor");
                actionAnchor4 = null;
            }
            ViewExtensionsKt.makeGone(actionAnchor4);
            ActionAnchor actionAnchor5 = this.j;
            if (actionAnchor5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomAnchor");
                actionAnchor5 = null;
            }
            ViewExtensionsKt.LJIIIIZZ(actionAnchor5);
            actionAnchor = this.j;
            if (actionAnchor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomAnchor");
                actionAnchor = null;
            }
        }
        ViewGroup.LayoutParams layoutParams2 = actionAnchor.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams2.setMargins(iCoerceAtMost, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
            marginLayoutParams3 = marginLayoutParams2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(actionAnchor, marginLayoutParams3);
        int actionHeight2 = H;
        this.D = (iCoerceAtMost + actionHeight2) / (rect.right - ExtKt.LJ(32));
        if (!z2) {
            actionHeight2 = getActionHeight() - actionHeight2;
        }
        this.E = actionHeight2 / getActionHeight();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.ActionPanel$show$1] */
    public final void LIZJ(final C1AUB showInfo, final C1AU9 mobInfo, final int i) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroup;
        Activity activity;
        Window window;
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        Intrinsics.checkNotNullParameter(mobInfo, "mobInfo");
        if (getParent() != null) {
            return;
        }
        Context context = getContext();
        View view = null;
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            ViewExtensionsKt.LJII(this);
            viewGroup.addView(this);
            this.z = showInfo.LJFF;
            ?? r2 = new Runnable() { // from class: com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.ActionPanel$show$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Boolean value;
                    QArchLiveData<Boolean> qArchLiveData;
                    ViewExtensionsKt.LJIIIIZZ(this.a);
                    ActionPanel actionPanel = this.a;
                    C1AUB c1aub = showInfo;
                    Aweme aweme = c1aub.LIZ;
                    int i2 = c1aub.LJ;
                    String aid = null;
                    if (!Intrinsics.areEqual(actionPanel.c, aweme)) {
                        actionPanel.c = aweme;
                        actionPanel.d = Integer.valueOf(i2);
                        RecyclerView recyclerView = actionPanel.f11338m;
                        if (recyclerView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rvDislike");
                            recyclerView = null;
                        }
                        RecyclerView.Adapter adapter = recyclerView.getAdapter();
                        if (adapter != null) {
                            adapter.notifyItemChanged(0);
                        }
                    }
                    ActionPanel actionPanel2 = this.a;
                    C1AUB c1aub2 = showInfo;
                    actionPanel2.LIZIZ(c1aub2.LIZIZ, c1aub2.LIZLLL);
                    ActionPanel actionPanel3 = this.a;
                    actionPanel3.y = mobInfo;
                    actionPanel3.setFocus(true);
                    ActionPanel actionPanel4 = this.a;
                    actionPanel4.LIZLLL(new ALambdaS877S0100000_46(actionPanel4, 897), true);
                    showInfo.LJI.invoke();
                    Context context2 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C1AUB c1aub3 = showInfo;
                    int i3 = i;
                    Point point = c1aub3.LIZLLL;
                    Rect rect = c1aub3.LIZJ;
                    if (rect != null && rect.contains(point.x, point.y)) {
                        C1686390tsQ c1686390tsQLIZ = C0YXC.LIZ(context2);
                        if (c1686390tsQLIZ != null && (qArchLiveData = c1686390tsQLIZ.d) != null) {
                            value = qArchLiveData.getValue();
                        } else {
                            value = null;
                        }
                        C2203401B5j.LIZLLL(c1aub3.LIZ, i3, value);
                    } else {
                        C2203401B5j.LIZLLL(c1aub3.LIZ, i3, null);
                    }
                    QArchLiveData<Pair<String, Boolean>> qArchLiveData2 = this.a.getCardViewModel().h;
                    Aweme aweme2 = this.a.c;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    }
                    qArchLiveData2.setValue(new Pair<>(aid, Boolean.TRUE));
                }
            };
            this.A = r2;
            if (this.f == L) {
                View view2 = this.k;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentRoot");
                } else {
                    view = view2;
                }
                TimonTransmit.android_view_View_post(view, this.A);
            } else {
                r2.run();
            }
            C2252511CzG.LIZIZ.LIZIZ(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x044b A[PHI: r0
      0x044b: PHI (r0v171 int) = (r0v167 int), (r0v172 int) binds: [B:180:0x0471, B:172:0x0449] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0451 A[PHI: r2
      0x0451: PHI (r2v34 java.lang.String) = (r2v35 java.lang.String), (r2v36 java.lang.String) binds: [B:174:0x044f, B:172:0x0449] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0311  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ActionPanel(X.C1AUA r16, boolean r17, com.ss.android.ugc.aweme.feed.model.Aweme r18, java.lang.Integer r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.ActionPanel.<init>(X.1AUA, boolean, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Integer):void");
    }
}
