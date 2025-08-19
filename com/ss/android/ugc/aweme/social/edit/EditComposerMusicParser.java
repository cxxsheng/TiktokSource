package com.ss.android.ugc.aweme.social.edit;

import X.C2268221DjV;
import X.C432040Gq7;
import X.C432050Gq8;
import Y.ACallableS396S0100000_9;
import Y.AOSubscribeS49S1200000_9;
import android.content.Context;
import com.ss.android.ugc.aweme.services.composer.edit.MusicCompat;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes2.dex */
public final class EditComposerMusicParser {
    public final Context LIZ;
    public final Music LIZIZ;
    public final CompositeDisposable LIZJ;

    public final Object LIZ(Continuation<? super C432040Gq7> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (!C432050Gq8.LIZJ(this.LIZIZ.getMusicId())) {
            if (this.LIZIZ.getStrategy() != MusicConfigStrategy.Hot) {
                C432040Gq7 c432040Gq7 = new C432040Gq7(null);
                Result.m1866constructorimpl(c432040Gq7);
                safeContinuation.resumeWith(c432040Gq7);
            } else {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new EditComposerMusicParser$parseMusicNew$2$2(safeContinuation, this, null), 3, null);
            }
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new EditComposerMusicParser$parseMusicNew$2$1(safeContinuation, this, null), 3, null);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final Observable<C432040Gq7> LIZIZ(AVMusic aVMusic) {
        String strLJIJJLI = C2268221DjV.LIZ().LJLJLLL().LJIJJLI(aVMusic);
        if (FileUtils.LIZJ(strLJIJJLI) && new File(strLJIJJLI).length() > 0) {
            aVMusic.path = strLJIJJLI;
            Observable<C432040Gq7> observableFromCallable = Observable.fromCallable(new ACallableS396S0100000_9(aVMusic, 20));
            Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
            return observableFromCallable;
        }
        Observable<C432040Gq7> observableCreate = Observable.create(new AOSubscribeS49S1200000_9(this, strLJIJJLI, aVMusic, 5));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public EditComposerMusicParser(Context context, MusicCompat music, CompositeDisposable disposes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(disposes, "disposes");
        this.LIZ = context;
        this.LIZIZ = music;
        this.LIZJ = disposes;
    }
}
