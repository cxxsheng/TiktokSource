package com.ss.android.ugc.aweme.longvideo.modules.vertical.bottom;

import X.C1682540tmD;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongVideoFeedVerticalSeekBarModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongVideoFeedVerticalSeekBarModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 4;
    }

    public LongVideoFeedVerticalSeekBarModule() {
        super(R.id.p_m);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbsLVFeedPresenter() { // from class: X.08hm
            public final AObjectS144S0100000_4 b = new AObjectS144S0100000_4(this, 179);
            public final AObjectS144S0100000_4 c = new AObjectS144S0100000_4(this, 178);
            public final AObjectS144S0100000_4 d = new AObjectS144S0100000_4(this, 177);

            @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
            public final void bind(VideoItemParams videoItemParams) {
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                if (!videoItemParams.isFeedLongVideoCardCanOperate) {
                    ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.08hn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.srd);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setEnabled(false);
                            }
                        }
                    });
                }
            }

            @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
            public final void observeVM(Fragment fragment) {
                super.observeVM(fragment);
                if (fragment != null) {
                    C2145808Mb.LIZ(fragment).d.observe(fragment, this.b);
                    C2145808Mb.LIZ(fragment).f.observe(fragment, this.c);
                    C2145808Mb.LIZ(fragment).e.observe(fragment, this.d);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        C1682540tmD c1682540tmD = new C1682540tmD(0);
        c1682540tmD.LJJJJ(true);
        arrayList.add(c1682540tmD.LJIILIIL());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(context);
    }
}
