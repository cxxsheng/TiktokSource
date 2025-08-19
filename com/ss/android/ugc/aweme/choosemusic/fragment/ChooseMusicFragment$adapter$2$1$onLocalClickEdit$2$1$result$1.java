package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.C432510Gqs;
import X.C532600Knv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment$adapter$2$1$onLocalClickEdit$2$1$result$1", f = "ChooseMusicFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ChooseMusicFragment$adapter$2$1$onLocalClickEdit$2$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ C532600Knv $localAudioItemBean;
    public final /* synthetic */ String $newName;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseMusicFragment$adapter$2$1$onLocalClickEdit$2$1$result$1(C532600Knv c532600Knv, String str, Continuation<? super ChooseMusicFragment$adapter$2$1$onLocalClickEdit$2$1$result$1> continuation) {
        super(2, continuation);
        this.$localAudioItemBean = c532600Knv;
        this.$newName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseMusicFragment$adapter$2$1$onLocalClickEdit$2$1$result$1(this.$localAudioItemBean, this.$newName, continuation);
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
                String str = this.$localAudioItemBean.LJII;
                if (str == null) {
                    str = "";
                }
                File file = new File(str);
                String str2 = this.$newName;
                C532600Knv c532600Knv = this.$localAudioItemBean;
                if (!file.isFile()) {
                    return Boxing.boxBoolean(false);
                }
                String parent = file.getParent();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append('.');
                sb.append(FilesKt__UtilsKt.getExtension(file));
                File file2 = new File(parent, StringBuilderCache.release(sb));
                if (file2.exists()) {
                    return Boxing.boxBoolean(false);
                }
                file.renameTo(file2);
                c532600Knv.LIZ = FilesKt__UtilsKt.getNameWithoutExtension(file2);
                c532600Knv.LJII = file2.getPath();
                return Boxing.boxBoolean(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.fra.ChooseMusicFragment$adapter$2$1$onLocalClickEdit$2$1$result$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                ToolsLogUtil.d(C432510Gqs.LIZIZ, e.getMessage());
                return Boxing.boxBoolean(false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
