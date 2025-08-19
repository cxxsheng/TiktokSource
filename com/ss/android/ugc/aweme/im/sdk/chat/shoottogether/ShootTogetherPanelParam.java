package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether;

import X.InterfaceC558020Lnp;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShootTogetherPanelParam implements Serializable {
    public final InterfaceC558020Lnp actionCallback;
    public final String convId;
    public final String enterFrom;
    public final String enterMethod;
    public final int fromHistoryPanel;

    public final ShootTogetherPanelParam copy(String convId, String str, String str2, int i, InterfaceC558020Lnp interfaceC558020Lnp) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        return new ShootTogetherPanelParam(convId, str, str2, i, interfaceC558020Lnp);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShootTogetherPanelParam)) {
            return false;
        }
        ShootTogetherPanelParam shootTogetherPanelParam = (ShootTogetherPanelParam) obj;
        return Intrinsics.areEqual(this.convId, shootTogetherPanelParam.convId) && Intrinsics.areEqual(this.enterFrom, shootTogetherPanelParam.enterFrom) && Intrinsics.areEqual(this.enterMethod, shootTogetherPanelParam.enterMethod) && this.fromHistoryPanel == shootTogetherPanelParam.fromHistoryPanel && Intrinsics.areEqual(this.actionCallback, shootTogetherPanelParam.actionCallback);
    }

    public int hashCode() {
        int iHashCode = this.convId.hashCode() * 31;
        String str = this.enterFrom;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enterMethod;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.fromHistoryPanel) * 31;
        InterfaceC558020Lnp interfaceC558020Lnp = this.actionCallback;
        return iHashCode3 + (interfaceC558020Lnp != null ? interfaceC558020Lnp.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherPanelParam(convId=");
        sb.append(this.convId);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", fromHistoryPanel=");
        sb.append(this.fromHistoryPanel);
        sb.append(", actionCallback=");
        sb.append(this.actionCallback);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InterfaceC558020Lnp getActionCallback() {
        return this.actionCallback;
    }

    public final String getConvId() {
        return this.convId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final int getFromHistoryPanel() {
        return this.fromHistoryPanel;
    }

    public ShootTogetherPanelParam(String convId, String str, String str2, int i, InterfaceC558020Lnp interfaceC558020Lnp) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        this.convId = convId;
        this.enterFrom = str;
        this.enterMethod = str2;
        this.fromHistoryPanel = i;
        this.actionCallback = interfaceC558020Lnp;
    }
}
