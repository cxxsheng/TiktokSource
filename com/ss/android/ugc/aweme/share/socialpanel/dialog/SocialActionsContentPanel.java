package com.ss.android.ugc.aweme.share.socialpanel.dialog;

import X.C0XNL;
import X.C1083400eBr;
import X.C1083460eBx;
import X.C1084050eCu;
import X.C1364690lVY;
import X.InterfaceC1083820eCX;
import X.InterfaceC1083860eCb;
import Y.ASListenerS15S0100000_24;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class SocialActionsContentPanel extends FrameLayout implements InterfaceC1083820eCX, LifecycleOwner, ViewModelStoreOwner {
    public final ViewModelStore a;
    public final LifecycleRegistry b;
    public final SocialActionsPanelRecyclerView c;
    public final C1083400eBr d;
    public InterfaceC1083860eCb e;

    @Override // X.InterfaceC1083820eCX
    public View getView() {
        return this;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.b;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return this.a;
    }

    @Override // X.InterfaceC1083820eCX
    public final void LIZ() {
        C1083400eBr c1083400eBr = this.d;
        if (c1083400eBr != null) {
            c1083400eBr.notifyDataSetChanged();
        }
    }

    @Override // X.InterfaceC1083820eCX
    public SocialActionsPanelVM getViewModel() {
        InterfaceC1083860eCb interfaceC1083860eCb = this.e;
        if (interfaceC1083860eCb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlsCallbackCallback");
            interfaceC1083860eCb = null;
        }
        return interfaceC1083860eCb.getViewModel();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @Override // X.InterfaceC1083820eCX
    public int getCompletelyVisibleItemCount() {
        int iBl1;
        C1083400eBr c1083400eBr = this.d;
        if (c1083400eBr == null || (iBl1 = c1083400eBr.a.getViewModel().bl1()) == -1) {
            return 0;
        }
        return c1083400eBr.d - iBl1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        this.b.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    public void setConfig(C1084050eCu c1084050eCu) {
        C1083400eBr c1083400eBr = this.d;
        if (c1083400eBr != null) {
            c1083400eBr.c = c1084050eCu;
        }
    }

    @Override // X.InterfaceC1083820eCX
    public final void LIZLLL(InterfaceC1083860eCb callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.e = callback;
        SocialActionsPanelRecyclerView socialActionsPanelRecyclerView = this.c;
        if (socialActionsPanelRecyclerView != null) {
            socialActionsPanelRecyclerView.setControlsCallback(callback);
        }
    }

    @Override // X.InterfaceC1083820eCX
    public final void LIZIZ(final int i) {
        InterfaceC1083860eCb interfaceC1083860eCb = this.e;
        if (interfaceC1083860eCb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlsCallbackCallback");
            interfaceC1083860eCb = null;
        }
        SocialActionsPanelVM viewModel = interfaceC1083860eCb.getViewModel();
        if (i >= 0) {
            if (i < ((ArrayList) viewModel.f).size()) {
                ((ArrayList) viewModel.f).remove(i);
            }
        } else {
            viewModel.getClass();
        }
        SocialActionsPanelRecyclerView socialActionsPanelRecyclerView = this.c;
        if (socialActionsPanelRecyclerView != null) {
            TimonTransmit.android_view_View_post(socialActionsPanelRecyclerView, new Runnable() { // from class: X.0eC3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1083400eBr c1083400eBr = this.a.d;
                    if (c1083400eBr != null) {
                        c1083400eBr.notifyItemRemoved(i);
                    }
                }
            });
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.soc5.di.SocialActionsContentPanel", "com_ss_android_ugc_aweme_share_socialpanel_dialog_SocialActionsContentPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1083820eCX
    public final void LJ(C1083460eBx item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC1083860eCb interfaceC1083860eCb = this.e;
        if (interfaceC1083860eCb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlsCallbackCallback");
            interfaceC1083860eCb = null;
        }
        interfaceC1083860eCb.getViewModel().Yk1(item, i);
        C1083400eBr c1083400eBr = this.d;
        if (c1083400eBr != null) {
            c1083400eBr.notifyItemInserted(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialActionsContentPanel(Context ctx, AttributeSet attributeSet) throws Throwable {
        super(ctx, attributeSet);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.a = new ViewModelStore();
        this.b = new LifecycleRegistry(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ctx), R.layout.__res_0x7f0d33b1, this, true);
        C1083400eBr c1083400eBr = new C1083400eBr(this, this);
        this.d = c1083400eBr;
        SocialActionsPanelRecyclerView socialActionsPanelRecyclerView = (SocialActionsPanelRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mow);
        this.c = socialActionsPanelRecyclerView;
        if (socialActionsPanelRecyclerView != null) {
            socialActionsPanelRecyclerView.setAdapter(c1083400eBr);
            socialActionsPanelRecyclerView.setLayoutManager(new LinearLayoutManager(ctx, 1, false));
            socialActionsPanelRecyclerView.addOnScrollListener(new ASListenerS15S0100000_24(this, 12));
            socialActionsPanelRecyclerView.setItemAnimator(new C1364690lVY());
        }
    }
}
