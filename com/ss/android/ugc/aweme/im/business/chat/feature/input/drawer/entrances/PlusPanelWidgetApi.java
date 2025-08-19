package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.InterfaceC1717760uh1;
import android.view.View;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface PlusPanelWidgetApi extends InterfaceC1717760uh1, ExposeApi {
    /* synthetic */ void active(boolean z);

    /* synthetic */ void bind();

    @Override // X.InterfaceC1717760uh1
    /* synthetic */ boolean canSelfShow();

    @Override // X.InterfaceC1717760uh1
    /* synthetic */ AbstractC1718440ui7 exposureChannel();

    /* synthetic */ AbstractC1718440ui7 generateChannel();

    /* synthetic */ InputChannelItemView getChannelView(View view);

    @Override // X.InterfaceC1717760uh1
    /* synthetic */ void gone();

    /* synthetic */ void listenCurSelectedChannel();

    /* synthetic */ void listenDrawerExposure();

    /* synthetic */ void onChannelClicked(View view, AbstractC1718440ui7 abstractC1718440ui7);

    @Override // X.InterfaceC1717760uh1
    /* synthetic */ void onChatInfoReady(SessionInfo sessionInfo);

    void performClick(boolean z);

    /* synthetic */ void select(boolean z);

    @Override // X.InterfaceC1717760uh1
    /* synthetic */ void visible(boolean z);
}
