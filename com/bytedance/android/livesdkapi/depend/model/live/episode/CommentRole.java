package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class CommentRole implements Serializable {
    public static final long serialVersionUID = -6815496811374478842L;

    @SerializedName("avatar")
    public IImageModel mRoleCharactor;

    @SerializedName("role_id")
    public long mRoleId;

    @SerializedName("name")
    public String mRoleName;
}
