package com.bytedance.xbridge.cn.gen;

import X.C0KG4;
import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_search_searchMiddleCoinChange {
    public static IDLXBridgeMethod create() {
        return new C0KG4() { // from class: X.0KG7
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                ComponentActivity componentActivity;
                SearchIntermediateViewModel searchIntermediateViewModel;
                WeakReference<Function0<Unit>> weakReferenceZk1;
                Function0<Unit> function0;
                C0KG5 params = (C0KG5) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((ownerActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) ownerActivity) != null) {
                    SearchNewGoldTaskViewModel searchNewGoldTaskViewModel = (SearchNewGoldTaskViewModel) new ViewModelProvider(componentActivity).get(SearchNewGoldTaskViewModel.class);
                    searchNewGoldTaskViewModel.getClass();
                    if (Intrinsics.areEqual((Object) params.getScene(), (Object) 1)) {
                        List<C0KG8> coinGuessWords = params.getCoinGuessWords();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(coinGuessWords, 10));
                        Iterator<T> it = coinGuessWords.iterator();
                        while (it.hasNext()) {
                            String word = ((C0KG8) it.next()).getWord();
                            if (word == null) {
                                word = "";
                            }
                            arrayList.add(word);
                        }
                        ((List) searchNewGoldTaskViewModel.f10319t.getValue()).clear();
                        ((List) searchNewGoldTaskViewModel.f10319t.getValue()).addAll(arrayList);
                        WeakReference<SearchIntermediateViewModel> weakReference = searchNewGoldTaskViewModel.u;
                        if (weakReference != null && (searchIntermediateViewModel = weakReference.get()) != null && (weakReferenceZk1 = searchIntermediateViewModel.Zk1()) != null && (function0 = weakReferenceZk1.get()) != null) {
                            function0.invoke();
                        }
                    }
                }
            }
        };
    }
}
