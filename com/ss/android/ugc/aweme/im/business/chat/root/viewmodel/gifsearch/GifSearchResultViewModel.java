package com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.gifsearch;

import X.C1734760v8R;
import X.C1740710vI2;
import X.C551910Ldy;
import android.util.LruCache;
import androidx.lifecycle.LiveData;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.im.sdk.common.ListViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;

/* loaded from: classes29.dex */
public final class GifSearchResultViewModel extends ListViewModel<C1734760v8R> {
    public static final Lazy<LruCache<String, List<Pair<C551910Ldy, EmojisResponse>>>> n = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(417));
    public C551910Ldy e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(315));
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10524m;

    public GifSearchResultViewModel() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(529));
        this.g = lazy;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(418));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(531));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(530));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(419));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(252));
        ((LiveData) lazy.getValue()).setValue(Integer.valueOf((int) UIUtils.dip2Px(C1740710vI2.LIZIZ(), 74.0f)));
        this.f10524m = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 687));
    }
}
