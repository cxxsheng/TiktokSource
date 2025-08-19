package com.ss.android.ugc.aweme.shortvideo.dylite.diary;

import com.bytedance.retrofit2.http.GET;
import com.ss.android.ugc.aweme.shortvideo.rapidredpack.NewBaseResponse;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface DiaryThemeListRepo {
    @GET("/aweme/lite/v1/diary/theme_list")
    Observable<NewBaseResponse<DiaryThemeModelList>> getDiaryTheme();
}
