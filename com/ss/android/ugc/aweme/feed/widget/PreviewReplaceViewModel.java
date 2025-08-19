package com.ss.android.ugc.aweme.feed.widget;

import X.C1627510sLS;
import X.C183P;
import Y.AActionS585S0100000_22;
import androidx.fragment.app.Fragment;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewReplaceViewModel extends C1627510sLS {
    public static final /* synthetic */ int e = 0;
    public final CompositeDisposable b;
    public final ICommonFeedService c;
    public final Lazy d;

    public /* synthetic */ PreviewReplaceViewModel(int i) {
        this();
    }

    public PreviewReplaceViewModel() throws Throwable {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        this.c = CommonFeedService.LIZ();
        new ArrayDeque();
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(429));
        Disposable disposableSubscribe = Yk1().subscribe(new AActionS585S0100000_22(this, 8));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe);
    }

    public static final class Companion {
        public static PreviewReplaceViewModel LIZ(VHPreviewContext vHPreviewContext) {
            Fragment fragment;
            if (vHPreviewContext != null && (fragment = vHPreviewContext.z) != null) {
                return (PreviewReplaceViewModel) C183P.LIZIZ(fragment, AFLambdaS380S0000000_22.get$arr$(185)).LIZ(PreviewReplaceViewModel.class);
            }
            return null;
        }
    }

    public final void Zk1(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        ((Map) this.d.getValue()).get(Integer.valueOf(System.identityHashCode(aweme)));
    }

    public final void al1(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        ((Map) this.d.getValue()).get(Integer.valueOf(System.identityHashCode(aweme)));
    }
}
