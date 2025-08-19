package com.ss.android.ugc.closefriends.recorder.extractor;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentExtractFramesModel implements Serializable {

    @SerializedName("extractType")
    public String extractType = "";

    @SerializedName("extractFramesDir")
    public String extractFramesDir = "";

    @SerializedName("frames")
    public ArrayList<MomentFrameItem> frames = new ArrayList<>();

    public final List<MomentFrameItem> getAllFrameItems() {
        return this.frames;
    }

    public final String getExtractFramesDir() {
        return this.extractFramesDir;
    }

    public final String getExtractType() {
        return this.extractType;
    }

    public final Integer getFramesCount() {
        ArrayList<MomentFrameItem> arrayList = this.frames;
        if (arrayList != null) {
            return Integer.valueOf(arrayList.size());
        }
        return null;
    }

    public final void removeFileAndResetData() {
        FileUtils.LJIJ(this.extractFramesDir);
        FileUtils.LJIJI(this.extractFramesDir);
        ArrayList<MomentFrameItem> arrayList = this.frames;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public final List<String> getAllFramesPath() {
        ArrayList arrayList = new ArrayList();
        ArrayList<MomentFrameItem> arrayList2 = this.frames;
        if (arrayList2 != null) {
            Iterator<MomentFrameItem> it = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                MomentFrameItem next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                MomentFrameItem momentFrameItem = next;
                if (momentFrameItem.getPath() != null) {
                    arrayList.add(momentFrameItem.getPath());
                }
            }
        }
        return arrayList;
    }

    public final void setExtractFramesDir(String str) {
        this.extractFramesDir = str;
    }

    public final void setExtractType(String str) {
        this.extractType = str;
    }

    public final void addFrameAtLastSegment(MomentFrameItem frameItem) {
        Intrinsics.checkNotNullParameter(frameItem, "frameItem");
        ArrayList<MomentFrameItem> arrayList = this.frames;
        if (arrayList != null) {
            arrayList.add(frameItem);
        }
    }
}
