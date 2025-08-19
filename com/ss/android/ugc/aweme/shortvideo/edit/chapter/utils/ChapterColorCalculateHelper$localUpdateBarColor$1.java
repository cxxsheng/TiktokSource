package com.ss.android.ugc.aweme.shortvideo.edit.chapter.utils;

import X.InterfaceC1125410fHc;
import X.InterfaceC1897460zMr;
import Y.AConsumerS106S0100000_19;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerGetImage;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.NLE_GET_FRAME_FLAGS;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.nio.ByteBuffer;
import java.util.ArrayList;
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
import kotlin.jvm.internal.ALambdaS41S0200100_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.utils.ChapterColorCalculateHelper$localUpdateBarColor$1", f = "ChapterColorCalculateHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class ChapterColorCalculateHelper$localUpdateBarColor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1125410fHc $chapterPlayComponentApi;
    public final /* synthetic */ InterfaceC1897460zMr $chapterPlayer;
    public final /* synthetic */ List<ChapterBarColorModel> $localChapterBarColorList;
    public final /* synthetic */ Function1<Integer, Unit> $successCallBack;
    public final /* synthetic */ long $timestamp;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChapterColorCalculateHelper$localUpdateBarColor$1(InterfaceC1125410fHc interfaceC1125410fHc, InterfaceC1897460zMr interfaceC1897460zMr, long j, List<ChapterBarColorModel> list, Function1<? super Integer, Unit> function1, Continuation<? super ChapterColorCalculateHelper$localUpdateBarColor$1> continuation) {
        super(2, continuation);
        this.$chapterPlayComponentApi = interfaceC1125410fHc;
        this.$chapterPlayer = interfaceC1897460zMr;
        this.$timestamp = j;
        this.$localChapterBarColorList = list;
        this.$successCallBack = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChapterColorCalculateHelper$localUpdateBarColor$1(this.$chapterPlayComponentApi, this.$chapterPlayer, this.$timestamp, this.$localChapterBarColorList, this.$successCallBack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final InterfaceC1125410fHc interfaceC1125410fHc = this.$chapterPlayComponentApi;
            final InterfaceC1897460zMr interfaceC1897460zMr = this.$chapterPlayer;
            final long j = this.$timestamp * 1000;
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0fHa
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<Bitmap> it) {
                    INLEMediaRuntime iNLEMediaRuntimeLJI;
                    Intrinsics.checkNotNullParameter(it, "it");
                    C1125400fHb c1125400fHbYx = interfaceC1125410fHc.yx();
                    NLEMediaSessionPublic nLEMediaSessionPublicLJI = interfaceC1897460zMr.LJI();
                    if (nLEMediaSessionPublicLJI != null && (iNLEMediaRuntimeLJI = nLEMediaSessionPublicLJI.LJI()) != null) {
                        ArrayList<Long> arrayList = new ArrayList<>();
                        arrayList.add(Long.valueOf(j));
                        ((C1114520f03) iNLEMediaRuntimeLJI).LJJLIIIJJIZ(arrayList, c1125400fHbYx.LIZ, c1125400fHbYx.LIZIZ, NLE_GET_FRAME_FLAGS.NLE_GET_FRAMES_MODE_NORMAL, new INLEListenerGetImage() { // from class: X.0Gkm
                            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerGetImage
                            public final int LIZ(byte[] bArr, int i, int i2, int i3, float f) {
                                if (i2 > 0 && i3 > 0) {
                                    try {
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                                        it.onNext(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                        return 0;
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.ut.ChapterColorCalculateHelper$createCurrentBp$1$2", "onGetImageData", "java/lang/Exception", ProfileManager.VERSION);
                                        return -1;
                                    }
                                }
                                return -2;
                            }
                        });
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            observableCreate.observeOn(Schedulers.computation()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS41S0200100_33(this.$timestamp, (long) this.$localChapterBarColorList, (List<ChapterBarColorModel>) this.$successCallBack, (Function1<? super Integer, Unit>) 1), 221));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
