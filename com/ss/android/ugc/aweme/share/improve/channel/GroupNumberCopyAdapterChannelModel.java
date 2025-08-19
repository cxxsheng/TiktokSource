package com.ss.android.ugc.aweme.share.improve.channel;

import X.C1HEQ;
import X.InterfaceC1094210eTI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GroupNumberCopyAdapterChannelModel extends AdapterChannelModel {
    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082dc3, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupNumberCopyAdapterChannelModel(InterfaceC1094210eTI channel) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupNumberCopyAdapterChannelModel(SheetAction action) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
    }
}
