package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes17.dex */
public class IntArray {

    @SerializedName("number")
    public List<Long> number = new ArrayList();

    public List<Long> getNumber() {
        return this.number;
    }
}
