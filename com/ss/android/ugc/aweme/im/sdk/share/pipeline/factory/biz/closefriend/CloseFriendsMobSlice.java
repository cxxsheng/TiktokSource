package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.closefriend;

import X.AbstractC1845090y0O;
import X.C1724620us5;
import X.C1847130y3g;
import X.C579520MhP;
import android.text.TextUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CloseFriendsMobSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile CloseFriendsMobSlice LIZIZ;

    public static CloseFriendsMobSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (CloseFriendsMobSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CloseFriendsMobSlice();
                }
            }
        }
        return LIZIZ;
    }

    public static String LJI(SharePackage sharePackage, String str) {
        String string = sharePackage.getExtras().getString(str);
        if (TextUtils.isEmpty(string)) {
            Object obj = sharePackage.getExtras().get("biz_report_params");
            if (obj instanceof HashMap) {
                Object obj2 = ((Map) obj).get(str);
                if (obj2 instanceof String) {
                    return (String) obj2;
                }
                return string;
            }
            return string;
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        String string;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        C1724620us5 c1724620us5 = shareContext.LIZ;
        Object obj = shareContext.LIZJ.getExtras().get("enter_from");
        String string2 = shareContext.LIZJ.getExtras().getString("moment_type");
        if (!Intrinsics.areEqual("close_friends_moment_share", c1724620us5.LIZ) && !Intrinsics.areEqual("close_friends_moment_share", c1724620us5.LIZIZ) && !Intrinsics.areEqual("close_friends_moment_reply", c1724620us5.LIZ) && !Intrinsics.areEqual("close_friends_moment_reply", c1724620us5.LIZIZ) && !Intrinsics.areEqual("close_friends_moment_share", obj) && !Intrinsics.areEqual("close_friends_moment_reply", obj)) {
            if (obj != null) {
                string = obj.toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "notes_cell")) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getMoment().LJJLL();
                if (!Intrinsics.areEqual(string2, "notes")) {
                    platformAbility.getMoment().LJJIJLIJ();
                    if (!Intrinsics.areEqual(string2, "voice")) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        C1724620us5 c1724620us5 = shareContext.LIZ;
        c1724620us5.LJJIII = LJI(shareContext.LIZJ, "pic_frame");
        c1724620us5.LJJIIJ = LJI(shareContext.LIZJ, "to_mode");
        c1724620us5.LJJIIJZLJL = LJI(shareContext.LIZJ, "moment_type");
        c1724620us5.LJJIIZ = LJI(shareContext.LIZJ, "content_source");
        Map<String, String> map = c1724620us5.LJIJI;
        String str = "";
        if (map != null) {
            String strLJI = LJI(shareContext.LIZJ, "last_group_id");
            if (strLJI == null) {
                strLJI = "";
            }
            map.put("last_group_id", strLJI);
        }
        Map<String, String> map2 = c1724620us5.LJIJI;
        if (map2 != null) {
            String strLJI2 = LJI(shareContext.LIZJ, "content_source");
            if (strLJI2 == null) {
                strLJI2 = "";
            }
            map2.put("content_source", strLJI2);
        }
        Map<String, String> map3 = c1724620us5.LJIJI;
        if (map3 != null) {
            String strLJI3 = LJI(shareContext.LIZJ, "previous_page");
            if (strLJI3 == null) {
                strLJI3 = "";
            }
            map3.put("previous_page", strLJI3);
        }
        Map<String, String> map4 = c1724620us5.LJIJI;
        if (map4 != null) {
            String strLJI4 = LJI(shareContext.LIZJ, "moment_privacy_status");
            if (strLJI4 == null) {
                strLJI4 = "";
            }
            map4.put("moment_privacy_status", strLJI4);
        }
        Map<String, String> map5 = c1724620us5.LJIJI;
        if (map5 != null) {
            String strLJI5 = LJI(shareContext.LIZJ, "moment_enter_from");
            if (strLJI5 != null) {
                str = strLJI5;
            }
            map5.put("moment_enter_from", str);
        }
    }
}
