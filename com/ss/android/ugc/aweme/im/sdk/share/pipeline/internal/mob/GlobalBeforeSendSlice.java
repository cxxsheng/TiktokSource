package com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.mob;

import X.AbstractC1845090y0O;
import X.C1724620us5;
import X.C1847130y3g;
import X.C1854550yFe;
import X.C559630LqQ;
import X.C579520MhP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class GlobalBeforeSendSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile GlobalBeforeSendSlice LIZIZ;

    public static GlobalBeforeSendSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (GlobalBeforeSendSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GlobalBeforeSendSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return true;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) throws JSONException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        C1724620us5 c1724620us5 = shareContext.LIZ;
        SharePackage sharePackage = shareContext.LIZJ;
        String str = shareContext.LIZIZ;
        c1724620us5.LJIILJJIL = sharePackage.getEventTrackSourceList();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1724620us5.LJIILL = str;
        c1724620us5.LIZ = sharePackage.getExtras().getString("enter_from");
        c1724620us5.LJIIJ = sharePackage.getExtras().getString("activity_name");
        c1724620us5.LIZIZ = sharePackage.getExtras().getString("enter_method");
        c1724620us5.LJJIJIL = sharePackage.getExtras().getString("is_with_create_group");
        Object obj = sharePackage.getExtras().get("biz_report_params");
        Map<String, String> map = c1724620us5.LJIJI;
        if (map == null) {
            map = new HashMap<>();
        }
        Map<String, String> linkedHashMap = c1724620us5.LJJIFFI;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        Map<String, String> linkedHashMap2 = c1724620us5.LJJII;
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap<>();
        }
        String string = sharePackage.getExtras().getString("is_boost_for_share");
        String str2 = "";
        if (string == null) {
            string = "";
        }
        linkedHashMap.put("is_boost_for_share", string);
        String string2 = sharePackage.getExtras().getString("edit_page_share_btn_type");
        if (string2 == null) {
            string2 = "";
        }
        linkedHashMap.put("edit_page_share_btn_type", string2);
        String string3 = sharePackage.getExtras().getString("is_boost_for_share");
        if (string3 == null) {
            string3 = "";
        }
        linkedHashMap2.put("is_boost_for_share", string3);
        String string4 = sharePackage.getExtras().getString("edit_page_share_btn_type");
        if (string4 == null) {
            string4 = "";
        }
        linkedHashMap2.put("edit_page_share_btn_type", string4);
        c1724620us5.LJJIFFI = linkedHashMap;
        c1724620us5.LJJII = linkedHashMap2;
        if (obj instanceof HashMap) {
            map.putAll((Map) obj);
        }
        boolean z = sharePackage.getExtras().getBoolean("is_familiar");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(z);
        map.put("is_familiar", StringBuilderCache.release(sb));
        String string5 = sharePackage.getExtras().getString("fast_reply_type");
        if (string5 == null) {
            string5 = "";
        }
        map.put("fast_reply_type", string5);
        String string6 = sharePackage.getExtras().getString("click_btn");
        if (string6 == null) {
            string6 = "";
        }
        map.put("message_click_btn", string6);
        c1724620us5.LJIJI = map;
        if (sharePackage.getExtras().get("mob_param_send_message") instanceof Map) {
            try {
                Map<? extends String, ? extends String> mapAsMutableMap = TypeIntrinsics.asMutableMap(sharePackage.getExtras().get("mob_param_send_message"));
                if (mapAsMutableMap != null) {
                    linkedHashMap.putAll(mapAsMutableMap);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pip1.in.mob.glo11", "ef", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                IMLog.e(e);
            }
        }
        if (sharePackage.getExtras().get("mob_param_send_message_response") instanceof Map) {
            try {
                Map<? extends String, ? extends String> mapAsMutableMap2 = TypeIntrinsics.asMutableMap(sharePackage.getExtras().get("mob_param_send_message_response"));
                if (mapAsMutableMap2 != null) {
                    linkedHashMap2.putAll(mapAsMutableMap2);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.sha.pip1.in.mob.glo11", "ef", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e2, false, false, 14);
                IMLog.e(e2);
            }
        }
        String string7 = sharePackage.getExtras().getString("recent_share_con_ids");
        if (string7 != null) {
            str2 = string7;
        }
        map.put("recent_share_con_ids", str2);
        String strIsLocal = sharePackage.isLocal();
        Intrinsics.checkNotNullParameter(strIsLocal, "<set-?>");
        c1724620us5.LJIIIIZZ = strIsLocal;
        String distanceKm = sharePackage.getDistanceKm();
        Intrinsics.checkNotNullParameter(distanceKm, "<set-?>");
        c1724620us5.LJIIIZ = distanceKm;
        linkedHashMap.put("send_from_share", ProfileManager.VERSION);
        linkedHashMap2.put("send_from_share", ProfileManager.VERSION);
        new C1854550yFe();
        C1854550yFe.LJII(shareContext.LJ.size());
    }
}
