package com.ss.android.ugc.aweme.im.sdk.chat.model.plog;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PlogItemTipsContent extends PlogNoStreamContent {

    @SerializedName("keys")
    public List<KeyModel> keys;

    @SerializedName("text")
    public String text;

    public final List<KeyModel> getKeys() {
        return this.keys;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode;
        List<KeyModel> list = this.keys;
        int iHashCode2 = 0;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.text;
        if (str != null) {
            iHashCode2 = str.hashCode();
        }
        return i + iHashCode2;
    }

    public final void setKeys(List<KeyModel> list) {
        this.keys = list;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(PlogItemTipsContent.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemTipsContent");
        PlogItemTipsContent plogItemTipsContent = (PlogItemTipsContent) obj;
        if (!Intrinsics.areEqual(this.text, plogItemTipsContent.text)) {
            return false;
        }
        List<KeyModel> list = this.keys;
        if (list == null) {
            if (plogItemTipsContent.keys == null) {
                return true;
            }
        } else if (plogItemTipsContent.keys != null) {
            Intrinsics.checkNotNull(list);
            int size = list.size();
            List<KeyModel> list2 = plogItemTipsContent.keys;
            Intrinsics.checkNotNull(list2);
            if (size == list2.size()) {
                List<KeyModel> list3 = this.keys;
                Intrinsics.checkNotNull(list3);
                int i = 0;
                for (Object obj2 : list3) {
                    int i2 = i + 1;
                    List<KeyModel> list4 = plogItemTipsContent.keys;
                    Intrinsics.checkNotNull(list4);
                    if (list4.get(i) != obj2) {
                        return false;
                    }
                    i = i2;
                }
                return true;
            }
        }
        return false;
    }
}
