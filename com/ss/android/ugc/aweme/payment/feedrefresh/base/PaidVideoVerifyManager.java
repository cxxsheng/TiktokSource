package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.payment.experiment.VerifiedPaidVideoDurationSettings;
import com.ss.android.ugc.aweme.payment.experiment.VerifiedPaidVideoPosSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ContentChargeStruct;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes45.dex */
public final class PaidVideoVerifyManager {
    public static boolean LIZ;
    public static final PaidVideoVerifyManager INSTANCE = new PaidVideoVerifyManager();
    public static final HashMap<String, Integer> LIZIZ = new HashMap<>();
    public static final HashSet<String> LIZJ = new HashSet<>();
    public static String LIZLLL = "";

    public static void LIZ() {
        if (!AccountProxyService.get().userService().isLogin()) {
            LIZJ.clear();
            LIZIZ.clear();
            LIZLLL = "";
            return;
        }
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        if (curUserId != null && !TextUtils.equals(curUserId, LIZLLL)) {
            LIZJ.clear();
            LIZIZ.clear();
            LIZLLL = curUserId;
        }
    }

    public final void onPlayProgressChanged(Aweme aweme, long j) {
        String aid;
        int iIntValue;
        String aid2;
        HashMap<String, Integer> map = LIZIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Integer num = map.get(aid);
        if (num != null && (iIntValue = num.intValue()) >= 0 && !LIZ && j > iIntValue && aweme != null && (aid2 = aweme.getAid()) != null) {
            LIZ();
            if (!LIZJ.contains(aid2)) {
                LIZ = true;
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PaidVideoVerifyManager$verifyPaidVideoToServer$1(aweme, aid2, null), 3, null);
            }
        }
    }

    public final boolean checkVerifyPaidVideo(Aweme aweme, Function1<? super Aweme, Boolean> inPaidCase) {
        String aid;
        Video video;
        String uid;
        int iIntValue;
        Intrinsics.checkNotNullParameter(inPaidCase, "inPaidCase");
        int iIntValue2 = 0;
        if (aweme == null || (aid = aweme.getAid()) == null || (video = aweme.getVideo()) == null) {
            return false;
        }
        HashMap<String, Integer> map = LIZIZ;
        if (map.containsKey(aid)) {
            return true;
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.get().userService();
        User author = aweme.getAuthor();
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        if (iAccountUserServiceUserService.isMe(uid) || aweme.isCopyRightLongVideo()) {
            return false;
        }
        ContentChargeStruct contentChargeStruct = aweme.chargeInfo;
        if ((contentChargeStruct != null && contentChargeStruct.isSubscribeContent) || !inPaidCase.invoke(aweme).booleanValue()) {
            return false;
        }
        LIZ();
        if (LIZJ.contains(aid) || (iIntValue = ((Number) VerifiedPaidVideoDurationSettings.LIZ.getValue()).intValue()) < 0) {
            return false;
        }
        if (video.getDuration() > iIntValue * 60 * 1000) {
            iIntValue2 = ((Number) VerifiedPaidVideoPosSettings.LIZ.getValue()).intValue() * 1000;
        }
        map.put(aid, Integer.valueOf(iIntValue2));
        return true;
    }
}
