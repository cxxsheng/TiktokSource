package com.ss.android.ugc.aweme.photo.jump.tasks;

import X.C0RJS;
import X.C2316808vj;
import X.C694390R5m;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC690940Qwj;
import X.InterfaceC692890Qzs;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class QuickShootPostAssembleIntentTask extends PostAssembleIntentTask {
    public final ViewModelProvider p;
    public final Function0<InterfaceC690940Qwj> q;

    @Override // com.ss.android.ugc.aweme.photo.jump.tasks.PostAssembleIntentTask
    public final void LJIIJ() {
        C2316808vj.LIZ(true, new ALambdaS847S0100000_16(this, 390));
        ((C694390R5m) this.p.get(C694390R5m.class)).Zk1("QuickShootPostAssembleIntentTask", false);
        super.LJIIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public QuickShootPostAssembleIntentTask(FragmentActivity activity, ViewModelProvider viewModelProvider, C0RJS takePhotoService, Function0<? extends InterfaceC687550QrG> cameraApi, Function0<? extends InterfaceC692890Qzs> recordControlApi, Function0<? extends RecordRatioApiComponent> recordRatioApi, Function0<? extends InterfaceC688630Qt0> stickerApi, Function0<? extends InterfaceC690940Qwj> beautyApi) {
        super(activity, takePhotoService, cameraApi, recordControlApi, recordRatioApi, stickerApi);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(takePhotoService, "takePhotoService");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(recordRatioApi, "recordRatioApi");
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        this.p = viewModelProvider;
        this.q = beautyApi;
    }
}
