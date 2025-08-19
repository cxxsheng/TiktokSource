package com.ss.android.ugc.aweme.task.commontask.videotask.api;

import X.C1103920eix;
import X.C1104920ekZ;
import X.InterfaceC1103990ej4;
import android.view.View;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public interface IVideoTaskHandler extends InterfaceC1103990ej4 {
    View getCurrentView(ITask iTask);

    @Override // X.InterfaceC1103990ej4
    /* synthetic */ void handleCoinTask(C1104920ekZ c1104920ekZ);

    void handleTask(C1103920eix c1103920eix, Function1<? super ITask, Unit> function1, Function0<Unit> function0);

    @Override // X.InterfaceC1103990ej4
    /* synthetic */ void handleTask(String str, String str2, String str3, C1103920eix c1103920eix, Function1<? super ITask, Unit> function1, Function0<Unit> function0);

    @Override // X.InterfaceC1103990ej4
    /* synthetic */ void init();
}
