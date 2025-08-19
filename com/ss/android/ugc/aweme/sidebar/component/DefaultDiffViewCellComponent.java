package com.ss.android.ugc.aweme.sidebar.component;

import X.C827060WPt;
import X.C827070WPu;
import X.C829490WZc;
import X.C849860XFl;
import X.InterfaceC828980WXd;
import Y.ACListenerS21S0300000_20;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS107S0100000_20;
import Y.AOSubscribeS769S0100000_20;
import android.net.Uri;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class DefaultDiffViewCellComponent extends C827070WPu {

    /* renamed from: t, reason: collision with root package name */
    public boolean f12669t;

    public Map<String, String> LJJJJL() {
        return null;
    }

    @Override // X.C827070WPu, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return !this.a.LJ.isEmpty();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public void LJJIL() {
        if (this.s) {
            List<C827060WPt<C829490WZc>> list = this.p;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C827060WPt c827060WPt = (C827060WPt) it.next();
                    Map<String, Object> map = c827060WPt.LIZLLL;
                    if (map != null) {
                        Disposable disposableSubscribe = Observable.create(new AOSubscribeS769S0100000_20(map, 13)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20(c827060WPt, 66));
                        Intrinsics.checkNotNull(disposableSubscribe);
                        LJJJJJ(disposableSubscribe);
                    }
                }
            }
            List<C827060WPt<C829490WZc>> list2 = this.p;
            if (list2 != null) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    C827060WPt c827060WPt2 = (C827060WPt) it2.next();
                    InterfaceC828980WXd<T> interfaceC828980WXd = c827060WPt2.LJ;
                    if (interfaceC828980WXd != 0) {
                        interfaceC828980WXd.setClickListener(new ACListenerS33S0200000_20(c827060WPt2, this, 82));
                    }
                    InterfaceC828980WXd<T> interfaceC828980WXd2 = c827060WPt2.LJ;
                    if (interfaceC828980WXd2 != 0) {
                        if (this.f12669t) {
                            interfaceC828980WXd2.updateDotTip(true);
                        } else {
                            interfaceC828980WXd2.updateDotTip(false);
                        }
                    }
                }
                return;
            }
            return;
        }
        Disposable disposableSubscribe2 = Observable.create(new AOSubscribeS769S0100000_20(this.a.LJ, 12)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20(this, 65));
        Intrinsics.checkNotNull(disposableSubscribe2);
        LJJJJJ(disposableSubscribe2);
        InterfaceC828980WXd<C829490WZc> interfaceC828980WXd3 = this.q;
        if (interfaceC828980WXd3 != null) {
            interfaceC828980WXd3.setClickListener(new ACListenerS57S0100000_20(this, 165));
        }
        InterfaceC828980WXd<C829490WZc> interfaceC828980WXd4 = this.q;
        if (interfaceC828980WXd4 != null) {
            if (this.f12669t) {
                interfaceC828980WXd4.updateDotTip(true);
            } else {
                interfaceC828980WXd4.updateDotTip(false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultDiffViewCellComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    public final void LJJJJLL(boolean z) {
        if (this.s) {
            List<C827060WPt<C829490WZc>> list = this.p;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC828980WXd<T> interfaceC828980WXd = ((C827060WPt) it.next()).LJ;
                    if (interfaceC828980WXd != 0) {
                        interfaceC828980WXd.updateDotTip(z);
                    }
                }
            }
        } else {
            InterfaceC828980WXd<C829490WZc> interfaceC828980WXd2 = this.q;
            if (interfaceC828980WXd2 != null) {
                interfaceC828980WXd2.updateDotTip(z);
            }
        }
        this.f12669t = z;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final <T extends C829490WZc> void LJIJJLI(List<String> tabIds, T data) {
        Object next;
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJIJJLI(tabIds, data);
        List<C827060WPt<C829490WZc>> list = this.p;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C827060WPt) next).LIZ, tabIds)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C827060WPt c827060WPt = (C827060WPt) next;
            if (c827060WPt != null) {
                InterfaceC828980WXd<T> interfaceC828980WXd = c827060WPt.LJ;
                if (interfaceC828980WXd != 0) {
                    interfaceC828980WXd.setClickListener(new ACListenerS21S0300000_20(this, c827060WPt, data, 29));
                }
                InterfaceC828980WXd<T> interfaceC828980WXd2 = c827060WPt.LJ;
                if (interfaceC828980WXd2 != 0) {
                    interfaceC828980WXd2.updateData(data);
                }
                InterfaceC828980WXd<T> interfaceC828980WXd3 = c827060WPt.LJ;
                if (interfaceC828980WXd3 != 0) {
                    if (this.f12669t) {
                        interfaceC828980WXd3.updateDotTip(true);
                    } else {
                        interfaceC828980WXd3.updateDotTip(false);
                    }
                }
            }
        }
    }

    public void LJJJJLI(final InterfaceC828980WXd<C829490WZc> interfaceC828980WXd, C829490WZc c829490WZc) {
        final String string;
        Map<String, String> mapLJJJJL;
        if (c829490WZc == null || (string = c829490WZc.LIZJ()) == null) {
            string = "";
        }
        boolean z = false;
        if (string.length() != 0 && (mapLJJJJL = LJJJJL()) != null && !mapLJJJJL.isEmpty()) {
            Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
            for (Map.Entry<String, String> entry : mapLJJJJL.entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        if (c829490WZc != null && c829490WZc.LIZIZ()) {
            z = true;
        }
        if (z && !AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(this.a.LIZ.getContext(), (String) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(AFLambdaS318S0000000_20.get$arr$(607), AFLambdaS318S0000000_20.get$arr$(608)), "click", null, new AccountProxyService.OnLoginCallback() { // from class: X.0WPs
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    InterfaceC828980WXd<C829490WZc> interfaceC828980WXd2 = interfaceC828980WXd;
                    if (interfaceC828980WXd2 != null) {
                        interfaceC828980WXd2.LJJLIIIJJIZ(null, string);
                    }
                }
            });
        } else {
            if (interfaceC828980WXd == null) {
                return;
            }
            interfaceC828980WXd.LJJLIIIJJIZ(null, string);
        }
    }
}
