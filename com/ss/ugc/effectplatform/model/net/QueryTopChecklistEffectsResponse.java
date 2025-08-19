package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.model.QueryTopChecklistEffectsModel;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class QueryTopChecklistEffectsResponse extends AbstractC2317351FgY<QueryTopChecklistEffectsModel> implements Serializable {
    public QueryTopChecklistEffectsModel data;
    public String message;
    public int status_code;

    public final QueryTopChecklistEffectsResponse copy(QueryTopChecklistEffectsModel queryTopChecklistEffectsModel, String str, int i) {
        return new QueryTopChecklistEffectsResponse(queryTopChecklistEffectsModel, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryTopChecklistEffectsResponse)) {
            return false;
        }
        QueryTopChecklistEffectsResponse queryTopChecklistEffectsResponse = (QueryTopChecklistEffectsResponse) obj;
        return Intrinsics.areEqual(this.data, queryTopChecklistEffectsResponse.data) && Intrinsics.areEqual(this.message, queryTopChecklistEffectsResponse.message) && this.status_code == queryTopChecklistEffectsResponse.status_code;
    }

    public int hashCode() {
        QueryTopChecklistEffectsModel queryTopChecklistEffectsModel = this.data;
        int iHashCode = (queryTopChecklistEffectsModel == null ? 0 : queryTopChecklistEffectsModel.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryTopChecklistEffectsResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final QueryTopChecklistEffectsModel getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public QueryTopChecklistEffectsModel getResponseData() {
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

    public QueryTopChecklistEffectsResponse() {
        this(null, null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        if (this.data == null) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC2317351FgY
    public boolean verifySign() {
        List<Effect> effects;
        List<Effect> bind_effects;
        List<Effect> collection;
        QueryTopChecklistEffectsModel queryTopChecklistEffectsModel = this.data;
        if (queryTopChecklistEffectsModel != null && (collection = queryTopChecklistEffectsModel.getCollection()) != null) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!((Effect) it.next()).verifySign()) {
                    return false;
                }
            }
        }
        QueryTopChecklistEffectsModel queryTopChecklistEffectsModel2 = this.data;
        if (queryTopChecklistEffectsModel2 != null && (bind_effects = queryTopChecklistEffectsModel2.getBind_effects()) != null) {
            Iterator<T> it2 = bind_effects.iterator();
            while (it2.hasNext()) {
                if (!((Effect) it2.next()).verifySign()) {
                    return false;
                }
            }
        }
        QueryTopChecklistEffectsModel queryTopChecklistEffectsModel3 = this.data;
        if (queryTopChecklistEffectsModel3 != null && (effects = queryTopChecklistEffectsModel3.getEffects()) != null) {
            Iterator<T> it3 = effects.iterator();
            while (it3.hasNext()) {
                if (!((Effect) it3.next()).verifySign()) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public final void setData(QueryTopChecklistEffectsModel queryTopChecklistEffectsModel) {
        this.data = queryTopChecklistEffectsModel;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public QueryTopChecklistEffectsResponse(QueryTopChecklistEffectsModel queryTopChecklistEffectsModel, String str, int i) {
        this.data = queryTopChecklistEffectsModel;
        this.message = str;
        this.status_code = i;
    }
}
