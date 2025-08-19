package com.ss.android.ugc.aweme.bullet.transcode;

import X.C2218281Bl9;
import X.C2218291BlA;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimizeTag;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class TranscodeScc {
    public static final TranscodeScc LIZ = new TranscodeScc();
    public static final ConcurrentHashSet<String> LIZIZ = new ConcurrentHashSet<>();

    public static void LJ(FragmentActivity fragmentActivity) {
        DuxToastV2.INSTANCE.LJFF(fragmentActivity, new DuxToastContent.DuxToastTextContent("已为你拦截一次风险跳转"), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
    }

    public static void LIZ(TTWebViewExtension extension, String str) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(extension, "extension");
        extension.setSccExtraScene("transcode");
        if (str == null) {
            jSONObject = null;
        } else {
            jSONObject = new JSONObject();
            jSONObject.put("host", str);
        }
        if (jSONObject == null) {
            extension.setSccExtraInfo(new JSONObject().put("tag", TranscodeSccOptimizeTag.LIZ.getValue()));
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("tag", TranscodeSccOptimizeTag.LIZ.getValue());
        extension.setSccExtraInfo(jSONObject2.put("context", new JSONObject().put("load_list", new JSONArray().put(jSONObject))));
    }

    public static void LIZIZ(C2218281Bl9 params, final String str) {
        ISchemaData schemaData;
        ISchemaData schemaData2;
        Map<String, String> queryItems;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LJIIIIZZ) {
            return;
        }
        params.LJIIIIZZ = true;
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        boolean z = params.LJIILJJIL;
        final int i = params.LJIILIIL;
        final String str2 = params.LIZIZ.LIZ().getStr();
        BulletContext bulletContext = params.LIZ;
        if (bulletContext != null) {
            schemaData = bulletContext.getSchemaData();
        } else {
            schemaData = null;
        }
        c2218291BlA.getClass();
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C2218291BlA.LIZLLL(schemaData, eventMapBuilderNewBuilder);
        final int i2 = z ? 1 : 0;
        Task.call(new Callable() { // from class: X.02JD
            @Override // java.util.concurrent.Callable
            public final Object call() {
                eventMapBuilderNewBuilder.appendParam("is_transcoded", i2);
                eventMapBuilderNewBuilder.appendParam("can_be_transcoded", i);
                eventMapBuilderNewBuilder.appendParam("page_type", str2);
                eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_web_hit_scc", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobSearchWebHitScc$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
        String str3 = params.LJ;
        if (str3 != null) {
            Intrinsics.checkNotNull(str3);
        } else {
            BulletContext bulletContext2 = params.LIZ;
            if (bulletContext2 == null || (schemaData2 = bulletContext2.getSchemaData()) == null || (queryItems = schemaData2.getQueryItems()) == null || (str3 = queryItems.get("url")) == null) {
                str3 = "";
            }
        }
        C2218291BlA.LJIJJ(0, 4, str3, "scc拦截，转码失败");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(final com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity r16, final java.lang.String r17, final com.ss.android.ugc.aweme.bullet.transcode.SccType r18, final java.lang.String r19, com.bytedance.ies.bullet.service.base.IKitViewService r20) {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.transcode.TranscodeScc.LIZLLL(com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity, java.lang.String, com.ss.android.ugc.aweme.bullet.transcode.SccType, java.lang.String, com.bytedance.ies.bullet.service.base.IKitViewService):void");
    }

    public static void LIZJ(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3, boolean z4, String str8) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_type", str);
        jSONObject.put("scc_type", str2);
        jSONObject.put("web_view_type", str3);
        jSONObject.put(MiPushMessage.KEY_EXTRA, str8);
        jSONObject.put("src_url", str4);
        jSONObject.put("hit_url", str5);
        jSONObject.put("src_host", str6);
        jSONObject.put("cur_host", str7);
        jSONObject.put("showing", z);
        jSONObject.put("is_blank", z2);
        jSONObject.put("show_scc_toast", z3);
        jSONObject.put("show_scc_view", z4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_transcode_hit_scc_optimize", jSONObject, "com.ss.android.ugc.aweme.bullet.transcode.TranscodeScc", "com.ss.android.ugc.aweme.bullet.transcode.TranscodeScc", "mobHitSccOptimize", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;)V", "0");
    }
}
