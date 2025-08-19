package com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter;

import X.AbstractC1661480tEF;
import X.C0G0D;
import X.C1027700ck1;
import X.C1068800doJ;
import X.C1079320e5H;
import X.C14KB;
import X.C1655730t4y;
import X.C1655740t4z;
import X.C1660490tCe;
import X.C1660520tCh;
import X.C1661240tDr;
import X.C1661410tE8;
import X.C1661430tEA;
import X.C1661510tEI;
import X.C1665830tLG;
import X.C1666520tMN;
import X.C513770Jye;
import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosModel;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.PhotoModel;
import com.ss.ugc.aweme.SpecialImageStruct;
import com.ss.ugc.aweme.TagBean;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesMobPresenter extends AbstractC1661480tEF {
    public int j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9436m;
    public boolean n;
    public boolean o;
    public int p;
    public long q;
    public long r;
    public final List<Long> s;

    /* renamed from: t, reason: collision with root package name */
    public C1660520tCh f9437t;
    public boolean u;
    public final AObjectS170S0100000_33 v;
    public final ArrayList<PhotoModel> w;
    public final List<Pair<Integer, Boolean>> x;
    public final List<Pair<Integer, Boolean>> y;
    public final Set<Integer> z;

    @Override // X.AbstractC1661480tEF
    public final void LIZJ() {
    }

    public final String LJ() {
        if (this.f.bl1()) {
            return "side_long_press";
        }
        if (this.o) {
            return "press_slide";
        }
        if (this.n) {
            return "tab_click";
        }
        if (this.f9436m) {
            return "manual_click";
        }
        return "auto";
    }

    @Override // X.AbstractC1661480tEF, X.InterfaceC1661560tEN
    public final void reset() {
        LJI();
        this.f9437t = new C1660520tCh(0);
        this.r = -1L;
        this.q = -1L;
        this.k = -1;
        this.j = 0;
        this.u = false;
        ((ArrayList) this.x).clear();
        ((ArrayList) this.y).clear();
        this.z.clear();
        this.w.clear();
    }

    public final void LJI() {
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
        if (this.r != -1 && this.q != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.r;
            Iterator it = ((ArrayList) this.s).iterator();
            while (it.hasNext()) {
                jCurrentTimeMillis += ((Number) it.next()).longValue();
            }
            ((ArrayList) this.s).clear();
            C1661410tE8 c1661410tE8 = new C1661410tE8();
            c1661410tE8.LIZ = this.i;
            c1661410tE8.LIZJ(Integer.valueOf(this.j));
            String str2 = this.a.LIZ;
            if (str2 != null) {
                c1661410tE8.LIZIZ = str2;
            }
            Aweme aweme = this.h;
            Integer numValueOf2 = null;
            if (aweme != null && (aid = aweme.getAid()) != null) {
                c1661410tE8.LIZJ = aid;
            }
            c1661410tE8.LJIIJJI = jCurrentTimeMillis;
            c1661410tE8.LJIIL = System.currentTimeMillis() - this.q;
            Aweme aweme2 = this.h;
            if (aweme2 != null && (list = aweme2.images) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            c1661410tE8.LIZIZ(Integer.valueOf(size));
            Aweme aweme3 = this.h;
            if (aweme3 != null && (desc = aweme3.getDesc()) != null) {
                length = desc.length();
            } else {
                length = 0;
            }
            c1661410tE8.LJIIIZ = length;
            c1661410tE8.LJIIJ = this.h;
            C1661430tEA c1661430tEALIZ = c1661410tE8.LIZ();
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf("enter_graphic_detail");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", c1661430tEALIZ.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("group_id", c1661430tEALIZ.LIZJ);
            Aweme aweme4 = c1661430tEALIZ.LJIIJ;
            if (aweme4 == null || (author = aweme4.getAuthor()) == null || (uid = author.getUid()) == null) {
                uid = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            Aweme aweme5 = c1661430tEALIZ.LJIIJ;
            if (aweme5 != null) {
                numValueOf = Integer.valueOf(aweme5.getAwemeType());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
            eventMapBuilderNewBuilder.appendParam("enter_method", c1661430tEALIZ.LJFF);
            eventMapBuilderNewBuilder.appendParam("duration", c1661430tEALIZ.LJIIL);
            eventMapBuilderNewBuilder.appendParam("clip_cnt", c1661430tEALIZ.LJ + 1);
            eventMapBuilderNewBuilder.appendParam("play_duration", c1661430tEALIZ.LJIIJJI);
            eventMapBuilderNewBuilder.appendParam("log_pb", C14KB.LIZIZ(Integer.valueOf(c1661430tEALIZ.LJI), c1661430tEALIZ.LIZJ));
            eventMapBuilderNewBuilder.appendParam(new HashMap<>(CoCreatorUtils.LIZ(c1661430tEALIZ.LJIIJ)));
            Aweme aweme6 = c1661430tEALIZ.LJIIJ;
            if (aweme6 != null && (statistics = aweme6.getStatistics()) != null && statistics.getCommentCount() == 0) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_zero_comment", str);
            Aweme aweme7 = c1661430tEALIZ.LJIIJ;
            if (aweme7 != null) {
                numValueOf2 = Integer.valueOf(aweme7.mediaType);
            }
            eventMapBuilderNewBuilder.appendParam("media_type", numValueOf2);
            C1068800doJ.LJFF(eventMapBuilderNewBuilder, C1079320e5H.LIZIZ(c1661430tEALIZ.LIZ, c1661430tEALIZ.LIZIZ, c1661430tEALIZ.LIZJ), listListOf);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("clip_play_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.SlidesMobPresenter", "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.SlidesMobPresenter", "mobClipPlayTime", "(Lcom/ss/android/ugc/aweme/familiar/feed/api/model/SlidesDetailMobParams;)V", "0");
        }
    }

    @Override // X.AbstractC1661480tEF, X.InterfaceC1661560tEN
    public final void onPageScrollStateChanged(int i) {
        if (i != 0) {
            if (i == 1) {
                this.f9436m = true;
            }
        } else {
            this.f9436m = false;
            this.n = false;
        }
    }

    @Override // X.AbstractC1661480tEF
    public final void LIZIZ(SlidesPhotosModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C1661510tEI c1661510tEI = this.f;
        if (c1661510tEI != null) {
            c1661510tEI.I = new ALambdaS864S0100000_33(this, 253);
        }
        if (this.f != null) {
            AFLambdaS331S0000000_33.get$arr$(138);
        }
    }

    @Override // X.AbstractC1661480tEF, X.InterfaceC1661560tEN
    public final void onSelected(boolean z) {
        if (z) {
            this.q = System.currentTimeMillis();
        }
        ArrayList<PhotoModel> arrayList = this.a.LJIIIZ;
        int size = 0;
        if (arrayList != null && arrayList.size() > 0) {
            int i = this.p;
            ArrayList<PhotoModel> arrayList2 = this.a.LJIIIZ;
            if (arrayList2 != null) {
                size = arrayList2.size();
            }
            LJFF(i % size);
        }
    }

    @Override // X.AbstractC1661480tEF, X.InterfaceC1661560tEN
    public final void onClipProgressFull(int i) {
        int size;
        Object next;
        List<ImageUrlStruct> list;
        Iterator it = ((ArrayList) this.y).iterator();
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
        C1660520tCh c1660520tCh = this.f9437t;
        int i2 = c1660520tCh.LJI + c1660520tCh.LJFF;
        Aweme aweme = this.h;
        if (aweme != null && (list = aweme.images) != null) {
            size = list.size();
        }
        if (i2 >= size) {
            return;
        }
        this.f9437t.LJ++;
        if (this.f.al1()) {
            this.f9437t.LJI++;
        } else {
            this.f9437t.LJFF++;
        }
        ((ArrayList) this.y).add(new Pair(Integer.valueOf(i), Boolean.TRUE));
    }

    @Override // X.AbstractC1661480tEF
    public final void LIZ(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a.getClass();
        C1661510tEI c1661510tEI = this.f;
        if (c1661510tEI != null && (qArchLiveData = c1661510tEI.f3589t) != null) {
            qArchLiveData.observe(fragment, new C513770Jye(new ALambdaS917S0100000_33(this, 203)));
        }
        this.f.f3587J.observe(fragment, new AObserverS263S0100000_33(this, 88), false);
        this.f.u.observe(fragment, new C513770Jye(new ALambdaS917S0100000_33(this, 204)));
        this.f.B.observe(fragment, new C513770Jye(new ALambdaS917S0100000_33(this, 205)));
        this.f.y.observe(fragment, new C513770Jye(new ALambdaS917S0100000_33(this, 206)));
        this.f.x.observe(fragment, new C513770Jye(new ALambdaS917S0100000_33(this, 207)));
        this.f.w.observe(fragment, this.v, false);
    }

    public final void LJFF(int i) {
        PhotoModel photoModel;
        SpecialImageStruct specialImageStruct;
        Integer numValueOf;
        if (this.f.cl1() && this.a.LIZJ.getShowStickerTag() && (photoModel = (PhotoModel) CollectionsKt___CollectionsKt.getOrNull(this.a.LJIIIZ, i)) != null) {
            Aweme aweme = this.a.LIZLLL;
            if (aweme != null && (specialImageStruct = aweme.specialImageInfo) != null && specialImageStruct.imageType == 1) {
                for (TagBean tagBean : photoModel.getTagList()) {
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
            if (!this.w.contains(photoModel)) {
                this.w.add(photoModel);
                Iterator<TagBean> it = photoModel.getTagList().iterator();
                while (it.hasNext()) {
                    C1665830tLG.LIZIZ(aweme, it.next());
                }
            }
        }
    }

    @Override // X.InterfaceC1661560tEN
    public final void onPageSelected(int i) {
        Integer numValueOf;
        Object next;
        boolean z;
        SlidesPhotosModel slidesPhotosModel;
        String str;
        String str2;
        String aid;
        String authorUid;
        String desc;
        String authorUid2;
        String aid2;
        int size;
        int size2;
        List<ImageUrlStruct> list;
        List<ImageUrlStruct> list2;
        int size3;
        List<ImageUrlStruct> list3;
        Iterator it = ((ArrayList) this.x).iterator();
        while (true) {
            numValueOf = null;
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
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (this.f9437t.LJII == -1 && i == 0 && C1660490tCe.LJFF(this.h, 0)) {
                this.f9437t.LJII = 0;
            }
            if (!this.u) {
                Aweme aweme = this.h;
                if (aweme != null && (list3 = aweme.images) != null) {
                    size3 = list3.size();
                } else {
                    size3 = 0;
                }
                if (i == size3 - 1) {
                    this.u = true;
                }
            }
            int i2 = this.f9437t.LIZIZ;
            Aweme aweme2 = this.h;
            if (aweme2 != null && (list2 = aweme2.images) != null) {
                size = list2.size();
            } else {
                size = 0;
            }
            if (i2 < size) {
                this.f9437t.LIZIZ++;
            }
            C1660520tCh c1660520tCh = this.f9437t;
            int i3 = c1660520tCh.LIZLLL + c1660520tCh.LIZJ;
            Aweme aweme3 = this.h;
            if (aweme3 != null && (list = aweme3.images) != null) {
                size2 = list.size();
            } else {
                size2 = 0;
            }
            if (i3 < size2) {
                if (this.f.al1()) {
                    this.f9437t.LIZLLL++;
                } else {
                    this.f9437t.LIZJ++;
                }
                ((ArrayList) this.x).add(new Pair(Integer.valueOf(i), Boolean.TRUE));
            }
        }
        LJI();
        this.q = System.currentTimeMillis();
        this.k = -1;
        this.j = i;
        if (!this.f.cl1()) {
            return;
        }
        boolean z2 = this.l;
        this.l = false;
        Fragment fragment = this.a.LIZIZ;
        if ((fragment == null || fragment.isResumed()) && ((!z2 || this.a.LIZJ.getEnterForceMobSlide()) && (slidesPhotosModel = this.e) != null)) {
            if (this.p > i) {
                str = "slide_right";
            } else {
                str = "slide_left";
            }
            PhotosService photosService = PhotosService.LIZIZ;
            C1661410tE8 c1661410tE8 = new C1661410tE8();
            c1661410tE8.LIZ = this.i;
            String str3 = this.g;
            if (str3 != null) {
                c1661410tE8.LIZIZ = str3;
            }
            c1661410tE8.LJIIJ = this.h;
            c1661410tE8.LJFF = LJ();
            Aweme aweme4 = this.h;
            if (aweme4 != null && (aid2 = aweme4.getAid()) != null) {
                c1661410tE8.LIZJ = aid2;
            }
            Aweme aweme5 = this.h;
            if (aweme5 != null && (authorUid2 = aweme5.getAuthorUid()) != null) {
                c1661410tE8.LJII = authorUid2;
            }
            Integer pageType = this.a.LIZJ.getPageType();
            if (pageType != null) {
                c1661410tE8.LJI = pageType.intValue();
            }
            c1661410tE8.LIZIZ(Integer.valueOf(this.b.getImageCount()));
            c1661410tE8.LIZJ(Integer.valueOf(i));
            Aweme aweme6 = this.h;
            if (aweme6 != null && (desc = aweme6.getDesc()) != null) {
                numValueOf = Integer.valueOf(desc.length());
            }
            c1661410tE8.LJIIIZ = C0G0D.LJI(numValueOf);
            c1661410tE8.LJIIIIZZ = str;
            int enterFrom = this.a.LIZJ.getEnterFrom();
            if (enterFrom != 0) {
                if (enterFrom != 1) {
                    if (enterFrom != 6) {
                        str2 = "";
                    } else {
                        str2 = "graphic_minidetail";
                    }
                } else {
                    str2 = "graphic_detail";
                }
            } else {
                str2 = "video_detail";
            }
            c1661410tE8.LJIILIIL = str2;
            c1661410tE8.LJIILJJIL = this.a.LIZJ.getBtmMobMap();
            photosService.LJJIII(c1661410tE8.LIZ(), slidesPhotosModel.getSearchParams());
            C1655730t4y c1655730t4y = new C1655730t4y();
            c1655730t4y.LIZ = 0;
            Aweme aweme7 = this.h;
            if (aweme7 != null && (authorUid = aweme7.getAuthorUid()) != null) {
                c1655730t4y.LJ = authorUid;
            }
            Aweme aweme8 = this.h;
            if (aweme8 != null && (aid = aweme8.getAid()) != null) {
                c1655730t4y.LIZLLL = aid;
            }
            String str4 = this.g;
            if (str4 != null) {
                c1655730t4y.LIZIZ = str4;
            }
            c1655730t4y.LIZJ = LJ();
            C1655740t4z c1655740t4zLIZ = c1655730t4y.LIZ();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", c1655740t4zLIZ.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("enter_method", c1655740t4zLIZ.LIZJ);
            eventMapBuilderNewBuilder.appendParam("group_id", c1655740t4zLIZ.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("author_id", c1655740t4zLIZ.LJ);
            eventMapBuilderNewBuilder.appendParam("is_video", c1655740t4zLIZ.LIZ);
            int i4 = c1655740t4zLIZ.LJFF;
            if (i4 != -1) {
                eventMapBuilderNewBuilder.appendParam("fast_type", i4);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_group_slide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.SlidesMobPresenter", "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.SlidesMobPresenter", "logMultiGroupSlide", "(Lcom/ss/android/ugc/aweme/familiar/feed/api/model/MultiGroupSlideParams;)V", "0");
            this.n = false;
        }
        this.p = i;
        if (this.b.getImageCount() > 0) {
            LJFF(this.p % this.b.getImageCount());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidesMobPresenter(C1661240tDr params, ISlidesContext slidesContext) {
        super(params, slidesContext);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(slidesContext, "slidesContext");
        this.k = -1;
        this.l = true;
        this.q = -1L;
        this.r = -1L;
        this.s = new ArrayList();
        this.f9437t = new C1660520tCh(0);
        this.v = new AObjectS170S0100000_33(this, 144);
        this.w = new ArrayList<>();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.z = new LinkedHashSet();
    }
}
