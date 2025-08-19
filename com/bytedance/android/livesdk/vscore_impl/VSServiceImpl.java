package com.bytedance.android.livesdk.vscore_impl;

import X.C077M;
import X.C07H3;
import X.C07NQ;
import X.C07NV;
import X.C07NW;
import X.C07OB;
import X.C07P7;
import X.C1614006Dn;
import X.InterfaceC1128704Mw;
import X.InterfaceC1609006Bp;
import X.InterfaceC18559078o;
import X.InterfaceC919910ZwA;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSServiceImpl implements InterfaceC18559078o {
    @Override // X.InterfaceC18559078o
    public InterfaceC1609006Bp descriptorProvider() {
        return new InterfaceC1609006Bp() { // from class: X.06Dm
            @Override // X.InterfaceC1609006Bp
            public final LayerDescriptor<? extends LayerContext> LIZ() {
                C1613806Dl c1613806DlLIZ;
                C07NQ c07nqLIZ = C1614006Dn.LIZ();
                if (c07nqLIZ != null && (c1613806DlLIZ = c07nqLIZ.LIZ()) != null) {
                    return c1613806DlLIZ.LIZ("PaidTetrisGestureWidgetDescriptor");
                }
                return null;
            }

            @Override // X.InterfaceC1609006Bp
            public final LayerDescriptor<? extends LayerContext> LIZIZ() {
                C1613806Dl c1613806DlLIZ;
                C07NQ c07nqLIZ = C1614006Dn.LIZ();
                if (c07nqLIZ != null && (c1613806DlLIZ = c07nqLIZ.LIZ()) != null) {
                    return c1613806DlLIZ.LIZ("PaidConversionCardDescriptor");
                }
                return null;
            }

            @Override // X.InterfaceC1609006Bp
            public final LayerDescriptor<? extends LayerContext> LIZJ() {
                C1613806Dl c1613806DlLIZ;
                C07NQ c07nqLIZ = C1614006Dn.LIZ();
                if (c07nqLIZ != null && (c1613806DlLIZ = c07nqLIZ.LIZ()) != null) {
                    return c1613806DlLIZ.LIZ("PaidPlayerTipServiceWidgetDescriptor");
                }
                return null;
            }

            @Override // X.InterfaceC1609006Bp
            public final LayerDescriptor<? extends LayerContext> LIZLLL() {
                C1613806Dl c1613806DlLIZ;
                C07NQ c07nqLIZ = C1614006Dn.LIZ();
                if (c07nqLIZ != null && (c1613806DlLIZ = c07nqLIZ.LIZ()) != null) {
                    return c1613806DlLIZ.LIZ("PaidLiveTicketSaleCardWidgetDescriptor");
                }
                return null;
            }

            @Override // X.InterfaceC1609006Bp
            public final LayerDescriptor<? extends LayerContext> LJ() {
                C1613806Dl c1613806DlLIZ;
                C07NQ c07nqLIZ = C1614006Dn.LIZ();
                if (c07nqLIZ != null && (c1613806DlLIZ = c07nqLIZ.LIZ()) != null) {
                    return c1613806DlLIZ.LIZ("PaidScopeCheckServiceWidgetDescriptor");
                }
                return null;
            }

            @Override // X.InterfaceC1609006Bp
            public final LayerDescriptor<? extends LayerContext> LJFF() {
                C1613806Dl c1613806DlLIZ;
                C07NQ c07nqLIZ = C1614006Dn.LIZ();
                if (c07nqLIZ != null && (c1613806DlLIZ = c07nqLIZ.LIZ()) != null) {
                    return c1613806DlLIZ.LIZ("PaidLiveShareTicketTetrisDescriptor");
                }
                return null;
            }
        };
    }

    @Override // X.InterfaceC18559078o
    public InterfaceC1128704Mw getMatchTitleImageLoader() {
        return new InterfaceC1128704Mw() { // from class: X.04RB
            public static final Map<Long, C04RC> LIZIZ = new LinkedHashMap();

            @Override // X.InterfaceC1128704Mw
            public final void release(long j) {
                Disposable disposable;
                Map<Long, C04RC> map = LIZIZ;
                C04RC c04rc = (C04RC) ((LinkedHashMap) map).get(Long.valueOf(j));
                if (c04rc != null && (disposable = c04rc.LIZIZ) != null) {
                    disposable.dispose();
                }
                map.remove(Long.valueOf(j));
            }
        };
    }

    @Override // X.InterfaceC18559078o
    public C077M toolbarBehaviorProvider() {
        return new C077M() { // from class: X.07NR
            @Override // X.C077M
            public final C078W LIZ(Context context, DataCenter dataCenter) {
                C07NS c07nsLIZIZ;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                C07NQ c07nqLIZ = C1614006Dn.LIZ();
                if (c07nqLIZ != null && (c07nsLIZIZ = c07nqLIZ.LIZIZ()) != null) {
                    return c07nsLIZIZ.LIZ(context, dataCenter);
                }
                return null;
            }
        };
    }

    public VSServiceImpl() {
        ServiceManager.registerService(InterfaceC18559078o.class, this);
    }

    @Override // X.InterfaceC18559078o
    public IPaidLivePresenter createPaidLivePresenter() {
        C07NQ c07nqLIZ = C1614006Dn.LIZ();
        if (c07nqLIZ != null) {
            return c07nqLIZ.createPaidLivePresenter();
        }
        return null;
    }

    public C07NW paidOuterService() {
        C07NQ c07nqLIZ = C1614006Dn.LIZ();
        if (c07nqLIZ != null) {
            c07nqLIZ.LIZLLL();
            return new C07NW() { // from class: X.07NU
            };
        }
        return null;
    }

    @Override // X.InterfaceC18559078o
    public C07P7 paidLiveUtils() {
        C07P7 c07p7LIZJ;
        C07NQ c07nqLIZ = C1614006Dn.LIZ();
        if (c07nqLIZ == null || (c07p7LIZJ = c07nqLIZ.LIZJ()) == null) {
            return new C07H3();
        }
        return c07p7LIZJ;
    }

    @Override // X.InterfaceC18559078o
    public InterfaceC919910ZwA createStyleMonitor(DataCenter dataCenter) {
        return new VSStyleMonitorImpl(dataCenter);
    }

    @Override // X.InterfaceC18559078o
    public ViewModel createPaidLiveTicketSaleManager(C07OB roomContext, DataCenter dataCenter) {
        ViewModel viewModelCreatePaidLiveTicketSaleManager;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C07NQ c07nqLIZ = C1614006Dn.LIZ();
        if (c07nqLIZ == null || (viewModelCreatePaidLiveTicketSaleManager = c07nqLIZ.createPaidLiveTicketSaleManager(roomContext, dataCenter)) == null) {
            return new ViewModel() { // from class: X.07NT
            };
        }
        return viewModelCreatePaidLiveTicketSaleManager;
    }

    @Override // X.InterfaceC18559078o
    public boolean isNeedSendShow(String str, String str2) {
        C07NV c07nv = (C07NV) VSScopeUtil.INSTANCE.provideService(C07NV.class);
        if (c07nv != null) {
            return c07nv.isNeedSendShow(str, str2);
        }
        return false;
    }
}
