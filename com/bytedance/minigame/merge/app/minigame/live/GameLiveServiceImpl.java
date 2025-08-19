package com.bytedance.minigame.merge.app.minigame.live;

import android.app.Dialog;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.module.custom.GLiveGameConfigHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.custom.GLiveGameCustomHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveConfigHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveGuideIntoHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveMenuItem;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveSpHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveSwitchUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveDataHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveStreamHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveUIHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLivePrepareHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.StartLiveCallback;
import com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.minigame.merge.miniapp.game.live.AbsGameLiveService;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS156S0101000_11;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS81S1300000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GameLiveServiceImpl extends AbsGameLiveService {
    public static final Companion Companion = new Companion();
    public volatile boolean isLiveAllowed;
    public FragmentActivity mActivity;
    public final Lazy mCfgHelper$delegate;
    public final Lazy mDataHelper$delegate;
    public final Lazy mGameConfigHelper$delegate;
    public final Lazy mGameCustomHelper$delegate;
    public final Lazy mGuideIntoHelper$delegate;
    public final Lazy mGuideQuitHelper$delegate;
    public volatile IAppInfo mJumping2Game;
    public FrameLayout mLayout;
    public volatile TimeMeter mLiveStartTs;
    public String mLiveStartType;
    public GLiveMenuItem mMenuItem;
    public int mPendingCheckLive;
    public final Lazy mPrepareHelper$delegate;
    public final Lazy mSpHelper$delegate;
    public GLiveStreamHelper mStreamHelper;
    public boolean mSuffixMetaReady;
    public volatile boolean mTriggerAutoLived;
    public final Lazy mUIHelper$delegate;
    public final Lazy mVerifyHelper$delegate;

    public static final class Companion {
    }

    public final IAppInfo getMJumping2Game$minigame_ext_live_stream_release() {
        return this.mJumping2Game;
    }

    public final GLiveMenuItem getMMenuItem$minigame_ext_live_stream_release() {
        return this.mMenuItem;
    }

    public final GLiveStreamHelper getMStreamHelper$minigame_ext_live_stream_release() {
        return this.mStreamHelper;
    }

    public final boolean isLiveAllowed$minigame_ext_live_stream_release() {
        return this.isLiveAllowed;
    }

    public final boolean isLiving() {
        if (this.mLiveStartTs != null) {
            return true;
        }
        return false;
    }

    public final FragmentActivity getMActivity$minigame_ext_live_stream_release() {
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null) {
            return fragmentActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
        return null;
    }

    public final GLiveConfigHelper getMCfgHelper$minigame_ext_live_stream_release() {
        return (GLiveConfigHelper) this.mCfgHelper$delegate.getValue();
    }

    public final GLiveDataHelper getMDataHelper$minigame_ext_live_stream_release() {
        return (GLiveDataHelper) this.mDataHelper$delegate.getValue();
    }

    public final GLiveGameConfigHelper getMGameConfigHelper$minigame_ext_live_stream_release() {
        return (GLiveGameConfigHelper) this.mGameConfigHelper$delegate.getValue();
    }

    public final GLiveGameCustomHelper getMGameCustomHelper$minigame_ext_live_stream_release() {
        return (GLiveGameCustomHelper) this.mGameCustomHelper$delegate.getValue();
    }

    public final GLiveGuideIntoHelper getMGuideIntoHelper$minigame_ext_live_stream_release() {
        return (GLiveGuideIntoHelper) this.mGuideIntoHelper$delegate.getValue();
    }

    public final GLiveGuideQuitHelper getMGuideQuitHelper$minigame_ext_live_stream_release() {
        return (GLiveGuideQuitHelper) this.mGuideQuitHelper$delegate.getValue();
    }

    public final FrameLayout getMLayout$minigame_ext_live_stream_release() {
        FrameLayout frameLayout = this.mLayout;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLayout");
        return null;
    }

    public final GLivePrepareHelper getMPrepareHelper$minigame_ext_live_stream_release() {
        return (GLivePrepareHelper) this.mPrepareHelper$delegate.getValue();
    }

    public final GLiveSpHelper getMSpHelper$minigame_ext_live_stream_release() {
        return (GLiveSpHelper) this.mSpHelper$delegate.getValue();
    }

    public final GLiveUIHelper getMUIHelper$minigame_ext_live_stream_release() {
        return (GLiveUIHelper) this.mUIHelper$delegate.getValue();
    }

    public final GLiveVerifyHelper getMVerifyHelper$minigame_ext_live_stream_release() {
        return (GLiveVerifyHelper) this.mVerifyHelper$delegate.getValue();
    }

    public final void triggerAutoLive() {
        if (!this.mTriggerAutoLived && !isLiving()) {
            this.mTriggerAutoLived = true;
            getMPrepareHelper$minigame_ext_live_stream_release().checkLiveWithMicPermission(new StartLiveCallback() { // from class: com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl.triggerAutoLive.1
                @Override // com.bytedance.minigame.merge.app.minigame.live.module.prefix.StartLiveCallback
                public void onSuccess() {
                    super.onSuccess();
                    GameLiveServiceImpl.this.startLive("auto_live", null, AFLambdaS364S0000000_11.get$arr$(31));
                }

                {
                    super(GameLiveServiceImpl.this);
                }
            });
        }
    }

    private final boolean lazyLoadLiveStream() {
        JSONObject settingJson;
        JSONObject jSONObjectOptJSONObject;
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService == null || (settingJson = bdpHostSettingService.getSettingJson("mg_host_ab_config")) == null || (jSONObjectOptJSONObject = settingJson.optJSONObject("game_live_memory_opt")) == null) {
            return false;
        }
        return jSONObjectOptJSONObject.optBoolean("lazy_load", false);
    }

    public final void setLiveAllowed$minigame_ext_live_stream_release(boolean z) {
        this.isLiveAllowed = z;
    }

    public final void setMJumping2Game$minigame_ext_live_stream_release(IAppInfo iAppInfo) {
        this.mJumping2Game = iAppInfo;
    }

    public final void setMMenuItem$minigame_ext_live_stream_release(GLiveMenuItem gLiveMenuItem) {
        this.mMenuItem = gLiveMenuItem;
    }

    public final void setMStreamHelper$minigame_ext_live_stream_release(GLiveStreamHelper gLiveStreamHelper) {
        this.mStreamHelper = gLiveStreamHelper;
    }

    public final void setMActivity$minigame_ext_live_stream_release(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<set-?>");
        this.mActivity = fragmentActivity;
    }

    public final void setMLayout$minigame_ext_live_stream_release(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.mLayout = frameLayout;
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
    public void showGameLiveGuideDialog(Function2<? super Integer, ? super String, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        getMGuideIntoHelper$minigame_ext_live_stream_release().showGuideDialog(onResult);
    }

    @Override // com.minigame.merge.miniapp.game.live.IGameLiveService
    public boolean handleUserQuit(Runnable handleRun) {
        Intrinsics.checkNotNullParameter(handleRun, "handleRun");
        if (this.isLiveAllowed && isLiving()) {
            return getMGuideQuitHelper$minigame_ext_live_stream_release().handleUserQuit(handleRun);
        }
        return false;
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
    public void onGamePaused(int i) {
        boolean z;
        if (!this.isLiveAllowed) {
            return;
        }
        if (this.mJumping2Game == null) {
            getMDataHelper$minigame_ext_live_stream_release().onBackground(i);
        }
        GLiveStreamHelper gLiveStreamHelper = this.mStreamHelper;
        if (gLiveStreamHelper != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            gLiveStreamHelper.onBackground(z);
        }
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
    public void onJumping2Game(IAppInfo iAppInfo) {
        if (this.isLiveAllowed && isLiving()) {
            this.mJumping2Game = iAppInfo;
            if (iAppInfo == null) {
                return;
            }
            getMDataHelper$minigame_ext_live_stream_release().onJumping2Game(iAppInfo);
        }
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
    public void onPayStateChanged(String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.isLiveAllowed && isLiving()) {
            getMDataHelper$minigame_ext_live_stream_release().onPayStateChanged(state);
        }
    }

    public final void stopLive(String endType) {
        Intrinsics.checkNotNullParameter(endType, "endType");
        stopLive(endType, AFLambdaS307S0000000_11.get$arr$(273));
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
    public void onGameResumed(int i) {
        boolean z;
        if (!this.isLiveAllowed) {
            return;
        }
        if (this.mJumping2Game != null) {
            this.mJumping2Game = null;
            getMDataHelper$minigame_ext_live_stream_release().onJumping2Game(null);
        } else {
            getMDataHelper$minigame_ext_live_stream_release().onForeground(i);
        }
        GLiveStreamHelper gLiveStreamHelper = this.mStreamHelper;
        if (gLiveStreamHelper != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            gLiveStreamHelper.onForeground(z);
        }
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
    public void onTimeToCheckLive(int i) {
        synchronized (this) {
            this.mPendingCheckLive = i;
            if (!this.mSuffixMetaReady) {
                return;
            }
            if (this.isLiveAllowed && !isLiving()) {
                BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS156S0101000_11(this, i, 8));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameLiveServiceImpl(BdpAppContext ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.mCfgHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 316));
        this.mGameConfigHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(272));
        this.mGameCustomHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(this, ctx, 55));
        this.mSpHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(this, ctx, 59));
        this.mGuideIntoHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(this, ctx, 56));
        this.mPrepareHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(this, ctx, 58));
        this.mVerifyHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(this, ctx, 61));
        this.mUIHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(this, ctx, 60));
        this.mDataHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(this, ctx, 54));
        this.mGuideQuitHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(this, ctx, 57));
        this.mLiveStartType = "auto_live";
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        super.stateChanged(source, event);
        if (event == Lifecycle.Event.ON_PAUSE) {
            getMUIHelper$minigame_ext_live_stream_release().onBackground();
        } else {
            if (event != Lifecycle.Event.ON_RESUME) {
                return;
            }
            getMUIHelper$minigame_ext_live_stream_release().onForeground();
        }
    }

    public final void stopLive(String endType, Function0<Unit> onActed) {
        Intrinsics.checkNotNullParameter(endType, "endType");
        Intrinsics.checkNotNullParameter(onActed, "onActed");
        if (!isLiving()) {
            onActed.invoke();
        } else {
            BdpPool.runOnAsyncIfMain(new ALambdaS140S1200000_11(this, (GameLiveServiceImpl) onActed, (Function0<Unit>) endType, (String) 7));
        }
    }

    @Override // com.minigame.merge.miniapp.game.live.IGameLiveService
    public BdpMenuItem<BdpAppContext> getMenuItem(Context context, Dialog dialog, MenuItemStyle style) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(style, "style");
        GLiveMenuItem gLiveMenuItem = this.mMenuItem;
        if (gLiveMenuItem != null) {
            return gLiveMenuItem;
        }
        GLiveMenuItem gLiveMenuItem2 = new GLiveMenuItem(this, context, style, dialog);
        this.mMenuItem = gLiveMenuItem2;
        return gLiveMenuItem2;
    }

    public final void startLive(String type, Boolean bool, Function1<? super Integer, Unit> onActed) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(onActed, "onActed");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLive:");
        sb.append(isLiving());
        BdpLogger.i("GLive.client.service", StringBuilderCache.release(sb));
        if (isLiving()) {
            onActed.invoke(0);
        } else {
            BdpPool.runOnAsyncIfMain(new ALambdaS81S1300000_11(this, (GameLiveServiceImpl) onActed, (Function1<? super Integer, Unit>) type, (String) bool, (Boolean) 1));
        }
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
    public void operateGameLive(IApiRuntimeBase currentRuntime, IApiRuntimeBase callbackRuntime, String operate, Function2<? super Integer, ? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(currentRuntime, "currentRuntime");
        Intrinsics.checkNotNullParameter(callbackRuntime, "callbackRuntime");
        Intrinsics.checkNotNullParameter(operate, "operate");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        getMGameCustomHelper$minigame_ext_live_stream_release().operateGameLive(currentRuntime, callbackRuntime, operate, onResult);
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
    public void onActivityCreate(FragmentActivity fragmentActivity, GameEngineType type, Object dora, FrameLayout layout) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(dora, "dora");
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (fragmentActivity != null) {
            setMActivity$minigame_ext_live_stream_release(fragmentActivity);
        }
        setMLayout$minigame_ext_live_stream_release(layout);
        if (!lazyLoadLiveStream()) {
            this.mStreamHelper = new GLiveStreamHelper(this, type, dora, getAppContext());
        }
        GLiveSwitchUtil.INSTANCE.subscribeSwitchState(this, new ALambdaS234S0300000_11(this, type, dora, 6));
    }
}
