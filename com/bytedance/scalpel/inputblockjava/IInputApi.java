package com.bytedance.scalpel.inputblockjava;

import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes53.dex */
public interface IInputApi {
    @POST("/explore/api/v1/input")
    Observable<String> reportInputBlock(@Body TypedOutput typedOutput, @MaxLength int i, @HeaderList List<Header> list);
}
