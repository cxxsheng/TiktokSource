package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import X.C503960Jip;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* loaded from: classes5.dex */
public final class ImEffectPanelResponse extends BaseResponse {

    @SerializedName("effect_list")
    public final List<C503960Jip> a;

    @SerializedName("panel_title")
    public final String b;

    @SerializedName("background_pic")
    public final UrlModel c;

    public final List<C503960Jip> LJJLIIIJLJLI() {
        return this.a;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final UrlModel LJJLIIJ() {
        return this.c;
    }

    public ImEffectPanelResponse() {
        this(null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(", effect list size = ");
        List<C503960Jip> list = this.a;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", panelTitle = ");
        sb.append(this.b);
        return StringBuilderCache.release(sb);
    }

    public ImEffectPanelResponse(List<C503960Jip> list, String str, UrlModel urlModel) {
        this.a = list;
        this.b = str;
        this.c = urlModel;
    }
}
