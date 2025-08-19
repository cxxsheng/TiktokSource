package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0GYN;
import X.C0MDS;
import X.C0TWC;
import X.C426490GhA;
import X.C429090GlM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.viewSticker.ViewStickerRestoreMgr;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes11.dex */
public final class ViewStickerRestoreHandler$downloadResource$result$1<T> implements SingleOnSubscribe {
    public final /* synthetic */ ViewStickerRestoreHandler LIZ;
    public final /* synthetic */ Function1<Integer, Unit> LIZIZ;
    public final /* synthetic */ C426490GhA LIZJ;
    public final /* synthetic */ List<C0TWC> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public ViewStickerRestoreHandler$downloadResource$result$1(ViewStickerRestoreHandler viewStickerRestoreHandler, Function1<? super Integer, Unit> function1, C426490GhA c426490GhA, List<? extends C0TWC> list) {
        this.LIZ = viewStickerRestoreHandler;
        this.LIZIZ = function1;
        this.LIZJ = c426490GhA;
        this.LIZLLL = list;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.ViewStickerRestoreHandler$downloadResource$result$1$2", f = "StickerRestoreHandler.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.ViewStickerRestoreHandler$downloadResource$result$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ SingleEmitter<C429090GlM> $emitter;
        public final /* synthetic */ C426490GhA $params;
        public final /* synthetic */ List<C0TWC> $restoreList;
        public int label;
        public final /* synthetic */ ViewStickerRestoreHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(ViewStickerRestoreHandler viewStickerRestoreHandler, List<? extends C0TWC> list, C426490GhA c426490GhA, SingleEmitter<C429090GlM> singleEmitter, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = viewStickerRestoreHandler;
            this.$restoreList = list;
            this.$params = c426490GhA;
            this.$emitter = singleEmitter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$restoreList, this.$params, this.$emitter, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ViewStickerRestoreMgr viewStickerRestoreMgr = this.this$0.LIZ;
                List<C0TWC> list = this.$restoreList;
                int iLLIIL = this.$params.LIZ.LLIIL();
                int iLLIIJLIL = this.$params.LIZ.LLIIJLIL();
                InfoStickerModel infoStickerModelLJJLIIIJ = this.$params.LIZ.LJJLIIIJ();
                Intrinsics.checkNotNull(infoStickerModelLJJLIIIJ);
                String infoStickerDraftDir = infoStickerModelLJJLIIIJ.infoStickerDraftDir;
                Intrinsics.checkNotNullExpressionValue(infoStickerDraftDir, "infoStickerDraftDir");
                this.label = 1;
                viewStickerRestoreMgr.getClass();
                obj = ViewStickerRestoreMgr.LIZ(list, iLLIIL, iLLIIJLIL, infoStickerDraftDir, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (((Boolean) obj).booleanValue()) {
                this.this$0.LJ();
                this.$emitter.onSuccess(C429090GlM.LJI);
            } else {
                ViewStickerRestoreHandler$downloadResource$result$1.LIZ(this.this$0, this.$emitter, this.$params);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter<C429090GlM> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ViewStickerRestoreHandler viewStickerRestoreHandler = this.LIZ;
        viewStickerRestoreHandler.LIZIZ = DraftRepositoryUtilsKt.LJ(this.LIZIZ, 60L, 1.5d, new ALambdaS292S0300000_18(viewStickerRestoreHandler, (ViewStickerRestoreHandler) emitter, (SingleEmitter<C429090GlM>) this.LIZJ, (C426490GhA) 41));
        try {
            BuildersKt__Builders_commonKt.launch$default(C0MDS.LIZ(), null, null, new AnonymousClass2(this.LIZ, this.LIZLLL, this.LIZJ, emitter, null), 3, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.rep.han1.res3.ViewStickerRestoreHandler$downloadResource$result$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            LIZ(this.LIZ, emitter, this.LIZJ);
        }
    }

    public static final void LIZ(ViewStickerRestoreHandler viewStickerRestoreHandler, SingleEmitter<C429090GlM> singleEmitter, C426490GhA c426490GhA) {
        viewStickerRestoreHandler.LJ();
        singleEmitter.onSuccess(C0GYN.LIZ(-402, c426490GhA.LIZJ.get()));
    }
}
