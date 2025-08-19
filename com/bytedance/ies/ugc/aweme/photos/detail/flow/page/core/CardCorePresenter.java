package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core;

import X.AbstractC1071370dsS;
import X.C09E0;
import X.C1071640dst;
import X.C1072310dty;
import X.C1072320dtz;
import X.C1075010dyK;
import X.C14KB;
import X.C1972707hK;
import X.C21629419e5;
import X.InterfaceC1068150dnG;
import X.InterfaceC1072220dtp;
import android.app.Activity;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.FlowDataResponse;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.SourcePhotosVH;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.repo.FlowDataRepository;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes18.dex */
public final class CardCorePresenter extends AbstractC1071370dsS {
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 132), null);
    public SourcePhotosVH i;

    @Override // X.AbstractC1077990e38
    public final boolean LJJIIJ() {
        return true;
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        SourcePhotosVH sourcePhotosVH = this.i;
        if (sourcePhotosVH != null) {
            sourcePhotosVH.detach();
            sourcePhotosVH.unbind();
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        Object objCreateFailure;
        SourcePhotosVH sourcePhotosVH;
        FlowDataRepository flowDataRepository = new FlowDataRepository(LJJIJIL(), getContext());
        FlowDataResponse flowDataResponse = new FlowDataResponse(new ArrayList(), 0, null);
        flowDataResponse.setFeedList(CollectionsKt__CollectionsKt.mutableListOf(flowDataRepository.LIZJ));
        flowDataResponse.setHasMore(0);
        LogPbBean logPbBeanLIZJ = C1972707hK.LIZ.LIZJ(flowDataRepository.LIZJ.getRequestId());
        InterfaceC1072220dtp interfaceC1072220dtp = null;
        if (logPbBeanLIZJ == null) {
            try {
                objCreateFailure = (LogPbBean) C09E0.LIZ().fromJson(C14KB.LIZJ(flowDataRepository.LIZJ, Integer.valueOf(flowDataRepository.LIZLLL)), LogPbBean.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.rep3.flo39", "ore", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            logPbBeanLIZJ = (LogPbBean) objCreateFailure;
        }
        flowDataResponse.setLogPb(logPbBeanLIZJ);
        List<InterfaceC1072220dtp> listLIZ = flowDataRepository.LIZ(flowDataResponse);
        if (listLIZ != null) {
            interfaceC1072220dtp = (InterfaceC1072220dtp) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0);
        }
        if (!(interfaceC1072220dtp instanceof C1072310dty)) {
            Object objLJJIJIIJIL = LJJIJIIJIL();
            Intrinsics.checkNotNull(objLJJIJIIJIL, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Activity activity = (Activity) objLJJIJIIJIL;
            if (!activity.isFinishing()) {
                activity.finish();
                return;
            }
            return;
        }
        final View viewLJJII = LJJII(R.id.tbc);
        final C1075010dyK c1075010dyK = new C1075010dyK(LJJIJIL(), getOwner());
        C1072320dtz c1072320dtz = (C1072320dtz) interfaceC1072220dtp;
        if (c1072320dtz.LIZ.isAd()) {
            sourcePhotosVH = new SourcePhotosVH(viewLJJII, c1075010dyK) { // from class: X.0dyJ
                @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.SourcePhotosVH, com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.BasePhotosVH
                public final int getCardType() {
                    return 2;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewLJJII, c1075010dyK);
                    Intrinsics.checkNotNullParameter(viewLJJII, "itemView");
                    Intrinsics.checkNotNullParameter(c1075010dyK, "vhContext");
                }
            };
        } else {
            sourcePhotosVH = new SourcePhotosVH(viewLJJII, c1075010dyK);
        }
        sourcePhotosVH.bind(interfaceC1072220dtp, 0);
        sourcePhotosVH.LIZIZ();
        this.i = sourcePhotosVH;
        C1071640dst c1071640dst = (C1071640dst) this.h.getValue();
        c1071640dst.getClass();
        c1071640dst.a.setValue(c1072320dtz);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDeleteAwemeEvent(DeleteAwemeEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        C1071640dst c1071640dst = (C1071640dst) this.h.getValue();
        Aweme aweme = event.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1071640dst.Yk1(aid);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != 2) {
            return;
        }
        C1071640dst c1071640dst = (C1071640dst) this.h.getValue();
        Object obj = event.LIZIZ;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        c1071640dst.Yk1(str);
    }
}
