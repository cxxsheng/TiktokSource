package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C1879630yu6;
import X.C421990GZu;
import X.C760930TmK;
import android.net.Uri;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$processAlbumImagePathByTarot$2", f = "AIGCUgcFusionToolsDataComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsDataComponent$processAlbumImagePathByTarot$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $contentUri;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsDataComponent$processAlbumImagePathByTarot$2(AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent, String str, Continuation<? super AIGCUgcFusionToolsDataComponent$processAlbumImagePathByTarot$2> continuation) {
        super(2, continuation);
        this.this$0 = aIGCUgcFusionToolsDataComponent;
        this.$contentUri = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsDataComponent$processAlbumImagePathByTarot$2(this.this$0, this.$contentUri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<C1879630yu6> listEmptyList;
        Object next;
        C760930TmK c760930TmKLIZLLL;
        Uri uri;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Tarot tarot = (Tarot) this.this$0.v.getValue();
            if (tarot != null) {
                Uri uri2 = Uri.parse(this.$contentUri);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                tarot.LIZ(1, uri2);
            }
            TarotV2 tarotV2 = (TarotV2) this.this$0.w.getValue();
            if (tarotV2 != null) {
                Uri uri3 = Uri.parse(this.$contentUri);
                Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                tarotV2.LIZ(1, uri3);
            }
            Tarot tarot2 = (Tarot) this.this$0.v.getValue();
            if (tarot2 != null) {
                listEmptyList = tarot2.LJII();
            } else {
                TarotV2 tarotV22 = (TarotV2) this.this$0.w.getValue();
                if (tarotV22 != null) {
                    listEmptyList = tarotV22.LJIIIZ();
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            }
            String str = this.$contentUri;
            Iterator<T> it = listEmptyList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(str, C421990GZu.LIZ(((C1879630yu6) next).LIZ.LIZ))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1879630yu6 c1879630yu6 = (C1879630yu6) next;
            if (c1879630yu6 == null || (c760930TmKLIZLLL = c1879630yu6.LIZLLL()) == null || (uri = c760930TmKLIZLLL.LIZJ) == null) {
                return null;
            }
            return C421990GZu.LIZ(uri);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
