package com.ss.android.ugc.aweme.commerce.sdk.feed.image.button;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PhotoProductButtonModule extends FeedBottomActionBaseModule {
    @Override // X.InterfaceC816630Vty
    public final float LIZLLL(QModel qModel) {
        return 99998;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 34;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhotoProductButtonModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 99998;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return new PhotoProductButtonPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(((UIUtils.getScreenWidth(context) - DimensUtilKt.LIZ(12)) - DimensUtilKt.LIZ(94)) - DimensUtilKt.LIZ(1), DuxUnitExtensionKt.dp2px(36));
        marginLayoutParams.topMargin = DuxUnitExtensionKt.dp2px(4);
        marginLayoutParams.setMarginStart(DuxUnitExtensionKt.dp2px(12));
        marginLayoutParams.bottomMargin = DuxUnitExtensionKt.dp2px(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
        TextPaint paint = textView.getPaint();
        if (paint != null) {
            paint.setFakeBoldText(true);
        }
        return textView;
    }
}
