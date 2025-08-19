package com.ss.android.ugc.aweme.im.sdk.chat.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AIGroupPhotoConfig extends BaseResponse {

    @SerializedName("version")
    public int a;

    @SerializedName("time_interval")
    public long b = 1800000;

    @SerializedName("private")
    public AIGroupPhotoModel c = new AIGroupPhotoModel();

    @SerializedName("group")
    public AIGroupPhotoModel d = new AIGroupPhotoModel();

    @SerializedName("style_info")
    public Map<String, AIGroupItem> e = MapsKt__MapsKt.emptyMap();

    @SerializedName("publish_info")
    public List<AIPublishModel> f = CollectionsKt__CollectionsKt.emptyList();

    public final AIGroupPhotoModel LJJLIIIJLJLI() {
        return this.d;
    }

    public final AIGroupPhotoModel LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final List<AIPublishModel> LJJLIIJ() {
        return this.f;
    }

    public final long LJJLJ() {
        return this.b;
    }

    public final int getVersion() {
        return this.a;
    }

    public final boolean LJJLL() {
        if ((!this.e.isEmpty()) && (!this.d.getTypeList().isEmpty()) && (!this.c.getTypeList().isEmpty())) {
            return true;
        }
        return false;
    }

    public final void LJJLJLI() {
        AIGroupItem aIGroupItem;
        AIGroupItem aIGroupItem2;
        if (this.d.getTemplateList().isEmpty()) {
            ArrayList<AIGroupItem> arrayList = new ArrayList<>();
            Iterator<String> it = this.d.getTypeList().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (this.e.containsKey(next) && (aIGroupItem2 = this.e.get(next)) != null) {
                    arrayList.add(aIGroupItem2);
                }
            }
            this.d.setTemplateList(arrayList);
        }
        if (this.c.getTemplateList().isEmpty()) {
            ArrayList<AIGroupItem> arrayList2 = new ArrayList<>();
            Iterator<String> it2 = this.c.getTypeList().iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                if (this.e.containsKey(next2) && (aIGroupItem = this.e.get(next2)) != null) {
                    arrayList2.add(aIGroupItem);
                }
            }
            this.c.setTemplateList(arrayList2);
        }
    }

    public final void LJJZ(AIGroupPhotoModel aIGroupPhotoModel) {
        Intrinsics.checkNotNullParameter(aIGroupPhotoModel, "<set-?>");
        this.d = aIGroupPhotoModel;
    }

    public final void LJJZZI(AIGroupPhotoModel aIGroupPhotoModel) {
        Intrinsics.checkNotNullParameter(aIGroupPhotoModel, "<set-?>");
        this.c = aIGroupPhotoModel;
    }
}
