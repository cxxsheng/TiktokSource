package com.ss.android.ugc.aweme.discover.commodity.helper;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class VideoInfoExtraHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(157));

    public static boolean LIZJ(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        return ArraysKt___ArraysKt.contains((String[]) LIZ.getValue(), str);
    }

    @JvmStatic
    public static final String LIZ(SearchEnterParam searchEnterParam) {
        boolean z;
        Boolean bool;
        boolean zBooleanValue;
        String str;
        Object obj;
        Object obj2;
        Object obj3;
        Boolean bool2;
        boolean zBooleanValue2;
        Boolean bool3;
        String str2;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        if (searchEnterParam != null) {
            String videoInfoExtra = searchEnterParam.getVideoInfoExtra();
            boolean zBooleanValue3 = false;
            if (videoInfoExtra != null && !StringsKt__StringsKt.isBlank(videoInfoExtra)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    String groupId = searchEnterParam.getGroupId();
                    String videoInfoExtra2 = searchEnterParam.getVideoInfoExtra();
                    if (videoInfoExtra2 == null) {
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject(videoInfoExtra2);
                    try {
                        Object obj9 = jSONObject.get("enable_log");
                        if (!(obj9 instanceof Boolean)) {
                            obj9 = null;
                        }
                        bool = (Boolean) obj9;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.h.vid2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                        bool = null;
                    }
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (!zBooleanValue) {
                        return null;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("enter_group_id", groupId);
                    try {
                        Object obj10 = jSONObject.get("content_type");
                        if (!(obj10 instanceof String)) {
                            obj10 = null;
                        }
                        str = (String) obj10;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.d.com5.h.vid2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                        str = null;
                    }
                    if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
                        try {
                            Object obj11 = jSONObject.get("is_livehead");
                            if (!(obj11 instanceof Boolean)) {
                                obj11 = null;
                            }
                            bool2 = (Boolean) obj11;
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.d.com5.h.vid2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                            bool2 = null;
                        }
                        if (bool2 == null) {
                            zBooleanValue2 = false;
                        } else {
                            zBooleanValue2 = bool2.booleanValue();
                        }
                        try {
                            Object obj12 = jSONObject.get("is_ecom_cart");
                            if (!(obj12 instanceof Boolean)) {
                                obj12 = null;
                            }
                            bool3 = (Boolean) obj12;
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.d.com5.h.vid2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                            bool3 = null;
                        }
                        if (bool3 != null) {
                            zBooleanValue3 = bool3.booleanValue();
                        }
                        if (zBooleanValue3) {
                            str2 = "cart_video";
                        } else {
                            str2 = "other_video";
                        }
                        jSONObject2.putOpt("content_type", str2);
                        try {
                            obj4 = jSONObject.get("author_id");
                        } catch (Throwable th5) {
                            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.d.com5.h.vid2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        if (!(obj4 instanceof Object)) {
                            obj4 = null;
                        }
                        jSONObject2.putOpt("author_id", obj4);
                        try {
                            obj5 = jSONObject.get("duration");
                        } catch (Throwable th6) {
                            CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.d.com5.h.vid2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        if (!(obj5 instanceof Object)) {
                            obj5 = null;
                        }
                        jSONObject2.putOpt("duration", obj5);
                        try {
                            obj6 = jSONObject.get("feed_duration");
                        } catch (Throwable th7) {
                            CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.d.com5.h.vid2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        if (!(obj6 instanceof Object)) {
                            obj6 = null;
                        }
                        jSONObject2.putOpt("feed_duration", obj6);
                        if (zBooleanValue3) {
                            try {
                                obj7 = jSONObject.get("product_id");
                            } catch (Throwable th8) {
                                CatcherTrace.reportThrowable(th8, "c.s.a.u.aw.d.com5.h.vid2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            if (!(obj7 instanceof Object)) {
                                obj7 = null;
                            }
                            jSONObject2.putOpt("product_id", obj7);
                        }
                        if (zBooleanValue2) {
                            try {
                                obj8 = jSONObject.get("room_id");
                            } catch (Throwable th9) {
                                CatcherTrace.reportThrowable(th9, "c.s.a.u.aw.d.com5.h.vid2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            if (!(obj8 instanceof Object)) {
                                obj8 = null;
                            }
                            jSONObject2.putOpt("livehead_room_id", obj8);
                        }
                    } else if (Intrinsics.areEqual(str, "live")) {
                        jSONObject2.putOpt("content_type", "live_cell");
                        try {
                            obj = jSONObject.get("author_id");
                        } catch (Throwable th10) {
                            CatcherTrace.reportThrowable(th10, "c.s.a.u.aw.d.com5.h.vid2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        if (!(obj instanceof Object)) {
                            obj = null;
                        }
                        jSONObject2.putOpt("author_id", obj);
                        try {
                            obj2 = jSONObject.get("duration");
                        } catch (Throwable th11) {
                            CatcherTrace.reportThrowable(th11, "c.s.a.u.aw.d.com5.h.vid2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        if (!(obj2 instanceof Object)) {
                            obj2 = null;
                        }
                        jSONObject2.putOpt("duration", obj2);
                        try {
                            obj3 = jSONObject.get("product_id");
                        } catch (Throwable th12) {
                            CatcherTrace.reportThrowable(th12, "c.s.a.u.aw.d.com5.h.vid2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        if (!(obj3 instanceof Object)) {
                            obj3 = null;
                        }
                        jSONObject2.putOpt("product_id", obj3);
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                } catch (Throwable th13) {
                    CatcherTrace.reportThrowable(th13, "c.s.a.u.aw.d.com5.h.vid2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        return null;
    }

    public static void LIZLLL(SearchEnterParam searchEnterParam, JSONObject paramSet) {
        Intrinsics.checkNotNullParameter(paramSet, "paramSet");
        String searchStyle = null;
        if (searchEnterParam != null) {
            searchStyle = searchEnterParam.getSearchStyle();
        }
        if ((Intrinsics.areEqual(searchStyle, LiveAudienceAvatarConfig.DEFAULT) || Intrinsics.areEqual(searchStyle, "experience_search")) && searchEnterParam != null) {
            try {
                String videoInfoExtra = searchEnterParam.getVideoInfoExtra();
                if (videoInfoExtra != null && !StringsKt__StringsKt.isBlank(videoInfoExtra) && searchEnterParam != null) {
                    try {
                        String videoInfoExtra2 = searchEnterParam.getVideoInfoExtra();
                        if (videoInfoExtra2 != null) {
                            JSONObject jSONObject = new JSONObject(videoInfoExtra2);
                            Object objOpt = jSONObject.opt("recent_show_items");
                            if (objOpt != null) {
                                paramSet.putOpt("recent_show_items", objOpt);
                            }
                            Object objOpt2 = jSONObject.opt("recent_click_items");
                            if (objOpt2 != null) {
                                paramSet.putOpt("recent_click_items", objOpt2);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.h.vid2", "gjsonob", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.com5.h.vid2", "pugue1seap", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject LIZIZ(java.lang.String r14, org.json.JSONObject r15) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper.LIZIZ(java.lang.String, org.json.JSONObject):org.json.JSONObject");
    }

    @JvmStatic
    public static final void LJ(String str, JSONObject json, boolean z, boolean z2) throws JSONException {
        String str2;
        Intrinsics.checkNotNullParameter(json, "json");
        String str3 = "";
        if (Intrinsics.areEqual(str, "live")) {
            str2 = "";
            str3 = "live_cell";
        } else {
            str2 = "cart_video";
            if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO) && z && z2) {
                str3 = "livehead";
            } else if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO) && z && !z2) {
                str3 = "livehead";
                str2 = "other_video";
            } else if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO) && !z && z2) {
                str2 = "";
                str3 = "cart_video";
            } else if (!Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO) || z || z2) {
                str2 = "";
            } else {
                str2 = "";
                str3 = "other_video";
            }
        }
        if (StringUtilsKt.isNonNullOrEmpty(str3)) {
            json.putOpt("content_type", str3);
        }
        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
            json.putOpt("video_type", str2);
        }
    }
}
