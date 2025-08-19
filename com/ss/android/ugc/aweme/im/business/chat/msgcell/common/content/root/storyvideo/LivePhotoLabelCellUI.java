package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C05I4;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LivePhotoLabelCellUI extends StubCellUI<LivePhotoLabelState> {
    public View livePhotoLabelContainer;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.o9s;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d16c5;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        this.livePhotoLabelContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.o9s);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LivePhotoLabelState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(LivePhotoLabelState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShowLivePhotoLabel()) {
            inflate();
            View view = this.livePhotoLabelContainer;
            if (view != null) {
                ViewExtensionKt.LJI(view);
                return;
            }
            return;
        }
        View view2 = this.livePhotoLabelContainer;
        if (view2 == null) {
            return;
        }
        ViewExtensionKt.LJFF(view2);
    }
}
