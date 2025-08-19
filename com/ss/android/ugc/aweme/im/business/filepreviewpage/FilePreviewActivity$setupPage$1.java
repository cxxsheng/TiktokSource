package com.ss.android.ugc.aweme.im.business.filepreviewpage;

import X.AbstractC525330KcC;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FileAbnormalFragment;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FileCannotOpenFragment;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FileDownloadFragment;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewActivity;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewActivity$setupPage$1", f = "FilePreviewActivity.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FilePreviewActivity$setupPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FilePreviewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilePreviewActivity$setupPage$1(FilePreviewActivity filePreviewActivity, Continuation<? super FilePreviewActivity$setupPage$1> continuation) {
        super(2, continuation);
        this.this$0 = filePreviewActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FilePreviewActivity$setupPage$1(this.this$0, continuation);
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
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<AbstractC525330KcC> mutableStateFlow = this.this$0.d;
            if (mutableStateFlow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileStatus");
                mutableStateFlow = null;
            }
            final FilePreviewActivity filePreviewActivity = this.this$0;
            FlowCollector<? super AbstractC525330KcC> flowCollector = new FlowCollector() { // from class: X.0Ktc
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Fragment fileCannotOpenFragment;
                    DmtTextView dmtTextView;
                    String name;
                    AbstractC525330KcC abstractC525330KcC = (AbstractC525330KcC) obj2;
                    C536140Ktd c536140Ktd = filePreviewActivity.h;
                    Message message = null;
                    if (c536140Ktd != null && (dmtTextView = c536140Ktd.LIZIZ) != null) {
                        FileContent fileContentLIZ = abstractC525330KcC.LIZ();
                        if (fileContentLIZ != null) {
                            name = fileContentLIZ.getName();
                        } else {
                            name = null;
                        }
                        dmtTextView.setText(name);
                    }
                    if (abstractC525330KcC instanceof C525290Kc8) {
                        filePreviewActivity.finish();
                    } else {
                        if (abstractC525330KcC instanceof C525310KcA) {
                            fileCannotOpenFragment = new FileAbnormalFragment();
                            FilePreviewActivity filePreviewActivity2 = filePreviewActivity;
                            Bundle bundle = new Bundle();
                            bundle.putSerializable("key_file_content", ((C525310KcA) abstractC525330KcC).LIZ);
                            bundle.putString("key_file_abnormal_tip", filePreviewActivity2.getString(R.string.__res_0x7f113fc3));
                            fileCannotOpenFragment.setArguments(bundle);
                        } else if (abstractC525330KcC instanceof C525300Kc9) {
                            fileCannotOpenFragment = new FileAbnormalFragment();
                            FilePreviewActivity filePreviewActivity3 = filePreviewActivity;
                            Bundle bundle2 = new Bundle();
                            bundle2.putSerializable("key_file_content", ((C525300Kc9) abstractC525330KcC).LIZ);
                            bundle2.putString("key_file_abnormal_tip", filePreviewActivity3.getString(R.string.__res_0x7f113fb3));
                            fileCannotOpenFragment.setArguments(bundle2);
                        } else if (abstractC525330KcC instanceof C525320KcB) {
                            fileCannotOpenFragment = new FileDownloadFragment();
                            FilePreviewActivity filePreviewActivity4 = filePreviewActivity;
                            Bundle bundle3 = new Bundle();
                            bundle3.putSerializable("key_file_content", ((C525320KcB) abstractC525330KcC).LIZ);
                            Message message2 = filePreviewActivity4.e;
                            if (message2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
                            } else {
                                message = message2;
                            }
                            bundle3.putSerializable(PushMessageHelper.KEY_MESSAGE, message);
                            fileCannotOpenFragment.setArguments(bundle3);
                        } else if (abstractC525330KcC instanceof C525350KcE) {
                            fileCannotOpenFragment = new FilePreviewFragment();
                            Bundle bundle4 = new Bundle();
                            C525350KcE c525350KcE = (C525350KcE) abstractC525330KcC;
                            bundle4.putSerializable("key_file_content", c525350KcE.LIZ);
                            bundle4.putString("key_file_path", c525350KcE.LIZIZ);
                            fileCannotOpenFragment.setArguments(bundle4);
                        } else if (abstractC525330KcC instanceof C525340KcD) {
                            fileCannotOpenFragment = new FileCannotOpenFragment();
                            Bundle bundle5 = new Bundle();
                            C525340KcD c525340KcD = (C525340KcD) abstractC525330KcC;
                            bundle5.putSerializable("key_file_content", c525340KcD.LIZ);
                            bundle5.putString("key_file_path", c525340KcD.LIZIZ);
                            fileCannotOpenFragment.setArguments(bundle5);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        FragmentTransaction fragmentTransactionBeginTransaction = filePreviewActivity.getSupportFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.replace(R.id.ozw, fileCannotOpenFragment);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
