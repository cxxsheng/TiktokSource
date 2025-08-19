package com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder;

import X.AbstractC425740Gfx;
import X.C425750Gfy;
import X.C425760Gfz;
import X.C425770Gg0;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.CoverLoadType;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxMob;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.io.File;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.AwemeDraftPreviewHolder$bindVideoThumbnail$1", f = "AwemeDraftPreviewHolder.kt", i = {}, l = {464}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AwemeDraftPreviewHolder$bindVideoThumbnail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $loadStartTime;
    public int label;
    public final /* synthetic */ AwemeDraftPreviewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeDraftPreviewHolder$bindVideoThumbnail$1(AwemeDraftPreviewHolder awemeDraftPreviewHolder, long j, Continuation<? super AwemeDraftPreviewHolder$bindVideoThumbnail$1> continuation) {
        super(2, continuation);
        this.this$0 = awemeDraftPreviewHolder;
        this.$loadStartTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemeDraftPreviewHolder$bindVideoThumbnail$1(this.this$0, this.$loadStartTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object tag;
        String strLJJIJIIJI;
        boolean z;
        CoverLoadType coverLoadType;
        boolean z2;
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
            AwemeDraftPreviewHolder$bindVideoThumbnail$1$cover$1 awemeDraftPreviewHolder$bindVideoThumbnail$1$cover$1 = new AwemeDraftPreviewHolder$bindVideoThumbnail$1$cover$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, awemeDraftPreviewHolder$bindVideoThumbnail$1$cover$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AbstractC425740Gfx abstractC425740Gfx = (AbstractC425740Gfx) obj;
        SimpleDraweeView simpleDraweeView = this.this$0.g;
        if (simpleDraweeView != null) {
            tag = simpleDraweeView.getTag();
        } else {
            tag = null;
        }
        AwemeDraft awemeDraft = (AwemeDraft) this.this$0.a;
        if (awemeDraft != null) {
            strLJJIJIIJI = awemeDraft.LJJIJIIJI();
        } else {
            strLJJIJIIJI = null;
        }
        if (!Intrinsics.areEqual(tag, strLJJIJIIJI)) {
            return Unit.INSTANCE;
        }
        AwemeDraftPreviewHolder awemeDraftPreviewHolder = this.this$0;
        long j = this.$loadStartTime;
        awemeDraftPreviewHolder.getClass();
        if (abstractC425740Gfx instanceof C425750Gfy) {
            coverLoadType = CoverLoadType.BACKUP;
            z = true;
            z2 = true;
        } else {
            z = false;
            if (abstractC425740Gfx instanceof C425760Gfz) {
                BriefAwemeDraft briefAwemeDraft = awemeDraftPreviewHolder.a;
                if (briefAwemeDraft != null) {
                    String str = abstractC425740Gfx.LIZ;
                    String strLJJIJIIJI2 = ((AwemeDraft) briefAwemeDraft).LJJIJIIJI();
                    Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI2, "getDraftPrimaryKey(...)");
                    if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) strLJJIJIIJI2, false, 2, (Object) null)) {
                        z = true;
                    }
                }
                z2 = !Boolean.valueOf(z).booleanValue();
                coverLoadType = CoverLoadType.FILE;
                z = true;
            } else if (abstractC425740Gfx instanceof C425770Gg0) {
                coverLoadType = CoverLoadType.NONE;
                z2 = true;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        Set<String> set = DraftBoxMob.LIZ;
        BriefAwemeDraft mData = awemeDraftPreviewHolder.a;
        Intrinsics.checkNotNullExpressionValue(mData, "mData");
        DraftBoxMob.LIZJ(z, coverLoadType, j, mData, z2);
        if (abstractC425740Gfx instanceof C425770Gg0) {
            SimpleDraweeView simpleDraweeView2 = this.this$0.g;
            if (simpleDraweeView2 != null) {
                simpleDraweeView2.setImageResource(R.color.__res_0x7f061728);
            }
            return Unit.INSTANCE;
        }
        AVFrescoHelper.bindImage(this.this$0.g, Uri.fromFile(new File(abstractC425740Gfx.LIZ)).toString(), ((Number) this.this$0.z.getValue()).intValue(), (((Number) this.this$0.z.getValue()).intValue() * 4) / 3);
        return Unit.INSTANCE;
    }
}
