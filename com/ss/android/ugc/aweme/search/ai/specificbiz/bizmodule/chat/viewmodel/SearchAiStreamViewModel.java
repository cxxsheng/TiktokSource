package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel;

import X.C1200500hEj;
import X.InterfaceC1204950hLu;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiStreamViewModel extends ViewModel {
    public Function2<? super Integer, ? super AiStreamState, Unit> c;
    public final Map<Integer, MutableLiveData<AiStreamState>> a = new LinkedHashMap();
    public final Map<String, Integer> b = new LinkedHashMap();
    public final List<InterfaceC1204950hLu> d = new ArrayList();

    public final MutableLiveData Zk1(String str) {
        return Yk1((Integer) ((LinkedHashMap) this.b).get(str));
    }

    public final MutableLiveData<AiStreamState> Yk1(Integer num) {
        MutableLiveData<AiStreamState> mutableLiveData = (MutableLiveData) ((LinkedHashMap) this.a).get(num);
        if (mutableLiveData == null) {
            MutableLiveData<AiStreamState> mutableLiveData2 = new MutableLiveData<>();
            this.a.put(num, mutableLiveData2);
            return mutableLiveData2;
        }
        return mutableLiveData;
    }

    public final void al1(final Integer num) {
        Map<String, Integer> map = this.b;
        CollectionsKt__MutableCollectionsKt.removeAll(((LinkedHashMap) map).entrySet(), new Function1<Map.Entry<? extends String, ? extends Integer>, Boolean>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiStreamViewModel$resetState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<? extends String, ? extends Integer> entry) {
                Map.Entry<? extends String, ? extends Integer> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it.getValue(), num));
            }
        });
        this.a.remove(num);
    }

    public final void cl1(final Integer num) {
        Map<String, Integer> map = this.b;
        CollectionsKt__MutableCollectionsKt.removeAll(((LinkedHashMap) map).entrySet(), new Function1<Map.Entry<? extends String, ? extends Integer>, Boolean>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiStreamViewModel$setStreamStateToLoading$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<? extends String, ? extends Integer> entry) {
                Map.Entry<? extends String, ? extends Integer> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it.getValue(), num));
            }
        });
        bl1(num, AiStreamState.LOADING);
    }

    public final void bl1(Integer num, AiStreamState aiStreamState) {
        String str;
        Object next;
        AiStreamState value = Yk1(num).getValue();
        boolean z = false;
        if (value != null && (value == AiStreamState.PAUSE_FINISHED || value == AiStreamState.GENERATE_FINISHED || value == AiStreamState.TIMEOUT || value == AiStreamState.NETWORK_ERROR)) {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StreamStateVM: setStreamState, stream has finish, token=");
            sb.append(num);
            C1200500hEj.LJII("AiStreamState", StringBuilderCache.release(sb));
            return;
        }
        MutableLiveData<AiStreamState> mutableLiveDataYk1 = Yk1(num);
        AiStreamState value2 = mutableLiveDataYk1.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("StreamStateVM: setStreamState, old state=");
        sb2.append(value2);
        sb2.append(", new state=");
        sb2.append(aiStreamState);
        sb2.append(", token=");
        sb2.append(num);
        C1200500hEj.LJII("AiStreamState", StringBuilderCache.release(sb2));
        mutableLiveDataYk1.setValue(aiStreamState);
        Function2<? super Integer, ? super AiStreamState, Unit> function2 = this.c;
        if (function2 != null) {
            function2.invoke(num, aiStreamState);
        }
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            InterfaceC1204950hLu interfaceC1204950hLu = (InterfaceC1204950hLu) it.next();
            if (interfaceC1204950hLu != null) {
                Iterator it2 = ((LinkedHashMap) this.b).entrySet().iterator();
                while (true) {
                    str = null;
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((Map.Entry) next).getValue(), num)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    str = (String) entry.getKey();
                }
                interfaceC1204950hLu.LJLJJI(str, aiStreamState);
            }
        }
    }
}
