package com.tt.miniapp.lineup;

import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LineUpConfigModel {
    public final String appId;
    public final JSONObject config;
    public final Lazy configDetail$delegate;
    public final Lazy finallySwitch$delegate;
    public final Lazy pageUrls$delegate;
    public final Lazy reportRatio$delegate;
    public final Lazy showGlobally$delegate;

    public final JSONObject getConfigDetailJson() {
        return getConfigDetail();
    }

    private final boolean getFinallySwitch() {
        return ((Boolean) this.finallySwitch$delegate.getValue()).booleanValue();
    }

    private final Set<String> getPageUrls() {
        Object value = this.pageUrls$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-pageUrls>(...)");
        return (Set) value;
    }

    private final int getReportRatio() {
        return ((Number) this.reportRatio$delegate.getValue()).intValue();
    }

    private final boolean getShowGlobally() {
        return ((Boolean) this.showGlobally$delegate.getValue()).booleanValue();
    }

    public final JSONObject getConfigDetail() {
        return (JSONObject) this.configDetail$delegate.getValue();
    }

    public final boolean isAppNeedLineUp() {
        if (getFinallySwitch()) {
            if ((getShowGlobally() || (!getPageUrls().isEmpty())) && !PreTTRequestManager.INSTANCE.isNullOrEmpty$miniapp_basic_release(getConfigDetail())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean shouldReport() {
        boolean z;
        int iRandom = RangesKt___RangesKt.random(new IntRange(0, 99), Random.Default);
        if (iRandom < getReportRatio()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sampling(");
        sb.append(iRandom);
        sb.append(" : ");
        sb.append(getReportRatio());
        sb.append("), report ? ");
        sb.append(z);
        BdpLogger.d("LineUpConfigModel", StringBuilderCache.release(sb));
        return z;
    }

    public final boolean isPageNeedLineUp(String pageUrl, boolean z) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        if (!getFinallySwitch()) {
            return false;
        }
        if (z && getShowGlobally()) {
            return !PreTTRequestManager.INSTANCE.isNullOrEmpty$miniapp_basic_release(getConfigDetail());
        }
        if (!getPageUrls().contains(AppConfigParser.getPagePath(pageUrl)) || PreTTRequestManager.INSTANCE.isNullOrEmpty$miniapp_basic_release(getConfigDetail())) {
            return false;
        }
        return true;
    }

    public LineUpConfigModel(String appId, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
        this.config = jSONObject;
        this.pageUrls$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 576));
        this.configDetail$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 574));
        this.finallySwitch$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 575));
        this.showGlobally$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 578));
        this.reportRatio$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 577));
    }
}
