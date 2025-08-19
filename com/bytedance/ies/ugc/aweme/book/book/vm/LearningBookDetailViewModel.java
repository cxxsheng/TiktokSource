package com.bytedance.ies.ugc.aweme.book.book.vm;

import X.AnonymousClass1041;
import X.AnonymousClass1042;
import X.AnonymousClass1044;
import X.C104U;
import X.C104X;
import X.C10EA;
import X.C10EB;
import X.C10EY;
import X.C1334770kjI;
import X.InterfaceC192265103o;
import Y.AConsumerS125S0100000_38;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.model.BookUserCommentStruct;
import com.bytedance.ies.ugc.aweme.book.book.model.HeaderInfo;
import com.bytedance.ies.ugc.aweme.book.book.optimize.AbsRequestManager;
import com.bytedance.ies.ugc.aweme.book.book.optimize.BookRequestManager;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes33.dex */
public final class LearningBookDetailViewModel extends C1334770kjI implements CoroutineScope {
    public static final /* synthetic */ KProperty<Object>[] F;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public String d;
    public int p;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7602t;
    public long y;
    public final /* synthetic */ CoroutineScope b = CoroutineScopeKt.MainScope();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public int e = -1;
    public final MutableLiveData<Boolean> f = new MutableLiveData<>(Boolean.FALSE);
    public final C104U g = new ObservableProperty<BookDetailParams>() { // from class: X.104U
        {
            super(null);
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> property, BookDetailParams bookDetailParams, BookDetailParams bookDetailParams2) {
            String bookId;
            Intrinsics.checkNotNullParameter(property, "property");
            BookDetailParams bookDetailParams3 = bookDetailParams2;
            LearningBookDetailViewModel learningBookDetailViewModel = this.a;
            if (bookDetailParams3 != null) {
                bookId = bookDetailParams3.getBookId();
            } else {
                bookId = null;
            }
            learningBookDetailViewModel.d = bookId;
            this.a.al1(false);
        }
    };
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 32));
    public final MutableLiveData<AnonymousClass1044> i = new MutableLiveData<>();
    public final MutableLiveData<HeaderInfo> j = new MutableLiveData<>();
    public final MutableLiveData<AnonymousClass1041> k = new MutableLiveData<>();
    public final MutableLiveData<AnonymousClass1042> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<List<AnonymousClass1042>> f7601m = new MutableLiveData<>();
    public final MutableLiveData<C104X> n = new MutableLiveData<>(new C104X() { // from class: X.104V
    });
    public final MutableLiveData<Boolean> o = new MutableLiveData<>();
    public final MutableLiveData<Boolean> q = new MutableLiveData<>();
    public final MutableLiveData<C10EY> u = new MutableLiveData<>();
    public final MutableLiveData<C10EB> v = new MutableLiveData<>();
    public final MutableLiveData<C10EA> w = new MutableLiveData<>();
    public final MutableLiveData<Boolean> x = new MutableLiveData<>();
    public final MutableLiveData<Boolean> z = new MutableLiveData<>();
    public final MutableLiveData<BookUserCommentStruct> A = new MutableLiveData<>();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    public final BookDetailParams Zk1() {
        return getValue(this, F[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(LearningBookDetailViewModel.class, "bookDetailParams", "getBookDetailParams()Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        F = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final void bl1() {
        String str = this.d;
        if (str == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LearningBookDetailViewModel$requestUserComment$1(str, this, null), 3, null);
    }

    @Override // X.C1334770kjI, androidx.lifecycle.ViewModel
    public final void onCleared() {
        BookRequestManager bookRequestManager = (BookRequestManager) this.h.getValue();
        BookDetailParams bookDetailParamsZk1 = Zk1();
        Iterator it = ((List) ((AbsRequestManager) bookRequestManager.LIZIZ.getValue()).LIZLLL.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC192265103o) it.next()).LIZ(bookDetailParamsZk1);
        }
        super.onCleared();
    }

    public final void al1(boolean z) {
        if (this.d == null) {
            return;
        }
        Disposable disposableSubscribe = ((BookRequestManager) this.h.getValue()).LIZ(z).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 54), 14), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 55), 14));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        Yk1(disposableSubscribe);
    }
}
