package com.bytedance.ies.ugc.aweme.horizon.presenter.slides;

import O.O;
import X.C0BRW;
import X.C1068800doJ;
import X.C1079320e5H;
import X.C14KB;
import X.C1659950tBm;
import X.C1660490tCe;
import X.C1661410tE8;
import X.C1661420tE9;
import X.C1661430tEA;
import X.C1662030tF8;
import X.C506540Jmz;
import Y.AObjectS170S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.horizon.presenter.slides.HorizonSlidesMobPresenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonSlidesMobPresenter extends C1661420tE9 {

    /* renamed from: m, reason: collision with root package name */
    public int f7710m;
    public int n;
    public long o;
    public long p;
    public final List<Long> q;
    public final AObjectS170S0100000_33 r;
    public final C1662030tF8 s;

    public final void LJJIJIIJIL() {
        int size;
        int length;
        String uid;
        Integer numValueOf;
        String str;
        AwemeStatistics statistics;
        User author;
        String desc;
        List<ImageUrlStruct> list;
        String aid;
        if (this.p != -1 && this.o != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.p;
            Iterator it = ((ArrayList) this.q).iterator();
            while (it.hasNext()) {
                jCurrentTimeMillis += ((Number) it.next()).longValue();
            }
            ((ArrayList) this.q).clear();
            C1661410tE8 c1661410tE8 = new C1661410tE8();
            c1661410tE8.LIZ = getActivity();
            c1661410tE8.LIZJ(Integer.valueOf(this.f7710m));
            String eventType = getParams().getEventType();
            if (eventType != null) {
                c1661410tE8.LIZIZ = eventType;
            }
            Aweme aweme = getParams().getAweme();
            Integer numValueOf2 = null;
            if (aweme != null && (aid = aweme.getAid()) != null) {
                c1661410tE8.LIZJ = aid;
            }
            c1661410tE8.LJIIJJI = jCurrentTimeMillis;
            c1661410tE8.LJIIL = System.currentTimeMillis() - this.o;
            Aweme aweme2 = getParams().getAweme();
            if (aweme2 != null && (list = aweme2.images) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            c1661410tE8.LIZIZ(Integer.valueOf(size));
            Aweme aweme3 = getParams().getAweme();
            if (aweme3 != null && (desc = aweme3.getDesc()) != null) {
                length = desc.length();
            } else {
                length = 0;
            }
            c1661410tE8.LJIIIZ = length;
            c1661410tE8.LJIIJ = getParams().getAweme();
            C1661430tEA params = c1661410tE8.LIZ();
            Intrinsics.checkNotNullParameter(params, "params");
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf("enter_graphic_detail");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", params.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("group_id", params.LIZJ);
            Aweme aweme4 = params.LJIIJ;
            if (aweme4 == null || (author = aweme4.getAuthor()) == null || (uid = author.getUid()) == null) {
                uid = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            Aweme aweme5 = params.LJIIJ;
            if (aweme5 != null) {
                numValueOf = Integer.valueOf(aweme5.getAwemeType());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
            eventMapBuilderNewBuilder.appendParam("enter_method", params.LJFF);
            eventMapBuilderNewBuilder.appendParam("duration", params.LJIIL);
            eventMapBuilderNewBuilder.appendParam("clip_cnt", params.LJ + 1);
            eventMapBuilderNewBuilder.appendParam("play_duration", params.LJIIJJI);
            eventMapBuilderNewBuilder.appendParam("log_pb", C14KB.LIZIZ(Integer.valueOf(params.LJI), params.LIZJ));
            eventMapBuilderNewBuilder.appendParam(new HashMap<>(CoCreatorUtils.LIZ(params.LJIIJ)));
            Aweme aweme6 = params.LJIIJ;
            if (aweme6 != null && (statistics = aweme6.getStatistics()) != null && statistics.getCommentCount() == 0) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_zero_comment", str);
            Aweme aweme7 = params.LJIIJ;
            if (aweme7 != null) {
                numValueOf2 = Integer.valueOf(aweme7.mediaType);
            }
            eventMapBuilderNewBuilder.appendParam("media_type", numValueOf2);
            C1068800doJ.LJFF(eventMapBuilderNewBuilder, C1079320e5H.LIZIZ(params.LIZ, params.LIZIZ, params.LIZJ), listListOf);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("clip_play_time", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.slides.utils.PhotosMobUtils", "com.bytedance.ies.ugc.aweme.slides.utils.PhotosMobUtils", "mobClipPlayTime", "(Lcom/ss/android/ugc/aweme/familiar/feed/api/model/SlidesDetailMobParams;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter, com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter
    public final boolean isMeetCondition(CommonHorizonModel commonHorizonModel) {
        Aweme aweme;
        if (commonHorizonModel != null) {
            aweme = commonHorizonModel.getAweme();
        } else {
            aweme = null;
        }
        return C1660490tCe.LJIIJJI(aweme);
    }

    @Override // X.C1661420tE9
    public final void LJJIJIIJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        LifecycleOwner lifecycleOwnerLIZIZ = C1659950tBm.LIZIZ(getParams());
        if (lifecycleOwnerLIZIZ != null) {
            this.s.f.LIZJ(lifecycleOwnerLIZIZ, new C506540Jmz(new ALambdaS917S0100000_33(this, 52)));
            this.s.c.LIZJ(lifecycleOwnerLIZIZ, new C506540Jmz(new ALambdaS917S0100000_33(this, 53)));
            this.s.b.LIZJ(lifecycleOwnerLIZIZ, new C506540Jmz(new ALambdaS917S0100000_33(this, 54)));
            if (getParams().LIZIZ().LJJ) {
                this.s.a.LJ(this.r);
            } else {
                this.s.a.LIZJ(lifecycleOwnerLIZIZ, this.r);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonSlidesMobPresenter(final CommonHorizonParams params) {
        Object objCreateFailure;
        new BaseCommonHorizonPresenter(params) { // from class: X.0tE9
            public boolean l;

            public void LJJIJIIJI(Fragment fragment) {
                throw null;
            }

            @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter, com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter
            public final boolean isDynamicPresenter() {
                return true;
            }

            @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
            public final void onUnbind() {
                if (this.l) {
                    HorizonSlidesMobPresenter horizonSlidesMobPresenter = (HorizonSlidesMobPresenter) this;
                    if (horizonSlidesMobPresenter.getParams().LIZIZ().LJJ) {
                        horizonSlidesMobPresenter.s.a.LJFF(horizonSlidesMobPresenter.r);
                    }
                }
            }

            @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
            public final void reset() {
                if (this.l) {
                    HorizonSlidesMobPresenter horizonSlidesMobPresenter = (HorizonSlidesMobPresenter) this;
                    horizonSlidesMobPresenter.LJJIJIIJIL();
                    horizonSlidesMobPresenter.p = -1L;
                    horizonSlidesMobPresenter.o = -1L;
                    horizonSlidesMobPresenter.n = -1;
                    horizonSlidesMobPresenter.f7710m = 0;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(params);
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
            public final void observeVM(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                if (this.l) {
                    LJJIJIIJI(fragment);
                }
            }

            @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
            public final void onBind(CommonHorizonModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                this.l = isMeetCondition(model);
            }

            @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
            public final void onSelected(boolean z) {
                if (this.l) {
                    HorizonSlidesMobPresenter horizonSlidesMobPresenter = (HorizonSlidesMobPresenter) this;
                    if (z) {
                        horizonSlidesMobPresenter.o = System.currentTimeMillis();
                    }
                }
            }

            @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                if (this.l) {
                    HorizonSlidesMobPresenter horizonSlidesMobPresenter = (HorizonSlidesMobPresenter) this;
                    if (horizonSlidesMobPresenter.getCommonHorizonModel() != null) {
                        horizonSlidesMobPresenter.LJJIJIIJIL();
                        horizonSlidesMobPresenter.o = System.currentTimeMillis();
                        horizonSlidesMobPresenter.n = -1;
                        horizonSlidesMobPresenter.f7710m = i;
                    }
                }
            }
        };
        Intrinsics.checkNotNullParameter(params, "params");
        this.n = -1;
        this.o = -1L;
        this.p = -1L;
        this.q = new ArrayList();
        this.r = new AObjectS170S0100000_33(this, 20);
        try {
            new StringBuilder();
            String name = C1662030tF8.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strC = O.C(name, getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = params.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strC, (Class<Object>) C1662030tF8.class)) == null) {
                LifecycleOwner lifecycleOwner2 = params.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strC, (Class<Object>) C1662030tF8.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hor.pre.sli.hor16", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C1662030tF8 c1662030tF8 = (C1662030tF8) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        this.s = c1662030tF8 == null ? new C1662030tF8() : c1662030tF8;
    }
}
