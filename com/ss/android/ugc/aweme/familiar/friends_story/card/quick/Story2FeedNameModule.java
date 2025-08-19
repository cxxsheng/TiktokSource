package com.ss.android.ugc.aweme.familiar.friends_story.card.quick;

import X.AbstractC1078480e3v;
import X.AnonymousClass0341;
import X.C1065390dio;
import X.C1078470e3u;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.SharePostInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2FeedNameModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2FeedNameModule";
    }

    public Story2FeedNameModule() {
        super(R.id.y9b);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C1065390dio());
        qGroupPresenter2.add(new AbstractC1078480e3v() { // from class: X.0eSK
            public DuxTextView n;

            @Override // X.AbstractC1078480e3v
            public final void initView(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._2ao_res_0x7f0ab825);
            }

            @Override // X.AbstractC1078480e3v
            public final void T(C1078470e3u c1078470e3u) {
                StringBuilder sb;
                String str;
                SharePostInfo sharePostInfo;
                super.T(c1078470e3u);
                Aweme aweme = this.j;
                boolean z = true;
                if (aweme != null && aweme.isSharePost) {
                    DuxTextView duxTextView = this.n;
                    if (duxTextView != null) {
                        duxTextView.setVisibility(0);
                    }
                    Aweme aweme2 = this.j;
                    String str2 = null;
                    if (aweme2 == null || aweme2.sharePostOriginComment == null) {
                        z = false;
                    }
                    if (aweme2 != null && (sharePostInfo = aweme2.sharePostInfo) != null) {
                        str2 = sharePostInfo.shareType;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(str2, "live_room");
                    DuxTextView duxTextView2 = this.n;
                    if (duxTextView2 != null) {
                        if (z) {
                            sb = StringBuilderCache.get();
                            sb.append("转发");
                            str = "了评论";
                        } else if (zAreEqual) {
                            sb = StringBuilderCache.get();
                            sb.append("转发");
                            str = "了直播";
                        } else {
                            sb = StringBuilderCache.get();
                            sb.append("转发");
                            str = "了作品";
                        }
                        sb.append(str);
                        duxTextView2.setText(StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                }
                DuxTextView duxTextView3 = this.n;
                if (duxTextView3 == null) {
                    return;
                }
                duxTextView3.setVisibility(8);
            }
        });
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (!(qModel instanceof C1078470e3u)) {
            return 8;
        }
        C1078470e3u c1078470e3u = (C1078470e3u) qModel;
        if (AnonymousClass0341.LIZIZ(c1078470e3u.b)) {
            return AnonymousClass0341.LIZ(c1078470e3u.b, "name_module");
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10e6, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
