package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1024440cel;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FamiliarLastReadPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarLastReadModule extends QUIModule {
    public final FamiliarLastReadPresenter a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FamiliarLastReadModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    public FamiliarLastReadModule() {
        super(-1, null);
        this.a = new FamiliarLastReadPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        String aid;
        String aid2;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams == null) {
            return 8;
        }
        C1024440cel c1024440cel = C1024440cel.LIZ;
        String eventType = videoItemParams.getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        Aweme awemeLJJJJI = videoItemParams.LJJJJI();
        if (awemeLJJJJI != null && (aid2 = awemeLJJJJI.getAid()) != null) {
            str = aid2;
        } else {
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null && (aid = aweme.getAid()) != null) {
                str = aid;
            }
        }
        if (!c1024440cel.LIZIZ(eventType, str)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10dc, frameLayout, true);
        return frameLayout;
    }
}
