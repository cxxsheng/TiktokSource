package com.ss.android.ugc.aweme.downgradeimpl;

import X.C1GPW;
import X.C21630519eG;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DowngradeGoldWechatTaskServiceImpl implements IGoldWechatTaskService {
    public static volatile DowngradeGoldWechatTaskServiceImpl LIZ;

    public static DowngradeGoldWechatTaskServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (DowngradeGoldWechatTaskServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DowngradeGoldWechatTaskServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void actualShowCoin(String aid, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void commandParse(String str, String str2) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void feedProgressAsyncChange(Aweme aweme, float f) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final int getExistRemainSecond() {
        return 5;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void logRemindForTest(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void newAidBind(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final boolean noTaskBottomInfoAfterInit() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void onWechatBottomClick(Context context, Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final boolean onWechatPanelIconClick(Context context, Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void otherBusinessShareTaskStart(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void setShareTaskInfo(C1GPW c1gpw) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final QLiveData<C21630519eG> taskLiveDate() {
        return new QLiveData<>();
    }
}
