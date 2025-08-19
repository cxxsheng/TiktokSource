package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C975920bOV;
import X.C981240bX5;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC988370bia;
import android.os.Bundle;
import android.view.View;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.refresh.FeedEventAutoRefreshHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.growth.OrderEventHelper;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.CommonDialogRefreshHelper;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2CouponComponentFactory implements INearbyC2ComponentFactory {
    public static NearbyC2CouponComponentFactory LIZJ() {
        return new NearbyC2CouponComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.container.c2.c2_impl.components.NearbyC2CouponComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final int priority() {
        return C981240bX5.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final boolean LIZIZ(InterfaceC973680bKt nearbyC2Context) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        return C975920bOV.LIZ(nearbyC2Context.getPageType());
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final InterfaceC988370bia LIZ(final InterfaceC973680bKt nearbyC2Context, final InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        return new AbstractC981210bX2(nearbyC2Context, pageAbility) { // from class: X.0bYV
            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onStop() {
                super.onStop();
                C972830bJW<CommonDialogRefreshHelper> c972830bJW = CommonDialogRefreshHelper.LIZLLL;
                CommonDialogRefreshHelper commonDialogRefreshHelperLIZ = C982130bYW.LIZ(this.e);
                if (commonDialogRefreshHelperLIZ != null) {
                    commonDialogRefreshHelperLIZ.LIZJ = false;
                }
                C972830bJW<FeedEventAutoRefreshHelper> c972830bJW2 = FeedEventAutoRefreshHelper.LJFF;
                FeedEventAutoRefreshHelper feedEventAutoRefreshHelperLIZ = C979520bUJ.LIZ(this.e);
                if (feedEventAutoRefreshHelperLIZ != null) {
                    feedEventAutoRefreshHelperLIZ.LIZJ = false;
                }
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onDestroy() {
                C972830bJW<FeedEventAutoRefreshHelper> c972830bJW = FeedEventAutoRefreshHelper.LJFF;
                FeedEventAutoRefreshHelper feedEventAutoRefreshHelperLIZ = C979520bUJ.LIZ(this.e);
                if (feedEventAutoRefreshHelperLIZ != null) {
                    OrderEventHelper.LIZJ.remove(feedEventAutoRefreshHelperLIZ);
                    C982150bYY.LIZ.getClass();
                    C982150bYY.LIZIZ.remove(feedEventAutoRefreshHelperLIZ);
                    if (C982170bYa.LIZ()) {
                        feedEventAutoRefreshHelperLIZ.LIZIZ = null;
                    }
                }
                C982150bYY c982150bYY = C982150bYY.LIZ;
                c982150bYY.getClass();
                C1009660cGv.LIZJ(c982150bYY);
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onResume() {
                super.onResume();
                if (this.f) {
                    C972830bJW<CommonDialogRefreshHelper> c972830bJW = CommonDialogRefreshHelper.LIZLLL;
                    CommonDialogRefreshHelper commonDialogRefreshHelperLIZ = C982130bYW.LIZ(this.e);
                    if (commonDialogRefreshHelperLIZ != null) {
                        commonDialogRefreshHelperLIZ.LIZ();
                    }
                    C972830bJW<FeedEventAutoRefreshHelper> c972830bJW2 = FeedEventAutoRefreshHelper.LJFF;
                    FeedEventAutoRefreshHelper feedEventAutoRefreshHelperLIZ = C979520bUJ.LIZ(this.e);
                    if (feedEventAutoRefreshHelperLIZ != null) {
                        feedEventAutoRefreshHelperLIZ.LIZJ();
                    }
                }
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void handlePageResume(boolean z) {
                this.f = true;
                C972830bJW<CommonDialogRefreshHelper> c972830bJW = CommonDialogRefreshHelper.LIZLLL;
                CommonDialogRefreshHelper commonDialogRefreshHelperLIZ = C982130bYW.LIZ(this.e);
                if (commonDialogRefreshHelperLIZ != null) {
                    commonDialogRefreshHelperLIZ.LIZ();
                }
                C972830bJW<FeedEventAutoRefreshHelper> c972830bJW2 = FeedEventAutoRefreshHelper.LJFF;
                FeedEventAutoRefreshHelper feedEventAutoRefreshHelperLIZ = C979520bUJ.LIZ(this.e);
                if (feedEventAutoRefreshHelperLIZ != null) {
                    feedEventAutoRefreshHelperLIZ.LIZJ();
                }
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void LIZIZ(C981220bX3 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                super.LIZIZ(params);
                C972830bJW<CommonDialogRefreshHelper> c972830bJW = CommonDialogRefreshHelper.LIZLLL;
                CommonDialogRefreshHelper commonDialogRefreshHelperLIZ = C982130bYW.LIZ(this.e);
                if (commonDialogRefreshHelperLIZ != null) {
                    commonDialogRefreshHelperLIZ.LIZJ = false;
                }
                C972830bJW<FeedEventAutoRefreshHelper> c972830bJW2 = FeedEventAutoRefreshHelper.LJFF;
                FeedEventAutoRefreshHelper feedEventAutoRefreshHelperLIZ = C979520bUJ.LIZ(this.e);
                if (feedEventAutoRefreshHelperLIZ != null) {
                    feedEventAutoRefreshHelperLIZ.LIZJ = false;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(nearbyC2Context, pageAbility);
                Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
                Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onViewCreated(View view, Bundle bundle) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle);
                C972830bJW<FeedEventAutoRefreshHelper> c972830bJW = FeedEventAutoRefreshHelper.LJFF;
                FeedEventAutoRefreshHelper feedEventAutoRefreshHelperLIZ = C979520bUJ.LIZ(this.e);
                if (feedEventAutoRefreshHelperLIZ != null) {
                    feedEventAutoRefreshHelperLIZ.LIZIZ = this.a.getFragment();
                    Lazy lazy = OrderEventHelper.LIZIZ;
                    CopyOnWriteArrayList<InterfaceC982140bYX> copyOnWriteArrayList = OrderEventHelper.LIZJ;
                    if (!copyOnWriteArrayList.contains(feedEventAutoRefreshHelperLIZ)) {
                        copyOnWriteArrayList.add(feedEventAutoRefreshHelperLIZ);
                    }
                    C982150bYY.LIZ.getClass();
                    CopyOnWriteArrayList<InterfaceC982160bYZ> copyOnWriteArrayList2 = C982150bYY.LIZIZ;
                    if (!copyOnWriteArrayList2.contains(feedEventAutoRefreshHelperLIZ)) {
                        copyOnWriteArrayList2.add(feedEventAutoRefreshHelperLIZ);
                    }
                }
                C982150bYY c982150bYY = C982150bYY.LIZ;
                c982150bYY.getClass();
                C1009660cGv.LIZIZ(c982150bYY);
            }
        };
    }
}
