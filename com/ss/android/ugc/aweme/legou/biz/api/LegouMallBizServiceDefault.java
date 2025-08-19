package com.ss.android.ugc.aweme.legou.biz.api;

import X.C592900N7d;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LegouMallBizServiceDefault implements ILegouMallBizApi {
    public static volatile LegouMallBizServiceDefault LIZIZ;

    public static LegouMallBizServiceDefault LJIIJJI() {
        if (LIZIZ == null) {
            synchronized (LegouMallBizServiceDefault.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LegouMallBizServiceDefault();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi
    public void onSearchEvent() {
        C592900N7d.onSearchEvent(this);
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi
    public final void LIZIZ(String sceneId) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi
    public final void LJI(Object listVO, Map<String, ? extends Object> eventParams) {
        Intrinsics.checkNotNullParameter(listVO, "listVO");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
    }
}
