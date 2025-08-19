package com.bytedance.android.livesdk.schema;

import X.C442650HHg;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.VsRoomSchemaModel;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSRoomActionHandler implements IBaseSchemaHandler<VsRoomSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        String path = null;
        if (uri != null) {
            host = uri.getHost();
            path = uri.getPath();
        } else {
            host = null;
        }
        if (TextUtils.equals("webcast_vs_room", host) || TextUtils.equals("webcast_vs_draw", host)) {
            if (TextUtils.equals("/", path) || TextUtils.equals("", path)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, VsRoomSchemaModel vsRoomSchemaModel) {
        Uri uri;
        if (vsRoomSchemaModel != null) {
            uri = vsRoomSchemaModel.getUri();
        } else {
            uri = null;
        }
        if (uri == null) {
            return false;
        }
        String episodeStage = vsRoomSchemaModel.getEpisodeStage();
        if (episodeStage == null) {
            episodeStage = "";
        }
        if ((!TextUtils.isEmpty(vsRoomSchemaModel.getReplayId()) || !Intrinsics.areEqual(episodeStage, String.valueOf(3))) && context != null) {
            handleVSLiveAndFistShow(vsRoomSchemaModel, context);
            return false;
        }
        ToastUtil.systemToast(C442650HHg.LIZ(), "该节目暂时无法播放", 1);
        return true;
    }

    private final void handleVSLiveAndFistShow(VsRoomSchemaModel vsRoomSchemaModel, Context context) {
        Uri uri;
        Set<String> queryParameterNames;
        String queryParameter;
        try {
            Uri.Builder builderBuildUpon = Uri.parse("sslocal://webcast_room").buildUpon();
            if (vsRoomSchemaModel != null && (uri = vsRoomSchemaModel.getUri()) != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
                for (String str : queryParameterNames) {
                    Uri uri2 = vsRoomSchemaModel.getUri();
                    if (uri2 != null) {
                        queryParameter = uri2.getQueryParameter(str);
                    } else {
                        queryParameter = null;
                    }
                    builderBuildUpon.appendQueryParameter(str, queryParameter);
                }
            }
            Uri uriBuild = builderBuildUpon.build();
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                liveService.handleSchema(context, uriBuild);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.vsr2", "hvslivandfis1s", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
