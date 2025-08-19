package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.status;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class PoiStatusViewModuleFactory implements IModule.IFactory {
    public static volatile PoiStatusViewModuleFactory LIZ;

    public static PoiStatusViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PoiStatusViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PoiStatusViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "poi";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "status_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        final StatusViewConfig statusViewConfig;
        if (obj instanceof StatusViewConfig) {
            statusViewConfig = (StatusViewConfig) obj;
        } else {
            statusViewConfig = null;
        }
        return new StatusViewModule(statusViewConfig) { // from class: X.0ZAC
            public C0Z4H<C898510Z6o> n;
            public Drawable o;
            public DmtTextLoadingLayout p;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule, X.InterfaceC894620YwT
            public final void reset() {
                boolean z = C086600Eb.LIZ;
                if (C086600Eb.LIZ) {
                    T0(false, true);
                }
                super.reset();
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule, X.InterfaceC894620YwT
            public final void showLoading() {
                int itemCount;
                boolean z = C086600Eb.LIZ;
                if (C086600Eb.LIZ) {
                    InterfaceC891850Ys0<FeedModel> interfaceC891850Ys0L0 = L0();
                    if (interfaceC891850Ys0L0 != null) {
                        itemCount = interfaceC891850Ys0L0.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    if (itemCount > 0) {
                        T0(true, true);
                        return;
                    } else {
                        T0(true, false);
                        return;
                    }
                }
                super.showLoading();
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
            public final void N0(C2259708mW statusView) {
                Intrinsics.checkNotNullParameter(statusView, "statusView");
                super.N0(statusView);
                statusView.setPadding(0, (int) C850710XIs.LIZIZ(30), 0, 0);
                ViewGroup.LayoutParams layoutParams = statusView.getLayoutParams();
                if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
                }
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
            public final C2259708mW I0(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (C086600Eb.LIZ) {
                    C2259708mW c2259708mW = new C2259708mW(context);
                    DmtTextLoadingLayout dmtTextLoadingLayout = new DmtTextLoadingLayout(c2259708mW.getContext(), null);
                    this.p = dmtTextLoadingLayout;
                    dmtTextLoadingLayout.setVisibility(8);
                    int iLIZIZ = (int) C850710XIs.LIZIZ(55);
                    DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
                    builderCreateDefaultBuilder.setErrorViewStatus(K0());
                    builderCreateDefaultBuilder.setEmptyView(J0());
                    builderCreateDefaultBuilder.LJIIIZ(this.p);
                    builderCreateDefaultBuilder.LJIIJ(new FrameLayout.LayoutParams(iLIZIZ, iLIZIZ, 17));
                    c2259708mW.setBuilder(builderCreateDefaultBuilder);
                    return c2259708mW;
                }
                return super.I0(context);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v3 */
            /* JADX WARN: Type inference failed for: r1v4 */
            /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void LLLLLLLZIL(C0ZHL moduleContext) {
                ?? next;
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.LLLLLLLZIL(moduleContext);
                C874120YAt c874120YAt = moduleContext.LIZLLL;
                C0Z4H<C898510Z6o> c0z4h = null;
                if (c874120YAt != null) {
                    Iterator it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next == 0 || (next instanceof C0Z4H)) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof C0Z4H) {
                        c0z4h = next;
                    }
                    c0z4h = c0z4h;
                }
                this.n = c0z4h;
                if (c0z4h != null) {
                    c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 299));
                }
                InterfaceC891850Ys0<FeedModel> interfaceC891850Ys0L0 = L0();
                if (interfaceC891850Ys0L0 != null) {
                    interfaceC891850Ys0L0.LLZILL(new C1046703wM());
                }
                this.o = ContextCompat.getDrawable(moduleContext.LIZ, R.drawable.__res_0x7f0856ef);
            }

            public final void T0(boolean z, boolean z2) {
                Fragment fragment;
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && !fragment.isDetached() && fragment.isAdded()) {
                    if (z) {
                        if (z2) {
                            DmtTextLoadingLayout dmtTextLoadingLayout = this.p;
                            if (dmtTextLoadingLayout != null) {
                                dmtTextLoadingLayout.setBoxViewBackground(this.o);
                            }
                        } else {
                            DmtTextLoadingLayout dmtTextLoadingLayout2 = this.p;
                            if (dmtTextLoadingLayout2 != null) {
                                dmtTextLoadingLayout2.setBoxViewBackground(null);
                            }
                        }
                        M0().showLoading();
                        return;
                    }
                    M0().reset();
                }
            }
        };
    }
}
