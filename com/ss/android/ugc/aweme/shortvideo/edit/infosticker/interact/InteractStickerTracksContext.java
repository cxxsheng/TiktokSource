package com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact;

import X.C2268221DjV;
import X.C353501Is;
import X.C716020Rw5;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes10.dex */
public class InteractStickerTracksContext implements Serializable {
    public static final int INDEX_POI_TRACK = 0;
    public String extra;

    @SerializedName("multi_edit_map")
    public LinkedHashMap<String, List<InteractStickerStruct>> multiEditMap;

    @SerializedName("multi_record_map")
    public LinkedHashMap<String, List<InteractStickerStruct>> multiRecordMap;
    public LinkedHashMap<String, InteractStickerStruct> structEditLinkedHashMap;
    public LinkedHashMap<String, InteractStickerStruct> structRecordLinkedHashMap;

    public String getExtra() {
        return this.extra;
    }

    public List<InteractStickerStruct> getVoteStructs() {
        LinkedHashMap<String, List<InteractStickerStruct>> linkedHashMap = this.multiEditMap;
        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
            return this.multiEditMap.get(String.valueOf(1));
        }
        return null;
    }

    public InteractStickerStruct getLiveTagStruct() {
        LinkedHashMap<String, List<InteractStickerStruct>> linkedHashMap = this.multiEditMap;
        if (linkedHashMap == null || linkedHashMap.isEmpty()) {
            return null;
        }
        List<InteractStickerStruct> list = this.multiEditMap.get(String.valueOf(25));
        if (CollectionUtils.isEmpty(list)) {
            return null;
        }
        return list.get(0);
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public boolean isEmpty(InteractTrackPage... interactTrackPageArr) {
        for (InteractTrackPage interactTrackPage : interactTrackPageArr) {
            if (!LIZ(interactTrackPage).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public final LinkedHashMap<String, List<InteractStickerStruct>> LIZ(InteractTrackPage interactTrackPage) {
        int i = C716020Rw5.LIZ[interactTrackPage.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return new LinkedHashMap<>();
            }
            if (this.multiEditMap == null) {
                this.multiEditMap = C353501Is.LIZ(this.structEditLinkedHashMap);
            }
            return this.multiEditMap;
        }
        if (this.multiRecordMap == null) {
            this.multiRecordMap = C353501Is.LIZ(this.structRecordLinkedHashMap);
        }
        return this.multiRecordMap;
    }

    public List<InteractStickerStruct> getStickerStructsByPage(InteractTrackPage... interactTrackPageArr) {
        ArrayList arrayList = new ArrayList();
        for (InteractTrackPage interactTrackPage : interactTrackPageArr) {
            LinkedHashMap<String, List<InteractStickerStruct>> linkedHashMapLIZ = LIZ(interactTrackPage);
            Iterator<String> it = linkedHashMapLIZ.keySet().iterator();
            while (it.hasNext()) {
                List<InteractStickerStruct> list = linkedHashMapLIZ.get(it.next());
                if (list != null) {
                    arrayList.addAll(list);
                }
            }
        }
        return arrayList;
    }

    public static int LIZIZ(InteractStickerStruct interactStickerStruct) {
        if (interactStickerStruct == null) {
            return -1;
        }
        switch (interactStickerStruct.getType()) {
            case 4:
                if (C2268221DjV.LIZ().LIZLLL().enableCommentStickerNative()) {
                }
                break;
        }
        return -1;
    }

    public List<InteractStickerStruct> getTrackByType(Integer num, InteractTrackPage interactTrackPage) {
        LinkedHashMap<String, List<InteractStickerStruct>> linkedHashMapLIZ = LIZ(interactTrackPage);
        if (linkedHashMapLIZ.isEmpty()) {
            return null;
        }
        return linkedHashMapLIZ.get(String.valueOf(num));
    }

    public void addStickerStructs(List<InteractStickerStruct> list, InteractTrackPage interactTrackPage) {
        LinkedHashMap<String, List<InteractStickerStruct>> linkedHashMapLIZ = LIZ(interactTrackPage);
        if (!CollectionUtils.isEmpty(list)) {
            for (InteractStickerStruct interactStickerStruct : list) {
                int iLIZIZ = LIZIZ(interactStickerStruct);
                if (linkedHashMapLIZ.get(String.valueOf(iLIZIZ)) == null) {
                    linkedHashMapLIZ.put(String.valueOf(iLIZIZ), new ArrayList());
                }
                linkedHashMapLIZ.get(String.valueOf(iLIZIZ)).add(interactStickerStruct);
            }
        }
    }

    public void upDateStickerStructs(List<InteractStickerStruct> list, InteractTrackPage interactTrackPage) {
        LinkedHashMap<String, List<InteractStickerStruct>> linkedHashMapLIZ = LIZ(interactTrackPage);
        linkedHashMapLIZ.clear();
        if (!CollectionUtils.isEmpty(list)) {
            for (InteractStickerStruct interactStickerStruct : list) {
                int iLIZIZ = LIZIZ(interactStickerStruct);
                if (linkedHashMapLIZ.get(String.valueOf(iLIZIZ)) == null) {
                    linkedHashMapLIZ.put(String.valueOf(iLIZIZ), new ArrayList());
                }
                linkedHashMapLIZ.get(String.valueOf(iLIZIZ)).add(interactStickerStruct);
            }
        }
    }
}
