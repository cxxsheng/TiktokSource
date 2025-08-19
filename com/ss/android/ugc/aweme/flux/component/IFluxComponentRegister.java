package com.ss.android.ugc.aweme.flux.component;

import X.C789050Uqa;
import X.C791740Uuv;
import X.C791750Uuw;
import X.InterfaceC791860Uv7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public interface IFluxComponentRegister {
    public static final C789050Uqa LIZ = C789050Uqa.LIZ;

    boolean LIZ(VideoItemParams videoItemParams);

    ViewGroup LIZIZ(ViewGroup viewGroup);

    FluxComponentId LIZJ();

    ViewGroup LIZLLL(ViewGroup viewGroup);

    int LJ();

    InterfaceC791860Uv7 LJFF(C791740Uuv c791740Uuv);

    Integer LJI();

    ViewGroup LJII(C791750Uuw c791750Uuw);

    Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation);

    boolean LJIIIZ(C791750Uuw c791750Uuw);

    FluxComponentId id();
}
