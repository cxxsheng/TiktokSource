package com.ss.android.ugc.aweme.search.common.result.sug.icon;

import X.AbstractC1165810gKm;
import X.C1165310gJy;
import X.C2227308hI;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchSugGuideRobotIcon extends AbstractC1165810gKm {
    public static final int LJIIIIZZ = UnitUtils.dp2px(24.0d);
    public final View LIZLLL;
    public final View LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.AbstractC1165810gKm
    public final void LIZ() {
    }

    @Override // X.AbstractC1165810gKm
    public final boolean LIZIZ(SearchSugEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (super.LIZIZ(entity) && C1165310gJy.LJIIIIZZ(entity)) {
            return true;
        }
        return false;
    }

    public final void LJ(SearchSugEntity searchSugEntity) {
        SugExtraInfo sugExtraInfoLJ;
        UrlModel safeImage;
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ImageView imageView = (ImageView) value;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (searchSugEntity != null && (sugExtraInfoLJ = searchSugEntity.LJ()) != null && (safeImage = sugExtraInfoLJ.getSafeImage()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(safeImage));
            lightenImageRequestBuilderLoad.callerId("SearchSugGuideRobotIcon");
            Object value2 = this.LJII.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            lightenImageRequestBuilderLoad.into((SmartImageView) value2);
            lightenImageRequestBuilderLoad.display();
            Object value3 = this.LJII.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ImageView imageView2 = (ImageView) value3;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf  */
    @Override // X.AbstractC1165810gKm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final com.ss.android.ugc.aweme.discover.model.SearchSugEntity r9) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.sug.icon.ECSearchSugGuideRobotIcon.LIZJ(com.ss.android.ugc.aweme.discover.model.SearchSugEntity):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchSugGuideRobotIcon(View ecomGuideRobotView, View sugCompletion) {
        super(ecomGuideRobotView);
        Intrinsics.checkNotNullParameter(ecomGuideRobotView, "ecomGuideRobotView");
        Intrinsics.checkNotNullParameter(sugCompletion, "sugCompletion");
        this.LIZLLL = ecomGuideRobotView;
        this.LJ = sugCompletion;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 825));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 826));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 824));
    }
}
