package com.ss.android.ugc.aweme.recuserdialog;

import X.InterfaceC1082820eAv;
import android.content.Context;
import android.widget.ImageView;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RecommendUserActiveHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("recommend_dialog_active", msg);
    }

    public static UserActiveFetchScene LIZJ(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        for (UserActiveFetchScene userActiveFetchScene : UserActiveFetchScene.values()) {
            if (Intrinsics.areEqual(userActiveFetchScene.getValue(), sceneName)) {
                return userActiveFetchScene;
            }
        }
        return null;
    }

    public static InterfaceC1082820eAv LIZIZ(ImageView imageView, String sceneName) {
        UserActiveFetchScene userActiveFetchSceneLIZJ;
        IImUserActiveService userActiveStatusService;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        if (imageView == null || (userActiveFetchSceneLIZJ = LIZJ(sceneName)) == null) {
            return null;
        }
        if (ThreadUtils.isMainThread()) {
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin == null || (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) == null) {
                return null;
            }
            return userActiveStatusService.LJ(imageView, userActiveFetchSceneLIZJ, imageView.getContext());
        }
        LIZLLL("getActiveHolder failed, must at ui thread");
        return null;
    }

    public static void LIZ(Context context, String sceneName, String subScene, List userList) {
        String strJoinToString$default;
        IImUserActiveService userActiveStatusService;
        IUserActiveViewModel iUserActiveViewModelLIZJ;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(subScene, "subScene");
        Intrinsics.checkNotNullParameter(userList, "userList");
        if (context == null) {
            return;
        }
        UserActiveFetchScene userActiveFetchSceneLIZJ = LIZJ(sceneName);
        if (userList.size() <= 3) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(userList, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(548), 31, null);
        } else {
            strJoinToString$default = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchActiveStatus, activeSceneName=");
        sb.append(sceneName);
        sb.append(", subScene=");
        sb.append(subScene);
        sb.append(",count=");
        sb.append(userList.size());
        sb.append(",names=[");
        sb.append(strJoinToString$default);
        sb.append(']');
        LIZLLL(StringBuilderCache.release(sb));
        if (userActiveFetchSceneLIZJ != null) {
            UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.RECOMMEND_USER_DIALOG;
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null && (iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(context, userActiveFetchScene)) != null) {
                iUserActiveViewModelLIZJ.l80(userList, userActiveFetchSceneLIZJ, 0);
            }
        }
    }
}
