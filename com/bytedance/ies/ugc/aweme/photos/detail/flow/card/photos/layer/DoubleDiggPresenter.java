package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.layer;

import X.AbstractC1068610do0;
import X.C1070920drj;
import X.C1071640dst;
import X.C1071660dsv;
import X.C1075030dyM;
import X.C1663080tGp;
import X.InterfaceC1068150dnG;
import X.InterfaceC1328570kZI;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.layer.DoubleDiggPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.DoubleClickDiggLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class DoubleDiggPresenter extends AbstractC1068610do0 {
    public DoubleClickDiggLayout i;
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1070920drj.class), new ALambdaS855S0100000_24(this, 64), null);
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24(this, 61), null);
    public final OwnerViewModelLazy l = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS855S0100000_24(this, 63), null);

    /* renamed from: m, reason: collision with root package name */
    public final OwnerViewModelLazy f7751m = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1075030dyM.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 65), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        DoubleClickDiggLayout doubleClickDiggLayout = (DoubleClickDiggLayout) LJJII(R.id.gby);
        if (LJJJIL()) {
            ViewGroup.LayoutParams layoutParams = doubleClickDiggLayout.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(doubleClickDiggLayout, marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        doubleClickDiggLayout.setDoubleClickDiggListener(new InterfaceC1328570kZI() { // from class: X.0dyb
            @Override // X.InterfaceC1328570kZI
            public final void LIZ() {
            }

            @Override // X.InterfaceC1328570kZI
            public final void onClick() {
            }

            @Override // X.InterfaceC1328570kZI
            public final boolean LIZIZ() {
                if (((C1663080tGp) this.LIZ.l.getValue()).b) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1328570kZI
            public final void onDoubleClick(final MotionEvent motionEvent) {
                C1071640dst c1071640dst = (C1071640dst) this.LIZ.k.getValue();
                String id = this.LIZ.LJJIZ().LIZJ;
                c1071640dst.getClass();
                Intrinsics.checkNotNullParameter(id, "id");
                c1071640dst.e.setValue(id);
                ((C1075030dyM) this.LIZ.f7751m.getValue()).n.setValue(Unit.INSTANCE);
                final DoubleDiggPresenter doubleDiggPresenter = this.LIZ;
                doubleDiggPresenter.getClass();
                doubleDiggPresenter.LJJJJ("click_double_like", new AccountProxyService.OnLoginCallback() { // from class: X.0dyc
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        DoubleClickDiggLayout doubleClickDiggLayout2 = doubleDiggPresenter.i;
                        if (doubleClickDiggLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("doubleDiggView");
                            doubleClickDiggLayout2 = null;
                        }
                        doubleClickDiggLayout2.LIZIZ(motionEvent.getX(), motionEvent.getY());
                        if (doubleDiggPresenter.LJJJI().getUserDigg() == 1) {
                            return;
                        }
                        if (doubleDiggPresenter.LJJJIL()) {
                            ((C1070920drj) doubleDiggPresenter.j.getValue()).Yk1();
                        } else {
                            ((C1075030dyM) doubleDiggPresenter.f7751m.getValue()).o.setValue(Unit.INSTANCE);
                        }
                    }
                });
            }
        });
        this.i = doubleClickDiggLayout;
    }

    public DoubleDiggPresenter() {
        new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 62), null);
    }
}
