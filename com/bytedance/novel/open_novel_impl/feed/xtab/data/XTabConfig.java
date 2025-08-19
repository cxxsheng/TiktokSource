package com.bytedance.novel.open_novel_impl.feed.xtab.data;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class XTabConfig {

    @SerializedName("xtab_list")
    public ArrayList<XTabItem> LIZ = new ArrayList<>();

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ = "小说";

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final ArrayList<XTabItem> LIZIZ() {
        ArrayList<XTabItem> arrayList = new ArrayList<>();
        ArrayList<XTabItem> arrayList2 = this.LIZ;
        if (arrayList2 != null) {
            Iterator<XTabItem> it = arrayList2.iterator();
            while (it.hasNext()) {
                XTabItem next = it.next();
                if (!Intrinsics.areEqual(next.LIZIZ(), TabID.COMIC.getValue())) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    public final XTabItem LIZ(int i) {
        LIZIZ();
        ArrayList<XTabItem> arrayListLIZIZ = LIZIZ();
        Intrinsics.checkNotNull(arrayListLIZIZ);
        if (i < arrayListLIZIZ.size() && i >= 0) {
            ArrayList<XTabItem> arrayListLIZIZ2 = LIZIZ();
            Intrinsics.checkNotNull(arrayListLIZIZ2);
            return arrayListLIZIZ2.get(i);
        }
        return null;
    }
}
