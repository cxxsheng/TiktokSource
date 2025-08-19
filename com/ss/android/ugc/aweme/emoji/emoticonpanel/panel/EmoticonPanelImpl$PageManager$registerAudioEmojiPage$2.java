package com.ss.android.ugc.aweme.emoji.emoticonpanel.panel;

import X.C1741140vIj;
import X.C374270Ef8;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl;
import java.util.Collection;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$PageManager$registerAudioEmojiPage$2", f = "EmoticonPanelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class EmoticonPanelImpl$PageManager$registerAudioEmojiPage$2 extends SuspendLambda implements Function2<C374270Ef8, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EmoticonPanelImpl.PageManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmoticonPanelImpl$PageManager$registerAudioEmojiPage$2(EmoticonPanelImpl.PageManager pageManager, Continuation<? super EmoticonPanelImpl$PageManager$registerAudioEmojiPage$2> continuation) {
        super(2, continuation);
        this.this$0 = pageManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmoticonPanelImpl$PageManager$registerAudioEmojiPage$2 emoticonPanelImpl$PageManager$registerAudioEmojiPage$2 = new EmoticonPanelImpl$PageManager$registerAudioEmojiPage$2(this.this$0, continuation);
        emoticonPanelImpl$PageManager$registerAudioEmojiPage$2.L$0 = obj;
        return emoticonPanelImpl$PageManager$registerAudioEmojiPage$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C374270Ef8 c374270Ef8, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c374270Ef8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map<String, AbsEmoticonPage<?>> map;
        Collection<AbsEmoticonPage<?>> collectionValues;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (((C374270Ef8) this.L$0).LIZ && ((map = this.this$0.LIZLLL.get(24)) == null || (collectionValues = map.values()) == null || CollectionsKt___CollectionsKt.firstOrNull(collectionValues) == null)) {
                EmoticonPanelImpl.PageManager pageManager = this.this$0;
                this.this$0.LIZIZ("audioEmojiShow", CollectionsKt__CollectionsKt.mutableListOf(new C1741140vIj(1, new AudioEmoticonPage(pageManager.LIZ, pageManager.LJ("AUDIO_EMOJI")))));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
