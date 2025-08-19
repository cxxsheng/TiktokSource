package com.minigame.merge.miniapp.game.live;

import X.C0J3Y;
import android.app.Dialog;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class IGameLiveServiceV2 extends ContextService<BdpAppContext> {
    public static final C0J3Y Companion = new Object() { // from class: X.0J3Y
    };

    public abstract BdpMenuItem<BdpAppContext> getMenuItem(Dialog dialog, MenuItemStyle menuItemStyle);

    public abstract void onFirstPaint();

    public abstract boolean shouldUseNewGameLiveService();

    public abstract void showGameLiveGuidePanel(Function1<? super Integer, Unit> function1);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IGameLiveServiceV2(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
