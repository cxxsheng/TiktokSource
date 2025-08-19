package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1675280taV;
import X.InterfaceC1675930tbY;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.SocialBigCardPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SocialBigCardModule extends AbsACTContentModule {
    public final Function2<Context, String, View> c;
    public SocialBigCardPresenter d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SocialBigCardModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        SocialBigCardPresenter socialBigCardPresenter = new SocialBigCardPresenter();
        this.d = socialBigCardPresenter;
        return socialBigCardPresenter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SocialBigCardModule(Function2<? super Context, ? super String, ? extends View> pagerViewProvider) {
        Intrinsics.checkNotNullParameter(pagerViewProvider, "pagerViewProvider");
        this.c = pagerViewProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule
    public final View LJIIZILJ(Context context) {
        String eventType;
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(context, "context");
        Function2<Context, String, View> function2 = this.c;
        C1675280taV c1675280taV = this.a;
        InterfaceC1675930tbY interfaceC1675930tbY = null;
        if (c1675280taV != null && (videoItemParams = c1675280taV.LIZLLL) != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        View viewInvoke = function2.invoke(context, eventType);
        SocialBigCardPresenter socialBigCardPresenter = this.d;
        if (socialBigCardPresenter != null) {
            if (viewInvoke instanceof InterfaceC1675930tbY) {
                interfaceC1675930tbY = (InterfaceC1675930tbY) viewInvoke;
            }
            socialBigCardPresenter.c = interfaceC1675930tbY;
        }
        return viewInvoke;
    }
}
