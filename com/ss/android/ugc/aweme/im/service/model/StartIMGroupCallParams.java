package com.ss.android.ugc.aweme.im.service.model;

import com.bd.im.model.xr.StartCallPointer;
import com.bd.im.model.xr.XrMobParams;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StartIMGroupCallParams extends StartIMCallBaseParams {
    public final long conversationId;
    public final StartIMSingleCallParams.ApplyEffectParams effectParams;
    public final List<Pair<Long, String>> imUidList;

    public final long getConversationId() {
        return this.conversationId;
    }

    public final StartIMSingleCallParams.ApplyEffectParams getEffectParams() {
        return this.effectParams;
    }

    public final List<Pair<Long, String>> getImUidList() {
        return this.imUidList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartIMGroupCallParams(long j, List<Pair<Long, String>> imUidList, boolean z, String enterFrom, String clickFrom, int i, Integer num, String str, boolean z2, HashMap<String, Object> map, String str2, StartIMSingleCallParams.ApplyEffectParams applyEffectParams, XrMobParams xrMobParams) {
        super(enterFrom, clickFrom, z, i, num, str, z2, map, str2, xrMobParams);
        Intrinsics.checkNotNullParameter(imUidList, "imUidList");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        this.conversationId = j;
        this.imUidList = imUidList;
        this.effectParams = applyEffectParams;
        StartCallPointer startCallPointer = getStartCallPointer();
        if (startCallPointer != null) {
            startCallPointer.setCallType(1);
        }
    }
}
