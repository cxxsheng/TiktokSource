package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom;

import X.C0GND;
import X.C0GOH;
import X.C0GOJ;
import X.C0GX6;
import X.C0GX8;
import X.C0GXC;
import X.C0GXD;
import X.C0GXE;
import X.C0GXG;
import X.C0GXI;
import X.C1386110m46;
import X.C1386130m48;
import X.C1927807a5;
import X.C2268221DjV;
import X.C421100GWj;
import X.C421110GWk;
import X.C421420GXp;
import X.C706770RhA;
import X.InterfaceC1372650liO;
import X.InterfaceC1386040m3z;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS22S0200000_9;
import Y.ACListenerS40S0100000_2;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spannable;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.RotateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.property.AICreationLoraUgcCustomKeywordsConfig;
import com.ss.android.ugc.aweme.property.AICreationLoraUgcRefImage;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelScene;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.views.roundcorner.RoundCornerFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitSwitchAvatarView;
import com.ss.android.ugc.tools.utils.KeyboardMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class AICreationLoraCustomPanelScene extends UIScene<C0GOH, C0GOJ> {
    public View A;
    public boolean B;
    public final Lazy C = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(491));
    public String D;
    public InterfaceC1386040m3z E;
    public InputMethodManager F;
    public KeyboardMonitor G;
    public final C0GXI H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f12246J;
    public final C0GX8 K;
    public final Lazy L;
    public boolean M;
    public Boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final Function1<C421110GWk, Unit> f12247O;
    public final C0GXE P;
    public final Regex Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public TextView a;
    public ImageView b;
    public View c;
    public ViewGroup d;
    public RoundCornerFrameLayout e;
    public View f;
    public ConstraintLayout g;
    public WrapFlowLayout h;
    public ImageView i;
    public DmtEditText j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f12248m;
    public TextView n;
    public RoundCornerFrameLayout o;
    public View p;
    public SmartImageView q;
    public SmartImageView r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public LoraMultiPortraitSwitchAvatarView f12249t;
    public View u;
    public RoundCornerFrameLayout v;
    public View w;
    public RoundCornerFrameLayout x;
    public RadioGroup y;
    public View z;

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        LLJLLIL(0);
    }

    public final boolean LLJJL() {
        return ((Boolean) this.C.getValue()).booleanValue();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        getLifecycle().removeObserver(this.K);
        this.G = null;
        EventBus.getDefault().unregister(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
    public final void LLJLLL() {
        SmartImageView smartImageView = null;
        if (AICreationLoraUgcRefImage.LIZ()) {
            View view = this.u;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("oldLoraImageGroup");
                view = null;
            }
            view.setVisibility(4);
            SmartImageView smartImageView2 = this.q;
            if (smartImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topLoraImageView");
            } else {
                smartImageView = smartImageView2;
            }
            smartImageView.setVisibility(4);
            return;
        }
        SmartImageView smartImageView3 = this.q;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLoraImageView");
            smartImageView3 = null;
        }
        smartImageView3.setVisibility(4);
        ?? r0 = this.u;
        if (r0 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("oldLoraImageGroup");
        } else {
            smartImageView = r0;
        }
        smartImageView.setVisibility(4);
    }

    public final void LLJJIJIIJIL() {
        this.N = Boolean.valueOf(this.M);
        if (!this.M) {
            DmtEditText dmtEditText = this.j;
            WrapFlowLayout wrapFlowLayout = null;
            if (dmtEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                dmtEditText = null;
            }
            dmtEditText.clearFocus();
            InputMethodManager inputMethodManager = this.F;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(requireActivity().getWindow()).getWindowToken(), 0);
            }
            WrapFlowLayout wrapFlowLayout2 = this.h;
            if (wrapFlowLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsContainer");
            } else {
                wrapFlowLayout = wrapFlowLayout2;
            }
            TimonTransmit.android_view_View_postDelayed(wrapFlowLayout, new Runnable() { // from class: X.0GOj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getUiActions().LIZLLL.invoke();
                }
            }, 200L);
        } else {
            getUiActions().LIZLLL.invoke();
        }
        AIGCMobUtils.LJJL("add");
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0GXI] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0GX8] */
    public AICreationLoraCustomPanelScene() {
        String strLIZ;
        if (LLJJL()) {
            strLIZ = C0GND.LIZ();
        } else {
            strLIZ = null;
        }
        this.D = strLIZ;
        this.H = new InterfaceC1372650liO() { // from class: X.0GXI
            @Override // X.InterfaceC1372650liO
            public final void onKeyboardHeightChanged(int i) {
                this.LIZ.LLJLLIL(i);
            }
        };
        this.K = new LifecycleEventObserver() { // from class: X.0GX8
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
                Intrinsics.checkNotNullParameter(event, "event");
                int i = C2369409Ab.LIZ[event.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene = this.a;
                            C0GXI c0gxi = aICreationLoraCustomPanelScene.H;
                            KeyboardMonitor keyboardMonitor = aICreationLoraCustomPanelScene.G;
                            if (keyboardMonitor != null) {
                                keyboardMonitor.LJ(c0gxi);
                            }
                            KeyboardMonitor keyboardMonitor2 = this.a.G;
                            if (keyboardMonitor2 != null) {
                                keyboardMonitor2.LJFF();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene2 = this.a;
                    C0GXI c0gxi2 = aICreationLoraCustomPanelScene2.H;
                    KeyboardMonitor keyboardMonitor3 = aICreationLoraCustomPanelScene2.G;
                    if (keyboardMonitor3 == null) {
                        return;
                    }
                    keyboardMonitor3.LJ(c0gxi2);
                    return;
                }
                View view = this.a.c;
                DmtEditText dmtEditText = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                    view = null;
                }
                final AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene3 = this.a;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0GX9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        KeyboardMonitor keyboardMonitor4 = aICreationLoraCustomPanelScene3.G;
                        if (keyboardMonitor4 != null) {
                            keyboardMonitor4.LJI();
                        }
                        AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene4 = aICreationLoraCustomPanelScene3;
                        C0GXI c0gxi3 = aICreationLoraCustomPanelScene4.H;
                        KeyboardMonitor keyboardMonitor5 = aICreationLoraCustomPanelScene4.G;
                        if (keyboardMonitor5 != null) {
                            keyboardMonitor5.LIZ(c0gxi3);
                        }
                    }
                });
                DmtEditText dmtEditText2 = this.a.j;
                if (dmtEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                } else {
                    dmtEditText = dmtEditText2;
                }
                final AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene4 = this.a;
                TimonTransmit.android_view_View_postDelayed(dmtEditText, new Runnable() { // from class: X.0GX7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (Intrinsics.areEqual(aICreationLoraCustomPanelScene4.N, Boolean.FALSE)) {
                            AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene5 = aICreationLoraCustomPanelScene4;
                            DmtEditText dmtEditText3 = aICreationLoraCustomPanelScene5.j;
                            if (dmtEditText3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                                dmtEditText3 = null;
                            }
                            dmtEditText3.requestFocus();
                            InputMethodManager inputMethodManager = aICreationLoraCustomPanelScene5.F;
                            if (inputMethodManager != null) {
                                inputMethodManager.showSoftInput(dmtEditText3, 1);
                            }
                        }
                    }
                }, 200L);
            }
        };
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 407));
        this.M = true;
        this.f12247O = new ALambdaS893S0100000_9(this, 395);
        C0GXE c0gxe = new C0GXE();
        c0gxe.LIZ = new C0GXG() { // from class: X.0GXv
            @Override // X.C0GXG
            public final Spannable LIZ(C421420GXp keyword) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(keyword.a.LIZIZ);
                sb.append((char) 65292);
                return C430650Gns.LIZ(StringBuilderCache.release(sb), keyword);
            }

            @Override // X.C0GXG
            public final void LIZIZ(DmtEditText editText, Function1 function1) {
                Intrinsics.checkNotNullParameter(editText, "editText");
                editText.setText((CharSequence) null);
                editText.setEditableFactory(new C430660Gnt(new C421450GXs(AFLambdaS362S0000000_9.get$arr$(233), function1) { // from class: X.0GXr
                    public final Function1<Object, Boolean> a;
                    public final Function1<C421110GWk, Unit> b;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(removePredicate, "removePredicate");
                        this.a = removePredicate;
                        this.b = function1;
                    }

                    @Override // X.C421450GXs, android.text.SpanWatcher
                    public final void onSpanChanged(Spannable text, Object what, int i, int i2, int i3, int i4) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        Intrinsics.checkNotNullParameter(what, "what");
                        if ((what instanceof InterfaceC421460GXt) && ((InterfaceC421460GXt) what).LIZ(text)) {
                            Object[] spans = text.getSpans(0, text.length(), Object.class);
                            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : spans) {
                                if ((obj instanceof InterfaceC421460GXt) && ((InterfaceC421460GXt) obj).LIZ(text) && this.a.invoke(obj).booleanValue()) {
                                    arrayList.add(obj);
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                text.removeSpan(next);
                                Function1<C421110GWk, Unit> function12 = this.b;
                                if (function12 != null) {
                                    Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.editor.method.AICreationArtStyleKeywordSpan");
                                    function12.invoke(((C421420GXp) next).a);
                                }
                            }
                            return;
                        }
                        if (what instanceof C421440GXr) {
                            Object[] spans2 = text.getSpans(0, text.length(), Object.class);
                            Intrinsics.checkNotNullExpressionValue(spans2, "getSpans(...)");
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : spans2) {
                                if ((obj2 instanceof InterfaceC421460GXt) && ((InterfaceC421460GXt) obj2).LIZ(text) && this.a.invoke(obj2).booleanValue()) {
                                    arrayList2.add(obj2);
                                }
                            }
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                Object next2 = it2.next();
                                text.removeSpan(next2);
                                Function1<C421110GWk, Unit> function13 = this.b;
                                if (function13 != null) {
                                    Intrinsics.checkNotNull(next2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.editor.method.AICreationArtStyleKeywordSpan");
                                    function13.invoke(((C421420GXp) next2).a);
                                }
                            }
                        }
                    }
                }));
                editText.setOnKeyListener(new View.OnKeyListener() { // from class: X.0GeZ
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                        if (i == 67 && keyEvent.getAction() == 0) {
                            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.EditText");
                            Editable text = ((EditText) view).getText();
                            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                            C1211350hWE.LIZ(text);
                            return false;
                        }
                        return false;
                    }
                });
            }
        };
        this.P = c0gxe;
        this.Q = new Regex("(.*?)[,，]");
        this.R = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(490));
        this.S = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(487));
        this.T = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(488));
        this.U = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(489));
    }

    public final void LLL() {
        float f;
        if (getActivity() == null) {
            return;
        }
        InterfaceC1386040m3z interfaceC1386040m3z = this.E;
        if (interfaceC1386040m3z != null && interfaceC1386040m3z.isShowing()) {
            InterfaceC1386040m3z interfaceC1386040m3z2 = this.E;
            if (interfaceC1386040m3z2 != null) {
                interfaceC1386040m3z2.dismiss();
                return;
            }
            return;
        }
        if (this.E == null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            C1386130m48 c1386130m48 = new C1386130m48();
            C1386110m46 c1386110m46 = c1386130m48.LIZ;
            c1386110m46.LJJIJ = true;
            c1386110m46.LJJIIJZLJL = true;
            c1386110m46.LJJIIZ = true;
            Activity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2, R.color.__res_0x7f0603d9);
            C1386110m46 c1386110m462 = c1386130m48.LIZ;
            c1386110m462.LJJIIZI = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            c1386110m462.LJIIIZ = 48;
            Activity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3);
            c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity3.getResources(), R.color.TextReverse));
            c1386130m48.LIZ(-1);
            if (IPadCommonServiceDelegate.INSTANCE.LJII()) {
                f = 1 + ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale - 1.15f) * 2);
            } else {
                f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
            }
            c1386130m48.LIZJ(14.0f / f);
            C1386110m46 c1386110m463 = c1386130m48.LIZ;
            c1386110m463.LJIIL = "选择“动图”可以生成动态实况写真";
            c1386110m463.LJJIII = true;
            c1386110m463.LIZLLL = true;
            c1386110m463.LJJII = false;
            c1386110m463.LJIIZILJ = true;
            c1386110m463.LJ = true;
            c1386110m463.LJFF = true;
            c1386110m463.LIZIZ = 2000L;
            this.E = CreativeStylePopoverFactory.LIZ(activity, 1675, c1386130m48);
        }
        View view = this.A;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeRatioInfo");
            view = null;
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0GXB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene = this.a;
                InterfaceC1386040m3z interfaceC1386040m3z3 = aICreationLoraCustomPanelScene.E;
                if (interfaceC1386040m3z3 != null) {
                    View view2 = aICreationLoraCustomPanelScene.A;
                    View view3 = null;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeRatioInfo");
                        view2 = null;
                    }
                    View view4 = this.a.A;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeRatioInfo");
                        view4 = null;
                    }
                    int i = -(view4.getMeasuredWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    View view5 = this.a.A;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeRatioInfo");
                    } else {
                        view3 = view5;
                    }
                    interfaceC1386040m3z3.LJII(view2, 48, false, 0.0f, i, -((view3.getMeasuredWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2));
                }
            }
        });
    }

    public static String LLLFF(String str) {
        return StringsKt__StringsKt.trim(str, ',', 65292);
    }

    public final boolean LLJJJ(CharSequence charSequence) {
        if (!StringsKt__StringsKt.endsWith$default(charSequence, (CharSequence) "，", false, 2, (Object) null) && !StringsKt__StringsKt.endsWith$default(charSequence, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public final List<C421420GXp> LLJJJIL(Editable editable) {
        C421420GXp[] c421420GXpArr = (C421420GXp[]) editable.getSpans(0, editable.length(), C421420GXp.class);
        if (c421420GXpArr != null) {
            ArrayList arrayList = new ArrayList(c421420GXpArr.length);
            for (C421420GXp c421420GXp : c421420GXpArr) {
                Intrinsics.checkNotNull(c421420GXp, "null cannot be cast to non-null type com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.editor.method.AICreationArtStyleKeywordSpan");
                arrayList.add(c421420GXp);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LLJZIJLIL(boolean z) {
        LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView = null;
        if (z) {
            LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView2 = this.f12249t;
            if (loraMultiPortraitSwitchAvatarView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loraPortraitSwitchView");
            } else {
                loraMultiPortraitSwitchAvatarView = loraMultiPortraitSwitchAvatarView2;
            }
            loraMultiPortraitSwitchAvatarView.setVisibility(0);
            return;
        }
        LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView3 = this.f12249t;
        if (loraMultiPortraitSwitchAvatarView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loraPortraitSwitchView");
        } else {
            loraMultiPortraitSwitchAvatarView = loraMultiPortraitSwitchAvatarView3;
        }
        loraMultiPortraitSwitchAvatarView.setVisibility(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v15, types: [android.view.View] */
    public final void LLJJIJIL(boolean z) {
        ImageView imageView = null;
        if (z) {
            View view = this.c;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                view = null;
            }
            view.setEnabled(true);
            if (AICreationLoraUgcRefImage.LIZ()) {
                View view2 = this.c;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                    view2 = null;
                }
                view2.setBackgroundTintList(null);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireSceneContext(), R.color.ConstTextInverse);
                TextView textView = this.a;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finishText");
                    textView = null;
                }
                textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                ImageView imageView2 = this.b;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finishButtonIcon");
                } else {
                    imageView = imageView2;
                }
                imageView.setImageTintList(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                return;
            }
            ?? r0 = this.c;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("finishButton");
            } else {
                imageView = r0;
            }
            imageView.setAlpha(1.0f);
            return;
        }
        if (AICreationLoraUgcRefImage.LIZ()) {
            View view3 = this.c;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                view3 = null;
            }
            view3.setEnabled(false);
            View view4 = this.c;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                view4 = null;
            }
            view4.setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF")));
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF");
            TextView textView2 = this.a;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finishText");
                textView2 = null;
            }
            textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            ImageView imageView3 = this.b;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finishButtonIcon");
            } else {
                imageView = imageView3;
            }
            imageView.setImageTintList(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
            return;
        }
        ?? r02 = this.c;
        if (r02 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButton");
        } else {
            imageView = r02;
        }
        imageView.setAlpha(0.5f);
    }

    public final boolean LLJLIL(String str) {
        boolean z;
        boolean z2;
        C421100GWj c421100GWj;
        if (str.length() >= AICreationLoraUgcCustomKeywordsConfig.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (str.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        TextView textView = null;
        if (z2) {
            WrapFlowLayout wrapFlowLayout = this.h;
            if (wrapFlowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsContainer");
                wrapFlowLayout = null;
            }
            Iterator<View> it = new C0GXD(wrapFlowLayout).iterator();
            while (true) {
                C0GXC c0gxc = (C0GXC) it;
                if (!c0gxc.hasNext()) {
                    break;
                }
                View view = (View) c0gxc.next();
                if ((view instanceof C421100GWj) && (c421100GWj = (C421100GWj) view) != null) {
                    c421100GWj.a = false;
                    c421100GWj.LJIJJ();
                }
            }
            TextView textView2 = this.f12248m;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputTipsTextView");
            } else {
                textView = textView2;
            }
            textView.setText("");
        } else if (z) {
            TextView textView3 = this.f12248m;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputTipsTextView");
            } else {
                textView = textView3;
            }
            textView.setText(getString(R.string.__res_0x7f1103c9, Integer.valueOf(AICreationLoraUgcCustomKeywordsConfig.LIZ())));
        } else {
            TextView textView4 = this.f12248m;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputTipsTextView");
            } else {
                textView = textView4;
            }
            textView.setText("");
        }
        if (str.length() == 0) {
            return true;
        }
        return false;
    }

    public final void LLJLLIL(int i) {
        if (i == this.I) {
            return;
        }
        this.I = i;
        DmtEditText dmtEditText = null;
        if (i > 0) {
            if (!this.f12246J) {
                this.f12246J = true;
            }
            ViewGroup viewGroup = this.d;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                viewGroup = null;
            }
            int height = viewGroup.getHeight();
            View view = this.c;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                view = null;
            }
            if (height - i < view.getTop()) {
                View view2 = this.c;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                    view2 = null;
                }
                ViewExKt.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + i, view2);
            } else {
                View view3 = this.c;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                    view3 = null;
                }
                ViewExKt.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view3);
            }
            if (AICreationLoraUgcRefImage.LIZ()) {
                ImageView imageView = this.i;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsExpandButton");
                    imageView = null;
                }
                imageView.setVisibility(0);
                if (LLJJL()) {
                    View view4 = this.w;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keywordsRefreshButtonNew");
                        view4 = null;
                    }
                    view4.setVisibility(8);
                }
            } else {
                ImageView imageView2 = this.i;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsExpandButton");
                    imageView2 = null;
                }
                float width = imageView2.getWidth() / 2.0f;
                ImageView imageView3 = this.i;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsExpandButton");
                    imageView3 = null;
                }
                RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 180.0f, width, imageView3.getHeight() / 2.0f);
                rotateAnimation.setFillAfter(true);
                rotateAnimation.setDuration(150L);
                ImageView imageView4 = this.i;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsExpandButton");
                    imageView4 = null;
                }
                imageView4.startAnimation(rotateAnimation);
            }
            this.M = false;
            View view5 = this.f;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsHeader");
                view5 = null;
            }
            view5.setPadding(view5.getPaddingLeft(), view5.getPaddingTop(), view5.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (AICreationLoraUgcRefImage.LIZ()) {
                TextView textView = this.n;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("legalTextView");
                    textView = null;
                }
                textView.setVisibility(8);
            }
            WrapFlowLayout wrapFlowLayout = this.h;
            if (wrapFlowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsContainer");
                wrapFlowLayout = null;
            }
            wrapFlowLayout.setVisibility(8);
            View view6 = this.l;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsRefreshButton");
                view6 = null;
            }
            view6.setVisibility(8);
            RoundCornerFrameLayout roundCornerFrameLayout = this.x;
            if (roundCornerFrameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeLayout");
                roundCornerFrameLayout = null;
            }
            roundCornerFrameLayout.setVisibility(8);
            return;
        }
        if (!this.f12246J) {
            return;
        }
        this.f12246J = false;
        View view7 = this.c;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButton");
            view7 = null;
        }
        ViewExKt.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view7);
        if (AICreationLoraUgcRefImage.LIZ()) {
            ImageView imageView5 = this.i;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsExpandButton");
                imageView5 = null;
            }
            imageView5.setVisibility(8);
            if (LLJJL()) {
                View view8 = this.w;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsRefreshButtonNew");
                    view8 = null;
                }
                view8.setVisibility(0);
            }
        } else {
            ImageView imageView6 = this.i;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsExpandButton");
                imageView6 = null;
            }
            float width2 = imageView6.getWidth() / 2.0f;
            ImageView imageView7 = this.i;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsExpandButton");
                imageView7 = null;
            }
            RotateAnimation rotateAnimation2 = new RotateAnimation(180.0f, 360.0f, width2, imageView7.getHeight() / 2.0f);
            rotateAnimation2.setFillAfter(true);
            rotateAnimation2.setDuration(150L);
            ImageView imageView8 = this.i;
            if (imageView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsExpandButton");
                imageView8 = null;
            }
            imageView8.startAnimation(rotateAnimation2);
        }
        this.M = true;
        View view9 = this.f;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsHeader");
            view9 = null;
        }
        view9.setPadding(view9.getPaddingLeft(), view9.getPaddingTop(), view9.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        TextView textView2 = this.n;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legalTextView");
            textView2 = null;
        }
        textView2.setVisibility(0);
        WrapFlowLayout wrapFlowLayout2 = this.h;
        if (wrapFlowLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsContainer");
            wrapFlowLayout2 = null;
        }
        wrapFlowLayout2.setVisibility(0);
        if (!LLJJL()) {
            View view10 = this.l;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsRefreshButton");
                view10 = null;
            }
            view10.setVisibility(0);
        }
        if (LLJJL()) {
            RoundCornerFrameLayout roundCornerFrameLayout2 = this.x;
            if (roundCornerFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeLayout");
                roundCornerFrameLayout2 = null;
            }
            roundCornerFrameLayout2.setVisibility(0);
        }
        DmtEditText dmtEditText2 = this.j;
        if (dmtEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
        } else {
            dmtEditText = dmtEditText2;
        }
        dmtEditText.clearFocus();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        Object systemService;
        InputMethodManager inputMethodManager;
        int i;
        boolean z;
        int i2;
        float f;
        DisplayMetrics displayMetrics;
        final ViewGroup viewGroup;
        super.onActivityCreated(bundle);
        EventBus.getDefault().register(this);
        Context sceneContext = getSceneContext();
        if (sceneContext != null) {
            systemService = sceneContext.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if (systemService instanceof InputMethodManager) {
            inputMethodManager = (InputMethodManager) systemService;
        } else {
            inputMethodManager = null;
        }
        this.F = inputMethodManager;
        View viewRequireViewById = requireViewById(R.id._4g_res_0x7f0a0517);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.d = (ViewGroup) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.mz0);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.b = (ImageView) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id.pig);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.c = viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id._1_f_res_0x7f0ab7f3);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.a = (TextView) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.dpt);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.g = (ConstraintLayout) viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id._4_u_res_0x7f0acaf3);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.h = (WrapFlowLayout) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id.nw__res_0x7f0a5d22);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.i = (ImageView) viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id.hxk);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.j = (DmtEditText) viewRequireViewById8;
        View viewRequireViewById9 = requireViewById(R.id.i00);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        this.e = (RoundCornerFrameLayout) viewRequireViewById9;
        View viewRequireViewById10 = requireViewById(R.id.pky);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.f = viewRequireViewById10;
        View viewRequireViewById11 = requireViewById(R.id.pu0);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
        this.k = viewRequireViewById11;
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id.siv_user_lora_icon), "requireViewById(...)");
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id.tv_user_lora), "requireViewById(...)");
        View viewRequireViewById12 = requireViewById(R.id.vt_);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById12, "requireViewById(...)");
        this.l = viewRequireViewById12;
        View viewRequireViewById13 = requireViewById(R.id._2he_res_0x7f0ab933);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById13, "requireViewById(...)");
        this.f12248m = (TextView) viewRequireViewById13;
        View viewRequireViewById14 = requireViewById(R.id._2km_res_0x7f0ab9b8);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById14, "requireViewById(...)");
        this.n = (TextView) viewRequireViewById14;
        View viewRequireViewById15 = requireViewById(R.id.v83);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById15, "requireViewById(...)");
        this.o = (RoundCornerFrameLayout) viewRequireViewById15;
        View viewRequireViewById16 = requireViewById(R.id.ygn);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById16, "requireViewById(...)");
        this.q = (SmartImageView) viewRequireViewById16;
        View viewRequireViewById17 = requireViewById(R.id.ygk);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById17, "requireViewById(...)");
        this.r = (SmartImageView) viewRequireViewById17;
        View viewRequireViewById18 = requireViewById(R.id.nfq);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById18, "requireViewById(...)");
        this.s = viewRequireViewById18;
        View viewRequireViewById19 = requireViewById(R.id.j___res_0x7f0a45f7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById19, "requireViewById(...)");
        this.p = viewRequireViewById19;
        View viewRequireViewById20 = requireViewById(R.id.znk);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById20, "requireViewById(...)");
        this.f12249t = (LoraMultiPortraitSwitchAvatarView) viewRequireViewById20;
        View viewRequireViewById21 = requireViewById(R.id.j_9_res_0x7f0a45f6);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById21, "requireViewById(...)");
        this.u = viewRequireViewById21;
        View viewRequireViewById22 = requireViewById(R.id.v84);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById22, "requireViewById(...)");
        this.v = (RoundCornerFrameLayout) viewRequireViewById22;
        View viewRequireViewById23 = requireViewById(R.id.vt__res_0x7f0a8efd);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById23, "requireViewById(...)");
        this.w = viewRequireViewById23;
        View viewRequireViewById24 = requireViewById(R.id.iz4);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById24, "requireViewById(...)");
        this.x = (RoundCornerFrameLayout) viewRequireViewById24;
        View viewRequireViewById25 = requireViewById(R.id.fiv);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById25, "requireViewById(...)");
        this.y = (RadioGroup) viewRequireViewById25;
        View viewRequireViewById26 = requireViewById(R.id.fi1);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById26, "requireViewById(...)");
        this.z = viewRequireViewById26;
        View viewRequireViewById27 = requireViewById(R.id.kxc);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById27, "requireViewById(...)");
        this.A = viewRequireViewById27;
        if (LLJJL()) {
            RoundCornerFrameLayout roundCornerFrameLayout = this.x;
            if (roundCornerFrameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeLayout");
                roundCornerFrameLayout = null;
            }
            roundCornerFrameLayout.setVisibility(0);
            View view = this.l;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsRefreshButton");
                view = null;
            }
            view.setVisibility(8);
            View view2 = this.w;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsRefreshButtonNew");
                view2 = null;
            }
            view2.setVisibility(0);
            WrapFlowLayout wrapFlowLayout = this.h;
            if (wrapFlowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsContainer");
                wrapFlowLayout = null;
            }
            IMExtKt.LJIILL(wrapFlowLayout, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            WrapFlowLayout wrapFlowLayout2 = this.h;
            if (wrapFlowLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsContainer");
                wrapFlowLayout2 = null;
            }
            IMExtKt.setBottomMargin(wrapFlowLayout2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.enableTransitionType(4);
            layoutTransition.disableTransitionType(2);
            layoutTransition.disableTransitionType(3);
            layoutTransition.setDuration(150L);
            ViewGroup viewGroup2 = this.d;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                viewGroup2 = null;
            }
            viewGroup2.setLayoutTransition(null);
            RoundCornerFrameLayout roundCornerFrameLayout2 = this.o;
            if (roundCornerFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refImgEntry");
                roundCornerFrameLayout2 = null;
            }
            roundCornerFrameLayout2.setLayoutTransition(layoutTransition);
            RoundCornerFrameLayout roundCornerFrameLayout3 = this.v;
            if (roundCornerFrameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refImageEntryNew");
                roundCornerFrameLayout3 = null;
            }
            roundCornerFrameLayout3.setLayoutTransition(layoutTransition);
            WrapFlowLayout wrapFlowLayout3 = this.h;
            if (wrapFlowLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsContainer");
                wrapFlowLayout3 = null;
            }
            wrapFlowLayout3.setLayoutTransition(layoutTransition);
            RoundCornerFrameLayout roundCornerFrameLayout4 = this.x;
            if (roundCornerFrameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeLayout");
                roundCornerFrameLayout4 = null;
            }
            roundCornerFrameLayout4.setLayoutTransition(layoutTransition);
        } else {
            ViewGroup viewGroup3 = this.d;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                viewGroup3 = null;
            }
            LayoutTransition layoutTransition2 = viewGroup3.getLayoutTransition();
            layoutTransition2.enableTransitionType(4);
            layoutTransition2.setDuration(150L);
            RoundCornerFrameLayout roundCornerFrameLayout5 = this.e;
            if (roundCornerFrameLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsLayout");
                roundCornerFrameLayout5 = null;
            }
            roundCornerFrameLayout5.setLayoutTransition(null);
            RoundCornerFrameLayout roundCornerFrameLayout6 = this.v;
            if (roundCornerFrameLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refImageEntryNew");
                roundCornerFrameLayout6 = null;
            }
            roundCornerFrameLayout6.setLayoutTransition(null);
            RoundCornerFrameLayout roundCornerFrameLayout7 = this.o;
            if (roundCornerFrameLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refImgEntry");
                roundCornerFrameLayout7 = null;
            }
            roundCornerFrameLayout7.setLayoutTransition(null);
            RoundCornerFrameLayout roundCornerFrameLayout8 = this.x;
            if (roundCornerFrameLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeLayout");
                roundCornerFrameLayout8 = null;
            }
            roundCornerFrameLayout8.setLayoutTransition(null);
        }
        View viewFindViewById = findViewById(R.id.back_btn);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 966));
        }
        View view3 = this.f;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsHeader");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS22S0200000_9(view3, this, 7));
        final ImageView imageView = this.i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsExpandButton");
            imageView = null;
        }
        float f2 = 20;
        final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ViewParent parent = imageView.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            if (viewGroup.getTouchDelegate() == null) {
                viewGroup.setTouchDelegate(new C1927807a5(imageView));
            }
            TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0GXZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1927807a5 c1927807a5;
                    Map<View, Rect> map;
                    Rect rect = new Rect();
                    C847350X5u.LIZIZ(viewGroup, imageView, rect);
                    rect.inset(-iRoundToInt, -iRoundToInt2);
                    TouchDelegate touchDelegate = viewGroup.getTouchDelegate();
                    if ((touchDelegate instanceof C1927807a5) && (c1927807a5 = (C1927807a5) touchDelegate) != null && (map = c1927807a5.LIZ) != null) {
                        map.put(imageView, rect);
                    }
                }
            });
        }
        RoundCornerFrameLayout roundCornerFrameLayout9 = this.o;
        if (roundCornerFrameLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refImgEntry");
            roundCornerFrameLayout9 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundCornerFrameLayout9, new ACListenerS16S0200000_2(roundCornerFrameLayout9, this, 967));
        RoundCornerFrameLayout roundCornerFrameLayout10 = this.v;
        if (roundCornerFrameLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refImageEntryNew");
            roundCornerFrameLayout10 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundCornerFrameLayout10, new ACListenerS16S0200000_2(roundCornerFrameLayout10, this, 968));
        View view4 = this.c;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButton");
            view4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS22S0200000_9(view4, this, 8));
        View view5 = this.l;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsRefreshButton");
            view5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS22S0200000_9(view5, this, 9));
        View view6 = this.w;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsRefreshButtonNew");
            view6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS22S0200000_9(view6, this, 10));
        if (AICreationLoraUgcRefImage.LIZ()) {
            ImageView imageView2 = this.i;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsExpandButton");
                imageView2 = null;
            }
            ViewExtentionKt.LIZIZ(imageView2, !this.M);
            if (LLJJL()) {
                View view7 = this.w;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsRefreshButtonNew");
                    view7 = null;
                }
                ViewExtentionKt.LIZIZ(view7, this.M);
            }
        } else if (this.M) {
            ImageView imageView3 = this.i;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsExpandButton");
                imageView3 = null;
            }
            imageView3.setRotation(180.0f);
        } else {
            ImageView imageView4 = this.i;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsExpandButton");
                imageView4 = null;
            }
            imageView4.setRotation(0.0f);
        }
        C0GXE c0gxe = this.P;
        DmtEditText dmtEditText = this.j;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
            dmtEditText = null;
        }
        c0gxe.LIZIZ(dmtEditText, this.f12247O);
        DmtEditText dmtEditText2 = this.j;
        if (dmtEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
            dmtEditText2 = null;
        }
        dmtEditText2.addTextChangedListener(new TextWatcher() { // from class: X.0GUP
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                boolean z2 = true;
                if (AICreationLoraUgcRefImage.LIZ()) {
                    AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene = this.a;
                    if (aICreationLoraCustomPanelScene.LLJLIL(string) && this.a.getUiStates().getState().LJIIIZ == null) {
                        z2 = false;
                    }
                    aICreationLoraCustomPanelScene.LLJJIJIL(z2);
                    return;
                }
                this.a.LLJJIJIL(!r1.LLJLIL(string));
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                int length;
                if (charSequence != null) {
                    length = charSequence.length();
                } else {
                    length = 0;
                }
                if (length > 0) {
                    DmtEditText dmtEditText3 = this.a.j;
                    if (dmtEditText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                        dmtEditText3 = null;
                    }
                    dmtEditText3.setTypeface(null, 1);
                    return;
                }
                DmtEditText dmtEditText4 = this.a.j;
                if (dmtEditText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                    dmtEditText4 = null;
                }
                dmtEditText4.setTypeface(null, 0);
            }
        });
        DmtEditText dmtEditText3 = this.j;
        if (dmtEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
            dmtEditText3 = null;
        }
        dmtEditText3.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(AICreationLoraUgcCustomKeywordsConfig.LIZ())});
        DmtEditText dmtEditText4 = this.j;
        if (dmtEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
            dmtEditText4 = null;
        }
        dmtEditText4.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0GXH
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                if (keyEvent == null || keyEvent.getKeyCode() != 66) {
                    return false;
                }
                return true;
            }
        });
        View view8 = this.s;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refImageDeleteButton");
            view8 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, new ACListenerS16S0200000_2(view8, this, 969));
        if (AICreationLoraUgcRefImage.LIZ()) {
            if (LLJJL()) {
                RoundCornerFrameLayout roundCornerFrameLayout11 = this.v;
                if (roundCornerFrameLayout11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("refImageEntryNew");
                    roundCornerFrameLayout11 = null;
                }
                roundCornerFrameLayout11.setVisibility(0);
                RoundCornerFrameLayout roundCornerFrameLayout12 = this.o;
                if (roundCornerFrameLayout12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("refImgEntry");
                    roundCornerFrameLayout12 = null;
                }
                i = 8;
                roundCornerFrameLayout12.setVisibility(8);
            } else {
                RoundCornerFrameLayout roundCornerFrameLayout13 = this.o;
                if (roundCornerFrameLayout13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("refImgEntry");
                    roundCornerFrameLayout13 = null;
                }
                roundCornerFrameLayout13.setVisibility(0);
                RoundCornerFrameLayout roundCornerFrameLayout14 = this.v;
                if (roundCornerFrameLayout14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("refImageEntryNew");
                    roundCornerFrameLayout14 = null;
                }
                i = 8;
                roundCornerFrameLayout14.setVisibility(8);
            }
            requireViewById(R.id.j_9_res_0x7f0a45f6).setVisibility(i);
            View view9 = this.u;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("oldLoraImageGroup");
                view9 = null;
            }
            view9.setVisibility(i);
            SmartImageView smartImageView = this.q;
            if (smartImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topLoraImageView");
                smartImageView = null;
            }
            smartImageView.setVisibility(0);
            DmtEditText dmtEditText5 = this.j;
            if (dmtEditText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                dmtEditText5 = null;
            }
            dmtEditText5.setHint(getString(R.string.__res_0x7f1103bc));
            ImageView imageView5 = this.b;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finishButtonIcon");
                imageView5 = null;
            }
            imageView5.setVisibility(0);
            if (C706770RhA.LJI(requireSceneContext()) < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 700, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                z = true;
            } else {
                z = false;
            }
            WrapFlowLayout wrapFlowLayout4 = this.h;
            if (wrapFlowLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsContainer");
                wrapFlowLayout4 = null;
            }
            if (z) {
                i2 = 2;
            } else {
                i2 = 3;
            }
            wrapFlowLayout4.setMaxRows(i2);
            ConstraintSet constraintSet = new ConstraintSet();
            ConstraintLayout constraintLayout = this.g;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsRootContainer");
                constraintLayout = null;
            }
            constraintSet.clone(constraintLayout);
            if (LLJJL()) {
                f = 11;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = (float) 11.5d;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            if (z) {
                WrapFlowLayout wrapFlowLayout5 = this.h;
                if (wrapFlowLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsContainer");
                    wrapFlowLayout5 = null;
                }
                constraintSet.LJI(wrapFlowLayout5.getId(), ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + (iRoundToInt3 * 2)) * 2) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                WrapFlowLayout wrapFlowLayout6 = this.h;
                if (wrapFlowLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsContainer");
                    wrapFlowLayout6 = null;
                }
                constraintSet.LJI(wrapFlowLayout6.getId(), ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + (iRoundToInt3 * 2)) * 3) + (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2));
            }
            ConstraintLayout constraintLayout2 = this.g;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsRootContainer");
                constraintLayout2 = null;
            }
            constraintSet.applyTo(constraintLayout2);
        } else {
            RoundCornerFrameLayout roundCornerFrameLayout15 = this.o;
            if (roundCornerFrameLayout15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refImgEntry");
                roundCornerFrameLayout15 = null;
            }
            roundCornerFrameLayout15.setVisibility(8);
            View view10 = this.u;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("oldLoraImageGroup");
                view10 = null;
            }
            view10.setVisibility(0);
            SmartImageView smartImageView2 = this.q;
            if (smartImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topLoraImageView");
                smartImageView2 = null;
            }
            smartImageView2.setVisibility(8);
            DmtEditText dmtEditText6 = this.j;
            if (dmtEditText6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                dmtEditText6 = null;
            }
            dmtEditText6.setHint(getString(R.string.__res_0x7f1103bb));
            WrapFlowLayout wrapFlowLayout7 = this.h;
            if (wrapFlowLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsContainer");
                wrapFlowLayout7 = null;
            }
            wrapFlowLayout7.setMaxRows(4);
            ImageView imageView6 = this.b;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finishButtonIcon");
                imageView6 = null;
            }
            imageView6.setVisibility(8);
            ConstraintSet constraintSet2 = new ConstraintSet();
            ConstraintLayout constraintLayout3 = this.g;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsRootContainer");
                constraintLayout3 = null;
            }
            constraintSet2.clone(constraintLayout3);
            WrapFlowLayout wrapFlowLayout8 = this.h;
            if (wrapFlowLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsContainer");
                wrapFlowLayout8 = null;
            }
            constraintSet2.LJI(wrapFlowLayout8.getId(), ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 11.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) * 4) + (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 3));
            ConstraintLayout constraintLayout4 = this.g;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsRootContainer");
                constraintLayout4 = null;
            }
            constraintSet2.applyTo(constraintLayout4);
        }
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        this.G = C0GX6.LIZ(activityRequireActivity);
        getLifecycle().addObserver(this.K);
        getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelScene$initObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0GOH) obj).LIZ);
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 390));
        getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelScene$initObservers$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0GOH) obj).LJ);
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 392));
        getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelScene$initObservers$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GOH) obj).LJI;
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 393));
        getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelScene$initObservers$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GOH) obj).LJII;
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 394));
        getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelScene$initObservers$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GOH) obj).LJIIIZ;
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 389));
        if (LLJJL()) {
            String strLIZ = getUiStates().getState().LJIIJJI;
            if (strLIZ == null) {
                strLIZ = C0GND.LIZ();
            }
            this.D = strLIZ;
            RadioGroup radioGroup = this.y;
            if (radioGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeRadioGroup");
                radioGroup = null;
            }
            String str = this.D;
            if (Intrinsics.areEqual(str, AigcMediaEnum.Image.getValue())) {
                View view11 = this.z;
                if (view11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeRadioSelectedView");
                    view11 = null;
                }
                view11.setTranslationX(0.0f);
                radioGroup.check(R.id.fiz);
            } else if (Intrinsics.areEqual(str, AigcMediaEnum.LivePhoto.getValue())) {
                View view12 = this.z;
                if (view12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeRadioSelectedView");
                    view12 = null;
                }
                view12.setTranslationX(UIUtils.dip2Px(getActivity(), 68.0f));
                radioGroup.check(R.id.fi0);
            }
            Keva keva = C0GND.LIZ;
            C2268221DjV.LIZ().getAccountService().getCurrentUserID();
            Keva keva2 = C0GND.LIZ;
            if (keva2 == null || !keva2.getBoolean("lora_generation_type_first_pop", false)) {
                LLL();
                if (keva2 != null) {
                    keva2.storeBoolean("lora_generation_type_first_pop", true);
                }
            }
            View view13 = this.A;
            if (view13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeRatioInfo");
                view13 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view13, new ACListenerS40S0100000_2(this, 3738));
            RadioGroup radioGroup2 = this.y;
            if (radioGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeRadioGroup");
                radioGroup2 = null;
            }
            radioGroup2.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.0GXA
                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup3, int i3) {
                    AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene = this.LIZ;
                    aICreationLoraCustomPanelScene.B = true;
                    View view14 = null;
                    if (i3 == R.id.fiz) {
                        View view15 = aICreationLoraCustomPanelScene.z;
                        if (view15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeRadioSelectedView");
                            view15 = null;
                        }
                        float[] fArr = new float[2];
                        View view16 = this.LIZ.z;
                        if (view16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeRadioSelectedView");
                        } else {
                            view14 = view16;
                        }
                        fArr[0] = view14.getTranslationX();
                        fArr[1] = 0.0f;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view15, "translationX", fArr);
                        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                        objectAnimatorOfFloat.setDuration(100L);
                        objectAnimatorOfFloat.start();
                        this.LIZ.D = AigcMediaEnum.Image.getValue();
                        AIGCMobUtils.LJIILIIL("image", this.LIZ.getUiStates().getState().LJIIIIZZ.LIZIZ);
                        return;
                    }
                    View view17 = aICreationLoraCustomPanelScene.z;
                    if (view17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeRadioSelectedView");
                        view17 = null;
                    }
                    float[] fArr2 = new float[2];
                    View view18 = this.LIZ.z;
                    if (view18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loraGenerateTypeRadioSelectedView");
                    } else {
                        view14 = view18;
                    }
                    fArr2[0] = view14.getTranslationX();
                    fArr2[1] = UIUtils.dip2Px(this.LIZ.getActivity(), 68.0f);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view17, "translationX", fArr2);
                    objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                    objectAnimatorOfFloat2.setDuration(100L);
                    objectAnimatorOfFloat2.start();
                    this.LIZ.D = AigcMediaEnum.LivePhoto.getValue();
                    AIGCMobUtils.LJIILIIL("livephoto", this.LIZ.getUiStates().getState().LJIIIIZZ.LIZIZ);
                }
            });
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AIGCMobUtils.LJJJJLI(getUiStates().getState().LJIIIIZZ.LIZIZ, getUiStates().getState().LJIIIIZZ.LIZLLL, getUiStates().getState().LJIIIIZZ.LIZJ, getUiStates().getState().LJIIIIZZ.LJII, getUiStates().getState().LJIIIIZZ.LJIIIIZZ, getUiStates().getState().LJIIIIZZ.LJIIIZ, getUiStates().getState().LJIIIIZZ.LJIIJ);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02c8, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
