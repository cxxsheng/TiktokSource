package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data;

import X.C1197360h9f;
import X.C1203760hJz;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS47S0210000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public final class AiDataHolderViewModel extends ViewModel {
    public static final /* synthetic */ int f = 0;
    public SearchAiQueryData b;
    public AiCardClientDataHolder c;
    public boolean d;
    public final LinkedHashMap<Integer, AiCardClientDataHolder> a = new LinkedHashMap<>();
    public final MutableLiveData<AiCardClientDataHolder> e = new MutableLiveData<>();

    public final void Yk1() {
        if (SearchTool.LJIIJJI() && !SearchTool.LJIIJ()) {
            SearchTool.LJIILL("checkThread error!");
            SearchTool.LJIIL("SearchCommonCustomCrash", new Exception("checkThread error!"));
        }
    }

    public final List<AiCardClientDataHolder> al1() {
        Yk1();
        Collection<AiCardClientDataHolder> collectionValues = this.a.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt___CollectionsKt.toList(collectionValues);
    }

    public final void clear() {
        Iterator<Map.Entry<Integer, AiCardClientDataHolder>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            this.e.setValue(it.next().getValue());
        }
        this.a.clear();
        this.b = null;
        this.c = null;
    }

    public final void Zk1(Function1<? super AiCardClientDataHolder, Boolean> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        Yk1();
        Iterator<Map.Entry<Integer, AiCardClientDataHolder>> it = this.a.entrySet().iterator();
        while (it.hasNext() && !func.invoke(it.next().getValue()).booleanValue()) {
        }
    }

    public final AiCardClientDataHolder bl1(int i) {
        Yk1();
        AiCardClientDataHolder aiCardClientDataHolder = this.a.get(Integer.valueOf(i));
        if (aiCardClientDataHolder == null) {
            return new AiCardClientDataHolder(-1, new C1197360h9f("", "", null, null, null, null, null, null, false, null, false, null, 4092), false, 33554428);
        }
        return aiCardClientDataHolder;
    }

    public final int el1(String searchId) {
        Object obj;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Yk1();
        Set<Integer> setKeySet = this.a.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            AiCardClientDataHolder aiCardClientDataHolder = this.a.get(next);
            if (aiCardClientDataHolder != null) {
                obj = aiCardClientDataHolder.c;
            }
            if (Intrinsics.areEqual(obj, searchId)) {
                obj = next;
                break;
            }
        }
        Integer num = (Integer) obj;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AiCardClientDataHolder dl1(Integer num, boolean z) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Zk1(new ALambdaS47S0210000_21(num, (Integer) z, (boolean) objectRef, (Ref.ObjectRef<AiCardClientDataHolder>) 0));
        return (AiCardClientDataHolder) objectRef.element;
    }

    public static boolean gl1(AiDataHolderViewModel aiDataHolderViewModel, String str) {
        String str2;
        if (str == null) {
            aiDataHolderViewModel.getClass();
        } else {
            AiCardClientDataHolder aiCardClientDataHolder = aiDataHolderViewModel.c;
            if (aiCardClientDataHolder != null) {
                str2 = aiCardClientDataHolder.c;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, str) && !aiDataHolderViewModel.d) {
                AiCardClientDataHolder aiCardClientDataHolder2 = aiDataHolderViewModel.c;
                if (aiCardClientDataHolder2 != null && aiCardClientDataHolder2.r && !C1203760hJz.LJIIIZ(null, str)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final boolean fl1(AiCardClientDataHolder aiCardClientDataHolder, boolean z) {
        AiCardClientDataHolder aiCardClientDataHolder2;
        if (aiCardClientDataHolder == null) {
            return false;
        }
        if ((z && (this.d || (aiCardClientDataHolder.r && !C1203760hJz.LJIIIZ(aiCardClientDataHolder.p, aiCardClientDataHolder.c)))) || (aiCardClientDataHolder2 = this.c) == null || aiCardClientDataHolder2.a != aiCardClientDataHolder.a) {
            return false;
        }
        return true;
    }

    public final AiCardClientDataHolder cl1(String searchId, boolean z) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Yk1();
        for (Map.Entry<Integer, AiCardClientDataHolder> entry : this.a.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue().c, searchId)) {
                return entry.getValue();
            }
        }
        return new AiCardClientDataHolder(-1, new C1197360h9f("", "", null, null, null, null, null, null, false, null, false, null, 4092), true, 32505852);
    }
}
