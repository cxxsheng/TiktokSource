package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes44.dex */
public final class EmphasizedButtonGroup {

    @SerializedName("list")
    public List<String> list;

    @SerializedName("applyForAll")
    public Integer applyForAll = 0;

    @SerializedName("pattern")
    public Integer pattern = -1;

    public final Integer getApplyForAll() {
        return this.applyForAll;
    }

    public final List<String> getList() {
        return this.list;
    }

    public final Integer getPattern() {
        return this.pattern;
    }

    public final void setApplyForAll(Integer num) {
        this.applyForAll = num;
    }

    public final void setList(List<String> list) {
        this.list = list;
    }

    public final void setPattern(Integer num) {
        this.pattern = num;
    }
}
