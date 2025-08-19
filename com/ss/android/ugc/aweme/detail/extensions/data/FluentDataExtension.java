package com.ss.android.ugc.aweme.detail.extensions.data;

import X.C1075160dyZ;
import X.C1ADF;
import X.C1ADG;
import X.C1ADJ;
import X.C1ADX;
import X.C1AFW;
import X.InterfaceC2264641Ddj;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FluentDataExtension extends DetailFeedDataExtension<DetailFeedParam, C1AFW<Aweme, ?, ?>> implements Disposable {
    public final /* synthetic */ C1075160dyZ $$delegate_0 = new C1075160dyZ();

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.$$delegate_0.dispose();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.$$delegate_0.isDisposed();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
    }

    public void register(Disposable disposable) {
        this.$$delegate_0.LIZ(disposable);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        super.onDestroy();
        dispose();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        C1AFW<Aweme, ?, ?> injectData = getInjectData();
        if (injectData != null) {
            return injectData.get();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
        C1AFW<Aweme, ?, ?> injectData = getInjectData();
        if (injectData != null) {
            injectData.LIZ(true, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        if (getInjectData() == null) {
            return false;
        }
        return !(r0.LJIIJJI() instanceof C1ADG);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        C1ADX c1adxLJIIJJI;
        C1AFW<Aweme, ?, ?> injectData = getInjectData();
        if (injectData != null) {
            c1adxLJIIJJI = injectData.LJIIJJI();
        } else {
            c1adxLJIIJJI = null;
        }
        return c1adxLJIIJJI instanceof C1ADF;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        C1ADX c1adxLJIILLIIL;
        C1AFW<Aweme, ?, ?> injectData = getInjectData();
        if (injectData != null) {
            c1adxLJIILLIIL = injectData.LJIILLIIL();
        } else {
            c1adxLJIILLIIL = null;
        }
        return c1adxLJIILLIIL instanceof C1ADF;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        C1AFW<Aweme, ?, ?> injectData = getInjectData();
        if (injectData == null) {
            return;
        }
        if (injectData.LJIIJJI() instanceof C1ADJ) {
            injectData.retry();
        } else {
            injectData.LJ(injectData.size() - 1);
        }
    }

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        C1075160dyZ c1075160dyZ = this.$$delegate_0;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposable);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        C1AFW<Aweme, ?, ?> injectData = getInjectData();
        if (injectData == null) {
            return false;
        }
        Disposable disposableSubscribe = injectData.getStatus().map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(107), 3)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, (FluentDataExtension) injectData, (C1AFW<Aweme, ?, ?>) 31), 31), new AConsumerS133S0100000_46((Function1) AFLambdaS356S0000000_4.get$arr$(225), 31));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
        return true;
    }
}
