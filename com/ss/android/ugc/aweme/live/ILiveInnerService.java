package com.ss.android.ugc.aweme.live;

import X.C14NK;
import X.C18BC;
import X.InterfaceC20531815Fp;
import X.InterfaceC2329571G0q;
import X.InterfaceC278830Apa;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;

@ServiceLookup("com.ss.android.ugc.aweme.live.LiveInnerService")
/* loaded from: classes46.dex */
public interface ILiveInnerService extends IService {
    boolean addPrivacyAgreeListener(C14NK c14nk);

    Intent getBillingProxyActivityIntent(Context context);

    IHostCommerceServiceLive getCommerceService();

    IHostFeed getFeedUrlService();

    Class getHostActivity(int i);

    String getLiveDomain();

    Class getLivePlayActivity();

    C18BC getLivePlayService();

    InterfaceC20531815Fp getLiveSearchHelper();

    InterfaceC278830Apa getMinimizeService();

    InterfaceC2329571G0q getPluginService();

    Resources getResources();

    void killChildProcess(Context context);

    void openDynamicActivity(Context context, long j, Bundle bundle);

    boolean openLiveRecord();

    boolean openLiveRecordBySchema(String str, Context context);

    void postReportLiveFeedEvent(String str);

    void removePrivacyAgreeListener(C14NK c14nk);

    void setStartLivePageSize2Camera(int i);
}
