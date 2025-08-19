package com.ss.android.ugc.gamora.editor.music;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import io.reactivex.Observable;

/* loaded from: classes32.dex */
public interface MusicApi {
    @GET
    Observable<TypedInput> doGet(@Url String str);
}
