package com.ss.android.ugc.aweme.listen.v2.components;

import X.C13J7;
import X.C20058113Tk;
import X.C20133613jP;
import X.C20140313kU;
import X.C20193613t5;
import X.C509780JsD;
import X.InterfaceC20054213Rx;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenPreRenderVideoExperiments;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ListenPreloadVideoComponent extends C20193613t5 {
    public final boolean b;
    public String c;
    public List<SimVideoUrlModel> d;
    public final C20133613jP e;

    @Override // X.C20193613t5
    public final void onDestroy() {
        this.d.clear();
        C13J7.LIZ().LIZLLL(this.e);
        C13J7.LIZ().LJJJJJL(this.c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.13jP] */
    public ListenPreloadVideoComponent(final C20140313kU feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.b = ListenPreRenderVideoExperiments.LIZ();
        this.c = "";
        this.d = new ArrayList();
        this.e = new InterfaceC20054213Rx() { // from class: X.13jP
            @Override // X.InterfaceC20054213Rx
            public final void LIZLLL(C13SN c13sn) {
            }

            @Override // X.InterfaceC20054213Rx
            public final void LIZJ(C13SN c13sn) {
                if (Intrinsics.areEqual(this.LIZIZ.c, c13sn.LIZIZ) && this.LIZIZ.b) {
                    feedContext.LIZ().u.setValue(c13sn.LIZ);
                }
            }
        };
    }

    @Override // X.C20193613t5
    public final void LIZJ(Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene_home_page_");
        sb.append(ListenPreloadVideoComponent.class.getSimpleName());
        sb.append('_');
        sb.append(hashCode());
        String strLIZIZ = C20058113Tk.LIZIZ(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "allocPlaySceneId(...)");
        this.c = strLIZIZ;
        C13J7.LIZ().LJJJLIIL(this.c, ListenPreloadVideoComponent.class.getSimpleName(), null);
        C13J7.LIZ().LJJJJLI(this.c);
        C13J7.LIZ().LJJJJIZL(this.e);
        this.a.LIZ().c.ol1().observe(LIZIZ(), new C509780JsD(new ALambdaS910S0100000_26(this, 221)));
    }
}
