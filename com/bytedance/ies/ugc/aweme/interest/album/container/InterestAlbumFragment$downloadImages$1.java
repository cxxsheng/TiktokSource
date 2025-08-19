package com.bytedance.ies.ugc.aweme.interest.album.container;

import X.InterfaceC1241404mf;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.ugc.aweme.interest.album.container.InterestAlbumFragment;
import com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel;
import com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS589S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.container.InterestAlbumFragment$downloadImages$1", f = "InterestAlbumFragment.kt", i = {0}, l = {342}, m = "invokeSuspend", n = {"loadingToast"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class InterestAlbumFragment$downloadImages$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Job> $job;
    public final /* synthetic */ List<String> $list;
    public Object L$0;
    public int label;
    public final /* synthetic */ InterestAlbumFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestAlbumFragment$downloadImages$1(InterestAlbumFragment interestAlbumFragment, List<String> list, Ref.ObjectRef<Job> objectRef, Continuation<? super InterestAlbumFragment$downloadImages$1> continuation) {
        super(2, continuation);
        this.this$0 = interestAlbumFragment;
        this.$list = list;
        this.$job = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InterestAlbumFragment$downloadImages$1(this.this$0, this.$list, this.$job, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IDuxToastOperation iDuxToastOperationLJ;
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
            iDuxToastOperationLJ = DuxToastV2.LJ(duxToastV2, fragmentActivityRequireActivity, new InterfaceC1241404mf() { // from class: X.0Lzq
                @Override // X.InterfaceC1241404mf
                public final void LIZ(PopupToast toast) {
                    Intrinsics.checkNotNullParameter(toast, "toast");
                    Context contextRequireContext = interestAlbumFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(contextRequireContext);
                    duxAlertDialogBuilder.title("是否取消下载");
                    duxAlertDialogBuilder.LJIIJ("我再想想", null, ButtonStyleController.TextColorType.TextReverse2);
                    duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f111e60, new ALambdaS589S0200000_13((Ref.ObjectRef) objectRef, (Ref.ObjectRef<Job>) interestAlbumFragment, (InterestAlbumFragment) 4));
                    duxAlertDialogBuilder.show();
                }
            }, true, false, "下载中", 24);
            iDuxToastOperationLJ.makeShow(60000, 17);
            ImageDownloadUtil imageDownloadUtil = ImageDownloadUtil.LIZ;
            FragmentActivity fragmentActivityRequireActivity2 = this.this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            List<String> list = this.$list;
            this.L$0 = iDuxToastOperationLJ;
            this.label = 1;
            obj = ImageDownloadUtil.LIZIZ(fragmentActivityRequireActivity2, list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list2 = (List) obj;
        if (list2.size() == this.$list.size()) {
            InterestAlbumFragment interestAlbumFragment2 = this.this$0;
            interestAlbumFragment2.AV("下载成功", new ALambdaS844S0100000_13(interestAlbumFragment2, 50));
            InterestAlbumViewModel interestAlbumViewModelXV = this.this$0.xV();
            interestAlbumViewModelXV.getClass();
            ((ArrayList) interestAlbumViewModelXV.h).clear();
            ((ArrayList) interestAlbumViewModelXV.h).addAll(list2);
            interestAlbumViewModelXV.f.setValue(CollectionsKt__CollectionsKt.emptyList());
        } else if (list2.isEmpty()) {
            this.this$0.showToast("下载失败，请重试");
        } else {
            this.this$0.showToast("部分下载成功");
        }
        iDuxToastOperationLJ.dismiss();
        return Unit.INSTANCE;
    }
}
