package com.ss.android.ugc.aweme.feed.viewmodel;

import X.C554370Lhw;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class FlowAwemeSet extends C554370Lhw<Aweme> {
    public final Lazy LIZLLL;

    public FlowAwemeSet() {
        this(0);
    }

    public boolean LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return true;
    }

    public /* synthetic */ FlowAwemeSet(int i) {
        this((AnonymousClass1) new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
                Aweme it = aweme;
                Intrinsics.checkNotNullParameter(it, "it");
                String aid = it.getAid();
                if (aid == null) {
                    return "";
                }
                return aid;
            }
        });
    }

    public FlowAwemeSet(Function1<? super Aweme, String> function1) {
        super(function1);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((FlowAwemeSet$awemeService$2) new Function0<IAwemeService>() { // from class: com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet$awemeService$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IAwemeService invoke() {
                return AwemeService.LJIJI();
            }
        });
    }

    @Override // X.C554370Lhw
    public final void LJ(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 0) {
            Object value = this.LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((IAwemeService) value).LIZ(new ArrayList(arrayList));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C554370Lhw
    public void LIZLLL(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Aweme aweme : list) {
            if (LJFF(aweme)) {
                Object value = this.LIZLLL.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                Aweme awemeLLIIIZ = ((IAwemeService) value).LLIIIZ(aweme);
                if (awemeLLIIIZ != null) {
                    aweme = awemeLLIIIZ;
                }
                arrayList.add(aweme);
            } else {
                arrayList.add(aweme);
            }
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (list.get(i) != next) {
                list.set(i, next);
            }
            i = i2;
        }
    }
}
