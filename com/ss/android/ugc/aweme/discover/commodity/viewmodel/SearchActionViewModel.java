package com.ss.android.ugc.aweme.discover.commodity.viewmodel;

import X.C510780Jtp;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes20.dex */
public final class SearchActionViewModel extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final MutableLiveData<Pair<String, SearchResultParam>> a = new MutableLiveData<>();

    public final void Yk1(LifecycleOwner owner, Function1<? super Pair<String, ? extends SearchResultParam>, Boolean> Block) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(Block, "Block");
        this.a.observe(owner, new C510780Jtp(new ALambdaS499S0200000_26((Function1) Block, (Function1<? super Pair<String, ? extends SearchResultParam>, Boolean>) this, (SearchActionViewModel) 11)));
    }

    public final void Zk1(FragmentActivity activity, String type, String searchFrom, boolean z, SearchResultParam searchResultParam, boolean z2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(searchFrom, "searchFrom");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SearchActionViewModel$switchTab$1(activity, type, z2, searchResultParam, this, searchFrom, z, null), 3, null);
    }
}
