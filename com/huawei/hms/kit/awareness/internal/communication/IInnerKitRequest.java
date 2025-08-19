package com.huawei.hms.kit.awareness.internal.communication;

import android.os.Parcelable;
import com.huawei.hms.kit.awareness.barrier.internal.g;

/* loaded from: classes30.dex */
public interface IInnerKitRequest extends Parcelable {

    /* renamed from: com.huawei.hms.kit.awareness.internal.communication.IInnerKitRequest$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static InnerKitResponse $default$buildResponse(IInnerKitRequest iInnerKitRequest, int i) {
            return new InnerKitResponse(iInnerKitRequest.getAppInfo(), iInnerKitRequest.getKey(), i);
        }
    }

    InnerKitResponse buildResponse(int i);

    AppInfo getAppInfo();

    String getKey();

    g getRequest();

    int getUid();
}
