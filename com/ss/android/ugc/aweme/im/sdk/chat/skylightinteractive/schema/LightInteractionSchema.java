package com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema;

import X.C0FF8;
import X.C0G0H;
import X.C1726000uuJ;
import X.C1734810v8W;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C3259018c;
import X.C559630LqQ;
import X.InterfaceC1726190uuc;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LightInteractionSchema implements IRouteAction, InterfaceC1726190uuc {
    public static final C1734810v8W Companion = new Object() { // from class: X.0v8W
    };

    @Override // X.InterfaceC1726190uuc
    public boolean isSupport(String schema, C1726000uuJ c1726000uuJ) {
        String secUid;
        IMUser iMUser;
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
            String queryParameter = Uri.parse(schema).getQueryParameter("name");
            if (c1726000uuJ != null && (iMUser = c1726000uuJ.LIZIZ) != null) {
                secUid = iMUser.getSecUid();
            } else {
                secUid = null;
            }
            return lightInteractionService.LIZLLL(queryParameter, secUid);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sky3.sc.lig13", "issup", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return false;
        }
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        String string;
        int iLIZ;
        boolean z;
        String str2;
        boolean z2;
        Integer numValueOf;
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return null;
        }
        String string2 = bundle.getString("conversation_id");
        String string3 = bundle.getString("other_uid_key");
        String string4 = bundle.getString("top_desc_sender");
        String string5 = bundle.getString("top_desc_receiver");
        String string6 = bundle.getString("match_uid");
        String string7 = bundle.getString("top_desc_uid_match");
        String string8 = bundle.getString("top_desc_sender_v3");
        String string9 = bundle.getString("top_desc_receiver_v3");
        String string10 = bundle.getString("replace_nick_user_id");
        String string11 = bundle.getString("top_desc_scene_type");
        boolean z3 = false;
        if (string11 != null) {
            iLIZ = C0G0H.LIZ(string11);
        } else {
            iLIZ = 0;
        }
        if (string4 != null && string5 != null) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh ttt cid");
        sb.append(string2);
        sb.append(' ');
        sb.append(string3);
        IMLog.i(StringBuilderCache.release(sb));
        if (string2 == null && string3 == null) {
            return null;
        }
        String str3 = "";
        String string12 = bundle.getString("entrance_key", "");
        String string13 = bundle.getString("enter_from", "");
        if (!IMExtensionsKt.isNonNullOrEmpty(string12)) {
            string12 = bundle.getString("enter_method", "");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (IMExtensionsKt.isNonNullOrEmpty(string3)) {
            str2 = string3;
        } else {
            str2 = string6;
        }
        if (Intrinsics.areEqual(string12, "click_lucky_king_notice")) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = str2;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "showIMUnreadAvatarInternal";
            IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
            if (str2 != null) {
                str3 = str2;
            }
            linkedHashMap.put("lite_interaction_uid", str3);
            linkedHashMap.put("params_for_activity", "ug_activity");
            linkedHashMap.put("is_lucky_king", ProfileManager.VERSION);
            if (iMUserLJIILJJIL != null) {
                numValueOf = Integer.valueOf(iMUserLJIILJJIL.getFollowStatus());
            } else {
                numValueOf = null;
            }
            linkedHashMap.put("lite_interaction_relation_tag", String.valueOf(numValueOf));
        }
        if (C3259018c.LIZ && Intrinsics.areEqual(bundle.getString("action_bar"), ProfileManager.VERSION)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (PlatformAbility.LIZIZ.getEmoji().LIZJ(context) && Intrinsics.areEqual(bundle.getString("action_bar"), ProfileManager.VERSION)) {
            z3 = true;
        }
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        C1735060v8v c1735060v8v = new C1735060v8v();
        c1735060v8v.LIZJ(string);
        c1735060v8v.LJIILIIL(string3);
        c1735060v8v.LJ(string2);
        c1735060v8v.LJIIJJI(z2);
        c1735060v8v.LJIIJ(z3);
        c1735060v8v.LJI(new C1734970v8m(string12, string13, linkedHashMap, linkedHashMap, null, false, false, null, null, z, string4, string5, string6, string7, string8, string9, string10, iLIZ, null, null, 786928));
        lightInteractionService.LIZJ(c1735060v8v.LIZ());
        return null;
    }
}
