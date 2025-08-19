package com.ixigua.downloader.pojo;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class BlockItem implements Serializable {
    public static final long serialVersionUID = -1958802510371603516L;
    public volatile long downloadedSize;
    public volatile long end;
    public volatile long start;

    public BlockItem() {
    }

    public long getDownloadedSize() {
        return this.downloadedSize;
    }

    public long getEnd() {
        return this.end;
    }

    public long getStart() {
        return this.start;
    }

    public String getString() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("start", this.start);
            jSONObject.put("end", this.end);
            jSONObject.put("downloadedSize", this.downloadedSize);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException unused) {
            Logger.debug();
            return null;
        }
    }

    public void setDownloadedSize(long j) {
        this.downloadedSize = j;
    }

    public void setEnd(long j) {
        this.end = j;
    }

    public void setStart(int i) {
        this.start = i;
    }

    public static BlockItem parse(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                BlockItem blockItem = new BlockItem();
                blockItem.start = jSONObject.optLong("start", 0L);
                blockItem.end = jSONObject.optLong("end", 0L);
                blockItem.downloadedSize = jSONObject.optInt("downloadedSize", 0);
                return blockItem;
            } catch (JSONException unused) {
                Logger.debug();
                return null;
            }
        }
        return null;
    }

    public BlockItem(long j, long j2, long j3) {
        this.start = j;
        this.end = j2;
        this.downloadedSize = j3;
    }
}
