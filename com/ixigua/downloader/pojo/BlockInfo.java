package com.ixigua.downloader.pojo;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class BlockInfo implements Serializable {
    public static final long serialVersionUID = 933239834152448790L;
    public final List<BlockItem> blockList = new ArrayList();

    public synchronized int getBlockSize() {
        return this.blockList.size();
    }

    public synchronized String getString() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<BlockItem> it = this.blockList.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().getString());
            }
            jSONObject.put("blockList", jSONArray);
        } catch (JSONException unused) {
            Logger.debug();
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public synchronized boolean isBlockAvailable() {
        for (BlockItem blockItem : this.blockList) {
            if (blockItem != null && (blockItem.getEnd() > 0 || blockItem.getDownloadedSize() > 0)) {
                return true;
            }
        }
        return false;
    }

    public synchronized void addBlock(BlockItem blockItem) {
        if (blockItem != null) {
            this.blockList.add(blockItem);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized com.ixigua.downloader.pojo.BlockItem getBlockItemByIdx(int r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r2 < 0) goto L15
            int r0 = r1.getBlockSize()     // Catch: java.lang.Throwable -> L12
            if (r2 >= r0) goto L15
            java.util.List<com.ixigua.downloader.pojo.BlockItem> r0 = r1.blockList     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L12
            com.ixigua.downloader.pojo.BlockItem r0 = (com.ixigua.downloader.pojo.BlockItem) r0     // Catch: java.lang.Throwable -> L12
            goto L16
        L12:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L15:
            r0 = 0
        L16:
            monitor-exit(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.downloader.pojo.BlockInfo.getBlockItemByIdx(int):com.ixigua.downloader.pojo.BlockItem");
    }

    public static BlockInfo parse(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                BlockInfo blockInfo = new BlockInfo();
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("blockList");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        BlockItem blockItem = BlockItem.parse(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                        if (blockItem != null) {
                            blockInfo.addBlock(blockItem);
                        }
                    }
                    return blockInfo;
                }
                return null;
            } catch (JSONException unused) {
                Logger.debug();
                return null;
            }
        }
        return null;
    }
}
