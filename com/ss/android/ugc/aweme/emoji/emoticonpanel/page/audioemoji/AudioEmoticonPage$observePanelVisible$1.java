package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.audioemoji.AudioEmojiRepository;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmojiPageVM;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmoticonPage;
import com.ss.android.ugc.aweme.emoji.experiment.IMAudioEmojiSetting;
import com.ss.android.ugc.aweme.emoji.utils.EmojiKevaHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmoticonPage$observePanelVisible$1", f = "AudioEmoticonPage.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class AudioEmoticonPage$observePanelVisible$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ AudioEmoticonPage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioEmoticonPage$observePanelVisible$1(AudioEmoticonPage audioEmoticonPage, Continuation<? super AudioEmoticonPage$observePanelVisible$1> continuation) {
        super(2, continuation);
        this.this$0 = audioEmoticonPage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AudioEmoticonPage$observePanelVisible$1(this.this$0, continuation);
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
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            final AudioEmoticonPage audioEmoticonPage = this.this$0;
            MutableStateFlow<Boolean> mutableStateFlow = audioEmoticonPage.LIZ.LJIILJJIL;
            FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.0vHL
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("panelVisibleState:");
                    sb.append(zBooleanValue);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    if (zBooleanValue) {
                        AudioEmojiPageVM audioEmojiPageVM = (AudioEmojiPageVM) audioEmoticonPage.LIZIZ;
                        Boolean bool = audioEmojiPageVM.LJIILIIL;
                        Boolean bool2 = Boolean.FALSE;
                        if (!Intrinsics.areEqual(bool, bool2)) {
                            Lazy lazy = AudioEmojiRepository.LIZ;
                            Lazy lazy2 = IMAudioEmojiSetting.LIZIZ;
                            if (((C1747310vSg) lazy2.getValue()).LIZIZ() < 1) {
                                audioEmojiPageVM.LJIILIIL = bool2;
                            } else {
                                Boolean bool3 = audioEmojiPageVM.LJIILIIL;
                                int i2 = EmojiKevaHelper.LIZIZ().getInt("audio_emoji_expose_count", 0);
                                if (i2 < ((C1747310vSg) lazy2.getValue()).LIZIZ()) {
                                    EmojiKevaHelper.LIZIZ().storeInt("audio_emoji_expose_count", i2 + 1);
                                }
                                audioEmojiPageVM.LJIILLIIL();
                                if (Intrinsics.areEqual(bool3, Boolean.TRUE) && Intrinsics.areEqual(audioEmojiPageVM.LJIILIIL, bool2)) {
                                    IMLog.i("onTabExpose refresh");
                                    AudioEmoticonPage audioEmoticonPage2 = audioEmoticonPage;
                                    audioEmoticonPage2.LIZ.LJIIIZ.tryEmit(new C1740420vHZ(audioEmoticonPage2, "audio_emoji"));
                                }
                            }
                        }
                    } else {
                        AudioEmojiPageVM audioEmojiPageVM2 = (AudioEmojiPageVM) audioEmoticonPage.LIZIZ;
                        audioEmojiPageVM2.getClass();
                        InterfaceC1734890v8e interfaceC1734890v8eLJIIZILJ = audioEmojiPageVM2.LJIIZILJ();
                        if (interfaceC1734890v8eLJIIZILJ != null) {
                            interfaceC1734890v8eLJIIZILJ.LIZJ("arch2,panelInvisible");
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
