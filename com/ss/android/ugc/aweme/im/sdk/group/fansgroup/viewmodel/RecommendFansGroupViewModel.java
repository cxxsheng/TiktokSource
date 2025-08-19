package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel;

import X.C1836580xmf;
import android.os.Message;
import androidx.lifecycle.LiveData;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFansGroupResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RecommendFansGroupViewModel extends BaseGroupViewModel implements WeakHandler.IHandler {
    public static final /* synthetic */ int s = 0;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(272));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 516));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(598));

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.BaseGroupViewModel
    public final void al1(String enterMethod, OtherPublicGroup fansGroup, int i) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(fansGroup, "fansGroup");
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        RecommendFansGroupResponse recommendFansGroupResponse;
        if (message != null && message.what == 2) {
            Object obj = message.obj;
            if ((obj == null || (obj instanceof RecommendFansGroupResponse)) && (recommendFansGroupResponse = (RecommendFansGroupResponse) obj) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("the recommendFansGroupResponse value is ");
                sb.append(recommendFansGroupResponse);
                IMLog.e("RecommendFansGroupViewModel", StringBuilderCache.release(sb));
                if (recommendFansGroupResponse.status_code == 0) {
                    if (recommendFansGroupResponse.getGroupList() != null && (!r0.isEmpty())) {
                        List<C1836580xmf> groupList = recommendFansGroupResponse.getGroupList();
                        Intrinsics.checkNotNull(groupList);
                        groupList.get(0).LJIJJ = true;
                        ((LiveData) this.r.getValue()).postValue(recommendFansGroupResponse.getGroupList());
                        return;
                    }
                    IMLog.e("RecommendFansGroupViewModel", "the rep has exception");
                }
            }
        }
    }
}
