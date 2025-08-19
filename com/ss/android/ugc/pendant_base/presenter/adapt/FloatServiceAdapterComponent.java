package com.ss.android.ugc.pendant_base.presenter.adapt;

import X.AbstractC1127630fLC;
import X.AbstractC1128570fMi;
import X.C1102220egD;
import X.C1102960ehP;
import X.C1127740fLN;
import X.C1128120fLz;
import X.C1129130fNc;
import X.C1131450fRM;
import X.InterfaceC1128130fM0;
import X.InterfaceC1128610fMm;
import android.graphics.PointF;
import android.view.View;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.core.FloatLayerService;
import com.ss.android.ugc.pendant.core.FloatLayerServiceImpl;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.impl.PendantTypeService;
import com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import com.ss.android.ugc.pendant_base.presenter.gift.NewGiftPendantPresenter;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FloatServiceAdapterComponent extends AbstractC1128570fMi {
    public final String c;
    public final NewGiftPendantPresenter d;
    public final String e;
    public PointF f;

    public final void LLZ() {
        PointF pointF;
        FloatLayerService floatLayerServiceLJI = FloatLayerServiceImpl.LJI();
        if (floatLayerServiceLJI == null || (pointF = floatLayerServiceLJI.LIZIZ()) == null) {
            pointF = new PointF(0.0f, VideoPendantPosition.LIZIZ);
        }
        this.f = pointF;
        String str = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerAdapterComponent ");
        sb.append(this.f);
        ALog.i(str, StringBuilderCache.release(sb));
        FloatLayerService floatLayerServiceLJI2 = FloatLayerServiceImpl.LJI();
        if (floatLayerServiceLJI2 != null) {
            final int i = GiftPendantStatusManager.LJII;
            final PointF pointF2 = this.f;
            Intrinsics.checkNotNull(pointF2);
            floatLayerServiceLJI2.LJFF(true, new AbstractC1127630fLC(pointF2, i) { // from class: X.0fL4
                public final int LIZLLL;
                public final PointF LJ;
                public final C1130450fPk LJFF;

                @Override // X.AbstractC1127610fLA, X.InterfaceC1129060fNV
                public final int LIZ() {
                    return 0;
                }

                @Override // X.InterfaceC1129060fNV
                public final Set<String> LJIIIZ() {
                    return null;
                }

                @Override // X.InterfaceC1129060fNV
                public final void getExtra() {
                }

                @Override // X.InterfaceC1129060fNV
                public final String getName() {
                    return "ShoppingTabPendant";
                }

                @Override // X.InterfaceC1129060fNV
                public final void getType() {
                }

                @Override // X.InterfaceC1129060fNV
                public final Boolean LJ() {
                    return Boolean.TRUE;
                }

                @Override // X.InterfaceC1129060fNV
                public final C1130450fPk LJIIIIZZ() {
                    return this.LJFF;
                }

                @Override // X.InterfaceC1129060fNV
                public final int getPriority() {
                    return this.LIZLLL;
                }

                @Override // X.InterfaceC1129060fNV
                public final Pair<Float, Float> LJII() {
                    return new Pair<>(Float.valueOf(this.LJ.x), Float.valueOf(this.LJ.y));
                }

                @Override // X.AbstractC1127610fLA, X.InterfaceC1129060fNV
                public final Set<C1127460fKv> LJFF() {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    linkedHashSet.add(new C1127460fKv("homepage", "shopping_lite", (String) null, 12));
                    linkedHashSet.add(new C1127460fKv("ShoppingSecondPageActivity", (String) null, (String) null, 14));
                    return linkedHashSet;
                }

                {
                    Intrinsics.checkNotNullParameter(pointF2, "location");
                    this.LIZLLL = i;
                    this.LJ = pointF2;
                    this.LJFF = new C1130450fPk(0.0f, 0.0f, UIUtils.getStatusBarHeight(UGFileUtilsKt.getContext()) + UIUtils.dip2Px(UGFileUtilsKt.getContext(), 32.0f), UIUtils.dip2Px(UGFileUtilsKt.getContext(), 167.0f), true, false, 0.0f, 0.0f, 0.0f, 0.0f, 2, 0L, true, false, 2, -1216352001);
                }
            }, new ALambdaS909S0100000_25(this, 324));
        }
    }

    @Override // X.InterfaceC1129150fNe
    public final boolean LIZLLL(InterfaceC1128610fMm layerContext) {
        Object obj;
        HashMap<String, Object> map;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        C1127740fLN c1127740fLNLIZ = layerContext.LIZ();
        C1102960ehP c1102960ehP = null;
        if (c1127740fLNLIZ != null && (map = c1127740fLNLIZ.LIZIZ) != null) {
            obj = map.get("VideoInfoEvent");
        } else {
            obj = null;
        }
        if (obj instanceof C1102960ehP) {
            c1102960ehP = (C1102960ehP) obj;
        }
        if (c1102960ehP == null || c1102960ehP.LIZJ != 145) {
            return true;
        }
        return false;
    }

    public FloatServiceAdapterComponent(NewGiftPendantPresenter presenter) {
        IPendantConfig iPendantConfigLIZ;
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.c = "newGift";
        this.d = presenter;
        this.e = "FloatServiceAdapterComponent";
        this.f = new PointF(0.0f, VideoPendantPosition.LIZIZ);
        IPendantConfig iPendantConfigLIZ2 = PendantConfigImpl.LIZ();
        if (iPendantConfigLIZ2 != null && iPendantConfigLIZ2.isHitAllowancePendant()) {
            IPendantTypeService iPendantTypeServiceLJIIJ = PendantTypeService.LJIIJ();
            if ((iPendantTypeServiceLJIIJ != null && iPendantTypeServiceLJIIJ.LIZJ()) || (iPendantConfigLIZ = PendantConfigImpl.LIZ()) == null || !iPendantConfigLIZ.isGiftPendantEnable()) {
                return;
            }
            LLZ();
        }
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLLFF(C1128120fLz viewHolder) {
        Float fValueOf;
        PointF pointFLIZ;
        PointF pointFLIZ2;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        String str = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("positionChange： ");
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null && (pointFLIZ2 = c1129130fNc.LIZ()) != null) {
            fValueOf = Float.valueOf(pointFLIZ2.y);
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        sb.append("  ");
        sb.append(VideoPendantPosition.LIZIZ);
        C1102220egD.LIZJ(str, StringBuilderCache.release(sb));
        C1129130fNc c1129130fNc2 = this.a;
        if (c1129130fNc2 != null && (pointFLIZ = c1129130fNc2.LIZ()) != null) {
            float f = pointFLIZ.x;
            VideoPendantPosition.LIZJ = f;
            float f2 = pointFLIZ.y;
            VideoPendantPosition.LIZIZ = f2;
            this.d.LJJLIIIJ(f, f2);
        }
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLLIIL(C1129130fNc info) {
        PointF pointFLIZ;
        C1129130fNc c1129130fNc;
        Intrinsics.checkNotNullParameter(info, "info");
        this.a = info;
        String str = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate  ");
        C1129130fNc c1129130fNc2 = this.a;
        PointF pointFLIZ2 = null;
        if (c1129130fNc2 != null) {
            pointFLIZ = c1129130fNc2.LIZ();
        } else {
            pointFLIZ = null;
        }
        sb.append(pointFLIZ);
        sb.append(' ');
        sb.append(this.f);
        ALog.i(str, StringBuilderCache.release(sb));
        C1129130fNc c1129130fNc3 = this.a;
        if (c1129130fNc3 != null) {
            pointFLIZ2 = c1129130fNc3.LIZ();
        }
        if (!Intrinsics.areEqual(pointFLIZ2, this.f) && (c1129130fNc = this.a) != null) {
            c1129130fNc.LIZIZ(this.f);
        }
    }

    @Override // X.InterfaceC1129150fNe
    public final InterfaceC1128130fM0 LLLLLL(InterfaceC1128610fMm layerContext, C1129130fNc layerInfo, FloatViewLayout rootView) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return new InterfaceC1128130fM0() { // from class: X.0fMs
            @Override // X.InterfaceC1128130fM0
            public final void release() {
            }

            @Override // X.InterfaceC1128130fM0
            public final View getView() {
                return new View(UGFileUtilsKt.getContext());
            }
        };
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LJJLJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> showCallback) {
        PointF pointFLIZ;
        IPendant iPendantLIZ;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        String str = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReShow showPendantPendant  ");
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null) {
            pointFLIZ = c1129130fNc.LIZ();
        } else {
            pointFLIZ = null;
        }
        sb.append(pointFLIZ);
        sb.append(' ');
        sb.append(VideoPendantPosition.LIZIZ);
        ALog.i(str, StringBuilderCache.release(sb));
        C1129130fNc c1129130fNc2 = this.a;
        if (c1129130fNc2 != null) {
            VideoPendantPosition.LIZIZ = c1129130fNc2.LIZ().y;
        }
        super.LJJLJ(layerContext, viewHolder, showCallback);
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iPendantLIZ = iPendantFactoryLJII.LIZ(this.c)) != null) {
            iPendantLIZ.showPendant(false, true);
        }
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLLLJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> hideCallback) {
        IPendant iPendantLIZ;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(hideCallback, "hideCallback");
        super.LLLLJ(layerContext, viewHolder, hideCallback);
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null) {
            c1129130fNc.LIZIZ(new PointF(0.0f, VideoPendantPosition.LIZIZ));
        }
        String str = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hidePendantPendant ");
        sb.append(VideoPendantPosition.LIZIZ);
        ALog.i(str, StringBuilderCache.release(sb));
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iPendantLIZ = iPendantFactoryLJII.LIZ(this.c)) != null) {
            iPendantLIZ.hidePendant(false, true);
        }
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLLLLIL(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> showCallback) {
        PointF pointFLIZ;
        IPendant iPendantLIZ;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        super.LLLLLIL(layerContext, viewHolder, showCallback);
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null) {
            Lazy lazy = VideoPendantPosition.LIZ;
            VideoPendantPosition.LIZIZ = c1129130fNc.LIZ().y;
        }
        String str = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPendantPendant  ");
        C1129130fNc c1129130fNc2 = this.a;
        if (c1129130fNc2 != null) {
            pointFLIZ = c1129130fNc2.LIZ();
        } else {
            pointFLIZ = null;
        }
        sb.append(pointFLIZ);
        sb.append(' ');
        sb.append(VideoPendantPosition.LIZIZ);
        ALog.i(str, StringBuilderCache.release(sb));
        C1131450fRM.LIZIZ();
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iPendantLIZ = iPendantFactoryLJII.LIZ(this.c)) != null) {
            iPendantLIZ.showPendant(false, true);
        }
    }
}
