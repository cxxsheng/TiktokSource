package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.C0RDW;
import X.C0T61;
import X.C685040QnD;
import X.C685110QnK;
import X.InterfaceC419010GOi;
import X.InterfaceC685100QnJ;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ChangeRatioConfig extends AbsToolbarItemConfiguration {

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13039m;
    public final ObjectContainer n;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIII() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f110f7d;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f110f7d;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.CHANGE_RATIO;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (!this.f) {
            Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            if (((InterfaceC419010GOi) objLJII).B41(RecordRatioApiComponent.class) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        Ratio ratioM40;
        Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) ((InterfaceC419010GOi) objLJII).B41(RecordRatioApiComponent.class);
        if (recordRatioApiComponent != null && (ratioM40 = recordRatioApiComponent.M40()) != null) {
            int i = C685040QnD.LIZ[ratioM40.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return R.drawable.__res_0x7f082691;
                }
                return R.drawable.__res_0x7f082692;
            }
            return R.drawable.__res_0x7f082690;
        }
        return R.drawable.__res_0x7f082692;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        Ratio ratio;
        Ratio ratioM40;
        int i;
        super.onClick(view);
        if (C685110QnK.LIZ) {
            return;
        }
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) ((InterfaceC419010GOi) objLJII).B41(RecordRatioApiComponent.class);
        if (recordRatioApiComponent != null && recordRatioApiComponent.mg0()) {
            return;
        }
        Object objLJII2 = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        RecordRatioApiComponent recordRatioApiComponent2 = (RecordRatioApiComponent) ((InterfaceC419010GOi) objLJII2).B41(RecordRatioApiComponent.class);
        if (recordRatioApiComponent2 != null && (ratioM40 = recordRatioApiComponent2.M40()) != null && (i = C685040QnD.LIZ[ratioM40.ordinal()]) != 1) {
            if (i != 2) {
                if (i == 3) {
                    ratio = Ratio.RATIO_3_TO_4;
                } else {
                    ratio = Ratio.RATIO_9_TO_16;
                }
            } else {
                ratio = Ratio.RATIO_1_TO_1;
            }
        } else {
            ratio = Ratio.RATIO_9_TO_16;
        }
        Object objLJII3 = this.n.LJII(null, ShortVideoContext.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "get(...)");
        CreativeMonitorExperiment.LJFF("click_shoot_page_pic_size", C0T61.LIZIZ((ShortVideoContext) objLJII3), new ALambdaS489S0200000_16(this, ratio, 328));
        Object objLJII4 = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII4, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC685100QnJ interfaceC685100QnJ = (InterfaceC685100QnJ) ((InterfaceC419010GOi) objLJII4).B41(InterfaceC685100QnJ.class);
        if (interfaceC685100QnJ != null) {
            interfaceC685100QnJ.e01(ratio);
        }
        Object objLJII5 = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII5, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        RecordRatioApiComponent recordRatioApiComponent3 = (RecordRatioApiComponent) ((InterfaceC419010GOi) objLJII5).B41(RecordRatioApiComponent.class);
        if (recordRatioApiComponent3 == null) {
            return;
        }
        recordRatioApiComponent3.cQ(ratio, null, new ALambdaS847S0100000_16(this, 965));
    }

    public ChangeRatioConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13039m = lifecycleOwner;
        this.n = diContainer;
    }
}
