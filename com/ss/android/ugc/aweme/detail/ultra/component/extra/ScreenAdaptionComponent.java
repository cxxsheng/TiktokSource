package com.ss.android.ugc.aweme.detail.ultra.component.extra;

import X.C071K;
import X.C0LOB;
import X.C1066960dlL;
import X.C1296800jk3;
import X.C1298540jmr;
import X.C14HE;
import X.C549580LaD;
import X.C822060W6n;
import X.InterfaceC551280Lcx;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.ScreenAdaptionComponent;
import com.ss.android.ugc.aweme.experiment.DetailFeedAdaptationOpt;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ScreenAdaptionComponent extends C0LOB implements InterfaceC551280Lcx {
    public final Lazy b = FeedDescExternalKt.LIZLLL(AFLambdaS326S0000000_28.get$arr$(258));
    public boolean c;
    public int d;
    public C1296800jk3 e;

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        if ((!IPadCommonServiceDelegate.INSTANCE.LIZIZ() && !IPadMultiScreenDelegate.INSTANCE.LJIIJ(LJIILL().getActivity())) || !IPadMultiScreenDelegate.INSTANCE.LIZJ(LJIILL().getActivity(), true, null, null)) {
            return false;
        }
        return true;
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        List<String> list = DetailFeedAdaptationOpt.LIZ;
        if (!DetailFeedAdaptationOpt.LIZ(C549580LaD.LIZ(LJIILL())) && !LJIILL().getActivity().getIntent().getBooleanExtra("pre_handle_space", false)) {
            return;
        }
        if (LJIILL().R90().mTopSpace != null && LJIILL().R90().mTopSpace.getLayoutParams() != null) {
            LJIILL().R90().mTopSpace.getLayoutParams().height = C14HE.LJIIJJI();
        }
        if (LJIILL().R90().mBottomSpace == null || LJIILL().R90().mBottomSpace.getLayoutParams() == null) {
            return;
        }
        LJIILL().R90().mBottomSpace.getLayoutParams().height = C14HE.LJIJ;
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1066960dlL.LIZ = false;
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C822060W6n.LIZ = false;
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C822060W6n.LIZ = true;
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C071K.LIZJ.LIZ().LIZIZ();
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1066960dlL.LIZ = true;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new ALambdaS859S0100000_28(this, 197));
        ((C1298540jmr) this.b.getValue()).LIZ(LJIILL().getActivity(), newConfig);
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [X.0jk3, com.bytedance.dux.window.interfaces.OnBreakPointChangeListener] */
    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == LifecycleOwnerType.ACTIVITY) {
            ((C1298540jmr) this.b.getValue()).LIZIZ(LJIILL().getActivity());
            if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() || IPadCommonServiceDelegate.INSTANCE.isPad()) {
                ?? r1 = new OnBreakPointChangeListener() { // from class: X.0jk3
                    @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                    public final void onChange(BreakPointUpdate breakPointUpdate) {
                        Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                        ScreenAdaptionComponent screenAdaptionComponent = this.a;
                        int i = screenAdaptionComponent.d;
                        if (i == 0) {
                            screenAdaptionComponent.d = breakPointUpdate.getHorizontalBreakPoint().LIZ;
                        } else {
                            if (i == breakPointUpdate.getHorizontalBreakPoint().LIZ) {
                                return;
                            }
                            this.a.c = true;
                        }
                    }
                };
                DuxWindowAdaptManager.INSTANCE.getClass();
                DuxWindowAdaptManager.LIZJ(r1);
                this.e = r1;
                LJIILL().getActivity().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0jjv
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        C1296800jk3 c1296800jk3 = this.a.e;
                        if (c1296800jk3 != null) {
                            DuxWindowAdaptManager.INSTANCE.getClass();
                            DuxWindowAdaptManager.LJIJI(c1296800jk3);
                        }
                        this.a.e = null;
                    }
                });
            }
        }
        int iLJIIJJI = C14HE.LJIIJJI();
        if (iLJIIJJI == 0) {
            z = true;
        } else {
            z = false;
        }
        C071K.LIZJ.LIZ().LIZJ(iLJIIJJI, z);
    }
}
