package com.bytedance.android.xr.ringtone.ui.viewmodel;

import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDetailList;
import com.ss.android.ugc.aweme.music.model.SimpleMusicDetail;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneDetailViewModel$queryDetail$3", f = "XrRingToneDetailViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class XrRingToneDetailViewModel$queryDetail$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $musicId;
    public int label;
    public final /* synthetic */ XrRingToneDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingToneDetailViewModel$queryDetail$3(XrRingToneDetailViewModel xrRingToneDetailViewModel, String str, Continuation<? super XrRingToneDetailViewModel$queryDetail$3> continuation) {
        super(2, continuation);
        this.this$0 = xrRingToneDetailViewModel;
        this.$musicId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrRingToneDetailViewModel$queryDetail$3(this.this$0, this.$musicId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        String string;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Music music = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            XrRingToneDetailViewModel$queryDetail$3$result$1 xrRingToneDetailViewModel$queryDetail$3$result$1 = new XrRingToneDetailViewModel$queryDetail$3$result$1(this.$musicId, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, xrRingToneDetailViewModel$queryDetail$3$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MutableLiveData<Music> mutableLiveData = this.this$0.d;
        List<SimpleMusicDetail> simpleMusicDetailList = ((MusicDetailList) obj).getSimpleMusicDetailList();
        if (simpleMusicDetailList != null) {
            String str = this.$musicId;
            Iterator<T> it = simpleMusicDetailList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Music music2 = ((SimpleMusicDetail) next).getMusic();
                    if (music2 != null) {
                        string = Boxing.boxLong(music2.getId()).toString();
                    } else {
                        string = null;
                    }
                    if (Intrinsics.areEqual(string, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SimpleMusicDetail simpleMusicDetail = (SimpleMusicDetail) next;
            if (simpleMusicDetail != null) {
                music = simpleMusicDetail.getMusic();
            }
        }
        mutableLiveData.setValue(music);
        return Unit.INSTANCE;
    }
}
