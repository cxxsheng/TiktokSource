package com.bytedance.locallife.live.dsl.card;

import X.AbstractC1511000pJX;
import X.C1511550pKQ;
import X.C1FAI;
import X.C2321541FnJ;
import X.C2342301Gfh;
import X.C2342941Ggj;
import X.C2343681Ghv;
import X.C5830028z;
import X.InterfaceC1511510pKM;
import X.InterfaceC1912620zlJ;
import android.content.Context;
import com.bytedance.locallife.live.dsl.LiveLifeEngineHelper;
import com.bytedance.locallife.live.dsl.LiveLocalLifeDSLEngine;
import com.bytedance.locallife.live.settings.DebugLynxTool;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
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
    public C2321541FnJ LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public WeakReference<C2342941Ggj> LJIIIIZZ;
    public InterfaceC1511510pKM LJIIIZ;
    public String LJIIJ;

    public final void LIZJ() {
        InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("engine released ");
        sb.append(this.LIZ);
        interfaceC1912620zlJLJ.i("LiveLocalLifeCardDSLEngine", StringBuilderCache.release(sb));
        if (!C5830028z.LIZ()) {
            return;
        }
        C2321541FnJ c2321541FnJ = this.LIZIZ;
        if (c2321541FnJ != null) {
            c2321541FnJ.LIZLLL();
        }
        this.LIZLLL = false;
        this.LJIIIIZZ = null;
    }

    public final void LIZIZ(AbstractC1511000pJX actionJsb) {
        C2321541FnJ c2321541FnJ;
        Intrinsics.checkNotNullParameter(actionJsb, "actionJsb");
        if (C5830028z.LIZ() && this.LIZLLL && (c2321541FnJ = this.LIZIZ) != null) {
            c2321541FnJ.LIZJ(actionJsb);
        }
    }

    public LiveLocalLifeCardDSLEngine(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(188));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 242));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 241));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, ReportExperiment.MASK_REPORT));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 243));
        this.LJIIJ = C1FAI.LIZJ();
    }

    public final void LIZ(Context context) {
        String strLIZ;
        String strLJIIJJI;
        if (C5830028z.LIZ() && context != null && !this.LIZLLL) {
            C2321541FnJ c2321541FnJ = new C2321541FnJ(6, context, this.LIZ);
            this.LIZIZ = c2321541FnJ;
            c2321541FnJ.setListener((C1511550pKQ) this.LJ.getValue());
            C2321541FnJ c2321541FnJ2 = this.LIZIZ;
            if (c2321541FnJ2 != null) {
                String str = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_processor%2Ftemplate.js&dynamic=1&bdhm_bid=live_local_life_shelf_components&bdhm_pid=expound_card_data_processor&module_name=expound_card_data_processor";
                if (DebugLynxTool.LIZIZ()) {
                    strLIZ = C2342301Gfh.LIZ(DebugLynxTool.LIZ("aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_processor%2Ftemplate.js&dynamic=1&bdhm_bid=live_local_life_shelf_components&bdhm_pid=expound_card_data_processor&module_name=expound_card_data_processor"));
                } else {
                    C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
                    if (c2343681GhvLJFF != null && (strLJIIJJI = c2343681GhvLJFF.LJIIJJI()) != null && strLJIIJJI.length() != 0) {
                        str = strLJIIJJI;
                    }
                    strLIZ = C2342301Gfh.LIZ(str);
                }
                C2321541FnJ.LIZ(c2321541FnJ2, strLIZ, null, 0, 6);
            }
        }
    }

    public final void LIZLLL(String name, List<? extends Object> list) {
        C2321541FnJ c2321541FnJ;
        Intrinsics.checkNotNullParameter(name, "name");
        if (!C5830028z.LIZ()) {
            return;
        }
        this.LIZJ.getValue().getClass();
        if (!LiveLifeEngineHelper.LIZIZ(-30)) {
            return;
        }
        boolean z = LiveLocalLifeDSLEngine.LIZ;
        if (!LiveLocalLifeDSLEngine.LIZ) {
            LiveLifeSaaSUtil.LJ().e("LiveLocalLifeDSLEngine", "尚未初始化DSL模块");
            if (!((Boolean) LiveLifeSaaSUtil.LIZJ.getValue()).booleanValue()) {
            } else {
                throw new IllegalStateException("尚未初始化DSL模块");
            }
        } else if (this.LIZLLL && (c2321541FnJ = this.LIZIZ) != null) {
            c2321541FnJ.onEvent(name, list);
        }
    }
}
