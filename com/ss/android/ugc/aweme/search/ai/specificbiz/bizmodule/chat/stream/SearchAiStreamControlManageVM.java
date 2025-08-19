package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream;

import X.C1196770h8i;
import X.C1200230hEI;
import X.C1201970hH6;
import X.C1205060hM5;
import X.C960420azV;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiStreamViewModel;
import defpackage.SearchAiStreamControlVM;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiStreamControlManageVM extends ViewModel {
    public static final /* synthetic */ int l = 0;
    public final NextLiveData<C1201970hH6> a = new NextLiveData<>();
    public final MutableLiveData<AiCardClientDataHolder> b = new MutableLiveData<>();
    public final MutableLiveData<AiCardClientDataHolder> c = new MutableLiveData<>();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(621));
    public final NextLiveData<Pair<AiCardClientDataHolder, C960420azV>> e = new NextLiveData<>();
    public final MutableLiveData<C1205060hM5> f = new MutableLiveData<>();
    public final MutableLiveData<String> g = new MutableLiveData<>();
    public final MutableLiveData<String> h = new MutableLiveData<>();
    public final C1196770h8i<String> i = new C1196770h8i<>();
    public final ConcurrentHashMap<String, SearchAiStreamControlVM> j = new ConcurrentHashMap<>();
    public final NextLiveData<Pair<AiCardClientDataHolder, AiStreamCommand>> k = new NextLiveData<>();

    public final SearchAiStreamViewModel dl1() {
        return (SearchAiStreamViewModel) this.d.getValue();
    }

    public final void Yk1() {
        Iterator<Map.Entry<String, SearchAiStreamControlVM>> it = this.j.entrySet().iterator();
        while (it.hasNext()) {
            SearchAiStreamControlVM value = it.next().getValue();
            value.LIZIZ.removeObserver(value.LJIILJJIL);
            MutableLiveData mutableLiveData = value.LJIJ;
            if (mutableLiveData != null) {
                mutableLiveData.removeObserver(value.LJIIZILJ);
            }
        }
        this.j.clear();
        this.f.setValue(null);
    }

    public final void gl1(String str) {
        this.i.LJIIIIZZ(str);
    }

    public final SearchAiStreamControlVM cl1(String str) {
        if (str != null && str.length() != 0) {
            return this.j.get(str);
        }
        return null;
    }

    public final void Zk1(AiStreamCommand command) {
        Set linkedHashSet;
        Intrinsics.checkNotNullParameter(command, "command");
        MutableLiveData<C1205060hM5> mutableLiveData = this.f;
        C1205060hM5 value = mutableLiveData.getValue();
        if (value != null && (linkedHashSet = value.LIZ) != null) {
            linkedHashSet.remove(command);
        } else {
            linkedHashSet = new LinkedHashSet();
        }
        mutableLiveData.setValue(new C1205060hM5(linkedHashSet, new Pair(command, CommandHandleState.END)));
    }

    public final void al1(AiStreamCommand command) {
        Set<AiStreamCommand> setMutableSetOf;
        Intrinsics.checkNotNullParameter(command, "command");
        MutableLiveData<C1205060hM5> mutableLiveData = this.f;
        C1205060hM5 value = mutableLiveData.getValue();
        if (value != null && (setMutableSetOf = value.LIZ) != null) {
            setMutableSetOf.add(command);
        } else {
            setMutableSetOf = SetsKt__SetsKt.mutableSetOf(command);
        }
        mutableLiveData.setValue(new C1205060hM5(setMutableSetOf, new Pair(command, CommandHandleState.START)));
    }

    public final void bl1(Function1<? super SearchAiStreamControlVM, Boolean> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        C1200230hEI.LIZ();
        Iterator<Map.Entry<String, SearchAiStreamControlVM>> it = this.j.entrySet().iterator();
        while (it.hasNext() && !func.invoke(it.next().getValue()).booleanValue()) {
        }
    }

    public final void fl1(String str) {
        if (str != null && str.length() != 0) {
            C1200230hEI.LIZ();
            SearchAiStreamControlVM searchAiStreamControlVMRemove = this.j.remove(str);
            if (searchAiStreamControlVMRemove != null) {
                searchAiStreamControlVMRemove.LIZIZ.removeObserver(searchAiStreamControlVMRemove.LJIILJJIL);
                MutableLiveData mutableLiveData = searchAiStreamControlVMRemove.LJIJ;
                if (mutableLiveData != null) {
                    mutableLiveData.removeObserver(searchAiStreamControlVMRemove.LJIIZILJ);
                }
            }
        }
    }

    public static void el1(SearchAiStreamControlManageVM searchAiStreamControlManageVM, AiCardClientDataHolder aiCardClientDataHolder, boolean z, int i) {
        if ((i & 1) != 0) {
            aiCardClientDataHolder = null;
        }
        searchAiStreamControlManageVM.a.setValue(new C1201970hH6(aiCardClientDataHolder));
        searchAiStreamControlManageVM.bl1(new ALambdaS499S0200000_26(aiCardClientDataHolder, searchAiStreamControlManageVM, 47));
    }
}
