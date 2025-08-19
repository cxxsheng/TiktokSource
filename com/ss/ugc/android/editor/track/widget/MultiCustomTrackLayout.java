package com.ss.ugc.android.editor.track.widget;

import X.C0SSA;
import X.C0ST4;
import X.C0ST7;
import X.C0ST8;
import X.C0STB;
import X.C0STD;
import X.C0STG;
import X.C0STI;
import X.C0SW1;
import X.C0SZI;
import X.C0SZJ;
import X.C0XNL;
import X.C501510Jes;
import X.C721270SAw;
import X.C725580SRl;
import X.C726000STb;
import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.editor.track.keyframe.FrameView;
import com.ss.ugc.android.editor.track.widget.ItemTrackLayout;
import com.ss.ugc.android.editor.track.widget.MultiTrackLayout;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class MultiCustomTrackLayout extends RelativeLayout {
    public final C0STG A;
    public final C0ST7 B;
    public final List<ItemTrackLayout> a;
    public final MultiCustomTrackLayout b;
    public final List<NLETrackSlot> c;
    public C0STD d;
    public int e;
    public final int f;
    public final ImageView g;
    public boolean h;
    public int i;
    public int j;
    public TrackStyle k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14170m;
    public double n;
    public int o;
    public Function0<Boolean> p;
    public Function0<Boolean> q;
    public final ValueAnimator r;
    public C0ST4 s;

    /* renamed from: t, reason: collision with root package name */
    public C0STI f14171t;
    public final int u;
    public final int v;
    public RoundImageView w;
    public ImageView x;
    public final Lazy y;
    public final C0STB z;

    public final void setSelectAgainToRoot(boolean z) {
    }

    public final int getMyScrollX() {
        return this.o;
    }

    public final double getScale() {
        return this.n;
    }

    public final int getSelectIndex() {
        return this.j;
    }

    public final TrackStyle getSelectedTrackStyle() {
        return this.k;
    }

    public final void LIZLLL() {
        C501510Jes.LIZIZ(0L, new ALambdaS848S0100000_17(this, 1404));
    }

    public final Bitmap getThumbnailMaskBitmap() {
        return (Bitmap) this.y.getValue();
    }

    public final NLETrackSlot getSelectedSegment() {
        if (LIZJ(this.j)) {
            return (NLETrackSlot) ((ArrayList) this.c).get(this.j);
        }
        return null;
    }

    private final int getSelectedIndex() {
        NLETrackSlot selectedSegment = getSelectedSegment();
        if (selectedSegment != null) {
            Iterator it = ((ArrayList) this.c).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (((NLENode) it.next()).getId() == selectedSegment.getId()) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public final void setDockerTopLevel(Function0<Boolean> function0) {
        this.p = function0;
    }

    public final void setLongClickEnable(boolean z) {
        this.l = z;
    }

    public final void setSlotClickEnable(boolean z) {
        this.f14170m = z;
    }

    public final void setMultiTrackListener(C0STD listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }

    public final void setPreviewFullScreen(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.q = function0;
    }

    public final void setSelectedTrackStyle(TrackStyle value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.k = value;
    }

    public final void setMuteIcon(boolean z) {
        Iterator<ItemTrackLayout> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().setMuteIcon(z);
        }
    }

    public final boolean LIZJ(int i) {
        if ((!this.c.isEmpty()) && (!this.a.isEmpty()) && i >= 0 && i < this.a.size()) {
            return true;
        }
        return false;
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.MultiCustomTrackLayout", "com_ss_ugc_android_editor_track_widget_MultiCustomTrackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setEpilogueEnable(boolean z) {
        ItemTrackLayout next;
        if (LIZJ(((ArrayList) this.a).size() - 2)) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(((ArrayList) r1).size() - 2)).setDrawMyTransitionOverlap(z);
            if (z) {
                Iterator<ItemTrackLayout> it = this.a.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next.D) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ItemTrackLayout itemTrackLayout = next;
                if (itemTrackLayout != null) {
                    itemTrackLayout.setEpilogueEnable(z);
                    if (this.k != TrackStyle.LINE) {
                        itemTrackLayout.LJFF(z);
                    }
                }
            }
        }
    }

    public final long LIZ(int i) {
        String strLJ;
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        NLEResourceNode nLEResourceNodeLIZIZ;
        NLETrackSlot nLETrackSlot = (NLETrackSlot) ((ArrayList) this.c).get(i - 1);
        NLESegmentTransition nLESegmentTransitionLJJJLL2 = nLETrackSlot.LJJJLL();
        if (nLESegmentTransitionLJJJLL2 == null || (nLEResourceNodeLIZIZ = nLESegmentTransitionLJJJLL2.LIZIZ()) == null || (strLJ = nLEResourceNodeLIZIZ.LJ()) == null) {
            strLJ = "";
        }
        long jLIZLLL = 0;
        if (!(!StringsKt__StringsKt.isBlank(strLJ)) || (nLESegmentTransitionLJJJLL = nLETrackSlot.LJJJLL()) == null || !nLESegmentTransitionLJJJLL.LIZJ()) {
            return 0L;
        }
        NLESegmentTransition nLESegmentTransitionLJJJLL3 = nLETrackSlot.LJJJLL();
        if (nLESegmentTransitionLJJJLL3 != null) {
            jLIZLLL = nLESegmentTransitionLJJJLL3.LIZLLL();
        }
        return jLIZLLL / 1000;
    }

    public final void LJFF(int i) {
        this.o = i;
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((ItemTrackLayout) it.next()).LJIILLIIL(i);
        }
        List<ItemTrackLayout> list = this.a;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ((ArrayList) list).iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((ItemTrackLayout) next).getStyle() != TrackStyle.NONE) {
                arrayList.add(next);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ItemTrackLayout itemTrackLayout = (ItemTrackLayout) it3.next();
            if (itemTrackLayout.e != TrackStyle.NONE) {
                FrameView frameView = itemTrackLayout.K;
                if (frameView.getVisibility() == 0 && frameView.b != null) {
                    frameView.invalidate();
                }
            }
        }
    }

    public final void setClipType(int i) {
        if (!LIZJ(i)) {
            return;
        }
        ((ItemTrackLayout) ((ArrayList) this.a).get(i)).LJIIIIZZ();
        Iterator<ItemTrackLayout> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJFF(true);
        }
        int i2 = i + 1;
        if (LIZJ(i2)) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(i2)).LJFF(false);
        }
        ((ItemTrackLayout) ((ArrayList) this.a).get(i)).LJFF(false);
        if (i > 0) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(i - 1)).setDrawMyTransitionOverlap(false);
        }
        if (i < ((ArrayList) this.a).size() - 1) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(i2)).setDrawPreTransitionOverlap(false);
        }
        this.k = TrackStyle.CLIP;
    }

    public final void setLineType(int i) throws Resources.NotFoundException {
        if (!LIZJ(i)) {
            return;
        }
        ItemTrackLayout itemTrackLayout = (ItemTrackLayout) ((ArrayList) this.a).get(i);
        int i2 = ItemTrackLayout.H0;
        itemTrackLayout.setLineType(false);
        Iterator<ItemTrackLayout> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJFF(true);
        }
        if (i > 0) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(i - 1)).setDrawMyTransitionOverlap(false);
        }
        if (i < ((ArrayList) this.a).size() - 1) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(i + 1)).setDrawPreTransitionOverlap(false);
        }
        this.k = TrackStyle.LINE;
    }

    public final void setNormalType(Integer num) throws Resources.NotFoundException {
        int selectedIndex;
        if (num != null) {
            selectedIndex = num.intValue();
        } else {
            selectedIndex = getSelectedIndex();
        }
        if (!LIZJ(selectedIndex)) {
            return;
        }
        ((ItemTrackLayout) ((ArrayList) this.a).get(selectedIndex)).LJIIL();
        if (selectedIndex > 0) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(selectedIndex - 1)).setDrawMyTransitionOverlap(true);
        }
        if (selectedIndex < ((ArrayList) this.a).size() - 1) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(selectedIndex + 1)).setDrawPreTransitionOverlap(true);
        }
        Iterator<ItemTrackLayout> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJFF(true);
        }
        this.k = TrackStyle.NONE;
    }

    public final void setScaleSize(double d) {
        int i;
        float fLIZ;
        this.n = d;
        Iterator it = ((ArrayList) this.a).iterator();
        float f = 0.0f;
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ItemTrackLayout itemTrackLayout = (ItemTrackLayout) next;
            itemTrackLayout.LJIILJJIL();
            if (i2 != 0) {
                ViewGroup.LayoutParams layoutParams = itemTrackLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                NLESegmentTransition nLESegmentTransitionLJJJLL = ((NLETrackSlot) ((ArrayList) this.c).get(i2 - 1)).LJJJLL();
                if (nLESegmentTransitionLJJJLL != null && nLESegmentTransitionLJJJLL.LIZJ()) {
                    if (i2 < 1) {
                        fLIZ = 0.0f;
                    } else {
                        fLIZ = LIZ(i2) * C726000STb.LIZIZ();
                    }
                    i = (int) (fLIZ + f);
                    f += fLIZ - i;
                } else {
                    i = 0;
                }
                marginLayoutParams.leftMargin = ((this.u * (-2)) - i) - (this.v * 2);
            }
            i2 = i3;
        }
    }

    public final void LIZIZ(List<? extends NLETrackSlot> segments) throws Resources.NotFoundException {
        float fLIZ;
        Intrinsics.checkNotNullParameter(segments, "segments");
        int i = 0;
        if (!this.h) {
            setClipChildren(false);
            this.h = true;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setPadding(((C0SW1.LIZJ(context) / 2) - this.u) - this.v, getPaddingTop(), 0, getPaddingBottom());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reload! size = ");
        sb.append(segments.size());
        C721270SAw.LJ("MultiCustomTrackLayout", StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
        ((ArrayList) this.c).clear();
        ((ArrayList) this.a).clear();
        ((ArrayList) this.c).addAll(segments);
        Iterator it = ((ArrayList) this.c).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NLETrackSlot nLETrackSlot = (NLETrackSlot) next;
            this.e++;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reload! index = ");
            sb2.append(i2);
            sb2.append(", segment = ");
            sb2.append(nLETrackSlot.toJsonString());
            C721270SAw.LJ("MultiCustomTrackLayout", StringBuilderCache.release(sb2));
            final ItemTrackLayout itemTrackLayout = new ItemTrackLayout(getContext());
            itemTrackLayout.setId(this.e);
            SceneContextHookUtil.setViewInvokePoint(itemTrackLayout, "com.ss.ugc.android.editor.track.widget.MultiCustomTrackLayout.reload()");
            itemTrackLayout.setShowTips(false);
            itemTrackLayout.setItemTrackCallback(this.B);
            itemTrackLayout.setScrollHandler(this.z);
            itemTrackLayout.setOnDragListener(new C0ST8(this, itemTrackLayout));
            itemTrackLayout.setIndex(i2);
            itemTrackLayout.setDockerTopLevel(this.p);
            ((ArrayList) this.a).add(itemTrackLayout);
            itemTrackLayout.setFrameViewCallback(new C0SZI() { // from class: X.0STF
                @Override // X.C0SZI
                public final int LJJIIZ() {
                    C0STD c0std = this.LIZ.d;
                    if (c0std != null) {
                        return c0std.LJJIIZ();
                    }
                    return 0;
                }

                @Override // X.C0SZK
                public final boolean LJJIFFI() {
                    C0STD c0std = this.LIZ.d;
                    if (c0std != null) {
                        c0std.LJJIFFI();
                        if (itemTrackLayout.getStyle() != TrackStyle.NONE) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }

                @Override // X.C0SZI
                public final boolean LJJIIZI() {
                    if (itemTrackLayout.getStyle() != TrackStyle.CLIP && itemTrackLayout.getStyle() != TrackStyle.LINE) {
                        return false;
                    }
                    return true;
                }
            });
            itemTrackLayout.setFrameSelectChangeListener(this.A);
            if (i2 != 0) {
                LIZ(i2);
            }
            C0STD c0std = this.d;
            if (c0std != null) {
                c0std.LJJIIZ();
            }
            itemTrackLayout.LJIIIZ(0L, nLETrackSlot);
            if (itemTrackLayout.getDuration() <= 1000) {
                TimonTransmit.android_view_View_post(itemTrackLayout, new Runnable() { // from class: X.0LgO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View rootView;
                        Activity activity;
                        ViewGroup viewGroup;
                        Context context2 = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C0SW1.LIZJ(context2);
                        ItemTrackLayout itemTrackLayout2 = itemTrackLayout;
                        Intrinsics.checkNotNullParameter(itemTrackLayout2, "<this>");
                        int[] iArr = new int[2];
                        int i4 = 0;
                        do {
                            iArr[i4] = 0;
                            i4++;
                        } while (i4 < 2);
                        Context context3 = itemTrackLayout2.getContext();
                        if (!(context3 instanceof Activity) || (activity = (Activity) context3) == null || (viewGroup = (ViewGroup) activity.findViewById(R.id.content)) == null || (rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) == null) {
                            rootView = itemTrackLayout2.getRootView();
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(rootView, iArr);
                        int[] iArr2 = new int[2];
                        int i5 = 0;
                        do {
                            iArr2[i5] = 0;
                            i5++;
                        } while (i5 < 2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(itemTrackLayout2, iArr2);
                        int[] iArr3 = new int[2];
                        int i6 = 0;
                        do {
                            iArr3[i6] = 0;
                            i6++;
                        } while (i6 < 2);
                        iArr3[0] = iArr2[0] - iArr[0];
                        iArr3[1] = iArr2[1] - iArr[1];
                        new Size(iArr3[0], iArr3[1]);
                    }
                });
            }
            i2 = i3;
        }
        C721270SAw.LJ("MultiCustomTrackLayout", "reload! layoutInitItem");
        Iterator it2 = ((ArrayList) this.a).iterator();
        float f = 0.0f;
        while (it2.hasNext()) {
            Object next2 = it2.next();
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ItemTrackLayout itemTrackLayout2 = (ItemTrackLayout) next2;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, getResources().getDimensionPixelSize(com.ss.android.ugc.aweme.R.dimen.__res_0x7f070ad7));
            if (i != 0) {
                layoutParams.addRule(1, ((View) ((ArrayList) this.a).get(i - 1)).getId());
                if (i < 1) {
                    fLIZ = 0.0f;
                } else {
                    fLIZ = LIZ(i) * C726000STb.LIZIZ();
                }
                int i5 = (int) (fLIZ + f);
                f += fLIZ - i5;
                layoutParams.leftMargin = ((this.u * (-2)) - (this.v * 2)) - i5;
                itemTrackLayout2.LJIIL();
            }
            this.b.addView(itemTrackLayout2, layoutParams);
            i = i4;
        }
        int i6 = this.j;
        if (LIZJ(i6)) {
            LJ(i6, this.k);
        }
        setEpilogueEnable(true);
    }

    public final void LJ(int i, TrackStyle style) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(style, "style");
        if (!LIZJ(i)) {
            return;
        }
        int i2 = this.j;
        if (i2 != i) {
            setNormalType(Integer.valueOf(i2));
        }
        int i3 = C725580SRl.LIZ[style.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                setClipType(i);
            }
        } else {
            setLineType(i);
        }
        this.j = i;
        C0STD c0std = this.d;
        if (c0std != null) {
            c0std.LLIIZ(getSelectedSegment(), style, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0STB] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0STG] */
    public MultiCustomTrackLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.b = this;
        this.c = new ArrayList();
        this.e = 1001;
        this.f = C0SW1.LIZJ(context);
        this.g = new ImageView(context);
        this.i = -1;
        this.j = -1;
        this.k = TrackStyle.NONE;
        MultiTrackLayout.LabelType labelType = MultiTrackLayout.LabelType.NONE;
        this.l = true;
        this.f14170m = true;
        this.n = 1.0d;
        AFLambdaS315S0000000_17.get$arr$(452);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        this.r = valueAnimatorOfFloat;
        this.u = getResources().getDimensionPixelSize(com.ss.android.ugc.aweme.R.dimen.__res_0x7f070ad6);
        this.v = getResources().getDimensionPixelSize(com.ss.android.ugc.aweme.R.dimen.__res_0x7f070ada);
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 753));
        this.z = new C0SSA() { // from class: X.0STB
            @Override // X.C0SSA
            public final void H(int i) {
            }

            @Override // X.C0SSA
            public final void LJJJLIIL(long j) {
            }

            @Override // X.C0SSA
            public final void setFingerStopListener(Function1<? super Integer, Unit> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.C0SSA
            public final void setOnBlankClickListener(View.OnClickListener onClickListener) {
            }

            @Override // X.C0SSA
            public final void setOnScrollStateChangeListener(InterfaceC727780SZx interfaceC727780SZx) {
            }

            @Override // X.C0SSA
            public final void setSacleGestureDetector(C2312451FWu c2312451FWu) {
            }

            @Override // X.C0SSA
            public final void setTimelineScale(float f) {
            }

            @Override // X.C0SSA
            public final void w(int i) {
            }

            @Override // X.C0SSA
            public final void LJLL(int i) {
                C0STD c0std = this.a.d;
                if (c0std != null) {
                    c0std.LJLL(i);
                }
            }

            @Override // X.C0SSA
            public final void LJJJ(int i, int i2, boolean z, boolean z2, boolean z3) {
                C0STD c0std = this.a.d;
                if (c0std != null) {
                    c0std.LJJJ(i, i2, z, z2, z3);
                }
            }
        };
        this.A = new C0SZJ() { // from class: X.0STG
            @Override // X.C0SZJ
            public final void LIZIZ() {
                C0STD c0std = this.LIZ.d;
                if (c0std != null) {
                    c0std.LLIIIILZ();
                }
            }

            @Override // X.C0SZJ
            public final void LIZ(long j) {
                C0STD c0std = this.LIZ.d;
                if (c0std != null) {
                    c0std.LLLLILI(j);
                }
            }

            @Override // X.C0SZJ
            public final void LIZJ(String frameId) {
                Intrinsics.checkNotNullParameter(frameId, "frameId");
                C0STD c0std = this.LIZ.d;
                if (c0std != null) {
                    c0std.LLLFZ(frameId);
                }
            }
        };
        this.B = new C0ST7(this);
    }
}
