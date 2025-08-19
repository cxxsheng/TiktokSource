package com.ss.android.ugc.aweme.base.module.selection.bottom;

import X.C21629519e6;
import X.C850710XIs;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerNative;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SelectionBottomAvatarModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SelectionBottomAvatarModule";
    }

    public SelectionBottomAvatarModule() {
        super(null, 0, null, null, 15);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        SearchBasePresenter searchBasePresenter = new SearchBasePresenter() { // from class: X.0XmM
            public View i;
            public CircleImageView j;
            public TextView k;
            public final String l = "VideoCardBottomAvatar";

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) throws Resources.NotFoundException {
                ShortAnswer shortAnswerLIZLLL;
                UrlModel avatarThumb;
                ImageView imageView;
                Resources resources;
                User author;
                Intrinsics.checkNotNullParameter(model, "model");
                this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b4p);
                this.j = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b_6_res_0x7f0a1319);
                this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b_5_res_0x7f0a1318);
                View view = this.i;
                if (view != null) {
                    view.setVisibility(8);
                }
                Aweme aweme = model.f8617m;
                CharSequence string = null;
                if (aweme != null && (shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme)) != null && shortAnswerLIZLLL.getDisplayType() == 1) {
                    CircleImageView circleImageView = this.j;
                    if (aweme.getAuthor() != null && (author = aweme.getAuthor()) != null) {
                        avatarThumb = author.getAvatarThumb();
                    } else {
                        avatarThumb = null;
                    }
                    FrescoHelper.LJI(circleImageView, avatarThumb, (int) UIUtils.dip2Px(QPresenterKt.getContext(this), 20.0f), (int) UIUtils.dip2Px(QPresenterKt.getContext(this), 20.0f), this.l);
                    User author2 = aweme.getAuthor();
                    if (author2 != null) {
                        String strLIZLLL = UserNameUtils.LIZLLL(author2);
                        if (!TextUtils.isEmpty(strLIZLLL)) {
                            TextView textView = this.k;
                            if (textView != null) {
                                textView.setText(strLIZLLL);
                            }
                        } else {
                            SpannableString spannableStringLIZLLL = C1345890l1E.LIZLLL(getView().getContext(), 0, aweme.getNicknamePosition(), author2.getNickname());
                            TextView textView2 = this.k;
                            if (textView2 != null) {
                                textView2.setText(spannableStringLIZLLL);
                            }
                        }
                    }
                    CircleImageView circleImageView2 = this.j;
                    if (circleImageView2 != null && (resources = circleImageView2.getResources()) != null) {
                        Object[] objArr = new Object[1];
                        TextView textView3 = this.k;
                        if (textView3 != null) {
                            string = textView3.getText();
                        }
                        objArr[0] = string;
                        string = resources.getString(R.string.__res_0x7f110838, objArr);
                    }
                    CircleImageView circleImageView3 = this.j;
                    if (circleImageView3 != null) {
                        circleImageView3.setContentDescription(string);
                    }
                    View view2 = this.i;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    if (GeneralSearchVideoPlayerNative.LIZ() && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b_p_res_0x7f0a1308)) != null) {
                        imageView.setVisibility(0);
                    }
                }
            }
        };
        LJJ(searchBasePresenter);
        qGroupPresenter2.add(searchBasePresenter);
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        ShortAnswer shortAnswerLIZLLL;
        if (qModel == null) {
            return 0;
        }
        if (qModel instanceof SearchCardParams) {
            searchCardParams = (SearchCardParams) qModel;
        } else {
            searchCardParams = null;
        }
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && !C21629519e6.LJJJIL(aweme) && (shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme)) != null && shortAnswerLIZLLL.getDisplayType() == 1) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d30dd);
        ViewGroup.LayoutParams layoutParams2 = viewLJIIZILJ.getLayoutParams();
        if (!(layoutParams2 instanceof RelativeLayout.LayoutParams) || (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) == null) {
            layoutParams = new RelativeLayout.LayoutParams(viewLJIIZILJ.getLayoutParams());
        }
        layoutParams.addRule(2, R.id.rd2);
        layoutParams.addRule(8, R.id.oe4);
        layoutParams.addRule(9, -1);
        layoutParams.bottomMargin = (int) C850710XIs.LIZIZ(8);
        layoutParams.leftMargin = (int) C850710XIs.LIZIZ(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, layoutParams);
        return viewLJIIZILJ;
    }
}
