package com.ss.android.ugc.aweme.social.infini;

import X.C1G59;
import X.C432040Gq7;
import X.C530450KkS;
import X.C701690RXo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.composer.edit.MusicCompat;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser$prepareMusicSource$1", f = "InfiniEditComposerSourceParser.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniEditComposerSourceParser$prepareMusicSource$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<Unit> $continuation;
    public final /* synthetic */ MusicCompat $music;
    public int label;
    public final /* synthetic */ InfiniEditComposerSourceParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniEditComposerSourceParser$prepareMusicSource$1(InfiniEditComposerSourceParser infiniEditComposerSourceParser, MusicCompat musicCompat, Continuation<? super Unit> continuation, Continuation<? super InfiniEditComposerSourceParser$prepareMusicSource$1> continuation2) {
        super(2, continuation2);
        this.this$0 = infiniEditComposerSourceParser;
        this.$music = musicCompat;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniEditComposerSourceParser$prepareMusicSource$1(this.this$0, this.$music, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                InfiniEditComposerSourceParser infiniEditComposerSourceParser = this.this$0;
                EditComposerMusicParser editComposerMusicParser = new EditComposerMusicParser(infiniEditComposerSourceParser.LIZ, this.$music, infiniEditComposerSourceParser.LJFF);
                this.label = 1;
                obj = editComposerMusicParser.LIZ(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C432040Gq7 c432040Gq7 = (C432040Gq7) obj;
            AVMusic aVMusic = c432040Gq7.LIZ;
            if (aVMusic != null) {
                str = aVMusic.path;
            } else {
                str = null;
            }
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                z = false;
            }
            if (!z) {
                AVMusic aVMusic2 = c432040Gq7.LIZ;
                Intrinsics.checkNotNull(aVMusic2);
                String str2 = aVMusic2.path;
                Intrinsics.checkNotNull(str2);
                if (new File(str2).exists()) {
                    Workspace workspace = this.this$0.LIZLLL;
                    AVMusic aVMusic3 = c432040Gq7.LIZ;
                    Intrinsics.checkNotNull(aVMusic3);
                    workspace.xm(aVMusic3.path);
                    C701690RXo.LJ().LJI(c432040Gq7.LIZ, false);
                }
            }
            C1G59.LIZJ(C530450KkS.LIZIZ, "EditComposerCompat -> prepareMusicSource: resume with success");
            Continuation<Unit> continuation = this.$continuation;
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            continuation.resumeWith(unit);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.inf.InfiniEditComposerSourceParser$prepareMusicSource$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EditComposerCompat -> prepareMusicSource: resume with error ");
            sb.append(e);
            C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
            Continuation<Unit> continuation2 = this.$continuation;
            Unit unit2 = Unit.INSTANCE;
            Result.m1866constructorimpl(unit2);
            continuation2.resumeWith(unit2);
        }
        return Unit.INSTANCE;
    }
}
