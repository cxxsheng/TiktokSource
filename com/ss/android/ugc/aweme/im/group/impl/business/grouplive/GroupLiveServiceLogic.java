package com.ss.android.ugc.aweme.im.group.impl.business.grouplive;

import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1728110uxi;
import com.ss.android.ugc.aweme.im.service.model.FloatingBarItemEvent;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes54.dex */
public final class GroupLiveServiceLogic extends RipsServiceLogic {
    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupLiveServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Subscribe
    public final void onGroupLiveItemShow(FloatingBarItemEvent event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getBarModel().getBarType() == 5 && event.getOpt() == 4) {
            GeneralFloatingBar barModel = event.getBarModel();
            String str2 = C1848800y6N.LIZ;
            Map<String, String> extra = barModel.getExtra();
            String str3 = null;
            if (extra != null) {
                str = extra.get("live_type");
            } else {
                str = null;
            }
            Map<String, String> extra2 = barModel.getExtra();
            if (extra2 != null) {
                str3 = extra2.get("function_type2");
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("live_type", str);
            c1849320y7D.LJJIFFI("function_type2", str3);
            c1849320y7D.LJJIFFI("chat_type", "group");
            c1849320y7D.LJJIFFI("enter_from_merge", "chat");
            c1849320y7D.LJJIFFI("enter_method", "group_live_top_banner");
            C1866710yZG.LJFF("livesdk_live_show", c1849320y7D.builder());
        }
    }
}
