package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit;

import X.C1417205Zv;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class EditFastReplyViewModel extends ViewModel {
    public static final /* synthetic */ int l = 0;
    public List<C1417205Zv> a = new ArrayList();
    public final List<String> b = new ArrayList();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>(Boolean.FALSE);
    public final MutableLiveData<List<C1417205Zv>> d = new MutableLiveData<>();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(133));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(135));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(132));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(134));
    public int i = -1;
    public int j = -1;
    public int k = -1;

    public final void Yk1() {
        boolean z;
        boolean z2 = true;
        if (((ArrayList) this.b).isEmpty()) {
            int size = this.a.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    C1417205Zv c1417205Zv = this.a.get(i);
                    if (c1417205Zv.LIZ.length() > 0 && !c1417205Zv.LIZIZ) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        } else {
            int i2 = 0;
            while (i2 < ((ArrayList) this.b).size()) {
                if (i2 < ((ArrayList) this.b).size()) {
                    C1417205Zv c1417205Zv2 = this.a.get(i2);
                    if (!c1417205Zv2.LIZIZ && Intrinsics.areEqual(c1417205Zv2.LIZ, ((ArrayList) this.b).get(i2))) {
                        i2++;
                    }
                }
                z = true;
            }
            z = false;
            if (this.a.size() > ((ArrayList) this.b).size()) {
                while (i2 < this.a.size()) {
                    if (!this.a.get(i2).LIZIZ && this.a.get(i2).LIZ.length() > 0) {
                        break;
                    } else {
                        i2++;
                    }
                }
                z2 = z;
            } else {
                z2 = z;
            }
        }
        if (!Intrinsics.areEqual(Boolean.valueOf(z2), this.c.getValue())) {
            this.c.postValue(Boolean.valueOf(z2));
        }
    }

    public final void Zk1(List<String> replyTexts) {
        Intrinsics.checkNotNullParameter(replyTexts, "replyTexts");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(replyTexts, 10));
        for (String str : replyTexts) {
            ((ArrayList) this.b).add(str);
            arrayList.add(new C1417205Zv(str, false));
        }
        List<C1417205Zv> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        this.a = mutableList;
        if (mutableList.size() < 4) {
            this.a.add(new C1417205Zv("", true));
        }
        this.d.postValue(this.a);
    }

    public final void al1(int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the start ");
        sb.append(i);
        sb.append(" the end ");
        sb.append(i2);
        sb.append(" currentPos ");
        sb.append(i3);
        IMLog.i(StringBuilderCache.release(sb));
        this.i = i3;
        this.j = i;
        this.k = i2;
    }
}
