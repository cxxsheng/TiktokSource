package com.ss.android.ugc.aweme.tools.mvtemplate.utils;

import X.C0RX1;
import X.C701690RXo;
import X.C703380Rbh;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.launcher.InfiniGoNextLauncher;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.music.Music;
import java.io.Serializable;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.utils.EnterInfiniUtilsKt$goInfiniEditActivity$1", f = "EnterInfiniUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class EnterInfiniUtilsKt$goInfiniEditActivity$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public final /* synthetic */ C0RX1 $param;
    public final /* synthetic */ Intent $postIntent;
    public final /* synthetic */ ShortVideoContext $shortVideoContext;
    public final /* synthetic */ long $startTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterInfiniUtilsKt$goInfiniEditActivity$1(long j, FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, C0RX1 c0rx1, Intent intent, ShortVideoContext shortVideoContext, Continuation<? super EnterInfiniUtilsKt$goInfiniEditActivity$1> continuation) {
        super(2, continuation);
        this.$startTime = j;
        this.$activity = fragmentActivity;
        this.$lifecycleOwner = lifecycleOwner;
        this.$param = c0rx1;
        this.$postIntent = intent;
        this.$shortVideoContext = shortVideoContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterInfiniUtilsKt$goInfiniEditActivity$1(this.$startTime, this.$activity, this.$lifecycleOwner, this.$param, this.$postIntent, this.$shortVideoContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Lifecycle lifecycle;
        Serializable serializableExtra;
        MusicModel musicModel;
        EditorComposer infiniEditor;
        Music music;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$startTime;
            FragmentActivity fragmentActivity = this.$activity;
            LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
            if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
                lifecycle = this.$activity.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            }
            C703380Rbh c703380Rbh = new C703380Rbh(j, fragmentActivity, lifecycle);
            C0RX1 param = this.$param;
            ShortVideoContext shortVideoContext = this.$shortVideoContext;
            Intrinsics.checkNotNullParameter(param, "param");
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            System.currentTimeMillis();
            InfiniComposer infiniComposer = c703380Rbh.LIZIZ;
            infiniComposer.setEnterFrom("photoMv");
            infiniComposer.pack(new ALambdaS239S0300000_16(param, c703380Rbh, shortVideoContext, 323));
            System.currentTimeMillis();
            ShortVideoContext shortVideoContext2 = this.$shortVideoContext;
            Intrinsics.checkNotNullParameter(shortVideoContext2, "shortVideoContext");
            Iterator<T> it = c703380Rbh.LIZIZ.getPacks().iterator();
            while (it.hasNext()) {
                ((PackComposer) it.next()).stickers(new ALambdaS900S0100000_16(shortVideoContext2, 1171));
            }
            ShortVideoContext shortVideoContext3 = this.$shortVideoContext;
            Intent intent = this.$postIntent;
            Intrinsics.checkNotNullParameter(shortVideoContext3, "shortVideoContext");
            String musicId = null;
            if (intent != null) {
                serializableExtra = intent.getSerializableExtra("music_model");
            } else {
                serializableExtra = null;
            }
            if (serializableExtra instanceof MusicModel) {
                musicModel = (MusicModel) serializableExtra;
            } else {
                musicModel = null;
            }
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            if (musicModel != null && aVMusic != null) {
                c703380Rbh.LIZIZ.audio(new ALambdaS239S0300000_16(aVMusic, shortVideoContext3, musicModel, 321));
            } else {
                Creation creation = shortVideoContext3.U6;
                if (creation != null && (infiniEditor = creation.getInfiniEditor()) != null && (music = infiniEditor.getMusic()) != null) {
                    musicId = music.getMusicId();
                }
                if (StringExtKt.isNotNullOrEmpty(musicId)) {
                    c703380Rbh.LIZIZ.audio(new ALambdaS141S1100000_16(musicId, shortVideoContext3, 65));
                } else {
                    c703380Rbh.LIZIZ.audio(new ALambdaS900S0100000_16(shortVideoContext3, 1170));
                }
            }
            new InfiniGoNextLauncher(this.$shortVideoContext).LIZJ(this.$activity, c703380Rbh.LIZIZ, this.$postIntent);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
