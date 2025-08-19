package com.ss.android.ugc.aweme.miniapp.bdp.service.video;

import X.InterfaceC1807680x23;
import X.InterfaceC1807930x2S;
import X.InterfaceC491440J8x;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.video.BdpVideoProcessService;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessInternalError;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoExtraInfo;
import com.bytedance.bdp.app.miniapp.se.video.mount.model.VideoMountInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.miniapp.utils.AnchorTitleModifyDataReporter;
import com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyCallback;
import com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.tt.miniapp.MiniAppNew;
import com.tt.miniapp.business.media.cut.AbsClipManager;
import com.tt.miniapp.event.Event;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpVideoProcessServiceImpl implements BdpVideoProcessService {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.se.video.BdpVideoProcessService
    public final void videoCutSame(BdpAppContext appContext, Activity activity, VideoPublishInfo params, InterfaceC1807680x23 callback) throws JSONException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VideoPublishHelper.INSTANCE.videoCutSame(activity, params, callback, null);
    }

    @Override // com.bytedance.bdp.app.miniapp.se.video.BdpVideoProcessService
    public final void videoPublish(BdpAppContext appContext, final Activity activity, final VideoPublishInfo params, final InterfaceC1807680x23 callback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZ(appContext, activity, params, true, new AnchorTitleModifyCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.BdpVideoProcessServiceImpl.videoPublish.1
            @Override // com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyCallback
            public final void onCancel() {
                BdpLogger.i("miniapp_video_process_BdpVideoProcessServiceImpl", "anchor title changed cancel");
                callback.onCancel();
            }

            @Override // com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyCallback
            public final void onSuccess(String str) throws JSONException {
                if (str != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("anchor title changed, customTitle: ");
                    sb.append(str);
                    BdpLogger.i("miniapp_video_process_BdpVideoProcessServiceImpl", StringBuilderCache.release(sb));
                } else {
                    BdpLogger.i("miniapp_video_process_BdpVideoProcessServiceImpl", "anchor title no changed");
                }
                VideoPublishHelper.INSTANCE.videoPublish(activity, params, callback, str);
            }
        });
    }

    @Override // com.bytedance.bdp.app.miniapp.se.video.BdpVideoProcessService
    public final void videoMount(final BdpAppContext appContext, Activity activity, final VideoMountInfo params, final InterfaceC491440J8x callback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZ(appContext, activity, params, Intrinsics.areEqual(params.getFrom(), "mission_select"), new AnchorTitleModifyCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.BdpVideoProcessServiceImpl.videoMount.1
            @Override // com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyCallback
            public final void onCancel() {
                BdpLogger.i("miniapp_video_process_BdpVideoProcessServiceImpl", "anchor title changed cancel");
                callback.onCancel();
            }

            @Override // com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyCallback
            public final void onSuccess(String str) throws JSONException {
                String str2;
                JSONObject bdpLog;
                String strOptString;
                if (str != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("anchor title changed, customTitle: ");
                    sb.append(str);
                    BdpLogger.i("miniapp_video_process_BdpVideoProcessServiceImpl", StringBuilderCache.release(sb));
                } else {
                    BdpLogger.i("miniapp_video_process_BdpVideoProcessServiceImpl", "anchor title no changed");
                }
                BdpVideoProcessServiceImpl bdpVideoProcessServiceImpl = BdpVideoProcessServiceImpl.this;
                final BdpAppContext bdpAppContext = appContext;
                VideoMountInfo videoMountInfo = params;
                final InterfaceC491440J8x interfaceC491440J8x = callback;
                bdpVideoProcessServiceImpl.getClass();
                VideoMountInfo.VideoMountExtraInfo extraInfo = videoMountInfo.getExtraInfo();
                if (Intrinsics.areEqual(VideoExtraInfo.optString$default(extraInfo, "entrance_source", null, 2, null), "ma_taskbox")) {
                    str2 = "mp_taskset_center";
                } else {
                    str2 = "direct_bind";
                }
                VideoExtraInfo videoExtraInfoPut = extraInfo.put("mp_bind_channel", str2);
                MicroAppModel microAppModel = new MicroAppModel();
                microAppModel.setAppId(videoMountInfo.getAppInfo().getAppId());
                microAppModel.setAppUrl(videoMountInfo.getExtraInfo().getMicroAppAnchorInfo().getAnchorPath());
                microAppModel.setAppTitle(videoMountInfo.getExtraInfo().getMicroAppAnchorInfo().getAnchorTitle());
                microAppModel.setDescription(videoMountInfo.getExtraInfo().getMicroAppAnchorInfo().getAnchorDescription());
                microAppModel.setSchema(videoMountInfo.getExtraInfo().getMicroAppAnchorInfo().getAnchorSchema());
                SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
                String str3 = "publish_page";
                if (schemeInfo != null && (bdpLog = schemeInfo.getBdpLog()) != null && (strOptString = bdpLog.optString("enter_position", "publish_page")) != null) {
                    str3 = strOptString;
                }
                microAppModel.setEnterPosition(str3);
                if (str != null) {
                    String appTitle = microAppModel.getAppTitle();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("custom_title", str);
                    jSONObject.put("default_title", appTitle);
                    microAppModel.setAppTitle(str);
                    videoExtraInfoPut = videoExtraInfoPut.put("mount_extra", jSONObject);
                }
                microAppModel.setExtra(videoExtraInfoPut.toString());
                String json = GsonUtil.toJson(microAppModel);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addMicroAppAnchor: microAppModel = ");
                sb2.append(json);
                BdpLogger.i("miniapp_video_process_BdpVideoProcessServiceImpl", StringBuilderCache.release(sb2));
                MainHostIpcProvider mainHostIpcProvider = (MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class);
                Intrinsics.checkNotNull(json);
                mainHostIpcProvider.addMicroAppAnchorV2(json, new IpcBaseCallback<Boolean>() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.BdpVideoProcessServiceImpl$addMicroAppAnchor$2
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str4, Boolean bool) {
                        if (i == 100) {
                            ExitReasonService exitReasonService = (ExitReasonService) bdpAppContext.getService(ExitReasonService.class);
                            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                                BdpLogger.i("miniapp_video_process_BdpVideoProcessServiceImpl", "addMicroAppAnchor success");
                                interfaceC491440J8x.onSuccess();
                                exitReasonService.setExitReason(ExitReason.ANCHOR_ADD, "add_anchor_success");
                            } else {
                                BdpLogger.e("miniapp_video_process_BdpVideoProcessServiceImpl", "addMicroAppAnchor fail");
                                InterfaceC491440J8x interfaceC491440J8x2 = interfaceC491440J8x;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                interfaceC491440J8x2.LIZ(new VideoProcessInternalError(str4));
                                exitReasonService.setExitReason(ExitReason.ANCHOR_ADD, "add_anchor_fail");
                                BasicUiService basicUiService = (BasicUiService) bdpAppContext.getService(BasicUiService.class);
                                String string = ResUtils.getString(R.string.__res_0x7f11593f);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                basicUiService.showToast(string, 1L);
                            }
                            MiniAppNew.Companion.finishAll();
                            return;
                        }
                        BdpLogger.e("miniapp_video_process_BdpVideoProcessServiceImpl", "addMicroAppAnchor fail");
                        InterfaceC491440J8x interfaceC491440J8x3 = interfaceC491440J8x;
                        if (str4 == null) {
                            str4 = "";
                        }
                        interfaceC491440J8x3.LIZ(new VideoProcessInternalError(str4));
                    }
                });
            }
        });
    }

    public static void LIZ(BdpAppContext appContext, Activity activity, InterfaceC1807930x2S interfaceC1807930x2S, boolean z, AnchorTitleModifyCallback anchorTitleModifyCallback) {
        boolean zOptBoolean$default;
        if (z) {
            zOptBoolean$default = VideoExtraInfo.optBoolean$default(interfaceC1807930x2S.getExtraInfo(), "taskbox_modify_custom_title_permission", false, 2, null);
        } else {
            zOptBoolean$default = VideoExtraInfo.optBoolean$default(interfaceC1807930x2S.getExtraInfo(), "modify_custom_title_permission", false, 2, null);
        }
        if (zOptBoolean$default) {
            BdpLogger.i("miniapp_video_process_BdpVideoProcessServiceImpl", "show anchor title modify dialog");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AnchorTitleModifyDialog(appContext, activity, interfaceC1807930x2S.getExtraInfo().getMicroAppAnchorInfo().getAnchorTitle(), VideoExtraInfo.optString$default(interfaceC1807930x2S.getExtraInfo(), "modify_custom_title_description", null, 2, null), StringsKt__StringNumberConversionsKt.toIntOrNull(VideoExtraInfo.optString$default(interfaceC1807930x2S.getExtraInfo(), "modify_custom_title_max_num", null, 2, null)), anchorTitleModifyCallback));
            AnchorTitleModifyDataReporter.LIZ.getClass();
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Event.builder("mp_video_anchor_self_edit_push_show", appContext, null, null).flush();
            return;
        }
        anchorTitleModifyCallback.onSuccess(null);
    }

    @Override // com.bytedance.bdp.app.miniapp.se.video.BdpVideoProcessService
    public final void videoCutSameWithSilentClip(BdpAppContext appContext, Activity activity, VideoPublishInfo params, List<String> materialFilePathList, AbsClipManager.ClipCallback clipCallback, InterfaceC1807680x23 callback) throws JSONException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(materialFilePathList, "materialFilePathList");
        Intrinsics.checkNotNullParameter(clipCallback, "clipCallback");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VideoPublishHelper.INSTANCE.videoCutSameWithSilentClip(activity, params, materialFilePathList, clipCallback, callback, null);
    }
}
