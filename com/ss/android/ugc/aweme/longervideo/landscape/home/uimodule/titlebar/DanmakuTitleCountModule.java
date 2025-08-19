package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.titlebar;

import X.C2293861Ejl;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.ugc.aweme.DanmakuControlStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class DanmakuTitleCountModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DanmakuTitleCountModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public DanmakuTitleCountModule() {
        super(R.id.p57);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeSimplePresenter(fragment) { // from class: X.08nY
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
            public final void LLJZ(LandscapeFeedItem model) throws Resources.NotFoundException {
                long j;
                DanmakuControlStruct danmakuControlStruct;
                Intrinsics.checkNotNullParameter(model, "model");
                Aweme aweme = model.getAweme();
                if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null) {
                    j = danmakuControlStruct.danmakuCnt;
                } else {
                    j = 0;
                }
                String string = getQContext().context().getResources().getString(R.string.__res_0x7f115524, C1HGI.LIZIZ(j));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                TextView textView = (TextView) getQuery().viewNullable();
                if (textView != null) {
                    textView.setText(string);
                }
                C0HHR.LIZ(getView(), string);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        AhaUtil.Companion.getClass();
        Drawable drawableLIZ = C2293861Ejl.LIZ(C2293861Ejl.LJI(R.drawable.__res_0x7f08442e));
        if (drawableLIZ != null) {
            float f = 16;
            drawableLIZ.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setCompoundDrawables(drawableLIZ, null, null, null);
        duxTextView.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        duxTextView.setText("2345条弹幕");
        duxTextView.setTextSpec(DuxTextView.TextSpec.P3S);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061261));
        duxTextView.setShadowLayer(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f, TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061262));
        return duxTextView;
    }
}
