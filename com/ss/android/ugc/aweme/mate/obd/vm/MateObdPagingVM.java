package com.ss.android.ugc.aweme.mate.obd.vm;

import X.C19389610mh;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class MateObdPagingVM extends ViewModel {
    public static int h;
    public static int i;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d = true;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(744));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(742));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(743));

    public final NextLiveData<Boolean> al1() {
        return (NextLiveData) this.e.getValue();
    }

    public final void Yk1() {
        C19389610mh.LIZ("endFromBlockPage");
        if (this.a) {
            this.a = false;
            if (this.d) {
                i--;
            }
            al1().setValue(Boolean.FALSE);
        }
        if (this.b) {
            this.b = false;
            if (this.d) {
                h--;
            }
            ((LiveData) this.f.getValue()).setValue(Boolean.FALSE);
        }
    }

    public final void Zk1() {
        C19389610mh.LIZ("endFromUnblockPage");
        if (this.b) {
            this.b = false;
            if (this.d) {
                h--;
            }
            ((LiveData) this.f.getValue()).setValue(Boolean.FALSE);
        }
    }

    public final boolean bl1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isObdRunning: isBlockPageShowing=");
        sb.append(this.a);
        sb.append(", isAnyPageShowing=");
        sb.append(this.b);
        C19389610mh.LIZ(StringBuilderCache.release(sb));
        if (!this.a && !this.b) {
            return false;
        }
        return true;
    }

    public final void cl1() {
        C19389610mh.LIZ("showFromBlockPage");
        if (!this.a) {
            this.a = true;
            if (this.d) {
                i++;
            }
            al1().setValue(Boolean.TRUE);
        }
        if (!this.b) {
            this.b = true;
            if (this.d) {
                h++;
            }
            ((LiveData) this.f.getValue()).setValue(Boolean.TRUE);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pagingvm - onCleared: isAnyPageShowing=");
        sb.append(this.b);
        sb.append(", needCalShowCount=");
        sb.append(this.d);
        C19389610mh.LIZ(StringBuilderCache.release(sb));
        if (this.d) {
            if (this.b) {
                h--;
            }
            if (this.a) {
                i--;
            }
        }
    }
}
