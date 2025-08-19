package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.LinkerUsers")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerUsers extends FlexModelBase<ILinkerUsers> implements ILinkerUsers {

    @SerializedName("count")
    public int count;

    @SerializedName("users_info")
    public List<User> usersInfo;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILinkerUsers
    public int getCount() {
        return this.count;
    }

    public List<User> getUsersInfo() {
        return this.usersInfo;
    }

    public LinkerUsers() {
        super(ILinkerUsers.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILinkerUsers
    public List<IBaseUser> getBaseUsersInfo() {
        return ModelXCastToKt.castToRealModelList(this.usersInfo);
    }
}
