package com.ss.android.ugc.aweme.choosemusic.discoverynew;

import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryRepo;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryVM$fetchDiscoveryDataList$2", f = "NewMusicDiscoveryVM.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NewMusicDiscoveryVM$fetchDiscoveryDataList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NewMusicDiscoveryVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMusicDiscoveryVM$fetchDiscoveryDataList$2(NewMusicDiscoveryVM newMusicDiscoveryVM, Continuation<? super NewMusicDiscoveryVM$fetchDiscoveryDataList$2> continuation) {
        super(2, continuation);
        this.this$0 = newMusicDiscoveryVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewMusicDiscoveryVM$fetchDiscoveryDataList$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String playlistId;
        int i;
        Object objWithContext;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            NewMusicDiscoveryVM newMusicDiscoveryVM = this.this$0;
            NewMusicDiscoveryRepo newMusicDiscoveryRepo = newMusicDiscoveryVM.a;
            ChooseMusicRequest chooseMusicRequest = newMusicDiscoveryVM.g;
            if (chooseMusicRequest != null) {
                playlistId = chooseMusicRequest.getPlaylistId();
            } else {
                playlistId = null;
            }
            this.label = 1;
            String str = newMusicDiscoveryRepo.LIZIZ;
            if (str != null) {
                i = 12;
            } else {
                i = 4;
            }
            Integer numValueOf = Integer.valueOf(i);
            boolean zIsEmpty = newMusicDiscoveryRepo.LIZJ.getValue().LIZ.isEmpty();
            NewMusicDiscoveryRepo.LoadStatus value = newMusicDiscoveryRepo.LIZLLL.getValue();
            NewMusicDiscoveryRepo.LoadStatus loadStatus = NewMusicDiscoveryRepo.LoadStatus.LOADING;
            if (value == loadStatus) {
                objWithContext = Unit.INSTANCE;
            } else {
                newMusicDiscoveryRepo.LIZLLL.setValue(loadStatus);
                objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new NewMusicDiscoveryRepo$getNewMusicDiscoveryList$4(newMusicDiscoveryRepo, str, numValueOf, playlistId, zIsEmpty, null), this);
                if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objWithContext = Unit.INSTANCE;
                }
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
