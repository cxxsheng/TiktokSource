package com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg;

import X.C0XGA;
import X.C0XGB;
import X.C829490WZc;
import X.C849860XFl;
import X.C851220XKr;
import X.C853200XSh;
import X.InterfaceC565180LzN;
import X.InterfaceC828980WXd;
import X.InterfaceC829820Wa9;
import X.InterfaceC849650XEq;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS107S0100000_20;
import Y.AOSubscribeS769S0100000_20;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle;
import com.ss.android.ugc.aweme.sidebar.SideBarConst$ModuleUiType;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SideBarNotificationCellComponent extends BaseSideBarCellComponent {
    public ViewGroup p;
    public InterfaceC849650XEq<C829490WZc> q;
    public C0XGB r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12681t;
    public boolean u;
    public final Lazy v;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return AccountProxyService.userService().isLogin();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        if (interfaceC829820Wa9LJJIII != null) {
            interfaceC829820Wa9LJJIII.LJLJJLL((InterfaceC565180LzN) this.v.getValue());
        }
    }

    public final void LJJJJL() {
        if (this.h && this.u) {
            ViewGroup viewGroup = this.p;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.p;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void onDestroy() {
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        if (interfaceC829820Wa9LJJIII != null) {
            interfaceC829820Wa9LJJIII.LJJJJZ((InterfaceC565180LzN) this.v.getValue());
        }
    }

    public final void LJJJJLI() {
        IMLog.i("Home-SideBar-NotificationCell hide number dot");
        InterfaceC849650XEq<C829490WZc> interfaceC849650XEq = this.q;
        if (interfaceC849650XEq != null) {
            interfaceC849650XEq.updateSubTitle("");
        }
        InterfaceC849650XEq<C829490WZc> interfaceC849650XEq2 = this.q;
        if (interfaceC849650XEq2 != null) {
            interfaceC849650XEq2.updateDotTip(false);
        }
        InterfaceC849650XEq<C829490WZc> interfaceC849650XEq3 = this.q;
        if (interfaceC849650XEq3 != null) {
            interfaceC849650XEq3.LLI(0, 99);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS769S0100000_20(this, 15)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 318), 68));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJJJJJ(disposableSubscribe);
        InterfaceC849650XEq<C829490WZc> interfaceC849650XEq = this.q;
        if (interfaceC849650XEq != null) {
            interfaceC849650XEq.setClickListener(new ACListenerS57S0100000_20(this, 169));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideBarNotificationCellComponent(C849860XFl context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.u = true;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 758));
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIL(ILiteComponentLifeCycle.ModuleVisibleChangeType type, String tabId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        super.LJJIJIL(type, tabId);
        LJJJJL();
        C853200XSh c853200XSh = IMsgReachSideBarEntranceService.LIZ;
        if (c853200XSh.Y()) {
            int i = C0XGA.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                } else {
                    c853200XSh.LIZIZ(false);
                    return;
                }
            }
            c853200XSh.LIZIZ(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        InterfaceC849650XEq<C829490WZc> interfaceC849650XEq;
        C0XGB c0xgb;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.p = viewGroup;
        InterfaceC828980WXd interfaceC828980WXdCreateTemplateCellView = HomeSideBarServiceProxy.INSTANCE.createTemplateCellView(SideBarConst$ModuleUiType.CUSTOM_VIEW_MODULE.getValue(), this.a);
        if (interfaceC828980WXdCreateTemplateCellView instanceof InterfaceC849650XEq) {
            interfaceC849650XEq = (InterfaceC849650XEq) interfaceC828980WXdCreateTemplateCellView;
        } else {
            interfaceC849650XEq = null;
        }
        this.q = interfaceC849650XEq;
        this.u = false;
        LJJJJL();
        if (viewGroup != null) {
            View viewLJIILL = C851220XKr.LIZIZ.LJIILL(viewGroup);
            InterfaceC849650XEq<C829490WZc> interfaceC849650XEq2 = this.q;
            if (interfaceC849650XEq2 != null) {
                interfaceC849650XEq2.LLLIL(viewLJIILL, "");
            }
            if (viewLJIILL instanceof C0XGB) {
                c0xgb = (C0XGB) viewLJIILL;
            } else {
                c0xgb = null;
            }
            this.r = c0xgb;
            if (c0xgb != null) {
                c0xgb.LIZIZ();
            }
            C0XGB c0xgb2 = this.r;
            if (c0xgb2 != null) {
                c0xgb2.LIZLLL(new ALambdaS957S0100000_20(this, 23));
            }
        } else {
            IMLog.i("Home-SideBar-NotificationCell container is null, can not add");
        }
        C0XGB c0xgb3 = this.r;
        if (c0xgb3 != null) {
            c0xgb3.LIZ();
        }
        C0XGB c0xgb4 = this.r;
        if (c0xgb4 != null) {
            c0xgb4.LJ();
        }
        Object obj = this.q;
        if (!(obj instanceof View)) {
            return null;
        }
        return (View) obj;
    }
}
