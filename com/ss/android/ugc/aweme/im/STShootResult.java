package com.ss.android.ugc.aweme.im;

import X.InterfaceC570150MHq;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class STShootResult implements Serializable {
    public InterfaceC570150MHq handler;
    public final Integer height;
    public final UrlModel urlModel;
    public final Integer width;

    public final STShootResult copy(UrlModel urlModel, Integer num, Integer num2, InterfaceC570150MHq interfaceC570150MHq) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        return new STShootResult(urlModel, num, num2, interfaceC570150MHq);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof STShootResult)) {
            return false;
        }
        STShootResult sTShootResult = (STShootResult) obj;
        return Intrinsics.areEqual(this.urlModel, sTShootResult.urlModel) && Intrinsics.areEqual(this.width, sTShootResult.width) && Intrinsics.areEqual(this.height, sTShootResult.height) && Intrinsics.areEqual(this.handler, sTShootResult.handler);
    }

    public int hashCode() {
        int iHashCode = this.urlModel.hashCode() * 31;
        Integer num = this.width;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        InterfaceC570150MHq interfaceC570150MHq = this.handler;
        return iHashCode3 + (interfaceC570150MHq != null ? interfaceC570150MHq.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("STShootResult(urlModel=");
        sb.append(this.urlModel);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", handler=");
        sb.append(this.handler);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InterfaceC570150MHq getHandler() {
        return this.handler;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final UrlModel getUrlModel() {
        return this.urlModel;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final void setHandler(InterfaceC570150MHq interfaceC570150MHq) {
        this.handler = interfaceC570150MHq;
    }

    public STShootResult(UrlModel urlModel, Integer num, Integer num2, InterfaceC570150MHq interfaceC570150MHq) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        this.urlModel = urlModel;
        this.width = num;
        this.height = num2;
        this.handler = interfaceC570150MHq;
    }
}
