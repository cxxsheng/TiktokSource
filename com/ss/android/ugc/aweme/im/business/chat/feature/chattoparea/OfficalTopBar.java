package com.ss.android.ugc.aweme.im.business.chat.feature.chattoparea;

import X.C1753210vcC;
import X.C1753320vcN;
import X.C575160MaN;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.announcement.GroupAnnouncementUI;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* loaded from: classes29.dex */
public final class OfficalTopBar extends GroupChatTopBarUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chattoparea.GroupChatTopBarUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chattoparea.GroupChatTopBarUI
    public void bindBarInternal2() {
        attach();
    }

    private final void attach() {
        attach(new ALambdaS865S0100000_34(this, 227));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfficalTopBar(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    public final void bindAggregationTopBar(boolean z) {
        if (getSessionInfo() instanceof GroupSessionInfo) {
            AggregationBarUI aggregationBarUI = new AggregationBarUI(true, z, getRipsContext());
            linkToParent(aggregationBarUI);
            getRipsContext().bindInternal(aggregationBarUI, R.id._9r_res_0x7f0a05ea, AggregationBarUI.class, AggregationBarLogic.class, C1753210vcC.class);
        }
    }

    public final void bindOldAnnouncementUI(boolean z) {
        if (!C575160MaN.LIZ(getSessionInfo().getConversationId()) && z) {
            GroupAnnouncementUI groupAnnouncementUI = new GroupAnnouncementUI(getRipsContext());
            linkToParent(groupAnnouncementUI);
            getRipsContext().bindInternal(groupAnnouncementUI, R.id.j9u, GroupAnnouncementUI.class, AnnounceLogic.class, C1753320vcN.class);
        }
    }
}
