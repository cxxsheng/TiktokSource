package com.ss.android.ugc.aweme.playable.interactive.service;

import X.C1569430qpm;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class DefaultInteractivePlayableService implements IInteractivePlayableService {
    @Override // com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService
    public final void LIZ(JSONObject extJson, Aweme aweme) {
        Intrinsics.checkNotNullParameter(extJson, "extJson");
    }

    @Override // com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService
    public final void LIZIZ(Aweme aweme, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService
    public final void LIZJ(Aweme aweme, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
    }

    @Override // com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService
    public final void LIZLLL(String channelName, C1569430qpm model) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService
    public final DownloadEventConfig LJ(AwemeRawAd awemeRawAd) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService
    public final QUIModule LJFF() {
        return null;
    }
}
