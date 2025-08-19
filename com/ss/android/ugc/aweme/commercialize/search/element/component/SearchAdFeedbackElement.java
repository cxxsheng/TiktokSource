package com.ss.android.ugc.aweme.commercialize.search.element.component;

import X.C0YOX;
import X.C877530YNw;
import X.C877570YOa;
import android.view.View;
import com.ss.android.ugc.aweme.commercialize.model.AdLabelPosition;
import com.ss.android.ugc.aweme.commercialize.model.ComponentDisplayControl;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.SingleColumnLabelPosition;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdFeedbackElement extends C877570YOa {
    public final Lazy LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdFeedbackElement(C0YOX searchAdElementParam) {
        super(searchAdElementParam);
        Intrinsics.checkNotNullParameter(searchAdElementParam, "searchAdElementParam");
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, searchAdElementParam, 19));
    }

    @Override // X.C877570YOa
    public final void LJIILL(Aweme aweme) {
        boolean z;
        String str;
        SearchData searchAdData;
        ComponentDisplayControl componentDisplayControl;
        View view;
        View view2;
        SearchData searchAdData2;
        AdLabelPosition adLabelPosition;
        SingleColumnLabelPosition single;
        Integer outflow;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZJ = aweme;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (searchAdData2 = awemeRawAdLIZIZ.getSearchAdData()) != null && (adLabelPosition = searchAdData2.getAdLabelPosition()) != null && (single = adLabelPosition.getSingle()) != null && (outflow = single.getOutflow()) != null && outflow.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C877530YNw c877530YNw = (C877530YNw) this.LJ.getValue();
            if (c877530YNw != null && (view2 = c877530YNw.LJ) != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        C877530YNw c877530YNw2 = (C877530YNw) this.LJ.getValue();
        if (c877530YNw2 != null && (view = c877530YNw2.LJ) != null) {
            view.setVisibility(8);
        }
        AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
        if (awemeRawAdLJIILLIIL != null && awemeRawAdLJIILLIIL.getAdStyleType() == 23) {
            str = "type_strong";
        } else {
            AwemeRawAd awemeRawAdLJIILLIIL2 = LJIILLIIL();
            if (awemeRawAdLJIILLIIL2 != null && (searchAdData = awemeRawAdLJIILLIIL2.getSearchAdData()) != null && (componentDisplayControl = searchAdData.getComponentDisplayControl()) != null && Intrinsics.areEqual(componentDisplayControl.isStrongUserStyle(), Boolean.TRUE)) {
                str = "type_new_style";
            } else {
                str = "type_normal";
            }
        }
        C877530YNw c877530YNw3 = (C877530YNw) this.LJ.getValue();
        if (c877530YNw3 != null) {
            c877530YNw3.LIZ(aweme, str);
        }
    }
}
