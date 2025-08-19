package com.ss.android.ugc.aweme.ad.c2.photos.detail;

import X.InterfaceC1071520dsh;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdFlowPhotosExtrasUIModule extends QUIModule implements InterfaceC1071520dsh {
    public final PhotosExtrasItem a;
    public final int b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AdFlowPhotosExtrasUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // X.InterfaceC1071520dsh
    public final int getPriority() {
        return this.a.getPriority();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFlowPhotosExtrasUIModule(PhotosExtrasItem item, int i) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(item, "item");
        this.a = item;
        this.b = i;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(this.b);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.ad.c2.photos.detail.AdFlowPhotosExtrasUIModule.onCreateView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new LinearLayout.LayoutParams(-1, -2));
        frameLayout.setVisibility(8);
        return frameLayout;
    }
}
