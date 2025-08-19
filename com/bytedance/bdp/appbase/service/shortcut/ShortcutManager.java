package com.bytedance.bdp.appbase.service.shortcut;

import X.C0HFK;
import android.app.Dialog;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutEntity;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.bdp.appbase.service.shortcut.ShortcutManager;
import com.bytedance.bdp.appbase.service.shortcut.entity.ResultType;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ShortcutManager {
    public final BdpAppContext LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public final String LIZLLL;
    public final AtomicInteger LJ;
    public Dialog LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public volatile ShortcutEntity LJIIIIZZ;

    public static ShortcutResultCallback.ShortcutError LIZ(ResultType resultType) {
        switch (C0HFK.LIZ[resultType.ordinal()]) {
            case 1:
            case 2:
                return ShortcutResultCallback.ShortcutError.PERMISSION_DENY;
            case 3:
                return ShortcutResultCallback.ShortcutError.DEVICE_UNSUPPORTED;
            case 4:
                return ShortcutResultCallback.ShortcutError.FEATURE_UNSUPPORTED;
            case 5:
                return ShortcutResultCallback.ShortcutError.TIMEOUT;
            case 6:
                return ShortcutResultCallback.ShortcutError.USER_CANCEL;
            case 7:
                return ShortcutResultCallback.ShortcutError.PROCESS_FINISH;
            default:
                return ShortcutResultCallback.ShortcutError.FAIL;
        }
    }

    public ShortcutManager(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = "ShortcutManager";
        this.LIZLLL = "bdp_shortcut#";
        this.LJ = new AtomicInteger();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS841S0100000_10(this, 32));
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS841S0100000_10(this, 33));
        ((ForeBackgroundService) context.getService(ForeBackgroundService.class)).registerForeBackgroundListener(new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: X.0HFe
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public final void onBackground() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.LIZ.LIZIZ, "onBackground");
                }
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public final void onForeground() {
                ShortcutManager shortcutManager = this.LIZ;
                if (shortcutManager.LIZJ) {
                    shortcutManager.LIZJ = false;
                    ShortcutService shortcutService = (ShortcutService) shortcutManager.LIZ.getService(ShortcutService.class);
                    ShortcutEntity shortcutEntity = shortcutManager.LJIIIIZZ;
                    if (shortcutEntity != null) {
                        shortcutService.addShortcut(new ShortcutRequest(4, shortcutEntity), null, false);
                        shortcutManager.LJIIIIZZ = null;
                    }
                }
            }
        });
    }
}
