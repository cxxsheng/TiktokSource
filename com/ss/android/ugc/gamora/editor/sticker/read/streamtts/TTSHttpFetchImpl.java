package com.ss.android.ugc.gamora.editor.sticker.read.streamtts;

import X.C1776250wDM;
import X.C1G59;
import X.InterfaceC1101350eeo;
import X.InterfaceC1882700yz3;
import Y.AConsumerS124S0100000_37;
import Y.AFunctionS469S0100000_37;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextApi;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS118S1200000_37;
import kotlin.jvm.internal.ALambdaS7S3000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TTSHttpFetchImpl implements InterfaceC1882700yz3 {
    public CompositeDisposable LIZ;
    public final Lazy LIZIZ = LazyKt__LazyKt.lazyOf(new ReadTextApi());
    public boolean LIZJ;
    public String LIZLLL;

    @Override // X.InterfaceC1882700yz3
    public final boolean LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1882700yz3
    public final String LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1882700yz3
    public final void destroy() {
        this.LIZJ = false;
        this.LIZLLL = null;
    }

    @Override // X.InterfaceC1882700yz3
    public final void cancel() {
        CompositeDisposable compositeDisposable = this.LIZ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.LIZ = null;
        this.LIZJ = false;
        this.LIZLLL = null;
    }

    @Override // X.InterfaceC1882700yz3
    public final void LIZIZ(String text, String speakerId, Float f, String creationId, boolean z, InterfaceC1101350eeo callback) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(speakerId, "speakerId");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZ == null) {
            this.LIZ = new CompositeDisposable();
        }
        CompositeDisposable compositeDisposable = this.LIZ;
        if (compositeDisposable != null) {
            this.LIZJ = true;
            this.LIZLLL = speakerId;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            float f2 = (int) ((fFloatValue - 1.0f) * 100.0f);
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ReadText] fetchAudioTrack: text:");
            sb.append(text);
            sb.append(", speaker:");
            sb.append(speakerId);
            sb.append(" speechRate:");
            sb.append(f2);
            C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
            Single singleObserveOn = ((ReadTextApi.Api) ((ReadTextApi) this.LIZIZ.getValue()).LIZ.getValue()).fetchTextAudio(text, speakerId, f2).subscribeOn(Schedulers.io()).firstOrError().map(new AFunctionS469S0100000_37((Function1) new ALambdaS7S3000000_37(creationId, text, speakerId, 2), 16)).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
            compositeDisposable.add(singleObserveOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS118S1200000_37(callback, speakerId, this, 16), 54), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(callback, 598), 54)));
        }
    }
}
