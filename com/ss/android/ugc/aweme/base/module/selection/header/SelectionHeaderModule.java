package com.ss.android.ugc.aweme.base.module.selection.header;

import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class SelectionHeaderModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SelectionHeaderModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        SearchBasePresenter searchBasePresenter = new SearchBasePresenter() { // from class: X.0XmV
            public ConstraintLayout i;
            public CircleImageView j;
            public TextView k;
            public TextView l;

            /* renamed from: m, reason: collision with root package name */
            public final String f2453m = "VideoCardBottomAvatar";

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                ShortAnswer shortAnswerLIZLLL;
                C0ZHL c0zhlLJIL;
                FragmentActivity fragmentActivity;
                C899580ZAr value;
                Intrinsics.checkNotNullParameter(model, "model");
                this.i = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.og7);
                this.j = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.kyh);
                this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._294_res_0x7f0abdbc);
                this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._296_res_0x7f0abdbe);
                ConstraintLayout constraintLayout = this.i;
                if (constraintLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS58S0100000_21(this, 82));
                }
                TextView textView = this.l;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ConstraintLayout constraintLayout2 = this.i;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(8);
                }
                Aweme aweme = model.f8617m;
                String str = null;
                if (aweme != null && (shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme)) != null && shortAnswerLIZLLL.getDisplayType() == 1) {
                    ShortAnswer.SaPrefix saPrefix = shortAnswerLIZLLL.getSaPrefix();
                    if (saPrefix != null && (saPrefix.getIconUrl().length() > 0 || saPrefix.getText().length() > 0)) {
                        CircleImageView circleImageView = this.j;
                        if (circleImageView != null) {
                            FrescoHelper.LJIIJ(circleImageView, saPrefix.getIconUrl(), (int) UIUtils.dip2Px(QPresenterKt.getContext(this), 18.0f), (int) UIUtils.dip2Px(QPresenterKt.getContext(this), 18.0f), Bitmap.Config.ARGB_8888, this.f2453m);
                        }
                        TextView textView2 = this.k;
                        if (textView2 != null) {
                            textView2.setText(saPrefix.getText());
                        }
                    } else {
                        InterfaceC862100Xl7 interfaceC862100Xl7 = model.a;
                        if (interfaceC862100Xl7 != null && (c0zhlLJIL = interfaceC862100Xl7.LJIL()) != null && (fragmentActivity = c0zhlLJIL.LIZJ) != null && (value = ((SearchKeywordViewModel) ViewModelProviders.of(fragmentActivity).get(SearchKeywordViewModel.class)).Yk1().getValue()) != null) {
                            str = value.LIZ;
                        }
                        String contentText = shortAnswerLIZLLL.getContentText();
                        if (contentText.length() != 0) {
                            str = contentText;
                        }
                        TextView textView3 = this.l;
                        if (textView3 != null) {
                            textView3.setText(str);
                            textView3.setVisibility(0);
                        }
                    }
                    ConstraintLayout constraintLayout3 = this.i;
                    if (constraintLayout3 != null) {
                        constraintLayout3.setVisibility(0);
                    }
                }
            }
        };
        LJJ(searchBasePresenter);
        qGroupPresenter2.add(searchBasePresenter);
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SelectionHeaderModule(View rootView) {
        super(rootView, 0, null, 0 == true ? 1 : 0, 14);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        ShortAnswer shortAnswerLIZLLL;
        if (qModel == null) {
            return 0;
        }
        if ((qModel instanceof SearchCardParams) && (searchCardParams = (SearchCardParams) qModel) != null && (aweme = searchCardParams.f8617m) != null && (shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme)) != null && shortAnswerLIZLLL.getDisplayType() == 1) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d312c);
        ViewGroup.LayoutParams layoutParams = viewLJIIZILJ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            float f = 16;
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return viewLJIIZILJ;
    }
}
