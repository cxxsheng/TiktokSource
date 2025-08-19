package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20389114jW;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ParticipantIndexInfo;
import com.bytedance.im.core.model.read.NeedUpdateReadStateItem;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationMemberReadDaoDelegate extends BaseDaoDelegate implements InterfaceC20389114jW {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationMemberReadDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20389114jW
    public final HashMap<String, HashMap<Long, ParticipantIndexInfo>> loadConList(List<String> conIds) {
        Intrinsics.checkNotNullParameter(conIds, "conIds");
        HashMap<String, HashMap<Long, ParticipantIndexInfo>> mapLoadConList = o3().loadConList(conIds);
        Intrinsics.checkNotNullExpressionValue(mapLoadConList, "loadConList(...)");
        return mapLoadConList;
    }

    @Override // X.InterfaceC20389114jW
    public final void insertOrUpdateMemberReadIndex(String cid, Map<Long, ? extends ParticipantIndexInfo> map) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        o3().insertOrUpdateMemberReadIndex(cid, map);
    }

    @Override // X.InterfaceC20389114jW
    public final Map<Long, ParticipantIndexInfo> loadIndexInfoToMap(String str, Map<Long, ParticipantIndexInfo> map) {
        Map<Long, ParticipantIndexInfo> mapLoadIndexInfoToMap = o3().loadIndexInfoToMap(str, map);
        if (mapLoadIndexInfoToMap == null) {
            return new LinkedHashMap();
        }
        return mapLoadIndexInfoToMap;
    }

    @Override // X.InterfaceC20389114jW
    public final void removeMember(String key, List<Long> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        o3().removeMember(key, value);
    }

    @Override // X.InterfaceC20389114jW
    public final boolean insertOrUpdateMemberRead(String str, Map<Long, ? extends ParticipantIndexInfo> map, NeedUpdateReadStateItem needUpdateReadStateItem) {
        return o3().insertOrUpdateMemberRead(str, map, needUpdateReadStateItem);
    }
}
