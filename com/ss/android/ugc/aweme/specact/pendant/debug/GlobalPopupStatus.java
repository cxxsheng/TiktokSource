package com.ss.android.ugc.aweme.specact.pendant.debug;

import X.C1FR2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider;
import com.ss.android.ugc.aweme.specact.f2.utils.MainState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes47.dex */
public final class GlobalPopupStatus implements UgDebugTextButtonViewProvider {
    public static volatile GlobalPopupStatus LIZ;

    public static GlobalPopupStatus LIZ() {
        if (LIZ == null) {
            synchronized (GlobalPopupStatus.class) {
                if (LIZ == null) {
                    LIZ = new GlobalPopupStatus();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String btnText() {
        return "清除全部频控";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String debugTitle() {
        return "上次全局弹窗状态";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String entry() {
        return "global_popup";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final Function0<Unit> btnClickAction() {
        return AFLambdaS322S0000000_24.get$arr$(638);
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String infoText() {
        String strRelease;
        MainState mainState = C1FR2.LIZ;
        String desc = C1FR2.LIZ.getDesc();
        int id = C1FR2.LIZ.getId();
        if (id > MainState.IN_XY_LIMIT.getId() && id != MainState.LYNX_POPUP_SHOW_SUCCESS.getId()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('\n');
            sb.append(C1FR2.LIZIZ.getDesc());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(desc);
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }
}
