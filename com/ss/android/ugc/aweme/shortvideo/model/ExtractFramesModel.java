package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ExtractFramesModel implements Serializable {

    @SerializedName("extractFramesDir")
    public String extractFramesDir;

    @SerializedName("extractType")
    public String extractType;

    @SerializedName("first_frame_with_effect")
    public ExtraEffectFrameItem firstFrameWithEffect;

    @SerializedName("frames")
    public HashMap<Integer, ArrayList<String>> frames;

    @SerializedName("frames_v1")
    public HashMap<Integer, ArrayList<FrameItem>> framesV1;

    @SerializedName("multiStickersMap")
    public HashMap<Integer, List<String>> multiStickers;

    @SerializedName("stickerIds")
    public String stickerIds;

    @SerializedName("stickerFacesMap")
    public final HashMap<Integer, String> stickerPersons;

    public final String getExtractFramesDir() {
        return this.extractFramesDir;
    }

    public final String getExtractType() {
        return this.extractType;
    }

    public final ExtraEffectFrameItem getFirstFrameWithEffect() {
        return this.firstFrameWithEffect;
    }

    public final HashMap<Integer, ArrayList<String>> getFrames() {
        return this.frames;
    }

    public final HashMap<Integer, ArrayList<FrameItem>> getFramesV1() {
        return this.framesV1;
    }

    public final HashMap<Integer, List<String>> getMultiStickers() {
        return this.multiStickers;
    }

    public final String getStickerIds() {
        return this.stickerIds;
    }

    public final HashMap<Integer, String> getStickerPersons() {
        return this.stickerPersons;
    }

    public final void clearAllFrames() {
        this.frames.clear();
        HashMap<Integer, ArrayList<FrameItem>> map = this.framesV1;
        if (map != null) {
            map.clear();
        }
    }

    public final void removeFileAndResetData() {
        FileUtils.LJIJ(this.extractFramesDir);
        FileUtils.LJIJI(this.extractFramesDir);
        clearAllFrames();
    }

    public final int getFrameSize() {
        if (!this.frames.isEmpty()) {
            return this.frames.size();
        }
        HashMap<Integer, ArrayList<FrameItem>> map = this.framesV1;
        if (map != null) {
            return map.size();
        }
        return 0;
    }

    public final void removeMultiImages() {
        List<String> list;
        int frameSize = getFrameSize();
        HashMap<Integer, List<String>> map = this.multiStickers;
        if (map != null && (!map.isEmpty()) && (list = map.get(Integer.valueOf(frameSize))) != null) {
            list.clear();
        }
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final ExtractFramesModel clone() {
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        parcelObtain.writeValue(this);
        parcelObtain.setDataPosition(0);
        Object value = parcelObtain.readValue(ExtractFramesModel.class.getClassLoader());
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel");
        ExtractFramesModel extractFramesModel = (ExtractFramesModel) value;
        parcelObtain.recycle();
        return extractFramesModel;
    }

    public final void removeLastSegment() {
        if (!this.frames.isEmpty()) {
            this.frames.remove(Integer.valueOf(r1.size() - 1));
            return;
        }
        HashMap<Integer, ArrayList<FrameItem>> map = this.framesV1;
        if (map == null || !(!map.isEmpty())) {
            return;
        }
        map.remove(Integer.valueOf(map.size() - 1));
    }

    public final void clearFramesAtLastSegment() {
        ArrayList<FrameItem> arrayList;
        if (!this.frames.isEmpty()) {
            ArrayList<String> arrayList2 = this.frames.get(Integer.valueOf(r1.size() - 1));
            if (arrayList2 != null) {
                Iterator<String> it = arrayList2.iterator();
                while (it.hasNext()) {
                    FileUtils.LJIJI(it.next());
                }
            }
            ArrayList<String> arrayList3 = this.frames.get(Integer.valueOf(r1.size() - 1));
            if (arrayList3 != null) {
                arrayList3.clear();
                return;
            }
            return;
        }
        HashMap<Integer, ArrayList<FrameItem>> map = this.framesV1;
        if (map != null && (arrayList = map.get(Integer.valueOf(map.size() - 1))) != null) {
            Iterator<FrameItem> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                FileUtils.LJIJI(it2.next().getPath());
            }
            arrayList.clear();
        }
    }

    public final void clearAllFramesAndFiles() {
        if (!this.frames.isEmpty()) {
            Iterator<Map.Entry<Integer, ArrayList<String>>> it = this.frames.entrySet().iterator();
            while (it.hasNext()) {
                Iterator<T> it2 = it.next().getValue().iterator();
                while (it2.hasNext()) {
                    FileUtils.LJIJI((String) it2.next());
                }
            }
            this.frames.clear();
            return;
        }
        HashMap<Integer, ArrayList<FrameItem>> map = this.framesV1;
        if (map != null) {
            Iterator<Map.Entry<Integer, ArrayList<FrameItem>>> it3 = map.entrySet().iterator();
            while (it3.hasNext()) {
                Iterator<T> it4 = it3.next().getValue().iterator();
                while (it4.hasNext()) {
                    FileUtils.LJIJI(((FrameItem) it4.next()).getPath());
                }
            }
            map.clear();
        }
        HashMap<Integer, ArrayList<FrameItem>> map2 = this.framesV1;
        if (map2 != null) {
            map2.clear();
        }
    }

    public final List<FrameItem> getAllFrames() {
        List<String> list;
        List<String> list2;
        ArrayList<FrameItem> arrayList;
        ArrayList arrayList2 = new ArrayList();
        int frameSize = getFrameSize();
        for (int i = 0; i < frameSize; i++) {
            ArrayList<String> arrayList3 = this.frames.get(Integer.valueOf(i));
            if (arrayList3 != null && (!arrayList3.isEmpty())) {
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator<String> it = arrayList3.iterator();
                while (it.hasNext()) {
                    arrayList4.add(new FrameItem(it.next(), 1, -1, false, null, null));
                }
                arrayList2.addAll(arrayList4);
            }
            HashMap<Integer, ArrayList<FrameItem>> map = this.framesV1;
            if (map != null && (arrayList = map.get(Integer.valueOf(i))) != null && (!arrayList.isEmpty())) {
                arrayList2.addAll(arrayList);
            }
            String str = this.stickerPersons.get(Integer.valueOf(i));
            if (str != null && str.length() > 0) {
                arrayList2.add(new FrameItem(str, 1, -1, false, null, null));
            }
            HashMap<Integer, List<String>> map2 = this.multiStickers;
            if (map2 != null && (list2 = map2.get(Integer.valueOf(i))) != null && (true ^ list2.isEmpty())) {
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(new FrameItem((String) it2.next(), 1, -1, false, null, null));
                }
                arrayList2.addAll(arrayList5);
            }
        }
        HashMap<Integer, List<String>> map3 = this.multiStickers;
        if (map3 != null && (list = map3.get(Integer.valueOf(frameSize))) != null && (!list.isEmpty())) {
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList6.add(new FrameItem((String) it3.next(), 1, -1, false, null, null));
            }
            arrayList2.addAll(arrayList6);
        }
        return arrayList2;
    }

    public final String getExtractFramesExtraMsg() {
        Integer numValueOf;
        List<String> list;
        boolean z;
        ArrayList<FrameItem> arrayList;
        StringBuilder sb = new StringBuilder("{");
        sb.append("frames size:" + this.frames.size() + ',');
        StringBuilder sb2 = new StringBuilder("frames v1 size:");
        HashMap<Integer, ArrayList<FrameItem>> map = this.framesV1;
        Integer numValueOf2 = null;
        if (map != null) {
            numValueOf = Integer.valueOf(map.size());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(',');
        sb.append(sb2.toString());
        sb.append("sticker persons:" + this.stickerPersons.size() + ',');
        StringBuilder sb3 = new StringBuilder("multi stickers:");
        HashMap<Integer, List<String>> map2 = this.multiStickers;
        if (map2 != null) {
            numValueOf2 = Integer.valueOf(map2.size());
        }
        sb3.append(numValueOf2);
        sb3.append(',');
        sb.append(sb3.toString());
        int frameSize = getFrameSize();
        int size = 0;
        int size2 = 0;
        int i = 0;
        int size3 = 0;
        for (int i2 = 0; i2 < frameSize; i2++) {
            try {
                ArrayList<String> arrayList2 = this.frames.get(Integer.valueOf(i2));
                if (arrayList2 != null && (!arrayList2.isEmpty())) {
                    size += arrayList2.size();
                }
                HashMap<Integer, ArrayList<FrameItem>> map3 = this.framesV1;
                if (map3 != null && (arrayList = map3.get(Integer.valueOf(i2))) != null && (!arrayList.isEmpty())) {
                    size2 += arrayList.size();
                }
                String str = this.stickerPersons.get(Integer.valueOf(i2));
                if (str != null) {
                    if (str.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i++;
                    }
                }
                HashMap<Integer, List<String>> map4 = this.multiStickers;
                if (map4 != null && (list = map4.get(Integer.valueOf(i2))) != null && (true ^ list.isEmpty())) {
                    size3 += list.size();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mo.ext47", "gextfra4exms", "java/lang/Exception", ProfileManager.VERSION);
                sb.append("exception:" + Log.getStackTraceString(e) + ',');
            }
        }
        sb.append("frames list size:" + size + ',');
        sb.append("framesv1 list size:" + size2 + ',');
        sb.append("stcikerpersion size:" + i + ',');
        StringBuilder sb4 = new StringBuilder("multi sticker size:");
        sb4.append(size3);
        sb.append(sb4.toString());
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void setFirstFrameWithEffect(ExtraEffectFrameItem extraEffectFrameItem) {
        this.firstFrameWithEffect = extraEffectFrameItem;
    }

    public final void setFramesV1(HashMap<Integer, ArrayList<FrameItem>> map) {
        this.framesV1 = map;
    }

    public final void setMultiStickers(HashMap<Integer, List<String>> map) {
        this.multiStickers = map;
    }

    public final void setStickerIds(String str) {
        this.stickerIds = str;
    }

    public final void setExtractFramesDir(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extractFramesDir = str;
    }

    public final void setExtractType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extractType = str;
    }

    public final void setFrames(HashMap<Integer, ArrayList<String>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.frames = map;
    }

    public ExtractFramesModel(String extractType) {
        Intrinsics.checkNotNullParameter(extractType, "extractType");
        this.extractType = extractType;
        this.extractFramesDir = "";
        this.stickerPersons = new HashMap<>();
        this.multiStickers = new HashMap<>();
        this.frames = new HashMap<>();
        this.framesV1 = new HashMap<>();
    }

    public final void addMultiImages(List<String> imagePaths) {
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        if (imagePaths.isEmpty()) {
            return;
        }
        int frameSize = getFrameSize();
        HashMap<Integer, List<String>> map = this.multiStickers;
        if (map != null) {
            if (map.get(Integer.valueOf(frameSize)) == null) {
                map.put(Integer.valueOf(frameSize), new ArrayList());
            }
            List<String> list = map.get(Integer.valueOf(frameSize));
            if (list != null) {
                list.addAll(imagePaths);
            }
        }
    }

    public final void addFrameAtLastSegment(FrameItem frameItem) {
        ArrayList<FrameItem> arrayList;
        Intrinsics.checkNotNullParameter(frameItem, "frameItem");
        if (!this.frames.isEmpty()) {
            ArrayList<String> arrayList2 = this.frames.get(Integer.valueOf(r1.size() - 1));
            if (arrayList2 != null) {
                arrayList2.add(frameItem.getPath());
                return;
            }
            return;
        }
        HashMap<Integer, ArrayList<FrameItem>> map = this.framesV1;
        if (map == null || (arrayList = map.get(Integer.valueOf(map.size() - 1))) == null) {
            return;
        }
        arrayList.add(frameItem);
    }

    public final void addFrameSegment(ArrayList<FrameItem> segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (!this.frames.isEmpty()) {
            HashMap<Integer, ArrayList<String>> map = this.frames;
            Integer numValueOf = Integer.valueOf(map.size());
            ArrayList<String> arrayList = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(segment, 10));
            Iterator<FrameItem> it = segment.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getPath());
            }
            map.put(numValueOf, arrayList);
            return;
        }
        HashMap<Integer, ArrayList<FrameItem>> map2 = this.framesV1;
        if (map2 != null) {
            map2.put(Integer.valueOf(map2.size()), segment);
        }
    }
}
