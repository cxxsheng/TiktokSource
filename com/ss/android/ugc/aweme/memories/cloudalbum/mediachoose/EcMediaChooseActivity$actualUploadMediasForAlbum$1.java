package com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose;

import X.InterfaceC568000M9j;
import android.content.Context;
import cn.ever.cloud.sdk.entity.EcMedia;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.AlbumType;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity$actualUploadMediasForAlbum$1", f = "EcMediaChooseActivity.kt", i = {}, l = {375}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EcMediaChooseActivity$actualUploadMediasForAlbum$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Pair<Long, String> $album;
    public final /* synthetic */ AlbumType $albumType;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ List<InterfaceC568000M9j> $materials;
    public int label;
    public final /* synthetic */ EcMediaChooseActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EcMediaChooseActivity$actualUploadMediasForAlbum$1(EcMediaChooseActivity ecMediaChooseActivity, Pair<Long, String> pair, List<? extends InterfaceC568000M9j> list, Context context, AlbumType albumType, Continuation<? super EcMediaChooseActivity$actualUploadMediasForAlbum$1> continuation) {
        super(2, continuation);
        this.this$0 = ecMediaChooseActivity;
        this.$album = pair;
        this.$materials = list;
        this.$context = context;
        this.$albumType = albumType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcMediaChooseActivity$actualUploadMediasForAlbum$1(this.this$0, this.$album, this.$materials, this.$context, this.$albumType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0MCX] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CloudAlbumInnerService cloudAlbumInnerService = (CloudAlbumInnerService) this.this$0.h.getValue();
            Pair<Long, String> pair = this.$album;
            List<InterfaceC568000M9j> list = this.$materials;
            ?? r7 = new Function<InterfaceC568000M9j, EcMedia>(this.$context) { // from class: X.0MCX
                {
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
                /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
                @Override // com.google.common.base.Function
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final cn.ever.cloud.sdk.entity.EcMedia apply(X.InterfaceC568000M9j r18) {
                    /*
                        r17 = this;
                        r3 = r18
                        X.0M9j r3 = (X.InterfaceC568000M9j) r3
                        r5 = 0
                        if (r3 == 0) goto L87
                        boolean r0 = r3 instanceof com.bytedance.creativex.mediaimport.repository.api.IMediaItem
                        if (r0 == 0) goto L87
                        com.bytedance.creativex.mediaimport.repository.api.IMediaItem r3 = (com.bytedance.creativex.mediaimport.repository.api.IMediaItem) r3
                        int r15 = r3.getWidth()
                        int r7 = r3.getHeight()
                        com.bytedance.creativex.mediaimport.repository.api.MediaType r0 = r3.getType()
                        com.bytedance.creativex.mediaimport.repository.api.MediaType r4 = com.bytedance.creativex.mediaimport.repository.api.MediaType.VIDEO
                        if (r0 != r4) goto Laf
                        android.net.Uri r0 = r3.getUri()
                        java.lang.String r0 = r0.toString()
                        com.ss.android.vesdk.VEUtils$VEVideoFileInfo r6 = com.ss.android.vesdk.VEUtils.getVideoFileInfo(r0)
                        if (r6 == 0) goto Laf
                        int r1 = r6.rotation
                        r0 = 90
                        java.lang.String r5 = ", "
                        if (r1 == r0) goto L8a
                        r0 = 270(0x10e, float:3.78E-43)
                        if (r1 == r0) goto L8a
                        int r2 = r6.height
                        if (r15 != r2) goto Laf
                        int r14 = r6.width
                        if (r7 != r14) goto Laf
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "ECMediaDataConverter swap: "
                        r1.append(r0)
                        r1.append(r14)
                        r1.append(r5)
                        r1.append(r2)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        X.C501180JeL.LIZ(r0)
                        r15 = r2
                    L59:
                        cn.ever.cloud.sdk.entity.EcMedia r5 = new cn.ever.cloud.sdk.entity.EcMedia
                        long r6 = r3.getId()
                        java.lang.String r8 = r3.getPath()
                        long r1 = r3.LIZJ()
                        r0 = 1000(0x3e8, float:1.401E-42)
                        long r9 = (long) r0
                        long r9 = r9 * r1
                        long r0 = r3.getDuration()
                        java.lang.Long r11 = java.lang.Long.valueOf(r0)
                        com.bytedance.creativex.mediaimport.repository.api.MediaType r0 = r3.getType()
                        if (r0 != r4) goto L88
                        r12 = 2
                    L7a:
                        java.lang.String r13 = r3.getFormat()
                        if (r13 != 0) goto L82
                        java.lang.String r13 = ""
                    L82:
                        r16 = 0
                        r5.<init>(r6, r8, r9, r11, r12, r13, r14, r15, r16)
                    L87:
                        return r5
                    L88:
                        r12 = 1
                        goto L7a
                    L8a:
                        if (r15 <= r7) goto Laf
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "ECMediaDataConverter apply swap: "
                        r1.append(r0)
                        int r0 = r6.rotation
                        r1.append(r0)
                        r1.append(r5)
                        r1.append(r15)
                        r1.append(r5)
                        r1.append(r7)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        X.C501180JeL.LIZ(r0)
                        r14 = r7
                        goto L59
                    Laf:
                        r14 = r15
                        r15 = r7
                        goto L59
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0MCX.apply(java.lang.Object):java.lang.Object");
                }
            };
            AlbumType albumType = this.$albumType;
            EcMediaChooseActivity ecMediaChooseActivity = this.this$0;
            String str = ecMediaChooseActivity.k;
            ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(ecMediaChooseActivity, 580);
            ALambdaS888S0100000_4 aLambdaS888S0100000_42 = new ALambdaS888S0100000_4(this.this$0, 581);
            this.label = 1;
            if (cloudAlbumInnerService.LJJIZ(pair, list, r7, albumType, str, aLambdaS888S0100000_4, aLambdaS888S0100000_42, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
