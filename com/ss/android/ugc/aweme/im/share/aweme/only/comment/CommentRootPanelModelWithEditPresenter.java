package com.ss.android.ugc.aweme.im.share.aweme.only.comment;

import X.AbstractC1069060doj;
import X.C1065070diI;
import X.C1069070dok;
import X.C901103Xi;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS26S0600000_24;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class CommentRootPanelModelWithEditPresenter extends QPresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        DialogFragment dialogFragment;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<List<IMContact>> mutableLiveData3;
        if (!(qModel instanceof C1069070dok)) {
            return;
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.giq);
        final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.k_e_res_0x7f0a4cbb);
        NestedScrollView nestedScrollView = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x2k);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.eav);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x5d);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.s1t);
        C1069070dok c1069070dok = (C1069070dok) qModel;
        AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
        if (abstractC1069060doj != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null) {
            SocialIMViewModel socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(c1069070dok, SocialIMViewModel.class, null);
            if (socialIMViewModel != null && (mutableLiveData3 = socialIMViewModel.e) != null) {
                mutableLiveData3.observe(dialogFragment, new C901103Xi(new ALambdaS888S0100000_4(qModel, 301)));
            }
            SocialIMViewModel socialIMViewModel2 = (SocialIMViewModel) C1065070diI.LIZ(c1069070dok, SocialIMViewModel.class, null);
            if (socialIMViewModel2 != null && (mutableLiveData2 = socialIMViewModel2.a) != null) {
                mutableLiveData2.observe(dialogFragment, new C901103Xi(new ALambdaS26S0600000_24(nestedScrollView, frameLayout, this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 1)));
            }
            SocialIMViewModel socialIMViewModel3 = (SocialIMViewModel) C1065070diI.LIZ(c1069070dok, SocialIMViewModel.class, null);
            if (socialIMViewModel3 != null && (mutableLiveData = socialIMViewModel3.f12338m) != null) {
                mutableLiveData.observe(dialogFragment, new C901103Xi(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.share.aweme.only.comment.CommentRootPanelModelWithEditPresenter$onBind$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        int height;
                        int height2;
                        int height3;
                        if (bool.booleanValue()) {
                            ViewGroup.LayoutParams layoutParams = this.this$0.getView().getLayoutParams();
                            if (layoutParams != null) {
                                FrameLayout frameLayout2 = frameLayout;
                                int height4 = 0;
                                if (frameLayout2 != null) {
                                    height = frameLayout2.getHeight();
                                } else {
                                    height = 0;
                                }
                                View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                if (view != null) {
                                    height2 = view.getHeight();
                                } else {
                                    height2 = 0;
                                }
                                int i = height + height2;
                                View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                if (view2 != null) {
                                    height3 = view2.getHeight();
                                } else {
                                    height3 = 0;
                                }
                                float f = 12;
                                int iRoundToInt = i + height3 + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                if (view3 != null) {
                                    height4 = view3.getHeight();
                                }
                                layoutParams.height = iRoundToInt + height4 + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                            this.this$0.getView().requestLayout();
                        } else {
                            ViewGroup.LayoutParams layoutParams2 = this.this$0.getView().getLayoutParams();
                            if (layoutParams2 != null) {
                                layoutParams2.width = -1;
                            }
                            ViewGroup.LayoutParams layoutParams3 = this.this$0.getView().getLayoutParams();
                            if (layoutParams3 != null) {
                                layoutParams3.height = -2;
                            }
                            this.this$0.getView().requestLayout();
                        }
                        return Unit.INSTANCE;
                    }
                }));
            }
        }
    }
}
