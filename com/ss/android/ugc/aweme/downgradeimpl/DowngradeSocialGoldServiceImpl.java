package com.ss.android.ugc.aweme.downgradeimpl;

import X.C1355760lH9;
import X.C1GPR;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DowngradeSocialGoldServiceImpl implements ISocialGoldService {
    public static volatile DowngradeSocialGoldServiceImpl LIZ;

    public static DowngradeSocialGoldServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (DowngradeSocialGoldServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DowngradeSocialGoldServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void actualShowCoin(String aid, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void aidBind(String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void awemeTaskBundleMark(Bundle sharePackageExtras, Bundle extras) {
        Intrinsics.checkNotNullParameter(sharePackageExtras, "sharePackageExtras");
        Intrinsics.checkNotNullParameter(extras, "extras");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void awemeTaskBundleMark(Aweme aweme, Bundle extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean bigTextSizeOpen() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void cancelGuideAnim(View view, View view2) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final float feedScale() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean frequencyShowPopover() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final int getAnchorAwardCount() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final View getRemindView(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final String getTaskKey() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean hasTaskInfo() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean intervalNumFilter(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean isFeedShareDecoupleOptEnable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean isShowedInBottom(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean isTaskDoing(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void logRemindForTest(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean noTaskBottomInfoAfterInit() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void onGoldBottomClick(Context context, Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void onQuickShareClick(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean pageEnable(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void sendMessageBundleMark(Bundle sharePackageExtras, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(sharePackageExtras, "sharePackageExtras");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void setShareTaskInfo(C1GPR c1gpr) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean showDyliteSocialGold(Bundle bundle) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void startGuideAnim(View view, View view2, Function0<Unit> function0) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void tryAwardShare(Bundle sharePackageExtras, String str, Aweme aweme, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(sharePackageExtras, "sharePackageExtras");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void tryShowEntrance(Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean tryShowFirstGuidePopover(Activity activity, String aid, String popoverText, Long l) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(popoverText, "popoverText");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final QLiveData<C1355760lH9> taskLiveDate() {
        return new QLiveData<>();
    }
}
