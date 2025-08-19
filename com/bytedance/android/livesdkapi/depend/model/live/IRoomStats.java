package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IRoomStats extends FlexModel<IRoomStats> {

    @JsonAdapter(FlexModelJsonAdapter.class)
    public interface IUserComposition extends FlexModel<IUserComposition> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        double getCity();

        double getFollow();

        double getOther();

        double getVideo();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getCommentCount();

    String getDouPlusPromotion();

    int getEnterCount();

    int getFollowCount();

    int getGiftUVCount();

    long getId();

    String getIdStr();

    long getMoney();

    long getTicket();

    String getTopRightStr();

    String getTopRightStrComplete();

    int getTotalUser();

    String getTotalUserDesp();

    String getTotalUserStr();

    IUserComposition getUserComposition();

    String getUserCountStr();

    void setTicket(long j);

    void setTotalUser(int i);

    void setTotalUserStr(String str);

    void setUserCountStr(String str);
}
