package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track;

import X.AbstractC1071370dsS;
import X.C03BC;
import X.C0YR2;
import X.C1044620dBJ;
import X.C1068520dnr;
import X.C1068800doJ;
import X.C1071660dsv;
import X.C1072130dtg;
import X.C1072200dtn;
import X.C1511980pL7;
import X.C1663080tGp;
import X.C21588319Ty;
import X.C506810JnQ;
import X.InterfaceC1068150dnG;
import Y.AObjectS128S0300000_24;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.Lifecycle;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.bullet.HunterBulletDelegateKt;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PlayStateEvent;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.PageMobPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.PageExitMethod;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.ViewOffsetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentAsNoteExperiment;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.SpecialImageStruct;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS52S1000000_1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class PageMobPresenter extends AbstractC1071370dsS {

    /* renamed from: m, reason: collision with root package name */
    public boolean f7785m;
    public Boolean n;
    public boolean p;
    public boolean q;
    public boolean r;
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 157), null);
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 155), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1068520dnr.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 158), null);
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1072200dtn.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 159), null);
    public long l = -1;
    public final Lazy o = CommonUtilsKt.LJJIIZ(new ALambdaS855S0100000_24(this, 156));

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        LJJJJ(null);
    }

    public final C1071660dsv LJJJIL() {
        return (C1071660dsv) this.i.getValue();
    }

    public final boolean LJJIZ() {
        Rect rect = new Rect();
        View viewLJJIII = LJJIII(R.id.rou);
        if (viewLJJIII != null) {
            viewLJJIII.getGlobalVisibleRect(rect);
        }
        Rect rect2 = new Rect();
        View viewLJJIII2 = LJJIII(R.id.syk);
        if (viewLJJIII2 != null) {
            viewLJJIII2.getGlobalVisibleRect(rect2);
        }
        if (rect.bottom > rect2.top || viewLJJIII == null || viewLJJIII.canScrollVertically(1)) {
            return true;
        }
        return false;
    }

    public final boolean LJJJ() {
        ViewGroup.LayoutParams layoutParams;
        View viewLJJIII = LJJIII(R.id.a06);
        CoordinatorLayout.Behavior behavior = null;
        if (viewLJJIII != null) {
            layoutParams = viewLJJIII.getLayoutParams();
        } else {
            layoutParams = null;
        }
        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
        if (layoutParams2 != null) {
            behavior = layoutParams2.getBehavior();
        }
        if ((behavior instanceof AppBarLayout.Behavior) && ((ViewOffsetBehavior) behavior).getTopAndBottomOffset() == 0) {
            return false;
        }
        return true;
    }

    public final boolean LJJJI() {
        SpecialImageStruct specialImageStruct;
        PoiBizStruct poiBizStruct;
        PoiAwemeTagRateStruct poiAwemeTagRateStruct;
        String str;
        if (!PoiCommentAsNoteExperiment.ClickType.LIZ() || (specialImageStruct = LJJIJLIJ().specialImageInfo) == null || specialImageStruct.imageType != 4 || (poiBizStruct = LJJIJLIJ().getPoiBizStruct()) == null || (poiAwemeTagRateStruct = poiBizStruct.getPoiAwemeTagRateStruct()) == null || (str = poiAwemeTagRateStruct.rateId) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public final void LJJJJIZL() {
        int i;
        String str;
        if (this.l <= 0) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.l;
        this.l = -1L;
        if (jElapsedRealtime <= 0) {
            return;
        }
        Task.call(new Callable() { // from class: X.0dts
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Map<String, Object> mapLIZ;
                Bundle bundle;
                PageMobPresenter pageMobPresenter = this.a;
                long j = jElapsedRealtime;
                if (!Intrinsics.areEqual(pageMobPresenter.LJJIJL().getEventType(), "homepage_square")) {
                    Bundle mobExtras = pageMobPresenter.LJJIJL().getMobExtras();
                    if (mobExtras != null && (bundle = mobExtras.getBundle("stay_time")) != null) {
                        mapLIZ = HunterBulletDelegateKt.LIZ(bundle);
                    } else {
                        mapLIZ = null;
                    }
                    StayTimeEvent stayTimeEvent = new StayTimeEvent();
                    stayTimeEvent.LJJJJZ = String.valueOf(j);
                    stayTimeEvent.LJ("is_outer", "0", InterfaceC1992507kW.LIZ);
                    stayTimeEvent.LJIJJ(pageMobPresenter.LJJIL(), new String[0]);
                    if (mapLIZ != null) {
                        stayTimeEvent.LIZIZ(mapLIZ);
                    }
                    stayTimeEvent.post();
                }
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
        eventMapBuilderNewBuilder.appendParam("is_ins_feed", ProfileManager.VERSION);
        if (LJJJIL().n >= 2) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("back_to_pic", i);
        eventMapBuilderNewBuilder.appendParam("pinch_duration", ((C1663080tGp) this.h.getValue()).j);
        if (LJJJI()) {
            eventMapBuilderNewBuilder.appendParam("is_poi_detail", ProfileManager.VERSION);
            PoiStruct poiStruct = LJJIJLIJ().getPoiStruct();
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", str);
        }
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, LJJIL(), CollectionsKt__CollectionsKt.emptyList());
        TrackerAttributionWrapper.LJFF("graphic_detail_playtime", eventMapBuilderNewBuilder.builder(), C03BC.LIZIZ(LJJIL()), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.PageMobPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.PageMobPresenter", "mobPlayTime", "(J)V");
        ((C1663080tGp) this.h.getValue()).j = 0L;
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [X.0dtt, androidx.lifecycle.Observer] */
    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        String str;
        String string;
        SlidesDetailParams slidesDetailParamsLJJIJL = LJJIJL();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", slidesDetailParamsLJJIJL.getEnterMethod());
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, LJJIL(), CollectionsKt__CollectionsKt.emptyList());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("graphic_minidetail_enter", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.PageMobPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.PageMobPresenter", "mobEnter", "()V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_method", slidesDetailParamsLJJIJL.getEnterMethod());
        eventMapBuilderNewBuilder2.appendParam("is_ins_feed", ProfileManager.VERSION);
        boolean z = true;
        eventMapBuilderNewBuilder2.appendParam("pic_location", slidesDetailParamsLJJIJL.getPosition() + 1);
        AwemeStatistics statistics = LJJIJLIJ().getStatistics();
        if (statistics == null || statistics.getCommentCount() != 0) {
            z = false;
        }
        eventMapBuilderNewBuilder2.appendParam("is_zero_comment", ObjectExtKt.toInt(z));
        eventMapBuilderNewBuilder2.appendParam(C0YR2.LIZLLL(LJJIJLIJ(), "enter_graphic_detail", slidesDetailParamsLJJIJL.getEventType()));
        Bundle extraBundle = slidesDetailParamsLJJIJL.getExtraBundle();
        if (extraBundle != null && (string = extraBundle.getString("search_id")) != null) {
            eventMapBuilderNewBuilder2.appendParam("search_id", string);
        }
        C21588319Ty.LIZIZ.LJFF(LJJIJLIJ(), getContext(), new PageMobPresenter$mobEnter$1$2(eventMapBuilderNewBuilder2));
        if (LJJJI()) {
            eventMapBuilderNewBuilder2.appendParam("is_poi_detail", ProfileManager.VERSION);
            PoiStruct poiStruct = LJJIJLIJ().getPoiStruct();
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder2.appendParam("poi_id", str);
        }
        C1068800doJ.LJFF(eventMapBuilderNewBuilder2, LJJIL(), CollectionsKt__CollectionsKt.emptyList());
        TrackerAttributionWrapper.LJFF("enter_graphic_detail", eventMapBuilderNewBuilder2.builder(), C03BC.LIZIZ(LJJIL()), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.PageMobPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.PageMobPresenter", "mobEnter", "()V");
        ((C1068520dnr) this.j.getValue()).a.LIZLLL(getOwner(), new C506810JnQ(new ALambdaS908S0100000_24(this, 83)));
        LJJJIL().h.LIZLLL(getOwner(), new C506810JnQ(new ALambdaS908S0100000_24(this, 84)));
        if (((Boolean) this.o.getValue()).booleanValue()) {
            LJJJIL().B.LIZLLL(getOwner(), new C506810JnQ(new ALambdaS908S0100000_24(this, 81)));
            LJJJIL().o.LIZLLL(getOwner(), new C506810JnQ(new ALambdaS908S0100000_24(this, 82)));
        }
        final SlidesDetailParams slidesDetailParamsLJJIJL2 = LJJIJL();
        if (Intrinsics.areEqual(slidesDetailParamsLJJIJL2.getEventType(), "homepage_hangout")) {
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = SystemClock.elapsedRealtime();
            final Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.element = -1L;
            final String awemeId = slidesDetailParamsLJJIJL2.getAwemeId();
            final AObjectS128S0300000_24 aObjectS128S0300000_24 = new AObjectS128S0300000_24(longRef, this, longRef2, 0);
            C1072130dtg<PlayStateEvent> c1072130dtg = ((C1072200dtn) this.k.getValue()).b;
            ALambdaS52S1000000_1 aLambdaS52S1000000_1 = new ALambdaS52S1000000_1(awemeId, 1);
            c1072130dtg.getClass();
            c1072130dtg.LIZJ(aObjectS128S0300000_24, aLambdaS52S1000000_1);
            final ?? r7 = new Observer() { // from class: X.0dtt
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    String str2 = (String) obj;
                    Ref.LongRef longRef3 = longRef2;
                    if (longRef3.element < 0) {
                        this.getClass();
                        longRef3.element = SystemClock.elapsedRealtime();
                    }
                    if (longRef2.element - longRef.element > 0) {
                        C1BKR c1bkr = C1BKR.LIZIZ;
                        C1511980pL7 c1511980pL7 = PageExitMethod.Companion;
                        Intrinsics.checkNotNull(str2);
                        c1511980pL7.getClass();
                        String strLIZ = C1511980pL7.LIZ(str2);
                        c1bkr.LJIILJJIL(new C20293614Lz(68, awemeId, longRef2.element - longRef.element, "homepage_hangout", strLIZ, C564550LyM.LIZIZ(slidesDetailParamsLJJIJL2)));
                    }
                }
            };
            LJJJIL().h.LIZLLL(getOwner(), r7);
            final C1072130dtg<Lifecycle.Event> c1072130dtg2 = ((C1068520dnr) this.j.getValue()).a;
            c1072130dtg2.LJ(new Observer<Lifecycle.Event>() { // from class: X.0dtq
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        c1072130dtg2.removeObserver(this);
                        ((C1072200dtn) this.k.getValue()).b.removeObserver(aObjectS128S0300000_24);
                        if (this.LJJJIL().h.getValue() == null) {
                            r7.onChanged("");
                        }
                    }
                }
            });
        }
    }

    public final void LJJJJI(boolean z) {
        boolean z2;
        if (this.q == z) {
            return;
        }
        this.q = z;
        if (z && this.p) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.r != z2) {
            this.r = z2;
            if (z2) {
                this.l = SystemClock.elapsedRealtime();
            } else {
                LJJJJIZL();
            }
        }
    }

    public final void LJJJJ(String str) {
        String strLIZ;
        boolean z;
        String str2;
        boolean z2;
        String value = str;
        if (this.f7785m) {
            return;
        }
        this.f7785m = true;
        if (value == null && (value = LJJJIL().h.getValue()) == null) {
            strLIZ = "passive";
        } else {
            PageExitMethod.Companion.getClass();
            strLIZ = C1511980pL7.LIZ(value);
        }
        if (this.n == null) {
            if (!LJJJ() && !LJJIZ()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.n = Boolean.valueOf(z2);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL().getEventType());
        eventMapBuilderNewBuilder.appendParam("enter_method", strLIZ);
        eventMapBuilderNewBuilder.appendParam("play_cnt", ((C1072200dtn) this.k.getValue()).i);
        eventMapBuilderNewBuilder.appendParam("group_id", LJJIJL().getAwemeId());
        eventMapBuilderNewBuilder.appendParam("slide_cnt", LJJJIL().w);
        AwemeStatistics statistics = LJJIJLIJ().getStatistics();
        if (statistics != null && statistics.getCommentCount() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_zero_comment", str2);
        if (!Intrinsics.areEqual(this.n, Boolean.FALSE)) {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_no_slide_full_show", str3);
        eventMapBuilderNewBuilder.appendParam("pic_location", LJJIJL().getPosition() + 1);
        eventMapBuilderNewBuilder.appendParam("read_cnt", LJJJIL().x.size());
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, LJJIL(), CollectionsKt__CollectionsKt.emptyList());
        C1044620dBJ.LIZ("search_params", LJJIJL().getSearchParams(), eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("graphic_minidetail_exit", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.PageMobPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.PageMobPresenter", "mobExit", "(Ljava/lang/String;)V", "0");
        LJJJIL().w = 0;
        LJJJIL().x.clear();
    }
}
