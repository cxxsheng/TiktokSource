package com.ss.android.ugc.aweme.minilunaplayer.views.infos.share;

import X.C18FL;
import Y.AConsumerS131S0100000_44;
import Y.AFunctionS476S0100000_44;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LunaShareDailyViewModel extends ViewModel {
    public Disposable a;
    public final MutableLiveData<C18FL> b;
    public final MutableLiveData c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public LunaShareDailyViewModel() {
        MutableLiveData<C18FL> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = mutableLiveData;
    }

    public final void Yk1(String musicId, WeakReference<FragmentActivity> contextRef, Bundle bundle) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b.setValue(new C18FL(true, (Boolean) null, 6));
        this.a = RxExtKt.io2main(MusicServiceV2Impl.LIZJ().fetchMusicDetailWithDownload(musicId, 0, false, null)).concatMap(new AFunctionS476S0100000_44(new ALambdaS235S0300000_12(this, (LunaShareDailyViewModel) contextRef, (WeakReference<FragmentActivity>) bundle, (Bundle) 40), 7)).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 166), 64), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 167), 64));
    }
}
