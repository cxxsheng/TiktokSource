package com.ss.android.ugc.aweme.lancet;

import X.C215293197g;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ab.ScrollBgTaskOptAB;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.feed.service.IHotsoonFeedMobService;
import com.ss.android.ugc.aweme.pad_impl.mob.service.PadMobServiceImpl;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import me.ele.lancet.base.Origin;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class MobClickLancet {
    public static void onEventV3(String str, JSONObject jSONObject) {
        if (ScrollBgTaskOptAB.LIZ() && "pitaya2_task".equals(str)) {
            return;
        }
        if (AppContextManager.INSTANCE.isHotsoon()) {
            ((IHotsoonFeedMobService) ServiceManager.get().getService(IHotsoonFeedMobService.class)).LIZIZ();
        }
        PadMobServiceImpl.LJIIIIZZ().LIZIZ(str, jSONObject);
        Origin.callVoid();
        C215293197g.LIZIZ.LJJIIJ().u0(str, jSONObject);
        CommonFeedServiceImpl.LJJJ().LJ().onEventV3ForFeedMobLancet(str, jSONObject);
    }
}
