package com.tt.miniapp.report.pagetimeline.compoment;

import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ComponentTimelineCollector<T extends BaseCompTimelineCollectorDelegate> {
    public final Map<String, BaseCompTimelineCollectorDelegate> compsInfos;
    public final Function0<T> infoFactory;

    /* JADX WARN: Multi-variable type inference failed */
    public ComponentTimelineCollector(Function0<? extends T> infoFactory) {
        Intrinsics.checkNotNullParameter(infoFactory, "infoFactory");
        this.infoFactory = infoFactory;
        this.compsInfos = new HashMap();
    }

    public final boolean collectInfo(BaseCompTimelineEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String routeId = event.getRouteId();
        Map<String, BaseCompTimelineCollectorDelegate> map = this.compsInfos;
        BaseCompTimelineCollectorDelegate baseCompTimelineCollectorDelegateCreateNewInfo = map.get(routeId);
        if (baseCompTimelineCollectorDelegateCreateNewInfo == null) {
            baseCompTimelineCollectorDelegateCreateNewInfo = createNewInfo(event);
            map.put(routeId, baseCompTimelineCollectorDelegateCreateNewInfo);
        }
        return baseCompTimelineCollectorDelegateCreateNewInfo.appendEvent(event);
    }

    public BaseCompTimelineCollectorDelegate createNewInfo(BaseCompTimelineEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        T tInvoke = this.infoFactory.invoke();
        if (tInvoke.getType() == event.getType()) {
            return tInvoke;
        }
        throw new IllegalArgumentException("Event type does not match info type");
    }

    public final JSONObject getTimelineInfos(String routeID) {
        BaseCompTimelineCollectorDelegate baseCompTimelineCollectorDelegate;
        Intrinsics.checkNotNullParameter(routeID, "routeID");
        if (!this.compsInfos.containsKey(routeID) || (baseCompTimelineCollectorDelegate = this.compsInfos.get(routeID)) == null) {
            return null;
        }
        return baseCompTimelineCollectorDelegate.toJson();
    }
}
