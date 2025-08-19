package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* loaded from: classes.dex */
public final class FlashMobHashTagResponse extends BaseResponse {

    @SerializedName("bind_hashtag")
    public boolean a;

    @SerializedName("hashtag_text_list")
    public List<String> b = new ArrayList();

    public final void LJJLIIJ() {
        this.a = true;
    }

    public final boolean LJJLIIIJLJLI() {
        return this.a;
    }

    public final List<String> LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        ArrayList arrayList;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" hasBindHashTag:");
        sb.append(this.a);
        sb.append(" hashTagTextList: ");
        List<String> list = this.b;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str : list) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("");
                arrayList.add(StringBuilderCache.release(sb2));
            }
        } else {
            arrayList = null;
        }
        sb.append(arrayList);
        return sb.toString();
    }

    public final void LJJLJ(List<String> list) {
        this.b = list;
    }
}
