package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape;

import X.AbstractC1071370dsS;
import X.C1070920drj;
import X.C1071640dst;
import X.C1663080tGp;
import X.C506760JnL;
import X.InterfaceC1068150dnG;
import X.InterfaceC1328570kZI;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.LandscapeDoubleDiggPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.DoubleClickDiggLayout;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class LandscapeDoubleDiggPresenter extends AbstractC1071370dsS {
    public DoubleClickDiggLayout h;
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 140), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 141), null);
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1070920drj.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 142), null);
    public final OwnerViewModelLazy l = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 139), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ((LargeScreenPageVM) this.l.getValue()).e.LIZLLL(getOwner(), new C506760JnL(new ALambdaS908S0100000_24(this, 71)));
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        DoubleClickDiggLayout doubleClickDiggLayout = (DoubleClickDiggLayout) LJJII(R.id.gby);
        doubleClickDiggLayout.setDoubleClickDiggListener(new InterfaceC1328570kZI() { // from class: X.0dye
            @Override // X.InterfaceC1328570kZI
            public final void LIZ() {
            }

            @Override // X.InterfaceC1328570kZI
            public final void onClick() {
            }

            @Override // X.InterfaceC1328570kZI
            public final boolean LIZIZ() {
                if (((C1663080tGp) this.LIZ.i.getValue()).b) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1328570kZI
            public final void onDoubleClick(final MotionEvent motionEvent) {
                C1071640dst c1071640dst = (C1071640dst) this.LIZ.j.getValue();
                String aid = this.LIZ.LJJIJLIJ().getAid();
                String str = "";
                if (aid == null) {
                    aid = "";
                }
                c1071640dst.getClass();
                c1071640dst.e.setValue(aid);
                final LandscapeDoubleDiggPresenter landscapeDoubleDiggPresenter = this.LIZ;
                landscapeDoubleDiggPresenter.getClass();
                AccountProxyService.OnLoginCallback onLoginCallback = new AccountProxyService.OnLoginCallback() { // from class: X.0dyd
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        DoubleClickDiggLayout doubleClickDiggLayout2 = landscapeDoubleDiggPresenter.h;
                        if (doubleClickDiggLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("doubleDiggView");
                            doubleClickDiggLayout2 = null;
                        }
                        doubleClickDiggLayout2.LIZIZ(motionEvent.getX(), motionEvent.getY());
                        if (landscapeDoubleDiggPresenter.LJJIJLIJ().getUserDigg() == 1) {
                            return;
                        }
                        ((C1070920drj) landscapeDoubleDiggPresenter.k.getValue()).Yk1();
                    }
                };
                if (AccountProxyService.userService().isLogin()) {
                    onLoginCallback.onResultOK();
                    return;
                }
                SlidesDetailParams slidesDetailParamsLJJIJL = landscapeDoubleDiggPresenter.LJJIJL();
                Aweme awemeLJJIJLIJ = landscapeDoubleDiggPresenter.LJJIJLIJ();
                Context context = landscapeDoubleDiggPresenter.getContext();
                String eventType = slidesDetailParamsLJJIJL.getEventType();
                if (eventType != null) {
                    str = eventType;
                }
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("group_id", awemeLJJIJLIJ.getAid());
                c0vss.LIZ.putString("log_pb", C14KB.LIZIZ(Integer.valueOf(slidesDetailParamsLJJIJL.getPageType()), awemeLJJIJLIJ.getAid()));
                AccountProxyService.showLogin(context, str, "click_double_like", c0vss.LIZ, onLoginCallback);
            }
        });
        this.h = doubleClickDiggLayout;
    }
}
