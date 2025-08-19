package com.bytedance.bdp.appbase.titlebar;

import X.C0J10;
import X.C0J15;
import X.C0J7S;
import X.C0J7T;
import X.C0JEX;
import X.C0XNL;
import X.C489350J0w;
import X.C489360J0x;
import X.C489370J0y;
import X.C489380J0z;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class BdpTitleBar extends RelativeLayout {
    public static final Companion Companion = new Companion();
    public final TextView A;
    public final Lazy B;
    public final FrameLayout C;
    public final C0JEX D;
    public String E;
    public final LinearLayout F;
    public final ImageView G;
    public final ImageView H;
    public final ArgbEvaluator H0;
    public final ImageView I;

    /* renamed from: J, reason: collision with root package name */
    public final ImageView f7430J;
    public boolean K;
    public boolean L;
    public final ValueAnimator L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f7431O;
    public boolean P;
    public Style P0;
    public boolean Q;
    public boolean R;
    public boolean S;
    public C0J15 T;
    public boolean U;
    public int V;
    public ItemVisibilityConfig V0;
    public int W;
    public boolean a;
    public boolean b;
    public boolean b1;
    public boolean c;
    public boolean d;
    public int e;
    public TitleBarConfig f;
    public DrawableStyle g;
    public TransparentMode g1;
    public final BdpTitleBar h;
    public final ViewGroup i;
    public final View j;
    public final FrameLayout k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7432m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public int p1;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7433t;
    public final Lazy u;
    public final Lazy v;
    public LeftViewState w;
    public boolean x;
    public boolean y;
    public final TextView z;

    public static final class ItemVisibilityConfig {
        public static final /* synthetic */ int LIZIZ = 0;
        public HashMap<ItemVisibilityKey, ItemVisibilityValue> LIZ;

        public enum ItemVisibilityKey {
            LEFTICON("leftIcon"),
            FEEDBACK("feedback");

            public static final C489360J0x Companion = new Object() { // from class: X.0J0x
            };
            public final String style;

            public final String getStyle() {
                return this.style;
            }

            ItemVisibilityKey(String str) {
                this.style = str;
            }
        }

        public enum ItemVisibilityValue {
            SHOW("show"),
            HIDE("hide");

            public static final C489370J0y Companion = new Object() { // from class: X.0J0y
            };
            public final String style;

            public final String getStyle() {
                return this.style;
            }

            ItemVisibilityValue(String str) {
                this.style = str;
            }
        }
    }

    public enum LeftViewState {
        NONE,
        BACK,
        COMPANY
    }

    public enum Style {
        DEFAULT("default"),
        CUSTOM("custom");

        public static final C489380J0z Companion = new Object() { // from class: X.0J0z
        };
        public final String style;

        public final String getStyle() {
            return this.style;
        }

        Style(String str) {
            this.style = str;
        }
    }

    public enum TransparentMode {
        ALWAYS("always"),
        AUTO("auto"),
        NONE("none");

        public static final C0J10 Companion = new Object() { // from class: X.0J10
        };
        public final String mode;

        public final String getMode() {
            return this.mode;
        }

        TransparentMode(String str) {
            this.mode = str;
        }
    }

    public final int getAutoTransparentModeOffset() {
        return this.p1;
    }

    public final LinearLayout getCapsuleContainer() {
        return this.F;
    }

    public final boolean getCapsuleContainerVisibility() {
        return this.N;
    }

    public final View getCloseIcon() {
        return this.f7430J;
    }

    public final TitleBarConfig getConfig() {
        return this.f;
    }

    public final boolean getDividerVisibility() {
        return this.R;
    }

    public final DrawableStyle getDrawableStyle() {
        return this.g;
    }

    public final boolean getFeedbackHasContact() {
        return this.x;
    }

    public final ImageView getFeedbackIcon() {
        return this.H;
    }

    public final boolean getFeedbackIconVisibility() {
        return this.P;
    }

    public final boolean getForceWhiteResStatusBar() {
        return this.S;
    }

    public final boolean getHideNavigationConfig() {
        return this.b1;
    }

    public final boolean getHideTitleFirst() {
        return this.b;
    }

    public final FrameLayout getLeftContainer() {
        return this.k;
    }

    public final boolean getLeftContainerVisibility() {
        return this.M;
    }

    public final LeftViewState getLeftViewState() {
        return this.w;
    }

    public final ImageView getMoreIcon() {
        return this.G;
    }

    public final boolean getMoreIconClickAble() {
        return this.K;
    }

    public final boolean getMoreIconVisibility() {
        return this.L;
    }

    public final ItemVisibilityConfig getNavigationBarItemVisibilityConfig() {
        return this.V0;
    }

    public final int getNewType() {
        return this.e;
    }

    public final boolean getRightViewCapsuleContainerVisibility() {
        return this.f7431O;
    }

    public final boolean getRightViewFeedbackVisibility() {
        return this.Q;
    }

    @Override // android.view.View
    public final BdpTitleBar getRootView() {
        return this.h;
    }

    public final View getStatusBarContainer() {
        return this.j;
    }

    public final Style getStyle() {
        return this.P0;
    }

    public final int getTitleBarBackGroundColor() {
        return this.W;
    }

    public final boolean getTitleHasBubble() {
        return this.y;
    }

    public final TransparentMode getTransparentMode() {
        return this.g1;
    }

    public final boolean isLightBackground() {
        return this.U;
    }

    public final C0J7S getFloatingCapsuleView() {
        return C0J7S.c.LIZ(this);
    }

    private final float getCapsuleButtonWidth() {
        return ((Number) this.q.getValue()).floatValue();
    }

    private final RoundedImageView getCompanyIcon() {
        return (RoundedImageView) this.u.getValue();
    }

    private final float getFeedbackButtonWidth() {
        return ((Number) this.r.getValue()).floatValue();
    }

    private final TextView getLiveCastStatus() {
        return (TextView) this.B.getValue();
    }

    public final void LJFF() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 269));
    }

    public final void LJI() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 270));
    }

    public final ImageView getBackIcon() {
        return (ImageView) this.f7433t.getValue();
    }

    public final float getCapsuleHeight() {
        return ((Number) this.s.getValue()).floatValue();
    }

    public final int getDp10() {
        return ((Number) this.p.getValue()).intValue();
    }

    public final int getDp4() {
        return ((Number) this.n.getValue()).intValue();
    }

    public final int getDp6() {
        return ((Number) this.f7432m.getValue()).intValue();
    }

    public final int getDp8() {
        return ((Number) this.o.getValue()).intValue();
    }

    public final ImageView getDragIcon() {
        return (ImageView) this.v.getValue();
    }

    public final int getTitlebarHeight() {
        return ((Number) this.l.getValue()).intValue();
    }

    private final Drawable getLoadingImageDrawable() {
        int i;
        if (this.U) {
            i = R.drawable.__res_0x7f084709;
        } else {
            i = R.drawable.__res_0x7f08470a;
        }
        Drawable drawable = ResUtils.getDrawable(i);
        Intrinsics.checkNotNull(drawable);
        return drawable;
    }

    public final void LIZJ() {
        if (this.c && this.i.indexOfChild(this.H) == -1) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0J7R
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0J7S c0j7sLIZ = C0J7S.c.LIZ(this.a);
                    BdpTitleBar bdpTitleBar = this.a;
                    ImageView view = bdpTitleBar.getFeedbackIcon();
                    Intrinsics.checkNotNullParameter(view, "view");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c0j7sLIZ.a, view);
                    LinearLayout view2 = bdpTitleBar.getCapsuleContainer();
                    Intrinsics.checkNotNullParameter(view2, "view");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c0j7sLIZ.a, view2);
                    try {
                        BdpTitleBar bdpTitleBar2 = this.a;
                        bdpTitleBar2.i.addView(bdpTitleBar2.getFeedbackIcon());
                        BdpTitleBar bdpTitleBar3 = this.a;
                        bdpTitleBar3.i.addView(bdpTitleBar3.getCapsuleContainer());
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bd.app.tit.BdpTitleBar$restoreCapsuleView$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        BdpLogger.e("BdpTitleBar", "restoreCapsuleView, error", th);
                        BdpAppMonitor.reportError(null, "restoreCapsuleView", Log.getStackTraceString(th), null);
                    }
                }
            });
        }
    }

    public final void LIZLLL() {
        boolean z;
        Function1<Boolean, Unit> function1 = this.f.LJI;
        if (this.S) {
            z = false;
        } else {
            z = this.U;
        }
        function1.invoke(Boolean.valueOf(z));
    }

    public static final class TitleBarConfig {
        public static final TitleBarConfig LJIIJ = new TitleBarConfig(AFLambdaS364S0000000_11.get$arr$(17), AFLambdaS364S0000000_11.get$arr$(18), AFLambdaS364S0000000_11.get$arr$(19), AFLambdaS364S0000000_11.get$arr$(20), AFLambdaS364S0000000_11.get$arr$(21), AFLambdaS364S0000000_11.get$arr$(22), AFLambdaS364S0000000_11.get$arr$(23), AFLambdaS364S0000000_11.get$arr$(24), AFLambdaS364S0000000_11.get$arr$(25), AFLambdaS364S0000000_11.get$arr$(16));
        public final Function1<View, Unit> LIZ;
        public final Function1<View, Unit> LIZIZ;
        public final Function1<View, Unit> LIZJ;
        public final Function1<View, Unit> LIZLLL;
        public final Function1<View, Unit> LJ;
        public final Function1<View, Unit> LJFF;
        public final Function1<Boolean, Unit> LJI;
        public final Function1<View, Unit> LJII;
        public final Function1<TransparentMode, Unit> LJIIIIZZ;
        public final Function1<DrawableStyle, Unit> LJIIIZ;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TitleBarConfig) {
                return CheckNpe.checkEqual(((TitleBarConfig) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("BdpTitleBar$TitleBarConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
        }

        public TitleBarConfig() {
            this(AFLambdaS364S0000000_11.get$arr$(17), AFLambdaS364S0000000_11.get$arr$(18), AFLambdaS364S0000000_11.get$arr$(19), AFLambdaS364S0000000_11.get$arr$(20), AFLambdaS364S0000000_11.get$arr$(21), AFLambdaS364S0000000_11.get$arr$(22), AFLambdaS364S0000000_11.get$arr$(23), AFLambdaS364S0000000_11.get$arr$(24), AFLambdaS364S0000000_11.get$arr$(25), AFLambdaS364S0000000_11.get$arr$(16));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TitleBarConfig(Function1<? super View, Unit> onClickBack, Function1<? super View, Unit> onClickMore, Function1<? super View, Unit> onClickClose, Function1<? super View, Unit> onClickFeedback, Function1<? super View, Unit> onClickCompany, Function1<? super View, Unit> onClickContact, Function1<? super Boolean, Unit> onLightStatusBar, Function1<? super View, Unit> doSomethingForCustom, Function1<? super TransparentMode, Unit> doSomethingFortransparentMode, Function1<? super DrawableStyle, Unit> nativizeTitleBar) {
            Intrinsics.checkNotNullParameter(onClickBack, "onClickBack");
            Intrinsics.checkNotNullParameter(onClickMore, "onClickMore");
            Intrinsics.checkNotNullParameter(onClickClose, "onClickClose");
            Intrinsics.checkNotNullParameter(onClickFeedback, "onClickFeedback");
            Intrinsics.checkNotNullParameter(onClickCompany, "onClickCompany");
            Intrinsics.checkNotNullParameter(onClickContact, "onClickContact");
            Intrinsics.checkNotNullParameter(onLightStatusBar, "onLightStatusBar");
            Intrinsics.checkNotNullParameter(doSomethingForCustom, "doSomethingForCustom");
            Intrinsics.checkNotNullParameter(doSomethingFortransparentMode, "doSomethingFortransparentMode");
            Intrinsics.checkNotNullParameter(nativizeTitleBar, "nativizeTitleBar");
            this.LIZ = onClickBack;
            this.LIZIZ = onClickMore;
            this.LIZJ = onClickClose;
            this.LIZLLL = onClickFeedback;
            this.LJ = onClickCompany;
            this.LJFF = onClickContact;
            this.LJI = onLightStatusBar;
            this.LJII = doSomethingForCustom;
            this.LJIIIIZZ = doSomethingFortransparentMode;
            this.LJIIIZ = nativizeTitleBar;
        }

        public static TitleBarConfig copy$default(TitleBarConfig titleBarConfig, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17, Function1 function18, Function1 function19, Function1 function110, int i, Object obj) {
            Function1 nativizeTitleBar = function110;
            Function1 doSomethingFortransparentMode = function19;
            Function1 doSomethingForCustom = function18;
            Function1 onLightStatusBar = function17;
            Function1 onClickContact = function16;
            Function1 onClickCompany = function15;
            Function1 onClickFeedback = function14;
            Function1 onClickClose = function13;
            Function1 onClickMore = function12;
            Function1 onClickBack = function1;
            if ((i & 1) != 0) {
                onClickBack = titleBarConfig.LIZ;
            }
            if ((i & 2) != 0) {
                onClickMore = titleBarConfig.LIZIZ;
            }
            if ((i & 4) != 0) {
                onClickClose = titleBarConfig.LIZJ;
            }
            if ((i & 8) != 0) {
                onClickFeedback = titleBarConfig.LIZLLL;
            }
            if ((i & 16) != 0) {
                onClickCompany = titleBarConfig.LJ;
            }
            if ((i & 32) != 0) {
                onClickContact = titleBarConfig.LJFF;
            }
            if ((i & 64) != 0) {
                onLightStatusBar = titleBarConfig.LJI;
            }
            if ((i & 128) != 0) {
                doSomethingForCustom = titleBarConfig.LJII;
            }
            if ((i & 256) != 0) {
                doSomethingFortransparentMode = titleBarConfig.LJIIIIZZ;
            }
            if ((i & 512) != 0) {
                nativizeTitleBar = titleBarConfig.LJIIIZ;
            }
            titleBarConfig.getClass();
            Intrinsics.checkNotNullParameter(onClickBack, "onClickBack");
            Intrinsics.checkNotNullParameter(onClickMore, "onClickMore");
            Intrinsics.checkNotNullParameter(onClickClose, "onClickClose");
            Intrinsics.checkNotNullParameter(onClickFeedback, "onClickFeedback");
            Intrinsics.checkNotNullParameter(onClickCompany, "onClickCompany");
            Intrinsics.checkNotNullParameter(onClickContact, "onClickContact");
            Intrinsics.checkNotNullParameter(onLightStatusBar, "onLightStatusBar");
            Intrinsics.checkNotNullParameter(doSomethingForCustom, "doSomethingForCustom");
            Intrinsics.checkNotNullParameter(doSomethingFortransparentMode, "doSomethingFortransparentMode");
            Intrinsics.checkNotNullParameter(nativizeTitleBar, "nativizeTitleBar");
            return new TitleBarConfig(onClickBack, onClickMore, onClickClose, onClickFeedback, onClickCompany, onClickContact, onLightStatusBar, doSomethingForCustom, doSomethingFortransparentMode, nativizeTitleBar);
        }
    }

    public final class DrawableStyle {
        public Drawable LIZ;
        public Drawable LIZJ;
        public Drawable LJ;
        public Drawable LJI;
        public Drawable LJIIIIZZ;
        public Drawable LJIIJ;
        public Drawable LJIIL;
        public Integer LJIILJJIL;
        public Drawable LJIILLIIL;
        public boolean LIZIZ = true;
        public boolean LIZLLL = true;
        public boolean LJFF = true;
        public boolean LJII = true;
        public boolean LJIIIZ = true;
        public boolean LJIIJJI = true;
        public boolean LJIILIIL = true;
        public boolean LJIILL = true;

        public final void LIZ() throws Resources.NotFoundException {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
            int i;
            int i2;
            Drawable drawable;
            if (this.LIZIZ) {
                this.LIZIZ = false;
                Drawable drawable2 = this.LIZJ;
                if (drawable2 == null) {
                    drawable2 = BdpTitleBar.this.getContext().getDrawable(R.drawable.__res_0x7f0846f9);
                }
                setRightViewBackground(drawable2);
                BdpTitleBar.this.getCapsuleContainer().setBackground(this.LIZJ);
                BdpTitleBar bdpTitleBar = BdpTitleBar.this;
                if (bdpTitleBar.d) {
                    ImageView moreIcon = bdpTitleBar.getMoreIcon();
                    Context context = BdpTitleBar.this.getContext();
                    if (BdpTitleBar.this.isLightBackground()) {
                        i = R.drawable.__res_0x7f0846fa;
                    } else {
                        i = R.drawable.__res_0x7f0846f4;
                    }
                    moreIcon.setBackground(context.getDrawable(i));
                    BdpTitleBar bdpTitleBar2 = BdpTitleBar.this;
                    ImageView imageView = bdpTitleBar2.f7430J;
                    Context context2 = bdpTitleBar2.getContext();
                    if (BdpTitleBar.this.isLightBackground()) {
                        i2 = R.drawable.__res_0x7f0846fc;
                    } else {
                        i2 = R.drawable.__res_0x7f0846f6;
                    }
                    imageView.setBackground(context2.getDrawable(i2));
                    BdpTitleBar bdpTitleBar3 = BdpTitleBar.this;
                    ImageView imageView2 = bdpTitleBar3.I;
                    if (bdpTitleBar3.isLightBackground()) {
                        drawable = BdpTitleBar.this.getContext().getDrawable(R.drawable.__res_0x7f0846f7);
                    } else {
                        drawable = BdpTitleBar.this.getContext().getDrawable(R.drawable.__res_0x7f0846f8);
                    }
                    imageView2.setBackground(drawable);
                }
            }
            if (this.LIZLLL) {
                this.LIZLLL = false;
                Drawable drawable3 = this.LJ;
                if (drawable3 == null) {
                    drawable3 = BdpTitleBar.this.getContext().getDrawable(R.drawable.__res_0x7f0846f9);
                }
                setFeedbackBackground(drawable3);
                BdpTitleBar.this.getFeedbackIcon().setBackground(this.LJ);
            }
            if (this.LJFF) {
                this.LJFF = false;
                if (this.LJI != null) {
                    BdpTitleBar.this.getBackIcon().setBackground(this.LJI);
                }
            }
            if (this.LJII) {
                this.LJII = false;
                Drawable drawable4 = this.LJIIIIZZ;
                if (drawable4 != null) {
                    BdpTitleBar.this.A.setBackground(drawable4);
                }
            }
            if (this.LJIIIZ) {
                this.LJIIIZ = false;
                ImageView moreIcon2 = BdpTitleBar.this.getMoreIcon();
                Drawable drawable5 = this.LJIIJ;
                if (drawable5 == null) {
                    BdpTitleBar bdpTitleBar4 = BdpTitleBar.this;
                    if (!bdpTitleBar4.d) {
                        drawable5 = bdpTitleBar4.getContext().getDrawable(R.drawable.__res_0x7f084672);
                    } else {
                        drawable5 = bdpTitleBar4.getContext().getDrawable(R.drawable.__res_0x7f084673);
                    }
                }
                moreIcon2.setImageDrawable(drawable5);
            }
            if (this.LJIIJJI) {
                this.LJIIJJI = false;
                BdpTitleBar bdpTitleBar5 = BdpTitleBar.this;
                ImageView imageView3 = bdpTitleBar5.f7430J;
                Drawable drawable6 = this.LJIIL;
                if (drawable6 == null) {
                    if (!bdpTitleBar5.d) {
                        drawable6 = bdpTitleBar5.getContext().getDrawable(R.drawable.__res_0x7f0846fd);
                    } else {
                        int newType = bdpTitleBar5.getNewType();
                        if (newType != 1) {
                            if (newType != 2) {
                                if (newType != 3) {
                                    drawable6 = BdpTitleBar.this.getContext().getDrawable(R.drawable.__res_0x7f0846fd);
                                } else {
                                    drawable6 = BdpTitleBar.this.getContext().getDrawable(R.drawable.__res_0x7f084700);
                                }
                            } else {
                                drawable6 = BdpTitleBar.this.getContext().getDrawable(R.drawable.__res_0x7f0846ff);
                            }
                        } else {
                            drawable6 = BdpTitleBar.this.getContext().getDrawable(R.drawable.__res_0x7f0846fe);
                        }
                    }
                }
                imageView3.setImageDrawable(drawable6);
            }
            if (this.LJIILL) {
                this.LJIILL = false;
                ImageView feedbackIcon = BdpTitleBar.this.getFeedbackIcon();
                Drawable drawable7 = this.LJIILLIIL;
                if (drawable7 == null) {
                    drawable7 = BdpTitleBar.this.getContext().getDrawable(R.drawable.__res_0x7f084704);
                }
                feedbackIcon.setImageDrawable(drawable7);
            }
            if (this.LJIILIIL) {
                this.LJIILIIL = false;
                BdpTitleBar bdpTitleBar6 = BdpTitleBar.this;
                if (!bdpTitleBar6.d) {
                    ImageView imageView4 = bdpTitleBar6.I;
                    Integer num = this.LJIILJJIL;
                    if (num != null) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = num.intValue();
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(bdpTitleBar6.getResources(), R.color.__res_0x7f061379);
                    }
                    imageView4.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                }
            }
        }

        public final void LIZIZ(Drawable drawable) {
            if (!Intrinsics.areEqual(this.LJIILLIIL, drawable)) {
                this.LJIILLIIL = drawable;
                this.LJIILL = true;
            }
        }

        public final void setBackIconDrawable(Drawable drawable) {
            if (!Intrinsics.areEqual(this.LIZ, drawable)) {
                this.LIZ = drawable;
            }
        }

        public final void setCloseIconDrawable(Drawable drawable) {
            if (!Intrinsics.areEqual(this.LJIIL, drawable)) {
                this.LJIIL = drawable;
                this.LJIIJJI = true;
            }
        }

        public final void setDividerColor(Integer num) {
            if (!Intrinsics.areEqual(this.LJIILJJIL, num)) {
                this.LJIILJJIL = num;
                this.LJIILIIL = true;
            }
        }

        public final void setFeedbackBackground(Drawable drawable) {
            if (!Intrinsics.areEqual(this.LJ, drawable)) {
                this.LJ = drawable;
                this.LIZLLL = true;
            }
        }

        public final void setMoreIconDrawable(Drawable drawable) {
            if (!Intrinsics.areEqual(this.LJIIJ, drawable)) {
                this.LJIIJ = drawable;
                this.LJIIIZ = true;
            }
        }

        public final void setRightViewBackground(Drawable drawable) {
            if (!Intrinsics.areEqual(this.LIZJ, drawable)) {
                this.LIZJ = drawable;
                this.LIZIZ = true;
            }
        }

        public DrawableStyle() {
        }

        public final void setIconColorFilter(int i) {
            BdpTitleBar bdpTitleBar = BdpTitleBar.this;
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new ImageView[]{BdpTitleBar.this.getBackIcon(), BdpTitleBar.this.getMoreIcon(), bdpTitleBar.f7430J, bdpTitleBar.getFeedbackIcon()}).iterator();
            while (it.hasNext()) {
                ((ImageView) it.next()).setColorFilter(i);
            }
        }
    }

    public final void setFeedbackHasContact(boolean z) {
        this.x = z;
    }

    public final void setFloatingCapsuleView(boolean z) {
        this.c = z;
    }

    public final void setHideNavigationConfig(boolean z) {
        this.b1 = z;
    }

    public final void setHideTitleFirst(boolean z) {
        this.b = z;
    }

    public final void setLightBackgroundListener(C0J15 c0j15) {
        this.T = c0j15;
    }

    public final void setNavigationBarItemVisibilityConfig(ItemVisibilityConfig itemVisibilityConfig) {
        this.V0 = itemVisibilityConfig;
    }

    public final void setNewType(int i) {
        this.e = i;
    }

    public final void setTitleCenterInTitleBar(boolean z) {
        this.a = z;
    }

    public final void setDividerVisibility(boolean z) {
        this.R = z;
        LJ(this.I, z);
    }

    public final void setDrawableStyle(DrawableStyle drawableStyle) {
        Intrinsics.checkNotNullParameter(drawableStyle, "<set-?>");
        this.g = drawableStyle;
    }

    public final void setLeftContainerVisibility(boolean z) {
        this.M = z;
        LJ(this.k, z);
    }

    public final void setNewType(boolean z) {
        this.d = z;
    }

    public final String getTitle(boolean z) {
        if (z) {
            return this.E;
        }
        return this.z.getText().toString();
    }

    public final void setCapsuleContainerVisibility(boolean z) {
        this.N = z;
        if (this.f7431O) {
            LJ(this.F, z);
        }
    }

    public final void setFeedbackIconVisibility(boolean z) {
        this.P = z;
        if (this.Q) {
            LJ(this.H, z);
        }
    }

    public final void setForceWhiteResStatusBar(boolean z) {
        if (z != this.S) {
            this.S = z;
            LIZLLL();
        }
    }

    public final void setLiveCastStatusClickListener(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getLiveCastStatus(), clickListener);
    }

    public final void setMoreIconClickAble(boolean z) {
        this.K = z;
        this.G.setClickable(false);
    }

    public final void setMoreIconVisibility(boolean z) {
        this.L = z;
        LJ(this.G, z);
        if (!z) {
            LJ(this.I, z);
        }
    }

    public final void setRightViewFeedbackVisibility(boolean z) {
        if (this.Q == z) {
            return;
        }
        this.Q = z;
        LJ(this.H, z);
    }

    public final void setTempTitleAndIconAlpha(float f) {
        this.z.setAlpha(f);
        getBackIcon().setAlpha(f);
    }

    private final void setBackgroundAlpha(int i) {
        this.V = i;
        this.j.getBackground().setAlpha(i);
        this.i.getBackground().setAlpha(i);
    }

    public final int LIZ(boolean z) {
        if (z) {
            if (!this.d) {
                return ResUtils.getColor(R.color.__res_0x7f0604ef);
            }
            return ResUtils.getColor(R.color.__res_0x7f0604f1);
        }
        return -1;
    }

    public final Boolean LIZIZ(ItemVisibilityConfig.ItemVisibilityKey itemVisibilityKey) {
        HashMap<ItemVisibilityConfig.ItemVisibilityKey, ItemVisibilityConfig.ItemVisibilityValue> map;
        ItemVisibilityConfig.ItemVisibilityValue itemVisibilityValue;
        ItemVisibilityConfig itemVisibilityConfig = this.V0;
        if (itemVisibilityConfig != null && (map = itemVisibilityConfig.LIZ) != null && (itemVisibilityValue = map.get(itemVisibilityKey)) != null) {
            return Boolean.valueOf(itemVisibilityValue.equals(ItemVisibilityConfig.ItemVisibilityValue.SHOW));
        }
        return null;
    }

    public final void setAutoTransparentModeOffset(int i) {
        int measuredHeight = this.h.getMeasuredHeight();
        if (this.g1 == TransparentMode.AUTO && measuredHeight > 0) {
            this.p1 = i;
            int i2 = 255;
            if (i < measuredHeight) {
                i2 = (i * 255) / measuredHeight;
            }
            setBackgroundAlpha(i2);
        }
    }

    public final void setRightViewCapsuleContainerVisibility(boolean z) {
        if (this.f7431O == z) {
            return;
        }
        this.f7431O = z;
        LJ(this.F, z);
        if (this.f7431O) {
            this.F.setAlpha(1.0f);
        }
    }

    public final void setTransparentMode(TransparentMode value) {
        int i;
        Intrinsics.checkNotNullParameter(value, "value");
        this.g1 = value;
        if (value == TransparentMode.NONE) {
            i = 255;
        } else {
            this.f.LJIIIIZZ.invoke(value);
            i = 0;
        }
        setBackgroundAlpha(i);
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
                CatcherTrace.reportThrowable(e, "c.b.bd.app.tit.bdp120", "com_bytedance_bdp_appbase_titlebar_BdpTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setStyle(Style value) {
        int i;
        Intrinsics.checkNotNullParameter(value, "value");
        this.P0 = value;
        int i2 = C489350J0w.LIZIZ[value.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.i, this.z);
                this.f.LJII.invoke(this.h);
                i = 0;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = this.W;
        }
        setTitleBarBackGroundColor(i);
    }

    public final void setTitleBarBackGroundColor(int i) {
        int i2 = C489350J0w.LIZIZ[this.P0.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                this.i.setBackgroundColor(0);
                this.j.setBackgroundColor(0);
            }
        } else {
            this.W = i;
            this.i.setBackgroundColor(i);
            this.j.setBackgroundColor(this.W);
        }
        setBackgroundAlpha(this.V);
    }

    public final void setTitleBarRadius(final float f) {
        if (f > 0.0f) {
            BdpTitleBar bdpTitleBar = this.h;
            if (bdpTitleBar != null && f != 0.0f) {
                bdpTitleBar.setOutlineProvider(new ViewOutlineProvider() { // from class: X.046V
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view, Outline outline) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        outline.setRoundRect(new Rect(0, 0, view.getWidth(), (int) (view.getHeight() + f + 1)), f);
                    }
                });
                bdpTitleBar.setClipToOutline(true);
                return;
            }
            return;
        }
        BdpTitleBar bdpTitleBar2 = this.h;
        if (bdpTitleBar2 == null || !bdpTitleBar2.getClipToOutline()) {
            return;
        }
        bdpTitleBar2.setClipToOutline(false);
    }

    public final void setTitleHasBubble(boolean z) {
        this.y = z;
        if (z) {
            LJ(this.A, z);
            this.A.setAlpha(0.0f);
        } else {
            this.z.setAlpha(1.0f);
            this.z.setTag(Float.valueOf(1.0f));
        }
    }

    public final void LJII(boolean z) {
        if (z) {
            BdpTitleBarHelper bdpTitleBarHelper = BdpTitleBarHelper.INSTANCE;
            bdpTitleBarHelper.configTitleBarWithHeight(getContext(), this.h, this.j);
            Context context = getContext();
            C0J7T c0j7t = C0J7S.c;
            bdpTitleBarHelper.configTitleBarWithHeight(context, c0j7t.LIZ(this), c0j7t.LIZ(this).getStatusBarContainer());
            this.h.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: X.0J7W
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    Intrinsics.checkNotNullParameter(insets, "insets");
                    BdpTitleBarHelper bdpTitleBarHelper2 = BdpTitleBarHelper.INSTANCE;
                    bdpTitleBarHelper2.configTitleBarWithHeight(this.LIZ.getContext(), this.LIZ.getRootView(), this.LIZ.getStatusBarContainer());
                    Context context2 = this.LIZ.getContext();
                    C0J7T c0j7t2 = C0J7S.c;
                    bdpTitleBarHelper2.configTitleBarWithHeight(context2, c0j7t2.LIZ(this.LIZ), c0j7t2.LIZ(this.LIZ).getStatusBarContainer());
                    return v.onApplyWindowInsets(insets);
                }
            });
            return;
        }
        BdpTitleBarHelper bdpTitleBarHelper2 = BdpTitleBarHelper.INSTANCE;
        Context context2 = getContext();
        BdpTitleBar bdpTitleBar = this.h;
        View view = this.j;
        bdpTitleBarHelper2.getClass();
        BdpTitleBarHelper.LIZ(context2, bdpTitleBar, view);
        Context context3 = getContext();
        C0J7T c0j7t2 = C0J7S.c;
        BdpTitleBarHelper.LIZ(context3, c0j7t2.LIZ(this), c0j7t2.LIZ(this).getStatusBarContainer());
        this.h.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: X.0J7X
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(insets, "insets");
                BdpTitleBarHelper bdpTitleBarHelper3 = BdpTitleBarHelper.INSTANCE;
                Context context4 = this.LIZ.getContext();
                BdpTitleBar rootView = this.LIZ.getRootView();
                View statusBarContainer = this.LIZ.getStatusBarContainer();
                bdpTitleBarHelper3.getClass();
                BdpTitleBarHelper.LIZ(context4, rootView, statusBarContainer);
                Context context5 = this.LIZ.getContext();
                C0J7T c0j7t3 = C0J7S.c;
                BdpTitleBarHelper.LIZ(context5, c0j7t3.LIZ(this.LIZ), c0j7t3.LIZ(this.LIZ).getStatusBarContainer());
                return v.onApplyWindowInsets(insets);
            }
        });
    }

    public final void setCompanyIcon(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!TextUtils.isEmpty(url) && getCompanyIcon().getDrawable() == null) {
            try {
                BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
                Context context = getContext();
                BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(url);
                bdpLoadImageOptions.into(getCompanyIcon());
                bdpImageService.loadImage(context, bdpLoadImageOptions);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.tit.bdp120", "secom59ic", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("BdpTitleBar", "setCompanyButton", e);
            }
        }
    }

    public final void setConfig(TitleBarConfig value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f = value;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getBackIcon(), new ACListenerS40S0100000_2(value.LIZ, (Function1<? super View, Unit>) 1038));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCompanyIcon(), new ACListenerS40S0100000_2(value.LJ, (Function1<? super View, Unit>) 1038));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.G, new ACListenerS40S0100000_2(value.LIZIZ, (Function1<? super View, Unit>) 1038));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f7430J, new ACListenerS40S0100000_2(value.LIZJ, (Function1<? super View, Unit>) 1038));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.H, new ACListenerS19S0200000_6(this, value, 61));
    }

    public final void setTitleBarLoading(boolean z) {
        if (this.P0 == Style.CUSTOM) {
            return;
        }
        if (z) {
            this.D.setDrawable(getLoadingImageDrawable());
            C0JEX c0jex = this.D;
            c0jex.a.cancel();
            c0jex.setFromDegrees(0.0f);
            c0jex.setToDegrees(360.0f);
            c0jex.a.setDuration(1000L);
            c0jex.a.setRepeatMode(1);
            c0jex.a.setRepeatCount(-1);
            c0jex.a.start();
            return;
        }
        this.D.a.cancel();
        this.D.setDrawable(new ColorDrawable(0));
        this.D.invalidateSelf();
    }

    public final void setLeftViewRightViewVisibilityWithAnim(boolean z) {
        final boolean z2;
        ObjectAnimator duration;
        ObjectAnimator duration2;
        if (this.P0 == Style.CUSTOM && this.w != LeftViewState.NONE) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0J7U
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    this.a.getCapsuleContainer().setAlpha(1.0f);
                    this.a.getFeedbackIcon().setAlpha(1.0f);
                    if (z2) {
                        this.a.getLeftContainer().setAlpha(1.0f);
                    }
                }
            };
            ObjectAnimator duration3 = null;
            if (this.f7431O) {
                this.F.setAlpha(0.0f);
                setCapsuleContainerVisibility(true);
                duration = ObjectAnimator.ofFloat(this.F, (Property<LinearLayout, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(200L);
            } else {
                duration = null;
            }
            if (this.Q) {
                this.H.setAlpha(0.0f);
                setFeedbackIconVisibility(true);
                duration2 = ObjectAnimator.ofFloat(this.H, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(200L);
            } else {
                duration2 = null;
            }
            if (z2) {
                this.k.setAlpha(0.0f);
                duration3 = ObjectAnimator.ofFloat(this.k, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(200L);
            }
            if (duration != null) {
                TimonTransmit.android_animation_Animator_addListener(duration, animatorListenerAdapter);
            }
            if (duration2 != null) {
                TimonTransmit.android_animation_Animator_addListener(duration2, animatorListenerAdapter);
            }
            if (duration3 != null) {
                TimonTransmit.android_animation_Animator_addListener(duration3, animatorListenerAdapter);
            }
            if (duration != null) {
                duration.start();
            }
            if (duration2 != null) {
                duration2.start();
            }
            if (duration3 != null) {
                duration3.start();
                return;
            }
            return;
        }
        setFeedbackIconVisibility(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c A[PHI: r1
      0x004c: PHI (r1v2 android.graphics.drawable.Drawable) = (r1v1 android.graphics.drawable.Drawable), (r1v8 android.graphics.drawable.Drawable) binds: [B:16:0x0039, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setLeftViewState(com.bytedance.bdp.appbase.titlebar.BdpTitleBar.LeftViewState r6) {
        /*
            r5 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.bdp.appbase.titlebar.BdpTitleBar$LeftViewState r0 = r5.w
            if (r0 != r6) goto Lb
            return
        Lb:
            r5.w = r6
            android.widget.FrameLayout r0 = r5.k
            int r0 = r0.getChildCount()
            if (r0 <= 0) goto L1a
            android.widget.FrameLayout r0 = r5.k
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
        L1a:
            int[] r1 = X.C489350J0w.LIZ
            int r0 = r6.ordinal()
            r0 = r1[r0]
            r4 = 1
            if (r0 == r4) goto L7d
            r3 = 3
            r2 = 2
            if (r0 == r2) goto L35
            if (r0 != r3) goto L34
            android.widget.FrameLayout r1 = r5.k
            com.bytedance.bdp.appbase.ui.image.RoundedImageView r0 = r5.getCompanyIcon()
            r1.addView(r0)
        L34:
            return
        L35:
            com.bytedance.bdp.appbase.titlebar.BdpTitleBar$DrawableStyle r0 = r5.g
            android.graphics.drawable.Drawable r1 = r0.LIZ
            if (r1 != 0) goto L4c
            boolean r0 = r5.d
            r1 = 2131248881(0x7f0846f1, float:1.8114336E38)
            if (r0 != 0) goto L60
            android.content.Context r0 = r5.getContext()
            android.graphics.drawable.Drawable r1 = r0.getDrawable(r1)
        L4a:
            if (r1 == 0) goto L56
        L4c:
            r1.setAutoMirrored(r4)
            android.widget.ImageView r0 = r5.getBackIcon()
            r0.setImageDrawable(r1)
        L56:
            android.widget.FrameLayout r1 = r5.k
            android.widget.ImageView r0 = r5.getBackIcon()
            r1.addView(r0)
            return
        L60:
            int r0 = r5.e
            if (r0 == r4) goto L71
            if (r0 == r2) goto L71
            if (r0 == r3) goto L71
            android.content.Context r0 = r5.getContext()
            android.graphics.drawable.Drawable r1 = r0.getDrawable(r1)
            goto L4a
        L71:
            android.content.Context r1 = r5.getContext()
            r0 = 2131248882(0x7f0846f2, float:1.8114338E38)
            android.graphics.drawable.Drawable r1 = r1.getDrawable(r0)
            goto L4a
        L7d:
            r0 = 0
            r5.setLeftContainerVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.titlebar.BdpTitleBar.setLeftViewState(com.bytedance.bdp.appbase.titlebar.BdpTitleBar$LeftViewState):void");
    }

    public final void setLightBackground(boolean z) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int color;
        int i;
        this.U = z;
        this.f.LJIIIZ.invoke(this.g);
        this.g.LIZ();
        int iLIZ = LIZ(this.U);
        getBackIcon().setColorFilter(iLIZ);
        TextView textView = this.z;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = -1;
        if (this.U) {
            if (!this.d) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = ViewCompat.MEASURED_STATE_MASK;
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823");
            }
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        TextView textView2 = this.A;
        if (this.U) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2F2F2F");
        }
        textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
        ImageView imageView = this.G;
        if (this.K) {
            color = iLIZ;
        } else {
            color = ResUtils.getColor(R.color.__res_0x7f0604f2);
        }
        imageView.setColorFilter(color);
        this.f7430J.setColorFilter(iLIZ);
        this.H.setColorFilter(iLIZ);
        if (this.D.a.isRunning()) {
            this.D.setDrawable(getLoadingImageDrawable());
        }
        LIZLLL();
        C0J15 c0j15 = this.T;
        if (c0j15 != null) {
            c0j15.isLightBackgroundDataChange(this.U);
        }
        ImageView dragIcon = getDragIcon();
        if (dragIcon != null) {
            Context context = getContext();
            if (this.U) {
                i = R.drawable.__res_0x7f084702;
            } else {
                i = R.drawable.__res_0x7f084703;
            }
            dragIcon.setImageDrawable(context.getDrawable(i));
        }
    }

    public static void LJ(View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public final void setTitle(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.P0 != Style.CUSTOM) {
            this.z.setVisibility(0);
        }
        if (z) {
            this.E = text;
        }
        this.z.setText(text);
    }

    public static final class Companion {
        public static BdpTitleBar LIZ(Context context, boolean z, Function1 initConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(initConfig, "initConfig");
            return LIZIZ(true, false, false, z, context, initConfig);
        }

        public static BdpTitleBar LIZIZ(boolean z, boolean z2, boolean z3, boolean z4, Context context, Function1 initConfig) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(initConfig, "initConfig");
            BdpTitleBar bdpTitleBar = new BdpTitleBar(context, z, z2, z3, z4);
            bdpTitleBar.setConfig((TitleBarConfig) initConfig.invoke(bdpTitleBar));
            bdpTitleBar.getConfig().LJIIIZ.invoke(bdpTitleBar.getDrawableStyle());
            bdpTitleBar.getDrawableStyle().LIZ();
            return bdpTitleBar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0568  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BdpTitleBar(android.content.Context r19, boolean r20, boolean r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 1387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.titlebar.BdpTitleBar.<init>(android.content.Context, boolean, boolean, boolean, boolean):void");
    }
}
