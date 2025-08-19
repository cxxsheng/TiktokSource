package com.ss.android.ugc.aweme.refactor.douyin.live.share;

import X.C1HEQ;
import com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LiveAdapterChannelModel extends AdapterChannelModel {
    public final int x;
    public final int y;

    @Override // com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", this.y, this.x);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAdapterChannelModel(int i, int i2, SheetAction action) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        this.x = i;
        this.y = i2;
    }
}
