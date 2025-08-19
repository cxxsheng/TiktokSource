package com.bytedance.bdp.service.plug.dynamic_container.service;

import X.C19869012hp;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.service.plug.dynamic_container.service.optimize.BdpDynamicContainerSettings;
import com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS159S1200000_31;
import kotlin.jvm.internal.ALambdaS207S1100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BdpDynamicContainerServicePlugImpl implements BdpDynamicContainerService {
    public final String a = "BdpDynamicContainerServicePlugImpl";

    public static Uri LIZ(Uri uri) {
        List<String> queryParameters = uri.getQueryParameters("loader_name");
        if (queryParameters.size() == 1 && queryParameters.contains("forest")) {
            return uri;
        }
        if (queryParameters.size() == 0) {
            Uri uriBuild = uri.buildUpon().appendQueryParameter("loader_name", "forest").build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "uri.buildUpon().appendQu…_name\", \"forest\").build()");
            return uriBuild;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "uri.queryParameterNames");
        for (String str : queryParameterNames) {
            if (!Intrinsics.areEqual(str, "loader_name")) {
                List<String> queryParameters2 = uri.getQueryParameters(str);
                Intrinsics.checkNotNullExpressionValue(queryParameters2, "uri.getQueryParameters(queryName)");
                Iterator<T> it = queryParameters2.iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str, (String) it.next());
                }
            }
        }
        builderClearQuery.appendQueryParameter("loader_name", "forest");
        Uri uriBuild2 = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild2, "builder.build()");
        return uriBuild2;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService
    public final void prefetch(Uri schema, String bid) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(bid, "bid");
        PrefetchV2.INSTANCE.prefetchBySchemaUri(schema, null, bid);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService
    public final void preload(Uri schema, String bid) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(bid, "bid");
        BdpPool.postIOQuickly(new ALambdaS207S1100000_31(schema, bid, 3));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService
    public final Uri handleBulletSchema(Uri uri, SchemaInfo schemaInfo) {
        Uri uriLIZ;
        boolean zAreEqual;
        String str;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            uriLIZ = LIZIZ(uri, schemaInfo);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.dyn6.se.bdp30", "hbulsc", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.a, e);
            uriLIZ = uri;
        }
        String str2 = BdpDynamicContainerSettings.LJFF;
        if (str2 == null) {
            if (BdpDynamicContainerSettings.LIZ().optInt("use_forest_loader", 1) == 1) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            BdpDynamicContainerSettings.LJFF = str;
            zAreEqual = Intrinsics.areEqual(str, ProfileManager.VERSION);
        } else {
            zAreEqual = Intrinsics.areEqual(str2, ProfileManager.VERSION);
        }
        if (zAreEqual) {
            try {
                uriLIZ = LIZ(uri);
                return uriLIZ;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.se.plu1.dyn6.se.bdp30", "hbulsc", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(this.a, e2);
            }
        }
        return uriLIZ;
    }

    public final Uri LIZIZ(Uri uri, SchemaInfo schemaInfo) throws JSONException {
        JSONObject jSONObject;
        String appId;
        String strName;
        String scene;
        String launchFrom;
        String location;
        String entranceForm;
        String enterFromMerge;
        SchemaInfo.VersionType versionType;
        if (!Intrinsics.areEqual(uri.getQueryParameter("enable_ironman_common_params"), ProfileManager.VERSION)) {
            return uri;
        }
        try {
            String queryParameter = uri.getQueryParameter("ironman_common_params");
            if (queryParameter != null) {
                jSONObject = new JSONObject(queryParameter);
            } else {
                jSONObject = new JSONObject();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.dyn6.se.bdp30", "amiappcompar", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        String startPagePath = null;
        if (schemaInfo != null) {
            try {
                appId = schemaInfo.getAppId();
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.se.plu1.dyn6.se.bdp30", "amiappcompar", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e(this.a, e2);
            }
        } else {
            appId = null;
        }
        jSONObject.put("mp_id", appId);
        if (schemaInfo != null && (versionType = schemaInfo.getVersionType()) != null) {
            strName = versionType.name();
        } else {
            strName = null;
        }
        jSONObject.put("mp_version_type", strName);
        if (schemaInfo != null) {
            scene = schemaInfo.getScene();
        } else {
            scene = null;
        }
        jSONObject.put("mp_scene", scene);
        if (schemaInfo != null) {
            launchFrom = schemaInfo.getLaunchFrom();
        } else {
            launchFrom = null;
        }
        jSONObject.put("mp_launch_from", launchFrom);
        if (schemaInfo != null) {
            location = schemaInfo.getLocation();
        } else {
            location = null;
        }
        jSONObject.put("mp_location", location);
        if (schemaInfo != null) {
            entranceForm = schemaInfo.getEntranceForm();
        } else {
            entranceForm = null;
        }
        jSONObject.put("mp_entrance_form", entranceForm);
        if (schemaInfo != null) {
            enterFromMerge = schemaInfo.getEnterFromMerge();
        } else {
            enterFromMerge = null;
        }
        jSONObject.put("mp_enter_from_merge", enterFromMerge);
        if (schemaInfo != null) {
            startPagePath = schemaInfo.getStartPagePath();
        }
        jSONObject.put("mp_start_page_path", startPagePath);
        Uri uriBuild = uri.buildUpon().appendQueryParameter("ironman_common_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "uri.buildUpon()\n        …g())\n            .build()");
        return uriBuild;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService
    public final void startOptimize(Context context, SchemaInfo schemaInfo, String timing) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(timing, "timing");
        C19869012hp.LIZIZ(context, schemaInfo, timing);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService
    public final void preRender(Context context, Uri schema, String bid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(bid, "bid");
        BdpPool.postIOQuickly(new ALambdaS159S1200000_31(bid, schema, context, 3));
    }
}
