package com.ss.android.ugc.aweme.music.uipack.panel.list.tabs;

import X.C432510Gqs;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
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
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView$doRename$1$2$2$result$1", f = "ImportMediaListView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ImportMediaListView$doRename$1$2$2$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ MusicBuzModel $musicItem;
    public final /* synthetic */ Ref.ObjectRef<String> $newName;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImportMediaListView$doRename$1$2$2$result$1(MusicBuzModel musicBuzModel, Ref.ObjectRef<String> objectRef, Continuation<? super ImportMediaListView$doRename$1$2$2$result$1> continuation) {
        super(2, continuation);
        this.$musicItem = musicBuzModel;
        this.$newName = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImportMediaListView$doRename$1$2$2$result$1(this.$musicItem, this.$newName, continuation);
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
                if (localPath == null) {
                    localPath = "";
                }
                File file = new File(localPath);
                Ref.ObjectRef<String> objectRef = this.$newName;
                MusicBuzModel musicBuzModel = this.$musicItem;
                if (!file.isFile()) {
                    return Boxing.boxBoolean(false);
                }
                String parent = file.getParent();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(objectRef.element);
                sb.append('.');
                sb.append(FilesKt__UtilsKt.getExtension(file));
                File file2 = new File(parent, StringBuilderCache.release(sb));
                if (file2.exists()) {
                    return Boxing.boxBoolean(false);
                }
                file.renameTo(file2);
                musicBuzModel.getMusic().setMusicName(FilesKt__UtilsKt.getNameWithoutExtension(file2));
                musicBuzModel.setLocalPath(file2.getPath());
                return Boxing.boxBoolean(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.lis.tab3.ImportMediaListView$doRename$1$2$2$result$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                ToolsLogUtil.d(C432510Gqs.LIZIZ, e.getMessage());
                return Boxing.boxBoolean(false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
