package com.ss.android.ugc.aweme.choosemusic.discoverynew;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryRepo$getNewMusicDiscoveryList$4", f = "NewMusicDiscoveryRepo.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NewMusicDiscoveryRepo$getNewMusicDiscoveryList$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Integer $collectionCount;
    public final /* synthetic */ String $collectionCursor;
    public final /* synthetic */ boolean $needBanner;
    public final /* synthetic */ String $playlistId;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NewMusicDiscoveryRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMusicDiscoveryRepo$getNewMusicDiscoveryList$4(NewMusicDiscoveryRepo newMusicDiscoveryRepo, String str, Integer num, String str2, boolean z, Continuation<? super NewMusicDiscoveryRepo$getNewMusicDiscoveryList$4> continuation) {
        super(2, continuation);
        this.this$0 = newMusicDiscoveryRepo;
        this.$collectionCursor = str;
        this.$collectionCount = num;
        this.$playlistId = str2;
        this.$needBanner = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NewMusicDiscoveryRepo$getNewMusicDiscoveryList$4 newMusicDiscoveryRepo$getNewMusicDiscoveryList$4 = new NewMusicDiscoveryRepo$getNewMusicDiscoveryList$4(this.this$0, this.$collectionCursor, this.$collectionCount, this.$playlistId, this.$needBanner, continuation);
        newMusicDiscoveryRepo$getNewMusicDiscoveryList$4.L$0 = obj;
        return newMusicDiscoveryRepo$getNewMusicDiscoveryList$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            NewMusicDiscoveryRepo newMusicDiscoveryRepo = this.this$0;
            newMusicDiscoveryRepo.LJFF = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(newMusicDiscoveryRepo, this.$collectionCursor, this.$collectionCount, this.$playlistId, this.$needBanner, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryRepo$getNewMusicDiscoveryList$4$1", f = "NewMusicDiscoveryRepo.kt", i = {0}, l = {56}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryRepo$getNewMusicDiscoveryList$4$1, reason: invalid class name */
    /* loaded from: classes44.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Integer $collectionCount;
        public final /* synthetic */ String $collectionCursor;
        public final /* synthetic */ boolean $needBanner;
        public final /* synthetic */ String $playlistId;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ NewMusicDiscoveryRepo this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NewMusicDiscoveryRepo newMusicDiscoveryRepo, String str, Integer num, String str2, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = newMusicDiscoveryRepo;
            this.$collectionCursor = str;
            this.$collectionCount = num;
            this.$playlistId = str2;
            this.$needBanner = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$collectionCursor, this.$collectionCount, this.$playlistId, this.$needBanner, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0077 A[Catch: Exception -> 0x01c7, TryCatch #0 {Exception -> 0x01c7, blocks: (B:12:0x003a, B:13:0x003d, B:15:0x0053, B:19:0x005e, B:23:0x0073, B:33:0x00a0, B:34:0x00b5, B:36:0x00bb, B:38:0x00c3, B:39:0x00c7, B:41:0x00cd, B:43:0x00e9, B:44:0x00ed, B:45:0x0101, B:47:0x0107, B:49:0x0111, B:51:0x011f, B:52:0x0126, B:54:0x012c, B:55:0x013d, B:57:0x0143, B:59:0x0155, B:61:0x015e, B:64:0x0166, B:66:0x016e, B:67:0x0170, B:68:0x017e, B:70:0x0184, B:72:0x018f, B:73:0x0193, B:75:0x0199, B:77:0x019f, B:79:0x01ae, B:83:0x01b7, B:58:0x0151, B:24:0x0077, B:25:0x0087, B:27:0x008d, B:32:0x0099, B:9:0x0019), top: B:92:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00bb A[Catch: Exception -> 0x01c7, TryCatch #0 {Exception -> 0x01c7, blocks: (B:12:0x003a, B:13:0x003d, B:15:0x0053, B:19:0x005e, B:23:0x0073, B:33:0x00a0, B:34:0x00b5, B:36:0x00bb, B:38:0x00c3, B:39:0x00c7, B:41:0x00cd, B:43:0x00e9, B:44:0x00ed, B:45:0x0101, B:47:0x0107, B:49:0x0111, B:51:0x011f, B:52:0x0126, B:54:0x012c, B:55:0x013d, B:57:0x0143, B:59:0x0155, B:61:0x015e, B:64:0x0166, B:66:0x016e, B:67:0x0170, B:68:0x017e, B:70:0x0184, B:72:0x018f, B:73:0x0193, B:75:0x0199, B:77:0x019f, B:79:0x01ae, B:83:0x01b7, B:58:0x0151, B:24:0x0077, B:25:0x0087, B:27:0x008d, B:32:0x0099, B:9:0x0019), top: B:92:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00cd A[Catch: Exception -> 0x01c7, TryCatch #0 {Exception -> 0x01c7, blocks: (B:12:0x003a, B:13:0x003d, B:15:0x0053, B:19:0x005e, B:23:0x0073, B:33:0x00a0, B:34:0x00b5, B:36:0x00bb, B:38:0x00c3, B:39:0x00c7, B:41:0x00cd, B:43:0x00e9, B:44:0x00ed, B:45:0x0101, B:47:0x0107, B:49:0x0111, B:51:0x011f, B:52:0x0126, B:54:0x012c, B:55:0x013d, B:57:0x0143, B:59:0x0155, B:61:0x015e, B:64:0x0166, B:66:0x016e, B:67:0x0170, B:68:0x017e, B:70:0x0184, B:72:0x018f, B:73:0x0193, B:75:0x0199, B:77:0x019f, B:79:0x01ae, B:83:0x01b7, B:58:0x0151, B:24:0x0077, B:25:0x0087, B:27:0x008d, B:32:0x0099, B:9:0x0019), top: B:92:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x012c A[Catch: Exception -> 0x01c7, TryCatch #0 {Exception -> 0x01c7, blocks: (B:12:0x003a, B:13:0x003d, B:15:0x0053, B:19:0x005e, B:23:0x0073, B:33:0x00a0, B:34:0x00b5, B:36:0x00bb, B:38:0x00c3, B:39:0x00c7, B:41:0x00cd, B:43:0x00e9, B:44:0x00ed, B:45:0x0101, B:47:0x0107, B:49:0x0111, B:51:0x011f, B:52:0x0126, B:54:0x012c, B:55:0x013d, B:57:0x0143, B:59:0x0155, B:61:0x015e, B:64:0x0166, B:66:0x016e, B:67:0x0170, B:68:0x017e, B:70:0x0184, B:72:0x018f, B:73:0x0193, B:75:0x0199, B:77:0x019f, B:79:0x01ae, B:83:0x01b7, B:58:0x0151, B:24:0x0077, B:25:0x0087, B:27:0x008d, B:32:0x0099, B:9:0x0019), top: B:92:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0151 A[Catch: Exception -> 0x01c7, TryCatch #0 {Exception -> 0x01c7, blocks: (B:12:0x003a, B:13:0x003d, B:15:0x0053, B:19:0x005e, B:23:0x0073, B:33:0x00a0, B:34:0x00b5, B:36:0x00bb, B:38:0x00c3, B:39:0x00c7, B:41:0x00cd, B:43:0x00e9, B:44:0x00ed, B:45:0x0101, B:47:0x0107, B:49:0x0111, B:51:0x011f, B:52:0x0126, B:54:0x012c, B:55:0x013d, B:57:0x0143, B:59:0x0155, B:61:0x015e, B:64:0x0166, B:66:0x016e, B:67:0x0170, B:68:0x017e, B:70:0x0184, B:72:0x018f, B:73:0x0193, B:75:0x0199, B:77:0x019f, B:79:0x01ae, B:83:0x01b7, B:58:0x0151, B:24:0x0077, B:25:0x0087, B:27:0x008d, B:32:0x0099, B:9:0x0019), top: B:92:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:61:0x015e A[Catch: Exception -> 0x01c7, TryCatch #0 {Exception -> 0x01c7, blocks: (B:12:0x003a, B:13:0x003d, B:15:0x0053, B:19:0x005e, B:23:0x0073, B:33:0x00a0, B:34:0x00b5, B:36:0x00bb, B:38:0x00c3, B:39:0x00c7, B:41:0x00cd, B:43:0x00e9, B:44:0x00ed, B:45:0x0101, B:47:0x0107, B:49:0x0111, B:51:0x011f, B:52:0x0126, B:54:0x012c, B:55:0x013d, B:57:0x0143, B:59:0x0155, B:61:0x015e, B:64:0x0166, B:66:0x016e, B:67:0x0170, B:68:0x017e, B:70:0x0184, B:72:0x018f, B:73:0x0193, B:75:0x0199, B:77:0x019f, B:79:0x01ae, B:83:0x01b7, B:58:0x0151, B:24:0x0077, B:25:0x0087, B:27:0x008d, B:32:0x0099, B:9:0x0019), top: B:92:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0163  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0184 A[Catch: Exception -> 0x01c7, TryCatch #0 {Exception -> 0x01c7, blocks: (B:12:0x003a, B:13:0x003d, B:15:0x0053, B:19:0x005e, B:23:0x0073, B:33:0x00a0, B:34:0x00b5, B:36:0x00bb, B:38:0x00c3, B:39:0x00c7, B:41:0x00cd, B:43:0x00e9, B:44:0x00ed, B:45:0x0101, B:47:0x0107, B:49:0x0111, B:51:0x011f, B:52:0x0126, B:54:0x012c, B:55:0x013d, B:57:0x0143, B:59:0x0155, B:61:0x015e, B:64:0x0166, B:66:0x016e, B:67:0x0170, B:68:0x017e, B:70:0x0184, B:72:0x018f, B:73:0x0193, B:75:0x0199, B:77:0x019f, B:79:0x01ae, B:83:0x01b7, B:58:0x0151, B:24:0x0077, B:25:0x0087, B:27:0x008d, B:32:0x0099, B:9:0x0019), top: B:92:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01ae A[Catch: Exception -> 0x01c7, TryCatch #0 {Exception -> 0x01c7, blocks: (B:12:0x003a, B:13:0x003d, B:15:0x0053, B:19:0x005e, B:23:0x0073, B:33:0x00a0, B:34:0x00b5, B:36:0x00bb, B:38:0x00c3, B:39:0x00c7, B:41:0x00cd, B:43:0x00e9, B:44:0x00ed, B:45:0x0101, B:47:0x0107, B:49:0x0111, B:51:0x011f, B:52:0x0126, B:54:0x012c, B:55:0x013d, B:57:0x0143, B:59:0x0155, B:61:0x015e, B:64:0x0166, B:66:0x016e, B:67:0x0170, B:68:0x017e, B:70:0x0184, B:72:0x018f, B:73:0x0193, B:75:0x0199, B:77:0x019f, B:79:0x01ae, B:83:0x01b7, B:58:0x0151, B:24:0x0077, B:25:0x0087, B:27:0x008d, B:32:0x0099, B:9:0x0019), top: B:92:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x01b3  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x01b6  */
        /* JADX WARN: Type inference failed for: r0v28, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v29, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r0v51, types: [java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Exception {
            /*
                Method dump skipped, instructions count: 498
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryRepo$getNewMusicDiscoveryList$4.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
