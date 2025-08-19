package com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.starevaluate;

import X.C1037840d0N;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1056450dUO;
import X.C1056460dUP;
import X.InterfaceC1058170dXA;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes18.dex */
public final class EvaluationStarModule extends BaseCmtInputModule<C1056460dUP, C1056450dUO> implements InterfaceC1058170dXA {

    /* renamed from: m, reason: collision with root package name */
    public ViewStubDelegate<LinearLayout> f8984m;
    public DuxTextView n;
    public RatingBarWithMinStar o;
    public DuxTextView p;

    @Override // X.InterfaceC1058170dXA
    public final Float U21() {
        RatingBarWithMinStar ratingBarWithMinStar = this.o;
        if (ratingBarWithMinStar != null) {
            return Float.valueOf(ratingBarWithMinStar.getRating());
        }
        return null;
    }

    @Override // X.InterfaceC1058170dXA
    public final boolean wc0() {
        RatingBarWithMinStar ratingBarWithMinStar = this.o;
        if (ratingBarWithMinStar != null && ratingBarWithMinStar.getRating() >= 1.0f) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        if (this.e.g == CommentColorMode.MODE_DARK && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4rh_res_0x7f0ac769)) != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d0446);
        }
        this.f8984m = C1037840d0N.LIZ(R.id._4rh_res_0x7f0ac769, rootView, false);
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.starevaluate.EvaluationStarModule$initView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1056460dUP) obj).LIZ;
            }
        }, new EvaluationStarModule$initView$2(this, null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvaluationStarModule(C1055690dTA inputContext, C1056450dUO viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1058170dXA.class, this, fragment);
        }
    }
}
