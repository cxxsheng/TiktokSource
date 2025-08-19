package com.ss.android.ugc.aweme.profile.orderCenter;

import X.C19265810Ir;
import X.C19265910Is;
import X.InterfaceC1659530tB6;
import X.InterfaceC19265710Iq;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.profile.OrderType;
import com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterComponent;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class OrderCenterComponent extends AbsFeedComponent {
    public final C19265910Is j;
    public boolean k;
    public boolean l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "OrderCenterComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void handleSingleClick() {
        if (this.k) {
            this.l = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        C19265910Is l = this.j;
        Intrinsics.checkNotNullParameter(l, "l");
        ((ArrayList) C19265810Ir.LIZIZ).remove(l);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.10Is] */
    public OrderCenterComponent(final InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new InterfaceC19265710Iq() { // from class: X.10Is
            @Override // X.InterfaceC19265710Iq
            public final void LIZ(OrderType type, Map<String, String> extraParams) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(extraParams, "extraParams");
                OrderCenterComponent orderCenterComponent = this.LIZ;
                if (context.getActivityP() == null) {
                    orderCenterComponent.getClass();
                    return;
                }
                if (orderCenterComponent.k) {
                    PandaLog.LIZIZ("OrderCenter", "doTrigger, isLoading = true, return this req");
                } else if (!orderCenterComponent.h) {
                    PandaLog.LIZIZ("OrderCenter", "getVisible = false, return");
                } else {
                    HomeSideBarServiceProxy.INSTANCE.businessInHomeSideBar("order_center", new ALambdaS232S0300000_9(orderCenterComponent, (OrderCenterComponent) type, (OrderType) extraParams, (Map<String, String>) 15));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C19265910Is l = this.j;
        Intrinsics.checkNotNullParameter(l, "l");
        ((ArrayList) C19265810Ir.LIZIZ).add(l);
    }
}
