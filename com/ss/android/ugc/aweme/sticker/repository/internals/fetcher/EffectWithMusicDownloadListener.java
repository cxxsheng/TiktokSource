package com.ss.android.ugc.aweme.sticker.repository.internals.fetcher;

import X.C0G3N;
import X.C0RBG;
import X.InterfaceC1357850lKW;
import X.InterfaceC1359280lMp;
import Y.ACallableS389S0100000_1;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.utils.StickerBindMusicKeva;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS173S0101000_29;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EffectWithMusicDownloadListener implements IEffectDownloadProgressListener, InterfaceC1359280lMp {
    public final Effect LIZ;
    public final IEffectDownloadProgressListener LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public volatile int LJ;
    public volatile int LJFF;
    public long LJI;

    public final void LIZJ() {
        if (this.LIZJ && this.LIZLLL) {
            LIZIZ(new ALambdaS860S0100000_29(this, 736));
        }
    }

    @Override // X.InterfaceC1359280lMp
    public final void onFailed() {
        this.LIZLLL = true;
        String effectId = this.LIZ.getEffectId();
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        C0RBG.LIZ.put(effectId, null);
        LIZJ();
    }

    public final void LIZLLL() {
        int i;
        if (!this.LIZJ && !this.LIZLLL) {
            i = (this.LJFF + this.LJ) / 2;
        } else if (!this.LIZLLL) {
            i = (this.LJFF + 100) / 2;
        } else if (!this.LIZJ) {
            i = (this.LJ + 100) / 2;
        } else {
            i = 100;
        }
        LIZIZ(new ALambdaS173S0101000_29(this, i, 6));
    }

    @Override // X.InterfaceC1359280lMp
    public final void onProgress(int i) {
        this.LJFF = i;
        LIZLLL();
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        this.LIZJ = true;
        LIZJ();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
        LIZIZ(new ALambdaS554S0200000_29(this, effect, 65));
    }

    public static void LIZIZ(Function0 function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
        } else {
            Task.call(new ACallableS389S0100000_1(function0, 22), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult e) {
        Intrinsics.checkNotNullParameter(e, "e");
        LIZIZ(new ALambdaS303S0300000_29(this, effect, e, 17));
    }

    public EffectWithMusicDownloadListener(Effect effect, C0G3N iEffectDownloadProgressListener) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(iEffectDownloadProgressListener, "iEffectDownloadProgressListener");
        this.LIZ = effect;
        this.LIZIZ = iEffectDownloadProgressListener;
    }

    @Override // X.InterfaceC1359280lMp
    public final void LIZ(InterfaceC1357850lKW avMusic, String str) {
        Intrinsics.checkNotNullParameter(avMusic, "avMusic");
        this.LIZLLL = true;
        String effectId = this.LIZ.getEffectId();
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        avMusic.setMusicPriority(-1);
        C0RBG.LIZ.put(effectId, avMusic);
        C0RBG.LIZIZ.put(effectId, str);
        if (str != null) {
            StickerBindMusicKeva.LIZ(avMusic.getMusicId(), str);
        }
        LIZJ();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
    public final void onProgress(Effect effect, int i, long j) {
        this.LJI = j;
        this.LJ = i;
        LIZLLL();
    }
}
