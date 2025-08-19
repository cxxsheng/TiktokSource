package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.aweme;

import X.AbstractC1845090y0O;
import X.C1724620us5;
import X.C1847130y3g;
import X.C579520MhP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareVideoTaskSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile ShareVideoTaskSlice LIZIZ;

    public static ShareVideoTaskSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (ShareVideoTaskSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ShareVideoTaskSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        ShareVideoTaskManager shareVideoTaskManagerLJLJJI = IMInternalProxy.get().getShareService().LJLJJI();
        if (shareVideoTaskManagerLJLJJI != null && shareVideoTaskManagerLJLJJI.LJ(shareContext.LIZJ)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        ShareVideoTaskManager shareVideoTaskManagerLJLJJI = IMInternalProxy.get().getShareService().LJLJJI();
        if (shareVideoTaskManagerLJLJJI == null) {
            return;
        }
        shareContext.LIZJ.getExtras().putString("is_with_create_group", "0");
        shareContext.LIZJ.getExtras().putString("im_spring_share_video_task", ProfileManager.VERSION);
        C1724620us5 c1724620us5 = shareContext.LIZ;
        if (c1724620us5.LJJII == null) {
            c1724620us5.LJJII = new LinkedHashMap();
        }
        Map<String, String> map = shareContext.LIZ.LJJII;
        if (map != null) {
            shareVideoTaskManagerLJLJJI.LIZIZ(shareContext.LIZJ, map);
            map.put("pitaya24_task_progress", "0");
        }
    }
}
