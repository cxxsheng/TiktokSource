package com.tt.miniapp.jsworker.preload;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ImagePrefetchData {
    public int imageCacheCount;
    public int imageCacheCountTTOkhttp;
    public int prefetchHitCount;
    public int prefetchHitCountTTOkhttp;
    public int prefetchImageCount;
    public final ArrayList<String> notUsePrefetchList = new ArrayList<>();
    public final ArrayList<String> imageRespFailedList = new ArrayList<>();
    public final ArrayList<String> loadImageBeforePrefetchList = new ArrayList<>();
    public final ArrayList<String> imageRespNotFinishList = new ArrayList<>();

    public final JSONObject toJSON() throws JSONException {
        if (this.prefetchImageCount == 0) {
            return null;
        }
        JSONObject jSONObjectPut = new JSONObject().put("w_prefetch_images_count", this.prefetchImageCount).put("w_prefetch_hit_count", this.prefetchHitCount).put("w_image_cache_count", this.imageCacheCount).put("w_tt_ok_prefetch_hit_count", this.prefetchHitCountTTOkhttp).put("w_tt_ok_image_cache_count", this.imageCacheCountTTOkhttp).put("w_not_use_prefetch", this.notUsePrefetchList.size()).put("w_image_resp_failed", this.imageRespFailedList.size()).put("w_load_image_before_prefetch", this.loadImageBeforePrefetchList.size()).put("w_image_resp_not_finish", this.imageRespNotFinishList.size());
        JSONArray jSONArray = new JSONArray();
        int iMin = Math.min(5, this.notUsePrefetchList.size());
        for (int i = 0; i < iMin; i++) {
            jSONArray.put(this.notUsePrefetchList.get(i));
        }
        jSONObjectPut.put("w_not_use_prefetch_list", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        int iMin2 = Math.min(5, this.imageRespFailedList.size());
        for (int i2 = 0; i2 < iMin2; i2++) {
            jSONArray2.put(this.imageRespFailedList.get(i2));
        }
        jSONObjectPut.put("w_image_resp_failed_list", jSONArray2);
        JSONArray jSONArray3 = new JSONArray();
        int iMin3 = Math.min(5, this.loadImageBeforePrefetchList.size());
        for (int i3 = 0; i3 < iMin3; i3++) {
            jSONArray3.put(this.loadImageBeforePrefetchList.get(i3));
        }
        jSONObjectPut.put("w_load_image_before_prefetch_list", jSONArray3);
        JSONArray jSONArray4 = new JSONArray();
        int iMin4 = Math.min(5, this.imageRespNotFinishList.size());
        for (int i4 = 0; i4 < iMin4; i4++) {
            jSONArray4.put(this.imageRespNotFinishList.get(i4));
        }
        jSONObjectPut.put("w_image_resp_not_finish_list", jSONArray4);
        return jSONObjectPut;
    }
}
