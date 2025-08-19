package com.ss.android.ugc.aweme.search.common;

import X.C1181120gjT;
import X.C1183440gnD;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchContentType;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchViewModel extends C1183440gnD {
    public static final /* synthetic */ int o = 0;
    public String b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public ECSearchContentType h;
    public SearchResultParam i;
    public ECSearchParam j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12040m;
    public boolean n;

    public final NextLiveData<ECSearchContentType> Zk1() {
        return (NextLiveData) this.e.getValue();
    }

    public ECSearchViewModel() {
        super(0);
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(871));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(650));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(649));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(870));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(648));
        this.n = true;
    }

    public final void bl1(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (TextUtils.isEmpty(param.getKeyword())) {
            return;
        }
        ((LiveData) this.d.getValue()).setValue(param);
    }

    public final void al1(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (TextUtils.isEmpty(param.getKeyword())) {
            return;
        }
        this.i = param;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSearch,keyword:");
        sb.append(param.getKeyword());
        sb.append(",enterMethod:");
        sb.append(param.getEnterMethod());
        sb.append(",searchFrom:");
        sb.append(param.getSearchFrom());
        C1181120gjT.LIZLLL("ECSearchFragment", StringBuilderCache.release(sb));
        Yk1(ECSearchContentType.RESULT, false);
    }

    public final void cl1(String keyword, boolean z) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (z) {
            ((LiveData) this.c.getValue()).postValue(keyword);
        } else {
            ((LiveData) this.c.getValue()).setValue(keyword);
        }
    }

    public final void Yk1(ECSearchContentType type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changePageType,from:");
        sb.append(Zk1().getValue());
        sb.append(",to:");
        sb.append(type);
        sb.append(",isFromBack:");
        sb.append(z);
        C1181120gjT.LIZLLL("ECSearchFragment", StringBuilderCache.release(sb));
        if (type == ECSearchContentType.SUG) {
            this.k = z;
        }
        if (type == ECSearchContentType.RESULT) {
            this.l = z;
        }
        this.h = Zk1().getValue();
        Zk1().setValue(type);
    }
}
