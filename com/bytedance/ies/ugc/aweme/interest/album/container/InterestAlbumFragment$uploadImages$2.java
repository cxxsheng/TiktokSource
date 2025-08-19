package com.bytedance.ies.ugc.aweme.interest.album.container;

import X.C0G9J;
import X.C411820Fyb;
import com.bytedance.ies.ugc.aweme.interest.api.AddMediaListResponse;
import com.bytedance.ies.ugc.aweme.interest.api.AlbumAddMediaRequest;
import com.bytedance.ies.ugc.aweme.interest.api.InterestAlbumApi;
import com.bytedance.ies.ugc.aweme.interest.api.MediaType;
import com.bytedance.ies.ugc.aweme.interest.api.UploadMediaInfo;
import com.ss.bduploader.BDImageXInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.container.InterestAlbumFragment$uploadImages$2", f = "InterestAlbumFragment.kt", i = {}, l = {283}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InterestAlbumFragment$uploadImages$2 extends SuspendLambda implements Function1<Continuation<? super AddMediaListResponse>, Object> {
    public final /* synthetic */ List<C0G9J> $uploadList;
    public int label;
    public final /* synthetic */ InterestAlbumFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestAlbumFragment$uploadImages$2(InterestAlbumFragment interestAlbumFragment, List<C0G9J> list, Continuation<? super InterestAlbumFragment$uploadImages$2> continuation) {
        super(1, continuation);
        this.this$0 = interestAlbumFragment;
        this.$uploadList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InterestAlbumFragment$uploadImages$2(this.this$0, this.$uploadList, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AddMediaListResponse> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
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
            InterestAlbumApi.LIZ.getClass();
            InterestAlbumApi interestAlbumApiLIZ = C411820Fyb.LIZ();
            String str2 = (String) this.this$0.c.getValue();
            String activityId = this.this$0.getActivityId();
            List<C0G9J> list = this.$uploadList;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C0G9J c0g9j : list) {
                int value = MediaType.PHOTO.getValue();
                BDImageXInfo bDImageXInfo = c0g9j.LIZ;
                if (bDImageXInfo != null) {
                    str = bDImageXInfo.mImageTosKey;
                } else {
                    str = null;
                }
                arrayList.add(new UploadMediaInfo(value, str));
            }
            AlbumAddMediaRequest albumAddMediaRequest = new AlbumAddMediaRequest(str2, activityId, arrayList);
            this.label = 1;
            obj = interestAlbumApiLIZ.addMedia(albumAddMediaRequest, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
