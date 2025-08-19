package org.android.spdy;

import java.util.Map;

/* loaded from: classes3.dex */
public class SpdyDataProvider {
    public byte[] data;
    public boolean finished = true;
    public Map<String, String> postBody;

    public SpdyDataProvider(Map<String, String> map) {
        this.postBody = map;
    }

    public SpdyDataProvider(byte[] bArr) {
        this.data = bArr;
    }
}
