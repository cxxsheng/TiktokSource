package com.bytedance.android.xr.business.helper.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CoLogSheetResponse {
    public final String roomId;
    public final String token;
    public final String url;

    private Object[] getObjects() {
        return new Object[]{this.roomId, this.token, this.url};
    }

    public final CoLogSheetResponse copy(String roomId, String token, String url) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(url, "url");
        return new CoLogSheetResponse(roomId, token, url);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CoLogSheetResponse) {
            return CheckNpe.checkEqual(((CoLogSheetResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CoLogSheetResponse:%s,%s,%s", getObjects());
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUrl() {
        return this.url;
    }

    public CoLogSheetResponse(String roomId, String token, String url) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(url, "url");
        this.roomId = roomId;
        this.token = token;
        this.url = url;
    }
}
