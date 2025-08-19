package com.ss.android.ugc.aweme.music.uipack.panel.list.tabs;

import X.C545800LLz;
import com.ss.android.ugc.aweme.music.new_model.From;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView$tryCopyLocalMusicToDraft$1$file$1", f = "ImportMediaListView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ImportMediaListView$tryCopyLocalMusicToDraft$1$file$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ From $from;
    public final /* synthetic */ String $srcPath;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImportMediaListView$tryCopyLocalMusicToDraft$1$file$1(String str, From from, String str2, Continuation<? super ImportMediaListView$tryCopyLocalMusicToDraft$1$file$1> continuation) {
        super(2, continuation);
        this.$srcPath = str;
        this.$from = from;
        this.$creationId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImportMediaListView$tryCopyLocalMusicToDraft$1$file$1(this.$srcPath, this.$from, this.$creationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IAVDraftService iAVDraftServiceDraftService;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String strLIZ = C545800LLz.LIZ(this.$srcPath, this.$from);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAVDraftServiceDraftService = orNull.draftService()) != null) {
                return iAVDraftServiceDraftService.copyLocalMusicToDraftSync(this.$creationId, this.$srcPath, strLIZ);
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
