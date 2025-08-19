package com.ss.android.ugc.aweme.poi.ugc.component.feed_photos;

import X.AbstractC1071590dso;
import X.C0OCC;
import X.C858520XfL;
import X.C968880bD9;
import X.C990503nI;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.rxkotlin.SubscribersKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PhotoRateScorePhotosExtrasTagsPresenter extends AbstractC1071590dso {
    public final Observable<C968880bD9> i;
    public SmartImageView j;
    public DuxTextView k;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f11757m;

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        Disposable disposable = this.f11757m;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f11757m = null;
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        this.f11757m = SubscribersKt.LIZ(this.i, new ALambdaS908S0100000_24(this, 583), SubscribersKt.LIZJ, new ALambdaS922S0100000_38(this, 635));
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        View viewLJJII = LJJII(R.id.t9c);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJII, R.id.t83);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJII, R.id.t82);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        RecyclerView recyclerView = (RecyclerView) LJJII(R.id.t84);
        this.l = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scoreRecyclerView");
            recyclerView = null;
        }
        recyclerView.setAdapter(C990503nI.a);
        RecyclerView recyclerView3 = this.l;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scoreRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setHasFixedSize(true);
        RecyclerView recyclerView4 = this.l;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scoreRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.addOnItemTouchListener(new C858520XfL() { // from class: X.0cUu
            @Override // X.C858520XfL, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }
        });
        RecyclerView recyclerView5 = this.l;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scoreRecyclerView");
        } else {
            recyclerView2 = recyclerView5;
        }
        recyclerView2.addItemDecoration(C0OCC.a);
        LJJIFFI().setVisibility(8);
    }

    public PhotoRateScorePhotosExtrasTagsPresenter(Observable<C968880bD9> rateItem) {
        Intrinsics.checkNotNullParameter(rateItem, "rateItem");
        this.i = rateItem;
    }
}
