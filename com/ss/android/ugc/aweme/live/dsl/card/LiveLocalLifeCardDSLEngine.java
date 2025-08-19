package com.ss.android.ugc.aweme.live.dsl.card;

import X.AbstractC1510460pIf;
import X.C01JS;
import X.C1511560pKR;
import X.C2321491FnE;
import X.C2342311Gfi;
import X.C2342931Ggi;
import X.C2343671Ghu;
import X.InterfaceC1511520pKN;
import android.content.Context;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.dsl.LiveLifeEngineHelper;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLifeDSLEngine;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLiveDSLSourceProvider;
import com.ss.android.ugc.aweme.live.settings.DebugLynxTool;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LiveLocalLifeCardDSLEngine {
    public final String LIZ;
    public C2321491FnE LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public WeakReference<C2342931Ggi> LJIIIIZZ;
    public InterfaceC1511520pKN LJIIIZ;
    public String LJIIJ;

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("engine released ");
        sb.append(this.LIZ);
        ALog.i("LiveLocalLifeCardDSLEngine", StringBuilderCache.release(sb));
        if (!C01JS.LIZ()) {
            return;
        }
        C2321491FnE c2321491FnE = this.LIZIZ;
        if (c2321491FnE != null) {
            c2321491FnE.LIZLLL();
        }
        this.LIZLLL = false;
        this.LJIIIIZZ = null;
    }

    public final void LIZIZ(AbstractC1510460pIf actionJsb) {
        C2321491FnE c2321491FnE;
        Intrinsics.checkNotNullParameter(actionJsb, "actionJsb");
        if (C01JS.LIZ() && this.LIZLLL && (c2321491FnE = this.LIZIZ) != null) {
            c2321491FnE.LIZJ(actionJsb);
        }
    }

    public LiveLocalLifeCardDSLEngine(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(329));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 385));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 384));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 383));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 386));
        this.LJIIJ = LiveLocalLiveDSLSourceProvider.LIZJ();
    }

    public final void LIZ(Context context) {
        String strLJIIJJI;
        if (C01JS.LIZ() && context != null && !this.LIZLLL) {
            C2321491FnE c2321491FnE = new C2321491FnE(6, context, this.LIZ);
            this.LIZIZ = c2321491FnE;
            c2321491FnE.setListener((C1511560pKR) this.LJ.getValue());
            C2321491FnE c2321491FnE2 = this.LIZIZ;
            if (c2321491FnE2 != null) {
                Lazy lazy = DebugLynxTool.LIZ;
                C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
                if (c2343671Ghu != null) {
                    strLJIIJJI = c2343671Ghu.LJIIJJI();
                } else {
                    strLJIIJJI = null;
                }
                if (strLJIIJJI == null || strLJIIJJI.length() == 0) {
                    strLJIIJJI = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_processor%2Ftemplate.js&dynamic=1&bdhm_bid=live_local_life_shelf_components&bdhm_pid=expound_card_data_processor&module_name=expound_card_data_processor";
                }
                C2321491FnE.LIZ(c2321491FnE2, C2342311Gfi.LIZ(strLJIIJJI), null, 0, 6);
            }
        }
    }

    public final void LIZLLL(String name, List<? extends Object> list) {
        C2321491FnE c2321491FnE;
        Intrinsics.checkNotNullParameter(name, "name");
        if (!C01JS.LIZ()) {
            return;
        }
        this.LIZJ.getValue().getClass();
        if (!LiveLifeEngineHelper.LIZIZ(-30)) {
            return;
        }
        boolean z = LiveLocalLifeDSLEngine.LIZ;
        if (!LiveLocalLifeDSLEngine.LIZ) {
            ALog.e("LiveLocalLifeDSLEngine", "尚未初始化DSL模块");
        } else if (this.LIZLLL && (c2321491FnE = this.LIZIZ) != null) {
            c2321491FnE.onEvent(name, list);
        }
    }
}
