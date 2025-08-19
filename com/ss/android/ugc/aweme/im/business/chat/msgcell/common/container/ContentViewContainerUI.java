package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container;

import X.InterfaceC1745750vQA;
import X.InterfaceC581890MlE;
import X.ViewOnTouchListenerC1745780vQD;
import Y.ATListenerS445S0200000_13;
import android.app.Activity;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentViewContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.IIMFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.SelectableTextViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ContentViewContainerUI extends AbsContainerUI {
    public View containerView;
    public View.OnTouchListener gestureDetector2;
    public final Lazy mSelectableTextViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 327));
    public View.OnLongClickListener longClickListenerDetector = new View.OnLongClickListener() { // from class: X.0BDh
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, ViewOnLongClickListenerC288740BDh.class.getName());
            return LIZ(this, view);
        }

        public static boolean LIZ(ViewOnLongClickListenerC288740BDh viewOnLongClickListenerC288740BDh, View view) {
            boolean zLJJJJJ;
            CellInteract cellInteract;
            String simpleName;
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",3,");
                    sb.append(viewOnLongClickListenerC288740BDh.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con.ContentViewContainerUI$longClickListenerDetector$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_container_ContentViewContainerUI$longClickListenerDetector$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
            }
            InterfaceC581890MlE interact = viewOnLongClickListenerC288740BDh.a.getInteract();
            if ((interact instanceof CellInteract) && (cellInteract = (CellInteract) interact) != null) {
                Intrinsics.checkNotNull(view);
                zLJJJJJ = cellInteract.LJJJJJ(view);
            } else {
                zLJJJJJ = false;
            }
            ContentViewContainerUI contentViewContainerUI = viewOnLongClickListenerC288740BDh.a;
            IMModuleTag iMModuleTag = IMModuleTag.CELL_LONG_CLICK;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ContentViewContainerHolder long click invoked ");
            sb2.append(contentViewContainerUI.getInteract());
            sb2.append(' ');
            sb2.append(zLJJJJJ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            Boolean boolValueOf = Boolean.valueOf(zLJJJJJ);
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    };
    public final InterfaceC1745750vQA simpleGestureListener2 = new InterfaceC1745750vQA() { // from class: X.0MlG
        @Override // X.InterfaceC1745750vQA
        public final /* synthetic */ void LIZ(MotionEvent motionEvent) {
        }

        @Override // X.InterfaceC1745750vQA
        public void onDeliverEvent(MotionEvent motionEvent) {
        }

        @Override // X.InterfaceC1745750vQA
        public final void LIZIZ(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            System.currentTimeMillis();
            this.LIZ.simpleGestureListener.onSingleTapConfirmed(event);
        }

        @Override // X.InterfaceC1745750vQA
        public final void onDoubleClick(MotionEvent currentDownEvent) {
            CellInteract cellInteract;
            Intrinsics.checkNotNullParameter(currentDownEvent, "currentDownEvent");
            InterfaceC581890MlE interact = this.LIZ.getInteract();
            if ((interact instanceof CellInteract) && (cellInteract = (CellInteract) interact) != null) {
                InterfaceC581920MlH interfaceC581920MlH = cellInteract.G;
                if (interfaceC581920MlH != null) {
                    interfaceC581920MlH.onDoubleTap(currentDownEvent);
                } else {
                    cellInteract.LJJIIZI(currentDownEvent);
                }
            }
        }
    };
    public final GestureDetector.SimpleOnGestureListener simpleGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.0MlF
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
        public final boolean onContextClick(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            return super.onContextClick(e);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            return super.onDown(e);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onLongPress(e);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            return super.onSingleTapUp(e);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent e) {
            CellInteract cellInteract;
            Intrinsics.checkNotNullParameter(e, "e");
            InterfaceC581890MlE interact = this.a.getInteract();
            if (interact instanceof CellInteract) {
                cellInteract = (CellInteract) interact;
            } else {
                cellInteract = null;
            }
            if (cellInteract == null) {
                return false;
            }
            InterfaceC581920MlH interfaceC581920MlH = cellInteract.G;
            if (interfaceC581920MlH != null) {
                if (!interfaceC581920MlH.onDoubleTap(e)) {
                    return false;
                }
            } else {
                cellInteract.LJJIIZI(e);
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent e) {
            CellInteract cellInteract;
            Intrinsics.checkNotNullParameter(e, "e");
            int rawX = (int) e.getRawX();
            int rawY = (int) e.getRawY();
            C579300Mh3 c579300Mh3 = C579310Mh4.LIZJ;
            View view = this.a.containerView;
            View v = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerView");
                view = null;
            }
            float x = e.getX();
            float y = e.getY();
            c579300Mh3.getClass();
            if (C579300Mh3.LIZIZ(view, rawX, rawY, x, y, null)) {
                IIMFlavorService iIMFlavorServiceLIZIZ = DefaultFlavorService.LIZIZ();
                InterfaceC581890MlE interact = this.a.getInteract();
                if (interact != null) {
                    interact.LIZLLL();
                }
                iIMFlavorServiceLIZIZ.LJIJ();
                InterfaceC581890MlE interact2 = this.a.getInteract();
                if ((interact2 instanceof CellInteract) && (cellInteract = (CellInteract) interact2) != null) {
                    View view2 = this.a.containerView;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerView");
                    } else {
                        v = view2;
                    }
                    Intrinsics.checkNotNullParameter(v, "v");
                    cellInteract.I.onClick(v);
                }
            }
            return super.onSingleTapConfirmed(e);
        }
    };

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBindState(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public View onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    @Override // X.InterfaceC1710680uVb
    public int getContainerId() {
        ImCellUseOpt2Settings.LIZ();
        return R.id.c_b_res_0x7f0a1945;
    }

    private final SelectableTextViewModel getMSelectableTextViewModel() {
        return (SelectableTextViewModel) this.mSelectableTextViewModel$delegate.getValue();
    }

    public final void checkSelection() {
        MutableLiveData<Boolean> mutableLiveData;
        SelectableTextViewModel mSelectableTextViewModel = getMSelectableTextViewModel();
        if (mSelectableTextViewModel != null && (mutableLiveData = mSelectableTextViewModel.b) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    public View getContainerView() {
        View view = this.containerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            return null;
        }
        return view;
    }

    private final void reset() {
        FixWidthFrameLayout fixWidthFrameLayout;
        View view = this.containerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            view = null;
        }
        if ((view instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) view) != null) {
            fixWidthFrameLayout.setForceDoubleMargin(false);
        }
    }

    public final void confirmDetector(View.OnTouchListener gestureDetector) {
        Intrinsics.checkNotNullParameter(gestureDetector, "gestureDetector");
        View view = this.containerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            view = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS445S0200000_13(gestureDetector, this, 0));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBeforeBind(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        reset();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onViewCreated(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, getContainerId());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.containerView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = null;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.k_u_res_0x7f0a4ca3, Boolean.TRUE);
        View view2 = this.containerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
        } else {
            view = view2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, this.longClickListenerDetector);
        ViewOnTouchListenerC1745780vQD viewOnTouchListenerC1745780vQD = new ViewOnTouchListenerC1745780vQD((Activity) context, this.simpleGestureListener2);
        this.gestureDetector2 = viewOnTouchListenerC1745780vQD;
        confirmDetector(viewOnTouchListenerC1745780vQD);
    }
}
