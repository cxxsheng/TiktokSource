package com.ss.android.ugc.aweme.profile.tab2.post_tab.recorder;

import X.C2262461DaD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.ugc.aweme.CreatorDiagnoseSturct;
import com.ss.ugc.aweme.PostReachModule;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.Iterator;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.post_tab.recorder.ProfileLabelRecorder$deleteLabelCache$1", f = "ProfileLabelRecorder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes44.dex */
public final class ProfileLabelRecorder$deleteLabelCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $awemeId;
    public final /* synthetic */ String $uid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileLabelRecorder$deleteLabelCache$1(String str, String str2, Continuation<? super ProfileLabelRecorder$deleteLabelCache$1> continuation) {
        super(2, continuation);
        this.$uid = str;
        this.$awemeId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileLabelRecorder$deleteLabelCache$1(this.$uid, this.$awemeId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<Aweme> items;
        Object next;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FeedItemList feedItemListLIZIZ = C2262461DaD.LIZ.LIZIZ(this.$uid);
            if (feedItemListLIZIZ != null && (items = feedItemListLIZIZ.getItems()) != null) {
                String str = this.$awemeId;
                Iterator<T> it = items.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((Aweme) next).getAid(), str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Aweme aweme = (Aweme) next;
                if (aweme != null) {
                    PostReachModule postReachModule = aweme.postReachModule;
                    if (postReachModule != null) {
                        postReachModule.setCoverTopLeftCorner(null);
                    }
                    CreatorDiagnoseSturct creatorDiagnoseSturct = aweme.creatorDiagnose;
                    if (creatorDiagnoseSturct != null) {
                        creatorDiagnoseSturct.setOutsideDesc(null);
                    }
                }
            }
            ProfileLabelRecorder profileLabelRecorder = ProfileLabelRecorder.LIZ;
            String str2 = this.$uid;
            synchronized (profileLabelRecorder) {
                File fileLIZ = C2262461DaD.LIZ(str2);
                if (fileLIZ != null) {
                    try {
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileLIZ));
                        try {
                            outputStreamWriter.write(GsonProvider.CC.get().getGson().toJson(feedItemListLIZIZ));
                            PandaLog.LIZLLL("PostTabLabelRecorder", "cachePostList() old way success");
                        } catch (OutOfMemoryError e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.rec1.ProfileLabelRecorder$deleteLabelCache$1", "invokeSuspend", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("cachePostList() old way oom error, e: ");
                            sb.append(e.getMessage());
                            PandaLog.LIZIZ("PostTabLabelRecorder", StringBuilderCache.release(sb));
                            FileWriter fileWriter = new FileWriter(fileLIZ);
                            GsonProvider.CC.get().getGson().toJson(feedItemListLIZIZ, fileWriter);
                            fileWriter.flush();
                            fileWriter.close();
                            PandaLog.LIZLLL("PostTabLabelRecorder", "cachePostList() old oom write success");
                        }
                        outputStreamWriter.close();
                        PandaLog.LIZLLL("PostTabLabelRecorder", "cachePostList() old way write success, save cache key");
                        C2262461DaD.LJII(feedItemListLIZIZ);
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab2.pos.rec1.ProfileLabelRecorder$deleteLabelCache$1", "invokeSuspend", "java/io/IOException", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("cachePostList() old way, io exception: ");
                        sb2.append(e2.getMessage());
                        PandaLog.LIZIZ("PostTabLabelRecorder", StringBuilderCache.release(sb2));
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
