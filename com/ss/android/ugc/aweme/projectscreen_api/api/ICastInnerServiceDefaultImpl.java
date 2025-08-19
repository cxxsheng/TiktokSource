package com.ss.android.ugc.aweme.projectscreen_api.api;

import X.C094H;
import X.C2264901De9;
import X.InterfaceC23545094i;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ICastInnerServiceDefaultImpl implements ICastInnerService {
    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final boolean LIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final void LIZIZ(Context context, Aweme currentAweme, List<? extends Aweme> list, HashMap<String, String> requestExtra, HashMap<String, String> eventExtra) {
        Intrinsics.checkNotNullParameter(currentAweme, "currentAweme");
        Intrinsics.checkNotNullParameter(requestExtra, "requestExtra");
        Intrinsics.checkNotNullParameter(eventExtra, "eventExtra");
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final void LIZJ(C2264901De9 castParams) {
        Intrinsics.checkNotNullParameter(castParams, "castParams");
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final void LIZLLL(Aweme aweme, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final void LJ(Aweme aweme, Long l, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final void LJFF(C2264901De9 params, View view) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final InterfaceC23545094i LJI(Context context, ViewGroup container, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final boolean LJII() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final C094H LJIIIIZZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final View LJIIIZ(C2264901De9 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final void LJIIJJI(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final void updateCastCtrlViewStatus(View view, boolean z) {
    }
}
