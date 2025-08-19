package com.ss.android.ugc.aweme.qrcode.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class ImplicitCodeParserResp<T> extends BaseResponse implements Serializable {

    @SerializedName("data")
    public T data;

    public final T getData() {
        return this.data;
    }

    public final T getContent() {
        try {
            checkValid();
            return this.data;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.dat.imp34", "gcon2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void setData(T t2) {
        this.data = t2;
    }
}
