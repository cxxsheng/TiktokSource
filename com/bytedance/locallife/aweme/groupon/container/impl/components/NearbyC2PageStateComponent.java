package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1000010c1M;
import X.C1003870c7a;
import X.C1003980c7l;
import X.C1690660tzJ;
import X.C1B2O;
import X.C788130Up6;
import X.C973600bKl;
import X.C980510bVu;
import X.C981570bXc;
import X.C984700bcf;
import X.C989900bl3;
import X.C990590bmA;
import X.C994330bsC;
import X.InterfaceC1676930tdA;
import X.InterfaceC973680bKt;
import X.InterfaceC980900bWX;
import X.InterfaceC980940bWb;
import X.InterfaceC981650bXk;
import Y.AConsumerS110S0100000_23;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.LifeGrouponStayRecognition;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbyC2WatchFeedRecognition;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2PageStateComponent extends AbstractC981210bX2 implements IAccountService.ILoginOrLogoutListener {
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Disposable l;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "NearbyC2PageStateComponent";
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onResume() {
        super.onResume();
        ((LifeGrouponStayRecognition) this.j.getValue()).LIZLLL();
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        if (!this.l.isDisposed()) {
            this.l.dispose();
        }
        AccountProxyService.get().removeLoginOrLogoutListener(this);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onStop() {
        super.onStop();
        if (AppStatusManager.getInstance().isAppBackground()) {
            ((LifeGrouponStayRecognition) this.j.getValue()).LIZIZ();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        FragmentActivity activity;
        super.handlePauseP(c1690660tzJ);
        ((C990590bmA) this.i.getValue()).LIZIZ(c1690660tzJ);
        if (c1690660tzJ != null && (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4 || c1690660tzJ.LIZ == 5 || c1690660tzJ.LIZ == 8)) {
            ((LifeGrouponStayRecognition) this.j.getValue()).LIZJ();
        }
        C1B2O c1b2o = this.c;
        if (c1b2o != null && (activity = c1b2o.getActivity()) != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC1676930tdA interfaceC1676930tdA = (InterfaceC1676930tdA) C788130Up6.LJFF(InterfaceC1676930tdA.class, activity);
            if (interfaceC1676930tdA != null) {
                interfaceC1676930tdA.zP0(1.0f, "NearbyC2Fragment_handlePauseP");
            }
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        boolean z;
        View view;
        String str;
        String str2;
        C981570bXc c981570bXcLJFF;
        C980510bVu c980510bVu;
        C981570bXc c981570bXcLJFF2;
        C980510bVu c980510bVu2;
        FragmentActivity activity;
        View view2;
        String str3;
        C981570bXc c981570bXcLJFF3;
        C980510bVu c980510bVu3;
        C981570bXc c981570bXcLJFF4;
        C980510bVu c980510bVu4;
        super.handleResumeP(c1690660tzJ);
        C1000010c1M.LIZ(this.e);
        if (c1690660tzJ != null && c1690660tzJ.LIZ == 3) {
            z = true;
        } else {
            z = false;
        }
        String str4 = null;
        if ((z || (c1690660tzJ != null && (c1690660tzJ.LIZ == 4 || c1690660tzJ.LIZ == 5))) && (view = this.h) != null) {
            NearbyPageType nearbyPageType = this.e;
            InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
            if (interfaceC981650bXkLIZ != null && (c981570bXcLJFF2 = interfaceC981650bXkLIZ.LJFF()) != null && (c980510bVu2 = c981570bXcLJFF2.LIZIZ) != null) {
                str = c980510bVu2.LIZ;
            } else {
                str = null;
            }
            InterfaceC981650bXk interfaceC981650bXkLIZ2 = this.a.LIZ();
            if (interfaceC981650bXkLIZ2 != null && (c981570bXcLJFF = interfaceC981650bXkLIZ2.LJFF()) != null && (c980510bVu = c981570bXcLJFF.LIZIZ) != null) {
                str2 = c980510bVu.LIZIZ;
            } else {
                str2 = null;
            }
            C994330bsC.LJFF(nearbyPageType, str, str2, view);
        }
        NearbyPageType nearbyPageType2 = this.e;
        if (nearbyPageType2 == NearbyPageType.PAGE_GROUP_BUY && (view2 = this.h) != null) {
            InterfaceC981650bXk interfaceC981650bXkLIZ3 = this.a.LIZ();
            if (interfaceC981650bXkLIZ3 != null && (c981570bXcLJFF4 = interfaceC981650bXkLIZ3.LJFF()) != null && (c980510bVu4 = c981570bXcLJFF4.LIZIZ) != null) {
                str3 = c980510bVu4.LIZ;
            } else {
                str3 = null;
            }
            InterfaceC981650bXk interfaceC981650bXkLIZ4 = this.a.LIZ();
            if (interfaceC981650bXkLIZ4 != null && (c981570bXcLJFF3 = interfaceC981650bXkLIZ4.LJFF()) != null && (c980510bVu3 = c981570bXcLJFF3.LIZIZ) != null) {
                str4 = c980510bVu3.LIZIZ;
            }
            C994330bsC.LJFF(nearbyPageType2, str3, str4, view2);
        }
        ((LifeGrouponStayRecognition) this.j.getValue()).LJ();
        ((C990590bmA) this.i.getValue()).LIZJ();
        C1B2O c1b2o = this.c;
        if (c1b2o != null && (activity = c1b2o.getActivity()) != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC1676930tdA interfaceC1676930tdA = (InterfaceC1676930tdA) C788130Up6.LJFF(InterfaceC1676930tdA.class, activity);
            if (interfaceC1676930tdA != null) {
                interfaceC1676930tdA.zP0(0.0f, "NearbyC2Fragment_handleResumeP");
            }
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((NearbyC2WatchFeedRecognition) this.k.getValue()).LIZIZ();
        AccountProxyService.get().addLoginOrLogoutListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2PageStateComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, BuildConfig.VERSION_CODE));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS548S0200000_23(this, nearbyC2Context, 14));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS548S0200000_23(this, nearbyC2Context, 15));
        this.l = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 139), 13));
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        if (i != 1) {
            if (i != 3) {
                return;
            }
        } else {
            InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(this.a);
            if (interfaceC980900bWXLIZ != null) {
                interfaceC980900bWXLIZ.showLoading();
            }
        }
        Keva keva = C1003980c7l.LIZ;
        NearbyPageType pageType = this.e;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = C1003980c7l.LJI(pageType);
        if (c1003870c7aLJI != null) {
            c1003870c7aLJI.LJIIIIZZ = null;
        }
        C989900bl3.LJIILL(this.e);
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ == null) {
            return;
        }
        interfaceC981650bXkLIZ.onRefreshEvent(new C973600bKl(RefreshScene.NOW, RefreshType.REFRESH_FULL_AND_DUAL, null, null, null, null, false, null, 0, 508));
    }
}
