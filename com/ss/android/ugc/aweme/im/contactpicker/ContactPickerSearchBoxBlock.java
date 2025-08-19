package com.ss.android.ugc.aweme.im.contactpicker;

import X.AbstractC1832320xfn;
import X.C375340Egr;
import X.C375960Ehr;
import X.C394640FSp;
import X.C817760Vvn;
import X.InterfaceC375290Egm;
import X.InterfaceC375350Egs;
import X.InterfaceC375460Eh3;
import X.InterfaceC375670EhO;
import X.InterfaceC390600FDb;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class ContactPickerSearchBoxBlock extends AbstractC1832320xfn<ContactPickerSearchBoxBlock> implements InterfaceC375670EhO, InterfaceC390600FDb, TextWatcher {
    public InterfaceC375460Eh3 A;
    public String B;
    public final TransmitHandler C;
    public final ContactPickerSearchBoxBlock$searchRunnable$1 D;
    public final C375960Ehr s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableStateFlow<InterfaceC375350Egs> f10570t;
    public RecyclerView u;
    public View v;
    public DmtEditText w;
    public View x;
    public final Lazy y;
    public CoroutineScope z;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // X.InterfaceC375670EhO
    public final MutableStateFlow LIZIZ() {
        return this.f10570t;
    }

    @Override // X.InterfaceC390600FDb
    public final Pair<Class<?>, Object> LJIIIZ() {
        return TuplesKt.to(InterfaceC375670EhO.class, this);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        CoroutineScope coroutineScope = this.z;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        QmiHandler.removeCallbacksAndMessages2(this.C, null);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        Object objLIZ;
        super.onCreate();
        C394640FSp c394640FSp = this.d;
        if (c394640FSp != null) {
            objLIZ = c394640FSp.LIZ(InterfaceC375290Egm.class);
        } else {
            objLIZ = null;
        }
        InterfaceC375290Egm interfaceC375290Egm = (InterfaceC375290Egm) objLIZ;
        if (interfaceC375290Egm == null || BuildersKt__Builders_commonKt.launch$default(this, null, null, new ContactPickerSearchBoxBlock$onCreate$1$1(interfaceC375290Egm, this, null), 3, null) == null) {
            IMLog2.LIZJ(IMModuleTag.CONTACT_PICKER, "ContactPickerSearchBoxBlock titleBlockApi not found");
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass3(null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock$afterTextChanged$1", f = "ContactPickerSearchBoxBlock.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock$afterTextChanged$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactPickerSearchBoxBlock.this.new AnonymousClass1(continuation);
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
                MutableStateFlow<InterfaceC375350Egs> mutableStateFlow = ContactPickerSearchBoxBlock.this.f10570t;
                C375340Egr c375340Egr = C375340Egr.LIZ;
                this.label = 1;
                if (mutableStateFlow.emit(c375340Egr, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock$onCreate$3", f = "ContactPickerSearchBoxBlock.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock$onCreate$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactPickerSearchBoxBlock.this.new AnonymousClass3(continuation);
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
                final ContactPickerSearchBoxBlock contactPickerSearchBoxBlock = ContactPickerSearchBoxBlock.this;
                StateFlow<List<IMContact>> stateFlow = contactPickerSearchBoxBlock.s.LIZLLL;
                if (stateFlow != null) {
                    FlowCollector<? super List<IMContact>> flowCollector = new FlowCollector() { // from class: X.0FDK
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            List list = (List) obj2;
                            AbstractC1843740xyD abstractC1843740xyD = (AbstractC1843740xyD) contactPickerSearchBoxBlock.y.getValue();
                            ALambdaS533S0200000_8 aLambdaS533S0200000_8 = new ALambdaS533S0200000_8(list, (List<? extends IMContact>) contactPickerSearchBoxBlock, (ContactPickerSearchBoxBlock) 33);
                            abstractC1843740xyD.getClass();
                            C1843770xyG.LIZ(abstractC1843740xyD, list, aLambdaS533S0200000_8);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock$searchRunnable$1] */
    public ContactPickerSearchBoxBlock(C375960Ehr searchConfig) {
        Intrinsics.checkNotNullParameter(searchConfig, "searchConfig");
        this.s = searchConfig;
        this.f10570t = StateFlowKt.MutableStateFlow(C375340Egr.LIZ);
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 171));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ContactPickerSearchBoxBlock_<init>_searchHandler");
        this.C = transmitHandler;
        this.D = new Runnable() { // from class: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock$searchRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ContactPickerSearchBoxBlock contactPickerSearchBoxBlock = this.a;
                BuildersKt__Builders_commonKt.launch$default(contactPickerSearchBoxBlock, null, null, new AnonymousClass1(contactPickerSearchBoxBlock, null), 3, null);
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock$searchRunnable$1$1", f = "ContactPickerSearchBoxBlock.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock$searchRunnable$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public int label;
                public final /* synthetic */ ContactPickerSearchBoxBlock this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(ContactPickerSearchBoxBlock contactPickerSearchBoxBlock, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = contactPickerSearchBoxBlock;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        ContactPickerSearchBoxBlock contactPickerSearchBoxBlock = this.this$0;
                        InterfaceC375460Eh3 interfaceC375460Eh3 = contactPickerSearchBoxBlock.A;
                        if (interfaceC375460Eh3 != null) {
                            String str = contactPickerSearchBoxBlock.B;
                            if (str == null) {
                                str = "";
                            }
                            interfaceC375460Eh3.search(str);
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        };
    }

    public final void LJJIIJZLJL(InterfaceC375460Eh3 repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        CoroutineScope coroutineScope = this.z;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.A = repository;
        QmiHandler.removeCallbacksAndMessages2(this.C, null);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new ContactPickerSearchBoxBlock$updateCurrentRepository$1(this, repository, null), 3, null);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String string;
        View view = null;
        if (editable != null) {
            string = editable.toString();
        } else {
            string = null;
        }
        this.B = string;
        QmiHandler.removeCallbacksAndMessages2(this.C, null);
        if (StringExtKt.isNotNullOrEmpty(this.B)) {
            View view2 = this.x;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clearButton");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            this.C.postDelayed(this.D, 150L);
            return;
        }
        View view3 = this.x;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearButton");
            view3 = null;
        }
        view3.setVisibility(4);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        String strLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        DmtEditText dmtEditText = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1746, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wn9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.u = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s0f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w8e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.w = (DmtEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dur);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        DmtEditText dmtEditText2 = this.w;
        if (dmtEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            dmtEditText2 = null;
        }
        dmtEditText2.addTextChangedListener(this);
        DmtEditText dmtEditText3 = this.w;
        if (dmtEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            dmtEditText3 = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(this.s.LIZ)) {
            strLJFF = this.s.LIZ;
        } else {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113d8f);
        }
        dmtEditText3.setHint(strLJFF);
        View view = this.x;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearButton");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2548));
        if (this.s.LIZLLL != null) {
            RecyclerView recyclerView = this.u;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvHeadList");
                recyclerView = null;
            }
            recyclerView.setHorizontalScrollBarEnabled(true);
            recyclerView.setScrollBarStyle(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            recyclerView.setAdapter((RecyclerView.Adapter) this.y.getValue());
            ViewExtensionsKt.LJIIIIZZ(recyclerView);
            DmtEditText dmtEditText4 = this.w;
            if (dmtEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            } else {
                dmtEditText = dmtEditText4;
            }
            dmtEditText.setOnKeyListener(new View.OnKeyListener() { // from class: X.0EhA
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    String str;
                    List<IMContact> value = this.a.s.LIZLLL.getValue();
                    if (i != 67 || keyEvent.getAction() != 0 || (((str = this.a.B) != null && str.length() != 0) || !(!value.isEmpty()))) {
                        return false;
                    }
                    Function1<IMContact, Unit> function1 = this.a.s.LJ;
                    if (function1 != 0) {
                        function1.invoke(CollectionsKt___CollectionsKt.last((List) value));
                    }
                    return true;
                }
            });
        }
        Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
        return viewInflate;
    }
}
