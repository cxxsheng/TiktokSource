package com.ss.android.ugc.aweme.specact.feedtab;

import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ug.feedTab.IFeedTabUgService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class FeedTabUgServiceImpl implements IFeedTabUgService {
    public static volatile FeedTabUgServiceImpl LIZ;

    public static FeedTabUgServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (FeedTabUgServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedTabUgServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IFeedTabUgService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedTabUgService.class, false);
        if (serviceFromMap != null) {
            return (IFeedTabUgService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.ug.feedTab.IFeedTabUgService
    public final boolean LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment instanceof FeedTabCampaignFragment;
    }

    @Override // com.ss.android.ugc.aweme.ug.feedTab.IFeedTabUgService
    public final FeedTabCampaignFragment LIZJ(String schema, String containerType) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        return new FeedTabCampaignFragment(schema, "", containerType);
    }

    @Override // com.ss.android.ugc.aweme.ug.feedTab.IFeedTabUgService
    public final FeedTabCampaignFragment LIZIZ(String config, String tabId, String containerType) {
        Object objCreateFailure;
        Object obj = "";
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        try {
            objCreateFailure = new JSONObject(config).optString("activity_schema", "");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.fee46.fee162", "cpagfr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        String str = (String) obj;
        Intrinsics.checkNotNull(str);
        return new FeedTabCampaignFragment(str, tabId, containerType);
    }
}
