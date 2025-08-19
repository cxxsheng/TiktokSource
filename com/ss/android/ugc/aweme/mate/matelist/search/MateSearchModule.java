package com.ss.android.ugc.aweme.mate.matelist.search;

import X.AbstractC850160XGp;
import X.C0EZA;
import X.C0FFA;
import X.C0FRL;
import X.C103Q;
import X.C1DCZ;
import X.C372560EcN;
import X.C375070EgQ;
import X.C859040XgB;
import X.InterfaceC375080EgR;
import Y.AObjectS153S0300000_8;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.ext.ui.loading.EzLoadingFooterViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.common.guide.MateGuideCardSettings;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchResultState;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM$search$1;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM$search$2;
import com.ss.android.ugc.aweme.mate.matelist.search.ui.MateListSearchItemHolder;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS59S1000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class MateSearchModule {
    public final C0FFA LIZ;
    public final Fragment LIZIZ;
    public View LIZJ;
    public DuxSearchBar LIZLLL;
    public View LJ;
    public RecyclerView LJFF;
    public C859040XgB LJI;
    public final Lazy LJII;
    public final CoroutineScope LJIIIIZZ;
    public final MutableStateFlow<MateSearchEvent> LJIIIZ;
    public final C0EZA LJIIJ;

    public final MateSearchVM LIZIZ() {
        return (MateSearchVM) this.LJII.getValue();
    }

    public final void LIZLLL() {
        DuxLineInputView duxInputView;
        DuxSearchBar duxSearchBar = this.LIZLLL;
        if (duxSearchBar != null) {
            duxSearchBar.hideTextAction();
        }
        DuxSearchBar duxSearchBar2 = this.LIZLLL;
        if (duxSearchBar2 != null && (duxInputView = duxSearchBar2.getDuxInputView()) != null) {
            duxInputView.setText("");
        }
        DuxSearchBar duxSearchBar3 = this.LIZLLL;
        if (duxSearchBar3 != null) {
            duxSearchBar3.clearFocus();
        }
        BuildersKt__Builders_commonKt.launch$default(this.LJIIIIZZ, null, null, new MateSearchModule$quitSearch$1(this, null), 3, null);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0EZA] */
    public MateSearchModule(C0FFA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        Fragment fragment = config.LIZIZ;
        this.LIZIZ = fragment;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MateSearchVM.class);
        this.LJII = LazyKt__LazyJVMKt.lazy(new AObjectS153S0300000_8(fragment, orCreateKotlinClass, orCreateKotlinClass, 3));
        this.LJIIIIZZ = C372560EcN.LIZ(fragment, "mate_list");
        this.LJIIIZ = StateFlowKt.MutableStateFlow(MateSearchEvent.Init);
        this.LJIIJ = new TextWatcher() { // from class: X.0EZA
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                MateSearchResultState mateSearchResultState;
                String string2;
                if (editable == null || (string2 = editable.toString()) == null || (string = StringsKt__StringsKt.trim((CharSequence) string2).toString()) == null) {
                    string = "";
                }
                MateSearchVM mateSearchVMLIZIZ = this.a.LIZIZ();
                mateSearchVMLIZIZ.getClass();
                Job job = mateSearchVMLIZIZ.e;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                if (StringsKt__StringsKt.isBlank(string)) {
                    C0EZB c0ezb = (C0EZB) ((MutableStateFlow) mateSearchVMLIZIZ.f.getValue()).getValue();
                    if (c0ezb != null) {
                        mateSearchResultState = c0ezb.LIZ;
                    } else {
                        mateSearchResultState = null;
                    }
                    if (mateSearchResultState != MateSearchResultState.Idle) {
                        MateListUtils.LJFF("search blank, reset idle");
                        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) mateSearchVMLIZIZ.d.getValue(), null, null, new MateSearchVM$search$1(mateSearchVMLIZIZ, null), 3, null);
                        return;
                    } else {
                        MateListUtils.LJFF("search blank, skip");
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("search,prepare ");
                sb.append(string);
                MateListUtils.LJFF(StringBuilderCache.release(sb));
                mateSearchVMLIZIZ.e = BuildersKt__Builders_commonKt.launch$default((CoroutineScope) mateSearchVMLIZIZ.d.getValue(), Dispatchers.getMain(), null, new MateSearchVM$search$2(string, mateSearchVMLIZIZ, null), 2, null);
            }
        };
    }

    public final Object LIZ(MateSearchEvent mateSearchEvent, Continuation<? super Unit> continuation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("emitSearchEvent ");
        sb.append(mateSearchEvent);
        MateListUtils.LJFF(StringBuilderCache.release(sb));
        Object objEmit = this.LJIIIZ.emit(mateSearchEvent, continuation);
        if (objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objEmit;
        }
        return Unit.INSTANCE;
    }

    public final void LJ(String hint, boolean z) {
        MateSearchEvent value;
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (z && (value = this.LJIIIZ.getValue()) != MateSearchEvent.Init && value != MateSearchEvent.Quit) {
            return;
        }
        ALambdaS59S1000000_8 aLambdaS59S1000000_8 = new ALambdaS59S1000000_8(hint, 4);
        DuxSearchBar duxSearchBar = this.LIZLLL;
        if (duxSearchBar != null) {
            DuxSearchBar.Config config = duxSearchBar.getConfig();
            aLambdaS59S1000000_8.invoke(config);
            duxSearchBar.E1(config);
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [X.0XgB] */
    public final void LIZJ(FrameLayout parent, Function0<? extends List<? extends InterfaceC375080EgR>> function0) {
        final View.OnFocusChangeListener default_Focus_Change_Listener;
        SimpleItemAnimator simpleItemAnimator;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = View.inflate(this.LIZ.LIZ, R.layout.__res_0x7f0d1337, parent);
        this.LIZJ = viewInflate;
        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xf__res_0x7f0a9969);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xu_);
        if (textView != null) {
            String strLIZ = ((C0FRL) MateGuideCardSettings.LIZ.getValue()).LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            textView.setText(strLIZ);
        }
        Intrinsics.checkNotNull(viewInflate);
        this.LIZLLL = (DuxSearchBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ql1);
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 337);
        DuxSearchBar duxSearchBar = this.LIZLLL;
        if (duxSearchBar != null) {
            DuxSearchBar.Config config = duxSearchBar.getConfig();
            aLambdaS892S0100000_8.invoke(config);
            duxSearchBar.E1(config);
        }
        DuxSearchBar duxSearchBar2 = this.LIZLLL;
        if (duxSearchBar2 != null) {
            DuxLineInputView duxLineInputView = duxSearchBar2.a;
            if (duxLineInputView.o.getVisibility() == 0) {
                ViewExtensionsKt.makeGone(duxLineInputView.o);
            }
            duxLineInputView.I = false;
            duxSearchBar2.h.LJII = false;
            duxSearchBar2.hideTextAction();
            duxSearchBar2.setEditOnFocusChange(duxSearchBar2.g);
        }
        DuxSearchBar duxSearchBar3 = this.LIZLLL;
        if (duxSearchBar3 != null) {
            default_Focus_Change_Listener = duxSearchBar3.getDefault_Focus_Change_Listener();
        } else {
            default_Focus_Change_Listener = null;
        }
        View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.ss.android.ugc.aweme.mate.matelist.search.MateSearchModule$initSearchBar$focusListener$1

            @DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.search.MateSearchModule$initSearchBar$focusListener$1$1", f = "MateSearchModule.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.mate.matelist.search.MateSearchModule$initSearchBar$focusListener$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public int label;
                public final /* synthetic */ MateSearchModule this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(MateSearchModule mateSearchModule, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = mateSearchModule;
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
                        MateSearchModule mateSearchModule = this.this$0;
                        MateSearchEvent mateSearchEvent = MateSearchEvent.Enter;
                        this.label = 1;
                        if (mateSearchModule.LIZ(mateSearchEvent, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                View.OnFocusChangeListener onFocusChangeListener2 = default_Focus_Change_Listener;
                if (onFocusChangeListener2 != null) {
                    onFocusChangeListener2.onFocusChange(view, z);
                }
                if (z) {
                    MateSearchModule mateSearchModule = this;
                    BuildersKt__Builders_commonKt.launch$default(mateSearchModule.LJIIIIZZ, null, null, new AnonymousClass1(mateSearchModule, null), 3, null);
                }
            }
        };
        DuxSearchBar duxSearchBar4 = this.LIZLLL;
        if (duxSearchBar4 != null) {
            duxSearchBar4.setEditOnFocusChange(onFocusChangeListener);
        }
        this.LJFF = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vf4);
        final Fragment fragment = this.LIZIZ;
        this.LJI = new AbstractC850160XGp<C375070EgQ>(fragment) { // from class: X.0XgB
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(new EzListConfig(null, new DiffUtil.ItemCallback<C375070EgQ>() { // from class: X.0XgE
                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areContentsTheSame(C375070EgQ c375070EgQ, C375070EgQ c375070EgQ2) {
                        C375070EgQ oldItem = c375070EgQ;
                        C375070EgQ newItem = c375070EgQ2;
                        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                        Intrinsics.checkNotNullParameter(newItem, "newItem");
                        if (Intrinsics.areEqual(oldItem, newItem) && oldItem.LIZIZ(newItem)) {
                            return true;
                        }
                        return false;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areItemsTheSame(C375070EgQ c375070EgQ, C375070EgQ c375070EgQ2) {
                        C375070EgQ oldItem = c375070EgQ;
                        C375070EgQ newItem = c375070EgQ2;
                        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                        Intrinsics.checkNotNullParameter(newItem, "newItem");
                        return oldItem.LIZ(newItem);
                    }
                }, EzLoadingFooterViewHolder.class, null, null, null, "mate_list_search", 57), fragment);
                Intrinsics.checkNotNullParameter(fragment, "lifecycleOwner");
            }
        };
        RecyclerView recyclerView = this.LJFF;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.LIZ.LIZ));
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            recyclerView.setItemAnimator(null);
        }
        C859040XgB c859040XgB = this.LJI;
        if (c859040XgB != null) {
            c859040XgB.getTypePool().getRealPool().register(C375070EgQ.class, MateListSearchItemHolder.class, null);
            c859040XgB.observeViewModel(LIZIZ());
            RecyclerView recyclerView2 = this.LJFF;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(c859040XgB);
            }
        }
        LIZIZ().g = function0;
        BuildersKt__Builders_commonKt.launch$default(this.LJIIIIZZ, null, null, new MateSearchModule$initObserver$1(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.LJIIIIZZ, null, null, new MateSearchModule$initObserver$2(this, null), 3, null);
        C1DCZ.LIZIZ.LIZIZ().LIZ().LIZ(new C103Q(this.LIZIZ, "mate_search"), new ALambdaS892S0100000_8(this, 336));
        View view = this.LJ;
        if (view != null) {
            IMExtKt.LJI(view);
        }
        RecyclerView recyclerView3 = this.LJFF;
        if (recyclerView3 != null) {
            IMExtKt.LJI(recyclerView3);
        }
    }
}
