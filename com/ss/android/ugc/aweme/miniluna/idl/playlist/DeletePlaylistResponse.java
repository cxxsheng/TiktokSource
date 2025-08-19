package com.ss.android.ugc.aweme.miniluna.idl.playlist;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class DeletePlaylistResponse extends BaseResponse {

    @SerializedName("deleted_playlists")
    public ArrayList<String> a = new ArrayList<>();
}
