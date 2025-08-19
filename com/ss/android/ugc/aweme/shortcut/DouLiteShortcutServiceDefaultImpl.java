package com.ss.android.ugc.aweme.shortcut;

import X.C1254850ieO;
import X.InterfaceC1252720iax;
import android.app.Activity;
import com.ss.android.ugc.aweme.familiar.shortcut.IDouLiteShortcutService;
import java.util.List;

/* loaded from: classes21.dex */
public final class DouLiteShortcutServiceDefaultImpl implements IDouLiteShortcutService {
    public static volatile DouLiteShortcutServiceDefaultImpl LIZ;

    public static DouLiteShortcutServiceDefaultImpl LIZJ() {
        if (LIZ == null) {
            synchronized (DouLiteShortcutServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new DouLiteShortcutServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.shortcut.IDouLiteShortcutService
    public final void LIZ() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ieO] */
    @Override // com.ss.android.ugc.aweme.familiar.shortcut.IDouLiteShortcutService
    public final C1254850ieO LIZIZ() {
        return new InterfaceC1252720iax() { // from class: X.0ieO
            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZJ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZLLL(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final String getName() {
                return "DouLiteShortcutBizLaunchModeInfoGetter";
            }
        };
    }
}
