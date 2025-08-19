package com.bytedance.ies.ugc.aweme.book.book.presenter;

import X.AnonymousClass1044;
import X.C098S;
import X.C0X3X;
import X.C10FK;
import X.C19253510Dy;
import X.C19255810Ev;
import X.C1EDE;
import X.C318820CUz;
import X.C853520XTn;
import X.InterfaceC19255510Es;
import android.app.Dialog;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.book.ab.BookDetailPlayControl;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBehaviorPresenter;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class LearningBehaviorPresenter extends LearningBookDetailBasePresenter {
    public boolean e;
    public boolean f;
    public float g;
    public boolean i;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 72));
    public final C19255810Ev j = new AppBarLayout.OnOffsetChangedListener() { // from class: X.10Ev
        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            BottomSheetBehavior<FrameLayout> behavior;
            BottomSheetBehavior<FrameLayout> behavior2;
            boolean z = false;
            if (i < 0) {
                InterfaceC19255510Es interfaceC19255510Es = this.a.c;
                if (interfaceC19255510Es != null && (behavior2 = interfaceC19255510Es.getBehavior()) != null) {
                    behavior2.f7510m = false;
                }
            } else {
                InterfaceC19255510Es interfaceC19255510Es2 = this.a.c;
                if (interfaceC19255510Es2 != null && (behavior = interfaceC19255510Es2.getBehavior()) != null) {
                    behavior.f7510m = true;
                }
            }
            LearningBehaviorPresenter learningBehaviorPresenter = this.a;
            if (i >= 0) {
                z = true;
            }
            learningBehaviorPresenter.e = z;
        }
    };

    @Override // X.AbstractC19254210Ef, X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        AppBarLayout appBar;
        super.onUnBind();
        InterfaceC19255510Es interfaceC19255510Es = this.c;
        if (interfaceC19255510Es != null && (appBar = interfaceC19255510Es.getAppBar()) != null) {
            appBar.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.j);
        }
    }

    @Override // X.C10FX
    public final void W() {
        Boolean boolValueOf;
        AppBarLayout appBar;
        BottomSheetBehavior<FrameLayout> behavior;
        BottomSheetBehavior<FrameLayout> behavior2;
        InterfaceC19255510Es interfaceC19255510Es;
        BottomSheetBehavior<FrameLayout> behavior3;
        C1EDE bottomSheetBehaviorCallBack;
        C1EDE bottomSheetBehaviorCallBack2;
        InterfaceC19255510Es interfaceC19255510Es2 = this.c;
        if (interfaceC19255510Es2 != null && (bottomSheetBehaviorCallBack2 = interfaceC19255510Es2.getBottomSheetBehaviorCallBack()) != null && (bottomSheetBehaviorCallBack2 instanceof C0X3X)) {
            ((C0X3X) bottomSheetBehaviorCallBack2).c = new Function4<View, Integer, Boolean, Boolean, Boolean>() { // from class: com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBehaviorPresenter$initView$1$1
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Boolean invoke(View view, Integer num, Boolean bool, Boolean bool2) {
                    InterfaceC19255510Es interfaceC19255510Es3;
                    BottomSheetBehavior<FrameLayout> behavior4;
                    BottomSheetBehavior<FrameLayout> behavior5;
                    Integer numLIZ;
                    Dialog panelDialog;
                    InterfaceC19255510Es interfaceC19255510Es4;
                    Dialog panelDialog2;
                    Dialog panelDialog3;
                    int iIntValue = num.intValue();
                    boolean zBooleanValue = bool.booleanValue();
                    boolean zBooleanValue2 = bool2.booleanValue();
                    Intrinsics.checkNotNullParameter(view, "<unused var>");
                    LearningBehaviorPresenter learningBehaviorPresenter = this.this$0;
                    boolean z = false;
                    Window window = null;
                    BottomSheetBehavior<FrameLayout> behavior6 = null;
                    window = null;
                    Window window2 = null;
                    window = null;
                    if (!zBooleanValue) {
                        InterfaceC19255510Es interfaceC19255510Es5 = learningBehaviorPresenter.c;
                        if (interfaceC19255510Es5 != null) {
                            behavior6 = interfaceC19255510Es5.getBehavior();
                        }
                        if (zBooleanValue2) {
                            if (behavior6 != null) {
                                behavior6.setState(3);
                            }
                            learningBehaviorPresenter.a0().r = true;
                        } else {
                            if (behavior6 != null) {
                                behavior6.setState(4);
                            }
                            learningBehaviorPresenter.a0().r = false;
                        }
                    } else {
                        AnonymousClass1044 value = learningBehaviorPresenter.a0().i.getValue();
                        if (value != null) {
                            String strLIZIZ = value.LIZIZ();
                            String strLIZJ = value.LIZJ();
                            if (strLIZJ != null && strLIZJ.length() > 0 && value.LIZJ().length() > 0) {
                                strLIZIZ = value.LIZLLL();
                            }
                            if (strLIZIZ != null) {
                                if (iIntValue == 3) {
                                    InterfaceC19255510Es interfaceC19255510Es6 = learningBehaviorPresenter.c;
                                    if (interfaceC19255510Es6 != null && (panelDialog3 = interfaceC19255510Es6.getPanelDialog()) != null) {
                                        window2 = panelDialog3.getWindow();
                                    }
                                    Intrinsics.checkNotNull(window2);
                                    C853520XTn.LJIIIIZZ(window2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ));
                                } else {
                                    InterfaceC19255510Es interfaceC19255510Es7 = learningBehaviorPresenter.c;
                                    if (interfaceC19255510Es7 != null && (panelDialog2 = interfaceC19255510Es7.getPanelDialog()) != null) {
                                        window = panelDialog2.getWindow();
                                    }
                                    Intrinsics.checkNotNull(window);
                                    C853520XTn.LJIIIIZZ(window, 0);
                                }
                            }
                        }
                        learningBehaviorPresenter.c0(iIntValue);
                        AnonymousClass1044 value2 = learningBehaviorPresenter.a0().i.getValue();
                        if (value2 != null && (numLIZ = value2.LIZ()) != null) {
                            int iIntValue2 = numLIZ.intValue();
                            InterfaceC19255510Es interfaceC19255510Es8 = learningBehaviorPresenter.c;
                            if (interfaceC19255510Es8 != null && (panelDialog = interfaceC19255510Es8.getPanelDialog()) != null && (interfaceC19255510Es4 = learningBehaviorPresenter.c) != null) {
                                boolean zIsActivityLightStatusBar = interfaceC19255510Es4.isActivityLightStatusBar();
                                if (iIntValue == 3) {
                                    if (iIntValue2 == 0) {
                                        C853520XTn.LJIILLIIL(learningBehaviorPresenter.getQContext().activity(), panelDialog.getWindow(), true);
                                    } else {
                                        C853520XTn.LJIILLIIL(learningBehaviorPresenter.getQContext().activity(), panelDialog.getWindow(), false);
                                    }
                                } else {
                                    C853520XTn.LJIILLIIL(learningBehaviorPresenter.getQContext().activity(), panelDialog.getWindow(), !zIsActivityLightStatusBar);
                                }
                            }
                        }
                        learningBehaviorPresenter.b0(iIntValue);
                        if (iIntValue == 3) {
                            InterfaceC19255510Es interfaceC19255510Es9 = learningBehaviorPresenter.c;
                            if (interfaceC19255510Es9 != null && (behavior5 = interfaceC19255510Es9.getBehavior()) != null) {
                                behavior5.l = false;
                            }
                        } else if (4 == iIntValue && (interfaceC19255510Es3 = learningBehaviorPresenter.c) != null && (behavior4 = interfaceC19255510Es3.getBehavior()) != null) {
                            behavior4.l = true;
                        }
                        LearningBookDetailViewModel learningBookDetailViewModelA0 = learningBehaviorPresenter.a0();
                        if (iIntValue == 3) {
                            z = true;
                        }
                        learningBookDetailViewModelA0.r = z;
                    }
                    return Boolean.TRUE;
                }
            };
        }
        BookDetailParams bookDetailParamsZk1 = a0().Zk1();
        C1EDE bottomSheetBehaviorCallBack3 = null;
        if (bookDetailParamsZk1 != null) {
            boolValueOf = Boolean.valueOf(bookDetailParamsZk1.getFullScreen());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) && (interfaceC19255510Es = this.c) != null && (behavior3 = interfaceC19255510Es.getBehavior()) != null) {
            behavior3.setState(3);
            behavior3.f7510m = false;
            behavior3.setFitToContents(false);
            InterfaceC19255510Es interfaceC19255510Es3 = this.c;
            if (interfaceC19255510Es3 != null) {
                bottomSheetBehaviorCallBack = interfaceC19255510Es3.getBottomSheetBehaviorCallBack();
            } else {
                bottomSheetBehaviorCallBack = null;
            }
            if (bottomSheetBehaviorCallBack instanceof C0X3X) {
                InterfaceC19255510Es interfaceC19255510Es4 = this.c;
                if (interfaceC19255510Es4 != null) {
                    bottomSheetBehaviorCallBack3 = interfaceC19255510Es4.getBottomSheetBehaviorCallBack();
                }
                Intrinsics.checkNotNull(bottomSheetBehaviorCallBack3, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.book.book.dialog.BookDetailBottomSheetBehavior");
                ((C0X3X) bottomSheetBehaviorCallBack3).b.set(true);
            }
            c0(3);
            b0(3);
        }
        BookDetailParams bookDetailParamsZk12 = a0().Zk1();
        if (bookDetailParamsZk12 != null && bookDetailParamsZk12.getFullScreen()) {
            InterfaceC19255510Es interfaceC19255510Es5 = this.c;
            if (interfaceC19255510Es5 != null && (behavior2 = interfaceC19255510Es5.getBehavior()) != null) {
                behavior2.f7510m = false;
            }
        } else {
            InterfaceC19255510Es interfaceC19255510Es6 = this.c;
            if (interfaceC19255510Es6 != null && (appBar = interfaceC19255510Es6.getAppBar()) != null) {
                appBar.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.j);
            }
        }
        InterfaceC19255510Es interfaceC19255510Es7 = this.c;
        if (interfaceC19255510Es7 != null && (behavior = interfaceC19255510Es7.getBehavior()) != null) {
            behavior.f7508J = new C10FK() { // from class: X.10Et
                @Override // X.C10FK
                public final /* synthetic */ boolean LIZ(MotionEvent motionEvent) {
                    return false;
                }

                public final boolean LIZJ(int i, int i2, MotionEvent motionEvent) {
                    Integer numValueOf;
                    BookDetailParams bookDetailParamsZk13;
                    if (motionEvent != null) {
                        numValueOf = Integer.valueOf(motionEvent.getActionMasked());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        if (numValueOf.intValue() != 0 && numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
                            if (numValueOf.intValue() == 2 && i == 3 && this.LIZ.g - motionEvent.getY() > ((Number) this.LIZ.h.getValue()).intValue()) {
                                this.LIZ.f = true;
                            }
                        } else {
                            LearningBehaviorPresenter learningBehaviorPresenter = this.LIZ;
                            learningBehaviorPresenter.f = false;
                            learningBehaviorPresenter.g = motionEvent.getY();
                        }
                        if (numValueOf.intValue() == 2 && i == 3) {
                            if (motionEvent.getY() - this.LIZ.g > ((Number) r4.h.getValue()).intValue()) {
                                LearningBehaviorPresenter learningBehaviorPresenter2 = this.LIZ;
                                if (learningBehaviorPresenter2.e && !learningBehaviorPresenter2.f) {
                                    return true;
                                }
                            }
                        }
                        if (numValueOf.intValue() == 2 && ((i == 4 || i2 == 4) && Math.abs(this.LIZ.g - motionEvent.getY()) > ((Number) this.LIZ.h.getValue()).intValue())) {
                            LearningBehaviorPresenter learningBehaviorPresenter3 = this.LIZ;
                            if (learningBehaviorPresenter3.e && ((bookDetailParamsZk13 = learningBehaviorPresenter3.a0().Zk1()) == null || !bookDetailParamsZk13.getFullScreen())) {
                                return true;
                            }
                        }
                    }
                    return false;
                }

                @Override // X.C10FK
                public final boolean LIZIZ(MotionEvent motionEvent, int i, int i2, C775870UOw c775870UOw) {
                    return LIZJ(i, i2, motionEvent);
                }
            };
        }
    }

    public final void b0(int i) {
        String fromGroupId;
        InterfaceC19255510Es interfaceC19255510Es;
        BookDetailParams bookDetailParamsZk1 = a0().Zk1();
        if (bookDetailParamsZk1 != null && (fromGroupId = bookDetailParamsZk1.getFromGroupId()) != null && !StringsKt__StringsKt.isBlank(fromGroupId)) {
            if (C19253510Dy.LIZ(Boolean.valueOf(this.i))) {
                InterfaceC19255510Es interfaceC19255510Es2 = this.c;
                if (interfaceC19255510Es2 != null) {
                    interfaceC19255510Es2.onPlayStatusChange(false);
                    return;
                }
                return;
            }
            if (i == 3) {
                InterfaceC19255510Es interfaceC19255510Es3 = this.c;
                if (interfaceC19255510Es3 != null) {
                    interfaceC19255510Es3.onPlayStatusChange(false);
                    return;
                }
                return;
            }
            if (4 != i || (interfaceC19255510Es = this.c) == null) {
                return;
            }
            interfaceC19255510Es.onPlayStatusChange(true);
        }
    }

    public final void c0(int i) {
        View headerView;
        View titleBarView;
        View headerView2;
        View titleBarView2;
        Dialog panelDialog = null;
        if (i == 3) {
            InterfaceC19255510Es interfaceC19255510Es = this.c;
            if (interfaceC19255510Es != null) {
                panelDialog = interfaceC19255510Es.getPanelDialog();
            }
            Intrinsics.checkNotNull(panelDialog, "null cannot be cast to non-null type com.bytedance.dux.panel.DuxBasePanelDialog");
            ((DuxBasePanelDialog) panelDialog).setRadius(0.0f, 0.0f, 0.0f, 0.0f);
            InterfaceC19255510Es interfaceC19255510Es2 = this.c;
            if (interfaceC19255510Es2 != null && (titleBarView2 = interfaceC19255510Es2.getTitleBarView()) != null) {
                ViewExtensionsKt.LJIIIIZZ(titleBarView2);
            }
            InterfaceC19255510Es interfaceC19255510Es3 = this.c;
            if (interfaceC19255510Es3 != null && (headerView2 = interfaceC19255510Es3.getHeaderView()) != null) {
                ViewExtensionsKt.makeGone(headerView2);
                return;
            }
            return;
        }
        float fApplyDimension = TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        InterfaceC19255510Es interfaceC19255510Es4 = this.c;
        if (interfaceC19255510Es4 != null) {
            panelDialog = interfaceC19255510Es4.getPanelDialog();
        }
        Intrinsics.checkNotNull(panelDialog, "null cannot be cast to non-null type com.bytedance.dux.panel.DuxBasePanelDialog");
        ((DuxBasePanelDialog) panelDialog).setRadius(fApplyDimension, fApplyDimension, 0.0f, 0.0f);
        InterfaceC19255510Es interfaceC19255510Es5 = this.c;
        if (interfaceC19255510Es5 != null && (titleBarView = interfaceC19255510Es5.getTitleBarView()) != null) {
            ViewExtensionsKt.makeGone(titleBarView);
        }
        InterfaceC19255510Es interfaceC19255510Es6 = this.c;
        if (interfaceC19255510Es6 == null || (headerView = interfaceC19255510Es6.getHeaderView()) == null) {
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(headerView);
    }

    @Subscribe
    public final void onResumePauseEvent(C318820CUz event) {
        BookDetailParams bookDetailParamsZk1;
        boolean z;
        DuxBasicPanel panel;
        InterfaceC19255510Es interfaceC19255510Es;
        DuxBasicPanel panel2;
        InterfaceC19255510Es interfaceC19255510Es2;
        BottomSheetBehavior<FrameLayout> behavior;
        Intrinsics.checkNotNullParameter(event, "event");
        if (((Boolean) BookDetailPlayControl.LIZ.getValue()).booleanValue() || event.LIZ == null || (bookDetailParamsZk1 = a0().Zk1()) == null || bookDetailParamsZk1.getFromGroupId() == null || a0().f7602t) {
            return;
        }
        InterfaceC19255510Es interfaceC19255510Es3 = this.c;
        if (interfaceC19255510Es3 != null && (behavior = interfaceC19255510Es3.getBehavior()) != null && behavior.o == 3) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC19255510Es interfaceC19255510Es4 = this.c;
        if (interfaceC19255510Es4 != null && (panel = interfaceC19255510Es4.getPanel()) != null && panel.getUserVisibleHint() && (interfaceC19255510Es = this.c) != null && (panel2 = interfaceC19255510Es.getPanel()) != null && panel2.isVisible()) {
            if ((z || C19253510Dy.LIZ(Boolean.valueOf(this.i))) && (interfaceC19255510Es2 = this.c) != null) {
                interfaceC19255510Es2.onPlayStatusChange(false);
            }
        }
    }
}
