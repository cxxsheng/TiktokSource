package com.ss.android.ugc.aweme.goldbooster_api.socialgold;

import X.C1355760lH9;
import X.C1GPR;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public interface ISocialGoldService {
    void actualShowCoin(String str, int i);

    void aidBind(String str);

    void awemeTaskBundleMark(Bundle bundle, Bundle bundle2);

    void awemeTaskBundleMark(Aweme aweme, Bundle bundle);

    boolean bigTextSizeOpen();

    void cancelGuideAnim(View view, View view2);

    float feedScale();

    boolean frequencyShowPopover();

    int getAnchorAwardCount();

    View getRemindView(Context context, int i);

    String getTaskKey();

    boolean hasTaskInfo();

    boolean intervalNumFilter(String str);

    boolean isFeedShareDecoupleOptEnable();

    boolean isShowedInBottom(String str);

    boolean isTaskDoing(String str);

    void logRemindForTest(String str);

    boolean noTaskBottomInfoAfterInit();

    void onGoldBottomClick(Context context, Aweme aweme, String str);

    void onQuickShareClick(Aweme aweme);

    boolean pageEnable(String str);

    void sendMessageBundleMark(Bundle bundle, Map<String, String> map);

    void setShareTaskInfo(C1GPR c1gpr);

    boolean showDyliteSocialGold(Bundle bundle);

    void startGuideAnim(View view, View view2, Function0<Unit> function0);

    QLiveData<C1355760lH9> taskLiveDate();

    void tryAwardShare(Bundle bundle, String str, Aweme aweme, String str2, String str3, String str4);

    void tryShowEntrance(Aweme aweme, String str);

    boolean tryShowFirstGuidePopover(Activity activity, String str, String str2, Long l);
}
