package com.bytedance.oscar.channel.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public final class OscarFinalNetResponse {
    public String success = "";
    public List<OscarNetRequest> data = new ArrayList();

    public final List<OscarNetRequest> getData() {
        return this.data;
    }

    public final String getSuccess() {
        return this.success;
    }

    public final void setData(List<OscarNetRequest> list) {
        this.data = list;
    }

    public final void setSuccess(String str) {
        this.success = str;
    }
}
