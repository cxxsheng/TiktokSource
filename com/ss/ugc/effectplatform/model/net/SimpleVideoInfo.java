package com.ss.ugc.effectplatform.model.net;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes9.dex */
public final class SimpleVideoInfo implements Serializable {
    public List<String> cover_url_list;
    public String id;
    public List<String> playaddr_url_list;

    public SimpleVideoInfo() {
        this(null, null, null);
    }

    public SimpleVideoInfo(List<String> list, List<String> list2, String str) {
        this.cover_url_list = list;
        this.playaddr_url_list = list2;
        this.id = str;
    }
}
