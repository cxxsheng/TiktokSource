package com.bytedance.bdp.app.miniapp.pkg;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TeaEvent {
    public static final TeaEvent INSTANCE = new TeaEvent();

    @JvmStatic
    public static final void LIZJ(SchemaInfo schemaEntity, TriggerType triggerType) {
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_meta_request_start", null, schemaEntity, null);
        builder.kv("request_type", triggerType.getMainType());
        builder.kv("subpkg_trigger", triggerType);
        if (!TextUtils.isEmpty(schemaEntity.getLaunchFrom())) {
            builder.kv("launch_from", schemaEntity.getLaunchFrom());
        }
        builder.flush();
    }

    public final void miniAppPreloadPkgStart(SchemaInfo schemaInfo, Map<String, String> map) {
        String str;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_preload_miniapp_start", null, schemaInfo, null);
        builder.kv("mp_id", schemaInfo.getAppId());
        if (schemaInfo.getTechType() == 2) {
            str = "micro_game";
        } else {
            str = "micro_app";
        }
        builder.kv("_param_for_special", str);
        if (map != null) {
            builder.kv(Scene.SCENE_SERVICE, map.get(Scene.SCENE_SERVICE));
            builder.kv("launch_from", map.get("launch_from"));
            builder.kv("location", map.get("location"));
        }
        builder.flush();
    }

    @JvmStatic
    public static final void LIZ(TriggerType triggerType, boolean z, int i, long j, String resultType, String errMsg) {
        String str;
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_batch_meta_request_result", null, null, null);
        builder.kv("request_type", triggerType.getMainType());
        if (z) {
            str = "micro_game";
        } else {
            str = "micro_app";
        }
        builder.kv("_param_for_special", str);
        builder.kv("count", Integer.valueOf(i));
        builder.kv("result_type", resultType);
        builder.kv("duration", Long.valueOf(j));
        builder.kv("error_msg", errMsg);
        builder.flush();
    }

    @JvmStatic
    public static final void miniAppPreloadPkgResult(PreloadTask preloadTask, MiniAppMetaInfo miniAppMetaInfo, int i, int i2, String str, long j, String resultType) {
        String strRelease;
        String str2;
        Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pkg_status: (");
            sb.append(i);
            sb.append(',');
            sb.append(i2);
            sb.append(')');
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("install:");
            sb2.append(str);
            strRelease = StringBuilderCache.release(sb2);
        }
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_preload_miniapp_result", null, preloadTask.schemaInfo, miniAppMetaInfo);
        builder.kv("mp_id", preloadTask.schemaInfo.getAppId());
        if (preloadTask.schemaInfo.isGame() || (miniAppMetaInfo != null && miniAppMetaInfo.isScGame)) {
            str2 = "micro_game";
        } else {
            str2 = "micro_app";
        }
        builder.kv("_param_for_special", str2);
        builder.kv("total_preload_duration", Long.valueOf(j));
        builder.kv("result_type", resultType);
        builder.kv("pkg_preload_result", strRelease);
        if (preloadTask.extraParams != null) {
            if (TextUtils.isEmpty(preloadTask.schemaInfo.getScene())) {
                builder.kv(Scene.SCENE_SERVICE, preloadTask.extraParams.extraMap.get(Scene.SCENE_SERVICE));
            }
            if (TextUtils.isEmpty(preloadTask.schemaInfo.getLaunchFrom())) {
                builder.kv("launch_from", preloadTask.extraParams.extraMap.get("launch_from"));
            }
            if (TextUtils.isEmpty(preloadTask.schemaInfo.getLocation())) {
                builder.kv("location", preloadTask.extraParams.extraMap.get("location"));
            }
        }
        builder.flush();
    }

    @JvmStatic
    public static final void LIZIZ(SchemaInfo schemaEntity, MetaInfo metaInfo, TriggerType triggerType, String requestHost, String resultType, long j, String fromProcess, String errMsg) {
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(requestHost, "requestHost");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(fromProcess, "fromProcess");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_meta_request_result", null, schemaEntity, metaInfo);
        builder.kv("request_type", triggerType.getMainType());
        builder.kv("subpkg_trigger", triggerType);
        builder.kv("request_host", requestHost);
        builder.kv("result_type", resultType);
        builder.kv("duration", Long.valueOf(j));
        builder.kv("from_process", fromProcess);
        builder.kv("error_msg", errMsg);
        if (!TextUtils.isEmpty(schemaEntity.getLaunchFrom())) {
            builder.kv("launch_from", schemaEntity.getLaunchFrom());
        }
        builder.flush();
    }

    @JvmStatic
    public static final void LIZLLL(MiniAppFileDao fileDao, MiniAppPkgInfo pkgInfo, String str, boolean z, long j, long j2, int i, String str2, boolean z2, String str3, String mpErrMsg) {
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        Intrinsics.checkNotNullParameter(mpErrMsg, "mpErrMsg");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_download_result", null, fileDao.schema, fileDao.metaInfo);
        builder.kv("request_type", fileDao.metaInfo.triggerType.getMainType());
        builder.kv("pkg_name", pkgInfo.root);
        if (pkgInfo.isIndependent()) {
            str4 = "independent";
        } else if (pkgInfo.isMain) {
            str4 = "main";
        } else {
            str4 = "part";
        }
        builder.kv("subpkg_type", str4);
        builder.kv("subpkg_trigger", fileDao.metaInfo.triggerType);
        builder.kv("pkg_compress_type", Integer.valueOf(i));
        builder.kv("sttpkg_info", str2);
        builder.kv("build_tag", str3);
        builder.kv("url", str);
        builder.kv("duration", Long.valueOf(j));
        builder.kv("receive_content_length", Long.valueOf(j2));
        if (z) {
            str5 = "success";
        } else {
            str5 = "fail";
        }
        builder.kv("result_type", str5);
        builder.kv("is_reuse", Integer.valueOf(z2 ? 1 : 0));
        if (mpErrMsg.length() > 0) {
            builder.kv("error_msg", mpErrMsg);
        }
        builder.kv("http_status", 0);
        builder.kv("content_length", 0);
        builder.flush();
    }
}
