package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.C0KP4;
import X.C0KP5;
import X.C1G59;
import X.C521100KOz;
import X.C701690RXo;
import X.C755800Te3;
import X.InterfaceC744940T3x;
import X.InterfaceC755910TeE;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.port.internal.ShareMsgParam;
import com.ss.android.ugc.aweme.publish.AbsTask;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.EditModelDataProvider;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS17S1400000_12;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes11.dex */
public final class ShareMsgTask extends AbsTask<InterfaceC755910TeE, Boolean> {
    public static final ConcurrentHashMap<String, Job> r = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> s = new ConcurrentHashMap<>();

    /* renamed from: t, reason: collision with root package name */
    public static final Lazy<Executor> f13706t = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(823));
    public CallbackRunnable _d_p;
    public final Context p;
    public final List<Object> q;

    @Override // com.ss.android.ugc.aweme.publish.AbsTask
    public final C0KP4<Boolean> LIZLLL() {
        P p = this.c;
        if (p instanceof C755800Te3) {
            return (C0KP4) BuildersKt__BuildersKt.runBlocking$default(null, new ShareMsgTask$onExecute$1(this, null), 1, null);
        }
        if (p instanceof ShareMsgParam) {
            return (C0KP4) BuildersKt__BuildersKt.runBlocking$default(null, new ShareMsgTask$onExecute$2(this, null), 1, null);
        }
        C521100KOz c521100KOz = AbsTask.n;
        C0KP5 c0kp5 = C0KP4.LIZ;
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("param is null");
        c521100KOz.getClass();
        return C521100KOz.LIZ(c0kp5, null, illegalArgumentException);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMsgTask(Context context) {
        super("share_panel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.p = context;
        this.q = new ArrayList();
    }

    public static boolean LJIILIIL(InterfaceC744940T3x interfaceC744940T3x) {
        if (interfaceC744940T3x instanceof InfiniCreationDataProvider) {
            if (((InfiniCreationDataProvider) interfaceC744940T3x).LIZ.getEditorData().getAudioData().getMusic() == null) {
                return true;
            }
            return false;
        }
        if ((interfaceC744940T3x instanceof EditModelDataProvider) && C701690RXo.LJ().LIZ == null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIIZ(X.InterfaceC744940T3x r3) {
        /*
            java.lang.String r0 = "dataProvider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = r3.Sk()
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r0)
            r2 = 0
            if (r0 == 0) goto L60
            boolean r0 = r3.LJIJ()
            if (r0 != 0) goto L60
            boolean r0 = r3.hs()
            if (r0 != 0) goto L60
            boolean r0 = r3.Km()
            if (r0 != 0) goto L60
            boolean r0 = r3.LJJIIJ()
            if (r0 != 0) goto L60
            boolean r0 = r3.pn()
            if (r0 != 0) goto L60
            boolean r0 = r3.isMvThemeVideoType()
            if (r0 != 0) goto L60
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider
            if (r0 == 0) goto L76
            r0 = r3
            com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider r0 = (com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r0.LIZ
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLZZZIL(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C759160TjT.LIZJ(r0)
            if (r0 == 0) goto L61
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.a(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C759160TjT.LIZJ(r0)
            if (r0 == 0) goto L61
            boolean r0 = LJIILIIL(r3)
        L5d:
            if (r0 == 0) goto L60
        L5f:
            r2 = 1
        L60:
            return r2
        L61:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLZZZZ(r1)
            if (r0 != 0) goto L5f
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r1.getEditorData()
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel r0 = r0.getAudioData()
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r0.getMusic()
            if (r0 != 0) goto L60
            goto L5f
        L76:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.EditModelDataProvider
            if (r0 == 0) goto L60
            r0 = r3
            com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.EditModelDataProvider r0 = (com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.EditModelDataProvider) r0
            boolean r0 = r0.LJFF()
            if (r0 != 0) goto L88
            boolean r0 = LJIILIIL(r3)
            goto L5d
        L88:
            X.0RXo r0 = X.C701690RXo.LJ()
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r0.LIZ
            if (r0 != 0) goto L60
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask.LJIIIZ(X.0T3x):boolean");
    }

    public final Object LJIIJ(ShareMsgParam shareMsgParam, Continuation<? super String> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        String str = shareMsgParam.LIZIZ;
        ConcurrentHashMap<String, Job> concurrentHashMap = r;
        if (concurrentHashMap.containsKey(str)) {
            ToolsLogBusiness.SendMsg sendMsg = ToolsLogBusiness.SendMsg.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===> latest compile job found, key: ");
            sb.append(str);
            sb.append(' ');
            C1G59.LIZLLL(sendMsg, "send_msg", StringBuilderCache.release(sb));
            Job job = concurrentHashMap.get(str);
            Intrinsics.checkNotNull(job);
            job.invokeOnCompletion(new ALambdaS44S1300000_12(str, (String) safeContinuation, (Continuation<? super String>) shareMsgParam, (ShareMsgParam) this, (ShareMsgTask) 30));
        } else {
            concurrentHashMap.put(str, BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ShareMsgTask$launchCompileJob$2(shareMsgParam, this, safeContinuation, null), 3, null));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final Object LJIIJJI(C755800Te3 c755800Te3, Continuation<? super String> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        CreationData creationData = c755800Te3.LIZ;
        InfiniPackData infiniPackData = c755800Te3.LJ;
        String str = c755800Te3.LIZIZ;
        if ((creationData.getEditorData().getAudioData().getMusic() != null && CreationReviewerExtKt.LLZZLLIL(creationData) && ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getType() == InfiniResourceMode.IMAGE && !CreationReviewerExtKt.LLZZZZ(creationData)) || CreationReviewerExtKt.LLLLILI(creationData)) {
            infiniPackData.setMode(InfiniPackMode.SINGLE_VIDEO);
        }
        ConcurrentHashMap<String, Job> concurrentHashMap = r;
        if (concurrentHashMap.containsKey(str)) {
            ToolsLogBusiness.SendMsg sendMsg = ToolsLogBusiness.SendMsg.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===> latest compile job found, key: ");
            sb.append(str);
            sb.append(' ');
            C1G59.LIZLLL(sendMsg, "infini_send_msg", StringBuilderCache.release(sb));
            Job job = concurrentHashMap.get(str);
            Intrinsics.checkNotNull(job);
            job.invokeOnCompletion(new ALambdaS17S1400000_12(infiniPackData, (InfiniPackData) str, (String) safeContinuation, (Continuation<? super String>) this, (ShareMsgTask) creationData, (CreationData) 6));
        } else {
            concurrentHashMap.put(str, LJIIL(creationData, infiniPackData, str, safeContinuation));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final Job LJIIL(CreationData creationData, InfiniPackData infiniPackData, String str, Continuation continuation) {
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ShareMsgTask$launchCompileJob$1(str, creationData, this, infiniPackData, continuation, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x025b A[Catch: Exception -> 0x02ce, TryCatch #1 {Exception -> 0x02ce, blocks: (B:89:0x0257, B:91:0x025b), top: B:112:0x0257 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x028f A[Catch: Exception -> 0x02cc, TryCatch #2 {Exception -> 0x02cc, blocks: (B:94:0x0275, B:95:0x0278, B:96:0x027a, B:98:0x028f, B:99:0x02c6), top: B:114:0x0275 }] */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.content.Intent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(X.C755800Te3 r13, java.lang.String r14, java.lang.String r15, kotlin.coroutines.Continuation<? super android.content.Intent> r16) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask.LJIIIIZZ(X.0Te3, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
