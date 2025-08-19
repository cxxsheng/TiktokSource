package com.ss.android.ugc.aweme.tools.infini.adjust;

import X.C1367960lap;
import X.C1368100lb3;
import X.C1368110lb4;
import X.InterfaceC1390690mBU;
import X.InterfaceC1654306Ta;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS635S0100000_29;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.widget.FilterBeautySeekBar;
import com.ss.android.ugc.aweme.filter.widget.FilterTitleBar;
import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene;
import com.ss.android.ugc.aweme.top.view.impl.CKBeautySeekBar;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.android.ugc.tools.view.widget.ScrollCenterLayoutManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class InfiniAdjustmentScene extends UIScene<C1367960lap, C1368100lb3> {
    public final C1368110lb4 a = new C1368110lb4();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 800));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 795));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 799));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 793));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 796));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 797));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 794));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 805));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 798));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 801));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 804));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13130m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 802));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 803));

    public final StyleRecyclerView LLJJIJIL() {
        return (StyleRecyclerView) this.b.getValue();
    }

    public final StyleTextView LLJJJ() {
        return (StyleTextView) this.k.getValue();
    }

    public final FilterBeautySeekBar LLJJJIL() {
        return (FilterBeautySeekBar) this.f13130m.getValue();
    }

    public final CKBeautySeekBar LLJJL() {
        return (CKBeautySeekBar) this.n.getValue();
    }

    public final FilterTitleBar LLJLIL() {
        return (FilterTitleBar) this.i.getValue();
    }

    public final int LLJJIJIIJIL(int i) {
        Resources resources;
        Activity activity = getActivity();
        if (activity != null && (resources = activity.getResources()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i);
        }
        return 0;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        FilterTitleBar filterTitleBarLLJLIL = LLJLIL();
        if (filterTitleBarLLJLIL != null) {
            filterTitleBarLLJLIL.setAdjustmentTabSelected(true);
        }
        FilterTitleBar filterTitleBarLLJLIL2 = LLJLIL();
        if (filterTitleBarLLJLIL2 != null) {
            filterTitleBarLLJLIL2.setFilterTabSelected(false);
        }
        FilterTitleBar filterTitleBarLLJLIL3 = LLJLIL();
        if (filterTitleBarLLJLIL3 != null) {
            filterTitleBarLLJLIL3.setAdjustmentNewTagVisible(false);
        }
        FilterTitleBar filterTitleBarLLJLIL4 = LLJLIL();
        if (filterTitleBarLLJLIL4 != null) {
            filterTitleBarLLJLIL4.setOnTitleBarClickListener(new InterfaceC1654306Ta() { // from class: X.0laq
                @Override // X.InterfaceC1654306Ta
                public final void LIZ() {
                }

                @Override // X.InterfaceC1654306Ta
                public final void LIZIZ() {
                    this.LIZ.getUiActions().LIZIZ.invoke();
                }

                @Override // X.InterfaceC1654306Ta
                public final void onCancelClick() {
                    this.LIZ.getUiActions().LIZJ.invoke();
                }

                @Override // X.InterfaceC1654306Ta
                public final void onConfirmClick() {
                    this.LIZ.getUiActions().LIZLLL.invoke();
                }
            });
        }
        FilterBeautySeekBar filterBeautySeekBarLLJJJIL = LLJJJIL();
        if (filterBeautySeekBarLLJJJIL != null) {
            filterBeautySeekBarLLJJJIL.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0lar
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                    this.a.getUiActions().LJII.invoke();
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(SeekBar seekBar) {
                    Function4<AdjustmentData, Integer, Boolean, Boolean, Unit> function4 = this.a.getUiActions().LJIIIIZZ;
                    InfiniAdjustmentScene infiniAdjustmentScene = this.a;
                    AdjustmentData adjustmentData = infiniAdjustmentScene.a.c;
                    FilterBeautySeekBar filterBeautySeekBarLLJJJIL2 = infiniAdjustmentScene.LLJJJIL();
                    Intrinsics.checkNotNull(filterBeautySeekBarLLJJJIL2);
                    Integer numValueOf = Integer.valueOf(filterBeautySeekBarLLJJJIL2.getProgress());
                    Boolean bool = Boolean.TRUE;
                    function4.invoke(adjustmentData, numValueOf, bool, bool);
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                    this.a.getUiActions().LJIIIIZZ.invoke(this.a.a.c, Integer.valueOf(i), Boolean.FALSE, Boolean.valueOf(z));
                }
            });
        }
        CKBeautySeekBar cKBeautySeekBarLLJJL = LLJJL();
        if (cKBeautySeekBarLLJJL != null) {
            cKBeautySeekBarLLJJL.setOnLevelChangeListener(new InterfaceC1390690mBU() { // from class: X.0las
                @Override // X.InterfaceC1390690mBU
                public final void LIZ(int i) {
                }

                @Override // X.InterfaceC1390690mBU
                public final void LIZJ() {
                    this.LIZ.getUiActions().LJII.invoke();
                }

                @Override // X.InterfaceC1390690mBU
                public final void LIZIZ(boolean z) {
                    Function4<AdjustmentData, Integer, Boolean, Boolean, Unit> function4 = this.LIZ.getUiActions().LJIIIIZZ;
                    InfiniAdjustmentScene infiniAdjustmentScene = this.LIZ;
                    AdjustmentData adjustmentData = infiniAdjustmentScene.a.c;
                    CKBeautySeekBar cKBeautySeekBarLLJJL2 = infiniAdjustmentScene.LLJJL();
                    Intrinsics.checkNotNull(cKBeautySeekBarLLJJL2);
                    function4.invoke(adjustmentData, Integer.valueOf(cKBeautySeekBarLLJJL2.getPercent()), Boolean.valueOf(z), Boolean.TRUE);
                }

                @Override // X.InterfaceC1390690mBU
                public final void LIZLLL(int i, boolean z) {
                    this.LIZ.getUiActions().LJIIIIZZ.invoke(this.LIZ.a.c, Integer.valueOf(i), Boolean.FALSE, Boolean.valueOf(z));
                }
            });
        }
        View view = (View) this.h.getValue();
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS635S0100000_29(this, 12));
        }
        this.a.b = getUiActions().LIZ;
        StyleRecyclerView styleRecyclerViewLLJJIJIL = LLJJIJIL();
        if (styleRecyclerViewLLJJIJIL != null) {
            styleRecyclerViewLLJJIJIL.setLayoutManager(new ScrollCenterLayoutManager(getActivity()));
        }
        StyleRecyclerView styleRecyclerViewLLJJIJIL2 = LLJJIJIL();
        if (styleRecyclerViewLLJJIJIL2 != null) {
            styleRecyclerViewLLJJIJIL2.setAdapter(this.a);
        }
        StyleRecyclerView styleRecyclerViewLLJJIJIL3 = LLJJIJIL();
        if (styleRecyclerViewLLJJIJIL3 != null) {
            styleRecyclerViewLLJJIJIL3.setItemAnimator(null);
        }
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1367960lap) obj).LIZIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 626), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1367960lap) obj).LJFF;
            }
        }, null, new ALambdaS913S0100000_29(this, 627), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1367960lap) obj).LJIIZILJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 628), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1367960lap) obj).LJIJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 992), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1367960lap) obj).LJIIJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 618), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1367960lap) obj).LJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 619), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1367960lap) obj).LJII;
            }
        }, null, new ALambdaS913S0100000_29(this, 620), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1367960lap) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 621), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1367960lap) obj).LJIILL);
            }
        }, null, new ALambdaS913S0100000_29(this, 622), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1367960lap) obj).LJIILJJIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 623), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1367960lap) obj).LJIIL;
            }
        }, null, new ALambdaS888S0100000_4(this, 757), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1367960lap) obj).LJIIJJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 624), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1367960lap) obj).LJIILLIIL);
            }
        }, null, new ALambdaS888S0100000_4(this, 758), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene$initObserver$27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1367960lap) obj).LJIILIIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 625), 2, null);
        View view2 = (View) this.j.getValue();
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 4225));
        }
        NetErrorView netErrorView = (NetErrorView) this.g.getValue();
        if (netErrorView != null) {
            netErrorView.setOnButtonClickListener(new ACListenerS40S0100000_2(this, 4226));
        }
        StyleTextView styleTextViewLLJJJ = LLJJJ();
        if (styleTextViewLLJJJ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleTextViewLLJJJ, new ACListenerS40S0100000_2(this, 4227));
        }
        View view3 = (View) this.d.getValue();
        if (view3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view3, new View.OnTouchListener() { // from class: X.0lat
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view4, MotionEvent motionEvent) {
                    return true;
                }
            });
        }
        View view4 = (View) this.l.getValue();
        if (view4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view4, new View.OnTouchListener() { // from class: X.0lau
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view5, MotionEvent motionEvent) {
                    return true;
                }
            });
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02c4, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
