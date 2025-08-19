package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.creation;

import X.C1071580dsn;
import X.C1071610dsq;
import X.C1072320dtz;
import X.InterfaceC1071520dsh;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.component.common.MCastQUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LargeScreenCreationBarUIModule extends MCastQUIModule<C1071610dsq> implements InterfaceC1071520dsh {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LargeScreenCreationBarUIModule";
    }

    public LargeScreenCreationBarUIModule() {
        super(0);
    }

    @Override // X.InterfaceC1071520dsh
    public final int getPriority() {
        return PhotosExtrasItem.CREATION_BAR_LARGE_SCREEN.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new LargeScreenCreationBarPresenter();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.category.component.common.MCastQUIModule
    public final int LJIIZILJ(QModel qModel) {
        C1071580dsn c1071580dsn = (C1071580dsn) qModel;
        if (c1071580dsn == null || ((C1072320dtz) c1071580dsn.d).LIZ.imageInsCreationInfo != null) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(R.id.ffc);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.creation.LargeScreenCreationBarUIModule.onCreateView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new LinearLayout.LayoutParams(-1, -2));
        return frameLayout;
    }
}
