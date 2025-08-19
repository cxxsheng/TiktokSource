package com.bytedance.android.livesdk.widget;

import X.C06Z7;
import X.C1718006hL;
import X.InterfaceC1591810rPs;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class LiveThumbProcessWidget extends LiveRecyclableWidget {
    public IPlayerProgressService a;
    public C1718006hL b;
    public LiveThumbProcessViewHolder c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 453));
    public CompositeDisposable e = new CompositeDisposable();
    public InterfaceC1591810rPs f;

    public abstract IProgressCastService Ig();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43ab;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        LiveThumbProcessViewHolder liveThumbProcessViewHolder = this.c;
        if (liveThumbProcessViewHolder != null) {
            ViewGroup viewGroup = liveThumbProcessViewHolder.LIZ;
            View view = liveThumbProcessViewHolder.LIZLLL;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            liveThumbProcessViewHolder.LJIIJ.dispose();
        }
        this.c = null;
        this.e.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        C1718006hL c1718006hLProvideContext;
        int i;
        LiveThumbProcessViewHolder liveThumbProcessViewHolder;
        View viewLJII;
        this.a = ((C06Z7) ServiceManager.LJIIJ(C06Z7.class)).LLILL(this.dataCenter);
        this.e = new CompositeDisposable();
        IPlayerProgressService iPlayerProgressService = this.a;
        if (iPlayerProgressService != null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            c1718006hLProvideContext = iPlayerProgressService.provideContext(dataCenter);
        } else {
            c1718006hLProvideContext = null;
        }
        this.b = c1718006hLProvideContext;
        InterfaceC1591810rPs roomDataContext = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(this.dataCenter, 0L);
        this.f = roomDataContext;
        C1718006hL c1718006hL = this.b;
        if (c1718006hL != null) {
            if (roomDataContext != null && Intrinsics.areEqual(roomDataContext.LLFZ(), Boolean.TRUE)) {
                i = 2;
            } else {
                i = 1;
            }
            InterfaceC1591810rPs interfaceC1591810rPs = this.f;
            if (interfaceC1591810rPs == null || !Intrinsics.areEqual(interfaceC1591810rPs.LLFZ(), Boolean.TRUE)) {
                i = 3;
            }
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            Object value = this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            this.c = new LiveThumbProcessViewHolder(context, c1718006hL, (ViewGroup) value, Ig(), i, this.dataCenter);
            this.e.add(DataContextExtensionKt.LIZ(c1718006hL.nl1(), new ALambdaS887S0100000_3(this, 953)));
            InterfaceC1591810rPs interfaceC1591810rPs2 = this.f;
            if ((interfaceC1591810rPs2 == null || !Intrinsics.areEqual(interfaceC1591810rPs2.LLFZ(), Boolean.TRUE)) && (liveThumbProcessViewHolder = this.c) != null && (viewLJII = liveThumbProcessViewHolder.LJII(R.id._0jo_res_0x7f0aacec)) != null) {
                UtilityKotlinExtentionsKt.LJIJI(liveThumbProcessViewHolder.LJ());
                UtilityKotlinExtentionsKt.LJIJI(viewLJII);
            }
        }
    }
}
