package com.ss.android.ugc.aweme.nativetext;

import X.C1373670lk2;
import X.C1636250sZY;
import X.C1EHE;
import X.C1EHH;
import X.C738400Sr5;
import X.C774900ULd;
import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.als.ui.state.LiveState2;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagModule;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerListView;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendViewDelegate;
import com.ss.android.ugc.aweme.text.TextLengthState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;

/* loaded from: classes46.dex */
public abstract class BaseNativeTextInputScene<ACTION extends C1EHH> extends UIScene<C1EHE, ACTION> {
    public static final TextStickerEditText.FillMode w = TextStickerEditText.FillMode.MODE_TEXT_COLOR;
    public View a;
    public ViewGroup b;
    public FrameLayout c;
    public HashTagMentionEditText d;
    public HashTagMentionEditText e;
    public FrameLayout f;
    public TextView g;
    public ViewGroup h;
    public View i;
    public ImageView j;
    public FrameLayout k;
    public HashTagStickerListView l;

    /* renamed from: m, reason: collision with root package name */
    public AtFriendViewDelegate f11422m;
    public C1636250sZY n;
    public HashTagModule o;
    public DuxTabLayout p;
    public ViewPager q;
    public boolean s;
    public Integer v;
    public final IntRange r = new IntRange(16, 28);

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11423t = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, (BaseNativeTextInputScene<C1EHH>) 181));
    public boolean u = true;

    public void LLJJIJIIJIL() {
    }

    public final void hideKeyboard() {
        HashTagMentionEditText hashTagMentionEditText = this.d;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.clearFocus();
            KeyboardUtils.dismissKeyboard(hashTagMentionEditText);
        }
        LLJLLIL(true);
    }

    public final void LJJLIIIJLLLLLLLZ() {
        final HashTagMentionEditText hashTagMentionEditText = this.d;
        if (hashTagMentionEditText != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(hashTagMentionEditText.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1EHG
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    hashTagMentionEditText.requestFocus();
                    AbstractC2274651Dts abstractC2274651Dts = this;
                    HashTagMentionEditText view = hashTagMentionEditText;
                    abstractC2274651Dts.getClass();
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (view.isAttachedToWindow() && view.isLaidOut() && view.getWidth() > 0 && view.hasWindowFocus() && view.getHeight() > 0) {
                        KeyboardUtils.openKeyboardImplicit(hashTagMentionEditText);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(hashTagMentionEditText.getViewTreeObserver(), this);
                }
            });
        }
        LLJLLIL(false);
    }

    public void initView() {
        ViewTreeObserver viewTreeObserver;
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i7__res_0x7f0a3ee6);
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i4b);
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m12);
        this.d = (HashTagMentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m11);
        this.e = (HashTagMentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.km3);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i81);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._3hl_res_0x7f0abf89);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m6z);
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pts);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i7__res_0x7f0a3ee3);
        this.k = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i7q);
        this.p = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ryr);
        this.q = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._413_res_0x7f0ac912);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ds9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C1373670lk2.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, AFLambdaS347S0000000_49.get$arr$(151));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pts);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        C1373670lk2.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, AFLambdaS347S0000000_49.get$arr$(152));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.jot);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        C1373670lk2.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ALambdaS880S0100000_49(this, (BaseNativeTextInputScene<C1EHH>) 179));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.joq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        C1373670lk2.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ALambdaS880S0100000_49(this, (BaseNativeTextInputScene<C1EHH>) 180));
        HashTagMentionEditText hashTagMentionEditText = this.e;
        if (hashTagMentionEditText != null && (viewTreeObserver = hashTagMentionEditText.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, (ViewTreeObserver.OnGlobalLayoutListener) this.f11423t.getValue());
        }
    }

    public void LLJJIJIL() {
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJIJ);
            }
        }), new ALambdaS933S0100000_49(this, 191));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJIIZILJ);
            }
        }), new ALambdaS933S0100000_49(this, 202));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJIJI);
            }
        }), new ALambdaS933S0100000_49(this, 206));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJIL);
            }
        }), new ALambdaS933S0100000_49(this, 207));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1EHE) obj).LJJIJIIJIL);
            }
        }), new ALambdaS933S0100000_49(this, 182));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJJIFFI;
            }
        }), new ALambdaS933S0100000_49(this, 183));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((C1EHE) obj).LJJII);
            }
        }), new ALambdaS933S0100000_49(this, 184));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJJIII;
            }
        }), new ALambdaS933S0100000_49(this, 185));
        LiveState<V> liveState = getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJJIIJZLJL;
            }
        });
        LiveState<V> liveState2 = getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJJIIJ);
            }
        });
        liveState.getClass();
        Intrinsics.checkNotNullParameter(liveState2, "liveState");
        LiveState2.LIZ(new LiveState2(liveState, liveState2), this, new ALambdaS954S0100000_17(this, 26));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJJIIZ);
            }
        }), new ALambdaS933S0100000_49(this, 186));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJIJJ;
            }
        }), new ALambdaS933S0100000_49(this, 187));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$24
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJJ);
            }
        }), new ALambdaS933S0100000_49(this, 188));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$26
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJJIJLIJ);
            }
        }), new ALambdaS933S0100000_49(this, 189));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$28
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJJIL);
            }
        }), new ALambdaS933S0100000_49(this, BuildConfig.VERSION_CODE));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$30
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1EHE) obj).LJJIJIL);
            }
        }), new ALambdaS933S0100000_49(this, 192));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$32
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1EHE) obj).LJJI);
            }
        }), new ALambdaS933S0100000_49(this, 193));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$34
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1EHE) obj).LJJIJL);
            }
        }), new ALambdaS933S0100000_49(this, 194));
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$36
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJJIZ;
            }
        }, null, new ALambdaS933S0100000_49(this, 195), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$38
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJJJ;
            }
        }, null, new ALambdaS933S0100000_49(this, 196), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$40
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJJJI;
            }
        }, null, new ALambdaS933S0100000_49(this, 197), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$42
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJJJJ;
            }
        }, null, new ALambdaS933S0100000_49(this, 198), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$44
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJJJIL;
            }
        }, null, new ALambdaS933S0100000_49(this, 199), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$46
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJJJJI;
            }
        }, null, new ALambdaS933S0100000_49(this, CameraPositionSearchWaitTime.DEFAULT), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$48
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJJJJIZL;
            }
        }, null, new ALambdaS933S0100000_49(this, 201), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$50
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJJJJJ;
            }
        }, null, new ALambdaS933S0100000_49(this, 203), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$52
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJJJJJL;
            }
        }, null, new ALambdaS933S0100000_49(this, 204), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene$initObserver$54
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJJJJL;
            }
        }, null, new ALambdaS933S0100000_49(this, 205), 2, null);
    }

    public void LLJJJ(int i) {
        HashTagMentionEditText hashTagMentionEditText = this.d;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.setAligin(i);
        }
    }

    public void LLJJL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashTagMentionEditText hashTagMentionEditText = this.d;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.setFontType(type);
        }
    }

    private final void LLJLLIL(boolean z) {
        Window window;
        Window window2;
        Window window3;
        Integer numValueOf = null;
        if (z) {
            Activity activity = getActivity();
            if (activity != null && (window3 = activity.getWindow()) != null) {
                numValueOf = Integer.valueOf(window3.getNavigationBarColor());
            }
            this.v = numValueOf;
            Activity activity2 = getActivity();
            if (activity2 != null && (window2 = activity2.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1B1B1B"));
                return;
            }
            return;
        }
        Integer num = this.v;
        if (num != null) {
            int iIntValue = num.intValue();
            Activity activity3 = getActivity();
            if (activity3 != null && (window = activity3.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, iIntValue);
            }
        }
        this.v = null;
    }

    public void LLJLIL(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        int length = content.length();
        if (length > getUiStates().getState().LJJIJ) {
            LLJLLL(TextLengthState.Exceed, length);
        } else if (length > getUiStates().getState().LJJIIZI) {
            LLJLLL(TextLengthState.Large, length);
        } else {
            LLJLLL(TextLengthState.Normal, length);
        }
        HashTagMentionEditText hashTagMentionEditText = this.d;
        if (hashTagMentionEditText != null && hashTagMentionEditText.getLineCount() > 18) {
            if (this.u) {
                CreativeStyleToastFactory.LIZJ(getSceneContext(), "超过行数限制");
                this.u = false;
                return;
            }
            return;
        }
        this.u = true;
    }

    public void LLJJJIL(int i, TextStickerEditText.FillMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        HashTagMentionEditText hashTagMentionEditText = this.d;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.LIZJ(i, mode);
        }
    }

    public final void LLJLLL(TextLengthState textLengthState, int i) {
        int i2 = C774900ULd.LIZ[textLengthState.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    FrameLayout frameLayout = this.f;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(0);
                    }
                    TextView textView = this.g;
                    if (textView != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(i);
                        sb.append(" 字");
                        textView.setText(StringBuilderCache.release(sb));
                    }
                    TextView textView2 = this.g;
                    if (textView2 != null) {
                        Activity activity = getActivity();
                        Intrinsics.checkNotNull(activity);
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f061b6e));
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            FrameLayout frameLayout2 = this.f;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            TextView textView3 = this.g;
            if (textView3 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i);
                sb2.append(" 字");
                textView3.setText(StringBuilderCache.release(sb2));
            }
            TextView textView4 = this.g;
            if (textView4 == null) {
                return;
            }
            Activity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2, R.color.__res_0x7f061b77));
            return;
        }
        FrameLayout frameLayout3 = this.f;
        if (frameLayout3 == null) {
            return;
        }
        frameLayout3.setVisibility(8);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        HashTagMentionEditText hashTagMentionEditText = this.d;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.addTextChangedListener(new TextWatcher(this) { // from class: X.1EHM
                public final /* synthetic */ BaseNativeTextInputScene<C1EHH> a;

                {
                    this.a = this;
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    this.a.getUiActions().LJJIIJ().invoke(editable);
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    this.a.getUiActions().LJIIJ().invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    this.a.getUiActions().LIZJ().invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
                }
            });
        }
        HashTagStickerListView hashTagStickerListView = (HashTagStickerListView) findViewById(R.id.ryq);
        this.l = hashTagStickerListView;
        if (hashTagStickerListView != null) {
            hashTagStickerListView.setCommonMobParams(new ALambdaS880S0100000_49(this, (BaseNativeTextInputScene<C1EHH>) 177));
        }
        HashTagStickerListView hashTagStickerListView2 = this.l;
        if (hashTagStickerListView2 != null) {
            hashTagStickerListView2.setOnHashTagItemClickListener(getUiActions());
        }
        HashTagStickerListView hashTagStickerListView3 = this.l;
        if (hashTagStickerListView3 != null) {
            hashTagStickerListView3.setOnHashTagCanShowListener(getUiActions());
        }
        HashTagStickerListView hashTagStickerListView4 = this.l;
        if (hashTagStickerListView4 != null) {
            Function0<C738400Sr5> unit = getUiActions().LJ();
            Intrinsics.checkNotNullParameter(unit, "unit");
            hashTagStickerListView4.d = unit;
        }
        HashTagMentionEditText hashTagMentionEditText2 = this.d;
        if (hashTagMentionEditText2 != null) {
            this.o = new HashTagModule(hashTagMentionEditText2, getUiActions());
        }
        AtFriendViewDelegate atFriendViewDelegate = (AtFriendViewDelegate) findViewById(R.id.rys);
        this.f11422m = atFriendViewDelegate;
        if (atFriendViewDelegate != null) {
            atFriendViewDelegate.LJ(getUiActions().LJIL().invoke());
        }
        AtFriendViewDelegate atFriendViewDelegate2 = this.f11422m;
        if (atFriendViewDelegate2 != null) {
            atFriendViewDelegate2.setAtFriendViewCallback(getUiActions());
        }
        AtFriendViewDelegate atFriendViewDelegate3 = this.f11422m;
        if (atFriendViewDelegate3 != null) {
            atFriendViewDelegate3.setOnMentionShowListener(getUiActions());
        }
        AtFriendViewDelegate atFriendViewDelegate4 = this.f11422m;
        if (atFriendViewDelegate4 != null) {
            atFriendViewDelegate4.LIZ(getUiActions().LJIIIIZZ().invoke(), getUiActions().LJIILLIIL().invoke(), getUiActions().LJI().invoke());
        }
        HashTagMentionEditText hashTagMentionEditText3 = this.d;
        if (hashTagMentionEditText3 != null) {
            this.n = new C1636250sZY(hashTagMentionEditText3, getUiActions());
        }
        LLJJIJIIJIL();
        LLJJIJIL();
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2de4, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJZIJLIL(CharSequence content, String fontType, int i, TextStickerEditText.FillMode fontMode, int i2) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        HashTagMentionEditText hashTagMentionEditText = this.e;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.setText(content);
        }
        HashTagMentionEditText hashTagMentionEditText2 = this.e;
        if (hashTagMentionEditText2 != null) {
            hashTagMentionEditText2.setFontType(fontType);
        }
        HashTagMentionEditText hashTagMentionEditText3 = this.e;
        if (hashTagMentionEditText3 != null) {
            hashTagMentionEditText3.LIZJ(i, fontMode);
        }
        HashTagMentionEditText hashTagMentionEditText4 = this.e;
        if (hashTagMentionEditText4 != null) {
            hashTagMentionEditText4.setAligin(i2);
        }
    }
}
