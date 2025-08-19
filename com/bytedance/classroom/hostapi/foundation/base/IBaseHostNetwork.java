package com.bytedance.classroom.hostapi.foundation.base;

import com.bytedance.classroom.hostapi.dependency.network.ClassroomHttpCall;
import com.bytedance.classroom.hostapi.dependency.network.HttpResponse;
import com.bytedance.classroom.hostapi.dependency.network.NameValuePair;
import com.google.gson.Gson;
import java.util.List;

/* loaded from: classes32.dex */
public interface IBaseHostNetwork {
    String domain();

    ClassroomHttpCall<HttpResponse> get(String str, List<NameValuePair> list);

    Gson gson();

    ClassroomHttpCall<HttpResponse> post(String str, List<NameValuePair> list, String str2, byte[] bArr);
}
