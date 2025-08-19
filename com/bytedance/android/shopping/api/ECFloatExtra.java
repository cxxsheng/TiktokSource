package com.bytedance.android.shopping.api;

import android.widget.RelativeLayout;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECFloatExtra {
    public final Long enterRoomId;
    public final HashMap<String, String> mobParams;
    public final RelativeLayout.LayoutParams params;
    public final String requestPage;

    public final ECFloatExtra copy(String requestPage, Long l, HashMap<String, String> map, RelativeLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        return new ECFloatExtra(requestPage, l, map, layoutParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECFloatExtra)) {
            return false;
        }
        ECFloatExtra eCFloatExtra = (ECFloatExtra) obj;
        return Intrinsics.areEqual(this.requestPage, eCFloatExtra.requestPage) && Intrinsics.areEqual(this.enterRoomId, eCFloatExtra.enterRoomId) && Intrinsics.areEqual(this.mobParams, eCFloatExtra.mobParams) && Intrinsics.areEqual(this.params, eCFloatExtra.params);
    }

    public int hashCode() {
        int iHashCode = this.requestPage.hashCode() * 31;
        Long l = this.enterRoomId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        HashMap<String, String> map = this.mobParams;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        RelativeLayout.LayoutParams layoutParams = this.params;
        return iHashCode3 + (layoutParams != null ? layoutParams.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECFloatExtra(requestPage=");
        sb.append(this.requestPage);
        sb.append(", enterRoomId=");
        sb.append(this.enterRoomId);
        sb.append(", mobParams=");
        sb.append(this.mobParams);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getEnterRoomId() {
        return this.enterRoomId;
    }

    public final HashMap<String, String> getMobParams() {
        return this.mobParams;
    }

    public final RelativeLayout.LayoutParams getParams() {
        return this.params;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public ECFloatExtra() {
        this("", null, null, null);
    }

    public ECFloatExtra(String requestPage, Long l, HashMap<String, String> map, RelativeLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.requestPage = requestPage;
        this.enterRoomId = l;
        this.mobParams = map;
        this.params = layoutParams;
    }
}
