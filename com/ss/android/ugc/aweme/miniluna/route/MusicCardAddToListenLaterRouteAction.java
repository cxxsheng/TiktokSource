package com.ss.android.ugc.aweme.miniluna.route;

import X.C1220130hkO;
import X.C14KG;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.dsp.luna.AddSongToListenLaterUtils;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS454S0000000_40;

/* loaded from: classes36.dex */
public final class MusicCardAddToListenLaterRouteAction implements IRouteAction {
    private final Integer toIntValue(String str) {
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.rou.mus82", "tint3va", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        String string;
        int iIntValue;
        Integer intValue;
        if (bundle != null && (string = bundle.getString("track_id")) != null && string.length() > 0) {
            Activity activityLIZ = C1220130hkO.LIZ(context);
            if (activityLIZ == null) {
                return Boolean.TRUE;
            }
            String string2 = bundle.getString("enter_from");
            String str2 = "";
            if (string2 == null) {
                string2 = "";
            }
            String string3 = bundle.getString("group_id");
            if (string3 == null) {
                string3 = "";
            }
            String string4 = bundle.getString("author_id");
            if (string4 != null) {
                str2 = string4;
            }
            String string5 = bundle.getString("aweme_type");
            if (string5 != null && (intValue = toIntValue(string5)) != null) {
                iIntValue = intValue.intValue();
            } else {
                iIntValue = 155;
            }
            C14KG c14kg = new C14KG(string2, string, string3, str2, iIntValue);
            AddSongToListenLaterUtils addSongToListenLaterUtils = AddSongToListenLaterUtils.LIZ;
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(string);
            AFLambdaS454S0000000_40 aFLambdaS454S0000000_40 = AFLambdaS454S0000000_40.get$arr$(8);
            addSongToListenLaterUtils.getClass();
            AddSongToListenLaterUtils.LIZ(activityLIZ, listListOf, c14kg, aFLambdaS454S0000000_40);
            return Boolean.TRUE;
        }
        return Boolean.TRUE;
    }
}
