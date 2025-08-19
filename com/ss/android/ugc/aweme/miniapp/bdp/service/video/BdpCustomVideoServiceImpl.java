package com.ss.android.ugc.aweme.miniapp.bdp.service.video;

import android.app.Activity;
import android.content.Context;
import android.util.Size;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.cpapi.apt.api.miniappSe.handler.AbsUploadDouyinVideoDirectlyApiHandler;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.UploadDouyinVideoCallback;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditor;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditorListener;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.miniapp.bdp.service.share.VideoShareHelper;
import com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend;
import com.ss.android.ugc.aweme.miniapp_api.settings.TmaPublishVideoSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpCustomVideoServiceImpl implements BdpVideoService {
    public final IVideoEditorDepend a = MiniAppService.inst().getVideoEditorDepend();
    public boolean b;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoService
    public final boolean queryVideoFeature(int i) {
        if (i == 241) {
            ThreadUtil.runNotOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.BdpCustomVideoServiceImpl.queryVideoFeature.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).downloadPlugin("com.bytedance.aweme.intertrust.plugin");
                }
            });
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoService
    public final BdpVideoEditor getVideoEditor(Context context, String str) {
        this.a.createVEEditor(str);
        if (!this.b) {
            try {
                this.a.initVesdk(context, str);
                this.b = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.bd.se.vi.bdp124", "inves", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return new BdpVideoEditor() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.BdpCustomVideoServiceImpl$createDelegate$1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditor
            public final int run(String str2, BdpVideoEditorListener bdpVideoEditorListener) {
                return 0;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditor
            public final void destroy() {
                this.LIZ.a.destroy();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditor
            public final boolean cancel() {
                return this.LIZ.a.cancel();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditor
            public final int prepare() {
                return this.LIZ.a.prepare();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditor
            public final boolean compile(String str2, Size size, final BdpVideoEditorListener bdpVideoEditorListener) {
                return this.LIZ.a.compile(str2, size, new IVideoEditorDepend.IVideoEditorListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.BdpCustomVideoServiceImpl$createDelegate$1$compile$1
                    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend.IVideoEditorListener
                    public final void onCompileDone() {
                        BdpVideoEditorListener bdpVideoEditorListener2 = bdpVideoEditorListener;
                        if (bdpVideoEditorListener2 != null) {
                            bdpVideoEditorListener2.onCompileDone();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend.IVideoEditorListener
                    public final void onProgress(float f) {
                        BdpVideoEditorListener bdpVideoEditorListener2 = bdpVideoEditorListener;
                        if (bdpVideoEditorListener2 != null) {
                            bdpVideoEditorListener2.onProgress(f);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend.IVideoEditorListener
                    public final void onCompileError(int i, int i2, float f, String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        BdpVideoEditorListener bdpVideoEditorListener2 = bdpVideoEditorListener;
                        if (bdpVideoEditorListener2 != null) {
                            bdpVideoEditorListener2.onCompileError(i, i2, f, msg);
                        }
                    }
                });
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditor
            public final int addAudioTrack(String str2, int i, int i2, int i3, int i4) {
                return this.LIZ.a.addAudioTrack(str2, i, i2, i3, i4);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditor
            public final int init(String[] strArr, int[] iArr, int[] iArr2, String[] strArr2, float[] fArr) {
                return this.LIZ.a.initVideoEditor(strArr, iArr, iArr2, strArr2, fArr);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditor
            public final int addImageSticker(String str2, float f, float f2, float f3, float f4) {
                IVideoEditorDepend iVideoEditorDepend = this.LIZ.a;
                Intrinsics.checkNotNull(str2);
                return iVideoEditorDepend.addImageSticker(str2, f, f2, f3, f4);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.miniapp.bdp.service.video.BdpCustomVideoServiceImpl$uploadDouyinVideo$1] */
    @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoService
    public final void uploadDouyinVideo(Activity activity, Object appInfo, Object params, final UploadDouyinVideoCallback uploadDouyinVideoCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!TmaPublishVideoSetting.publishVideoConfigOpen()) {
            if (uploadDouyinVideoCallback != null) {
                uploadDouyinVideoCallback.onFailure(3001, "tma_publish_video_config is close");
            }
        } else {
            if (params instanceof AbsUploadDouyinVideoDirectlyApiHandler.ParamParser) {
                if (appInfo instanceof AppInfo) {
                    VideoShareHelper videoShareHelper = VideoShareHelper.LIZ;
                    ?? r0 = new UploadDouyinVideoCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.BdpCustomVideoServiceImpl.uploadDouyinVideo.1
                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.UploadDouyinVideoCallback
                        public final void onCancel(String str) {
                            UploadDouyinVideoCallback uploadDouyinVideoCallback2 = uploadDouyinVideoCallback;
                            if (uploadDouyinVideoCallback2 != null) {
                                uploadDouyinVideoCallback2.onCancel(str);
                            }
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.UploadDouyinVideoCallback
                        public final void onSuccess(String str) {
                            UploadDouyinVideoCallback uploadDouyinVideoCallback2 = uploadDouyinVideoCallback;
                            if (uploadDouyinVideoCallback2 != null) {
                                uploadDouyinVideoCallback2.onSuccess(str);
                            }
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.UploadDouyinVideoCallback
                        public final void onFailure(int i, String str) {
                            UploadDouyinVideoCallback uploadDouyinVideoCallback2 = uploadDouyinVideoCallback;
                            if (uploadDouyinVideoCallback2 != null) {
                                uploadDouyinVideoCallback2.onFailure(i, str);
                            }
                        }
                    };
                    videoShareHelper.getClass();
                    VideoShareHelper.LIZLLL(activity, (AppInfo) appInfo, (AbsUploadDouyinVideoDirectlyApiHandler.ParamParser) params, r0);
                    return;
                }
                if (uploadDouyinVideoCallback == null) {
                    return;
                }
                uploadDouyinVideoCallback.onFailure(4001, "appInfo is not AppInfo");
                return;
            }
            if (uploadDouyinVideoCallback == null) {
                return;
            }
            uploadDouyinVideoCallback.onFailure(4001, "params is not ParamParser");
        }
    }
}
