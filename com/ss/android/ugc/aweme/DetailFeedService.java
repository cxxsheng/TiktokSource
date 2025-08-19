package com.ss.android.ugc.aweme;

import X.C542300L8n;
import X.InterfaceC1296520jjb;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.model.PrivacySettingParam;
import com.ss.android.ugc.aweme.detail.model.QueryAwemeDetailParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* loaded from: classes50.dex */
public interface DetailFeedService {
    void enterShareEditPage(Context context, Aweme aweme, C542300L8n c542300L8n);

    void exitDislikeMode(Context context, boolean z);

    Class<? extends FragmentActivity> getDetailActivityClass();

    boolean getIsAutoNext(Fragment fragment, Aweme aweme);

    Boolean getIsRedBgInCollectView(Object obj);

    Object getPersonalBottomNavigation();

    Class<? extends Activity> getSingleTaskDetailActivity();

    String getTabNameInCollectView(Object obj);

    int getTopBarLayoutId();

    Class<? extends FragmentActivity> getUltraDetailActivityClass();

    void handleFilterAwemeInDetail(ViewGroup viewGroup, Aweme aweme);

    boolean isBtnCollectView(Object obj);

    boolean isCoinPendantDisabled(Activity activity);

    boolean isDetailActivity(Context context);

    boolean isDetailActivity(String str);

    boolean isLiveDetailActivity(Context context);

    boolean isNeedInterceptShakePushInDetail();

    boolean isTopSearchBarShown(Context context, String str);

    boolean isVideoAnalyzeShown(FeedParam feedParam, Aweme aweme);

    void launchActivityUseScaleAnimForLive(Activity activity, Bundle bundle, View view);

    void launchDetailActivity(Context context, Bundle bundle, InterfaceC1296520jjb interfaceC1296520jjb);

    void moveBottomProgressBarView(View view, float f);

    boolean preloadView(Activity activity, int i, int i2);

    Aweme queryAweme(String str, String str2);

    Aweme queryAweme(String str, String str2, int i, String str3);

    Aweme queryAweme(String str, String str2, int i, String str3, boolean z, String str4, String str5);

    Aweme queryAweme(String str, String str2, String str3);

    Aweme queryAweme(String str, String str2, boolean z);

    Aweme queryAwemeWithGroupId(String str, String str2, String str3);

    BatchDetailList queryBatchAweme(QueryAwemeDetailParam queryAwemeDetailParam);

    BatchDetailList queryBatchAweme(String str, String str2, String str3, String str4);

    BatchDetailList queryBatchAweme(String str, String str2, String str3, String str4, String str5);

    BatchDetailList queryBatchAweme(String str, String str2, String str3, String str4, boolean z);

    BatchDetailList queryBatchAwemeWithMetaParams(String str, String str2, String str3, String str4, String str5);

    BatchDetailList queryBatchAwemeWithPushIds(String str, String str2, String str3, String str4, String str5);

    void setGeneratedId(int i);

    void setReplayGeneratedId(int i);

    boolean shouldShowLabelInDetailPageAB();

    boolean showCreatorAcademyCollectDialog();

    void showPrivacySettingDialog(PrivacySettingParam privacySettingParam);

    void trackDetailPageLaunch(String str);
}
