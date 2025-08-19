package com.bytedance.apm.impl;

import X.C0HNW;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.util.FileUploadUtils;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.IMultipartUploader;
import com.bytedance.services.apm.api.IRequestTagHeaderProvider;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class DefaultTTNetImpl implements IHttpService {
    public static byte[] toByteArray(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        if (inputStream == null) {
            return new byte[0];
        }
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 != i) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                inputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static List<Header> convertHeaderMap(Map<String, String> map) {
        Map<String, String> requestTagHeader;
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null) {
                    arrayList.add(new Header(entry.getKey(), entry.getValue()));
                }
            }
        }
        IRequestTagHeaderProvider requestTagHeaderProvider = ApmContext.getRequestTagHeaderProvider();
        if (requestTagHeaderProvider != null && (requestTagHeader = requestTagHeaderProvider.getRequestTagHeader()) != null && !requestTagHeader.isEmpty()) {
            for (Map.Entry<String, String> entry2 : requestTagHeader.entrySet()) {
                if (entry2 != null) {
                    arrayList.add(new Header(entry2.getKey(), entry2.getValue()));
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.services.apm.api.IHttpService
    public HttpResponse doGet(String str, Map<String, String> map) throws IOException {
        Call<TypedInput> callFetch;
        List<Header> listConvertHeaderMap = convertHeaderMap(null);
        RetrofitMonitorService retrofitMonitorService = (RetrofitMonitorService) RetrofitUtils.createSsService(str, RetrofitMonitorService.class);
        if (listConvertHeaderMap != null && listConvertHeaderMap.size() > 0) {
            callFetch = retrofitMonitorService.fetch(str, listConvertHeaderMap, map, false);
        } else {
            callFetch = retrofitMonitorService.fetch(str, map, false);
        }
        SsResponse<TypedInput> ssResponseExecute = callFetch.execute();
        return new HttpResponse(ssResponseExecute.code(), toByteArray(ssResponseExecute.body().in()));
    }

    @Override // com.bytedance.services.apm.api.IHttpService
    public IMultipartUploader buildMultipartUpload(String str, String str2, boolean z) {
        return new C0HNW(str, null);
    }

    @Override // com.bytedance.services.apm.api.IHttpService
    public HttpResponse uploadFiles(String str, List<File> list, Map<String, String> map) {
        return FileUploadUtils.uploadFiles(str, list, map);
    }

    @Override // com.bytedance.services.apm.api.IHttpService
    public HttpResponse doPost(String str, byte[] bArr, Map<String, String> map) {
        int statusCode = 0;
        Call<TypedInput> callReport = ((RetrofitMonitorService) RetrofitUtils.createSsService(str, RetrofitMonitorService.class)).report(str, new TypedByteArray("application/json; charset=utf-8", bArr, new String[0]), convertHeaderMap(map), false);
        HashMap map2 = new HashMap();
        byte[] byteArray = null;
        try {
            SsResponse<TypedInput> ssResponseExecute = callReport.execute();
            byteArray = toByteArray(ssResponseExecute.body().in());
            List<Header> listHeaders = ssResponseExecute.headers();
            if (!ListUtils.isEmpty(listHeaders)) {
                for (Header header : listHeaders) {
                    map2.put(header.getName(), header.getValue());
                }
            }
            statusCode = ssResponseExecute.code();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.im.DefaultTTNetImpl", "dopo", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                if (th instanceof HttpResponseException) {
                    statusCode = ((HttpResponseException) th).getStatusCode();
                }
                if (th instanceof CronetIOException) {
                    statusCode = ((CronetIOException) th).getStatusCode();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.im.DefaultTTNetImpl", "dopo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return new HttpResponse(statusCode, map2, byteArray);
    }

    @Override // com.bytedance.services.apm.api.IHttpService
    public IMultipartUploader buildMultipartUpload(String str, String str2, boolean z, Map<String, String> map) {
        return new C0HNW(str, map);
    }
}
