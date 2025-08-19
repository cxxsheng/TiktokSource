package com.ss.android.download.api.common;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public interface DefaultNetApi {
    @POST
    Call<String> doPostBody(@Url String str, @Body TypedOutput typedOutput, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @AddCommonParam boolean z);

    public static final class DefaultImpls {
        public static /* synthetic */ Call doPostBody$default(DefaultNetApi defaultNetApi, String str, TypedOutput typedOutput, Map map, List list, boolean z, int i, Object obj) {
            boolean z2 = z;
            Map map2 = map;
            if (obj == null) {
                List list2 = null;
                if ((i & 4) != 0) {
                    map2 = null;
                }
                if ((i & 8) == 0) {
                    list2 = list;
                }
                if ((i & 16) != 0) {
                    z2 = true;
                }
                return defaultNetApi.doPostBody(str, typedOutput, map2, list2, z2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doPostBody");
        }
    }
}
