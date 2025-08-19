package com.ss.android.ugc.aweme.tools.infini.music.soundeffect;

import X.AbstractC2260801DUd;
import X.C0SW1;
import X.C1068940doX;
import X.C1369710lde;
import X.C1374850llw;
import X.C1DU6;
import X.C1DU9;
import X.C1DUF;
import X.C1DUY;
import X.C724900SOv;
import X.C724910SOw;
import X.C725230SQc;
import X.InterfaceC744600T2p;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.lazy.LazyViewPager;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.tools.infini.music.soundeffect.ADVEditorSoundEffectPanelScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes44.dex */
public final class ADVEditorSoundEffectPanelScene extends UIScene<C724910SOw, C724900SOv> {
    public ViewGroup a;
    public View b;
    public ViewGroup c;
    public StyleTabLayout d;
    public LazyViewPager e;
    public C1DU9 f;
    public ViewPagerBottomSheetBehavior<LinearLayout> g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 654));

    @Override // com.bytedance.als.ui.UIScene
    public final void onHide() {
        super.onHide();
        Log.INSTANCE.d("SoundEffectPanelScene", "onHide");
    }

    @Override // com.bytedance.als.ui.UIScene
    public final void onShow() {
        super.onShow();
        Log.INSTANCE.d("SoundEffectPanelScene", "onShow");
    }

    public final void LLJJIJIIJIL() {
        int selectedTabPosition;
        C724910SOw state = getUiStates().getState();
        C725230SQc[] c725230SQcArr = (C725230SQc[]) this.h.getValue();
        StyleTabLayout styleTabLayout = this.d;
        if (styleTabLayout != null) {
            selectedTabPosition = styleTabLayout.getSelectedTabPosition();
        } else {
            selectedTabPosition = 0;
        }
        String strLIZ = c725230SQcArr[selectedTabPosition].LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        state.getClass();
        state.LIZLLL = strLIZ;
        getUiActions().LIZ.invoke();
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d20ff, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        final ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.yps);
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._05m_res_0x7f0ab072);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.b___res_0x7f0a12cd);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d2u);
        ViewGroup viewGroup2 = this.a;
        Intrinsics.checkNotNull(viewGroup2);
        ViewGroup viewGroup3 = this.c;
        Intrinsics.checkNotNull(viewGroup3);
        C1DU9 c1du9 = new C1DU9(frameLayout, viewGroup2, viewGroup3);
        this.f = c1du9;
        c1du9.LIZ = new C1DU6() { // from class: X.1DUH
            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LIZLLL(float f, int i) {
            }

            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LIZ() {
                View view = this.LIZ.b;
                if (view != null) {
                    view.setEnabled(true);
                }
            }

            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LIZJ() {
                View view = this.LIZ.b;
                if (view != null) {
                    view.setEnabled(false);
                }
            }

            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LIZIZ() {
                View view = this.LIZ.b;
                if (view != null) {
                    view.setEnabled(false);
                }
                LazyViewPager lazyViewPager = this.LIZ.e;
                if (lazyViewPager != null) {
                    lazyViewPager.requestLayout();
                }
            }

            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void onShowEnd() {
                View view = this.LIZ.b;
                if (view != null) {
                    view.setEnabled(true);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }

            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LJ(float f, int i) {
                if (f >= 0.99f && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 8) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.s3g);
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 4277));
        }
        ViewPagerBottomSheetBehavior<LinearLayout> viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ypt));
        this.g = viewPagerBottomSheetBehaviorFrom;
        if (viewPagerBottomSheetBehaviorFrom != null) {
            viewPagerBottomSheetBehaviorFrom.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.1DUC
                @Override // X.AbstractC2260801DUd
                public final void LIZIZ(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // X.AbstractC2260801DUd
                public final void LIZJ(View bottomSheet, int i) {
                    C1DU6 c1du6;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 5) {
                        ViewGroup viewGroup4 = this.LIZ.c;
                        if (viewGroup4 != null) {
                            Intrinsics.checkNotNull(viewGroup4);
                            viewGroup4.setTranslationY(-viewGroup4.getMeasuredHeight());
                        }
                        ViewGroup viewGroup5 = this.LIZ.c;
                        if (viewGroup5 != null) {
                            viewGroup5.setAlpha(0.0f);
                        }
                        C1DU9 c1du92 = this.LIZ.f;
                        if (c1du92 != null && (c1du6 = c1du92.LIZ) != null) {
                            c1du6.LIZ();
                        }
                        viewGroup.setVisibility(4);
                        this.LIZ.LLJJIJIIJIL();
                    }
                }
            });
            viewPagerBottomSheetBehaviorFrom.setSkipCollapsed(true);
            viewPagerBottomSheetBehaviorFrom.setHideable(true);
            viewPagerBottomSheetBehaviorFrom.setPeekHeight(viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070aca));
        }
        getSceneContext();
        LazyViewPager lazyViewPager = (LazyViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.znt);
        this.e = lazyViewPager;
        if (lazyViewPager != null) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) activityRequireActivity).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            C1DUF c1duf = new C1DUF(supportFragmentManager, (C725230SQc[]) this.h.getValue(), getUiActions().LIZIZ);
            c1duf.c = new C1DUY() { // from class: X.1DUB
                @Override // X.C1DUY
                public final void LJ(MusicBuzModel musicBuzModel) {
                    Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
                    this.LIZ.getUiActions().LJFF.invoke(musicBuzModel);
                }

                @Override // X.C1DUY
                public final void LJFF(MusicBuzModel musicBuzModel) {
                    int selectedTabPosition;
                    Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
                    C724910SOw state = this.LIZ.getUiStates().getState();
                    ADVEditorSoundEffectPanelScene aDVEditorSoundEffectPanelScene = this.LIZ;
                    C725230SQc[] c725230SQcArr = (C725230SQc[]) aDVEditorSoundEffectPanelScene.h.getValue();
                    StyleTabLayout styleTabLayout = aDVEditorSoundEffectPanelScene.d;
                    if (styleTabLayout != null) {
                        selectedTabPosition = styleTabLayout.getSelectedTabPosition();
                    } else {
                        selectedTabPosition = 0;
                    }
                    String strLIZ = c725230SQcArr[selectedTabPosition].LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    state.getClass();
                    state.LIZLLL = strLIZ;
                    this.LIZ.getUiActions().LIZJ.invoke(musicBuzModel);
                }
            };
            lazyViewPager.setAdapter(c1duf);
        }
        this.d = (StyleTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wn6);
        StyleTabLayout styleTabLayout = this.d;
        if (styleTabLayout != null) {
            styleTabLayout.setDefaultAddTab(false);
            styleTabLayout.setSelectedTabIndicatorColor(ResourcesCompat.getColor(styleTabLayout.getContext().getResources(), R.color.__res_0x7f0603ae, null));
            styleTabLayout.setTabTextColors(ResourcesCompat.getColor(styleTabLayout.getContext().getResources(), R.color.__res_0x7f0603af, null), ResourcesCompat.getColor(styleTabLayout.getContext().getResources(), R.color.__res_0x7f0603ae, null));
            styleTabLayout.setupWithViewPager(this.e);
            styleTabLayout.setTabMargin(0);
            styleTabLayout.setFixedIndicatorWidth(C0SW1.LIZ(30.0f));
            styleTabLayout.a = new InterfaceC744600T2p() { // from class: X.0mIz
                @Override // X.InterfaceC744600T2p
                public final void LIZIZ(C1374850llw c1374850llw) {
                }

                @Override // X.InterfaceC744600T2p
                public final void LIZJ(C1374850llw c1374850llw) throws Resources.NotFoundException {
                    int i;
                    LazyViewPager lazyViewPager2 = this.LIZ.e;
                    if (lazyViewPager2 != null) {
                        if (c1374850llw != null) {
                            i = c1374850llw.LIZLLL;
                        } else {
                            i = 0;
                        }
                        lazyViewPager2.setCurrentItem(i, true);
                    }
                }

                @Override // X.InterfaceC744600T2p
                public final void LIZ(C1374850llw c1374850llw, boolean z) throws Resources.NotFoundException {
                    Integer numValueOf;
                    LazyViewPager lazyViewPager2;
                    int i;
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTabSelected: isFromViewPager: ");
                    sb.append(z);
                    sb.append(", position: ");
                    CharSequence charSequence = null;
                    if (c1374850llw != null) {
                        numValueOf = Integer.valueOf(c1374850llw.LIZLLL);
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", text: ");
                    if (c1374850llw != null) {
                        charSequence = c1374850llw.LIZJ;
                    }
                    sb.append((Object) charSequence);
                    log.d("SoundEffectPanelScene", StringBuilderCache.release(sb));
                    if (!z && (lazyViewPager2 = this.LIZ.e) != null) {
                        if (c1374850llw != null) {
                            i = c1374850llw.LIZLLL;
                        } else {
                            i = 0;
                        }
                        lazyViewPager2.setCurrentItem(i, true);
                    }
                }
            };
        }
        C725230SQc[] c725230SQcArr = (C725230SQc[]) this.h.getValue();
        int length = c725230SQcArr.length;
        int i = 0;
        final int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            final String strLIZIZ = c725230SQcArr[i].LIZIZ();
            Context contextRequireApplicationContext = requireApplicationContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireApplicationContext, "requireApplicationContext(...)");
            C1369710lde c1369710lde = new C1369710lde(contextRequireApplicationContext, 0);
            c1369710lde.setText(strLIZIZ);
            c1369710lde.setSelectColor(ResourcesCompat.getColor(c1369710lde.getContext().getResources(), R.color.__res_0x7f0603ae, null));
            c1369710lde.setUnSelectColor(ResourcesCompat.getColor(c1369710lde.getContext().getResources(), R.color.__res_0x7f0603af, null));
            C1068940doX.LIZ(c1369710lde);
            c1369710lde.setContentDescription(strLIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710lde, new View.OnClickListener() { // from class: X.0GdR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC424180GdR.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC424180GdR viewOnClickListenerC424180GdR, View view) {
                    String simpleName;
                    StyleTabLayout styleTabLayout2 = viewOnClickListenerC424180GdR.a.d;
                    if (styleTabLayout2 != null) {
                        styleTabLayout2.selectTab(styleTabLayout2.getTabAt(i2));
                    }
                    Function1<String, Unit> function1 = viewOnClickListenerC424180GdR.a.getUiActions().LJ;
                    String str = strLIZIZ;
                    if (str == null) {
                        str = "";
                    }
                    function1.invoke(str);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC424180GdR.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.mu.sou3.ADVEditorSoundEffectPanelScene$initTabLayout$2$tabView$1$1", "com_ss_android_ugc_aweme_tools_infini_music_soundeffect_ADVEditorSoundEffectPanelScene$initTabLayout$2$tabView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            StyleTabLayout styleTabLayout2 = this.d;
            if (styleTabLayout2 != null) {
                C1374850llw c1374850llwNewTab = styleTabLayout2.newTab();
                c1374850llwNewTab.LJ = c1369710lde;
                c1374850llwNewTab.LIZJ();
                styleTabLayout2.addTab(c1374850llwNewTab);
            }
            i++;
            i2 = i3;
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.soundeffect.ADVEditorSoundEffectPanelScene$registerObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C724910SOw) obj).LIZIZ);
            }
        }, null, new ALambdaS932S0100000_48(this, 476), 2, null);
        return viewGroup;
    }
}
