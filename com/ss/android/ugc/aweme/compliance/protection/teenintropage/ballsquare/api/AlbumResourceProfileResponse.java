package com.ss.android.ugc.aweme.compliance.protection.teenintropage.ballsquare.api;

import X.C1315710kEY;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes2.dex */
public final class AlbumResourceProfileResponse extends BaseResponse {

    @SerializedName("cover")
    public final UrlStruct a;

    @SerializedName("brief")
    public final String b;

    @SerializedName("albums")
    public final List<C1315710kEY> c;

    @SerializedName("cursor")
    public final long d;

    @SerializedName("has_more")
    public final boolean e;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String f;

    @SerializedName("next_page_token")
    public final String g;
}
