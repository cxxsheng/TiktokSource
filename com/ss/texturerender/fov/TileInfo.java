package com.ss.texturerender.fov;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class TileInfo {
    public int backgroundTileHeightCount;
    public int backgroundTileWidthCount;
    public int dstTileHeightCount;
    public int dstTileWidthCount;
    public LinkedList<Pair<Integer, Integer>> mappedBackgroundIndexPairs;
    public LinkedList<Pair<Integer, Integer>> mappedOverlayIndexPairs;
    public float normalizedBackgroundTileHeight;
    public float normalizedBackgroundTileWidth;
    public float normalizedDstTileHeight;
    public float normalizedDstTileWidth;
    public float normalizedSrcTileHeight;
    public float normalizedSrcTileWidth;
    public int paddingY;
    public int srcTileHeightCount;
    public int srcTileWidthCount;
    public int streamIndex;
    public int tileHeight;
    public int tileWidth;
    public JSONArray visibleArray;

    public int getBackgroundTexHeight() {
        return this.tileHeight * this.backgroundTileHeightCount;
    }

    public int getBackgroundTexWidth() {
        return this.tileWidth * this.backgroundTileWidthCount;
    }

    public int getDecodedFrameHeight() {
        return this.tileHeight * this.srcTileHeightCount;
    }

    public int getDecodedFrameWidth() {
        return this.tileWidth * this.srcTileWidthCount;
    }

    public boolean is3DInput() {
        if (this.tileHeight >= this.tileWidth * 2) {
            return true;
        }
        return false;
    }

    public static TileInfo create(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                TileInfo tileInfo = new TileInfo();
                tileInfo.streamIndex = JSONObjectProtectorUtils.getInt(jSONObject, "stream_index");
                tileInfo.tileWidth = JSONObjectProtectorUtils.getInt(jSONObject, "tile_width");
                tileInfo.tileHeight = JSONObjectProtectorUtils.getInt(jSONObject, "tile_height");
                tileInfo.srcTileWidthCount = JSONObjectProtectorUtils.getInt(jSONObject, "tile_width_count");
                int i = JSONObjectProtectorUtils.getInt(jSONObject, "tile_height_count");
                tileInfo.srcTileHeightCount = i;
                tileInfo.normalizedSrcTileWidth = 1.0f / tileInfo.srcTileWidthCount;
                tileInfo.normalizedSrcTileHeight = 1.0f / i;
                tileInfo.dstTileWidthCount = JSONObjectProtectorUtils.getInt(jSONObject, "source_tile_width_count");
                int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "source_tile_height_count");
                tileInfo.dstTileHeightCount = i2;
                tileInfo.normalizedDstTileWidth = 1.0f / tileInfo.dstTileWidthCount;
                tileInfo.normalizedDstTileHeight = 1.0f / i2;
                tileInfo.visibleArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "tile_visible");
                tileInfo.backgroundTileWidthCount = JSONObjectProtectorUtils.getInt(jSONObject, "bg_tile_width_count");
                int i3 = JSONObjectProtectorUtils.getInt(jSONObject, "bg_tile_height_count");
                tileInfo.backgroundTileHeightCount = i3;
                tileInfo.normalizedBackgroundTileWidth = 1.0f / tileInfo.backgroundTileWidthCount;
                tileInfo.normalizedBackgroundTileHeight = 1.0f / i3;
                tileInfo.paddingY = tileInfo.tileHeight % tileInfo.tileWidth;
                LinkedList<Pair<Integer, Integer>> linkedList = new LinkedList<>();
                LinkedList<Pair<Integer, Integer>> linkedList2 = new LinkedList<>();
                int i4 = tileInfo.backgroundTileWidthCount * tileInfo.backgroundTileHeightCount;
                for (int i5 = 0; i5 < tileInfo.visibleArray.length(); i5++) {
                    int i6 = JSONArrayProtectorUtils.getInt(tileInfo.visibleArray, i5);
                    if (i6 >= 0) {
                        if (i5 < i4) {
                            linkedList.add(new Pair<>(Integer.valueOf(i5), Integer.valueOf(i6)));
                        } else {
                            linkedList2.add(new Pair<>(Integer.valueOf(i5), Integer.valueOf(i6 - i4)));
                        }
                    }
                }
                tileInfo.mappedBackgroundIndexPairs = linkedList;
                tileInfo.mappedOverlayIndexPairs = linkedList2;
                return tileInfo;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.fov.TileInfo", "c", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }
}
