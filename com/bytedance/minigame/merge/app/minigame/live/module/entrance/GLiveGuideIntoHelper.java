package com.bytedance.minigame.merge.app.minigame.live.module.entrance;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpAnimationConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLivePrepareHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.StartLiveCallback;
import com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveLottieUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.io.FileInputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS4S3300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveGuideIntoHelper {
    public static final Companion Companion = new Companion();
    public final BdpAppContext ctx;
    public volatile int mCheckShowTaskId;
    public volatile int mLiveGuideInterrupt;
    public final GameLiveServiceImpl service;

    public static final class Companion {
    }

    public final BdpAppContext getCtx() {
        return this.ctx;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    public final BdpAnimationConfig loadAnimConfig(Context context) {
        GLiveLottieUtil gLiveLottieUtil = GLiveLottieUtil.INSTANCE;
        String guideAnimImage = gLiveLottieUtil.getGuideAnimImage(this.service);
        Object guideAnim = gLiveLottieUtil.getGuideAnim(context);
        if (guideAnim instanceof File) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initMainPanel guideAnim FILE STREAM(");
            File file = (File) guideAnim;
            sb.append(file.getAbsolutePath());
            sb.append(')');
            BdpLogger.d("GLive.client.m.entrance.guide", StringBuilderCache.release(sb));
            return new BdpAnimationConfig(BdpAnimationConfig.ResMode.JSON_STREAM, new FileInputStream(file), guideAnimImage, false, BdpAnimationConfig.LifecycleListener.EMPTY, AFLambdaS364S0000000_11.get$arr$(26));
        }
        if (guideAnim instanceof String) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initMainPanel guideAnim URL(");
            sb2.append(guideAnim);
            sb2.append(')');
            BdpLogger.d("GLive.client.m.entrance.guide", StringBuilderCache.release(sb2));
            return new BdpAnimationConfig(BdpAnimationConfig.ResMode.URL, guideAnim, guideAnimImage, false, BdpAnimationConfig.LifecycleListener.EMPTY, AFLambdaS364S0000000_11.get$arr$(26));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("initMainPanel guideAnim EMPTY(");
        sb3.append(guideAnimImage);
        sb3.append(')');
        BdpLogger.d("GLive.client.m.entrance.guide", StringBuilderCache.release(sb3));
        return new BdpAnimationConfig(BdpAnimationConfig.ResMode.EMPTY, "", guideAnimImage, false, BdpAnimationConfig.LifecycleListener.EMPTY, AFLambdaS364S0000000_11.get$arr$(26));
    }

    public final void showGuideDialog(final Function2<? super Integer, ? super String, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (!this.service.isLiveAllowed$minigame_ext_live_stream_release()) {
            onResult.invoke(21101, "");
            BdpLogger.e("GLive.client.m.entrance.guide", "showGuideDialog failed:game unsupported live");
            return;
        }
        if (!this.service.isLiving() && this.mLiveGuideInterrupt < 0) {
            if (Intrinsics.areEqual(Boolean.TRUE, ((AdApiService) this.ctx.getService(AdApiService.class)).isNewUser())) {
                onResult.invoke(21103, "");
                AppBrandLogger.e("GLive.client.m.entrance.guide", "showGuideDialog failed:new user cannot show guide");
                return;
            } else {
                checkAndShowGuide(0L, new Function1<Integer, Unit>() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveGuideIntoHelper.showGuideDialog.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        int i;
                        int iIntValue = num.intValue();
                        switch (iIntValue) {
                            case 0:
                            case 3:
                                i = 0;
                                break;
                            case 1:
                                i = 21105;
                                break;
                            case 2:
                                i = 21104;
                                break;
                            case 4:
                                i = 21106;
                                break;
                            case 5:
                            case 6:
                                i = 21107;
                                break;
                            default:
                                i = 21108;
                                break;
                        }
                        Function2<Integer, String, Unit> function2 = onResult;
                        Integer numValueOf = Integer.valueOf(i);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("(live err code:");
                        sb.append(iIntValue);
                        sb.append(')');
                        function2.invoke(numValueOf, StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
        }
        onResult.invoke(21102, "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showGuideDialog failed:game is living now?");
        sb.append(this.service.isLiving());
        sb.append(" or guide is showing");
        sb.append(this.mLiveGuideInterrupt);
        BdpLogger.e("GLive.client.m.entrance.guide", StringBuilderCache.release(sb));
    }

    public GLiveGuideIntoHelper(GameLiveServiceImpl service, BdpAppContext ctx) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.service = service;
        this.ctx = ctx;
        this.mCheckShowTaskId = -1;
        this.mLiveGuideInterrupt = -1;
    }

    public final void checkAndShowGuide(long j, final Function1<? super Integer, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (this.mCheckShowTaskId != -1) {
            BdpPool.cancelTask(this.mCheckShowTaskId);
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveGuideIntoHelper$checkAndShowGuide$checkRun$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GLivePrepareHelper mPrepareHelper$minigame_ext_live_stream_release = this.this$0.getService().getMPrepareHelper$minigame_ext_live_stream_release();
                GameLiveServiceImpl service = this.this$0.getService();
                final GLiveGuideIntoHelper gLiveGuideIntoHelper = this.this$0;
                final Function1<Integer, Unit> function1 = onResult;
                mPrepareHelper$minigame_ext_live_stream_release.checkLiveSdk(new StartLiveCallback(service) { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveGuideIntoHelper$checkAndShowGuide$checkRun$1.1
                    @Override // com.bytedance.minigame.merge.app.minigame.live.module.prefix.StartLiveCallback
                    public void onResult(int i) {
                        if (i != 0) {
                            if (i == 3) {
                                GLiveVerifyHelper mVerifyHelper$minigame_ext_live_stream_release = gLiveGuideIntoHelper.getService().getMVerifyHelper$minigame_ext_live_stream_release();
                                final GLiveGuideIntoHelper gLiveGuideIntoHelper2 = gLiveGuideIntoHelper;
                                mVerifyHelper$minigame_ext_live_stream_release.fetchGameVerifiedInfo(new GLiveVerifyHelper.VerifiedInfoCallback() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveGuideIntoHelper$checkAndShowGuide$checkRun$1$1$onResult$2
                                    @Override // com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper.VerifiedInfoCallback
                                    public void onResponse(String str, String str2) {
                                        GLiveGuideIntoHelper gLiveGuideIntoHelper3 = gLiveGuideIntoHelper2;
                                        gLiveGuideIntoHelper3.showLiveGrantDialog(gLiveGuideIntoHelper3.getService().getMActivity$minigame_ext_live_stream_release(), "guide_button", str, str2, AFLambdaS364S0000000_11.get$arr$(33));
                                    }
                                });
                            }
                        } else {
                            GLiveGuideIntoHelper gLiveGuideIntoHelper3 = gLiveGuideIntoHelper;
                            gLiveGuideIntoHelper3.showLiveGrantDialog(gLiveGuideIntoHelper3.getService().getMActivity$minigame_ext_live_stream_release(), "guide_button", null, null, AFLambdaS364S0000000_11.get$arr$(32));
                        }
                        function1.invoke(Integer.valueOf(i));
                    }
                });
                this.this$0.mCheckShowTaskId = -1;
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.runnable(runnable);
        builder.delayed(j, TimeUnit.MILLISECONDS);
        builder.onIO();
        this.mCheckShowTaskId = BdpPool.execute(builder.build());
    }

    public final void showLiveGrantDialog(FragmentActivity activity, String startType, String str, String str2, Function1<? super Integer, Unit> onActed) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(startType, "startType");
        Intrinsics.checkNotNullParameter(onActed, "onActed");
        if (this.mLiveGuideInterrupt >= 0) {
            return;
        }
        synchronized (this) {
            if (this.mLiveGuideInterrupt >= 0) {
                return;
            }
            this.mLiveGuideInterrupt = UserPublishActiveness.INVALID_VALUE;
            BdpPool.runOnAsyncIfMain(new ALambdaS4S3300000_11(this, (GLiveGuideIntoHelper) startType, (String) activity, (FragmentActivity) str, str2, (String) onActed, (Function1<? super Integer, Unit>) 0));
        }
    }
}
