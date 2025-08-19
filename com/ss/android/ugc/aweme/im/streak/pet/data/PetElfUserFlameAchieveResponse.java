package com.ss.android.ugc.aweme.im.streak.pet.data;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public final class PetElfUserFlameAchieveResponse extends BaseResponse {

    @SerializedName("filter_key")
    public final List<String> a;

    @SerializedName("filter_keys")
    public final Map<String, List<String>> b;

    @SerializedName("pet_elf_achieve")
    public final Map<String, Object> c;

    @SerializedName("pet_elf_info")
    public final Map<String, JsonObject> d;

    @SerializedName("achieve_info")
    public final Map<String, Object> e;

    @SerializedName("pet_elf_continue_parenting")
    public final JsonObject f;
}
