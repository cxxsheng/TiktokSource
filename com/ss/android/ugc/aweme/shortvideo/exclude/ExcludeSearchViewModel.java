package com.ss.android.ugc.aweme.shortvideo.exclude;

import X.C0G5D;
import X.C407770Fs4;
import Y.AConsumerS97S0100000_9;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;

/* loaded from: classes2.dex */
public final class ExcludeSearchViewModel extends ListViewModel<Object> {
    public String e;
    public final Map<String, C407770Fs4> f = new HashMap();
    public final CompositeDisposable g = new CompositeDisposable();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS327S0000000_29.get$arr$(520));

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.g.dispose();
    }

    public final void loadMore() {
        long j;
        ((LiveData) this.d.getValue()).setValue(1);
        C407770Fs4 c407770Fs4 = (C407770Fs4) ((HashMap) this.f).get(this.e);
        if (c407770Fs4 != null) {
            j = c407770Fs4.LIZIZ;
        } else {
            j = 0;
        }
        this.g.add(C0G5D.LIZ(j, this.e).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 524), 53), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 525), 53)));
    }

    public final void search(String str) {
        List mutableList;
        this.e = str;
        if (str != null) {
            ((LiveData) this.b.getValue()).setValue(1);
            if (((HashMap) this.f).containsKey(str)) {
                C407770Fs4 c407770Fs4 = (C407770Fs4) ((HashMap) this.f).get(str);
                if (c407770Fs4 != null) {
                    List<User> list = c407770Fs4.LIZ;
                    if (list != null) {
                        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                    } else {
                        mutableList = null;
                    }
                    cl1(mutableList, c407770Fs4.LIZJ);
                    return;
                }
                return;
            }
            this.g.add(C0G5D.LIZ(0L, str).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS135S1100000_9(str, this, 37), 53), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 526), 53)));
        }
    }
}
