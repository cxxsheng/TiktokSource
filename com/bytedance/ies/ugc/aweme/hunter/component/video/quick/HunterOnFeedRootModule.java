package com.bytedance.ies.ugc.aweme.hunter.component.video.quick;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HunterOnFeedRootModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "HunterOnFeedRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new HunterOnFeedPresenter();
    }

    public HunterOnFeedRootModule() {
        super(-1);
    }

    public HunterOnFeedRootModule(Object obj) {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setId(R.id.zj7);
        SceneContextHookUtil.setViewInvokePoint(frameLayout2, "com.bytedance.ies.ugc.aweme.hunter.component.video.quick.HunterOnFeedRootModule.onCreateView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2);
        SmartImageView smartImageView = new SmartImageView(context);
        smartImageView.setId(R.id.e_5_res_0x7f0a26b6);
        SceneContextHookUtil.setViewInvokePoint(smartImageView, "com.bytedance.ies.ugc.aweme.hunter.component.video.quick.HunterOnFeedRootModule.onCreateView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.LayoutParams(-1, -1));
        smartImageView.setActualImageScaleType(ScaleType.FIT_XY);
        smartImageView.setPlaceholderImage(new ColorDrawable(0));
        smartImageView.setBackground(new ColorDrawable(0));
        frameLayout.addView(smartImageView);
        return frameLayout;
    }
}
