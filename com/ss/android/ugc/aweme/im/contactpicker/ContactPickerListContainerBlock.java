package com.ss.android.ugc.aweme.im.contactpicker;

import X.AbstractC1832310xfm;
import X.C0FDR;
import X.C383870Euc;
import X.C817760Vvn;
import X.InterfaceC375650EhM;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerListBlock;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerListContainerBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.RelationType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes54.dex */
public final class ContactPickerListContainerBlock extends AbstractC1832310xfm<ContactPickerListContainerBlock, FrameLayout.LayoutParams> {
    public final List<C383870Euc> u;
    public final InterfaceC375650EhM v;
    public final float w;
    public final C0FDR x;
    public final ContactPickerListBlock[] y;

    @Override // X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1832310xfm
    public final RelationType LJJIJLIJ() {
        return RelationType.INDEPENDENT;
    }

    @Override // X.AbstractC1832310xfm
    public final ViewGroup.MarginLayoutParams LJJIJL() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        super.onCreate();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerListContainerBlock$onCreate$1", f = "ContactPickerListContainerBlock.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerListContainerBlock$onCreate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactPickerListContainerBlock.this.new AnonymousClass1(continuation);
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
                MutableStateFlow mutableStateFlowLIZ = ContactPickerListContainerBlock.this.v.LIZ();
                final ContactPickerListContainerBlock contactPickerListContainerBlock = ContactPickerListContainerBlock.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0FDN
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        boolean z;
                        View viewLJIILJJIL;
                        C383870Euc c383870Euc = (C383870Euc) obj2;
                        if (c383870Euc == null) {
                            return Unit.INSTANCE;
                        }
                        ContactPickerListContainerBlock contactPickerListContainerBlock2 = contactPickerListContainerBlock;
                        contactPickerListContainerBlock2.getClass();
                        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ContactPickerListContainerBlock, onSelectPage: ");
                        sb.append(c383870Euc);
                        C0FDR c0fdr = null;
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        int iIndexOf = contactPickerListContainerBlock2.u.indexOf(c383870Euc);
                        for (ContactPickerListBlock contactPickerListBlock : contactPickerListContainerBlock2.y) {
                            if (contactPickerListBlock != null && (viewLJIILJJIL = contactPickerListBlock.LJIILJJIL()) != null) {
                                viewLJIILJJIL.setVisibility(4);
                            }
                        }
                        ContactPickerListBlock contactPickerListBlock2 = contactPickerListContainerBlock2.y[iIndexOf];
                        if (contactPickerListBlock2 == null) {
                            IMModuleTag iMModuleTag2 = IMModuleTag.CONTACT_PICKER;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("ContactPickerListContainerBlock, create block for ");
                            sb2.append(c383870Euc);
                            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                            if (iIndexOf == 0) {
                                c0fdr = contactPickerListContainerBlock2.x;
                            }
                            if (iIndexOf != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            contactPickerListBlock2 = new ContactPickerListBlock(c383870Euc, c383870Euc.LIZIZ, contactPickerListContainerBlock2.w, c0fdr, z);
                            contactPickerListContainerBlock2.LJJIIJZLJL(contactPickerListBlock2, new FrameLayout.LayoutParams(-1, -1), true);
                            contactPickerListContainerBlock2.y[iIndexOf] = contactPickerListBlock2;
                        }
                        contactPickerListBlock2.LJIILJJIL().setVisibility(0);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlowLIZ.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(C817760Vvn.LIZIZ(R.color.__res_0x7f060004));
        return frameLayout;
    }

    public ContactPickerListContainerBlock(List<C383870Euc> pages, InterfaceC375650EhM filterBlockApi, float f, C0FDR c0fdr) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(filterBlockApi, "filterBlockApi");
        this.u = pages;
        this.v = filterBlockApi;
        this.w = f;
        this.x = c0fdr;
        this.y = new ContactPickerListBlock[pages.size()];
    }
}
