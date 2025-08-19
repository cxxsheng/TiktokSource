package com.ss.android.ugc.aweme.tools.infini.xbiz;

import X.C2268221DjV;
import X.C500380Jd3;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.shortvideo.edit.IUploadInfoService;
import com.ss.android.ugc.aweme.shortvideo.util.UploadInfoServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.xbiz.CreationXBizEditComponent$watchOldEvents$10", f = "CreationXBizEditComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class CreationXBizEditComponent$watchOldEvents$10 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CreationXBizEditComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreationXBizEditComponent$watchOldEvents$10(CreationXBizEditComponent creationXBizEditComponent, Continuation<? super CreationXBizEditComponent$watchOldEvents$10> continuation) {
        super(2, continuation);
        this.this$0 = creationXBizEditComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreationXBizEditComponent$watchOldEvents$10(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IUploadInfoService iUploadInfoServiceLIZJ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUploadInfoService.class, false);
            if (serviceFromMap != null) {
                iUploadInfoServiceLIZJ = (IUploadInfoService) serviceFromMap;
            } else {
                iUploadInfoServiceLIZJ = UploadInfoServiceImpl.LIZJ();
            }
            String strLIZ = iUploadInfoServiceLIZJ.LIZ(this.this$0.s0().getCreationData(), false);
            if (!StringsKt__StringsKt.isBlank(strLIZ)) {
                C2268221DjV.LIZ().LJIJ();
                CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
                String creationId = this.this$0.s0().getCreationData().getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                creationXBizServiceImpl.LIZIZ(new XBizEvent.EditEffectEvent(creationId, new ArrayList(StringsKt__StringsKt.split$default((CharSequence) strLIZ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)), true, XBizEvent.EditEffectEvent.FromType.UNCLASSIFIED));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
