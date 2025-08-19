package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.time;

import X.AbstractC1071590dso;
import X.InterfaceC1071520dsh;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class TimeInfoUIModule extends ResIdUIModule implements InterfaceC1071520dsh {
    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d27e5;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TimeInfoUIModule";
    }

    public TimeInfoUIModule() {
        super((ConstraintLayout.LayoutParams) null, 3);
    }

    @Override // X.InterfaceC1071520dsh
    public final int getPriority() {
        return PhotosExtrasItem.TIMESTAMP.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC1071590dso() { // from class: X.0drf
            @Override // X.AbstractC1077990e38
            public final void LJJIIJZLJL() {
                View viewLJJIFFI = LJJIFFI();
                Intrinsics.checkNotNull(viewLJJIFFI, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewLJJIFFI).setText(C207520162h.LIZ(TimeUnit.SECONDS.toMillis(LJJJI().getCreateTime()), getContext()));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        Context context = view.getContext();
        if ((view instanceof TextView) && (textView = (TextView) view) != null) {
            Intrinsics.checkNotNull(context);
            ViewUtilsKt.LJIIIZ(textView, Integer.valueOf(LargeFontStyleHelper.Attr.LJJIIJZLJL(context)));
        }
    }
}
