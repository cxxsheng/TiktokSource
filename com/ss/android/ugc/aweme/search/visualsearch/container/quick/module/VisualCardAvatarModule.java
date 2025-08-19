package com.ss.android.ugc.aweme.search.visualsearch.container.quick.module;

import X.C865700Xqv;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VisualCardAvatarModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VisualCardAvatarModule";
    }

    public VisualCardAvatarModule() {
        super(R.id.a_9_res_0x7f0a0cbd);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C865700Xqv() { // from class: X.0Xrk
            @Override // X.C865700Xqv
            public final void c0(final SmartImageView avatar) {
                Intrinsics.checkNotNullParameter(avatar, "avatar");
                avatar.setImportantForAccessibility(1);
                avatar.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0Y2a
                    @Override // android.view.View.AccessibilityDelegate
                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                        String nickname;
                        Aweme aweme;
                        User author;
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        Resources resources = avatar.getResources();
                        Object[] objArr = new Object[1];
                        SearchCardStaggerModel searchCardStaggerModel = this.i;
                        if (searchCardStaggerModel == null || (aweme = searchCardStaggerModel.f8617m) == null || (author = aweme.getAuthor()) == null || (nickname = author.getNickname()) == null) {
                            nickname = "";
                        }
                        objArr[0] = nickname;
                        info.setContentDescription(resources.getString(R.string.__res_0x7f117846, objArr));
                        info.setClassName(Button.class.getName());
                    }
                });
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d30c6, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        layoutParams.height = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
