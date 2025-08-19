package com.ss.ugc.android.editor.track.fuctiontrack;

import X.C0SSB;
import X.C0SSS;
import X.C0STV;
import X.C0STW;
import X.C0STX;
import X.C0STY;
import X.C0STZ;
import X.C0SUB;
import X.C0SUF;
import X.C0SUM;
import X.C0SVF;
import X.C0SVI;
import X.C0SW1;
import X.C721270SAw;
import X.C726000STb;
import X.C726090STk;
import X.C726720SVv;
import X.InterfaceC725820SSj;
import X.InterfaceC725990STa;
import Y.ACListenerS41S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.track.fuctiontrack.audio.ADVEditorAddAudioText;
import com.ss.ugc.android.editor.track.widget.EditScroller;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class TrackGroup extends EditScroller {
    public static final int P = C0SW1.LIZ(2.0f);
    public static final int Q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00E5F6");
    public static int R;
    public long A;
    public boolean B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public boolean F;
    public boolean G;
    public Animator H;
    public InterfaceC725990STa I;

    /* renamed from: J, reason: collision with root package name */
    public C0SSB f14147J;
    public Function1<? super View, Unit> K;
    public Function1<? super NLETrackSlot, Unit> L;
    public Function0<Unit> M;
    public Function0<Unit> N;

    /* renamed from: O, reason: collision with root package name */
    public View.OnClickListener f14148O;
    public final Paint i;
    public InterfaceC725820SSj j;
    public final C0STY k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final View f14149m;
    public final View n;
    public final View o;
    public int p;
    public long q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f14150t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final Map<NLETrackSlot, C0SSS> x;
    public long y;
    public long z;

    @Override // com.ss.ugc.android.editor.track.widget.EditScroller
    public final void LIZ(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
    }

    public final View.OnClickListener getBlankClickListener$davinci_editor_trackpanel_release() {
        return this.f14148O;
    }

    public final C0SSB getCallback() {
        return this.f14147J;
    }

    public final boolean getCanMoveOutOfMainVideo$davinci_editor_trackpanel_release() {
        return this.u;
    }

    public final boolean getCanMoveOutOfVideos$davinci_editor_trackpanel_release() {
        return this.v;
    }

    public final long getClipMinDuration$davinci_editor_trackpanel_release() {
        return this.q;
    }

    public final int getItemHeight$davinci_editor_trackpanel_release() {
        return this.r;
    }

    public final int getItemMargin$davinci_editor_trackpanel_release() {
        return this.s;
    }

    public final long getMainVideoDuration() {
        return this.y;
    }

    public final int getMaxTrackNum$davinci_editor_trackpanel_release() {
        return this.f14150t;
    }

    public final C0STY getNullAudioTrack$davinci_editor_trackpanel_release() {
        return this.k;
    }

    public final Function1<NLETrackSlot, Unit> getOnAudioCollectionTrackClick() {
        return this.L;
    }

    public final Function0<Unit> getOnAudioSlotDragBegin() {
        return this.M;
    }

    public final Function0<Unit> getOnAudioSlotDragEnd() {
        return this.N;
    }

    public final Function1<View, Unit> getOnClickNullAudioTrack() {
        return this.K;
    }

    public final View getPlaceHolderView$davinci_editor_trackpanel_release() {
        return this.l;
    }

    public final View getPlugInLine$davinci_editor_trackpanel_release() {
        return this.f14149m;
    }

    public final View getSegmentDragDecorateView$davinci_editor_trackpanel_release() {
        return this.o;
    }

    public final int getTrackCount() {
        return this.p;
    }

    public final InterfaceC725820SSj getTrackGroupActionListener() {
        return this.j;
    }

    public final View getTrackGroupDragMask$davinci_editor_trackpanel_release() {
        return this.n;
    }

    public final TrackStyle getSelectSegmentStyle() {
        return getClipHelper().LJIJJ;
    }

    private final int getNullAudioTrackMinWidth() {
        return ((Number) this.E.getValue()).intValue();
    }

    private final C0STZ getScrollHelper() {
        return (C0STZ) this.D.getValue();
    }

    public final C0STV getClipHelper() {
        return (C0STV) this.C.getValue();
    }

    public final float getMainVideoLength$davinci_editor_trackpanel_release() {
        return this.y * getTimelineScale();
    }

    public final float getVideosLength$davinci_editor_trackpanel_release() {
        return this.A * getTimelineScale();
    }

    static {
        C726720SVv.LIZ();
    }

    private final int getNullAudioTrackCanvasWidth() {
        return ((int) Math.rint(this.y * C726000STb.LIZIZ())) + getNullAudioTrackMinWidth();
    }

    private final int getNullAudioTrackWidth() {
        int iRint = (int) Math.rint((this.y - this.z) * C726000STb.LIZIZ());
        if (iRint <= getNullAudioTrackMinWidth()) {
            return getNullAudioTrackMinWidth();
        }
        return iRint;
    }

    public final void LJII() {
        this.l.setTranslationX(0.0f);
        this.l.setTranslationY(0.0f);
        this.l.setVisibility(8);
    }

    public final void LJIIIIZZ() {
        this.f14149m.setTranslationX(0.0f);
        this.f14149m.setTranslationY(0.0f);
        this.f14149m.setVisibility(8);
    }

    private final int getDesireHeight() {
        int i;
        if (this.k.getVisibility() == 0) {
            i = this.p + 1;
        } else {
            i = this.p;
        }
        InterfaceC725990STa interfaceC725990STa = this.I;
        if (interfaceC725990STa != null) {
            return interfaceC725990STa.LIZJ(i);
        }
        return (i * (this.r + this.s)) + getPaddingTop();
    }

    @Override // android.view.View
    public final void computeScroll() {
        C0STZ scrollHelper = getScrollHelper();
        if (scrollHelper.LJIIIIZZ.computeScrollOffset()) {
            TrackGroup trackGroup = scrollHelper.LIZ;
            trackGroup.LIZJ(trackGroup.getScrollX(), scrollHelper.LJIIIIZZ.getCurrY(), false, false, false);
            scrollHelper.LIZ.postInvalidateOnAnimation();
        }
    }

    @Override // com.ss.ugc.android.editor.track.widget.EditScroller
    public int getMaxScrollY() {
        int desireHeight;
        if (this.w) {
            desireHeight = ((getDesireHeight() - getPaddingBottom()) - getMeasuredHeight()) + this.r;
        } else {
            desireHeight = ((getDesireHeight() - getPaddingTop()) - getPaddingBottom()) - getMeasuredHeight();
        }
        if (desireHeight < 0) {
            return 0;
        }
        return desireHeight;
    }

    private final Pair<Integer, Integer> getNullAudioTrackTopBottom() {
        int iIntValue;
        Map<NLETrackSlot, C0SSS> map = this.x;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((C0SSS) it2.next()).LIZ));
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.maxOrNull((Iterable) arrayList2);
        if (num == null) {
            iIntValue = 0;
        } else {
            iIntValue = num.intValue() + 1;
        }
        int paddingTop = (iIntValue * (this.r + this.s)) + getPaddingTop();
        return TuplesKt.to(Integer.valueOf(paddingTop), Integer.valueOf(this.r + paddingTop));
    }

    public final void setCallback(C0SSB c0ssb) {
        this.f14147J = c0ssb;
    }

    public final void setClipMinDuration$davinci_editor_trackpanel_release(long j) {
        this.q = j;
    }

    public final void setMainVideoDuration(long j) {
        this.y = j;
    }

    public final void setOnAudioCollectionTrackClick(Function1<? super NLETrackSlot, Unit> function1) {
        this.L = function1;
    }

    public final void setOnAudioSlotDragBegin(Function0<Unit> function0) {
        this.M = function0;
    }

    public final void setOnAudioSlotDragEnd(Function0<Unit> function0) {
        this.N = function0;
    }

    @Override // com.ss.ugc.android.editor.track.widget.EditScroller
    public void setOnBlankClickListener$davinci_editor_trackpanel_release(View.OnClickListener onClickListener) {
        this.f14148O = onClickListener;
    }

    public final void setOnClickNullAudioTrack(Function1<? super View, Unit> function1) {
        this.K = function1;
    }

    public final void setTrackGroupActionListener(InterfaceC725820SSj interfaceC725820SSj) {
        this.j = interfaceC725820SSj;
    }

    public final void setVideosDuration(long j) {
        this.A = j;
    }

    public final void LJ(boolean z) {
        getScrollHelper().LJIIJ = z;
    }

    public final int LJI(int i) {
        return View.MeasureSpec.makeMeasureSpec(i, 1073741824);
    }

    public final void setMoveTouchEdge(boolean z) {
        if (this.B != z) {
            if (z) {
                C726090STk.LIZIZ(this);
            }
            this.B = z;
            invalidate();
        }
    }

    public final void setSelectSegmentStyle(TrackStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        C0STV clipHelper = getClipHelper();
        clipHelper.getClass();
        clipHelper.LJIJJ = style;
        clipHelper.LIZ.invalidate();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup$setupHolderTouchHandler$dragListener$1] */
    public final void setupHolderTouchHandler(final C0STW holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(holder.getView(), new C0SVF(new C0SVI(holder) { // from class: com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup$setupHolderTouchHandler$dragListener$1
            public final C0STX LIZ;
            public final /* synthetic */ C0STW LIZJ;

            @Override // X.C0SVI
            public final void LIZIZ() {
                C0SSB c0ssbLIZLLL;
                TrackGroup trackGroup = this.LIZIZ;
                int i = TrackGroup.P;
                trackGroup.getClipHelper().LJIIIIZZ(false);
                Animator animator = this.LIZIZ.H;
                if (animator != null) {
                    animator.cancel();
                }
                TrackGroup trackGroup2 = this.LIZIZ;
                C0STX c0stx = this.LIZ;
                Map<NLETrackSlot, C0SSS> paramsMap = trackGroup2.x;
                c0stx.getClass();
                Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
                c0stx.LIZ.requestDisallowInterceptTouchEvent(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c0stx.LIZ, c0stx.LJIILIIL);
                C726090STk.LIZIZ(c0stx.LIZLLL);
                c0stx.LJI.setVisibility(0);
                c0stx.LJI.bringToFront();
                c0stx.LJ.bringToFront();
                c0stx.LJFF.bringToFront();
                c0stx.LIZLLL.bringToFront();
                c0stx.LJII.bringToFront();
                c0stx.LIZIZ.setDragging(true);
                c0stx.LIZIZ.setDrawDivider(false);
                for (Map.Entry entry : ((LinkedHashMap) paramsMap).entrySet()) {
                    NLETrackSlot nLETrackSlot = (NLETrackSlot) entry.getKey();
                    if (((C0SSS) entry.getValue()).LIZIZ == c0stx.LIZIZ) {
                        c0stx.LJIJ = nLETrackSlot;
                    }
                }
                for (int paddingTop = c0stx.LIZ.getPaddingTop(); paddingTop < c0stx.LIZLLL.getTop(); paddingTop += c0stx.LIZ.getItemHeight$davinci_editor_trackpanel_release() + c0stx.LIZ.getItemMargin$davinci_editor_trackpanel_release()) {
                    c0stx.LJIILJJIL++;
                }
                c0stx.LJIILLIIL = c0stx.LJIILJJIL;
                c0stx.LJIILL = c0stx.LIZIZ.LIZIZ();
                c0stx.LJIIL = HorizontallyState.NULL;
                NLETrackSlot nLETrackSlot2 = c0stx.LJIJ;
                if (nLETrackSlot2 != null && (c0ssbLIZLLL = c0stx.LIZLLL()) != null) {
                    c0ssbLIZLLL.LJI(nLETrackSlot2);
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c0stx.LIZLLL, (Property<View, Float>) View.ALPHA, 1.0f, 0.7f);
                objectAnimatorOfFloat.setDuration(50L);
                objectAnimatorOfFloat.start();
                Intrinsics.checkNotNull(objectAnimatorOfFloat);
                trackGroup2.H = objectAnimatorOfFloat;
                InterfaceC725990STa interfaceC725990STa = this.LIZIZ.I;
                if (interfaceC725990STa != null) {
                    interfaceC725990STa.LJIIL();
                }
                this.LIZIZ.G = true;
                this.LIZJ.setDragging(true);
                TrackGroup trackGroup3 = this.LIZIZ;
                C0STW c0stw = this.LIZJ;
                trackGroup3.getClass();
                View view = c0stw.getView();
                View view2 = trackGroup3.l;
                view2.setBackground(view2.getContext().getDrawable(c0stw.LJI()));
                view2.setVisibility(0);
                view2.setZ(0.0f);
                view2.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                TrackGroup trackGroup4 = this.LIZIZ;
                C0STW c0stw2 = this.LIZJ;
                trackGroup4.getClass();
                View view3 = c0stw2.getView();
                int i2 = (int) (C0SUB.LIZIZ + (C0SUB.LIZ / 2));
                View view4 = trackGroup4.o;
                view4.setVisibility(0);
                view4.layout(view3.getLeft() - i2, view3.getTop() - i2, view3.getRight() + i2, view3.getBottom() + i2);
                Function0<Unit> onAudioSlotDragBegin = this.LIZIZ.getOnAudioSlotDragBegin();
                if (onAudioSlotDragBegin != null) {
                    onAudioSlotDragBegin.invoke();
                }
            }

            @Override // X.C0SVI
            public final void LIZ() {
                Animator animator;
                int trackCount;
                Function0<Unit> onAudioSlotDragEnd = this.LIZIZ.getOnAudioSlotDragEnd();
                if (onAudioSlotDragEnd != null) {
                    onAudioSlotDragEnd.invoke();
                }
                Animator animator2 = this.LIZIZ.H;
                if (animator2 != null) {
                    animator2.cancel();
                }
                final TrackGroup trackGroup = this.LIZIZ;
                final C0STX c0stx = this.LIZ;
                Function6<Integer, Integer, NLETrackSlot, Long, Long, Boolean, Unit> function6 = new Function6<Integer, Integer, NLETrackSlot, Long, Long, Boolean, Unit>() { // from class: com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup$setupHolderTouchHandler$dragListener$1$endDrag$1
                    {
                        super(6);
                    }

                    @Override // kotlin.jvm.functions.Function6
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, NLETrackSlot nLETrackSlot, Long l, Long l2, Boolean bool) {
                        int iIntValue = num.intValue();
                        int iIntValue2 = num2.intValue();
                        NLETrackSlot segment = nLETrackSlot;
                        long jLongValue = l.longValue();
                        long jLongValue2 = l2.longValue();
                        boolean zBooleanValue = bool.booleanValue();
                        Intrinsics.checkNotNullParameter(segment, "segment");
                        long scrollX = (long) (trackGroup.getScrollX() / trackGroup.getTimelineScale());
                        InterfaceC725990STa interfaceC725990STa = trackGroup.I;
                        if (interfaceC725990STa != null) {
                            interfaceC725990STa.LIZLLL(iIntValue, iIntValue2, jLongValue, scrollX, jLongValue2, segment, zBooleanValue);
                        }
                        return Unit.INSTANCE;
                    }
                };
                ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(this.LIZIZ, 1396);
                c0stx.getClass();
                c0stx.LJ(HorizontallyState.NULL);
                c0stx.LIZIZ.setDragging(false);
                c0stx.LIZIZ.setDrawDivider(true);
                c0stx.LIZ.setMoveTouchEdge(false);
                aLambdaS848S0100000_17.invoke();
                NLETrackSlot nLETrackSlot = c0stx.LJIJ;
                if (!c0stx.LJIIZILJ && nLETrackSlot != null) {
                    long j = 0;
                    if (C0SUM.LIZ(c0stx.LJ) && !C0SUM.LIZ(c0stx.LJFF)) {
                        c0stx.LIZLLL.layout(c0stx.LJ.getLeft(), c0stx.LJ.getTop(), c0stx.LJ.getRight(), c0stx.LJ.getBottom());
                        c0stx.LIZLLL.setTranslationY(0.0f);
                        c0stx.LIZLLL.setTranslationX(0.0f);
                        int left = c0stx.LJ.getLeft();
                        int i = TrackGroup.P;
                        long jCeil = (long) Math.ceil((left - TrackGroup.R) / C726000STb.LIZIZ());
                        if (jCeil >= 0) {
                            j = jCeil;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fromTrackIndex: ");
                        sb.append(c0stx.LJIILJJIL);
                        sb.append(", toTrackIndex: ");
                        sb.append(c0stx.LJIILLIIL);
                        sb.append(", start: ");
                        sb.append(j);
                        C721270SAw.LJ("TrackDragHelper", StringBuilderCache.release(sb));
                        function6.invoke(Integer.valueOf(c0stx.LJIILJJIL), Integer.valueOf(c0stx.LJIILLIIL), nLETrackSlot, Long.valueOf(j), Long.valueOf(((long) Math.floor((c0stx.LJ.getRight() - TrackGroup.R) / C726000STb.LIZIZ())) - j), Boolean.FALSE);
                    } else if (!C0SUM.LIZ(c0stx.LJ) && C0SUM.LIZ(c0stx.LJFF)) {
                        int left2 = (int) (c0stx.LIZLLL.getLeft() + c0stx.LJIIIIZZ);
                        int i2 = TrackGroup.P;
                        long jLIZIZ = (long) ((left2 - TrackGroup.R) / C726000STb.LIZIZ());
                        if (jLIZIZ >= 0) {
                            j = jLIZIZ;
                        }
                        long right = (long) ((((int) (c0stx.LIZLLL.getRight() + c0stx.LJIIIIZZ)) - TrackGroup.R) / C726000STb.LIZIZ());
                        if (right > c0stx.LIZ.getMainVideoDuration()) {
                            right = c0stx.LIZ.getMainVideoDuration();
                        }
                        if (c0stx.LJIILLIIL < c0stx.LIZ.getTrackCount()) {
                            if (c0stx.LJIIJ > 0.0f) {
                                trackCount = c0stx.LJIILLIIL + 1;
                            } else {
                                trackCount = c0stx.LJIILLIIL;
                            }
                        } else {
                            trackCount = c0stx.LIZ.getTrackCount();
                        }
                        function6.invoke(Integer.valueOf(c0stx.LJIILJJIL), Integer.valueOf(trackCount), nLETrackSlot, Long.valueOf(j), Long.valueOf(right - j), Boolean.TRUE);
                    }
                    Animator animatorOfFloat = ObjectAnimator.ofFloat(c0stx.LIZLLL, (Property<View, Float>) View.ALPHA, 0.7f, 1.0f);
                    Intrinsics.checkNotNullExpressionValue(animatorOfFloat, "ofFloat(...)");
                    animator = animatorOfFloat;
                } else {
                    c0stx.LIZIZ.LJ(c0stx.LJIILL);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(ObjectAnimator.ofFloat(c0stx.LIZLLL, (Property<View, Float>) View.ALPHA, 0.7f, 1.0f), ObjectAnimator.ofFloat(c0stx.LIZLLL, (Property<View, Float>) View.TRANSLATION_X, c0stx.LJIIIIZZ, 0.0f), ObjectAnimator.ofFloat(c0stx.LIZLLL, (Property<View, Float>) View.TRANSLATION_Y, c0stx.LJIIJ, 0.0f));
                    animator = animatorSet;
                }
                animator.setDuration(100L);
                TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.0SU5
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c0stx.LIZLLL.setAlpha(1.0f);
                        c0stx.LIZLLL.setTranslationX(0.0f);
                        c0stx.LIZLLL.setTranslationY(0.0f);
                    }
                });
                animator.start();
                c0stx.LJIIIIZZ = 0.0f;
                c0stx.LJIIIZ = 0.0f;
                c0stx.LJIIJ = 0.0f;
                c0stx.LJIIJJI = 0.0f;
                c0stx.LJIILJJIL = 0;
                c0stx.LIZ.requestDisallowInterceptTouchEvent(false);
                trackGroup.H = animator;
                this.LIZIZ.G = false;
                this.LIZJ.setDragging(false);
                this.LIZIZ.getTrackGroupDragMask$davinci_editor_trackpanel_release().setVisibility(8);
                TrackGroup trackGroup2 = this.LIZIZ;
                trackGroup2.o.setTranslationX(0.0f);
                trackGroup2.o.setTranslationY(0.0f);
                trackGroup2.o.setVisibility(8);
                this.LIZIZ.LJII();
                this.LIZIZ.LJIIIIZZ();
                this.LIZIZ.getClipHelper().LJIIIZ(this.LIZJ, this.LIZIZ.x);
            }

            {
                this.LIZJ = holder;
                this.LIZ = new C0STX(this.LIZIZ, holder, new ALambdaS848S0100000_17(this.LIZIZ, 1395));
            }

            @Override // X.C0SVI
            public final void LIZJ(float f, float f2, float f3, float f4) {
                HorizontallyState horizontallyState;
                long duration;
                long duration2;
                HorizontallyState horizontallyState2;
                C0SSB c0ssbLIZLLL;
                int iLIZ;
                int paddingTop;
                C0STX c0stx = this.LIZ;
                Map<NLETrackSlot, C0SSS> paramsMap = this.LIZIZ.x;
                c0stx.getClass();
                Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
                c0stx.LJIIJ += f4;
                float f5 = c0stx.LJIIJJI + f3;
                c0stx.LJIIJJI = f5;
                if (f5 - c0stx.LJIIIZ > 0.0f) {
                    horizontallyState = HorizontallyState.RIGHT;
                } else {
                    horizontallyState = HorizontallyState.LEFT;
                }
                c0stx.LJIIL = horizontallyState;
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c0stx.LIZ);
                int measuredWidth = c0stx.LIZ.getMeasuredWidth();
                int i = c0stx.LJIILIIL[0];
                int i2 = C0SUF.LIZ;
                if (f > (measuredWidth + i) - i2) {
                    horizontallyState2 = HorizontallyState.RIGHT;
                } else if (f < i + i2) {
                    horizontallyState2 = HorizontallyState.LEFT;
                } else {
                    float fLIZIZ = c0stx.LJIIJJI - c0stx.LJIIIZ;
                    int i3 = TrackGroup.P;
                    float f6 = TrackGroup.R;
                    long left = (long) (((c0stx.LIZLLL.getLeft() + c0stx.LJIIJJI) - f6) / C726000STb.LIZIZ());
                    NLETrackSlot nLETrackSlot = c0stx.LJIJ;
                    if (nLETrackSlot != null) {
                        duration = nLETrackSlot.getDuration();
                    } else {
                        duration = 0;
                    }
                    long j = 1000;
                    long j2 = (duration / j) + left;
                    long left2 = (long) (((c0stx.LIZLLL.getLeft() + c0stx.LJIIIZ) - f6) / C726000STb.LIZIZ());
                    NLETrackSlot nLETrackSlot2 = c0stx.LJIJ;
                    if (nLETrackSlot2 != null) {
                        duration2 = nLETrackSlot2.getDuration();
                    } else {
                        duration2 = 0;
                    }
                    long j3 = left2 + (duration2 / j);
                    NLETrackSlot nLETrackSlot3 = c0stx.LJIJ;
                    if (nLETrackSlot3 != null && (c0ssbLIZLLL = c0stx.LIZLLL()) != null) {
                        long jLongValue = Long.valueOf(c0ssbLIZLLL.LIZLLL(nLETrackSlot3, c0stx.LJIIL, left, j2, left2, j3)).longValue();
                        if (jLongValue != Long.MIN_VALUE) {
                            fLIZIZ = jLongValue * C726000STb.LIZIZ();
                            if (fLIZIZ != 0.0f) {
                                C726090STk.LIZJ(c0stx.LIZ);
                            }
                        }
                    }
                    c0stx.LJIIIZ += fLIZIZ;
                    c0stx.LJFF();
                    horizontallyState2 = HorizontallyState.NULL;
                }
                c0stx.LJ(horizontallyState2);
                int maxTrackNum$davinci_editor_trackpanel_release = c0stx.LJIILJJIL;
                float itemHeight$davinci_editor_trackpanel_release = c0stx.LJIIJ;
                if (itemHeight$davinci_editor_trackpanel_release >= 0.0f) {
                    if (itemHeight$davinci_editor_trackpanel_release > 0.0f) {
                        while (itemHeight$davinci_editor_trackpanel_release > 0.0f) {
                            if (itemHeight$davinci_editor_trackpanel_release >= ((c0stx.LIZ.getItemHeight$davinci_editor_trackpanel_release() * 2.0f) / 3.0f) + c0stx.LIZ.getItemMargin$davinci_editor_trackpanel_release()) {
                                maxTrackNum$davinci_editor_trackpanel_release++;
                            }
                            itemHeight$davinci_editor_trackpanel_release -= c0stx.LIZ.getItemHeight$davinci_editor_trackpanel_release() + c0stx.LIZ.getItemMargin$davinci_editor_trackpanel_release();
                        }
                    }
                } else {
                    while (itemHeight$davinci_editor_trackpanel_release < 0.0f) {
                        if (itemHeight$davinci_editor_trackpanel_release <= (-(((c0stx.LIZ.getItemHeight$davinci_editor_trackpanel_release() * 2.0f) / 3.0f) + c0stx.LIZ.getItemMargin$davinci_editor_trackpanel_release()))) {
                            maxTrackNum$davinci_editor_trackpanel_release--;
                        }
                        itemHeight$davinci_editor_trackpanel_release += c0stx.LIZ.getItemHeight$davinci_editor_trackpanel_release() + c0stx.LIZ.getItemMargin$davinci_editor_trackpanel_release();
                    }
                }
                int i4 = -1;
                if (maxTrackNum$davinci_editor_trackpanel_release >= c0stx.LIZ.getMaxTrackNum$davinci_editor_trackpanel_release()) {
                    maxTrackNum$davinci_editor_trackpanel_release = c0stx.LIZ.getMaxTrackNum$davinci_editor_trackpanel_release() - 1;
                }
                int trackCount = c0stx.LIZ.getTrackCount();
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (trackCount <= maxTrackNum$davinci_editor_trackpanel_release) {
                    if (c0stx.LJIILLIIL != trackCount && jUptimeMillis - c0stx.LJIJI >= 500) {
                        c0stx.LJIJI = jUptimeMillis;
                        c0stx.LJIILLIIL = trackCount;
                        iLIZ = c0stx.LIZ(trackCount, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                    } else {
                        iLIZ = 0;
                    }
                } else {
                    if (maxTrackNum$davinci_editor_trackpanel_release < 0) {
                        maxTrackNum$davinci_editor_trackpanel_release = 0;
                    }
                    iLIZ = c0stx.LIZ(maxTrackNum$davinci_editor_trackpanel_release, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                    if (iLIZ != 0) {
                        if (jUptimeMillis - c0stx.LJIJI < 500) {
                            iLIZ = 0;
                        } else {
                            c0stx.LJIJI = jUptimeMillis;
                            c0stx.LJIILLIIL = maxTrackNum$davinci_editor_trackpanel_release;
                        }
                    } else {
                        c0stx.LJIILLIIL = maxTrackNum$davinci_editor_trackpanel_release;
                    }
                }
                c0stx.LJIIJ += iLIZ;
                C0SSB c0ssbLIZLLL2 = c0stx.LIZLLL();
                if (c0ssbLIZLLL2 != null) {
                    c0ssbLIZLLL2.LJII(c0stx.LIZ, 0, iLIZ, true);
                }
                float bottom = c0stx.LJIIJ;
                if (c0stx.LIZ.getNullAudioTrack$davinci_editor_trackpanel_release().getVisibility() == 0) {
                    paddingTop = c0stx.LIZ.getNullAudioTrack$davinci_editor_trackpanel_release().getBottom();
                } else {
                    ArrayList arrayList = new ArrayList(paramsMap.size());
                    Iterator it = ((LinkedHashMap) paramsMap).entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Map.Entry) it.next()).getValue());
                    }
                    Iterator it2 = arrayList.iterator();
                    if (it2.hasNext()) {
                        int i5 = ((C0SSS) it2.next()).LIZ;
                        while (it2.hasNext()) {
                            int i6 = ((C0SSS) it2.next()).LIZ;
                            if (i5 < i6) {
                                i5 = i6;
                            }
                        }
                        paddingTop = c0stx.LIZ.getPaddingTop() + ((i5 + 1) * (c0stx.LIZ.getItemHeight$davinci_editor_trackpanel_release() + c0stx.LIZ.getItemMargin$davinci_editor_trackpanel_release())) + c0stx.LIZ.getItemHeight$davinci_editor_trackpanel_release();
                    } else {
                        throw new NoSuchElementException();
                    }
                }
                C721270SAw.LJ("TrackDragHelper", "drag: lowestTrackBottomLine: " + paddingTop);
                int i7 = (int) bottom;
                if (c0stx.LIZLLL.getTop() + i7 <= 0) {
                    bottom = -c0stx.LIZLLL.getTop();
                } else if (c0stx.LIZLLL.getBottom() + i7 >= paddingTop) {
                    bottom = paddingTop - c0stx.LIZLLL.getBottom();
                }
                c0stx.LJIIJ = bottom;
                C721270SAw.LJ("TrackDragHelper", "drag: dragY: " + c0stx.LJIIJ);
                c0stx.LIZLLL.setTranslationY(c0stx.LJIIJ);
                c0stx.LJII.setTranslationY(c0stx.LJIIJ);
                int i8 = c0stx.LJIILLIIL;
                if (i8 < trackCount) {
                    int i9 = i8 - c0stx.LJIILJJIL;
                    float f7 = c0stx.LJIIJ;
                    int itemHeight$davinci_editor_trackpanel_release2 = c0stx.LIZ.getItemHeight$davinci_editor_trackpanel_release();
                    int itemMargin$davinci_editor_trackpanel_release = c0stx.LIZ.getItemMargin$davinci_editor_trackpanel_release();
                    int i10 = itemHeight$davinci_editor_trackpanel_release2 + itemMargin$davinci_editor_trackpanel_release;
                    if (f7 >= 0.0f) {
                        i4 = 1;
                    }
                    float f8 = i4;
                    float f9 = itemHeight$davinci_editor_trackpanel_release2;
                    float f10 = 0.33333334f * f9 * f8;
                    float f11 = f8 * ((f9 * 0.6666667f) + itemMargin$davinci_editor_trackpanel_release);
                    if (f7 >= 0.0f) {
                        float f12 = i9 * i10;
                        float f13 = f10 + f12;
                        if (f7 <= f11 + f12 && f13 <= f7) {
                            c0stx.LIZ.LJII();
                            c0stx.LIZJ();
                            return;
                        } else {
                            c0stx.LIZ.LJIIIIZZ();
                            c0stx.LIZIZ(f2, paramsMap);
                            return;
                        }
                    }
                    float f14 = i9 * i10;
                    float f15 = f11 + f14;
                    if (f7 <= f10 + f14 && f15 <= f7) {
                        c0stx.LIZ.LJII();
                        c0stx.LIZJ();
                    } else if (c0stx.LJIILLIIL == 0 && (c0stx.LIZLLL.getTop() + ((int) c0stx.LJIIJ) <= 0 || f7 < f15)) {
                        c0stx.LIZ.LJII();
                        c0stx.LIZJ();
                    } else {
                        c0stx.LIZ.LJIIIIZZ();
                        c0stx.LIZIZ(f2, paramsMap);
                    }
                }
            }
        }, new Function1<Float, Unit>() { // from class: com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup$setupHolderTouchHandler$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Float r6) {
                /*
                    r5 = this;
                    java.lang.Number r6 = (java.lang.Number) r6
                    r6.floatValue()
                    com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r1 = r5.this$0
                    X.0STW r4 = r3
                    r1.getClass()
                    java.lang.String r0 = "holder"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    boolean r0 = r4 instanceof com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemHolder
                    if (r0 == 0) goto L83
                    java.util.Map<com.bytedance.ies.nle.editor_jni.NLETrackSlot, X.0SSS> r0 = r1.x
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.util.Set r0 = r0.entrySet()
                    java.util.Iterator r3 = r0.iterator()
                    r2 = 0
                L22:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L44
                    java.lang.Object r0 = r3.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r1 = r0.getKey()
                    com.bytedance.ies.nle.editor_jni.NLETrackSlot r1 = (com.bytedance.ies.nle.editor_jni.NLETrackSlot) r1
                    java.lang.Object r0 = r0.getValue()
                    X.0SSS r0 = (X.C0SSS) r0
                    X.0STW r0 = r0.LIZIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
                    if (r0 == 0) goto L22
                    r2 = r1
                    goto L22
                L44:
                    if (r2 == 0) goto L83
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                    boolean r0 = X.C0SKQ.LIZ(r2)
                    if (r0 == 0) goto L83
                    com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r4 = r5.this$0
                    java.util.Map<com.bytedance.ies.nle.editor_jni.NLETrackSlot, X.0SSS> r0 = r4.x
                    X.0STW r3 = r3
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.util.Set r0 = r0.entrySet()
                    java.util.Iterator r2 = r0.iterator()
                L5f:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L92
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r1 = r0.getKey()
                    java.lang.Object r0 = r0.getValue()
                    X.0SSS r0 = (X.C0SSS) r0
                    X.0STW r0 = r0.LIZIZ
                    if (r0 != r3) goto L5f
                    kotlin.jvm.functions.Function1 r0 = r4.getOnAudioCollectionTrackClick()
                    if (r0 == 0) goto L5f
                    r0.invoke(r1)
                    goto L5f
                L83:
                    com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r5.this$0
                    X.0STV r2 = r0.getClipHelper()
                    X.0STW r1 = r3
                    com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r5.this$0
                    java.util.Map<com.bytedance.ies.nle.editor_jni.NLETrackSlot, X.0SSS> r0 = r0.x
                    r2.LJIIIZ(r1, r0)
                L92:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup$setupHolderTouchHandler$1$1.invoke(java.lang.Object):java.lang.Object");
            }
        }));
    }

    public final int LJFF(NLETrackSlot nLETrackSlot) {
        int i = -1;
        for (Map.Entry entry : ((LinkedHashMap) this.x).entrySet()) {
            NLENode nLENode = (NLENode) entry.getKey();
            C0SSS c0sss = (C0SSS) entry.getValue();
            if (nLETrackSlot.getId() == nLENode.getId()) {
                i = c0sss.LIZ;
            }
        }
        return i;
    }

    public final void LJIIJJI(int i) {
        C0STZ scrollHelper = getScrollHelper();
        if (i == 0) {
            scrollHelper.getClass();
        } else {
            scrollHelper.LJIIIIZZ.startScroll(scrollHelper.LIZ.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(scrollHelper.LIZ), 0, i);
            scrollHelper.LIZ.postInvalidateOnAnimation();
        }
    }

    public final void LJIIIZ(int i) {
        int paddingTop;
        int paddingTop2;
        if (i >= 0 && ((paddingTop2 = (paddingTop = (getPaddingTop() + (i * (this.r + this.s))) - ((int) (C0SUB.LIZ + C0SUB.LIZIZ))) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) < 0 || (paddingTop2 = (((paddingTop + this.r) + this.s) - getMeasuredHeight()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) > 0)) {
            LJIIJJI(paddingTop2);
        } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > getMaxScrollY()) {
            LJIIJJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - getMaxScrollY());
        }
    }

    @Override // com.ss.ugc.android.editor.track.widget.EditScroller
    public void setTimelineScale(float f) {
        if (getTimelineScale() != f) {
            super.setTimelineScale(f);
            Iterator it = ((LinkedHashMap) this.x).values().iterator();
            while (it.hasNext()) {
                ((C0SSS) it.next()).LIZIZ.setTimelineScale(f);
            }
            requestLayout();
            C0STV clipHelper = getClipHelper();
            Map<NLETrackSlot, C0SSS> trackParamsMap = this.x;
            clipHelper.getClass();
            Intrinsics.checkNotNullParameter(trackParamsMap, "trackParamsMap");
            Pair<? extends NLETrackSlot, C0SSS> pair = clipHelper.LJJIIJZLJL;
            if (pair != null) {
                clipHelper.LJIILIIL(trackParamsMap, pair);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            X.0STV r5 = r6.getClipHelper()
            int r1 = r6.getScrollX()
            int r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r6)
            r5.getClass()
            r3 = 1
            if (r7 == 0) goto L8b
            int r0 = r7.getAction()
            if (r0 != 0) goto L8b
            float r2 = r7.getX()
            float r0 = (float) r1
            float r2 = r2 + r0
            float r1 = r7.getY()
            float r0 = (float) r4
            float r1 = r1 + r0
            android.graphics.RectF r0 = r5.LJIJJLI
            boolean r0 = r0.contains(r2, r1)
            if (r0 != 0) goto L34
            android.graphics.RectF r0 = r5.LJIL
            boolean r0 = r0.contains(r2, r1)
            if (r0 == 0) goto L8b
        L34:
            r0 = 1
        L35:
            r6.F = r0
            if (r0 != 0) goto L70
            if (r7 == 0) goto L89
            boolean r0 = r6.G
            if (r0 != 0) goto L89
            X.0STZ r4 = r6.getScrollHelper()
            r4.getClass()
            int r1 = r7.getAction()
            if (r1 == 0) goto L7b
            r0 = 2
            if (r1 != r0) goto L6a
            float r2 = r7.getY()
            float r0 = r4.LIZIZ
            float r2 = r2 - r0
            int r0 = r4.LJ
            float r1 = (float) r0
            float r0 = java.lang.Math.abs(r2)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L6a
            com.ss.ugc.android.editor.track.widget.ScrollState r0 = com.ss.ugc.android.editor.track.widget.ScrollState.DRAGGING
            r4.LIZLLL = r0
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r4.LIZ
            r0.requestDisallowInterceptTouchEvent(r3)
        L6a:
            com.ss.ugc.android.editor.track.widget.ScrollState r1 = r4.LIZLLL
            com.ss.ugc.android.editor.track.widget.ScrollState r0 = com.ss.ugc.android.editor.track.widget.ScrollState.DRAGGING
            if (r1 != r0) goto L89
        L70:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto Lac
            boolean r5 = r0.booleanValue()
            goto L8d
        L7b:
            float r0 = r7.getY()
            r4.LIZIZ = r0
            r4.LIZJ = r0
            android.widget.OverScroller r0 = r4.LJIIIIZZ
            r0.abortAnimation()
            goto L6a
        L89:
            r3 = 0
            goto L70
        L8b:
            r0 = 0
            goto L35
        L8d:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L9f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto Lab
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L9f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto Lab
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L9f
            return r5
        L9f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.u.a.ed.tr.fuc.TrackGroup"
            java.lang.String r0 = "com_ss_ugc_android_editor_track_fuctiontrack_TrackGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lab:
            return r5
        Lac:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setAdapter(InterfaceC725990STa interfaceC725990STa) {
        boolean zLJ;
        boolean zLJI;
        int itemHeight;
        int iLJIILIIL;
        long jLJIIJ;
        if (Intrinsics.areEqual(this.I, interfaceC725990STa)) {
            return;
        }
        this.I = interfaceC725990STa;
        ((LinkedHashMap) this.x).clear();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, new ACListenerS41S0100000_3(this, 440));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.n, new View.OnTouchListener() { // from class: X.0SUQ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        addView(this.k);
        addView(this.l);
        addView(this.f14149m);
        addView(this.n);
        addView(this.o);
        int iLJFF = 0;
        setScrollY(0);
        if (interfaceC725990STa != null) {
            zLJ = interfaceC725990STa.LJ();
        } else {
            zLJ = false;
        }
        this.u = zLJ;
        if (interfaceC725990STa != null) {
            zLJI = interfaceC725990STa.LJI();
        } else {
            zLJI = false;
        }
        this.v = zLJI;
        if (interfaceC725990STa != null) {
            itemHeight = interfaceC725990STa.getItemHeight();
        } else {
            itemHeight = 0;
        }
        this.r = itemHeight;
        if (interfaceC725990STa != null) {
            iLJIILIIL = interfaceC725990STa.LJIILIIL();
        } else {
            iLJIILIIL = 0;
        }
        this.s = iLJIILIIL;
        if (interfaceC725990STa != null) {
            iLJFF = interfaceC725990STa.LJFF();
        }
        this.f14150t = iLJFF;
        if (interfaceC725990STa != null) {
            jLJIIJ = interfaceC725990STa.LJIIJ();
        } else {
            jLJIIJ = 100;
        }
        this.q = jLJIIJ;
        ViewCompat.setTranslationZ(this.k, -1.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C0SSS second;
        C0STW c0stw;
        Pair<? extends NLETrackSlot, C0SSS> pair;
        NLETrackSlot first;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.k.getVisibility() == 0) {
            float fRint = R + ((float) Math.rint(this.z * C726000STb.LIZIZ()));
            float nullAudioTrackWidth = getNullAudioTrackWidth() + fRint;
            if (nullAudioTrackWidth - fRint <= getNullAudioTrackMinWidth()) {
                nullAudioTrackWidth = ((float) Math.rint(this.y * C726000STb.LIZIZ())) + R;
                fRint = nullAudioTrackWidth - getNullAudioTrackMinWidth();
            }
            C0STY c0sty = this.k;
            float fIntValue = getNullAudioTrackTopBottom().getFirst().intValue();
            float fIntValue2 = getNullAudioTrackTopBottom().getSecond().intValue();
            int i = R;
            c0sty.getClass();
            float f = i;
            c0sty.e = fRint - f;
            c0sty.f = nullAudioTrackWidth - f;
            float f2 = c0sty.c;
            canvas.drawRoundRect(fRint, fIntValue, nullAudioTrackWidth, fIntValue2, f2, f2, c0sty.a);
            Drawable drawable = c0sty.d;
            if (drawable != null) {
                int i2 = (int) fRint;
                drawable.setBounds(C0SW1.LIZ(4.0f) + i2, (int) (C0SW1.LIZ(8.0f) + fIntValue), C0SW1.LIZ(20.0f) + i2, (int) (C0SW1.LIZ(24.0f) + fIntValue));
                c0sty.d.draw(canvas);
                String string = c0sty.getContext().getString(((Number) ADVEditorAddAudioText.LIZ.getValue()).intValue());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                canvas.drawText(string, i2 + C0SW1.LIZ(22.0f), fIntValue + C0SW1.LIZ(20.0f), c0sty.b);
            }
        }
        super.dispatchDraw(canvas);
        C0STV clipHelper = getClipHelper();
        clipHelper.getClass();
        Pair<? extends NLETrackSlot, C0SSS> pair2 = clipHelper.LJJIIJZLJL;
        if (pair2 != null && (second = pair2.getSecond()) != null && (c0stw = second.LIZIZ) != null && (pair = clipHelper.LJJIIJZLJL) != null && (first = pair.getFirst()) != null) {
            clipHelper.LJIILJJIL.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF0F0F0F"));
            View view = c0stw.getView();
            canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), clipHelper.LJIILJJIL);
            float fLJIIJJI = ((first.LJIIJJI() / 1000) * clipHelper.LIZ.getTimelineScale()) + R;
            RectF rectF = clipHelper.LJIJJLI;
            float f3 = rectF.right;
            float f4 = C0SUB.LIZIZ;
            float f5 = f3 + f4;
            float f6 = rectF.top + f4;
            float f7 = C0SUB.LIZ;
            float f8 = clipHelper.LJIL.left - f4;
            c0stw.LJIIIIZZ(canvas, f5, f6 + f7, f8, (rectF.bottom - f4) - f7, f5 - fLJIIJJI, f8 - fLJIIJJI);
            TrackStyle trackStyle = clipHelper.LJIJJ;
            if (trackStyle == TrackStyle.CLIP) {
                clipHelper.LJIILJJIL.setColor(clipHelper.LJIILL);
                RectF rectF2 = clipHelper.LJIJJLI;
                float f9 = f7 / 2.0f;
                float f10 = rectF2.top + f9;
                canvas.drawLine(rectF2.right, f10, clipHelper.LJIL.left, f10, clipHelper.LJIILJJIL);
                RectF rectF3 = clipHelper.LJIJJLI;
                float f11 = rectF3.bottom - f9;
                canvas.drawLine(rectF3.right, f11, clipHelper.LJIL.left, f11, clipHelper.LJIILJJIL);
                canvas.drawBitmap(clipHelper.LIZJ, clipHelper.LJ, clipHelper.LJIJJLI, (Paint) null);
                canvas.drawBitmap(clipHelper.LIZLLL, clipHelper.LJ, clipHelper.LJIL, (Paint) null);
            } else if (trackStyle == TrackStyle.LINE) {
                clipHelper.LJIILJJIL.setColor(clipHelper.LJIILL);
                clipHelper.LJIILLIIL.reset();
                Path path = clipHelper.LJIILLIIL;
                RectF rectF4 = clipHelper.LJIJJLI;
                float f12 = f7 / 2;
                path.addRoundRect(rectF4.right - f12, rectF4.top + f12, clipHelper.LJIL.left + f12, rectF4.bottom - f12, C0SW1.LIZ(4.0f), C0SW1.LIZ(4.0f), Path.Direction.CCW);
                canvas.drawPath(clipHelper.LJIILLIIL, clipHelper.LJIIZILJ);
            }
        }
        InterfaceC725990STa interfaceC725990STa = this.I;
        if (interfaceC725990STa != null) {
            interfaceC725990STa.LJIIJJI(canvas);
        }
        if (this.B) {
            float desireHeight = getDesireHeight() - (P / 2.0f);
            canvas.drawLine(0.0f, desireHeight, getDesireMaxScrollX() + (R * 2), desireHeight, this.i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00aa  */
    @Override // com.ss.ugc.android.editor.track.widget.EditScroller, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r21) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackGroup(Context context, AttributeSet attributeSet) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.i = paint;
        this.k = new C0STY(context);
        View view = new View(context);
        this.l = view;
        View view2 = new View(context);
        this.f14149m = view2;
        View view3 = new View(context);
        this.n = view3;
        View view4 = new View(context);
        this.o = view4;
        setPadding(0, getPaddingTop(), 0, getPaddingBottom());
        setClickable(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(P);
        paint.setColor(Q);
        paint.setAntiAlias(true);
        view.setVisibility(8);
        Integer num = ThemeStore.LJIIJ().LJII;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            iIntValue = num.intValue();
        } else {
            iIntValue = R.drawable.__res_0x7f084c53;
        }
        view2.setBackground(AppCompatResources.getDrawable(context, iIntValue));
        view2.setVisibility(8);
        Integer num2 = ThemeStore.LJIIJ().LJIIJ;
        if (num2 != null) {
            Intrinsics.checkNotNull(num2);
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = R.drawable.__res_0x7f0817c4;
        }
        view3.setBackground(context.getDrawable(iIntValue2));
        view3.setVisibility(8);
        Integer num3 = ThemeStore.LJIIJ().LJIIIZ;
        if (num3 != null) {
            Intrinsics.checkNotNull(num3);
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = R.drawable.__res_0x7f0817c2;
        }
        view4.setBackground(context.getDrawable(iIntValue3));
        view4.setVisibility(8);
        C726720SVv.LIZ();
        this.q = 100L;
        this.x = new LinkedHashMap();
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(context, this, 137));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1394));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(446));
    }

    @Override // com.ss.ugc.android.editor.track.widget.EditScroller, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(FrameLayout.getDefaultSize(getSuggestedMinimumWidth(), i), FrameLayout.getDefaultSize(getSuggestedMinimumHeight(), i2));
        for (Map.Entry entry : ((LinkedHashMap) this.x).entrySet()) {
            NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) entry.getKey();
            ((C0SSS) entry.getValue()).LIZIZ.getView().measure(LJI((int) Math.rint(((nLETimeSpaceNode.LIZLLL() - nLETimeSpaceNode.LJ()) / 1000) * C726000STb.LIZIZ())), LJI(this.r));
        }
        if (this.k.getVisibility() == 0) {
            this.k.measure(LJI(getNullAudioTrackCanvasWidth()), LJI(this.r));
        }
        this.n.measure(LJI(getWidth()), LJI(getHeight()));
    }

    @Override // com.ss.ugc.android.editor.track.widget.EditScroller, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        InterfaceC725990STa interfaceC725990STa = this.I;
        if (interfaceC725990STa != null) {
            interfaceC725990STa.onScrollChanged();
        }
        Iterator it = ((LinkedHashMap) this.x).values().iterator();
        while (it.hasNext()) {
            ((C0SSS) it.next()).LIZIZ.LIZ(getScrollX());
        }
        this.z = (long) Math.ceil(getScrollX() / C726000STb.LIZIZ());
    }

    public static int LJIIJ(TrackGroup trackGroup, NLETrackSlot slot, TrackStyle style, int i) {
        NLETrackSlot first;
        C0SSS second;
        if ((i & 4) != 0) {
            style = TrackStyle.LINE;
        }
        trackGroup.getClass();
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(style, "style");
        int iLJFF = trackGroup.LJFF(slot);
        if (iLJFF != -1) {
            C0STV clipHelper = trackGroup.getClipHelper();
            Map<NLETrackSlot, C0SSS> trackParamsMap = trackGroup.x;
            clipHelper.getClass();
            Intrinsics.checkNotNullParameter(trackParamsMap, "trackParamsMap");
            LinkedHashMap linkedHashMap = (LinkedHashMap) trackParamsMap;
            Iterator it = linkedHashMap.entrySet().iterator();
            while (true) {
                first = null;
                c0stw = null;
                C0STW c0stw = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                NLENode nLENode = (NLENode) entry.getKey();
                C0SSS c0sss = (C0SSS) entry.getValue();
                if (Intrinsics.areEqual(nLENode, slot) || nLENode.getId() == slot.getId()) {
                    Pair<? extends NLETrackSlot, C0SSS> pair = clipHelper.LJJIIJZLJL;
                    if (pair != null && (second = pair.getSecond()) != null) {
                        c0stw = second.LIZIZ;
                    }
                    C0STV.LJII(c0sss.LIZIZ, c0stw);
                    clipHelper.LJIIL(new Pair<>(nLENode, c0sss));
                    clipHelper.LJIJJ = style;
                }
            }
            Pair<? extends NLETrackSlot, C0SSS> pair2 = clipHelper.LJJIIJZLJL;
            if (pair2 != null) {
                clipHelper.LJIILIIL(linkedHashMap, pair2);
            }
            InterfaceC725820SSj trackGroupActionListener = clipHelper.LIZ.getTrackGroupActionListener();
            if (trackGroupActionListener != null) {
                Pair<? extends NLETrackSlot, C0SSS> pair3 = clipHelper.LJJIIJZLJL;
                if (pair3 != null) {
                    first = pair3.getFirst();
                }
                trackGroupActionListener.LJFF(first, clipHelper.LJIJJ, false);
            }
            clipHelper.LIZ.invalidate();
            trackGroup.LJIIIZ(iLJFF);
        }
        return iLJFF;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = R;
        for (Map.Entry entry : ((LinkedHashMap) this.x).entrySet()) {
            NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) entry.getKey();
            C0SSS c0sss = (C0SSS) entry.getValue();
            int paddingTop = getPaddingTop();
            int i6 = c0sss.LIZ;
            int i7 = this.r;
            int i8 = paddingTop + (i6 * (this.s + i7));
            View view = c0sss.LIZIZ.getView();
            int iRint = ((int) Math.rint((nLETimeSpaceNode.LJ() / 1000) * C726000STb.LIZIZ())) + i5;
            view.layout(iRint, i8, view.getMeasuredWidth() + iRint, i7 + i8);
        }
        if (this.k.getVisibility() == 0) {
            C0STY c0sty = this.k;
            c0sty.layout(i5, getNullAudioTrackTopBottom().getFirst().intValue(), c0sty.getMeasuredWidth() + i5, getNullAudioTrackTopBottom().getSecond().intValue());
        }
        this.n.layout(0, 0, (i5 * 2) + ((int) Math.rint(this.y * C726000STb.LIZIZ())), Math.max(getDesireHeight(), getMeasuredHeight()));
    }
}
