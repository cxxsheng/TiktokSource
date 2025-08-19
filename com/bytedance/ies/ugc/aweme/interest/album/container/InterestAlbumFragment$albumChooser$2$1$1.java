package com.bytedance.ies.ugc.aweme.interest.album.container;

import X.InterfaceC1241404mf;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.interest.album.container.InterestAlbumFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumFlowItem;
import com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS589S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.container.InterestAlbumFragment$albumChooser$2$1$1", f = "InterestAlbumFragment.kt", i = {0}, l = {126}, m = "invokeSuspend", n = {"loadingToast"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class InterestAlbumFragment$albumChooser$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Job> $job;
    public final /* synthetic */ IMAlbumFlowResult $result;
    public Object L$0;
    public int label;
    public final /* synthetic */ InterestAlbumFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestAlbumFragment$albumChooser$2$1$1(InterestAlbumFragment interestAlbumFragment, IMAlbumFlowResult iMAlbumFlowResult, Ref.ObjectRef<Job> objectRef, Continuation<? super InterestAlbumFragment$albumChooser$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = interestAlbumFragment;
        this.$result = iMAlbumFlowResult;
        this.$job = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InterestAlbumFragment$albumChooser$2$1$1(this.this$0, this.$result, this.$job, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IDuxToastOperation iDuxToastOperationLJ;
        List<AlbumFlowItem> listEmptyList;
        Boolean boolBoxBoolean;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                iDuxToastOperationLJ = (IDuxToastOperation) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            final InterestAlbumFragment interestAlbumFragment = this.this$0;
            final Ref.ObjectRef<Job> objectRef = this.$job;
            iDuxToastOperationLJ = DuxToastV2.LJ(duxToastV2, fragmentActivityRequireActivity, new InterfaceC1241404mf() { // from class: X.0Lzr
                @Override // X.InterfaceC1241404mf
                public final void LIZ(PopupToast toast) {
                    Intrinsics.checkNotNullParameter(toast, "toast");
                    Context contextRequireContext = interestAlbumFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(contextRequireContext);
                    duxAlertDialogBuilder.title("是否取消上传");
                    duxAlertDialogBuilder.LJIIJ("我再想想", null, ButtonStyleController.TextColorType.TextReverse2);
                    duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f111e60, new ALambdaS589S0200000_13((Ref.ObjectRef) objectRef, (Ref.ObjectRef<Job>) interestAlbumFragment, (InterestAlbumFragment) 3));
                    duxAlertDialogBuilder.show();
                }
            }, true, false, "上传中", 24);
            iDuxToastOperationLJ.makeShow(60000, 17);
            InterestAlbumFragment interestAlbumFragment2 = this.this$0;
            IMAlbumFlowResult iMAlbumFlowResult = this.$result;
            if (iMAlbumFlowResult == null || (listEmptyList = iMAlbumFlowResult.getResult()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.L$0 = iDuxToastOperationLJ;
            this.label = 1;
            obj = interestAlbumFragment2.CV(listEmptyList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        iDuxToastOperationLJ.dismiss();
        if (!zBooleanValue) {
            Job job = this.$job.element;
            if (job != null) {
                boolBoxBoolean = Boxing.boxBoolean(job.isActive());
            } else {
                boolBoxBoolean = null;
            }
            if (CommonUtilsKt.LJIILL(boolBoxBoolean)) {
                this.this$0.showToast("上传失败");
            }
        }
        return Unit.INSTANCE;
    }
}
