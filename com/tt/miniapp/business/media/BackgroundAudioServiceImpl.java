package com.tt.miniapp.business.media;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpBackgroundAudioState;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.audio.background.BgAudioModel;
import com.tt.miniapp.audio.background.BgAudioState;
import com.tt.miniapphost.entity.ApiErrorInfoEntity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BackgroundAudioServiceImpl extends BackgroundAudioService {
    public final Lazy mBgAudioManagerClient$delegate;
    public String shareMode;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    private final BgAudioManagerClient getMBgAudioManagerClient() {
        return (BgAudioManagerClient) this.mBgAudioManagerClient$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService
    public boolean bgAudioNeedKeepAliveCommand() {
        return getMBgAudioManagerClient().bgAudioNeedKeepAliveCommand();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService
    public void pauseBgAudio() {
        getMBgAudioManagerClient().pause(null);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService
    public void playBgAudio() {
        getMBgAudioManagerClient().play(new BgAudioManagerClient.TaskListener() { // from class: com.tt.miniapp.business.media.BackgroundAudioServiceImpl.playBgAudio.1
            @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.TaskListener
            public void onDevelopFail(String str, Throwable th) {
            }

            @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.TaskListener
            public void onFail(String str, Throwable th) {
            }

            @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.TaskListener
            public void onSuccess() {
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService
    public BdpBackgroundAudioState getBackgroundAudioState() {
        BgAudioState audioState = getMBgAudioManagerClient().getAudioState();
        if (audioState != null) {
            return new BdpBackgroundAudioState(audioState.paused, audioState.currentTime, audioState.duration, audioState.buffered, audioState.volume);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundAudioServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mBgAudioManagerClient$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS560S0200000_35(context, this, 69));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService
    public void obtainManager(String str, final BackgroundAudioService.ResultCallback<Integer> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.shareMode = str;
        getMBgAudioManagerClient().obtainManager(new BgAudioManagerClient.IBindCallback() { // from class: com.tt.miniapp.business.media.BackgroundAudioServiceImpl.obtainManager.1
            @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.IBindCallback
            public final void onBind(int i) {
                if (i != -1) {
                    callback.onSucceed(Integer.valueOf(i));
                } else {
                    callback.onFailed(BackgroundAudioService.Companion.getCAUSE_INTERNAL_ERROR(), "Failed to obtain manager.");
                }
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService
    public void setBackgroundAudioState(String jsonParams, final BackgroundAudioService.ResultLessCallback callback) {
        Intrinsics.checkNotNullParameter(jsonParams, "jsonParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BgAudioModel bgAudioModel = BgAudioModel.parse(getAppContext(), jsonParams, new ApiErrorInfoEntity());
        if (bgAudioModel == null) {
            callback.onFailed(BackgroundAudioService.Companion.getCAUSE_INTERNAL_ERROR(), "Failed to parse state info");
        } else {
            bgAudioModel.shareMode = this.shareMode;
            getMBgAudioManagerClient().setAudioModel(bgAudioModel, new BgAudioManagerClient.TaskListener() { // from class: com.tt.miniapp.business.media.BackgroundAudioServiceImpl.setBackgroundAudioState.1
                @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.TaskListener
                public void onSuccess() {
                    callback.onSucceed();
                }

                @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.TaskListener
                public void onDevelopFail(String str, Throwable th) {
                    BackgroundAudioService.ResultLessCallback resultLessCallback = callback;
                    int cause_developer_error = BackgroundAudioService.Companion.getCAUSE_DEVELOPER_ERROR();
                    if (str == null) {
                        str = "";
                    }
                    resultLessCallback.onFailed(cause_developer_error, str);
                }

                @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.TaskListener
                public void onFail(String str, Throwable th) {
                    BackgroundAudioService.ResultLessCallback resultLessCallback = callback;
                    int cause_internal_error = BackgroundAudioService.Companion.getCAUSE_INTERNAL_ERROR();
                    if (str == null) {
                        str = "";
                    }
                    resultLessCallback.onFailed(cause_internal_error, str);
                }
            });
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService
    public void operateBackgroundAudio(int i, final BackgroundAudioService.ResultLessCallback callback, Object... args) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(args, "args");
        BgAudioManagerClient.TaskListener taskListener = new BgAudioManagerClient.TaskListener() { // from class: com.tt.miniapp.business.media.BackgroundAudioServiceImpl$operateBackgroundAudio$taskListener$1
            @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.TaskListener
            public void onSuccess() {
                callback.onSucceed();
            }

            @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.TaskListener
            public void onDevelopFail(String str, Throwable th) {
                BackgroundAudioService.ResultLessCallback resultLessCallback = callback;
                int cause_developer_error = BackgroundAudioService.Companion.getCAUSE_DEVELOPER_ERROR();
                if (str == null) {
                    str = "";
                }
                resultLessCallback.onFailed(cause_developer_error, str);
            }

            @Override // com.tt.miniapp.audio.background.BgAudioManagerClient.TaskListener
            public void onFail(String str, Throwable th) {
                BackgroundAudioService.ResultLessCallback resultLessCallback = callback;
                int cause_internal_error = BackgroundAudioService.Companion.getCAUSE_INTERNAL_ERROR();
                if (str == null) {
                    str = "";
                }
                resultLessCallback.onFailed(cause_internal_error, str);
            }
        };
        BackgroundAudioService.Companion companion = BackgroundAudioService.Companion;
        if (i == companion.getCOMMAND_PLAY()) {
            getMBgAudioManagerClient().play(taskListener);
            return;
        }
        if (i == companion.getCOMMAND_PAUSE()) {
            getMBgAudioManagerClient().pause(taskListener);
            return;
        }
        if (i == companion.getCOMMAND_STOP()) {
            getMBgAudioManagerClient().stop(taskListener);
            return;
        }
        if (i == companion.getCOMMAND_SEEK()) {
            BgAudioManagerClient mBgAudioManagerClient = getMBgAudioManagerClient();
            int iIntValue = 0;
            if (args.length != 0) {
                Object obj = args[0];
                if (obj instanceof Integer) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            mBgAudioManagerClient.seek(iIntValue, taskListener);
            return;
        }
        int cause_unknown_command = companion.getCAUSE_UNKNOWN_COMMAND();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unknown command ");
        sb.append(i);
        callback.onFailed(cause_unknown_command, StringBuilderCache.release(sb));
    }
}
