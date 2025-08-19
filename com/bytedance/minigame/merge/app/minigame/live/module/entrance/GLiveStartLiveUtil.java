package com.bytedance.minigame.merge.app.minigame.live.module.entrance;

import X.C496360JRv;
import android.app.Dialog;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.StartLiveCallback;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS43S1300000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveStartLiveUtil {
    public static final GLiveStartLiveUtil INSTANCE = new GLiveStartLiveUtil();

    public final void tryOpenLive(GameLiveServiceImpl service, String startType, boolean z, Runnable runnable, Function1<? super Integer, Unit> onOpenLiveResult) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(startType, "startType");
        Intrinsics.checkNotNullParameter(onOpenLiveResult, "onOpenLiveResult");
        Dialog loadingDialog = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getLoadingDialog(service.getMActivity$minigame_ext_live_stream_release(), C496360JRv.LJIIJJI(R.string.__res_0x7f1158c4));
        if (loadingDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(loadingDialog);
        }
        service.getMPrepareHelper$minigame_ext_live_stream_release().checkLiveWithRequestMicPermission(new StartLiveCallback(loadingDialog, runnable, startType, onOpenLiveResult, z) { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveStartLiveUtil.tryOpenLive.1
            public final /* synthetic */ boolean $fromVerified;
            public final /* synthetic */ Dialog $loading;
            public final /* synthetic */ Function1<Integer, Unit> $onOpenLiveResult;
            public final /* synthetic */ Runnable $onUIEnd;
            public final /* synthetic */ String $startType;

            @Override // com.bytedance.minigame.merge.app.minigame.live.module.prefix.StartLiveCallback
            public void onResult(int i) {
                if (i != 0) {
                    if (i != 2) {
                        if (i == 3 && !this.$fromVerified) {
                            GLiveVerifyHelper mVerifyHelper$minigame_ext_live_stream_release = this.$service.getMVerifyHelper$minigame_ext_live_stream_release();
                            final Dialog dialog = this.$loading;
                            final GameLiveServiceImpl gameLiveServiceImpl = this.$service;
                            final String str = this.$startType;
                            final Runnable runnable2 = this.$onUIEnd;
                            final Function1<Integer, Unit> function1 = this.$onOpenLiveResult;
                            mVerifyHelper$minigame_ext_live_stream_release.fetchGameVerifiedInfo(new GLiveVerifyHelper.VerifiedInfoCallback() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveStartLiveUtil$tryOpenLive$1$onResult$1
                                @Override // com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper.VerifiedInfoCallback
                                public void onResponse(String str2, String str3) {
                                    Dialog dialog2 = dialog;
                                    if (dialog2 != null) {
                                        dialog2.dismiss();
                                    }
                                    GLiveStartLiveUtil.INSTANCE.toVerify(gameLiveServiceImpl, str, str2, str3, runnable2, function1);
                                }
                            });
                            return;
                        }
                    } else {
                        this.$service.getMVerifyHelper$minigame_ext_live_stream_release().triggerHostLogin(new ALambdaS842S0100000_11(this.$onUIEnd, 319));
                    }
                    Dialog dialog2 = this.$loading;
                    if (dialog2 != null) {
                        dialog2.dismiss();
                    }
                    super.onResult(i);
                    this.$onOpenLiveResult.invoke(Integer.valueOf(i));
                    return;
                }
                this.$loading.dismiss();
                Runnable runnable3 = this.$onUIEnd;
                if (runnable3 != null) {
                    runnable3.run();
                }
                this.$service.startLive(this.$startType, null, this.$onOpenLiveResult);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(this.$service);
                this.$loading = loadingDialog;
                this.$onUIEnd = runnable;
                this.$startType = startType;
                this.$onOpenLiveResult = onOpenLiveResult;
                this.$fromVerified = z;
            }
        });
    }

    public final void toVerify(GameLiveServiceImpl gameLiveServiceImpl, String str, String str2, String str3, Runnable runnable, Function1<? super Integer, Unit> function1) {
        if (str2 != null && !TextUtils.isEmpty(str2) && str3 != null && !TextUtils.isEmpty(str3)) {
            if (runnable != null) {
                runnable.run();
            }
            gameLiveServiceImpl.getMGuideIntoHelper$minigame_ext_live_stream_release().showLiveGrantDialog(gameLiveServiceImpl.getMActivity$minigame_ext_live_stream_release(), str, str2, str3, function1);
            return;
        }
        gameLiveServiceImpl.getMVerifyHelper$minigame_ext_live_stream_release().openUserVerify(false, new ALambdaS43S1300000_11(gameLiveServiceImpl, (GameLiveServiceImpl) function1, (Function1<? super Integer, Unit>) str, (String) runnable, (Runnable) 1));
    }
}
