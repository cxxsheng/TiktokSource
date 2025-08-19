package com.tt.miniapp.ad.service;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface AdEventService extends IBdpService {
    void drawAdShowEndFail(BdpAppContext bdpAppContext, String str, int i, String str2, int i2, String str3, int i3, int i4);

    void drawAdShowStart(BdpAppContext bdpAppContext, String str, int i);

    void flowAdInsert(FlowAdInsertData flowAdInsertData);

    void flowAdRequest(BdpAppContext bdpAppContext, String str, boolean z, String str2);

    void flowAdRequestResult(BdpAppContext bdpAppContext, String str, boolean z, int i, String str2, long j, String str3);

    void invalidAdUnitid(BdpAppContext bdpAppContext, String str, String str2, int i, String str3);
}
