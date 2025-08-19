package com.ss.android.ugc.aweme.comment.log;

import X.C1046610dEW;
import X.C1064340dh7;
import X.C1064360dh9;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.log.ReportType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CommentScene implements CommentSceneService {
    public static volatile CommentScene LIZ;

    public static CommentScene LIZLLL() {
        if (LIZ == null) {
            synchronized (CommentScene.class) {
                if (LIZ == null) {
                    LIZ = new CommentScene();
                }
            }
        }
        return LIZ;
    }

    public static CommentSceneService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(CommentSceneService.class, false);
        if (serviceFromMap != null) {
            return (CommentSceneService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.comment.log.CommentSceneService
    public final void LIZ(String desc, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        C1046610dEW c1046610dEW = new C1046610dEW(desc, null);
        Map<String, String> map = c1046610dEW.LIZ;
        String strOptString = jSONObject.optString("enter_from");
        String str = "";
        if (strOptString == null) {
            strOptString = "";
        }
        map.put("enter_from", strOptString);
        Map<String, String> map2 = c1046610dEW.LIZ;
        String strOptString2 = jSONObject.optString("group_id");
        if (strOptString2 != null) {
            str = strOptString2;
        }
        map2.put("group_id", str);
        C1064340dh7.LIZIZ.LJFF(new C1064360dh9("commentlog_panel_show"), c1046610dEW);
    }

    @Override // com.ss.android.ugc.aweme.comment.log.CommentSceneService
    public final void LIZIZ(String desc, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        C1046610dEW c1046610dEW = new C1046610dEW(desc, null);
        Map<String, String> map = c1046610dEW.LIZ;
        String strOptString = jSONObject.optString("enter_from");
        String str = "";
        if (strOptString == null) {
            strOptString = "";
        }
        map.put("enter_from", strOptString);
        Map<String, String> map2 = c1046610dEW.LIZ;
        String strOptString2 = jSONObject.optString("group_id");
        if (strOptString2 != null) {
            str = strOptString2;
        }
        map2.put("group_id", str);
        C1064340dh7.LIZIZ.LIZ("commentlog_panel_show", c1046610dEW);
    }

    @Override // com.ss.android.ugc.aweme.comment.log.CommentSceneService
    public final void report(String desc, JSONObject jSONObject) {
        ReportType reportType;
        Intrinsics.checkNotNullParameter(desc, "desc");
        C1046610dEW c1046610dEW = new C1046610dEW(desc, null);
        Map<String, String> map = c1046610dEW.LIZ;
        String strOptString = jSONObject.optString("enter_from");
        String str = "";
        if (strOptString == null) {
            strOptString = "";
        }
        map.put("enter_from", strOptString);
        Map<String, String> map2 = c1046610dEW.LIZ;
        String strOptString2 = jSONObject.optString("group_id");
        if (strOptString2 != null) {
            str = strOptString2;
        }
        map2.put("group_id", str);
        String strOptString3 = jSONObject.optString("report_type");
        if (strOptString3 != null && strOptString3.equals("error")) {
            reportType = ReportType.ERROR;
        } else {
            reportType = ReportType.NORMAL;
        }
        C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show", c1046610dEW, reportType);
    }
}
