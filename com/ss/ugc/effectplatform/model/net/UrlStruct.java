package com.ss.ugc.effectplatform.model.net;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes12.dex */
public final class UrlStruct implements Serializable {
    public Long DataSize;
    public String FileCs;
    public String FileHash;
    public Integer Height;
    public String PlayerAccessKey;
    public String Uri;
    public String UrlKey;
    public List<String> UrlList;
    public Integer Width;

    public UrlStruct() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public UrlStruct(String str, List<String> list, Long l, Integer num, Integer num2, String str2, String str3, String str4, String str5) {
        this.Uri = str;
        this.UrlList = list;
        this.DataSize = l;
        this.Width = num;
        this.Height = num2;
        this.UrlKey = str2;
        this.FileHash = str3;
        this.FileCs = str4;
        this.PlayerAccessKey = str5;
    }
}
