package com.ss.android.ugc.aweme.listen.guide.component.profile_guide;

import X.C1310804xr;
import X.C20140313kU;
import X.C20192713sw;
import X.C20192813sx;
import X.C20193213t1;
import X.C20193413t3;
import X.InterfaceC20193313t2;
import Y.AConsumerS90S0100000_2;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.listen.guide.component.profile_guide.AddToProfileApi;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS225S0300000_2;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ProfileGuideComponent extends C20192813sx<GuideEntrance> {
    public static final Lazy<Keva> f = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(604));
    public static final Set<String> g = new LinkedHashSet();
    public final List<InterfaceC20193313t2> c;
    public final CompositeDisposable d;
    public AddToProfileApi.Response e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GuideEntrance {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GuideEntrance[] $VALUES;
        public static final GuideEntrance FIRST_BACK;
        public static final GuideEntrance TEN_VV;
        public static final GuideEntrance THIRD_TIME;
        public final int value;

        public static EnumEntries<GuideEntrance> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static GuideEntrance[] values() {
            return (GuideEntrance[]) $VALUES.clone();
        }

        static {
            GuideEntrance guideEntrance = new GuideEntrance("FIRST_BACK", 0, 1);
            FIRST_BACK = guideEntrance;
            GuideEntrance guideEntrance2 = new GuideEntrance("THIRD_TIME", 1, 2);
            THIRD_TIME = guideEntrance2;
            GuideEntrance guideEntrance3 = new GuideEntrance("TEN_VV", 2, 3);
            TEN_VV = guideEntrance3;
            GuideEntrance[] guideEntranceArr = {guideEntrance, guideEntrance2, guideEntrance3};
            $VALUES = guideEntranceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(guideEntranceArr);
        }

        public static GuideEntrance valueOf(String str) {
            return (GuideEntrance) Enum.valueOf(GuideEntrance.class, str);
        }

        public GuideEntrance(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // X.InterfaceC20193113t0
    public final List<InterfaceC20193313t2> LIZ() {
        return this.c;
    }

    @Override // X.C20193613t5
    public final void LIZLLL() {
        this.d.dispose();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileGuideComponent(C20140313kU feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.c = CollectionsKt__CollectionsJVMKt.listOf(C20193413t3.LIZ);
        this.d = new CompositeDisposable();
    }

    public final void LJIIIIZZ(GuideEntrance entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        C20193213t1.LIZ(this);
        if (!((Boolean) ShowProfileGuideAb.LIZ.getValue()).booleanValue() || this.e == null) {
            return;
        }
        if (((Boolean) ShowProfileGuideAb.LIZJ.getValue()).booleanValue()) {
            LJII(entrance);
            return;
        }
        AddToProfileApi.Response response = this.e;
        if (response != null && response.LJJLIIIJLJLI() == 1) {
            return;
        }
        if (System.currentTimeMillis() - C20192713sw.LIZ().getLong("last_show_time", 0L) <= TimeUnit.DAYS.toMillis(7L) || C20192713sw.LIZ().getInt("show_times", 0) >= 5) {
            return;
        }
        LJII(entrance);
    }

    public final void LJII(GuideEntrance guideEntrance) {
        C20192713sw.LIZ().storeLong("last_show_time", System.currentTimeMillis());
        C20192713sw.LIZ().storeInt("show_times", C20192713sw.LIZ().getInt("show_times", 0) + 1);
        FragmentActivity activity = this.a.getActivity();
        if (activity != null) {
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, NoticeBizProxy.INSTANCE.LJI());
            builder.setLeftTitle("将“听视频”添加到“我-常用功能”");
            builder.setLeftTextAttrs(AFLambdaS358S0000000_6.get$arr$(281));
            builder.setRightIconAttrs(new ALambdaS225S0300000_2(builder, this, guideEntrance, 11));
            builder.setRightTextAttrs(new ALambdaS225S0300000_2(this, guideEntrance, builder, 12));
            builder.setUseButtonStyleAtEnd(true);
            builder.build().show();
            C20193213t1.LIZIZ(this);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("previous_page", this.a.getEventType());
            eventMapBuilderNewBuilder.appendParam("show_method", guideEntrance.getValue());
            eventMapBuilderNewBuilder.appendParam("enter_from", "listen_video");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_add_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.listen.guide.component.profile_guide.ProfileGuideComponent", "com.ss.android.ugc.aweme.listen.guide.component.profile_guide.ProfileGuideComponent", "showGuide", "(Lcom/ss/android/ugc/aweme/listen/guide/component/profile_guide/ProfileGuideComponent$GuideEntrance;)V", "0");
        }
    }

    public final void LJI(GuideEntrance guideEntrance, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("previous_page", this.a.getEventType());
        eventMapBuilderNewBuilder.appendParam("show_method", guideEntrance.getValue());
        eventMapBuilderNewBuilder.appendParam("click_position", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", "listen_video");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_add_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.listen.guide.component.profile_guide.ProfileGuideComponent", "com.ss.android.ugc.aweme.listen.guide.component.profile_guide.ProfileGuideComponent", "mobClick", "(Lcom/ss/android/ugc/aweme/listen/guide/component/profile_guide/ProfileGuideComponent$GuideEntrance;Ljava/lang/String;)V", "0");
    }

    @Override // X.C20193613t5
    public final void LJFF(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        AddToProfileApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(AddToProfileApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.d.add(((AddToProfileApi) objCreate).getHasUserOpenConsumeListenEntry().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS924S0100000_40(this, 157), 84), new AConsumerS90S0100000_2((Function1) AFLambdaS383S0000000_25.get$arr$(426), 84)));
        this.a.LIZ().f.observeForever(new C1310804xr(new ALambdaS924S0100000_40(this, 158)));
        this.d.add(AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS924S0100000_40(this, 159), 84)));
    }
}
