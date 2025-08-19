package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.live.base.model.NameValuePair;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes25.dex */
public class HttpResponse {
    public String LIZ;
    public int LIZIZ;
    public List<NameValuePair> LIZJ;
    public String LIZLLL;
    public byte[] LJ;
    public InputStream LJFF;
    public String LJI;
    public Object LJII;

    public HttpResponse setBody(byte[] bArr) {
        this.LJ = bArr;
        return this;
    }

    public HttpResponse setHeaders(List<NameValuePair> list) {
        this.LIZJ = list;
        return this;
    }

    public HttpResponse setMimeType(String str) {
        this.LIZLLL = str;
        return this;
    }

    public HttpResponse setReason(String str) {
        this.LJI = str;
        return this;
    }

    public HttpResponse setStatusCode(int i) {
        this.LIZIZ = i;
        return this;
    }

    public HttpResponse setUrl(String str) {
        this.LIZ = str;
        return this;
    }

    public final String LIZ(String str) {
        for (int i = 0; i < this.LIZJ.size(); i++) {
            if (str.equalsIgnoreCase(this.LIZJ.get(i).getName())) {
                return this.LIZJ.get(i).getValue();
            }
        }
        return null;
    }
}
