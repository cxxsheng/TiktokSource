package com.tt.miniapp.stoploss.block;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.stoploss.AbsStopLossStrategyModel;
import com.tt.miniapp.stoploss.StopLossEventReport;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class BlockStrategyModel extends AbsStopLossStrategyModel {
    public static final Companion Companion = new Companion();
    public final Lazy blockByAllScene$delegate;
    public final Lazy blockBySomeScene$delegate;
    public final Lazy bucket$delegate;
    public final BdpAppContext context;
    public final Lazy detailDesc$delegate;
    public final Lazy deviceId$delegate;
    public final JSONObject issueConfig;
    public final Lazy issueId$delegate;
    public final String mpId;
    public final String pushSource;
    public final Lazy randomRatio$delegate;
    public final StopLossEventReport.ReportParams reportParams;
    public final Lazy sceneList$delegate;
    public final Lazy title$delegate;

    public static final class Companion {
    }

    public final BdpAppContext getContext() {
        return this.context;
    }

    public final String getMpId() {
        return this.mpId;
    }

    public final String getPushSource() {
        return this.pushSource;
    }

    private final boolean getBlockByAllScene() {
        return ((Boolean) this.blockByAllScene$delegate.getValue()).booleanValue();
    }

    private final int getBucket() {
        return ((Number) this.bucket$delegate.getValue()).intValue();
    }

    private final int getRandomRatio() {
        return ((Number) this.randomRatio$delegate.getValue()).intValue();
    }

    private final List<AbsStopLossStrategyModel.SceneModel> getSceneList() {
        return (List) this.sceneList$delegate.getValue();
    }

    public final boolean getBlockBySomeScene() {
        return ((Boolean) this.blockBySomeScene$delegate.getValue()).booleanValue();
    }

    public final String getDetailDesc() {
        return (String) this.detailDesc$delegate.getValue();
    }

    public final String getDeviceId() {
        return (String) this.deviceId$delegate.getValue();
    }

    public final String getIssueId() {
        return (String) this.issueId$delegate.getValue();
    }

    public final String getTitle() {
        return (String) this.title$delegate.getValue();
    }

    private final boolean matchBlockRandomRatio() {
        boolean z;
        if (getBucket() < getRandomRatio()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchBlockRandomRatio: ");
        sb.append(z);
        BdpLogger.d("StopLossService", StringBuilderCache.release(sb));
        return z;
    }

    private final boolean matchBlockScene(String str, String str2) {
        return matchScene(str, str2, getBlockByAllScene(), getBlockBySomeScene(), getSceneList());
    }

    public final boolean matchBlockStrategy(String launchFrom, String entranceForm) {
        boolean z;
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        Intrinsics.checkNotNullParameter(entranceForm, "entranceForm");
        if (getIssueId().length() == 0) {
            return false;
        }
        if (matchBlockScene(launchFrom, entranceForm) && matchBlockRandomRatio()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchBlockStrategy: needBlock:");
        sb.append(z);
        sb.append(", issueId:");
        sb.append(getIssueId());
        sb.append(", launchFrom:");
        sb.append(launchFrom);
        sb.append(", entranceForm:");
        sb.append(entranceForm);
        sb.append(", bucket:");
        sb.append(getBucket());
        BdpLogger.d("StopLossService", StringBuilderCache.release(sb));
        return z;
    }

    public BlockStrategyModel(BdpAppContext bdpAppContext, String mpId, String pushSource, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(pushSource, "pushSource");
        this.context = bdpAppContext;
        this.mpId = mpId;
        this.pushSource = pushSource;
        this.issueConfig = jSONObject;
        this.reportParams = new StopLossEventReport.ReportParams(mpId, "", "", "", pushSource, "", 0L, StopLossEventReport.ExitType.DEFAULT);
        this.issueId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 228));
        this.blockByAllScene$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 223));
        this.blockBySomeScene$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 224));
        this.sceneList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 230));
        this.randomRatio$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 229));
        this.title$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 231));
        this.detailDesc$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 226));
        this.deviceId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 227));
        this.bucket$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 225));
    }
}
