package com.ss.android.ugc.aweme.discover.mixfeed.mob;

import X.C620150ODy;
import X.C937470aOU;
import X.C937490aOW;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.live.vs.RoomData;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.JvmStatic;

/* loaded from: classes15.dex */
public final class SearchVsHelper {
    @JvmStatic
    public static final boolean LIZIZ(User user) {
        if (user != null) {
            if (!user.getRoomDataResolved()) {
                try {
                    user.setRoomDataStruct((RoomData) GsonUtil.fromJson(user.roomData, RoomData.class));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.mob.sea307", "shosvsliv", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            RoomData roomDataStruct = user.getRoomDataStruct();
            if (roomDataStruct != null) {
                if (roomDataStruct.getLiveTypeVsLive() || roomDataStruct.getLiveTypeVsPremiere()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void LIZ(FragmentActivity fragmentActivity, Long l, Integer num, String str) {
        if (fragmentActivity != null && l != null) {
            l.longValue();
            LiveOuterService.LLLLLLIL().LJJLIL();
            C937470aOU c937470aOU = C620150ODy.LIZ;
            C937490aOW c937490aOW = new C937490aOW(fragmentActivity, l.longValue());
            c937490aOW.LIZJ = num;
            Bundle bundle = new Bundle();
            bundle.putString("enter_from_merge", str);
            bundle.putString("enter_method", "video_head");
            c937490aOW.LJI = bundle;
            Bundle bundle2 = new Bundle();
            bundle2.putString("search_params", null);
            c937470aOU.LJI(c937490aOW, bundle2);
        }
    }
}
