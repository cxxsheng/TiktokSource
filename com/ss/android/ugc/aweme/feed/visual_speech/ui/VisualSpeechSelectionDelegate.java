package com.ss.android.ugc.aweme.feed.visual_speech.ui;

import X.C0QS2;
import X.C0XNL;
import X.C1077180e1p;
import X.C19VL;
import X.C21591519Ve;
import X.C21591819Vh;
import X.C21591919Vi;
import X.C21592019Vj;
import X.C21592119Vk;
import X.InterfaceC21592419Vn;
import Y.ACListenerS57S0100000_20;
import Y.ATListenerS649S0100000_44;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.CornerPathEffect;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.VisualSpeechActionMenu;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class VisualSpeechSelectionDelegate {
    public static final Lazy<Function2<CharSequence, Integer, Pair<Integer, Integer>>> LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(151));
    public final C21591519Ve LIZ;
    public final TextView LIZIZ;
    public final View LIZJ;
    public final Integer LIZLLL;
    public final List<C0QS2> LJ;
    public final Function2<CharSequence, Integer, Pair<Integer, Integer>> LJFF;
    public final C21592119Vk LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public final GestureDetector LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final C21591919Vi LJIIZILJ;
    public final Lazy LJIJ;

    public final C21592019Vj LIZJ() {
        return (C21592019Vj) this.LJIILL.getValue();
    }

    public final boolean LIZLLL() {
        if (this.LJIIIZ == 0 && this.LJIIJ == 0) {
            return false;
        }
        return true;
    }

    public final void LIZIZ() {
        VisualSpeechActionMenu visualSpeechActionMenu = (VisualSpeechActionMenu) this.LJIILLIIL.getValue();
        if (visualSpeechActionMenu.LJ.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(visualSpeechActionMenu.LJ);
            C19VL.LIZIZ("VisualSpeechActionMenu", "dismiss", false);
        }
    }

    public final void LJI() {
        if (!LIZLLL() || this.LJIIIIZZ) {
            return;
        }
        this.LJIIIIZZ = true;
        ((C21592019Vj) this.LJIILJJIL.getValue()).LIZLLL(true);
        LIZJ().LIZLLL(true);
        LJII();
    }

    public final void LJ() {
        if (!LIZLLL()) {
            return;
        }
        this.LJIIIIZZ = false;
        C21592019Vj c21592019Vj = (C21592019Vj) this.LJIILJJIL.getValue();
        if (c21592019Vj.a.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(c21592019Vj.a);
            ViewCompat.postInvalidateOnAnimation(c21592019Vj.getMaskView());
        }
        C21592019Vj c21592019VjLIZJ = LIZJ();
        if (c21592019VjLIZJ.a.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(c21592019VjLIZJ.a);
            ViewCompat.postInvalidateOnAnimation(c21592019VjLIZJ.getMaskView());
        }
        LIZIZ();
    }

    public final void LJII() {
        Layout layout;
        int iAbs;
        int i;
        VisualSpeechActionMenu visualSpeechActionMenu = (VisualSpeechActionMenu) this.LJIILLIIL.getValue();
        C21592119Vk c21592119Vk = visualSpeechActionMenu.LIZJ;
        if (c21592119Vk != null) {
            if ((c21592119Vk.LIZIZ == 0 && c21592119Vk.LIZ == 0) || (layout = visualSpeechActionMenu.LIZ.getLayout()) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(visualSpeechActionMenu.LIZ, visualSpeechActionMenu.LJI);
            visualSpeechActionMenu.LJII.setEmpty();
            visualSpeechActionMenu.LIZ.getGlobalVisibleRect(visualSpeechActionMenu.LJII);
            C21592119Vk c21592119Vk2 = visualSpeechActionMenu.LIZJ;
            if (c21592119Vk2.LJFF == c21592119Vk2.LJ) {
                iAbs = Math.abs(c21592119Vk2.LJIIIIZZ + c21592119Vk2.LJI) / 2;
            } else {
                iAbs = Math.abs(visualSpeechActionMenu.LIZ.getMeasuredWidth() + visualSpeechActionMenu.LIZJ.LJI) / 2;
            }
            int i2 = (iAbs + visualSpeechActionMenu.LJI[0]) - (visualSpeechActionMenu.LJIIJJI / 2);
            float f = 2;
            int lineTop = ((layout.getLineTop(visualSpeechActionMenu.LIZJ.LJ) + visualSpeechActionMenu.LJI[1]) - visualSpeechActionMenu.LJIIL) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int i3 = visualSpeechActionMenu.LJIIL + lineTop;
            Rect rect = visualSpeechActionMenu.LJII;
            if (i3 < rect.top) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("posY[");
                sb.append(lineTop);
                sb.append("] is smaller than tv top [");
                sb.append(visualSpeechActionMenu.LJII.top);
                sb.append(']');
                C19VL.LIZ(5, "VisualSpeechActionMenu", StringBuilderCache.release(sb), false);
                return;
            }
            if (i3 > rect.bottom) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("posY + hValue[");
                sb2.append(lineTop + visualSpeechActionMenu.LJIIL);
                sb2.append("] is bigger than tv bottom [");
                sb2.append(visualSpeechActionMenu.LJII.bottom);
                sb2.append(']');
                C19VL.LIZ(5, "VisualSpeechActionMenu", StringBuilderCache.release(sb2), false);
                return;
            }
            if (lineTop < 0) {
                lineTop = 0;
            }
            int i4 = visualSpeechActionMenu.LJIILJJIL;
            if (i2 < i4) {
                i = i2 - i4;
                i2 = i4;
            } else {
                i = 0;
            }
            int i5 = visualSpeechActionMenu.LJIIJJI;
            int i6 = i2 + i5;
            int i7 = visualSpeechActionMenu.LJIIIIZZ;
            if (i6 > i7) {
                int i8 = (i7 - i5) - 16;
                i = i2 - i8;
                i2 = i8;
            }
            View contentView = visualSpeechActionMenu.LJ.getContentView();
            visualSpeechActionMenu.LJIILLIIL.drawColor(0, PorterDuff.Mode.CLEAR);
            float f2 = visualSpeechActionMenu.LJIIJJI;
            float f3 = visualSpeechActionMenu.LJIIL;
            visualSpeechActionMenu.LJIIZILJ.setPathEffect(new CornerPathEffect(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            visualSpeechActionMenu.LJIILLIIL.drawRect(0.0f, 0.0f, f2, f3 - visualSpeechActionMenu.LJIILIIL, visualSpeechActionMenu.LJIIZILJ);
            visualSpeechActionMenu.LJIIZILJ.setPathEffect(null);
            float fRoundToInt = ((f2 / f) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) + i;
            Drawable drawable = ContextCompat.getDrawable(visualSpeechActionMenu.LIZLLL, R.drawable.__res_0x7f0815e0);
            if (drawable != null) {
                visualSpeechActionMenu.LJIILLIIL.drawBitmap(C1077180e1p.LJ(drawable, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), visualSpeechActionMenu.LJIILIIL, 4), fRoundToInt, f3 - visualSpeechActionMenu.LJIILIIL, visualSpeechActionMenu.LJIIZILJ);
            }
            contentView.setBackground(new BitmapDrawable(visualSpeechActionMenu.LIZLLL.getResources(), visualSpeechActionMenu.LJIILL));
            visualSpeechActionMenu.LJ.setElevation(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (visualSpeechActionMenu.LJ.isShowing()) {
                PopupWindow popupWindow = visualSpeechActionMenu.LJ;
                popupWindow.update(i2, lineTop, popupWindow.getWidth(), visualSpeechActionMenu.LJ.getHeight());
                visualSpeechActionMenu.LJFF.setAlpha(1.0f);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(visualSpeechActionMenu.LJ, visualSpeechActionMenu.LIZ, 0, i2, lineTop);
                if (((ValueAnimator) visualSpeechActionMenu.LJIJ.getValue()).isRunning()) {
                    ((ValueAnimator) visualSpeechActionMenu.LJIJ.getValue()).cancel();
                }
                ((ObjectAnimator) visualSpeechActionMenu.LJIJ.getValue()).start();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("show: [");
            sb3.append(i2);
            sb3.append(", ");
            sb3.append(lineTop);
            sb3.append("], ");
            sb3.append(visualSpeechActionMenu.LJII);
            sb3.append(", arrowDiff: ");
            sb3.append(i);
            C19VL.LIZIZ("VisualSpeechActionMenu", StringBuilderCache.release(sb3), false);
        }
    }

    public final void LIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C21592119Vk c21592119Vk = this.LJI;
        c21592119Vk.LIZIZ = 0;
        c21592119Vk.LIZ = 0;
        c21592119Vk.LIZJ = null;
        LJ();
        this.LJIIIZ = 0;
        this.LJIIJ = 0;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.19Vi] */
    public VisualSpeechSelectionDelegate(C21591519Ve builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
        TextView textView = builder.LIZ;
        this.LIZIZ = textView;
        this.LIZJ = builder.LIZIZ;
        this.LIZLLL = builder.LIZJ;
        this.LJ = builder.LIZLLL;
        this.LJFF = builder.LJ;
        this.LJI = builder.LJFF;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 357));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 354));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 355));
        this.LJIIZILJ = new InterfaceC21592419Vn() { // from class: X.19Vi
            @Override // X.InterfaceC21592419Vn
            public final void LIZ() {
                this.LIZ.LIZIZ();
            }

            @Override // X.InterfaceC21592419Vn
            public void onTouchEvent(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                int action = event.getAction();
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            return;
                        }
                    } else {
                        this.LIZ.LIZIZ();
                        return;
                    }
                }
                this.LIZ.LJII();
            }

            @Override // X.InterfaceC21592419Vn
            public final void LIZIZ(C21592019Vj from) {
                C21592019Vj c21592019VjLIZJ;
                Intrinsics.checkNotNullParameter(from, "from");
                if (Intrinsics.areEqual(this.LIZ.LIZJ(), from)) {
                    c21592019VjLIZJ = (C21592019Vj) this.LIZ.LJIILJJIL.getValue();
                } else {
                    c21592019VjLIZJ = this.LIZ.LIZJ();
                }
                c21592019VjLIZJ.LIZ(!from.l);
            }

            @Override // X.InterfaceC21592419Vn
            public final void LIZJ(final C21592019Vj from, int i, int i2) {
                Set<Integer> set;
                int i3;
                Intrinsics.checkNotNullParameter(from, "from");
                C19VI c19vi = this.LIZ.LIZ.LJII;
                if (c19vi != null && (set = c19vi.j) != null && set.contains(Integer.valueOf(i)) && i - 1 >= 0) {
                    if (i2 != i) {
                        if (i2 <= i + 2) {
                            i2 = i;
                            i = i3;
                        }
                    } else {
                        i = i3;
                    }
                } else if (i2 == i) {
                    int i4 = i2 + 1;
                    if (i4 < this.LIZ.LIZIZ.length()) {
                        i2 = i4;
                    } else {
                        i--;
                    }
                }
                this.LIZ.LJFF(i, i2);
                final VisualSpeechSelectionDelegate visualSpeechSelectionDelegate = this.LIZ;
                TimonTransmit.android_view_View_post(visualSpeechSelectionDelegate.LIZIZ, new Runnable() { // from class: X.19Vm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C21592019Vj c21592019VjLIZJ;
                        if (Intrinsics.areEqual(visualSpeechSelectionDelegate.LIZJ(), from)) {
                            c21592019VjLIZJ = (C21592019Vj) visualSpeechSelectionDelegate.LJIILJJIL.getValue();
                        } else {
                            c21592019VjLIZJ = visualSpeechSelectionDelegate.LIZJ();
                        }
                        c21592019VjLIZJ.LIZLLL(false);
                    }
                });
            }
        };
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 356));
        this.LJIILIIL = new GestureDetector(textView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.19Vq
        });
        textView.setTextIsSelectable(false);
        textView.setMovementMethod(null);
        if (!(textView.getText() instanceof Spannable)) {
            textView.setText(textView.getText(), TextView.BufferType.SPANNABLE);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, new ATListenerS649S0100000_44(this, 2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, new View.OnLongClickListener() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate.2

            /* renamed from: com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate$2$1, reason: invalid class name */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Pair<? extends Integer, ? extends Integer>> {
                public AnonymousClass1(Object obj) {
                    super(0, obj, VisualSpeechSelectionDelegate.class, "findSelectScope", "findSelectScope()Lkotlin/Pair;", 0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Pair<? extends Integer, ? extends Integer> invoke() {
                    int offsetForHorizontal;
                    VisualSpeechSelectionDelegate visualSpeechSelectionDelegate = (VisualSpeechSelectionDelegate) this.receiver;
                    CharSequence text = visualSpeechSelectionDelegate.LIZIZ.getText();
                    C21591819Vh c21591819Vh = C21591819Vh.LIZ;
                    TextView textView = visualSpeechSelectionDelegate.LIZIZ;
                    int i = visualSpeechSelectionDelegate.LJIIJJI;
                    int i2 = visualSpeechSelectionDelegate.LJIIL;
                    c21591819Vh.getClass();
                    Intrinsics.checkNotNullParameter(textView, "textView");
                    Layout layout = textView.getLayout();
                    if (layout == null) {
                        offsetForHorizontal = -1;
                    } else {
                        offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(i2), i);
                        if (((int) layout.getPrimaryHorizontal(offsetForHorizontal)) > i) {
                            offsetForHorizontal = layout.getOffsetToLeftOf(offsetForHorizontal);
                        }
                    }
                    Function2<CharSequence, Integer, Pair<Integer, Integer>> value = visualSpeechSelectionDelegate.LJFF;
                    if (value == null) {
                        value = VisualSpeechSelectionDelegate.LJIJI.getValue();
                    }
                    Intrinsics.checkNotNull(text);
                    return value.invoke(text, Integer.valueOf(offsetForHorizontal));
                }
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, AnonymousClass2.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vis3.ui.VisualSpeechSelectionDelegate$2", "com_ss_android_ugc_aweme_feed_visual_speech_ui_VisualSpeechSelectionDelegate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                VisualSpeechSelectionDelegate visualSpeechSelectionDelegate = VisualSpeechSelectionDelegate.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(VisualSpeechSelectionDelegate.this);
                C21592119Vk c21592119Vk = visualSpeechSelectionDelegate.LJI;
                c21592119Vk.LIZIZ = 0;
                c21592119Vk.LIZ = 0;
                c21592119Vk.LIZJ = null;
                visualSpeechSelectionDelegate.LJIIIZ = 0;
                visualSpeechSelectionDelegate.LJIIJ = 0;
                Pair<? extends Integer, ? extends Integer> pairInvoke = anonymousClass1.invoke();
                int iIntValue = pairInvoke.getFirst().intValue();
                int iIntValue2 = pairInvoke.getSecond().intValue();
                if (iIntValue == visualSpeechSelectionDelegate.LJIIIZ && iIntValue2 == visualSpeechSelectionDelegate.LJIIJ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("makeSelection, ignore: ");
                    sb2.append(pairInvoke);
                    sb2.append(", ");
                    sb2.append(visualSpeechSelectionDelegate.LJIIIZ);
                    sb2.append(", ");
                    sb2.append(visualSpeechSelectionDelegate.LJIIJ);
                    C19VL.LIZJ(StringBuilderCache.release(sb2), false);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("makeSelection, [");
                    sb3.append(visualSpeechSelectionDelegate.LJIIIZ);
                    sb3.append(", ");
                    sb3.append(visualSpeechSelectionDelegate.LJIIJ);
                    sb3.append("] -> ");
                    sb3.append(pairInvoke);
                    C19VL.LIZJ(StringBuilderCache.release(sb3), false);
                    visualSpeechSelectionDelegate.LIZ("reset");
                    visualSpeechSelectionDelegate.LJFF(iIntValue, iIntValue2);
                    visualSpeechSelectionDelegate.LJI();
                }
                Function0<Unit> function0 = VisualSpeechSelectionDelegate.this.LIZ.LJI;
                if (function0 != null) {
                    function0.invoke();
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS57S0100000_20(this, 110));
        textView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.19Vp
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LIZ("detach");
            }
        });
    }

    public final void LJFF(int i, int i2) {
        if (this.LJIIIZ == i && this.LJIIJ == i2) {
            return;
        }
        this.LJIIIZ = i;
        this.LJIIJ = i2;
        C21592119Vk c21592119Vk = this.LJI;
        c21592119Vk.LIZIZ = i;
        c21592119Vk.LIZ = i2;
        CharSequence text = this.LIZIZ.getText();
        Intrinsics.checkNotNull(text, "null cannot be cast to non-null type android.text.Spannable");
        this.LJI.LIZJ = FeedDescExternalKt.substringSafely(text, this.LJIIIZ, this.LJIIJ);
        this.LIZ.getClass();
    }
}
