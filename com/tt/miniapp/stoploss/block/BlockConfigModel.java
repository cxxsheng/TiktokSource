package com.tt.miniapp.stoploss.block;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.stoploss.StopLossEventReport;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class BlockConfigModel {
    public static final Companion Companion = new Companion();
    public final Lazy blockConfig$delegate;
    public final Lazy blockIssueList$delegate;
    public final Lazy blockSwitch$delegate;
    public final JSONObject configMeta;
    public final BdpAppContext context;
    public final String mpId;
    public final Lazy pushSource$delegate;
    public final StopLossEventReport.ReportParams reportParams;

    public static final class Companion {
    }

    public final BdpAppContext getContext() {
        return this.context;
    }

    public final String getMpId() {
        return this.mpId;
    }

    private final List<BlockStrategyModel> getBlockIssueList() {
        return (List) this.blockIssueList$delegate.getValue();
    }

    public final JSONObject getBlockConfig() {
        return (JSONObject) this.blockConfig$delegate.getValue();
    }

    public final boolean getBlockSwitch() {
        return ((Boolean) this.blockSwitch$delegate.getValue()).booleanValue();
    }

    public final String getPushSource() {
        return (String) this.pushSource$delegate.getValue();
    }

    public final BlockStrategyModel hitBlockStrategy(String launchFrom, String entranceForm) {
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        Intrinsics.checkNotNullParameter(entranceForm, "entranceForm");
        if (!getBlockSwitch()) {
            return null;
        }
        for (BlockStrategyModel blockStrategyModel : getBlockIssueList()) {
            if (blockStrategyModel.matchBlockStrategy(launchFrom, entranceForm)) {
                return blockStrategyModel;
            }
        }
        return null;
    }

    public BlockConfigModel(BdpAppContext bdpAppContext, String mpId, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        this.context = bdpAppContext;
        this.mpId = mpId;
        this.configMeta = jSONObject;
        this.blockConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 219));
        this.blockSwitch$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 221));
        this.pushSource$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 222));
        this.reportParams = new StopLossEventReport.ReportParams(mpId, "", "", "", getPushSource(), "", 0L, StopLossEventReport.ExitType.DEFAULT);
        this.blockIssueList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 220));
    }
}
