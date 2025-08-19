package com.ss.android.ugc.aweme.share.improve.action;

import X.C21629419e5;
import X.InterfaceC2238708j8;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.share.improve.action.ShareActionHelperKt$showDeleteConfirmDialogWithPrivacy$1", f = "ShareActionHelper.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ShareActionHelperKt$showDeleteConfirmDialogWithPrivacy$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ BottomSheetDeleteDialog $dialog;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ InterfaceC2238708j8<C21629419e5> $listener;
    public final /* synthetic */ Ref.BooleanRef $showEditAweme;
    public final /* synthetic */ Ref.BooleanRef $showSetPrivacy;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareActionHelperKt$showDeleteConfirmDialogWithPrivacy$1(BottomSheetDeleteDialog bottomSheetDeleteDialog, Aweme aweme, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, String str, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Continuation<? super ShareActionHelperKt$showDeleteConfirmDialogWithPrivacy$1> continuation) {
        super(2, continuation);
        this.$dialog = bottomSheetDeleteDialog;
        this.$aweme = aweme;
        this.$listener = interfaceC2238708j8;
        this.$enterFrom = str;
        this.$showSetPrivacy = booleanRef;
        this.$showEditAweme = booleanRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareActionHelperKt$showDeleteConfirmDialogWithPrivacy$1(this.$dialog, this.$aweme, this.$listener, this.$enterFrom, this.$showSetPrivacy, this.$showEditAweme, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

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
            BottomSheetDeleteDialog bottomSheetDeleteDialog = this.$dialog;
            Aweme aweme = this.$aweme;
            InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.$listener;
            String str = this.$enterFrom;
            boolean z = this.$showSetPrivacy.element;
            boolean z2 = this.$showEditAweme.element;
            this.label = 1;
            if (bottomSheetDeleteDialog.showDialog(aweme, interfaceC2238708j8, str, z, z2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
