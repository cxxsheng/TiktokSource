package com.ss.android.ugc.aweme.feedliveshare.api.service;

import X.C148W;
import X.InterfaceC1323160kQZ;
import X.InterfaceC1668290tPE;
import X.InterfaceC1752960vbn;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import io.reactivex.disposables.Disposable;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public interface IFeedLiveShareService {
    FlsUIService LIZ();

    @Deprecated(message = "使用FlsStateProviderService内同名方法")
    boolean LIZIZ();

    View LIZJ(Context context, ViewGroup viewGroup);

    IFeedVoipShareService LIZLLL();

    InterfaceC1323160kQZ LJ();

    ICommonUserService LJFF();

    IFsMonitorService LJI();

    InterfaceC1668290tPE LJII();

    InterfaceC1752960vbn LJIIIIZZ();

    Disposable LJIIIZ(long j, Function1 function1, Function0 function0);

    FlsStateProviderService LJIIJ();

    IManageRoomService LJIIJJI();

    C148W getMessageService();

    IMobService getMobService();
}
