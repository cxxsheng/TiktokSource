package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.incentivechat;

import X.C1845050y0K;
import X.C1846160y27;
import X.C1847130y3g;
import X.C1855070yGU;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import Y.AOSubscribeS198S0300000_36;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatTaskSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IncentiveTaskShareSendSlice implements AfterSendSliceFactory<BaseContent> {
    public static volatile IncentiveTaskShareSendSlice LIZIZ;
    public final C1845050y0K LIZ = new MonitorPipeLine<C579520MhP<BaseContent>, C579520MhP<BaseContent>>() { // from class: X.0y0K
        @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
        public final String LIZIZ() {
            String simpleName = C1845050y0K.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
        public final Observable<C579520MhP<BaseContent>> LIZLLL(C579520MhP<BaseContent> c579520MhP, C1847130y3g shareContext) {
            C579520MhP<BaseContent> input = c579520MhP;
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(shareContext, "shareContext");
            Observable<C579520MhP<BaseContent>> observableCreate = Observable.create(new AOSubscribeS198S0300000_36(this, shareContext, input, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
    };

    public static IncentiveTaskShareSendSlice LJ() {
        if (LIZIZ == null) {
            synchronized (IncentiveTaskShareSendSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IncentiveTaskShareSendSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C579520MhP<BaseContent>, C579520MhP<BaseContent>> LIZLLL() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> content, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (shareContext.LIZJ.getExtras().getBoolean("incentive_chat_snackbar_progress_entry") && Intrinsics.areEqual(shareContext.LIZJ.getItemType(), "aweme")) {
            List<IMContact> list = shareContext.LJ;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (IMContact iMContact : list) {
                    if (Intrinsics.areEqual(C1846160y27.LIZ(iMContact).LIZIZ(), Boolean.TRUE) && IncentiveChatTaskSetting.LIZ() && C1855070yGU.LIZIZ.LJ().LJII(iMContact)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
