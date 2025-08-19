package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.widget;

import X.C1071580dsn;
import X.C1071610dsq;
import X.C1072320dtz;
import X.C11IZ;
import X.C21629519e6;
import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.category.component.common.MCastResIdUIModule;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosDetailWidgetStyleAB;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;

/* loaded from: classes18.dex */
public final class WidgetBarUIModule extends MCastResIdUIModule<C1071610dsq> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "WidgetBarUIModule";
    }

    public WidgetBarUIModule() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new WidgetBarPresenter();
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        if (PhotosDetailWidgetStyleAB.LIZJ) {
            return R.layout.__res_0x7f0d27df;
        }
        return R.layout.__res_0x7f0d27de;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.category.component.common.MCastResIdUIModule
    public final int LJIJ(QModel qModel) {
        boolean otherSceneEnable;
        C1071580dsn c1071580dsn = (C1071580dsn) qModel;
        if (c1071580dsn == null) {
            return 0;
        }
        Aweme aweme = ((C1072320dtz) c1071580dsn.d).LIZ;
        if (!aweme.isAd() && !C21629519e6.LJJJJ(aweme)) {
            String eventType = c1071580dsn.b.LIZ.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            if (!TextUtils.equals(eventType, "recommend_page") && !TextUtils.equals(eventType, "homepage_square")) {
                PhotosDetailWidgetStyleAB.BarStyleConfig barStyleConfig = PhotosDetailWidgetStyleAB.LIZ;
                if (TextUtils.equals("homepage_hangout", eventType)) {
                    otherSceneEnable = PhotosDetailWidgetStyleAB.LIZ.getHangoutEnable();
                } else {
                    otherSceneEnable = PhotosDetailWidgetStyleAB.LIZ.getOtherSceneEnable();
                }
                if (!otherSceneEnable) {
                    C11IZ c11iz = C11IZ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkScene fail enterFrom=");
                    sb.append(eventType);
                    c11iz.LIZLLL(StringBuilderCache.release(sb));
                } else if (!TextUtils.equals("homepage_hangout", eventType) && aweme.imageItemQualityLevel <= 0 && !AwemeUtilKt.isFromNotes(((C1072320dtz) c1071580dsn.d).LIZ)) {
                    C11IZ.LIZIZ.LIZLLL("checkScene fail QualityLevel");
                } else if (!OncePerDayBeat.LJ.LIZIZ()) {
                    C11IZ.LIZIZ.LIZLLL("checkFrequencyCanShow: reach maxCount in a day");
                } else {
                    if (PhotosDetailWidgetExitPeriod.LJ.LIZIZ()) {
                        return 0;
                    }
                    C11IZ.LIZIZ.LIZLLL("checkFrequencyCanShow: in exit period");
                }
            } else {
                C11IZ.LIZIZ.LIZLLL("checkScene fail, from recommend page or homepage square");
            }
        }
        return 8;
    }
}
