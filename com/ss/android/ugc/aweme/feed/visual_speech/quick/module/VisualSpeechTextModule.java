package com.ss.android.ugc.aweme.feed.visual_speech.quick.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.visual_speech.config.VisualSpeechConfig;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.highlight.VisualSpeechHighlightPresenter;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.highlight.VisualSpeechSelectionPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VisualSpeechTextModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VisualSpeechTextModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new VisualSpeechHighlightPresenter());
        qGroupPresenter.add(new VisualSpeechSelectionPresenter());
        qGroupPresenter.add(new VisualSpeechPresenterParent() { // from class: X.19VU
            @Override // com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent
            public final void LJJIJIL(C19VI panelParams) {
                Fragment fragment;
                FragmentActivity activity;
                Intrinsics.checkNotNullParameter(panelParams, "panelParams");
                NestedScrollView nestedScrollView = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.wzg);
                if (nestedScrollView != null) {
                    nestedScrollView.setNestedScrollingEnabled(false);
                    nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: X.0eOX
                        @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                        public final void onScrollChange(NestedScrollView v, int i, int i2, int i3, int i4) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            if (i2 - i4 < 0 && i2 == 0) {
                                if (!v.canScrollVertically(-1) && v.isNestedScrollingEnabled()) {
                                    if (v.isNestedScrollingEnabled()) {
                                        v.setNestedScrollingEnabled(false);
                                        v.requestLayout();
                                        return;
                                    }
                                    return;
                                }
                                if (v.isNestedScrollingEnabled()) {
                                    return;
                                }
                                v.setNestedScrollingEnabled(true);
                                v.requestLayout();
                                return;
                            }
                            if (v.isNestedScrollingEnabled()) {
                                return;
                            }
                            v.setNestedScrollingEnabled(true);
                            v.requestLayout();
                        }
                    });
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._3kd_res_0x7f0abfff);
                if (textView != null && (fragment = this.h) != null && (activity = fragment.getActivity()) != null) {
                    C1444405eJ.LIZ(textView, activity, textView, panelParams.getAweme(), (String) VisualSpeechConfig.LJIILJJIL.getValue());
                }
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.oj3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return CollectionsKt__CollectionsJVMKt.listOf(new VisualSpeechBottomAreaModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSpeechTextModule(View root) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(root, "root");
        this.a = root;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
