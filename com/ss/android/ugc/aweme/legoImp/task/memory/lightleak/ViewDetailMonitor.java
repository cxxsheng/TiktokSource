package com.ss.android.ugc.aweme.legoImp.task.memory.lightleak;

import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import io.reactivex.Observable;
import java.util.List;
import okhttp3.RequestBody;

/* loaded from: classes41.dex */
public final class ViewDetailMonitor {
    public static volatile ApiService LIZ;

    /* loaded from: classes21.dex */
    public interface ApiService {
        @Multipart
        @POST("/explore/api/v1/view")
        Observable<String> report(@Part("zip_file\"; filename=\"view_info.bin") RequestBody requestBody, @Part("params") RequestBody requestBody2, @HeaderList List<Header> list);
    }
}
