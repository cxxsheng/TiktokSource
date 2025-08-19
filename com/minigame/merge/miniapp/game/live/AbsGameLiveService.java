package com.minigame.merge.miniapp.game.live;

import X.C0J3S;
import android.app.Dialog;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsGameLiveService extends IGameLiveService {
    public static final C0J3S Companion = new Object() { // from class: X.0J3S
    };

    public abstract void onActivityCreate(FragmentActivity fragmentActivity, GameEngineType gameEngineType, Object obj, FrameLayout frameLayout);

    public abstract void onGamePaused(int i);

    public abstract void onGameResumed(int i);

    public abstract void onJumping2Game(IAppInfo iAppInfo);

    public abstract void onPayStateChanged(String str);

    public abstract void onTimeToCheckLive(int i);

    public abstract void operateGameLive(IApiRuntimeBase iApiRuntimeBase, IApiRuntimeBase iApiRuntimeBase2, String str, Function2<? super Integer, ? super Boolean, Unit> function2);

    public abstract void showGameLiveGuideDialog(Function2<? super Integer, ? super String, Unit> function2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsGameLiveService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final class Stub extends AbsGameLiveService {
        @Override // com.minigame.merge.miniapp.game.live.IGameLiveService
        public BdpMenuItem<BdpAppContext> getMenuItem(Context context, Dialog dialog, MenuItemStyle style) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            Intrinsics.checkNotNullParameter(style, "style");
            return null;
        }

        @Override // com.minigame.merge.miniapp.game.live.IGameLiveService
        public boolean handleUserQuit(Runnable handleRun) {
            Intrinsics.checkNotNullParameter(handleRun, "handleRun");
            return false;
        }

        @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
        public void onActivityCreate(FragmentActivity fragmentActivity, GameEngineType type, Object dora, FrameLayout layout) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(dora, "dora");
            Intrinsics.checkNotNullParameter(layout, "layout");
        }

        @Override // com.bytedance.bdp.appbase.context.service.ContextService
        public void onDestroy() {
        }

        @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
        public void onGamePaused(int i) {
        }

        @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
        public void onGameResumed(int i) {
        }

        @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
        public void onJumping2Game(IAppInfo iAppInfo) {
        }

        @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
        public void onPayStateChanged(String state) {
            Intrinsics.checkNotNullParameter(state, "state");
        }

        @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
        public void onTimeToCheckLive(int i) {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Stub(BdpAppContext context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            AppBrandLogger.d("GLive.Service.Empty", "Create Stub Impl");
        }

        @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
        public void showGameLiveGuideDialog(Function2<? super Integer, ? super String, Unit> onResult) {
            Intrinsics.checkNotNullParameter(onResult, "onResult");
            onResult.invoke(21101, "");
        }

        @Override // com.minigame.merge.miniapp.game.live.AbsGameLiveService
        public void operateGameLive(IApiRuntimeBase currentRuntime, IApiRuntimeBase callbackRuntime, String operate, Function2<? super Integer, ? super Boolean, Unit> onResult) {
            Intrinsics.checkNotNullParameter(currentRuntime, "currentRuntime");
            Intrinsics.checkNotNullParameter(callbackRuntime, "callbackRuntime");
            Intrinsics.checkNotNullParameter(operate, "operate");
            Intrinsics.checkNotNullParameter(onResult, "onResult");
            onResult.invoke(21101, Boolean.FALSE);
        }
    }
}
