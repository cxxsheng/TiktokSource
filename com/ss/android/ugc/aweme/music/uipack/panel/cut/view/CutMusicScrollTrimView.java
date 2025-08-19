package com.ss.android.ugc.aweme.music.uipack.panel.cut.view;

import X.C0OBU;
import X.C0XNL;
import X.C1758460vkf;
import X.C2259941DQv;
import X.C2261071DVe;
import X.C2261081DVf;
import X.C2261181DVp;
import X.InterfaceC2261261DVx;
import X.RunnableC2261221DVt;
import Y.AUListenerS230S0100000_48;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.interpolator.EaseOutInterpolator;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.apple.AppleWaveBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bridge.IMusicDependService;
import com.ss.android.ugc.aweme.music.model.MusicTrimState;
import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;
import com.ss.android.ugc.aweme.music.uipack.panel.cut.view.CutMusicScrollTrimView;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import defpackage.v2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ObservableProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class CutMusicScrollTrimView extends ConstraintLayout {
    public static final Companion L;
    public static final /* synthetic */ KProperty<Object>[] M;
    public static final int N;

    /* renamed from: O, reason: collision with root package name */
    public static final int f11398O;
    public static final int P;
    public static final Keva Q;
    public static boolean R;
    public static boolean S;
    public static final Lazy<IMusicDependService> T;
    public Companion.Type A;
    public final Lazy B;
    public final Lazy C;
    public InterfaceC2261261DVx D;
    public final Lazy E;
    public long F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final RunnableC2261221DVt f11399J;
    public final EaseOutInterpolator K;
    public AVMusicWaveBean a;
    public List<Float> b;
    public final C2261181DVp c;
    public long d;
    public long e;
    public long f;
    public long g;
    public RecyclerView h;
    public View i;
    public View j;
    public FrameLayout k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f11400m;
    public TextView n;
    public TextView o;
    public TextView p;
    public boolean q;
    public final Lazy r;
    public ConstraintLayout.LayoutParams s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11401t;
    public boolean u;
    public int v;
    public int w;
    public long x;
    public final C2259941DQv y;
    public final CutMusicScrollTrimView$waveLayoutManager$1 z;

    public final int getMaxAreaCount() {
        return getDefaultContainer() / f11398O;
    }

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes13.dex */
        public static final class Type {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ Type[] $VALUES;
            public static final Type IMAGE;
            public static final Type VIDEO;

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            static {
                Type type = new Type("IMAGE", 0);
                IMAGE = type;
                Type type2 = new Type("VIDEO", 1);
                VIDEO = type2;
                Type[] typeArr = {type, type2};
                $VALUES = typeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public Type(String str, int i) {
            }
        }

        public static float[] LIZ(int i, float[] fArr) {
            float[] musicWavePointArray;
            AVMusicWaveBean aVMusicWaveBeanLIZ;
            if (i < 0) {
                new IllegalArgumentException("getResampleMusicWaveDataVE: points < 0");
                return fArr;
            }
            IMusicDependService value = CutMusicScrollTrimView.T.getValue();
            if (value == null || (aVMusicWaveBeanLIZ = value.LIZ(fArr, i)) == null || (musicWavePointArray = aVMusicWaveBeanLIZ.getMusicWavePointArray()) == null) {
                FloatEvaluator floatEvaluator = new FloatEvaluator();
                float lastIndex = ArraysKt___ArraysKt.getLastIndex(fArr) / i;
                musicWavePointArray = new float[i];
                for (int i2 = 0; i2 < i; i2++) {
                    float f = i2 * lastIndex;
                    double d = f;
                    int iFloor = (int) Math.floor(d);
                    Float fEvaluate = floatEvaluator.evaluate(f - iFloor, (Number) Float.valueOf(fArr[iFloor]), (Number) Float.valueOf(fArr[(int) Math.ceil(d)]));
                    Intrinsics.checkNotNullExpressionValue(fEvaluate, "evaluate(...)");
                    musicWavePointArray[i2] = fEvaluate.floatValue();
                }
            }
            return musicWavePointArray;
        }
    }

    private final boolean getEnableMusicChangeRecordDurationOpt() {
        return ((Boolean) this.r.getValue()).booleanValue();
    }

    private final C1758460vkf getLoopConfigure() {
        return getValue(this, M[0]);
    }

    public final void d2() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.f11399J);
        TimonTransmit.android_view_View_post(this, this.f11399J);
    }

    public final int getDefaultMargin() {
        return ((Number) this.B.getValue()).intValue();
    }

    public final C2261081DVf getGrabLeftTouchListener() {
        return (C2261081DVf) this.G.getValue();
    }

    public final C2261071DVe getGrabRightTouchListener() {
        return (C2261071DVe) this.H.getValue();
    }

    public final String getMinDurationString() {
        return (String) this.E.getValue();
    }

    public final DuxPopover.Builder getPopover() {
        return (DuxPopover.Builder) this.I.getValue();
    }

    public final int getStrokePadding() {
        return ((Number) this.C.getValue()).intValue();
    }

    public final long H1() {
        return Duration.m3377plusLRDsOJo(this.d, Duration.m3379timesUwyO8pc(m944getTimePerPixelUwyO8pc(), getGrabPadding()));
    }

    public final int getDefaultContainer() {
        return (getScreenWidth() - (getDefaultMargin() * 2)) - (getStrokePadding() * 2);
    }

    public final int getScreenWidth() {
        Integer numValueOf = Integer.valueOf(getWidth());
        if (numValueOf.intValue() > 0) {
            return numValueOf.intValue();
        }
        return getResources().getDisplayMetrics().widthPixels;
    }

    public final long getVideoLength() {
        C1758460vkf loopConfigure = getLoopConfigure();
        if (loopConfigure != null) {
            if (Integer.valueOf(loopConfigure.LJ).intValue() > 0) {
                return r1.intValue();
            }
        }
        return getMusicLength();
    }

    private final int getGrabPadding() {
        Companion.Type type = this.A;
        ConstraintLayout.LayoutParams layoutParams = null;
        if (type == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
            type = null;
        }
        if (type == Companion.Type.VIDEO) {
            return getDefaultContainer();
        }
        int defaultContainer = getDefaultContainer();
        ConstraintLayout.LayoutParams layoutParams2 = this.s;
        if (layoutParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
            layoutParams2 = null;
        }
        int i = defaultContainer - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
        ConstraintLayout.LayoutParams layoutParams3 = this.s;
        if (layoutParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
        } else {
            layoutParams = layoutParams3;
        }
        return i - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    private final double getMaxContainerMargin() {
        double screenWidth = getScreenWidth();
        Duration.Companion companion = Duration.Companion;
        return screenWidth - ((Duration.m3342divLRDsOJo(DurationKt.toDuration(N, DurationUnit.SECONDS), m944getTimePerPixelUwyO8pc()) + (getDefaultMargin() * 2)) + (getStrokePadding() * 2));
    }

    public final long E1() {
        RecyclerView recyclerView = this.h;
        ConstraintLayout.LayoutParams layoutParams = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waveView");
            recyclerView = null;
        }
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        ConstraintLayout.LayoutParams layoutParams2 = this.s;
        if (layoutParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
        } else {
            layoutParams = layoutParams2;
        }
        return Duration.m3379timesUwyO8pc(m944getTimePerPixelUwyO8pc(), iComputeHorizontalScrollOffset + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    public final long getMusicLength() {
        C1758460vkf loopConfigure = getLoopConfigure();
        if (loopConfigure != null) {
            if (Integer.valueOf(loopConfigure.LIZJ).intValue() > 0) {
                return r1.intValue();
            }
        }
        AVMusicWaveBean aVMusicWaveBean = this.a;
        if (aVMusicWaveBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waveBean");
            aVMusicWaveBean = null;
        }
        Long lValueOf = Long.valueOf(aVMusicWaveBean.getMusicLength());
        if (lValueOf.longValue() > 0) {
            return lValueOf.longValue();
        }
        return 30000L;
    }

    public final MusicTrimState getState() {
        long j = this.d;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        int iM3385toIntimpl = Duration.m3385toIntimpl(j, durationUnit);
        int iM3385toIntimpl2 = Duration.m3385toIntimpl(this.e, durationUnit);
        RecyclerView recyclerView = this.h;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waveView");
            recyclerView = null;
        }
        return new MusicTrimState(iM3385toIntimpl, iM3385toIntimpl2, recyclerView.computeHorizontalScrollOffset(), this.w);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CutMusicScrollTrimView.class, "loopConfigure", "getLoopConfigure()Lcom/ss/android/ugc/aweme/music/uipack/panel/cut/utils/LoopConfigure;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        M = new KProperty[]{mutablePropertyReference1Impl};
        L = new Companion();
        N = 5;
        float f = 3;
        f11398O = MathKt__MathJVMKt.roundToInt(C0OBU.e) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        P = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("music_trim_guide", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        Q = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        R = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("grab", true);
        S = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean(AppleWaveBox.TYPE, true);
        T = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(755));
    }

    public final void D1() {
        clear();
        RecyclerView recyclerView = null;
        if (getEnableMusicChangeRecordDurationOpt()) {
            TextView textView = this.l;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicTimeTv");
                textView = null;
            }
            textView.setVisibility(8);
        }
        Companion companion = L;
        AVMusicWaveBean aVMusicWaveBean = this.a;
        if (aVMusicWaveBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waveBean");
            aVMusicWaveBean = null;
        }
        float[] musicWavePointArray = aVMusicWaveBean.getMusicWavePointArray();
        Intrinsics.checkNotNull(musicWavePointArray);
        int maxAreaCount = getMaxAreaCount();
        companion.getClass();
        this.b = ArraysKt___ArraysJvmKt.asList(Companion.LIZ(maxAreaCount, musicWavePointArray));
        notifyDataSetChanged();
        RecyclerView recyclerView2 = this.h;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waveView");
        } else {
            recyclerView = recyclerView2;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1DVw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CutMusicScrollTrimView cutMusicScrollTrimView = this.a;
                cutMusicScrollTrimView.w = UserPublishActiveness.INVALID_VALUE;
                cutMusicScrollTrimView.d = cutMusicScrollTrimView.E1();
                CutMusicScrollTrimView cutMusicScrollTrimView2 = this.a;
                cutMusicScrollTrimView2.e = cutMusicScrollTrimView2.H1();
            }
        });
    }

    /* renamed from: getTimePerPixel-UwyO8pc, reason: not valid java name */
    public final long m944getTimePerPixelUwyO8pc() {
        Companion.Type type = this.A;
        List<Float> list = null;
        if (type == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
            type = null;
        }
        if (type != Companion.Type.VIDEO) {
            List<Float> list2 = this.b;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
                list2 = null;
            }
            if (list2.size() <= getMaxAreaCount()) {
                Duration.Companion companion = Duration.Companion;
                return Duration.m3344divUwyO8pc(DurationKt.toDuration(getMusicLength(), DurationUnit.MILLISECONDS), getDefaultContainer());
            }
        }
        Duration.Companion companion2 = Duration.Companion;
        long duration = DurationKt.toDuration(getMusicLength(), DurationUnit.MILLISECONDS);
        List<Float> list3 = this.b;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        } else {
            list = list3;
        }
        return Duration.m3344divUwyO8pc(duration, (((list.size() * f11398O) + this.v) - getStrokePadding()) - getDefaultMargin());
    }

    public final void clear() {
        this.F = System.currentTimeMillis();
        RecyclerView recyclerView = this.h;
        List<Float> list = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waveView");
            recyclerView = null;
        }
        recyclerView.scrollToPosition(0);
        Companion.Type type = this.A;
        if (type == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
            type = null;
        }
        if (type == Companion.Type.IMAGE) {
            FrameLayout frameLayout = this.k;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                frameLayout = null;
            }
            ConstraintLayout.LayoutParams layoutParams = this.s;
            if (layoutParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                layoutParams = null;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        }
        TextView textView = this.o;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftBubble");
            textView = null;
        }
        textView.setVisibility(8);
        TextView textView2 = this.p;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightBubble");
            textView2 = null;
        }
        textView2.setVisibility(8);
        Duration.Companion companion = Duration.Companion;
        this.d = companion.m3444getZEROUwyO8pc();
        this.e = companion.m3444getZEROUwyO8pc();
        List<Float> list2 = this.b;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        } else {
            list = list2;
        }
        int size = list.size();
        this.b = CollectionsKt__CollectionsKt.emptyList();
        notifyItemRangeRemoved(0, size);
        this.w = 0;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        RecyclerView recyclerView;
        super.onFinishInflate();
        if (getEnableMusicChangeRecordDurationOpt()) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ru8);
            Intrinsics.checkNotNull(recyclerView);
            recyclerView.setVisibility(0);
        } else {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ru7);
        }
        Intrinsics.checkNotNull(recyclerView);
        this.h = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j7y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j7z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ru6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ruw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yzc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f11400m = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hqh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.n = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.os6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.o = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.right_btn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.p = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        FrameLayout frameLayout = this.k;
        TextView textView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            frameLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        this.s = (ConstraintLayout.LayoutParams) layoutParams;
        if (getEnableMusicChangeRecordDurationOpt()) {
            TextView textView2 = this.o;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftBubble");
                textView2 = null;
            }
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
            TextView textView3 = this.p;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightBubble");
            } else {
                textView = textView3;
            }
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    public final void setScrollListener(InterfaceC2261261DVx listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.D = listener;
    }

    private final void setLoopConfigure(C1758460vkf c1758460vkf) {
        setValue(this, M[0], c1758460vkf);
    }

    public final String T1(long j) {
        return Q1(Double.valueOf(Duration.m3384toDoubleimpl(j, DurationUnit.MILLISECONDS)));
    }

    public final void f2(RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.uipack.panel.cut.view.MusicWave");
            C0OBU c0obu = (C0OBU) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            if (g2(c0obu)) {
                c0obu.postInvalidate();
            }
        }
    }

    public final void I1(View view) {
        if (view.getVisibility() == 0) {
            return;
        }
        view.setAlpha(0.0f);
        view.setVisibility(0);
        view.animate().alpha(1.0f).setDuration(200L).setInterpolator(this.K);
    }

    public final void L1(final View view) {
        if (view.getVisibility() == 0) {
            view.animate().alpha(0.0f).setDuration(200L).setInterpolator(this.K).withEndAction(new Runnable() { // from class: X.0lBk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    view.setVisibility(8);
                }
            });
        }
    }

    public final String Q1(Number number) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(number.doubleValue() / 1000);
        String string = getContext().getString(R.string.__res_0x7f118d61, Integer.valueOf(iRoundToInt / 60), Integer.valueOf(iRoundToInt % 60));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g2(X.C0OBU r7) {
        /*
            r6 = this;
            int r5 = r7.getRight()
            int r2 = r6.getScreenWidth()
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = r6.s
            r4 = 0
            java.lang.String r1 = "containerLayoutParams"
            if (r0 != 0) goto L13
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r4
        L13:
            int r0 = r0.rightMargin
            int r2 = r2 - r0
            int r0 = r6.getDefaultMargin()
            int r2 = r2 - r0
            r3 = 0
            if (r5 > r2) goto L53
            int r2 = r7.getLeft()
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = r6.s
            if (r0 != 0) goto L51
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
        L29:
            int r1 = r4.leftMargin
            int r0 = r6.getDefaultMargin()
            int r1 = r1 + r0
            if (r2 < r1) goto L53
            r2 = 1
        L33:
            float r0 = r7.getProgressValue()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L4f
            r0 = 1
        L3d:
            r0 = r0 ^ 1
            r7.setProgressValue(r1)
            if (r0 != 0) goto L4a
            boolean r0 = r7.getInBorder()
            if (r0 == r2) goto L4b
        L4a:
            r3 = 1
        L4b:
            r7.setInBorder(r2)
            return r3
        L4f:
            r0 = 0
            goto L3d
        L51:
            r4 = r0
            goto L29
        L53:
            r2 = 0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.cut.view.CutMusicScrollTrimView.g2(X.0OBU):boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            this.f11399J.run();
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(event));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.cut2.v.CutMusicScrollTrimView", "com_ss_android_ugc_aweme_music_uipack_panel_cut_view_CutMusicScrollTrimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final String P1(long j) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(Duration.m3384toDoubleimpl(j, DurationUnit.SECONDS));
        int i = iRoundToInt % 60;
        int i2 = iRoundToInt / 60;
        int i3 = i2 / 60;
        int i4 = i2 % 60;
        if (i4 == 0) {
            Locale locale = Locale.CHINA;
            String string = getContext().getString(R.string.__res_0x7f11012c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (i3 == 0) {
            Locale locale2 = Locale.CHINA;
            String string2 = getContext().getString(R.string.__res_0x7f11011b);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(locale2, string2, Arrays.copyOf(new Object[]{Integer.valueOf(i4), Integer.valueOf(i)}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        Locale locale3 = Locale.CHINA;
        String string3 = getContext().getString(R.string.__res_0x7f110119);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str3 = String.format(locale3, string3, Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i)}, 3));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    public final void e2(C1758460vkf loopConfigure) {
        List<Float> listEmptyList;
        Intrinsics.checkNotNullParameter(loopConfigure, "loopConfigure");
        C1758460vkf loopConfigure2 = getLoopConfigure();
        int i = 0;
        if (loopConfigure2 != null && loopConfigure2.LIZ == loopConfigure.LIZ) {
            return;
        }
        setLoopConfigure(loopConfigure);
        if (getEnableMusicChangeRecordDurationOpt()) {
            Companion.Type type = this.A;
            if (type == null) {
                Intrinsics.throwUninitializedPropertyAccessException("type");
                type = null;
            }
            if (type == Companion.Type.VIDEO) {
                TextView textView = this.l;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicTimeTv");
                    textView = null;
                }
                if (loopConfigure.LIZ || loopConfigure.LJ - loopConfigure.LIZJ < 1000) {
                    i = 8;
                }
                textView.setVisibility(i);
            }
        }
        if (loopConfigure.LIZ) {
            listEmptyList = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(SequencesKt__SequencesKt.flatten(SequencesKt__SequencesKt.generateSequence(new ALambdaS879S0100000_48(this, 348))), getMaxAreaCount()));
        } else {
            AVMusicWaveBean aVMusicWaveBean = this.a;
            if (aVMusicWaveBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("waveBean");
                aVMusicWaveBean = null;
            }
            float[] musicWavePointArray = aVMusicWaveBean.getMusicWavePointArray();
            if (musicWavePointArray == null || (listEmptyList = ArraysKt___ArraysJvmKt.asList(musicWavePointArray)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        this.b = listEmptyList;
        notifyDataSetChanged();
    }

    public final void setInitTrimState(final MusicTrimState musicTrimState) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(musicTrimState, "musicTrimState");
        this.F = System.currentTimeMillis();
        Companion.Type type = this.A;
        RecyclerView recyclerView = null;
        if (type == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
            type = null;
        }
        if (type == Companion.Type.VIDEO) {
            RecyclerView recyclerView2 = this.h;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("waveView");
            } else {
                recyclerView = recyclerView2;
            }
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1DVk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iRoundToInt;
                    CutMusicScrollTrimView cutMusicScrollTrimView = this.a;
                    Duration.Companion companion = Duration.Companion;
                    int startTime = musicTrimState.getStartTime();
                    DurationUnit durationUnit = DurationUnit.MILLISECONDS;
                    cutMusicScrollTrimView.d = DurationKt.toDuration(startTime, durationUnit);
                    this.a.e = DurationKt.toDuration(musicTrimState.getEndTime(), durationUnit);
                    CutMusicScrollTrimView cutMusicScrollTrimView2 = this.a;
                    Double dValueOf = Double.valueOf(Duration.m3342divLRDsOJo(cutMusicScrollTrimView2.d, cutMusicScrollTrimView2.m944getTimePerPixelUwyO8pc()));
                    RecyclerView recyclerView3 = null;
                    if (Double.isNaN(dValueOf.doubleValue())) {
                        dValueOf = null;
                    }
                    if (dValueOf != null) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(dValueOf.doubleValue());
                    } else {
                        iRoundToInt = 0;
                    }
                    RecyclerView recyclerView4 = this.a.h;
                    if (recyclerView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("waveView");
                        recyclerView4 = null;
                    }
                    RecyclerView recyclerView5 = this.a.h;
                    if (recyclerView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    } else {
                        recyclerView3 = recyclerView5;
                    }
                    recyclerView4.scrollBy(iRoundToInt - recyclerView3.computeHorizontalScrollOffset(), 0);
                    this.a.d2();
                }
            });
            return;
        }
        this.w = musicTrimState.getPixelRemove();
        int defaultContainer = getDefaultContainer();
        Duration.Companion companion = Duration.Companion;
        long musicLength = getMusicLength();
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        try {
            objCreateFailure = Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(Duration.m3342divLRDsOJo(Duration.m3379timesUwyO8pc(DurationKt.toDuration(musicLength, durationUnit), defaultContainer), Duration.m3377plusLRDsOJo(DurationKt.toDuration(getVideoLength(), durationUnit), Duration.m3379timesUwyO8pc(this.x, this.w))) / f11398O), getMaxAreaCount()));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.uip.pa.cut2.v.CutMusicScrollTrimView", "setInitTrimState", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        List<Float> list = this.b;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            list = null;
        }
        Integer numValueOf = Integer.valueOf(list.size());
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = numValueOf;
        }
        int iIntValue = ((Number) objCreateFailure).intValue();
        List<Float> list2 = this.b;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            list2 = null;
        }
        if (iIntValue != list2.size()) {
            Companion companion2 = L;
            AVMusicWaveBean aVMusicWaveBean = this.a;
            if (aVMusicWaveBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("waveBean");
                aVMusicWaveBean = null;
            }
            float[] musicWavePointArray = aVMusicWaveBean.getMusicWavePointArray();
            Intrinsics.checkNotNull(musicWavePointArray);
            companion2.getClass();
            this.b = ArraysKt___ArraysJvmKt.asList(Companion.LIZ(iIntValue, musicWavePointArray));
            notifyDataSetChanged();
        }
        RecyclerView recyclerView3 = this.h;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waveView");
        } else {
            recyclerView = recyclerView3;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1DVi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView4 = this.a.h;
                RecyclerView recyclerView5 = null;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    recyclerView4 = null;
                }
                int scrollOffset = musicTrimState.getScrollOffset();
                RecyclerView recyclerView6 = this.a.h;
                if (recyclerView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    recyclerView6 = null;
                }
                recyclerView4.scrollBy(scrollOffset - recyclerView6.computeHorizontalScrollOffset(), 0);
                CutMusicScrollTrimView cutMusicScrollTrimView = this.a;
                Duration.Companion companion3 = Duration.Companion;
                int startTime = musicTrimState.getStartTime();
                DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
                cutMusicScrollTrimView.d = DurationKt.toDuration(startTime, durationUnit2);
                this.a.e = DurationKt.toDuration(musicTrimState.getEndTime(), durationUnit2);
                ConstraintLayout.LayoutParams layoutParams = this.a.s;
                if (layoutParams == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                    layoutParams = null;
                }
                CutMusicScrollTrimView cutMusicScrollTrimView2 = this.a;
                double dM3342divLRDsOJo = Duration.m3342divLRDsOJo(cutMusicScrollTrimView2.d, cutMusicScrollTrimView2.m944getTimePerPixelUwyO8pc());
                RecyclerView recyclerView7 = this.a.h;
                if (recyclerView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    recyclerView7 = null;
                }
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(dM3342divLRDsOJo - recyclerView7.computeHorizontalScrollOffset()), 0);
                ConstraintLayout.LayoutParams layoutParams2 = this.a.s;
                if (layoutParams2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                    layoutParams2 = null;
                }
                int defaultContainer2 = this.a.getDefaultContainer();
                ConstraintLayout.LayoutParams layoutParams3 = this.a.s;
                if (layoutParams3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                    layoutParams3 = null;
                }
                double d = defaultContainer2 - ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin;
                CutMusicScrollTrimView cutMusicScrollTrimView3 = this.a;
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(d - Duration.m3342divLRDsOJo(Duration.m3376minusLRDsOJo(cutMusicScrollTrimView3.e, cutMusicScrollTrimView3.d), this.a.m944getTimePerPixelUwyO8pc())), 0);
                FrameLayout frameLayout = this.a.k;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    frameLayout = null;
                }
                ConstraintLayout.LayoutParams layoutParams4 = this.a.s;
                if (layoutParams4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                    layoutParams4 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams4);
                CutMusicScrollTrimView cutMusicScrollTrimView4 = this.a;
                RecyclerView recyclerView8 = cutMusicScrollTrimView4.h;
                if (recyclerView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                } else {
                    recyclerView5 = recyclerView8;
                }
                cutMusicScrollTrimView4.f2(recyclerView5);
                this.a.d2();
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CutMusicScrollTrimView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void V1(AVMusicWaveBean bean, Companion.Type type) {
        List<Float> listEmptyList;
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.q) {
            return;
        }
        this.q = true;
        this.a = bean;
        float[] musicWavePointArray = bean.getMusicWavePointArray();
        View view = null;
        if (musicWavePointArray == null || (listEmptyList = ArraysKt___ArraysJvmKt.asList(musicWavePointArray)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.b = listEmptyList;
        this.A = type;
        final RecyclerView recyclerView = this.h;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waveView");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.y);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.1DVo
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view2);
                if (childAdapterPosition == 0) {
                    outRect.set(this.a.getDefaultMargin() + this.a.getStrokePadding() + CutMusicScrollTrimView.P, 0, 0, 0);
                    return;
                }
                Intrinsics.checkNotNull(parent.getAdapter());
                if (childAdapterPosition == r0.getItemCount() - 1) {
                    outRect.set(CutMusicScrollTrimView.P, 0, this.a.v, 0);
                } else if (childAdapterPosition == -1) {
                    super.getItemOffsets(outRect, view2, parent, state);
                } else {
                    outRect.set(CutMusicScrollTrimView.P, 0, 0, 0);
                }
            }
        });
        recyclerView.setLayoutManager(this.z);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.1DVd
            public int a;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (i == 0) {
                    CutMusicScrollTrimView cutMusicScrollTrimView = this;
                    if (!cutMusicScrollTrimView.f11401t && !cutMusicScrollTrimView.u) {
                        cutMusicScrollTrimView.F = System.currentTimeMillis();
                        CutMusicScrollTrimView cutMusicScrollTrimView2 = this;
                        InterfaceC2261261DVx interfaceC2261261DVx = cutMusicScrollTrimView2.D;
                        if (interfaceC2261261DVx != null) {
                            interfaceC2261261DVx.LIZ(cutMusicScrollTrimView2.getState());
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(recyclerView.getContext().getString(R.string.__res_0x7f11012f));
                        CutMusicScrollTrimView cutMusicScrollTrimView3 = this;
                        sb.append(cutMusicScrollTrimView3.P1(cutMusicScrollTrimView3.d));
                        C1473905j4.LIZ(recyclerView2, StringBuilderCache.release(sb));
                        this.d2();
                    }
                } else if (this.a == 0) {
                    InterfaceC2261261DVx interfaceC2261261DVx2 = this.D;
                    if (interfaceC2261261DVx2 != null) {
                        interfaceC2261261DVx2.onScrollStart();
                    }
                    CutMusicScrollTrimView cutMusicScrollTrimView4 = this;
                    TimonTransmit.android_view_View_removeCallbacks(cutMusicScrollTrimView4, cutMusicScrollTrimView4.f11399J);
                }
                this.a = i;
                super.onScrollStateChanged(recyclerView2, i);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (i == 0) {
                    return;
                }
                this.f2(recyclerView2);
                CutMusicScrollTrimView cutMusicScrollTrimView = this;
                if (!cutMusicScrollTrimView.u) {
                    cutMusicScrollTrimView.d = cutMusicScrollTrimView.E1();
                }
                CutMusicScrollTrimView cutMusicScrollTrimView2 = this;
                if (!cutMusicScrollTrimView2.f11401t) {
                    cutMusicScrollTrimView2.e = cutMusicScrollTrimView2.H1();
                }
                CutMusicScrollTrimView cutMusicScrollTrimView3 = this;
                if (!cutMusicScrollTrimView3.f11401t && !cutMusicScrollTrimView3.u) {
                    StringBuilder sb = StringBuilderCache.get();
                    CutMusicScrollTrimView cutMusicScrollTrimView4 = this;
                    sb.append(cutMusicScrollTrimView4.T1(cutMusicScrollTrimView4.d));
                    sb.append('/');
                    CutMusicScrollTrimView cutMusicScrollTrimView5 = this;
                    sb.append(cutMusicScrollTrimView5.Q1(Long.valueOf(cutMusicScrollTrimView5.getMusicLength())));
                    CutMusicScrollTrimView.a2(cutMusicScrollTrimView3, StringBuilderCache.release(sb), true);
                }
                super.onScrolled(recyclerView2, i, i2);
            }
        });
        recyclerView.setItemAnimator(null);
        ViewCompat.setAccessibilityDelegate(recyclerView, new AccessibilityDelegateCompat() { // from class: X.1DVh
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                RecyclerView recyclerView2 = recyclerView;
                CutMusicScrollTrimView cutMusicScrollTrimView = this;
                info.setScrollable(true);
                info.setFocusable(true);
                info.setClassName(SeekBar.class.getName());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(recyclerView2.getContext().getString(R.string.__res_0x7f11012f));
                sb.append(cutMusicScrollTrimView.P1(cutMusicScrollTrimView.d));
                info.setContentDescription(StringBuilderCache.release(sb));
                info.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                info.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
                Intrinsics.checkNotNullParameter(host, "host");
                RecyclerView recyclerView2 = null;
                if (i != 4096) {
                    if (i != 8192) {
                        return super.performAccessibilityAction(host, i, bundle);
                    }
                    Duration.Companion companion = Duration.Companion;
                    double dM3342divLRDsOJo = Duration.m3342divLRDsOJo(DurationKt.toDuration(LivePhotoEditExperiments.DEFAULT, DurationUnit.MILLISECONDS), this.m944getTimePerPixelUwyO8pc());
                    RecyclerView recyclerView3 = this.h;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("waveView");
                        recyclerView3 = null;
                    }
                    int iComputeHorizontalScrollRange = recyclerView3.computeHorizontalScrollRange();
                    RecyclerView recyclerView4 = this.h;
                    if (recyclerView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    } else {
                        recyclerView2 = recyclerView4;
                    }
                    ((RecyclerView) host).smoothScrollBy(-MathKt__MathJVMKt.roundToInt(Math.max(dM3342divLRDsOJo, (iComputeHorizontalScrollRange - recyclerView2.computeHorizontalScrollExtent()) / 20.0d)), 0, this.K);
                    return true;
                }
                Duration.Companion companion2 = Duration.Companion;
                double dM3342divLRDsOJo2 = Duration.m3342divLRDsOJo(DurationKt.toDuration(LivePhotoEditExperiments.DEFAULT, DurationUnit.MILLISECONDS), this.m944getTimePerPixelUwyO8pc());
                RecyclerView recyclerView5 = this.h;
                if (recyclerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    recyclerView5 = null;
                }
                int iComputeHorizontalScrollRange2 = recyclerView5.computeHorizontalScrollRange();
                RecyclerView recyclerView6 = this.h;
                if (recyclerView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                } else {
                    recyclerView2 = recyclerView6;
                }
                ((RecyclerView) host).smoothScrollBy(MathKt__MathJVMKt.roundToInt(Math.max(dM3342divLRDsOJo2, (iComputeHorizontalScrollRange2 - recyclerView2.computeHorizontalScrollExtent()) / 20.0d)), 0, this.K);
                return true;
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y_0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = getDefaultMargin();
            marginLayoutParams.rightMargin = getDefaultMargin();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            TextView textView = this.o;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftBubble");
                textView = null;
            }
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.leftMargin = getDefaultMargin();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams2);
                TextView textView2 = this.p;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightBubble");
                    textView2 = null;
                }
                ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
                if (layoutParams3 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams3.rightMargin = getDefaultMargin();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams3);
                    if (type == Companion.Type.VIDEO) {
                        if (getEnableMusicChangeRecordDurationOpt()) {
                            TextView textView3 = this.l;
                            if (textView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("musicTimeTv");
                                textView3 = null;
                            }
                            textView3.setVisibility(0);
                            TextView textView4 = this.f11400m;
                            if (textView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("startTimeTv");
                                textView4 = null;
                            }
                            textView4.setVisibility(0);
                            TextView textView5 = this.n;
                            if (textView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("endTimeTV");
                            } else {
                                view = textView5;
                            }
                            view.setVisibility(0);
                        }
                        if (S) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1DVq
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public final void onGlobalLayout() {
                                    if (canScrollHorizontally()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                                        final DuxPopover.Builder popover = this.a.getPopover();
                                        if (popover != null) {
                                            final CutMusicScrollTrimView cutMusicScrollTrimView = this.a;
                                            TimonTransmit.android_view_View_postDelayed(cutMusicScrollTrimView, new Runnable() { // from class: X.1DVl
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    DuxPopover.Builder builder = popover;
                                                    builder.LJIILL = R.string.__res_0x7f118d63;
                                                    builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.1DVu
                                                        @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                                                        public final void bubbleDismiss() {
                                                            CutMusicScrollTrimView.L.getClass();
                                                            CutMusicScrollTrimView.S = false;
                                                            CutMusicScrollTrimView.Q.storeBoolean(AppleWaveBox.TYPE, false);
                                                        }
                                                    });
                                                    DuxPopover duxPopoverBuild = builder.build();
                                                    TextView textView6 = cutMusicScrollTrimView.o;
                                                    FrameLayout frameLayout = null;
                                                    if (textView6 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("leftBubble");
                                                        textView6 = null;
                                                    }
                                                    if (textView6.getVisibility() != 0) {
                                                        TextView textView7 = cutMusicScrollTrimView.p;
                                                        if (textView7 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("rightBubble");
                                                            textView7 = null;
                                                        }
                                                        if (textView7.getVisibility() != 0) {
                                                            FrameLayout frameLayout2 = cutMusicScrollTrimView.k;
                                                            if (frameLayout2 == null) {
                                                                Intrinsics.throwUninitializedPropertyAccessException("container");
                                                            } else {
                                                                frameLayout = frameLayout2;
                                                            }
                                                            duxPopoverBuild.show(frameLayout, 48, true);
                                                            return;
                                                        }
                                                    }
                                                    CutMusicScrollTrimView.L.getClass();
                                                    CutMusicScrollTrimView.S = false;
                                                    CutMusicScrollTrimView.Q.storeBoolean(AppleWaveBox.TYPE, false);
                                                }
                                            }, 500L);
                                        }
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j7x);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                    View view2 = this.i;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("grabLeft");
                        view2 = null;
                    }
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, getGrabLeftTouchListener());
                    View view3 = this.j;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("grabRight");
                        view3 = null;
                    }
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view3, getGrabRightTouchListener());
                    AccessibilityDelegateCompat accessibilityDelegateCompat = new AccessibilityDelegateCompat() { // from class: X.1DVg
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                            String strRelease;
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            CutMusicScrollTrimView cutMusicScrollTrimView = this.a;
                            info.setScrollable(true);
                            info.setFocusable(true);
                            info.setClassName(SeekBar.class.getName());
                            View view4 = cutMusicScrollTrimView.i;
                            if (view4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("grabLeft");
                            } else {
                                if (host == view4) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(cutMusicScrollTrimView.getContext().getString(R.string.__res_0x7f11012f));
                                    sb.append(cutMusicScrollTrimView.P1(cutMusicScrollTrimView.d));
                                    strRelease = StringBuilderCache.release(sb);
                                }
                                info.setContentDescription(strRelease);
                                info.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                                info.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(cutMusicScrollTrimView.getContext().getString(R.string.__res_0x7f110115));
                            sb2.append(cutMusicScrollTrimView.P1(cutMusicScrollTrimView.e));
                            strRelease = StringBuilderCache.release(sb2);
                            info.setContentDescription(strRelease);
                            info.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                            info.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
                        /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
                        /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
                        /* JADX WARN: Removed duplicated region for block: B:44:0x0141  */
                        /* JADX WARN: Removed duplicated region for block: B:47:0x014e  */
                        /* JADX WARN: Removed duplicated region for block: B:51:0x017d  */
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final boolean performAccessibilityAction(android.view.View r13, int r14, android.os.Bundle r15) {
                            /*
                                Method dump skipped, instructions count: 432
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C2261091DVg.performAccessibilityAction(android.view.View, int, android.os.Bundle):boolean");
                        }
                    };
                    View view4 = this.i;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("grabLeft");
                        view4 = null;
                    }
                    ViewCompat.setAccessibilityDelegate(view4, accessibilityDelegateCompat);
                    View view5 = this.j;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("grabRight");
                    } else {
                        view = view5;
                    }
                    ViewCompat.setAccessibilityDelegate(view, accessibilityDelegateCompat);
                    if (!R) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1DVs
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                            final DuxPopover.Builder popover = this.a.getPopover();
                            if (popover != null) {
                                final CutMusicScrollTrimView cutMusicScrollTrimView = this.a;
                                TimonTransmit.android_view_View_postDelayed(cutMusicScrollTrimView, new Runnable() { // from class: X.1DVj
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        DuxPopover.Builder builder = popover;
                                        builder.LJIILL = R.string.__res_0x7f118d62;
                                        builder.setXOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                        builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.1DVv
                                            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                                            public final void bubbleDismiss() {
                                                CutMusicScrollTrimView.L.getClass();
                                                CutMusicScrollTrimView.R = false;
                                                CutMusicScrollTrimView.Q.storeBoolean("grab", false);
                                            }
                                        });
                                        DuxPopover duxPopoverBuild = builder.build();
                                        TextView textView6 = cutMusicScrollTrimView.o;
                                        View view6 = null;
                                        if (textView6 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("leftBubble");
                                            textView6 = null;
                                        }
                                        if (textView6.getVisibility() != 0) {
                                            TextView textView7 = cutMusicScrollTrimView.p;
                                            if (textView7 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("rightBubble");
                                                textView7 = null;
                                            }
                                            if (textView7.getVisibility() != 0) {
                                                View view7 = cutMusicScrollTrimView.i;
                                                if (view7 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("grabLeft");
                                                } else {
                                                    view6 = view7;
                                                }
                                                duxPopoverBuild.show(view6, 48, false);
                                                return;
                                            }
                                        }
                                        CutMusicScrollTrimView.L.getClass();
                                        CutMusicScrollTrimView.R = false;
                                        CutMusicScrollTrimView.Q.storeBoolean("grab", false);
                                    }
                                }, 500L);
                            }
                        }
                    });
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public final void Z1(int i, boolean z) {
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i, 0);
        RecyclerView recyclerView = null;
        if (z) {
            double maxContainerMargin = getMaxContainerMargin();
            ConstraintLayout.LayoutParams layoutParams = this.s;
            if (layoutParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                layoutParams = null;
            }
            int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(maxContainerMargin - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin), 0);
            if (iCoerceAtLeast >= iCoerceAtLeast2) {
                ConstraintLayout.LayoutParams layoutParams2 = this.s;
                if (layoutParams2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                    layoutParams2 = null;
                }
                if (((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin != iCoerceAtLeast2) {
                    ConstraintLayout.LayoutParams layoutParams3 = this.s;
                    if (layoutParams3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                        layoutParams3 = null;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = iCoerceAtLeast2;
                    FrameLayout frameLayout = this.k;
                    if (frameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                        frameLayout = null;
                    }
                    ConstraintLayout.LayoutParams layoutParams4 = this.s;
                    if (layoutParams4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                        layoutParams4 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams4);
                    RecyclerView recyclerView2 = this.h;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    } else {
                        recyclerView = recyclerView2;
                    }
                    f2(recyclerView);
                    this.d = E1();
                    a2(this, getMinDurationString(), true);
                    return;
                }
                return;
            }
            ConstraintLayout.LayoutParams layoutParams5 = this.s;
            if (layoutParams5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                layoutParams5 = null;
            }
            if (((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin == iCoerceAtLeast) {
                return;
            }
            ConstraintLayout.LayoutParams layoutParams6 = this.s;
            if (layoutParams6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                layoutParams6 = null;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams6).leftMargin = iCoerceAtLeast;
            FrameLayout frameLayout2 = this.k;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                frameLayout2 = null;
            }
            ConstraintLayout.LayoutParams layoutParams7 = this.s;
            if (layoutParams7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                layoutParams7 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams7);
            RecyclerView recyclerView3 = this.h;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("waveView");
            } else {
                recyclerView = recyclerView3;
            }
            f2(recyclerView);
            long jE1 = E1();
            this.d = jE1;
            a2(this, T1(jE1), true);
            return;
        }
        double maxContainerMargin2 = getMaxContainerMargin();
        ConstraintLayout.LayoutParams layoutParams8 = this.s;
        if (layoutParams8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
            layoutParams8 = null;
        }
        int iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(maxContainerMargin2 - ((ViewGroup.MarginLayoutParams) layoutParams8).leftMargin), 0);
        if (iCoerceAtLeast >= iCoerceAtLeast3) {
            ConstraintLayout.LayoutParams layoutParams9 = this.s;
            if (layoutParams9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                layoutParams9 = null;
            }
            if (((ViewGroup.MarginLayoutParams) layoutParams9).rightMargin == iCoerceAtLeast3) {
                return;
            }
            ConstraintLayout.LayoutParams layoutParams10 = this.s;
            if (layoutParams10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                layoutParams10 = null;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams10).rightMargin = iCoerceAtLeast3;
            FrameLayout frameLayout3 = this.k;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                frameLayout3 = null;
            }
            ConstraintLayout.LayoutParams layoutParams11 = this.s;
            if (layoutParams11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                layoutParams11 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams11);
            RecyclerView recyclerView4 = this.h;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("waveView");
            } else {
                recyclerView = recyclerView4;
            }
            f2(recyclerView);
            this.e = H1();
            a2(this, getMinDurationString(), false);
            return;
        }
        ConstraintLayout.LayoutParams layoutParams12 = this.s;
        if (layoutParams12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
            layoutParams12 = null;
        }
        if (((ViewGroup.MarginLayoutParams) layoutParams12).rightMargin == iCoerceAtLeast) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams13 = this.s;
        if (layoutParams13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
            layoutParams13 = null;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams13).rightMargin = iCoerceAtLeast;
        FrameLayout frameLayout4 = this.k;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            frameLayout4 = null;
        }
        ConstraintLayout.LayoutParams layoutParams14 = this.s;
        if (layoutParams14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
            layoutParams14 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, layoutParams14);
        RecyclerView recyclerView5 = this.h;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waveView");
        } else {
            recyclerView = recyclerView5;
        }
        f2(recyclerView);
        long jH1 = H1();
        this.e = jH1;
        a2(this, T1(jH1), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1DQv] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.ss.android.ugc.aweme.music.uipack.panel.cut.view.CutMusicScrollTrimView$waveLayoutManager$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1DVp] */
    public CutMusicScrollTrimView(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup.inflate(context, R.layout.__res_0x7f0d2016, this);
        this.c = new ObservableProperty<C1758460vkf>() { // from class: X.1DVp
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, C1758460vkf c1758460vkf, C1758460vkf c1758460vkf2) {
                Intrinsics.checkNotNullParameter(property, "property");
                C1758460vkf c1758460vkf3 = c1758460vkf2;
                if (c1758460vkf3 != null) {
                    int i2 = c1758460vkf3.LJ;
                    CutMusicScrollTrimView cutMusicScrollTrimView = this.a;
                    Duration.Companion companion = Duration.Companion;
                    cutMusicScrollTrimView.x = DurationKt.toDuration(i2 / cutMusicScrollTrimView.getDefaultContainer(), DurationUnit.MILLISECONDS);
                }
            }
        };
        Duration.Companion companion = Duration.Companion;
        this.d = companion.m3444getZEROUwyO8pc();
        this.e = companion.m3444getZEROUwyO8pc();
        this.f = companion.m3444getZEROUwyO8pc();
        this.g = companion.m3444getZEROUwyO8pc();
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(332));
        this.x = Duration.m3344divUwyO8pc(DurationKt.toDuration(60, DurationUnit.SECONDS), getScreenWidth());
        this.y = new RecyclerView.Adapter<RecyclerView.ViewHolder>(this) { // from class: X.1DQv
            public final /* synthetic */ CutMusicScrollTrimView b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                List<Float> list = this.b.b;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                    list = null;
                }
                return list.size();
            }

            {
                this.b = this;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                final C0OBU c0obu = new C0OBU(context);
                return new RecyclerView.ViewHolder(c0obu) { // from class: X.1DQw
                };
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i2) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                View view = holder.itemView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.uipack.panel.cut.view.MusicWave");
                final C0OBU c0obu = (C0OBU) view;
                final CutMusicScrollTrimView cutMusicScrollTrimView = this.b;
                List<Float> list = cutMusicScrollTrimView.b;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                    list = null;
                }
                c0obu.setValue(list.get(i2).floatValue());
                OneShotPreDrawListener.add(c0obu, new Runnable() { // from class: X.1DQu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        cutMusicScrollTrimView.g2(c0obu);
                    }
                });
            }
        };
        this.z = new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.music.uipack.panel.cut.view.CutMusicScrollTrimView$waveLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                List<Float> list = this.a.b;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                    list = null;
                }
                if (list.size() > this.a.getMaxAreaCount()) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final int computeHorizontalScrollOffset(RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                View childAt = getChildAt(0);
                if (childAt == null) {
                    return 0;
                }
                int position = getPosition(childAt);
                int i2 = -getDecoratedLeft(childAt);
                if (position != 0) {
                    return i2 + (position * CutMusicScrollTrimView.f11398O) + this.a.getDefaultMargin() + this.a.getStrokePadding();
                }
                return i2;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final int computeHorizontalScrollRange(RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                if (getChildCount() == 0) {
                    return 0;
                }
                int itemCount = state.getItemCount() * CutMusicScrollTrimView.f11398O;
                CutMusicScrollTrimView cutMusicScrollTrimView = this.a;
                return itemCount + cutMusicScrollTrimView.v + cutMusicScrollTrimView.getStrokePadding() + this.a.getDefaultMargin();
            }
        };
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 535));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 536));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(context, 429));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS573S0200000_48(this, context, 57));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS573S0200000_48(this, context, 58));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 434));
        this.f11399J = new RunnableC2261221DVt(this);
        this.K = new EaseOutInterpolator();
    }

    public static void a2(CutMusicScrollTrimView cutMusicScrollTrimView, CharSequence charSequence, boolean z) {
        cutMusicScrollTrimView.getClass();
        TextView textView = null;
        if (IMusicExternalServiceKt.LIZ().LJIIIIZZ().enableFontScaleModeInCamera()) {
            TextView textView2 = cutMusicScrollTrimView.o;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftBubble");
                textView2 = null;
            }
            float f = 4;
            textView2.setPadding(textView2.getPaddingLeft(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView2.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            TextView textView3 = cutMusicScrollTrimView.p;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightBubble");
                textView3 = null;
            }
            textView3.setPadding(textView3.getPaddingLeft(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView3.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (z) {
            TextView textView4 = cutMusicScrollTrimView.p;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightBubble");
                textView4 = null;
            }
            cutMusicScrollTrimView.L1(textView4);
            TextView textView5 = cutMusicScrollTrimView.o;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftBubble");
                textView5 = null;
            }
            float f2 = 8;
            textView5.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView5.getPaddingTop(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView5.getPaddingBottom());
            TextView textView6 = cutMusicScrollTrimView.o;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftBubble");
                textView6 = null;
            }
            ViewGroup.LayoutParams layoutParams = textView6.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView6, layoutParams);
                TextView textView7 = cutMusicScrollTrimView.o;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftBubble");
                    textView7 = null;
                }
                textView7.setText(charSequence);
                TextView textView8 = cutMusicScrollTrimView.o;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftBubble");
                } else {
                    textView = textView8;
                }
                cutMusicScrollTrimView.I1(textView);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        TextView textView9 = cutMusicScrollTrimView.o;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftBubble");
            textView9 = null;
        }
        cutMusicScrollTrimView.L1(textView9);
        TextView textView10 = cutMusicScrollTrimView.p;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightBubble");
            textView10 = null;
        }
        float f3 = 8;
        textView10.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView10.getPaddingTop(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView10.getPaddingBottom());
        TextView textView11 = cutMusicScrollTrimView.p;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightBubble");
            textView11 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = textView11.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView11, layoutParams2);
            TextView textView12 = cutMusicScrollTrimView.p;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightBubble");
                textView12 = null;
            }
            textView12.setText(charSequence);
            TextView textView13 = cutMusicScrollTrimView.p;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightBubble");
            } else {
                textView = textView13;
            }
            cutMusicScrollTrimView.I1(textView);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void X1(AVMusicWaveBean bean, C1758460vkf c1758460vkf, boolean z) {
        Integer numValueOf;
        List<Float> listEmptyList;
        float[] musicWavePointArray;
        List<Float> listEmptyList2;
        Intrinsics.checkNotNullParameter(bean, "bean");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioWaveViewData size ");
        float[] musicWavePointArray2 = bean.getMusicWavePointArray();
        RecyclerView recyclerView = null;
        if (musicWavePointArray2 != null) {
            numValueOf = Integer.valueOf(musicWavePointArray2.length);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", loopConfigure ");
        sb.append(c1758460vkf);
        sb.append(", isDefault ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.a = bean;
        int length = 0;
        if (getEnableMusicChangeRecordDurationOpt() && c1758460vkf != null) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(c1758460vkf.LIZJ / 1000.0d);
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(c1758460vkf.LJ / 1000.0d);
            TextView textView = this.l;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicTimeTv");
                textView = null;
            }
            textView.setText(getContext().getString(R.string.__res_0x7f1160cd, Integer.valueOf(iRoundToInt / 60), Integer.valueOf(iRoundToInt % 60)));
            TextView textView2 = this.f11400m;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("startTimeTv");
                textView2 = null;
            }
            textView2.setText(getContext().getString(R.string.__res_0x7f1160cd, 0, 0));
            TextView textView3 = this.n;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endTimeTV");
                textView3 = null;
            }
            textView3.setText(getContext().getString(R.string.__res_0x7f1160cd, Integer.valueOf(iRoundToInt2 / 60), Integer.valueOf(iRoundToInt2 % 60)));
        }
        if (!z && (musicWavePointArray = bean.getMusicWavePointArray()) != null) {
            List<Float> list = this.b;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
                list = null;
            }
            if (list.size() == musicWavePointArray.length) {
                float[] musicWavePointArray3 = bean.getMusicWavePointArray();
                if (musicWavePointArray3 == null || (listEmptyList2 = ArraysKt___ArraysJvmKt.asList(musicWavePointArray3)) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                this.b = listEmptyList2;
                RecyclerView recyclerView2 = this.h;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    recyclerView2 = null;
                }
                int childCount = recyclerView2.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView2, i);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.uipack.panel.cut.view.MusicWave");
                    C0OBU c0obu = (C0OBU) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    RecyclerView recyclerView3 = this.h;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("waveView");
                        recyclerView3 = null;
                    }
                    int childAdapterPosition = recyclerView3.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    if (childAdapterPosition != -1) {
                        float[] fArr = new float[2];
                        fArr[0] = c0obu.getValue();
                        List<Float> list2 = this.b;
                        if (list2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("data");
                            list2 = null;
                        }
                        fArr[1] = list2.get(childAdapterPosition).floatValue();
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "value", fArr);
                        objectAnimatorOfFloat.setAutoCancel(true);
                        objectAnimatorOfFloat.addUpdateListener(new AUListenerS230S0100000_48(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 4));
                        objectAnimatorOfFloat.setDuration(300L);
                        objectAnimatorOfFloat.start();
                    }
                }
                return;
            }
        }
        setLoopConfigure(null);
        if (c1758460vkf == null) {
            float[] musicWavePointArray4 = bean.getMusicWavePointArray();
            if (musicWavePointArray4 == null || (listEmptyList = ArraysKt___ArraysJvmKt.asList(musicWavePointArray4)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.b = listEmptyList;
            notifyDataSetChanged();
        } else {
            e2(c1758460vkf);
        }
        float[] musicWavePointArray5 = bean.getMusicWavePointArray();
        if (musicWavePointArray5 != null) {
            length = musicWavePointArray5.length;
        }
        Duration.Companion companion = Duration.Companion;
        this.v = (MathKt__MathJVMKt.roundToInt(Duration.m3342divLRDsOJo(DurationKt.toDuration(getMusicLength(), DurationUnit.MILLISECONDS), this.x)) - (length * f11398O)) + getStrokePadding() + getDefaultMargin();
        RecyclerView recyclerView4 = this.h;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waveView");
            recyclerView4 = null;
        }
        recyclerView4.invalidateItemDecorations();
        RecyclerView recyclerView5 = this.h;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waveView");
        } else {
            recyclerView = recyclerView5;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1DVr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CutMusicScrollTrimView cutMusicScrollTrimView = this.a;
                cutMusicScrollTrimView.w = 0;
                TextView textView4 = cutMusicScrollTrimView.o;
                TextView textView5 = null;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftBubble");
                    textView4 = null;
                }
                textView4.setVisibility(8);
                TextView textView6 = this.a.p;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightBubble");
                } else {
                    textView5 = textView6;
                }
                textView5.setVisibility(8);
                CutMusicScrollTrimView cutMusicScrollTrimView2 = this.a;
                cutMusicScrollTrimView2.d = cutMusicScrollTrimView2.E1();
                CutMusicScrollTrimView cutMusicScrollTrimView3 = this.a;
                cutMusicScrollTrimView3.e = cutMusicScrollTrimView3.H1();
            }
        });
    }
}
