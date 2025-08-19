package com.ss.android.ugc.aweme.sticker.flash_mob;

import X.C2306101F8j;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class FlashMobRecListResponse extends BaseResponse {

    @SerializedName("recommend_list")
    public List<C2306101F8j> a = new ArrayList();

    @SerializedName("display")
    public int b;

    @SerializedName("hot_list")
    public Integer c;

    public final List<C2306101F8j> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final Integer LJJLIIJ() {
        return this.c;
    }

    public final boolean LJJLIIIJLJLI() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    public final boolean LJJLJ() {
        Integer num = this.c;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final void LJJLJLI() {
        List<C2306101F8j> list = this.a;
        if (list == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<C2306101F8j> it = list.iterator();
        while (it.hasNext()) {
            C2306101F8j next = it.next();
            String strLIZIZ = next.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() <= 20) {
                String strLIZIZ2 = next.LIZIZ();
                if (strLIZIZ2 == null) {
                    strLIZIZ2 = "";
                }
                if (!hashSet.add(strLIZIZ2)) {
                    it.remove();
                }
            } else {
                it.remove();
            }
        }
    }
}
