package com.bytedance.ies.ugc.aweme.horizon.presenter;

import X.AbstractC1660530tCi;
import X.C1027700ck1;
import X.C1655730t4y;
import X.C1655740t4z;
import X.C1657820t8L;
import X.C1659460tAz;
import X.C1659950tBm;
import X.C1660350tCQ;
import X.C1660490tCe;
import X.C1660520tCh;
import X.C1660540tCj;
import X.C1660560tCl;
import X.C1661410tE8;
import X.C1665830tLG;
import X.C1666520tMN;
import X.C506520Jmx;
import X.InterfaceC1659940tBl;
import X.InterfaceC1660550tCk;
import Y.AObserverS263S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.horizon.base.model.BizModelData;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.util.HorizonExecutors;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.horizon.mob.PhotosStatistics;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.aweme.photo.SearchAlbumModelData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.SpecialImageStruct;
import com.ss.ugc.aweme.TagBean;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonPhotosMobPresenter extends BaseCommonHorizonPresenter {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7704m;
    public boolean n;
    public boolean o;
    public int p;
    public C1660520tCh q;
    public boolean r;
    public final ArrayList<HorizonStruct> s;

    /* renamed from: t, reason: collision with root package name */
    public final List<Pair<Integer, Boolean>> f7705t;
    public final List<Pair<Integer, Boolean>> u;
    public final Set<Integer> v;

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void reset() {
        super.reset();
        this.q = new C1660520tCh(0);
        this.r = false;
        ((ArrayList) this.f7705t).clear();
        ((ArrayList) this.u).clear();
        this.v.clear();
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    public final void onBind(CommonHorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        getCommonHorizonItemViewModel().f = new ALambdaS864S0100000_33(this, 65);
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        super.onPageScrollStateChanged(i);
        if (i != 0) {
            if (i == 1) {
                this.f7704m = true;
            }
        } else {
            this.f7704m = false;
            this.n = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonPhotosMobPresenter(CommonHorizonParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.l = true;
        this.q = new C1660520tCh(0);
        this.s = new ArrayList<>();
        this.f7705t = new ArrayList();
        this.u = new ArrayList();
        this.v = new LinkedHashSet();
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onSelected(boolean z) {
        super.onSelected(z);
        if (z) {
            System.currentTimeMillis();
        }
        if (getParams().LJIL.size() > 0) {
            LJJIJIIJI(this.p % getParams().LJIL.size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJIIJI(int i) {
        AbstractC1660530tCi abstractC1660530tCi;
        InterfaceC1660550tCk bizData;
        C1660560tCl c1660560tCl;
        List<TagBean> list;
        SpecialImageStruct specialImageStruct;
        Integer numValueOf;
        if (getCommonHorizonItemViewModel().Zk1() && getParams().LIZIZ().LJJJIL) {
            InterfaceC1659940tBl interfaceC1659940tBlLIZ = getParams().LIZ(C1660560tCl.LIZJ);
            if ((interfaceC1659940tBlLIZ instanceof C1660540tCj) && (abstractC1660530tCi = (AbstractC1660530tCi) interfaceC1659940tBlLIZ) != null && ((Boolean) abstractC1660530tCi.LIZ).booleanValue()) {
                HorizonStruct horizonStruct = (HorizonStruct) CollectionsKt___CollectionsKt.getOrNull(getParams().LJIL, i);
                if (horizonStruct != null) {
                    bizData = horizonStruct.getBizData(C1660560tCl.LIZIZ);
                } else {
                    bizData = null;
                }
                if ((bizData instanceof C1660560tCl) && (c1660560tCl = (C1660560tCl) bizData) != null && (list = c1660560tCl.LIZ) != null) {
                    Aweme aweme = getParams().getAweme();
                    if (aweme != null && (specialImageStruct = aweme.specialImageInfo) != null && specialImageStruct.imageType == 1) {
                        for (TagBean tagBean : list) {
                            TagInteractionStickerStruct tagInteractStruct = tagBean.getTagInteractStruct();
                            if (tagInteractStruct != null) {
                                numValueOf = Integer.valueOf(tagInteractStruct.type);
                            } else {
                                numValueOf = null;
                            }
                            if (Intrinsics.areEqual(C1666520tMN.LIZIZ(numValueOf), "goods")) {
                                C1027700ck1.LIZ(aweme, tagBean);
                            }
                        }
                    }
                    if (!this.s.contains(horizonStruct)) {
                        this.s.add(horizonStruct);
                        Iterator<TagBean> it = list.iterator();
                        while (it.hasNext()) {
                            C1665830tLG.LIZIZ(aweme, it.next());
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void observeVM(Fragment fragment) {
        C1657820t8L<Boolean> c1657820t8L;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        Fragment feedItemFragment = getParams().getFeedItemFragment();
        if (feedItemFragment != null) {
            CommonUtilsKt.LJJIJIIJI(FeedItemFragmentVM.class, feedItemFragment);
        }
        LifecycleOwner lifecycleOwnerLIZIZ = C1659950tBm.LIZIZ(getParams());
        if (lifecycleOwnerLIZIZ != null) {
            getCommonHorizonItemViewModel().e.observe(lifecycleOwnerLIZIZ, new C506520Jmx(new ALambdaS917S0100000_33(this, 45)));
            getCommonHorizonItemViewModel().g.observe(lifecycleOwnerLIZIZ, new AObserverS263S0100000_33(this, 58), false);
            HorizonItemViewModel horizonItemViewModel = getCommonHorizonItemViewModel().h;
            if (horizonItemViewModel == null || (c1657820t8L = horizonItemViewModel.n) == null) {
                c1657820t8L = new C1657820t8L<>();
            }
            c1657820t8L.LIZ(lifecycleOwnerLIZIZ, new C506520Jmx(new ALambdaS917S0100000_33(this, 46)), false, AFLambdaS377S0000000_19.get$arr$(33));
            getCommonHorizonItemViewModel().i.LIZJ(lifecycleOwnerLIZIZ, new C506520Jmx(new ALambdaS917S0100000_33(this, 47)));
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter, com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter
    public final void onClipProgressFull(int i) {
        int size;
        Object next;
        List<ImageUrlStruct> list;
        super.onClipProgressFull(i);
        Iterator it = ((ArrayList) this.u).iterator();
        while (true) {
            size = 0;
            if (it.hasNext()) {
                next = it.next();
                if (((Number) ((Pair) next).getFirst()).intValue() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Pair pair = (Pair) next;
        if (pair != null && ((Boolean) pair.getSecond()).booleanValue()) {
            return;
        }
        C1660520tCh c1660520tCh = this.q;
        int i2 = c1660520tCh.LJI + c1660520tCh.LJFF;
        Aweme aweme = getAweme();
        if (aweme != null && (list = aweme.images) != null) {
            size = list.size();
        }
        if (i2 >= size) {
            return;
        }
        this.q.LJ++;
        if (getCommonHorizonItemViewModel().Yk1()) {
            this.q.LJI++;
        } else {
            this.q.LJFF++;
        }
        ((ArrayList) this.u).add(new Pair(Integer.valueOf(i), Boolean.TRUE));
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(final int i) {
        final Map<String, ? extends Object> map;
        Object next;
        int size;
        int size2;
        List<ImageUrlStruct> list;
        List<ImageUrlStruct> list2;
        int size3;
        List<ImageUrlStruct> list3;
        CommonHorizonModel commonHorizonModel;
        final HashMap<String, String> map2;
        final String str;
        final String str2;
        SearchAlbumModelData searchAlbumModelData;
        super.onPageSelected(i);
        Iterator it = ((ArrayList) this.f7705t).iterator();
        while (true) {
            map = null;
            if (it.hasNext()) {
                next = it.next();
                if (((Number) ((Pair) next).getFirst()).intValue() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Pair pair = (Pair) next;
        if (pair == null || !((Boolean) pair.getSecond()).booleanValue()) {
            if (this.q.LJII == -1 && i == 0 && C1660490tCe.LJFF(getAweme(), 0)) {
                this.q.LJII = 0;
            }
            if (!this.r) {
                Aweme aweme = getAweme();
                if (aweme != null && (list3 = aweme.images) != null) {
                    size3 = list3.size();
                } else {
                    size3 = 0;
                }
                if (i == size3 - 1) {
                    this.r = true;
                }
            }
            int i2 = this.q.LIZIZ;
            Aweme aweme2 = getAweme();
            if (aweme2 != null && (list2 = aweme2.images) != null) {
                size = list2.size();
            } else {
                size = 0;
            }
            if (i2 < size) {
                this.q.LIZIZ++;
            }
            C1660520tCh c1660520tCh = this.q;
            int i3 = c1660520tCh.LIZLLL + c1660520tCh.LIZJ;
            Aweme aweme3 = getAweme();
            if (aweme3 != null && (list = aweme3.images) != null) {
                size2 = list.size();
            } else {
                size2 = 0;
            }
            if (i3 < size2) {
                if (getCommonHorizonItemViewModel().Yk1()) {
                    this.q.LIZLLL++;
                } else {
                    this.q.LIZJ++;
                }
                ((ArrayList) this.f7705t).add(new Pair(Integer.valueOf(i), Boolean.TRUE));
            }
        }
        System.currentTimeMillis();
        if (!getCommonHorizonItemViewModel().Zk1()) {
            return;
        }
        boolean z = this.l;
        this.l = false;
        Fragment fragment = getParams().getFragment();
        if ((fragment == null || fragment.isResumed()) && (!z ? getParams().LIZIZ().LJJJ != HorizonEnterFrom.C2_FEED_PIP || getParams().LIZIZ().LJJJJJL != PlayMobType.NONE : getParams().LIZIZ().LJJJJIZL) && (commonHorizonModel = getCommonHorizonModel()) != null) {
            BizModelData bizModelDataLIZ = commonHorizonModel.LIZ("com.ss.android.ugc.aweme.photo.SearchAlbumModelData");
            if ((bizModelDataLIZ instanceof SearchAlbumModelData) && (searchAlbumModelData = (SearchAlbumModelData) bizModelDataLIZ) != null) {
                map2 = searchAlbumModelData.LIZ;
                map = searchAlbumModelData.LIZIZ;
            } else {
                map2 = null;
            }
            if (this.p > i) {
                str = "slide_right";
            } else {
                str = "slide_left";
            }
            IPlayerContext playerContext = getParams().getPlayerContext();
            if (playerContext != null && playerContext.isInFastSpeedMode()) {
                str2 = "side_long_press";
            } else if (this.o) {
                str2 = "press_slide";
            } else if (this.n) {
                str2 = "tab_click";
            } else if (this.f7704m) {
                str2 = "manual_click";
            } else {
                str2 = "auto";
            }
            this.n = false;
            if (C1660350tCQ.LIZ.optimizeEventLog) {
                HorizonExecutors.LIZ.post(new Runnable() { // from class: X.0IUA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJIJIIJIL(str2, i, str, map2, map);
                    }
                });
            } else {
                LJJIJIIJIL(str2, i, str, map2, map);
            }
        }
        this.p = i;
        if (getParams().LJIL.size() > 0) {
            LJJIJIIJI(this.p % getParams().LJIL.size());
        }
    }

    public final void LJJIJIIJIL(String str, int i, String str2, HashMap<String, String> map, Map<String, ? extends Object> map2) {
        int length;
        String str3;
        String aid;
        String authorUid;
        String desc;
        String authorUid2;
        String aid2;
        C1661410tE8 c1661410tE8 = new C1661410tE8();
        c1661410tE8.LIZ = getActivity();
        String eventType = getParams().getEventType();
        if (eventType != null) {
            c1661410tE8.LIZIZ = eventType;
        }
        c1661410tE8.LJIIJ = getAweme();
        if (str != null) {
            c1661410tE8.LJFF = str;
        }
        Aweme aweme = getAweme();
        if (aweme != null && (aid2 = aweme.getAid()) != null) {
            c1661410tE8.LIZJ = aid2;
        }
        Aweme aweme2 = getAweme();
        if (aweme2 != null && (authorUid2 = aweme2.getAuthorUid()) != null) {
            c1661410tE8.LJII = authorUid2;
        }
        Integer num = getParams().LIZIZ().LJJJJJ;
        if (num != null) {
            c1661410tE8.LJI = num.intValue();
        }
        c1661410tE8.LIZIZ(Integer.valueOf(getParams().LJIL.size()));
        c1661410tE8.LIZJ(Integer.valueOf(i));
        Aweme aweme3 = getAweme();
        if (aweme3 != null && (desc = aweme3.getDesc()) != null) {
            length = desc.length();
        } else {
            length = 0;
        }
        c1661410tE8.LJIIIZ = length;
        if (str2 != null) {
            c1661410tE8.LJIIIIZZ = str2;
        }
        int i2 = C1659460tAz.LIZ[getParams().LIZIZ().LJJJ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    str3 = "";
                } else {
                    str3 = "graphic_minidetail";
                }
            } else {
                str3 = "video_detail";
            }
        } else {
            str3 = "graphic_detail";
        }
        c1661410tE8.LJIILIIL = str3;
        c1661410tE8.LJIILJJIL = map2;
        PhotosStatistics.LIZIZ(c1661410tE8.LIZ(), map);
        C1655730t4y c1655730t4y = new C1655730t4y();
        c1655730t4y.LIZ = 0;
        Aweme aweme4 = getAweme();
        if (aweme4 != null && (authorUid = aweme4.getAuthorUid()) != null) {
            c1655730t4y.LJ = authorUid;
        }
        Aweme aweme5 = getAweme();
        if (aweme5 != null && (aid = aweme5.getAid()) != null) {
            c1655730t4y.LIZLLL = aid;
        }
        String eventType2 = getParams().getEventType();
        if (eventType2 != null) {
            c1655730t4y.LIZIZ = eventType2;
        }
        if (str != null) {
            c1655730t4y.LIZJ = str;
        }
        C1655740t4z params = c1655730t4y.LIZ();
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", params.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", params.LIZJ);
        eventMapBuilderNewBuilder.appendParam("group_id", params.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("author_id", params.LJ);
        eventMapBuilderNewBuilder.appendParam("is_video", params.LIZ);
        int i3 = params.LJFF;
        if (i3 != -1) {
            eventMapBuilderNewBuilder.appendParam("fast_type", i3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_group_slide", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.horizon.mob.PhotosStatistics", "com.bytedance.ies.ugc.aweme.horizon.mob.PhotosStatistics", "logMultiGroupSlide", "(Lcom/ss/android/ugc/aweme/familiar/feed/api/model/MultiGroupSlideParams;)V", "0");
    }
}
