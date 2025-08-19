package com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg;

import X.AnonymousClass1586;
import X.C205081156m;
import X.C205083156o;
import X.C829490WZc;
import X.C849860XFl;
import X.C851220XKr;
import X.InterfaceC828980WXd;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS107S0100000_20;
import Y.AOSubscribeS769S0100000_20;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.notification.sidebar.SidebarNoticeCustomerSetting;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes14.dex */
public final class SideBarCustomerCellComponent extends BaseSideBarCellComponent {
    public InterfaceC828980WXd<C829490WZc> p;
    public C829490WZc q;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJZLJL() {
        IMLog.i("sidebar customer component hide");
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        IMLog.i("sidebar customer component show");
        EventBusWrapper.register(this);
        LJJJJL();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        if (((Number) SidebarNoticeCustomerSetting.LIZ.getValue()).intValue() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS769S0100000_20(this, 14)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 317), 67));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJJJJJ(disposableSubscribe);
        InterfaceC828980WXd<C829490WZc> interfaceC828980WXd = this.p;
        if (interfaceC828980WXd != null) {
            interfaceC828980WXd.setClickListener(new ACListenerS57S0100000_20(this, 168));
        }
    }

    public final void LJJJJL() {
        C851220XKr c851220XKr = C851220XKr.LIZIZ;
        int iLIZLLL = c851220XKr.LIZLLL();
        if (!AccountProxyService.userService().isLogin()) {
            iLIZLLL = 0;
        }
        if (iLIZLLL > 0) {
            if (c851220XKr.LJIIIZ()) {
                InterfaceC828980WXd<C829490WZc> interfaceC828980WXd = this.p;
                if (interfaceC828980WXd != null) {
                    interfaceC828980WXd.LLI(iLIZLLL, 99);
                    return;
                }
                return;
            }
            InterfaceC828980WXd<C829490WZc> interfaceC828980WXd2 = this.p;
            if (interfaceC828980WXd2 == null) {
                return;
            }
            interfaceC828980WXd2.updateDotTip(true);
            return;
        }
        InterfaceC828980WXd<C829490WZc> interfaceC828980WXd3 = this.p;
        if (interfaceC828980WXd3 != null) {
            interfaceC828980WXd3.updateDotTip(false);
        }
        InterfaceC828980WXd<C829490WZc> interfaceC828980WXd4 = this.p;
        if (interfaceC828980WXd4 == null) {
            return;
        }
        interfaceC828980WXd4.LLI(0, 99);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideBarCustomerCellComponent(C849860XFl context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNoticeCountClearEvent(C205081156m event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("sidebar customer receive clear=1 event");
        LJJJJL();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSideBarNoticeUpdateEvent(C205083156o event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("sidebar customer receive long push event");
        LJJJJL();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSideBarNoticeUpdateEvent(AnonymousClass1586 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("sidebar customer receive count_v2 event");
        LJJJJL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("module_ui_type", "");
        this.a.LJ.put("cell_view_type", "single_icon");
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        Intrinsics.checkNotNull(string);
        InterfaceC828980WXd<C829490WZc> interfaceC828980WXdCreateTemplateCellView = homeSideBarServiceProxy.createTemplateCellView(string, this.a);
        this.p = interfaceC828980WXdCreateTemplateCellView;
        if (interfaceC828980WXdCreateTemplateCellView instanceof View) {
            return (View) interfaceC828980WXdCreateTemplateCellView;
        }
        return null;
    }
}
