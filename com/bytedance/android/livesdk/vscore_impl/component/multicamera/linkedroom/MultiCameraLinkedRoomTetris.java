package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom;

import X.AnonymousClass0701;
import X.C07JV;
import X.C1483580obJ;
import X.C1699506eM;
import X.C1704906fE;
import X.C1883507Je;
import X.InterfaceC1162704Zy;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiCameraLinkedRoomTetris extends LiveTetris {
    public ViewGroup o;
    public ViewGroup p;
    public View q;
    public final CompositeDisposable r = new CompositeDisposable();
    public boolean s;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C07JV LJJJIL() {
        return AnonymousClass0701.LJIJI(getDataCenter(), null);
    }

    public final DataCenter getDataCenter() {
        return ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        this.r.clear();
        this.s = false;
    }

    public final void LJJJJ() {
        if (this.s) {
            return;
        }
        C1704906fE.LJIIIIZZ().LIZ();
        if (MultiTabManagerImpl.LIZ.LJI(getDataCenter())) {
            ViewGroup viewGroup = this.p;
            if (viewGroup != null) {
                LJJIL(viewGroup, MultiCameraLinkedRoomTabsEntrance.class, false, false, null);
            }
        } else {
            ViewGroup viewGroup2 = this.o;
            if (viewGroup2 != null) {
                if (C1883507Je.LIZJ(getDataCenter())) {
                    LJJIL(viewGroup2, UgcLinkedRoomEntranceWidget.class, false, false, null);
                } else {
                    LJJIL(viewGroup2, MultiCameraLinkeRoomEntranceWidget.class, false, false, null);
                }
            }
        }
        this.s = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0114  */
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.MultiCameraLinkedRoomTetris.LJJIJLIJ():void");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d4364);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.ow_);
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.ow__res_0x7f0a6370);
        this.q = viewLIZJ;
        return viewLIZJ;
    }

    public final void onEvent(C1483580obJ event) {
        PadOrientation value;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ) {
            View view = this.q;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (PadConfigUtils.LIZJ()) {
            C07JV c07jvLJJJIL = LJJJIL();
            if (c07jvLJJJIL != null && (interfaceC1162704ZyLJII = c07jvLJJJIL.LJII()) != null) {
                value = interfaceC1162704ZyLJII.getValue();
            } else {
                value = null;
            }
            if (value == PadOrientation.LANDSCAPE) {
                View view2 = this.q;
                if (view2 != null) {
                    view2.setVisibility(8);
                    return;
                }
                return;
            }
        }
        View view3 = this.q;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(0);
    }
}
