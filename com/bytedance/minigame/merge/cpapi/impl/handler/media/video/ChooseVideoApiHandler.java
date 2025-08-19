package com.bytedance.minigame.merge.cpapi.impl.handler.media.video;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsChooseVideoApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes30.dex */
public final class ChooseVideoApiHandler extends AbsChooseVideoApiHandler {
    public final String TAG;
    public int maxDuration;

    public final int getMaxDuration() {
        return this.maxDuration;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void setMaxDuration(int i) {
        this.maxDuration = i;
    }

    private final String getFileType(String str) {
        int iLastIndexOf$default;
        if (!TextUtils.isEmpty(str) && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null)) > 0 && iLastIndexOf$default < str.length()) {
            String strSubstring = str.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return "";
    }

    public final void handleResultSync(String str) throws IOException, IllegalArgumentException {
        int i;
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            PathService pathService = (PathService) getContext().getService(PathService.class);
            File currentContextTempDir = pathService.getCurrentContextTempDir();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(getFileType(str));
            File file = new File(currentContextTempDir, StringBuilderCache.release(sb));
            IOUtils.copyFile(new File(str), file, false);
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
            AbsChooseVideoApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsChooseVideoApiHandler.CallbackParamBuilder.create();
            String canonicalPath = file.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath, "toFile.canonicalPath");
            callbackParamBuilderCreate.tempFilePath(pathService.toSchemePath(canonicalPath));
            callbackParamBuilderCreate.size(Long.valueOf(file.length()));
            if (frameAtTime != null) {
                callbackParamBuilderCreate.width(Integer.valueOf(frameAtTime.getWidth()));
                callbackParamBuilderCreate.height(Integer.valueOf(frameAtTime.getHeight()));
            }
            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata == null) {
                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = "0";
            }
            try {
                i = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata) / 1000;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.med.vi.cho9", "hressy", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (i > this.maxDuration) {
                callbackExceedMaxDuration();
                return;
            } else {
                callbackParamBuilderCreate.duration(Integer.valueOf(i));
                callbackOk(callbackParamBuilderCreate.build());
                return;
            }
        }
        callbackCancel();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseVideoApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "ChooseVideoApiHandler";
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsChooseVideoApiHandler
    public void handleApi(final AbsChooseVideoApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final Ref.IntRef intRef = new Ref.IntRef();
        ArrayList arrayList = new ArrayList(2);
        JSONArray jSONArray = paramParser.sourceType;
        if (jSONArray != null && jSONArray.length() > 0) {
            int length = paramParser.sourceType.length();
            for (int i = 0; i < length; i++) {
                Object obj = paramParser.sourceType.get(i);
                if (Intrinsics.areEqual(obj, "camera")) {
                    intRef.element |= VideoService.Companion.getSOURCE_CAMERA();
                } else if (Intrinsics.areEqual(obj, "album")) {
                    intRef.element |= VideoService.Companion.getSOURCE_GALLERY();
                }
            }
        }
        if (intRef.element == 0) {
            intRef.element = 3;
        }
        if ((intRef.element & 1) > 0) {
            arrayList.add(MiniGamePermissions.CAMERA);
        }
        if ((2 & intRef.element) > 0) {
            arrayList.add(MiniGamePermissions.ALBUM);
        }
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName(getApiName());
        builder.setAutoSystemAuth(true);
        new AppPermissionSerialRequester(getContext(), new AppPermissionRequest(arrayList, builder.build()), true, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.any.game.inner")).request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.video.ChooseVideoApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.authResult.get(0).appAuthResult.isGranted) {
                    ChooseVideoApiHandler.this.callbackAuthDeny();
                } else {
                    ChooseVideoApiHandler.this.callbackSystemAuthDeny();
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                ChooseVideoApiHandler chooseVideoApiHandler = ChooseVideoApiHandler.this;
                String errMsg = result.getErrMsg();
                if (errMsg == null) {
                    errMsg = "internal auth error";
                }
                chooseVideoApiHandler.callbackInternalError(errMsg);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                final ChooseVideoApiHandler chooseVideoApiHandler = ChooseVideoApiHandler.this;
                final AbsChooseVideoApiHandler.ParamParser paramParser2 = paramParser;
                final Ref.IntRef intRef2 = intRef;
                BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.video.ChooseVideoApiHandler$handleApi$1$onGranted$1
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public final void run() {
                        int iLongValue;
                        ChooseVideoApiHandler chooseVideoApiHandler2 = chooseVideoApiHandler;
                        Long l = paramParser2.maxDuration;
                        if (l != null) {
                            iLongValue = (int) l.longValue();
                        } else {
                            iLongValue = 60;
                        }
                        chooseVideoApiHandler2.setMaxDuration(iLongValue);
                        if (chooseVideoApiHandler.getMaxDuration() <= 0) {
                            chooseVideoApiHandler.setMaxDuration(60);
                        }
                        VideoService videoService = (VideoService) chooseVideoApiHandler.getContext().getService(VideoService.class);
                        int i2 = intRef2.element;
                        int maxDuration = chooseVideoApiHandler.getMaxDuration();
                        final ChooseVideoApiHandler chooseVideoApiHandler3 = chooseVideoApiHandler;
                        videoService.chooseVideo(i2, maxDuration, new VideoService.ResultCallback<List<? extends String>>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.video.ChooseVideoApiHandler$handleApi$1$onGranted$1.1
                            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService.ResultCallback
                            public /* bridge */ /* synthetic */ void onSucceed(List<? extends String> list) {
                                onSucceed2((List<String>) list);
                            }

                            /* renamed from: onSucceed, reason: avoid collision after fix types in other method */
                            public void onSucceed2(final List<String> result2) {
                                Intrinsics.checkNotNullParameter(result2, "result");
                                if (!result2.isEmpty()) {
                                    final ChooseVideoApiHandler chooseVideoApiHandler4 = chooseVideoApiHandler3;
                                    BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.video.ChooseVideoApiHandler$handleApi$1$onGranted$1$1$onSucceed$1
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() throws IOException, IllegalArgumentException {
                                            chooseVideoApiHandler4.handleResultSync(result2.get(0));
                                        }
                                    });
                                } else {
                                    onFailed(VideoService.Companion.getCAUSE_INTERNAL_ERROR(), "No valid result");
                                }
                            }

                            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService.ResultCallback
                            public void onFailed(int i3, String extraMsg) {
                                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                VideoService.Companion companion = VideoService.Companion;
                                if (i3 == companion.getCAUSE_INTERNAL_ERROR()) {
                                    chooseVideoApiHandler3.callbackInternalError(extraMsg);
                                } else if (i3 == companion.getCAUSE_CANCEL()) {
                                    chooseVideoApiHandler3.callbackCancel();
                                } else {
                                    chooseVideoApiHandler3.callbackUnknownError("chooseVideo");
                                }
                            }
                        });
                    }
                });
            }
        });
    }
}
