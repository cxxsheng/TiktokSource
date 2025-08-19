package com.ss.android.ugc.aweme.face2face;

import X.C1150060fvN;
import X.C20639715iq;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class IMHLGF2fRouteCenterRoute implements IRouteAction {
    private final String getParam(String str, Uri uri, Bundle bundle) {
        try {
            if (bundle != null) {
                return bundle.getString(str);
            }
            if (uri != null) {
                return uri.getQueryParameter(str);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fac1.imh1", "gpar", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        boolean z;
        Uri uri;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                uri = Uri.parse(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.imh1", "op", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            uri = null;
        }
        IMLog.i("IMHLGGroupRouteCenterRoute, uri = " + uri);
        if (uri == null) {
            return null;
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (!(validTopActivity instanceof FragmentActivity)) {
            return null;
        }
        String param = getParam("jump_to", uri, bundle);
        String strLIZJ = ((C20639715iq) IMProxy.get().getImGlobalPlaneService()).LIZJ();
        if (Intrinsics.areEqual(param, "h5")) {
            JSONObject jSONObjectLIZIZ = C1150060fvN.LIZIZ();
            if (jSONObjectLIZIZ == null || (jSONObjectOptJSONObject3 = jSONObjectLIZIZ.optJSONObject("pitaya24_build_group")) == null || (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("f2f_schema")) == null || (strOptString2 = jSONObjectOptJSONObject4.optString("h5")) == null) {
                strOptString2 = "aweme://hunter_lynxview/?channel=im_commerce_reactlynx&bundle=react_page_redpack_f2f/template.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Ffe%2Fdouyin%2Fim%2Fim_commerce_reactlynx%2Freact_page_redpack_f2f%2Ftemplate.js&should_full_screen=1&ab_params=im_redpack_f2f&enter_method=click_inner_push";
            }
            StringBuilder sb = new StringBuilder(strOptString2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("&enter_from_create_group=");
            sb2.append(getParam("enter_from_create_group", uri, bundle));
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("&f2f_type=");
            sb3.append(getParam("f2f_type", uri, bundle));
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("&face_to_face_enter_method_log=");
            sb4.append(getParam("face_to_face_enter_method_log", uri, bundle));
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("&force_group_create=");
            sb5.append(getParam("force_group_create", uri, bundle));
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("&task_id=");
            sb6.append(getParam("task_id", uri, bundle));
            sb.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("&enter_from=");
            sb7.append(strLIZJ);
            sb.append(StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("&face_to_face_enter_from_log=");
            sb8.append(strLIZJ);
            sb.append(StringBuilderCache.release(sb8));
            SmartRouter.buildRoute(validTopActivity, sb.toString()).open();
            return null;
        }
        JSONObject jSONObjectLIZIZ2 = C1150060fvN.LIZIZ();
        if (jSONObjectLIZIZ2 == null || (jSONObjectOptJSONObject = jSONObjectLIZIZ2.optJSONObject("pitaya24_build_group")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("f2f_schema")) == null || (strOptString = jSONObjectOptJSONObject2.optString("native")) == null) {
            strOptString = "aweme://radar_group_command_v2/?force_group_create=true";
        }
        StringBuilder sb9 = new StringBuilder(strOptString);
        String param2 = getParam("enter_from_create_group", uri, bundle);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("&enter_from=");
        sb10.append(param2);
        sb9.append(StringBuilderCache.release(sb10));
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("&face_to_face_enter_from_log=");
        sb11.append(strLIZJ);
        sb9.append(StringBuilderCache.release(sb11));
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("&f2f_type=");
        sb12.append(getParam("f2f_type", uri, bundle));
        sb9.append(StringBuilderCache.release(sb12));
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("&face_to_face_enter_method_log=");
        sb13.append(getParam("face_to_face_enter_method_log", uri, bundle));
        sb9.append(StringBuilderCache.release(sb13));
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append("&force_group_create=");
        sb14.append(getParam("force_group_create", uri, bundle));
        sb9.append(StringBuilderCache.release(sb14));
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append("&task_id=");
        sb15.append(getParam("task_id", uri, bundle));
        sb9.append(StringBuilderCache.release(sb15));
        SmartRouter.buildRoute(validTopActivity, sb9.toString()).open();
        return null;
    }
}
