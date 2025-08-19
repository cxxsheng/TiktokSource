package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IOfficialChannelInfo extends FlexModel<IOfficialChannelInfo> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getBackupRoomId();

    String getChannelIntroduction();

    String getChannelName();

    IBaseUser getChannelUser();

    Map<Long, Long> getDelayEnterTime();

    long getEndTimeStamp();

    long getForbiddenBeforeEnd();

    List<Long> getHostAwemeUids();

    List<String> getHostOpenIds();

    IBaseUser getLivingUser();

    long getMaxEnterTime();

    long getMaxNextTime();

    boolean isCanAcceptGift();

    boolean isHasHostPermission();
}
