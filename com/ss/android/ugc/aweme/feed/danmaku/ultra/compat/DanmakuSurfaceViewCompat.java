package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C09FE;
import X.C0XAI;
import X.C1670570tSu;
import X.C1670580tSv;
import X.C1672480tVz;
import Y.AObjectS148S0100000_8;
import Y.AObjectS158S0100000_20;
import android.util.LruCache;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSkipSurfaceViewAB;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanmakuSurfaceViewCompat {
    public final Function0<C0XAI> LIZ;
    public final Lazy LIZIZ;
    public boolean LIZJ;

    public final DanmakuSurfaceViewRenderAdapter LIZ() {
        if (LIZIZ()) {
            return (DanmakuSurfaceViewRenderAdapter) this.LIZIZ.getValue();
        }
        return null;
    }

    public final boolean LIZIZ() {
        String authorUid;
        String aid;
        C0XAI c0xaiInvoke = this.LIZ.invoke();
        if (c0xaiInvoke == null) {
            return false;
        }
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        String eventType = c0xaiInvoke.getEventType();
        c0xaiInvoke.getAweme();
        if (!iDanmakuServiceLIZ.L(eventType) || !c0xaiInvoke.lb1() || Intrinsics.areEqual(c0xaiInvoke.CU(), Boolean.TRUE)) {
            return false;
        }
        int i = C1672480tVz.LIZ;
        if (C1672480tVz.LIZ(c0xaiInvoke.getAweme(), c0xaiInvoke.getEventType()) || c0xaiInvoke.RM0() < ((Number) DanmakuSkipSurfaceViewAB.LIZ.getValue()).intValue() || !this.LIZJ) {
            return false;
        }
        Aweme aweme = c0xaiInvoke.getAweme();
        String str = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        Aweme aweme2 = c0xaiInvoke.getAweme();
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            str = aid;
        }
        if (C1670570tSu.LIZ(c0xaiInvoke.getAweme(), c0xaiInvoke.getEventType(), new C1670580tSv(authorUid, str, c0xaiInvoke.getEventType()), c0xaiInvoke.getActivity(), true)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DanmakuSurfaceViewCompat(C0XAI model, Fragment lifecycleFragment, Function0<? extends C0XAI> modelProvider) {
        Aweme aweme;
        Integer num;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(lifecycleFragment, "lifecycleFragment");
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.LIZ = modelProvider;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS533S0200000_8(lifecycleFragment, this, 27));
        model.Sw0(lifecycleFragment, new View.OnLayoutChangeListener() { // from class: X.0X9t
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapterLIZ;
                C0XAI c0xaiInvoke = this.a.LIZ.invoke();
                if (c0xaiInvoke != null && c0xaiInvoke.rK() && i2 != i6 && (danmakuSurfaceViewRenderAdapterLIZ = this.a.LIZ()) != null) {
                    danmakuSurfaceViewRenderAdapterLIZ.LIZJ();
                }
            }
        });
        model.TL0(lifecycleFragment, new AObjectS148S0100000_8(this, 4));
        model.XM0(lifecycleFragment, new AObjectS158S0100000_20(this, 30));
        model.Wb1(lifecycleFragment, new AObjectS158S0100000_20(this, 31));
        DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapterLIZ = LIZ();
        if (danmakuSurfaceViewRenderAdapterLIZ != null) {
            LruCache<String, Integer> lruCache = C09FE.LIZ;
            C0XAI c0xai = (C0XAI) modelProvider.invoke();
            if (c0xai != null) {
                aweme = c0xai.getAweme();
            } else {
                aweme = null;
            }
            int iIntValue = ViewCompat.MEASURED_STATE_MASK;
            if (aweme != null && (num = C09FE.LIZIZ.get(aweme.getAid())) != null) {
                iIntValue = num.intValue();
            }
            danmakuSurfaceViewRenderAdapterLIZ.LJII(iIntValue);
        }
    }
}
