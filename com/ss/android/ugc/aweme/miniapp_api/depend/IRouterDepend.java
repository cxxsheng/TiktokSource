package com.ss.android.ugc.aweme.miniapp_api.depend;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.serviceapi.hostimpl.im.BdpDouYinOpenAuthRequest;
import com.bytedance.bdp.serviceapi.hostimpl.im.ShowDouYinOpenAuthListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.IncentiveCardResultListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.OpenPlatformMethodListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public interface IRouterDepend {
    void callOpenPlatformMethod(FragmentActivity fragmentActivity, String str, String str2, OpenPlatformMethodListener openPlatformMethodListener);

    void fetchAnchorList();

    Activity getCurForeGroundActivity();

    boolean handleAppbrandDisablePage(Context context, String str);

    void openAdWebUrl(Context context, String str, String str2);

    void openAdWebUrl(Context context, String str, String str2, String str3, long j, String str4, String str5, String str6, int i, int i2);

    void openAwemeDetailActivity(Activity activity, Intent intent);

    void openFancyQrCodeDialog(Activity activity, GlobalMicroAppParams.MicroShareInfo microShareInfo, OnMicroShareEventListener onMicroShareEventListener);

    void openImShareActivity(Activity activity, Intent intent, GlobalMicroAppParams.MicroShareInfo microShareInfo, String str, OnMicroShareEventListener onMicroShareEventListener);

    boolean openProfile(Context context, String str, String str2, String str3, String str4, boolean z);

    void openQrShareActivity(Activity activity, Intent intent, GlobalMicroAppParams.MicroShareInfo microShareInfo, OnMicroShareEventListener onMicroShareEventListener);

    boolean openSSLocalUrl(Context context, String str, String str2);

    void openShareCommandDialog(Activity activity, GlobalMicroAppParams.MicroShareInfo microShareInfo, OnMicroShareEventListener onMicroShareEventListener);

    void openShareDialog(Activity activity, OnMicroShareEventListener onMicroShareEventListener, ArrayList<String> arrayList);

    void openShareDialog(Activity activity, String[] strArr, OnMicroShareEventListener onMicroShareEventListener);

    void openShareGameActivity(Activity activity, GlobalMicroAppParams.MicroShareInfo microShareInfo);

    boolean openThirdAppSuccess();

    void screenShotQrShare(Activity activity, Object obj, OnMicroShareEventListener onMicroShareEventListener);

    void showCommandDialog(Activity activity, String str, String str2, String str3, String str4, OnMicroShareEventListener onMicroShareEventListener);

    void showDouYinOpenAuthHalf(FragmentActivity fragmentActivity, BdpDouYinOpenAuthRequest bdpDouYinOpenAuthRequest, ShowDouYinOpenAuthListener showDouYinOpenAuthListener);

    void showIncentiveCard(FragmentActivity fragmentActivity, int i, IncentiveCardResultListener incentiveCardResultListener);

    boolean startImagePreviewActivity(Activity activity, String str, List<String> list, int i);

    void startQRCodePermissionActivity(Activity activity, boolean z);

    void updateChatMergeImInfo(GlobalMicroAppParams.MicroShareInfo microShareInfo);

    void updateMicroRecord();
}
