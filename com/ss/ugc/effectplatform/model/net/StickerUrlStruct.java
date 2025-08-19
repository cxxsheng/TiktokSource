package com.ss.ugc.effectplatform.model.net;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class StickerUrlStruct implements Serializable {
    public Long data_size;
    public String file_cs;
    public String file_hash;
    public Integer height;
    public String player_access_key;
    public String uri;
    public String url_key;
    public List<String> url_list;
    public Integer width;

    public StickerUrlStruct() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public StickerUrlStruct(String str, List<String> list, Long l, Integer num, Integer num2, String str2, String str3, String str4, String str5) {
        this.uri = str;
        this.url_list = list;
        this.data_size = l;
        this.width = num;
        this.height = num2;
        this.url_key = str2;
        this.file_hash = str3;
        this.file_cs = str4;
        this.player_access_key = str5;
    }
}
