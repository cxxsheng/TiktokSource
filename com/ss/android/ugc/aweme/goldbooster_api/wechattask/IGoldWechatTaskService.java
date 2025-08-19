package com.ss.android.ugc.aweme.goldbooster_api.wechattask;

import X.C1GPW;
import X.C21630519eG;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;

/* loaded from: classes40.dex */
public interface IGoldWechatTaskService {
    void actualShowCoin(String str, int i);

    void commandParse(String str, String str2);

    void feedProgressAsyncChange(Aweme aweme, float f);

    int getExistRemainSecond();

    void logRemindForTest(String str);

    void newAidBind(String str);

    boolean noTaskBottomInfoAfterInit();

    void onWechatBottomClick(Context context, Aweme aweme, String str);

    boolean onWechatPanelIconClick(Context context, Aweme aweme, String str);

    void otherBusinessShareTaskStart(Aweme aweme);

    void setShareTaskInfo(C1GPW c1gpw);

    QLiveData<C21630519eG> taskLiveDate();
}
