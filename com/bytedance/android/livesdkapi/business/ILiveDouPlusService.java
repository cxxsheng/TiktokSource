package com.bytedance.android.livesdkapi.business;

import X.C1484910odS;
import X.C1698606eD;
import X.InterfaceC1698806eF;
import X.InterfaceC1801606up;
import X.InterfaceC20721915w6;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public interface ILiveDouPlusService extends IService {
    void adLiveOpenSuccess(String str, long j);

    void douPlusMonitor(String str, int i, JSONObject jSONObject);

    void fetchDouLiveCouponToast(InterfaceC1698806eF<String> interfaceC1698806eF);

    JSONObject getClientDouPlusPopupSettings();

    void getDouLiveIndicatorStatus(String str, long j, boolean z, InterfaceC1698806eF<C1698606eD> interfaceC1698806eF);

    String getDouPlusLiveEntryPath();

    int getDouPlusLogoResId(boolean z, boolean z2);

    int getDouPlusPreviewLogoResId();

    InterfaceC1801606up getEcpService();

    C1484910odS getEnterRoomClickTrackUrlList(long j);

    String getLocalPromotionIdentity();

    boolean getRenQiBaoSwitch(String str);

    boolean hasLiveAdDialogShowing();

    boolean isLiveDouShopClickItemCheckEnabled();

    boolean isNeedDouPlusEntry();

    void logEvent(boolean z, String str, String str2, Map<String, String> map);

    void notifyAdxCoinTaskCompleted();

    void onLiveEnd();

    void onLivePagePause();

    Dialog onLocalPromotionClick(View view, String str, boolean z, InterfaceC20721915w6 interfaceC20721915w6);

    void sendThirdTrack(String str, C1484910odS c1484910odS, Long l, String str2);

    boolean shouldBlockEcpLiveEntry();

    boolean shouldShowLocalPromotion();

    void showDialogContent(Dialog dialog, boolean z);

    Dialog showDouPlusDialog(Context context, Map<String, String> map, String str, InterfaceC20721915w6 interfaceC20721915w6);

    void showDouPlusLiveEntry(String str, long j, String str2, InterfaceC1698806eF<DouPlusEntry> interfaceC1698806eF);

    Dialog showLocalAdsDialog(Context context, Map<String, String> map, String str, InterfaceC20721915w6 interfaceC20721915w6);

    void showLocalPromotion(View view);

    void showOrders(Context context, String str);

    Disposable showVSDouPlusDialog(Context context, Map<String, String> map, Map<String, String> map2, InterfaceC20721915w6 interfaceC20721915w6);

    void tryAddBackThirdAppBtn(View view, Bundle bundle);
}
