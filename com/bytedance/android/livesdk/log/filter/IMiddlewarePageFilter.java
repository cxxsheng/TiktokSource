package com.bytedance.android.livesdk.log.filter;

import X.C274780Aj3;
import java.util.Map;

/* loaded from: classes52.dex */
public interface IMiddlewarePageFilter extends ILiveLogFilter<C274780Aj3> {
    String LIZJ();

    void clearFirstRoomMap(boolean z);

    String getAnchorIdentity();

    String getApplySource();

    int getApplyType();

    String getAutoLinkMic();

    String getAutoLinkMicFromSecUid();

    String getAutoLinkMicFromType();

    String getAutoLinkMicFromUid();

    String getAutoLinkMicReplyAction();

    String getChatAutoJoin();

    String getCommonParams(String str);

    String getDistributeSource();

    boolean getFromContinueLinkMic();

    String getLinkMicFloatHint();

    String getMatchAutoJoin();

    String getMatchType();

    String getPreviousPage();

    String getRelevantLiveEnterRoomExtraParams();

    String getRoomTag();

    String getShootWay();

    boolean isNeedOpenInvite();

    void putCommonParams(String str, String str2);

    void putMapIntoCommonParams(Map<String, String> map);

    void putMapIntoFirstRoomMap(Map<String, String> map, boolean z);

    void setApplySource(String str);

    void setApplyType(int i);

    void setAutoLinkMic(String str);

    void setAutoLinkMicFromSecUid(String str);

    void setAutoLinkMicReplyAction(String str);

    void setChatAutoJoin(String str);

    void setLinkMicFloatHint(String str);

    void setPreviousPage(String str);

    void setRelevantLiveEnterRoomExtraParams(String str);
}
