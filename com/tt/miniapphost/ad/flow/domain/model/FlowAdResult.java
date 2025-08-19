package com.tt.miniapphost.ad.flow.domain.model;

import X.InterfaceC21560819Jj;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.ad.model.AbsFlowAdResult;
import com.tt.miniapp.ad.model.AdType;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FlowAdResult extends AbsFlowAdResult {
    public final String adUnitId;
    public final InterfaceC21560819Jj adView;
    public final AbsFlowAdResult.Source source;
    public final AdType type;

    private Object[] getObjects() {
        return new Object[]{this.adUnitId, this.type, this.source, this.adView};
    }

    public final FlowAdResult copy(String adUnitId, AdType type, AbsFlowAdResult.Source source, InterfaceC21560819Jj adView) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(adView, "adView");
        return new FlowAdResult(adUnitId, type, source, adView);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FlowAdResult) {
            return CheckNpe.checkEqual(((FlowAdResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FlowAdResult:%s,%s,%s,%s", getObjects());
    }

    @Override // com.tt.miniapp.ad.model.AbsFlowAdResult
    public String getAdUnitId() {
        return this.adUnitId;
    }

    public final InterfaceC21560819Jj getAdView() {
        return this.adView;
    }

    @Override // com.tt.miniapp.ad.model.AbsFlowAdResult
    public AbsFlowAdResult.Source getSource() {
        return this.source;
    }

    @Override // com.tt.miniapp.ad.model.AbsFlowAdResult
    public AdType getType() {
        return this.type;
    }

    @Override // com.tt.miniapp.ad.model.AbsFlowAdResult
    public void onDismiss() {
        this.adView.onDismiss();
    }

    @Override // com.tt.miniapp.ad.model.AbsFlowAdResult
    public void onShow() {
        this.adView.onShow();
    }

    @Override // com.tt.miniapp.ad.model.AbsFlowAdResult
    public void release() {
        this.adView.release();
    }

    @Override // com.tt.miniapp.ad.model.AbsFlowAdResult
    public void onThemeChange(Map<String, String> colorTheme) {
        Intrinsics.checkNotNullParameter(colorTheme, "colorTheme");
        this.adView.LIZ(colorTheme);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowAdResult(String adUnitId, AdType type, AbsFlowAdResult.Source source, InterfaceC21560819Jj adView) {
        super(adUnitId, type, source, adView.getView());
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(adView, "adView");
        this.adUnitId = adUnitId;
        this.type = type;
        this.source = source;
        this.adView = adView;
    }
}
