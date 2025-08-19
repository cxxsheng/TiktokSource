package com.ss.android.ugc.pendant_base.playlet_video;

import X.C787702vg;
import X.InterfaceC1129310fNu;
import X.InterfaceC1659530tB6;
import android.content.ComponentCallbacks2;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletVideoPendantComponentDyliteFactory implements IBaseListFragmentComponentFactory {
    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PlayletVideoPendantComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        PlayletVideoParam playletVideoParamM;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (currentActivity instanceof InterfaceC1129310fNu) {
            String previousPage = null;
            InterfaceC1129310fNu interfaceC1129310fNu = (InterfaceC1129310fNu) currentActivity;
            if (interfaceC1129310fNu != null && (playletVideoParamM = interfaceC1129310fNu.M()) != null) {
                previousPage = playletVideoParamM.getPreviousPage();
            }
            if (Intrinsics.areEqual(previousPage, "gold_page") && Intrinsics.areEqual(feedParam.getFrom(), "from_playlet_video")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
