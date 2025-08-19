package com.bytedance.im.core.search.split;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.exp.ImSdkFTSSplitExp;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FtsSplitExpHelper extends SingleDaoProvider {
    public final void x3() {
        if (!((Boolean) getSPUtils().P3("deleted_fts_trigger", Boolean.FALSE)).booleanValue()) {
            getBridge().getHostUtils().postTaskAfterBootFinish("rebuildConversationIndex", new ALambdaS872S0100000_41(this, 96));
            getSPUtils().W4(Boolean.TRUE, "deleted_fts_trigger");
        }
        ImSdkFTSSplitExp imSdkFTSSplitExp = ImSdkFTSSplitExp.LIZ;
        IMSdkContext context = this.imSdkContext;
        imSdkFTSSplitExp.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZIZ(context, "im_sdk_fts_fix_reset_cursor", 1, false) == 1) {
            String strU3 = getSPUtils().u3(0);
            Long l = (Long) getSPUtils().P3(strU3, 0L);
            long jT3 = getSPUtils().t3(0);
            if (l != null && l.longValue() == -1 && jT3 > 0) {
                SPUtils sPUtils = getSPUtils();
                sPUtils.a.putLong(sPUtils.u3(0), -1L);
                getSPUtils().W4(0, strU3);
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
                teaEventMonitorBuilder.LIZ = "im_sdk_reset_fts_cursor";
                teaEventMonitorBuilder.LIZ(Long.valueOf(jT3), "current_version");
                teaEventMonitorBuilder.LJFF();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FtsSplitExpHelper(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
