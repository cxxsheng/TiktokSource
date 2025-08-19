package com.ss.android.ugc.aweme.profile.tab2.post_tab.detail.personal;

import X.C551160Lcl;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.detail.ultra.IDetailFeedFactory;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;

/* loaded from: classes6.dex */
public final class PersonalHomePageDetailPage implements IDetailFeedFactory {
    public static volatile PersonalHomePageDetailPage LIZJ;
    public final DetailFeedScene LIZ = DetailFeedScene.PERSONAL_HOMEPAGE;
    public final Function2<C551160Lcl, NavigationParams, Unit> LIZIZ = AFLambdaS426S0000000_13.get$arr$(48);

    public static PersonalHomePageDetailPage LIZ() {
        if (LIZJ == null) {
            synchronized (PersonalHomePageDetailPage.class) {
                if (LIZJ == null) {
                    LIZJ = new PersonalHomePageDetailPage();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.detail.ultra.IDetailFeedFactory
    public final Function2<C551160Lcl, NavigationParams, Unit> LJIILLIIL() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.ultra.IDetailFeedFactory
    public final DetailFeedScene getScene() {
        return this.LIZ;
    }
}
