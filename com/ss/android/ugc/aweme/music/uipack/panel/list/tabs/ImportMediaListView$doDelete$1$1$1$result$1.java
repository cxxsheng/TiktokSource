package com.ss.android.ugc.aweme.music.uipack.panel.list.tabs;

import X.C432510Gqs;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.io.File;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView$doDelete$1$1$1$result$1", f = "ImportMediaListView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ImportMediaListView$doDelete$1$1$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ MusicBuzModel $musicItem;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImportMediaListView$doDelete$1$1$1$result$1(MusicBuzModel musicBuzModel, Continuation<? super ImportMediaListView$doDelete$1$1$1$result$1> continuation) {
        super(2, continuation);
        this.$musicItem = musicBuzModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImportMediaListView$doDelete$1$1$1$result$1(this.$musicItem, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                String localPath = this.$musicItem.getLocalPath();
                Intrinsics.checkNotNull(localPath);
                File file = new File(localPath);
                if (!file.exists()) {
                    return Boxing.boxBoolean(false);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return Boxing.boxBoolean(true);
            } catch (SecurityException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.lis.tab3.ImportMediaListView$doDelete$1$1$1$result$1", "invokeSuspend", "java/lang/SecurityException", ProfileManager.VERSION);
                ToolsLogUtil.d(C432510Gqs.LIZIZ, e.getMessage());
                return Boxing.boxBoolean(false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
