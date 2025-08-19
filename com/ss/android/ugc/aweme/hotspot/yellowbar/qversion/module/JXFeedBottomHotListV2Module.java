package com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module;

import X.C819040Vxr;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxBottomBarPriorityEnableExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;

/* loaded from: classes40.dex */
public final class JXFeedBottomHotListV2Module extends FeedBottomHotListV2Module {
    public final Integer e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "JXFeedBottomHotListV2Module";
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedBottomHotListV2Module, X.InterfaceC792730UwW
    public final int priority() {
        Lazy lazy = JxBottomBarPriorityEnableExp.LIZ;
        if (((Boolean) JxBottomBarPriorityEnableExp.LIZ.getValue()).booleanValue()) {
            Integer num = this.e;
            if (num != null) {
                return num.intValue();
            }
            return super.priority();
        }
        return super.priority();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, X.InterfaceC1666740tMj
    public final C819040Vxr LIZ(QModel qModel) {
        String aid;
        VideoItemParams videoItemParams;
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JXFeedBottomHotListV2Module priority = ");
        sb.append(super.LIZ(qModel).LIZ);
        sb.append(" aid = ");
        if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (aweme = videoItemParams.getAweme()) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        return super.LIZ(qModel);
    }

    public JXFeedBottomHotListV2Module(String str, Integer num) {
        super(str);
        this.e = num;
    }
}
