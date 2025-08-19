package com.ss.android.ugc.aweme.goldbooster_api.dummy;

import X.C0WJ2;
import X.C1147000fqR;
import X.C1147230fqo;
import X.C1147300fqv;
import X.InterfaceC1147080fqZ;
import android.app.Activity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ShortVideoTaskDummyServiceImpl implements IShortVideoTaskService {
    public static volatile ShortVideoTaskDummyServiceImpl LIZ;

    public static ShortVideoTaskDummyServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ShortVideoTaskDummyServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShortVideoTaskDummyServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public final void completeStartRecorderTask() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public final void openRedPacket(String str, String str2, String str3, InterfaceC1147080fqZ<C1147300fqv> interfaceC1147080fqZ) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public final void queryInspireAfterCreationPublishChallengeTask(Map<String, String> params, InterfaceC1147080fqZ<C1147000fqR> listener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public final void queryRetentionDialogData(String itemId, String str, int i, C0WJ2 dialogInfo, InterfaceC1147080fqZ<C1147230fqo> listener) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public final void recordClickShortVideo() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public final void showNewStylePublishSuccessDialogForChallengeTask(C1147000fqR taskData, int i, Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(taskData, "taskData");
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService
    public final boolean showRightTopVideoRedPacketEntrance() {
        return false;
    }

    public static IShortVideoTaskService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShortVideoTaskService.class, false);
        if (serviceFromMap != null) {
            return (IShortVideoTaskService) serviceFromMap;
        }
        return LIZIZ();
    }
}
