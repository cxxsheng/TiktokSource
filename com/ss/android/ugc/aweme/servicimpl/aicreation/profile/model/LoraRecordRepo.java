package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model;

import X.C0GPE;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes2.dex */
public final class LoraRecordRepo {
    public final AtomicReference<Pair<Long, Boolean>> LIZ = new AtomicReference<>(TuplesKt.to(0L, Boolean.TRUE));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(LivePhotoEditExperiments.DEFAULT));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(502));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(501));
    public final Mutex LJ = MutexKt.Mutex$default(false, 1, null);

    public final List<AigcGenerationStruct> LJFF() {
        return (List) this.LIZIZ.getValue();
    }

    public final C0GPE LJI() {
        return (C0GPE) this.LIZLLL.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(kotlin.coroutines.Continuation<? super java.util.List<com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct>> r14) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$preloadLoraRecord$1
            r4 = r13
            if (r0 == 0) goto L43
            r12 = r14
            com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$preloadLoraRecord$1 r12 = (com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$preloadLoraRecord$1) r12
            int r2 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L43
            int r2 = r2 - r1
            r12.label = r2
        L13:
            java.lang.Object r3 = r12.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r0 = 1
            if (r1 == 0) goto L28
            if (r1 != r0) goto L49
            kotlin.ResultKt.throwOnFailure(r3)
        L23:
            X.0GP0 r3 = (X.C0GP0) r3
            java.util.List<com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct> r0 = r3.LIZ
            return r0
        L28:
            kotlin.ResultKt.throwOnFailure(r3)
            r6 = 15
            java.util.List r7 = kotlin.collections.CollectionsKt.emptyList()
            java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
            r5 = 0
            r12.label = r0
            r9 = 1
            java.lang.String r10 = "record_list"
            r11 = r5
            java.lang.Object r3 = r4.LIZIZ(r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto L23
            return r2
        L43:
            com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$preloadLoraRecord$1 r12 = new com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$preloadLoraRecord$1
            r12.<init>(r4, r14)
            goto L13
        L49:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo.LJII(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.util.List<java.lang.String> r14, kotlin.coroutines.Continuation<? super java.util.List<com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct>> r15) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$fetchLoraWallData$1
            r4 = r13
            if (r0 == 0) goto L4a
            r12 = r15
            com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$fetchLoraWallData$1 r12 = (com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$fetchLoraWallData$1) r12
            int r2 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4a
            int r2 = r2 - r1
            r12.label = r2
        L13:
            java.lang.Object r3 = r12.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r1 = 1
            if (r0 == 0) goto L28
            if (r0 != r1) goto L50
            kotlin.ResultKt.throwOnFailure(r3)
        L23:
            X.0GP0 r3 = (X.C0GP0) r3
            java.util.List<com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct> r0 = r3.LIZ
            return r0
        L28:
            kotlin.ResultKt.throwOnFailure(r3)
            r6 = 15
            com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum r0 = com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum.AiGenerationTaskStatusFinished
            int r0 = r0.getValue()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.util.List r7 = kotlin.collections.CollectionsKt.listOf(r0)
            java.lang.String r10 = "lora_wall"
            r5 = 0
            r12.label = r1
            r9 = 1
            r8 = r14
            r11 = r5
            java.lang.Object r3 = r4.LIZIZ(r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto L23
            return r2
        L4a:
            com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$fetchLoraWallData$1 r12 = new com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$fetchLoraWallData$1
            r12.<init>(r4, r15)
            goto L13
        L50:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo.LIZLLL(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<AigcGenerationStruct> LJ(List<AigcGenerationStruct> list, List<Integer> list2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AigcGenerationStruct aigcGenerationStruct = (AigcGenerationStruct) obj;
            List<AigcGenerationStruct> list3 = (List) this.LIZJ.getValue();
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                for (AigcGenerationStruct aigcGenerationStruct2 : list3) {
                    if (!Intrinsics.areEqual(aigcGenerationStruct2.m807getTaskIdImpl(), aigcGenerationStruct.m807getTaskIdImpl()) || !Intrinsics.areEqual(aigcGenerationStruct2.getModelIdImpl(), aigcGenerationStruct.getModelIdImpl())) {
                    }
                }
            }
            if (!list2.isEmpty()) {
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        Integer taskStatusImpl = aigcGenerationStruct.getTaskStatusImpl();
                        if (taskStatusImpl == null || iIntValue != taskStatusImpl.intValue()) {
                        }
                    }
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJ(java.util.List<com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct> r14, kotlin.coroutines.Continuation<? super java.lang.Boolean> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$removeLoraRecord$1
            if (r0 == 0) goto L35
            r3 = r15
            com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$removeLoraRecord$1 r3 = (com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$removeLoraRecord$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L35
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r7 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r4 = 2
            r6 = 1
            r8 = 0
            if (r0 == 0) goto L4f
            if (r0 == r6) goto L43
            if (r0 != r4) goto L3b
            java.lang.Object r5 = r3.L$3
            kotlinx.coroutines.sync.Mutex r5 = (kotlinx.coroutines.sync.Mutex) r5
            java.lang.Object r2 = r3.L$2
            java.lang.Object r14 = r3.L$1
            java.util.List r14 = (java.util.List) r14
            java.lang.Object r1 = r3.L$0
            com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo r1 = (com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto Laa
        L35:
            com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$removeLoraRecord$1 r3 = new com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$removeLoraRecord$1
            r3.<init>(r13, r15)
            goto L12
        L3b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L43:
            java.lang.Object r14 = r3.L$1
            java.util.List r14 = (java.util.List) r14
            java.lang.Object r1 = r3.L$0
            com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo r1 = (com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L8d
        L4f:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r1 = r14.iterator()
        L5b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct r0 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct) r0
            java.lang.String r0 = r0.m807getTaskIdImpl()
            if (r0 == 0) goto L5b
            r5.add(r0)
            goto L5b
        L71:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0GDy r0 = r0.LJJJI()
            X.0GFI r1 = r0.LIZ()
            com.ss.android.ugc.aweme.aicreation.lora.AITaskDeleteScene r0 = com.ss.android.ugc.aweme.aicreation.lora.AITaskDeleteScene.LoraHistory
            r3.L$0 = r13
            r3.L$1 = r14
            r3.label = r6
            java.lang.Object r7 = r1.LIZJ(r5, r0, r3)
            if (r7 != r2) goto L8c
            return r2
        L8c:
            r1 = r13
        L8d:
            r0 = r7
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Ld7
            kotlinx.coroutines.sync.Mutex r5 = r1.LJ
            r3.L$0 = r1
            r3.L$1 = r14
            r3.L$2 = r7
            r3.L$3 = r5
            r3.label = r4
            java.lang.Object r0 = r5.lock(r8, r3)
            if (r0 != r2) goto La9
            return r2
        La9:
            r2 = r7
        Laa:
            kotlin.Lazy r0 = r1.LIZJ     // Catch: java.lang.Throwable -> Ld2
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Ld2
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> Ld2
            r0.addAll(r14)     // Catch: java.lang.Throwable -> Ld2
            r5.unlock(r8)
            boolean r0 = com.ss.android.ugc.aweme.property.AICreationCancelInProgressTask.LIZIZ()
            if (r0 == 0) goto Ld1
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            kotlinx.coroutines.CoroutineScope r7 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$cleanDraftForRunningTasks$1 r10 = new com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$cleanDraftForRunningTasks$1
            r10.<init>(r14, r8)
            r11 = 3
            r9 = r8
            r12 = r8
            kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
        Ld1:
            return r2
        Ld2:
            r0 = move-exception
            r5.unlock(r8)
            throw r0
        Ld7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo.LJIIJ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(int r16, int r17, java.util.List<java.lang.Integer> r18, java.util.List<java.lang.String> r19, boolean r20, java.lang.String r21, boolean r22, kotlin.coroutines.Continuation<? super X.C0GP0> r23) throws java.lang.Throwable {
        /*
            r15 = this;
            r4 = r23
            r10 = r19
            r7 = r16
            r12 = r21
            r9 = r18
            r8 = r17
            r11 = r20
            r0 = r22
            boolean r1 = r4 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$fetchLoraRecordWithLock$1
            if (r1 == 0) goto L38
            r14 = r4
            com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$fetchLoraRecordWithLock$1 r14 = (com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$fetchLoraRecordWithLock$1) r14
            int r3 = r14.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r3 & r2
            if (r1 == 0) goto L38
            int r3 = r3 - r2
            r14.label = r3
        L22:
            java.lang.Object r2 = r14.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r14.label
            r4 = 2
            r13 = 1
            r3 = 0
            if (r1 == 0) goto L66
            if (r1 == r13) goto L46
            if (r1 != r4) goto L3e
            java.lang.Object r1 = r14.L$0
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            goto L9d
        L38:
            com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$fetchLoraRecordWithLock$1 r14 = new com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$fetchLoraRecordWithLock$1
            r14.<init>(r15, r4)
            goto L22
        L3e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L46:
            boolean r0 = r14.Z$1
            boolean r11 = r14.Z$0
            int r8 = r14.I$1
            int r7 = r14.I$0
            java.lang.Object r1 = r14.L$4
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r12 = r14.L$3
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r10 = r14.L$2
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r9 = r14.L$1
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r6 = r14.L$0
            com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo r6 = (com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo) r6
            kotlin.ResultKt.throwOnFailure(r2)
            goto L87
        L66:
            kotlin.ResultKt.throwOnFailure(r2)
            kotlinx.coroutines.sync.Mutex r1 = r15.LJ
            r14.L$0 = r15
            r14.L$1 = r9
            r14.L$2 = r10
            r14.L$3 = r12
            r14.L$4 = r1
            r14.I$0 = r7
            r14.I$1 = r8
            r14.Z$0 = r11
            r14.Z$1 = r0
            r14.label = r13
            java.lang.Object r2 = r1.lock(r3, r14)
            if (r2 != r5) goto L86
            return r5
        L86:
            r6 = r15
        L87:
            if (r0 != 0) goto L8a
            r13 = 0
        L8a:
            r14.L$0 = r1     // Catch: java.lang.Throwable -> La8
            r14.L$1 = r3     // Catch: java.lang.Throwable -> La8
            r14.L$2 = r3     // Catch: java.lang.Throwable -> La8
            r14.L$3 = r3     // Catch: java.lang.Throwable -> La8
            r14.L$4 = r3     // Catch: java.lang.Throwable -> La8
            r14.label = r4     // Catch: java.lang.Throwable -> La8
            java.lang.Object r2 = r6.LIZ(r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> La8
            if (r2 != r5) goto La0
            return r5
        L9d:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Throwable -> La6
        La0:
            X.0GP0 r2 = (X.C0GP0) r2     // Catch: java.lang.Throwable -> La6
            r1.unlock(r3)
            return r2
        La6:
            r0 = move-exception
            goto La9
        La8:
            r0 = move-exception
        La9:
            r1.unlock(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo.LIZIZ(int, int, java.util.List, java.util.List, boolean, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(int r22, int r23, java.util.List<java.lang.Integer> r24, java.util.List<java.lang.String> r25, boolean r26, java.lang.String r27, boolean r28, kotlin.coroutines.Continuation<? super X.C0GP0> r29) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo.LIZ(int, int, java.util.List, java.util.List, boolean, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0215  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(long r30, long r32, java.util.List<java.lang.Integer> r34, java.util.List<java.lang.String> r35, int r36, java.lang.String r37, boolean r38, kotlin.coroutines.Continuation<? super X.C0GP0> r39) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo.LJIIIIZZ(long, long, java.util.List, java.util.List, int, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
