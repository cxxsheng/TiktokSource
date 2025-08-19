package com.minigame.merge.miniapp.game.live;

import X.C0J46;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class IGameLiveService extends ContextService<BdpAppContext> {
    public static final C0J46 Companion = new Object() { // from class: X.0J46
    };

    public abstract BdpMenuItem<BdpAppContext> getMenuItem(Context context, Dialog dialog, MenuItemStyle menuItemStyle);

    public abstract boolean handleUserQuit(Runnable runnable);

    public static final class GameLiveStub extends IGameLiveService {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GameLiveStub(BdpAppContext ctx) {
            super(ctx);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IGameLiveService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
