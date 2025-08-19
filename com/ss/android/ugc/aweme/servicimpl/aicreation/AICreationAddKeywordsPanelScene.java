package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.AbstractC2260801DUd;
import X.C0GR3;
import X.C0GR9;
import X.C0GW5;
import X.C0GX0;
import X.C0GX1;
import X.C0GX3;
import X.C0GX6;
import X.C420990GVy;
import X.C421000GVz;
import X.C421260GWz;
import X.InterfaceC1372650liO;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationAddKeywordsPanelScene;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.KeyboardMonitor;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class AICreationAddKeywordsPanelScene extends UIScene<C421000GVz, C420990GVy> {
    public ViewGroup a;
    public ViewGroup b;
    public ViewGroup c;
    public ViewPagerBottomSheetBehavior<?> d;
    public DmtEditText e;
    public TextView f;
    public int k;

    /* renamed from: m, reason: collision with root package name */
    public InputMethodManager f12225m;
    public boolean n;
    public KeyboardMonitor r;

    /* renamed from: t, reason: collision with root package name */
    public int f12226t;
    public boolean u;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(469));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(468));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(466));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(467));
    public boolean l = true;
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 92));
    public final C0GW5 p = new TextWatcher() { // from class: X.0GW5
        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        /* JADX WARN: Removed duplicated region for block: B:64:0x018b  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x01a1  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void afterTextChanged(android.text.Editable r20) {
            /*
                Method dump skipped, instructions count: 523
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C0GW5.afterTextChanged(android.text.Editable):void");
        }
    };
    public final C0GX1 q = new C0GR3() { // from class: X.0GX1
        @Override // X.C0GR3
        public final boolean onKeyDown(int i, KeyEvent keyEvent) {
            boolean z;
            Scene parentScene;
            NavigationScene navigationSceneLIZ;
            if (this.a.isVisible() || ((parentScene = this.a.getParentScene()) != null && (navigationSceneLIZ = C682030QiM.LIZ(parentScene)) != null && C703150RbK.LIZ(navigationSceneLIZ, this.a))) {
                z = true;
            } else {
                z = false;
            }
            if (i != 4 || !z) {
                return false;
            }
            this.a.getUiActions().LIZ.invoke();
            return true;
        }
    };
    public final C421260GWz s = new InterfaceC1372650liO() { // from class: X.0GWz
        @Override // X.InterfaceC1372650liO
        public final void onKeyboardHeightChanged(int i) {
            AICreationAddKeywordsPanelScene aICreationAddKeywordsPanelScene = this.LIZ;
            if (i != aICreationAddKeywordsPanelScene.f12226t) {
                aICreationAddKeywordsPanelScene.f12226t = i;
                View view = null;
                if (i > 0) {
                    if (!aICreationAddKeywordsPanelScene.u) {
                        aICreationAddKeywordsPanelScene.u = true;
                    }
                    ViewGroup viewGroup = aICreationAddKeywordsPanelScene.b;
                    if (viewGroup == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                        viewGroup = null;
                    }
                    int height = viewGroup.getHeight();
                    ViewGroup viewGroup2 = aICreationAddKeywordsPanelScene.c;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                        viewGroup2 = null;
                    }
                    if (height - i < viewGroup2.getTop()) {
                        ViewGroup viewGroup3 = aICreationAddKeywordsPanelScene.c;
                        if (viewGroup3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                        } else {
                            view = viewGroup3;
                        }
                        ViewExKt.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + i, view);
                        return;
                    }
                    ViewGroup viewGroup4 = aICreationAddKeywordsPanelScene.c;
                    if (viewGroup4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                    } else {
                        view = viewGroup4;
                    }
                    ViewExKt.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view);
                    return;
                }
                if (!aICreationAddKeywordsPanelScene.u) {
                    return;
                }
                aICreationAddKeywordsPanelScene.u = false;
                ViewGroup viewGroup5 = aICreationAddKeywordsPanelScene.c;
                if (viewGroup5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                    viewGroup5 = null;
                }
                ViewExKt.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewGroup5);
                DmtEditText dmtEditText = aICreationAddKeywordsPanelScene.e;
                if (dmtEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                } else {
                    view = dmtEditText;
                }
                view.clearFocus();
            }
        }
    };
    public final C0GX0 v = new LifecycleEventObserver() { // from class: X.0GX0
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
            Intrinsics.checkNotNullParameter(event, "event");
            int i = C2369309Aa.LIZ[event.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        AICreationAddKeywordsPanelScene aICreationAddKeywordsPanelScene = this.a;
                        C421260GWz c421260GWz = aICreationAddKeywordsPanelScene.s;
                        KeyboardMonitor keyboardMonitor = aICreationAddKeywordsPanelScene.r;
                        if (keyboardMonitor != null) {
                            keyboardMonitor.LJ(c421260GWz);
                        }
                        KeyboardMonitor keyboardMonitor2 = this.a.r;
                        if (keyboardMonitor2 != null) {
                            keyboardMonitor2.LJFF();
                            return;
                        }
                        return;
                    }
                    return;
                }
                AICreationAddKeywordsPanelScene aICreationAddKeywordsPanelScene2 = this.a;
                C421260GWz c421260GWz2 = aICreationAddKeywordsPanelScene2.s;
                KeyboardMonitor keyboardMonitor3 = aICreationAddKeywordsPanelScene2.r;
                if (keyboardMonitor3 == null) {
                    return;
                }
                keyboardMonitor3.LJ(c421260GWz2);
                return;
            }
            ViewGroup viewGroup = this.a.c;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                viewGroup = null;
            }
            final AICreationAddKeywordsPanelScene aICreationAddKeywordsPanelScene3 = this.a;
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0GX2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    KeyboardMonitor keyboardMonitor4 = aICreationAddKeywordsPanelScene3.r;
                    if (keyboardMonitor4 != null) {
                        keyboardMonitor4.LJI();
                    }
                    AICreationAddKeywordsPanelScene aICreationAddKeywordsPanelScene4 = aICreationAddKeywordsPanelScene3;
                    C421260GWz c421260GWz3 = aICreationAddKeywordsPanelScene4.s;
                    KeyboardMonitor keyboardMonitor5 = aICreationAddKeywordsPanelScene4.r;
                    if (keyboardMonitor5 != null) {
                        keyboardMonitor5.LIZ(c421260GWz3);
                    }
                }
            });
        }
    };

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        C0GX3 c0gx3;
        super.onDestroyView();
        ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
        if ((componentCallbacks2RequireActivity instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2RequireActivity) != null) {
            c0gx3.LJJIJIIJIL(this.q);
        }
        getLifecycle().removeObserver(this.v);
        this.r = null;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        Object systemService;
        InputMethodManager inputMethodManager;
        int iRoundToInt;
        C0GX3 c0gx3;
        super.onActivityCreated(bundle);
        this.l = true;
        View viewFindViewById = findViewById(R.id._4f_res_0x7f0a0516);
        if (viewFindViewById != null) {
            if (this.n) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3000000"));
            } else {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
            }
        }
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
        this.f12225m = inputMethodManager;
        View viewRequireViewById = requireViewById(R.id._t_res_0x7f0a0614);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewRequireViewById;
        this.a = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerLayout");
            viewGroup = null;
        }
        if (this.n) {
            iRoundToInt = ((Number) this.o.getValue()).intValue() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 65, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        IMExtKt.LJIILL(viewGroup, iRoundToInt);
        View viewRequireViewById2 = requireViewById(R.id._u_res_0x7f0a0615);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.b = (ViewGroup) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id._2i__res_0x7f0ab97f);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.f = (TextView) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id._2i__res_0x7f0ab97e);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        DmtEditText dmtEditText = (DmtEditText) viewRequireViewById4;
        this.e = dmtEditText;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
            dmtEditText = null;
        }
        dmtEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0GX4
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (keyEvent == null || keyEvent.getKeyCode() != 66) {
                    return false;
                }
                return true;
            }
        });
        DmtEditText dmtEditText2 = this.e;
        if (dmtEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
            dmtEditText2 = null;
        }
        dmtEditText2.addTextChangedListener(this.p);
        DmtEditText dmtEditText3 = this.e;
        if (dmtEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
            dmtEditText3 = null;
        }
        TimonTransmit.android_view_View_postDelayed(dmtEditText3, new Runnable() { // from class: X.055J
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int length;
                DmtEditText dmtEditText4 = this.a.e;
                DmtEditText dmtEditText5 = null;
                if (dmtEditText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                    dmtEditText4 = null;
                }
                dmtEditText4.requestFocus();
                DmtEditText dmtEditText6 = this.a.e;
                if (dmtEditText6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                    dmtEditText6 = null;
                }
                DmtEditText dmtEditText7 = this.a.e;
                if (dmtEditText7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                    dmtEditText7 = null;
                }
                Editable text = dmtEditText7.getText();
                if (text != null) {
                    length = text.length();
                } else {
                    length = 0;
                }
                dmtEditText6.setSelection(length);
                AICreationAddKeywordsPanelScene aICreationAddKeywordsPanelScene = this.a;
                DmtEditText dmtEditText8 = aICreationAddKeywordsPanelScene.e;
                if (dmtEditText8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                } else {
                    dmtEditText5 = dmtEditText8;
                }
                InputMethodManager inputMethodManager2 = aICreationAddKeywordsPanelScene.f12225m;
                if (inputMethodManager2 != null) {
                    inputMethodManager2.showSoftInput(dmtEditText5, 1);
                }
            }
        }, 300L);
        DmtEditText dmtEditText4 = this.e;
        if (dmtEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
            dmtEditText4 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtEditText4, new View.OnTouchListener() { // from class: X.0GXF
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                if ((motionEvent.getAction() & 255) == 1) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                }
                return false;
            }
        });
        View viewFindViewById2 = findViewById(R.id.ilh);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS16S0200000_2(viewFindViewById2, this, 959));
        }
        View viewFindViewById3 = findViewById(R.id._4f_res_0x7f0a0516);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS16S0200000_2(viewFindViewById3, this, 960));
        }
        View viewRequireViewById5 = requireViewById(R.id.pig);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewRequireViewById5;
        this.c = viewGroup2;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButton");
            viewGroup2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS16S0200000_2(viewGroup2, this, 961));
        ViewGroup viewGroup3 = this.b;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup3 = null;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(new ViewPagerBottomSheetBehavior(requireActivity()));
        ViewGroup viewGroup4 = this.b;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup4 = null;
        }
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(viewGroup4);
        Intrinsics.checkNotNullExpressionValue(viewPagerBottomSheetBehaviorFrom, "from(...)");
        this.d = viewPagerBottomSheetBehaviorFrom;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = -1.0f;
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = this.d;
        if (viewPagerBottomSheetBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
            viewPagerBottomSheetBehavior = null;
        }
        viewPagerBottomSheetBehavior.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.0GW4
            @Override // X.AbstractC2260801DUd
            public final void LIZIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                Ref.FloatRef floatRef2 = floatRef;
                if (floatRef2.element == -1.0f) {
                    floatRef2.element = f;
                    return;
                }
                ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior2 = this.LIZ.d;
                if (viewPagerBottomSheetBehavior2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
                    viewPagerBottomSheetBehavior2 = null;
                }
                if (viewPagerBottomSheetBehavior2.getState() != 2 || f >= floatRef.element) {
                    return;
                }
                this.LIZ.getUiActions().LIZ.invoke();
            }

            @Override // X.AbstractC2260801DUd
            public final void LIZJ(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i == 4) {
                    this.LIZ.getUiActions().LIZ.invoke();
                } else {
                    if (i != 5) {
                        return;
                    }
                    AICreationAddKeywordsPanelScene aICreationAddKeywordsPanelScene = this.LIZ;
                    if (aICreationAddKeywordsPanelScene.l) {
                        return;
                    }
                    aICreationAddKeywordsPanelScene.getUiActions().LIZ.invoke();
                }
            }
        });
        viewPagerBottomSheetBehavior.setHideable(true);
        viewPagerBottomSheetBehavior.setState(5);
        this.l = false;
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationAddKeywordsPanelScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C421000GVz) obj).LIZ);
            }
        }, null, new ALambdaS893S0100000_9(this, 309), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationAddKeywordsPanelScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C421000GVz) obj).LIZIZ;
            }
        }, null, new ALambdaS893S0100000_9(this, 310), 2, null);
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        this.r = C0GX6.LIZ(activityRequireActivity);
        getLifecycle().addObserver(this.v);
        ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
        if ((componentCallbacks2RequireActivity instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2RequireActivity) != null) {
            c0gx3.LJJLIL(this.q);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = getView();
        if (view2 != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.057Y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = this.a.d;
                    if (viewPagerBottomSheetBehavior == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
                        viewPagerBottomSheetBehavior = null;
                    }
                    viewPagerBottomSheetBehavior.setState(3);
                }
            });
        }
        this.k = C0GR9.LIZ().size();
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02c3, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
