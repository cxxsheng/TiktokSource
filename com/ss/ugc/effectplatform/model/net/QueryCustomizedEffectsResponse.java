package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class QueryCustomizedEffectsResponse extends AbstractC2317351FgY<QueryCustomizedEffectsData> implements Serializable {
    public QueryCustomizedEffectsData data;
    public String message;
    public int status_code;

    @Override // X.AbstractC2317351FgY
    public boolean verifySign() {
        return true;
    }

    public final QueryCustomizedEffectsData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public QueryCustomizedEffectsData getResponseData() {
        return this.data;
    }

    @Override // X.AbstractC2317351FgY
    public String getResponseMessage() {
        return this.message;
    }

    @Override // X.AbstractC2317351FgY
    public int getStatusCode() {
        return this.status_code;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public QueryCustomizedEffectsResponse() {
        this(0, null, null);
    }

    public final void setData(QueryCustomizedEffectsData queryCustomizedEffectsData) {
        this.data = queryCustomizedEffectsData;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public QueryCustomizedEffectsResponse(int i, String str, QueryCustomizedEffectsData queryCustomizedEffectsData) {
        this.status_code = i;
        this.message = str;
        this.data = queryCustomizedEffectsData;
    }
}
