package com.ss.android.ugc.aweme.collection;

import X.C0G0A;
import X.C1022800cc7;
import X.C1073040dv9;
import X.C19512111Fk;
import X.C2401111IsM;
import X.C559490LqC;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.ProfileCollectSureExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.JumpTabInfoStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final /* synthetic */ class MusicCardCollectPresenter$initClient$2 extends FunctionReferenceImpl implements Function2<C0G0A, Boolean, Unit> {
    public MusicCardCollectPresenter$initClient$2(Object obj) {
        super(2, obj, MusicCardCollectPresenter.class, "onCollectTrigger", "onCollectTrigger(Lcom/ss/android/ugc/aweme/platform/collect/imp/music/CollectDataMusicCard;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C0G0A c0g0a, Boolean bool) {
        invoke(c0g0a, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C0G0A p0, boolean z) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(p0, "p0");
        MusicCardCollectPresenter musicCardCollectPresenter = (MusicCardCollectPresenter) this.receiver;
        musicCardCollectPresenter.getClass();
        VideoControl videoControl = p0.LIZ.getVideoControl();
        if (videoControl != null && videoControl.timerStatus == 0) {
            DmtToast.makeNeutralToast(musicCardCollectPresenter.getQContext().context(), R.string.__res_0x7f11b731).show();
            return;
        }
        Aweme aweme2 = musicCardCollectPresenter.h;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        C1022800cc7.LIZ(4, aid);
        if (!z) {
            return;
        }
        List<JumpTabInfoStruct> list = musicCardCollectPresenter.h.jumpTabInfoList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() > 0) {
                String aid2 = musicCardCollectPresenter.h.getAid();
                Intrinsics.checkNotNull(aid2);
                EventBusWrapper.post(new C1073040dv9(aid2, TabLandGuideTriggerEventType.Collect));
            }
        }
        if (!FeedTabLandingExperiment.LIZJ && (aweme = musicCardCollectPresenter.h) != null) {
            Lazy lazy = TabLandGuideStrategy.LIZ;
            if (!TabLandGuideStrategy.LJIILJJIL(aweme.getAid())) {
                EventBusWrapper.post(TabLandGuideTriggerEventType.Collect);
            }
        }
        if (TextUtils.equals(musicCardCollectPresenter.g.getEventType(), "homepage_fresh")) {
            C2401111IsM.LIZIZ.LJJIFFI(musicCardCollectPresenter.h, "collection");
        }
        if (ProfileCollectSureExp.LIZLLL && !Intrinsics.areEqual(musicCardCollectPresenter.LJJJIL().LIZJ(), "long_press_button")) {
            C19512111Fk.LIZIZ.showBigCollectAni(musicCardCollectPresenter.getQuery().LJIIJ(R.id.d68).LJJIJL(), p0.LIZ, musicCardCollectPresenter.getQContext().activity());
        }
        if (!ProfileCollectSureExp.LIZJ) {
            return;
        }
        C559490LqC.LIZIZ(80L);
    }
}
