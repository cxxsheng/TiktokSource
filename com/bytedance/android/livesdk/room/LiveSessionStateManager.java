package com.bytedance.android.livesdk.room;

import X.C04NP;
import X.C04Q4;
import X.C04Q7;
import X.C0BC0;
import X.C1136604Px;
import X.C1161304Zk;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.LiveSessionState;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveSessionStateManager extends C04Q4<C1161304Zk, LiveSessionState, C04Q7<?>> implements Serializable {
    @Override // X.C04Q4
    public LiveScope getCurrentScope() {
        return LiveScope.SESSION;
    }

    @Override // X.C04Q4
    public void initState() {
        setInit(true);
    }

    @Override // X.C04Q4
    public String getNodeName(LiveSessionState state) {
        String strName;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getContainerLifecycle() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(state.getDes());
            sb.append('_');
            ContainerLifecycle containerLifecycle = state.getContainerLifecycle();
            if (containerLifecycle != null) {
                strName = containerLifecycle.name();
            } else {
                strName = null;
            }
            sb.append(strName);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(state.getDes());
    }

    @Override // X.C04Q4
    public boolean isNeedRecordNode(String nodeName) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        LiveSessionState liveSessionState = LiveSessionState.SESSION_CONTAINER_STATE_CHANGED;
        liveSessionState.getContainerLifecycle();
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_CREATE_VIEW;
        if (!Intrinsics.areEqual(nodeName, getNodeName(liveSessionState)) && !Intrinsics.areEqual(nodeName, getNodeName(LiveSessionState.SESSION_EXIT_CONTAINER))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveSessionStateManager(C1161304Zk context, C1136604Px c1136604Px) {
        super(context, c1136604Px);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(List<C0BC0<C1161304Zk, ? extends LiveContext>> list, List<? extends C0BC0<C1161304Zk, ? extends LiveContext>> list2) {
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            C0BC0 c0bc0 = (C0BC0) it.next();
            ((ArrayList) list).add(c0bc0);
            c0bc0.LJ = getMContext();
        }
    }

    @Override // X.C04Q4
    public boolean isCanReportLog(String nodeName, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return Intrinsics.areEqual(nodeName, getNodeName(LiveSessionState.SESSION_EXIT_CONTAINER));
    }

    @Override // X.C04Q4
    public /* bridge */ /* synthetic */ List handlerState(C04NP c04np, String str, List list) {
        return handlerState((LiveSessionState) c04np, str, (List<? extends C04Q7<?>>) list);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<X.C0BC0<X.C1161304Zk, ? extends com.bytedance.android.livesdk.room.data.LiveContext>> handlerState(com.bytedance.android.livesdk.room.state.LiveSessionState r12, java.lang.String r13, java.util.List<? extends X.C04Q7<?>> r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.room.LiveSessionStateManager.handlerState(com.bytedance.android.livesdk.room.state.LiveSessionState, java.lang.String, java.util.List):java.util.List");
    }
}
