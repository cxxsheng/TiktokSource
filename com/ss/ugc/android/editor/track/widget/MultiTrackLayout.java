package com.ss.ugc.android.editor.track.widget;

import X.C0SO6;
import X.C0SSA;
import X.C0ST4;
import X.C0ST5;
import X.C0ST6;
import X.C0STC;
import X.C0STD;
import X.C0STH;
import X.C0STI;
import X.C0SW1;
import X.C0SZI;
import X.C0SZJ;
import X.C0XNL;
import X.C1463905hS;
import X.C501510Jes;
import X.C721270SAw;
import X.C725570SRk;
import X.C726000STb;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import com.ss.ugc.android.editor.track.TrackItemDisplayStyle;
import com.ss.ugc.android.editor.track.keyframe.FrameView;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS162S0101000_17;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class MultiTrackLayout extends RelativeLayout {
    public boolean A;
    public int B;
    public boolean C;
    public final C0STC D;
    public final C0STH E;
    public final C0ST5 F;
    public final List<ItemTrackLayout> a;
    public final MultiTrackLayout b;
    public final List<NLETrackSlot> c;
    public NLETrack d;
    public C0STD e;
    public int f;
    public final int g;
    public final ImageView h;
    public boolean i;
    public TrackItemDisplayStyle j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public TrackStyle f14172m;
    public boolean n;
    public boolean o;
    public double p;
    public int q;
    public Function0<Boolean> r;
    public final ValueAnimator s;

    /* renamed from: t, reason: collision with root package name */
    public C0ST4 f14173t;
    public C0STI u;
    public final int v;
    public final int w;
    public RoundImageView x;
    public ImageView y;
    public final Lazy z;

    public final TrackItemDisplayStyle getCurTrackItemDisplayStyle() {
        return this.j;
    }

    public final int getMyScrollX() {
        return this.q;
    }

    public final double getScale() {
        return this.p;
    }

    public final int getSelectIndex() {
        return this.l;
    }

    public final TrackStyle getSelectedTrackStyle() {
        return this.f14172m;
    }

    public final int getVideoMargin() {
        return this.w;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LabelType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LabelType[] $VALUES;
        public static final LabelType ADJUST;
        public static final LabelType ANIM;
        public static final LabelType BEAUTY;
        public static final LabelType FILTER;
        public static final LabelType NONE;

        public static EnumEntries<LabelType> getEntries() {
            return $ENTRIES;
        }

        public static LabelType[] values() {
            return (LabelType[]) $VALUES.clone();
        }

        static {
            LabelType labelType = new LabelType("NONE", 0);
            NONE = labelType;
            LabelType labelType2 = new LabelType("BEAUTY", 1);
            BEAUTY = labelType2;
            LabelType labelType3 = new LabelType("FILTER", 2);
            FILTER = labelType3;
            LabelType labelType4 = new LabelType("ADJUST", 3);
            ADJUST = labelType4;
            LabelType labelType5 = new LabelType("ANIM", 4);
            ANIM = labelType5;
            LabelType[] labelTypeArr = {labelType, labelType2, labelType3, labelType4, labelType5};
            $VALUES = labelTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(labelTypeArr);
        }

        public static LabelType valueOf(String str) {
            return (LabelType) Enum.valueOf(LabelType.class, str);
        }

        public LabelType(String str, int i) {
        }
    }

    public final int getItemSize() {
        return ((ArrayList) this.a).size();
    }

    public final Bitmap getThumbnailMaskBitmap() {
        return (Bitmap) this.z.getValue();
    }

    public final NLETrackSlot getSelectedSegment() {
        if (LIZIZ(this.l)) {
            return (NLETrackSlot) ((ArrayList) this.c).get(this.l);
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

    public final void LIZJ() {
        List<ItemTrackLayout> list = this.a;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((ItemTrackLayout) next).getStyle() != TrackStyle.NONE) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ItemTrackLayout itemTrackLayout = (ItemTrackLayout) it2.next();
            if (itemTrackLayout.e != TrackStyle.NONE) {
                FrameView frameView = itemTrackLayout.K;
                if (frameView.getVisibility() == 0 && frameView.b != null) {
                    frameView.invalidate();
                }
            }
        }
    }

    public final void setDockerTopLevel(Function0<Boolean> function0) {
        this.r = function0;
    }

    public final void setLongClickEnable(boolean z) {
        this.n = z;
    }

    public final void setSlotClickEnable(boolean z) {
        this.o = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setMultiTrackListener(C0STD listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
    }

    public final void setSelectedTrackStyle(TrackStyle value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f14172m = value;
    }

    public final void LIZLLL(int i) {
        C501510Jes.LIZIZ(0L, new ALambdaS162S0101000_17(i, this, 7));
    }

    public final boolean LIZIZ(int i) {
        if ((!this.c.isEmpty()) && (!this.a.isEmpty()) && i >= 0 && i < this.a.size()) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.mul42", "com_ss_ugc_android_editor_track_widget_MultiTrackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.mul42", "com_ss_ugc_android_editor_track_widget_MultiTrackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSelectSlotStyle(TrackStyle style) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(style, "style");
        int i = this.l;
        if (!LIZIZ(i)) {
            return;
        }
        int i2 = C725570SRk.LIZIZ[style.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    setNormalType(Integer.valueOf(i));
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            setClipType(i);
            return;
        }
        setLineType(i);
    }

    private final void setEpilogueEnable(boolean z) {
        ItemTrackLayout next;
        if (LIZIZ(((ArrayList) this.a).size() - 2)) {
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
                    if (this.f14172m != TrackStyle.LINE) {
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
        int i2 = i - 1;
        long jLIZLLL = 0;
        if (!LIZIZ(i2)) {
            return 0L;
        }
        NLETrackSlot nLETrackSlot = (NLETrackSlot) ((ArrayList) this.c).get(i2);
        NLESegmentTransition nLESegmentTransitionLJJJLL2 = nLETrackSlot.LJJJLL();
        if (nLESegmentTransitionLJJJLL2 == null || (nLEResourceNodeLIZIZ = nLESegmentTransitionLJJJLL2.LIZIZ()) == null || (strLJ = nLEResourceNodeLIZIZ.LJ()) == null) {
            strLJ = "";
        }
        if (!(!StringsKt__StringsKt.isBlank(strLJ)) || (nLESegmentTransitionLJJJLL = nLETrackSlot.LJJJLL()) == null || !nLESegmentTransitionLJJJLL.LIZJ()) {
            return 0L;
        }
        NLESegmentTransition nLESegmentTransitionLJJJLL3 = nLETrackSlot.LJJJLL();
        if (nLESegmentTransitionLJJJLL3 != null) {
            jLIZLLL = nLESegmentTransitionLJJJLL3.LIZLLL();
        }
        return jLIZLLL / 1000;
    }

    public final void setClipType(int i) {
        if (!LIZIZ(i)) {
            return;
        }
        ((ItemTrackLayout) ((ArrayList) this.a).get(i)).LJIIIIZZ();
        HashMap<String, Object> map = C0SO6.LIZ;
        if (((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_ACCESSIBILITY, Boolean.FALSE)).booleanValue()) {
            ((View) ((ArrayList) this.a).get(i)).setSelected(true);
            View view = (View) ((ArrayList) this.a).get(i);
            C1463905hS.LIZ(view, view.getContext().getString(R.string.__res_0x7f117a95));
        }
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((ItemTrackLayout) it.next()).LJFF(true);
        }
        int i2 = i + 1;
        if (LIZIZ(i2)) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(i2)).LJFF(false);
        }
        ((ItemTrackLayout) ((ArrayList) this.a).get(i)).LJFF(false);
        if (i > 0) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(i - 1)).setDrawMyTransitionOverlap(false);
        }
        if (i < ((ArrayList) this.a).size() - 1) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(i2)).setDrawPreTransitionOverlap(false);
        }
        this.f14172m = TrackStyle.CLIP;
    }

    public final void setLineType(int i) throws Resources.NotFoundException {
        boolean z;
        if (!LIZIZ(i)) {
            return;
        }
        ItemTrackLayout itemTrackLayout = (ItemTrackLayout) ((ArrayList) this.a).get(i);
        int i2 = C725570SRk.LIZ[this.j.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                z = false;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            z = true;
        }
        itemTrackLayout.setLineType(z);
        HashMap<String, Object> map = C0SO6.LIZ;
        if (((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_ACCESSIBILITY, Boolean.FALSE)).booleanValue()) {
            ((View) ((ArrayList) this.a).get(i)).setSelected(true);
        }
        if (this.j != TrackItemDisplayStyle.FIXED_WIDTH) {
            Iterator it = ((ArrayList) this.a).iterator();
            while (it.hasNext()) {
                ((ItemTrackLayout) it.next()).LJFF(true);
            }
        }
        if (i > 0) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(i - 1)).setDrawMyTransitionOverlap(false);
        }
        if (i < ((ArrayList) this.a).size() - 1) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(i + 1)).setDrawPreTransitionOverlap(false);
        }
        this.f14172m = TrackStyle.LINE;
    }

    public final void setNormalType(Integer num) throws Resources.NotFoundException {
        int selectedIndex;
        if (num != null) {
            selectedIndex = num.intValue();
        } else {
            selectedIndex = getSelectedIndex();
        }
        if (!LIZIZ(selectedIndex)) {
            return;
        }
        ((ItemTrackLayout) ((ArrayList) this.a).get(selectedIndex)).LJIIL();
        HashMap<String, Object> map = C0SO6.LIZ;
        if (((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_ACCESSIBILITY, Boolean.FALSE)).booleanValue()) {
            ((View) ((ArrayList) this.a).get(selectedIndex)).setSelected(false);
        }
        if (selectedIndex > 0) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(selectedIndex - 1)).setDrawMyTransitionOverlap(true);
        }
        if (selectedIndex < ((ArrayList) this.a).size() - 1) {
            ((ItemTrackLayout) ((ArrayList) this.a).get(selectedIndex + 1)).setDrawPreTransitionOverlap(true);
        }
        if (this.j != TrackItemDisplayStyle.FIXED_WIDTH) {
            Iterator it = ((ArrayList) this.a).iterator();
            while (it.hasNext()) {
                ((ItemTrackLayout) it.next()).LJFF(true);
            }
        }
        this.f14172m = TrackStyle.NONE;
    }

    public final void setScaleSize(double d) {
        int i;
        float fLIZ;
        this.p = d;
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
                if (nLESegmentTransitionLJJJLL != null && nLESegmentTransitionLJJJLL.LIZJ() && 1 != 0) {
                    if (i2 < 1) {
                        fLIZ = 0.0f;
                    } else {
                        fLIZ = LIZ(i2) * C726000STb.LIZIZ();
                    }
                    i = (int) (fLIZ + f);
                    f += fLIZ - i;
                    ImageView transition = itemTrackLayout.getTransition();
                    if (transition != null) {
                        ViewGroup.LayoutParams layoutParams2 = transition.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginStart((int) (((this.v + this.w) + (fLIZ / 2)) - (getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ad9) / 2)));
                    }
                } else {
                    i = 0;
                }
                marginLayoutParams.leftMargin = ((this.v * (-2)) - i) - (this.w * 2);
            }
            i2 = i3;
        }
    }

    public final void LJFF(int i, TrackStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        if (!LIZIZ(i)) {
            return;
        }
        int i2 = this.l;
        if (i2 != i) {
            setNormalType(Integer.valueOf(i2));
        }
        int i3 = C725570SRk.LIZIZ[style.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                setClipType(i);
            }
        } else {
            setLineType(i);
        }
        this.l = i;
        C0STD c0std = this.e;
        if (c0std != null) {
            c0std.LLIIZ(getSelectedSegment(), this.f14172m, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0STC] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0STH] */
    public MultiTrackLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.b = this;
        this.c = new ArrayList();
        this.f = 1001;
        this.g = C0SW1.LIZJ(context);
        this.h = new ImageView(context);
        this.j = TrackItemDisplayStyle.DURATION_DEPENDENT_WIDTH;
        this.k = -1;
        this.l = -1;
        this.f14172m = TrackStyle.NONE;
        this.n = true;
        this.o = true;
        this.p = 1.0d;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        this.s = valueAnimatorOfFloat;
        this.v = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ad6);
        this.w = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ada);
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 754));
        this.A = true;
        this.C = true;
        this.D = new C0SSA() { // from class: X.0STC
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
                C0STD c0std = this.a.e;
                if (c0std != null) {
                    c0std.LJLL(i);
                }
            }

            @Override // X.C0SSA
            public final void LJJJ(int i, int i2, boolean z, boolean z2, boolean z3) {
                C0STD c0std = this.a.e;
                if (c0std != null) {
                    c0std.LJJJ(i, i2, z, z2, z3);
                }
            }
        };
        this.E = new C0SZJ() { // from class: X.0STH
            @Override // X.C0SZJ
            public final void LIZIZ() {
                C0STD c0std = this.LIZ.e;
                if (c0std != null) {
                    c0std.LLIIIILZ();
                }
            }

            @Override // X.C0SZJ
            public final void LIZ(long j) {
                C0STD c0std = this.LIZ.e;
                if (c0std != null) {
                    c0std.LLLLILI(j);
                }
            }

            @Override // X.C0SZJ
            public final void LIZJ(String frameId) {
                Intrinsics.checkNotNullParameter(frameId, "frameId");
                C0STD c0std = this.LIZ.e;
                if (c0std != null) {
                    c0std.LLLFZ(frameId);
                }
            }
        };
        this.F = new C0ST5(this);
    }

    public final void LJ(NLETrack nLETrack, List<? extends NLETrackSlot> list) {
        float fLIZ;
        boolean z;
        int iIntValue;
        long jLIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZJ = ((C0SW1.LIZJ(context) / 2) - this.v) - this.w;
        this.B = iLIZJ;
        setPadding(iLIZJ, getPaddingTop(), 0, getPaddingBottom());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reload! size = ");
        sb.append(list.size());
        C721270SAw.LIZIZ("MultiTrackLayout", StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
        ((ArrayList) this.c).clear();
        ((ArrayList) this.a).clear();
        ((ArrayList) this.c).addAll(list);
        this.d = nLETrack;
        Iterator it = ((ArrayList) this.c).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final NLETrackSlot nLETrackSlot = (NLETrackSlot) next;
            this.f++;
            final ItemTrackLayout itemTrackLayout = new ItemTrackLayout(getContext());
            itemTrackLayout.setId(this.f);
            SceneContextHookUtil.setViewInvokePoint(itemTrackLayout, "com.ss.ugc.android.editor.track.widget.MultiTrackLayout.reload()");
            itemTrackLayout.setItemTrackCallback(this.F);
            itemTrackLayout.setScrollHandler(this.D);
            itemTrackLayout.setOnDragListener(new C0ST6(this, itemTrackLayout));
            itemTrackLayout.setIndex(i);
            itemTrackLayout.setDockerTopLevel(this.r);
            itemTrackLayout.setEnableDragMode(this.C);
            HashMap<String, Object> map = C0SO6.LIZ;
            if (((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_ACCESSIBILITY, Boolean.FALSE)).booleanValue()) {
                ViewCompat.setAccessibilityDelegate(itemTrackLayout.LIZ(R.id.jkc), new AccessibilityDelegateCompat() { // from class: X.0LyH
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        info.setHintText(this.a.getContext().getString(R.string.__res_0x7f1154e2));
                        info.setFocusable(true);
                        info.setContentDescription(this.a.getContext().getString(R.string.__res_0x7f11330e, Integer.valueOf(itemTrackLayout.getIndex() + 1), Float.valueOf(nLETrackSlot.getDuration() / 1000000)));
                    }
                });
            }
            ((ArrayList) this.a).add(itemTrackLayout);
            itemTrackLayout.setFrameViewCallback(new C0SZI() { // from class: X.0STE
                @Override // X.C0SZI
                public final int LJJIIZ() {
                    C0STD c0std = this.LIZ.e;
                    if (c0std != null) {
                        return c0std.LJJIIZ();
                    }
                    return 0;
                }

                @Override // X.C0SZK
                public final boolean LJJIFFI() {
                    C0STD c0std = this.LIZ.e;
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
            itemTrackLayout.setFrameSelectChangeListener(this.E);
            if (i != 0) {
                jLIZ = LIZ(i);
            } else {
                jLIZ = 0;
            }
            C0STD c0std = this.e;
            if (c0std != null) {
                c0std.LJJIIZ();
            }
            itemTrackLayout.LJIIIZ(jLIZ, nLETrackSlot);
            i = i2;
        }
        C721270SAw.LJ("MultiTrackLayout", "reload! layoutInitItem");
        Iterator it2 = ((ArrayList) this.a).iterator();
        float f = 0.0f;
        int i3 = 0;
        while (it2.hasNext()) {
            Object next2 = it2.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ItemTrackLayout itemTrackLayout2 = (ItemTrackLayout) next2;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ad7));
            if (i3 != 0) {
                itemTrackLayout2.setStartDivider(true);
                if (i3 < ((ArrayList) this.a).size() - 1) {
                    itemTrackLayout2.setEndDivider(true);
                }
                layoutParams.addRule(1, ((View) ((ArrayList) this.a).get(i3 - 1)).getId());
                if (i3 < 1) {
                    fLIZ = 0.0f;
                } else {
                    fLIZ = LIZ(i3) * C726000STb.LIZIZ();
                }
                int i5 = (int) (fLIZ + f);
                f += fLIZ - i5;
                layoutParams.leftMargin = ((this.v * (-2)) - (this.w * 2)) - i5;
                itemTrackLayout2.LJIIL();
            } else {
                if (((ArrayList) this.a).size() > 1) {
                    itemTrackLayout2.setEndDivider(true);
                }
                fLIZ = 0.0f;
            }
            this.b.addView(itemTrackLayout2, layoutParams);
            if (i3 > 0) {
                int i6 = this.v + this.w + ((int) (fLIZ / 2));
                if (((NLETrackSlot) ((ArrayList) this.c).get(i3 - 1)).LJJJLL() != null) {
                    z = true;
                } else {
                    z = false;
                }
                ImageView imageView = new ImageView(getContext());
                int dimension = (int) imageView.getResources().getDimension(R.dimen.__res_0x7f070ad9);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dimension, dimension);
                layoutParams2.addRule(18, itemTrackLayout2.getId());
                layoutParams2.setMarginStart(i6 - (dimension / 2));
                layoutParams2.addRule(15);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                Integer num = ThemeStore.LJIIJ().LIZ;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = R.drawable.__res_0x7f08032c;
                }
                if (z) {
                    iIntValue = R.drawable.__res_0x7f08032d;
                }
                imageView.setImageResource(iIntValue);
                imageView.setElevation(C0SW1.LIZ(10.0f));
                HashMap<String, Object> map2 = C0SO6.LIZ;
                if (((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_ACCESSIBILITY, Boolean.FALSE)).booleanValue()) {
                    imageView.setContentDescription(getContext().getString(R.string.__res_0x7f118d48));
                }
                this.b.addView(imageView);
                itemTrackLayout2.setTransitionView(imageView);
            }
            i3 = i4;
        }
        int i7 = this.l;
        if (LIZIZ(i7)) {
            int i8 = C725570SRk.LIZIZ[this.f14172m.ordinal()];
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 == 3) {
                        setNormalType(Integer.valueOf(i7));
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    setClipType(i7);
                }
            } else {
                setLineType(i7);
            }
        }
        setEpilogueEnable(true);
    }
}
