package com.ss.android.ugc.aweme.im.contactpicker;

import X.AbstractC390690FDk;
import X.C08U0;
import X.C1839270xr0;
import X.C375970Ehs;
import X.C382390EsE;
import X.C390700FDl;
import X.C390720FDn;
import X.C390730FDo;
import X.C390740FDp;
import X.C390750FDq;
import X.C390760FDr;
import X.C390810FDw;
import X.C562980Lvp;
import X.InterfaceC375700EhR;
import X.InterfaceC390770FDs;
import X.InterfaceC390790FDu;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS21S0200000_8;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.exview.ImImageView;
import java.util.Collection;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes54.dex */
public final class ContactPickerAdapter extends BaseAdapter<IMContact> {
    public final boolean A;
    public final int B;
    public String C;
    public final C375970Ehs x;
    public final boolean y;
    public final CoroutineScope z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        int basicItemCount = super.getBasicItemCount();
        if (basicItemCount > 0) {
            return basicItemCount + this.B;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i == 0 && this.A) {
            return -1;
        }
        return 0;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C390730FDo c390730FDo;
        InterfaceC390790FDu interfaceC390790FDu;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C390730FDo) && (c390730FDo = (C390730FDo) holder) != null && (interfaceC390790FDu = c390730FDo.o) != null) {
            interfaceC390790FDu.LIZ(c390730FDo.i, c390730FDo.r);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerAdapter$4", f = "ContactPickerAdapter.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerAdapter$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactPickerAdapter.this.new AnonymousClass4(continuation);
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
                final ContactPickerAdapter contactPickerAdapter = ContactPickerAdapter.this;
                SharedFlow<Unit> sharedFlow = contactPickerAdapter.x.LIZLLL;
                if (sharedFlow != null) {
                    FlowCollector<? super Unit> flowCollector = new FlowCollector() { // from class: X.0EhS
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            contactPickerAdapter.notifyDataSetChanged();
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void LLLLZIL(String str) {
        Collection collection = this.mItems;
        if (collection != null) {
            int i = 0;
            for (Object obj : collection) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((IMContact) obj).getSingleId(), str)) {
                    notifyItemChanged(i + this.B);
                }
                i = i2;
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerAdapter$1", f = "ContactPickerAdapter.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerAdapter$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactPickerAdapter.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow mutableStateFlowLIZIZ;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                InterfaceC390770FDs interfaceC390770FDsLIZ = ContactPickerAdapter.this.x.LIZIZ.LIZ();
                if (interfaceC390770FDsLIZ != null && (mutableStateFlowLIZIZ = interfaceC390770FDsLIZ.LIZIZ()) != null) {
                    final ContactPickerAdapter contactPickerAdapter = ContactPickerAdapter.this;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0EhT
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            Pair pair = (Pair) obj2;
                            if (pair == null) {
                                return Unit.INSTANCE;
                            }
                            contactPickerAdapter.LLLLZIL((String) pair.getFirst());
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (mutableStateFlowLIZIZ.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerAdapter$2", f = "ContactPickerAdapter.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerAdapter$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactPickerAdapter.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableSharedFlow mutableSharedFlowLJ;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                InterfaceC375700EhR interfaceC375700EhRLIZJ = ContactPickerAdapter.this.x.LIZIZ.LIZJ();
                if (interfaceC375700EhRLIZJ != null && (mutableSharedFlowLJ = interfaceC375700EhRLIZJ.LJ()) != null) {
                    final ContactPickerAdapter contactPickerAdapter = ContactPickerAdapter.this;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0EhQ
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            contactPickerAdapter.LLLLZIL((String) obj2);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (mutableSharedFlowLJ.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerAdapter$3", f = "ContactPickerAdapter.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerAdapter$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactPickerAdapter.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableSharedFlow mutableSharedFlowLJFF;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                InterfaceC375700EhR interfaceC375700EhRLIZJ = ContactPickerAdapter.this.x.LIZIZ.LIZJ();
                if (interfaceC375700EhRLIZJ != null && (mutableSharedFlowLJFF = interfaceC375700EhRLIZJ.LJFF()) != null) {
                    final ContactPickerAdapter contactPickerAdapter = ContactPickerAdapter.this;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0EhP
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            contactPickerAdapter.notifyItemChanged(0);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (mutableSharedFlowLJFF.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    public ContactPickerAdapter(C375970Ehs listConfig, boolean z) {
        Intrinsics.checkNotNullParameter(listConfig, "listConfig");
        this.x = listConfig;
        this.y = z;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        this.z = CoroutineScope;
        AbstractC390690FDk abstractC390690FDk = listConfig.LIZ;
        ?? r2 = ((abstractC390690FDk instanceof C390720FDn) && ((C390720FDn) abstractC390690FDk).LIZ) ? 1 : 0;
        this.A = r2;
        this.B = r2;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass1(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass2(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass3(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass4(null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == -1) {
            int i2 = C382390EsE.d;
            C375970Ehs listConfig = this.x;
            Intrinsics.checkNotNullParameter(listConfig, "listConfig");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d173d, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C382390EsE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listConfig);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d174c, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C390730FDo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.x);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        String str;
        C390740FDp c390740FDp;
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z = false;
        if (holder instanceof C382390EsE) {
            C382390EsE c382390EsE = (C382390EsE) holder;
            ImImageView imImageView = c382390EsE.b;
            InterfaceC375700EhR interfaceC375700EhRLIZJ = c382390EsE.a.LIZIZ.LIZJ();
            if (interfaceC375700EhRLIZJ != null && interfaceC375700EhRLIZJ.LIZ()) {
                z = true;
            }
            imImageView.setSelected(z);
            return;
        }
        if (!(holder instanceof C390730FDo)) {
            return;
        }
        int i3 = i - this.B;
        IMContact iMContact = null;
        if (i3 != 0) {
            iMContact = (IMContact) this.mItems.get(i3 - 1);
        }
        C390730FDo c390730FDo = (C390730FDo) holder;
        Object obj = this.mItems.get(i3);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMContact");
        IMContact currentContact = (IMContact) obj;
        String str2 = this.C;
        boolean z2 = this.y;
        c390730FDo.getClass();
        Intrinsics.checkNotNullParameter(currentContact, "currentContact");
        c390730FDo.r = currentContact;
        c390730FDo.b.setVisibility(8);
        c390730FDo.c.setVisibility(8);
        c390730FDo.d.setVisibility(0);
        if (c390730FDo.a.LIZIZ.LIZIZ() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c390730FDo.d, new ACListenerS21S0200000_8(c390730FDo, currentContact, 19));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c390730FDo.d, new ACListenerS21S0200000_8(c390730FDo, currentContact, 20));
        }
        if (c390730FDo.a.LIZJ) {
            c390730FDo.b.setVisibility(8);
            c390730FDo.c.setVisibility(8);
            int type = currentContact.getType();
            if (type != 2) {
                if (type != 28) {
                    if (type != 5 && type != 6) {
                        if (type == 15 || type == 16) {
                            Object extra = currentContact.getExtra("count");
                            if (extra == null) {
                                extra = 0;
                            }
                            if (currentContact.getType() == 15) {
                                i2 = R.string.__res_0x7f11414a;
                            } else {
                                i2 = R.string.__res_0x7f114154;
                            }
                            TextView textView = c390730FDo.b;
                            textView.setText(textView.getResources().getString(i2, extra));
                            c390730FDo.b.setVisibility(0);
                        }
                    } else {
                        if (currentContact.getType() == 5) {
                            c390730FDo.b.setText(R.string.__res_0x7f113fef);
                            c390730FDo.b.setVisibility(0);
                        }
                        if ((currentContact instanceof IMUser) && (iMContact == null || !(iMContact instanceof IMUser) || !Intrinsics.areEqual(((IMUser) iMContact).getInitialLetter(), ((IMUser) currentContact).getInitialLetter()))) {
                            c390730FDo.c.setText(((IMUser) currentContact).getInitialLetter());
                            c390730FDo.c.setVisibility(0);
                        }
                    }
                } else {
                    C562980Lvp.LIZIZ(c390730FDo.b);
                }
            } else {
                c390730FDo.b.setText(R.string.__res_0x7f114738);
                c390730FDo.b.setVisibility(0);
            }
        }
        ImFrescoHelper.LIZ(c390730FDo.e, currentContact.getDisplayAvatar(), "ContactPickerViewHolder");
        C390810FDw c390810FDw = C390730FDo.s;
        c390810FDw.LIZ = false;
        c390810FDw.LIZIZ = 0.0f;
        c390810FDw.LIZJ = 0.0f;
        C08U0 c08u0 = c390730FDo.n;
        if (c08u0 != null) {
            c08u0.LIZJ(currentContact);
        }
        if (c390810FDw.LIZ) {
            c390730FDo.e.LJIIL(c390810FDw.LIZIZ, c390810FDw.LIZJ, true);
        } else {
            c390730FDo.e.LJIIL(0.0f, 2.0f, false);
        }
        C08U0 c08u02 = c390730FDo.n;
        if (c08u02 != null) {
            c08u02.LIZIZ(currentContact, c390730FDo.f);
        }
        C08U0 c08u03 = c390730FDo.n;
        if (c08u03 != null && c08u03.LIZ() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c390730FDo.e, new ACListenerS18S0200000_4(c390730FDo, currentContact, 186));
        }
        C1839270xr0 c1839270xr0 = C1839270xr0.LIZIZ;
        TextView textView2 = c390730FDo.g;
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        c1839270xr0.LIZJ(textView2, currentContact, str);
        if (z2) {
            TextView textView3 = c390730FDo.h;
            if (str2 == null) {
                str2 = "";
            }
            c1839270xr0.LJI(textView3, currentContact, str2);
        }
        InterfaceC390790FDu interfaceC390790FDu = c390730FDo.o;
        if (interfaceC390790FDu != null) {
            interfaceC390790FDu.LIZIZ(currentContact, c390730FDo.i);
        }
        InterfaceC390790FDu interfaceC390790FDu2 = c390730FDo.o;
        if (interfaceC390790FDu2 != null) {
            interfaceC390790FDu2.LIZJ(currentContact, c390730FDo.j);
        }
        Intrinsics.checkNotNull(c390730FDo.g.getLayoutParams(), "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        if (c390730FDo.j.getChildCount() < 1) {
            c390730FDo.j.setVisibility(8);
        } else {
            c390730FDo.j.setVisibility(0);
        }
        c390730FDo.k.setVisibility(8);
        c390730FDo.l.setVisibility(8);
        c390730FDo.f1541m.setVisibility(8);
        AbstractC390690FDk abstractC390690FDk = c390730FDo.a.LIZ;
        if (abstractC390690FDk instanceof C390700FDl) {
            c390730FDo.k.setVisibility(4);
            c390730FDo.l.setVisibility(0);
            InterfaceC390770FDs interfaceC390770FDs = c390730FDo.p;
            if (interfaceC390770FDs == null) {
                return;
            }
            C390750FDq c390750FDqLIZJ = interfaceC390770FDs.LIZJ(currentContact);
            ActionButtonState actionButtonState = c390750FDqLIZJ.LIZ;
            if (actionButtonState == ActionButtonState.CUSTOM && (c390740FDp = c390750FDqLIZJ.LIZIZ) != null) {
                c390730FDo.l.setText(c390740FDp.LIZ);
                c390730FDo.l.setEnabled(c390750FDqLIZJ.LIZIZ.LIZIZ);
                c390730FDo.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c390730FDo.itemView.getContext(), c390750FDqLIZJ.LIZIZ.LIZJ));
                c390730FDo.l.setBackground(ContextCompat.getDrawable(c390730FDo.itemView.getContext(), c390750FDqLIZJ.LIZIZ.LIZLLL));
            } else {
                c390730FDo.l.setText(c390730FDo.p.LIZLLL(currentContact, actionButtonState));
                if (C390760FDr.LIZ[actionButtonState.ordinal()] == 1) {
                    c390730FDo.l.setEnabled(true);
                } else {
                    c390730FDo.l.setEnabled(false);
                }
                c390730FDo.l.setTextColor(ContextCompat.getColorStateList(c390730FDo.itemView.getContext(), R.color.__res_0x7f060f8c));
                c390730FDo.l.setBackground(ContextCompat.getDrawable(c390730FDo.itemView.getContext(), R.drawable.im_bg_contact_picker_view_holder_action));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c390730FDo.l, new ACListenerS16S0200000_2(c390730FDo, currentContact, 665));
            return;
        }
        if (!(abstractC390690FDk instanceof C390720FDn)) {
            return;
        }
        c390730FDo.f1541m.setVisibility(0);
        InterfaceC375700EhR interfaceC375700EhR = c390730FDo.q;
        if (interfaceC375700EhR == null) {
            return;
        }
        c390730FDo.f1541m.setSelected(interfaceC375700EhR.LIZJ(currentContact));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c390730FDo.f1541m, new ACListenerS16S0200000_2(c390730FDo, currentContact, 666));
    }
}
