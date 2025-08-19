package com.bytedance.android.livesdk.vs.model;

import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface VSDataCenterScope extends VSApplicationScope {
    DataCenter getDataCenter();

    public static final class __ScopeImpl implements VSDataCenterScope, InterfaceC21081417Uz<VSApplicationScope> {
        public Object dataCenter;
        public final VSApplicationScope parentScope;

        public __ScopeImpl(VSApplicationScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.dataCenter = C21101717bA.LIZ;
            this.parentScope = parentScope;
        }

        public final VSDataCenterScope __buildScope() {
            if (this.dataCenter == C21101717bA.LIZ) {
                throw new UninitializedPropertyAccessException("dataCenter");
            }
            return this;
        }

        @Override // com.bytedance.android.livesdk.vs.model.VSDataCenterScope
        public final DataCenter getDataCenter() {
            return (DataCenter) this.dataCenter;
        }

        @Override // X.InterfaceC21081417Uz
        public final VSApplicationScope getParentScope() {
            return this.parentScope;
        }

        public final void setDataCenter(DataCenter dataCenter) {
            Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
            this.dataCenter = dataCenter;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
