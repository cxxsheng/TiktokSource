package com.ss.android.ugc.aweme.shortvideo.dylite.diary;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes.dex */
public final class DiaryThemeModelList {

    @SerializedName("diary_template_list")
    public List<DiaryThemeModel> list;

    public final List<DiaryThemeModel> getList() {
        return this.list;
    }

    public final void setList(List<DiaryThemeModel> list) {
        this.list = list;
    }
}
