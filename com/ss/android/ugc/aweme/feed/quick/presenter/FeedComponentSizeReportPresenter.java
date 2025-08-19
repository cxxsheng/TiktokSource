package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C1025120cfr;
import X.C514210JzM;
import X.C818150VwQ;
import Y.AObjectS499S0100000_19;
import Y.AObserverS259S0100000_29;
import Y.AObserverS396S0200000_29;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Map;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FeedComponentSizeReportPresenter extends C818150VwQ {
    public static boolean d;
    public static final int e;
    public final Function0<View> a;
    public boolean b;
    public boolean c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LeftComponents {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LeftComponents[] $VALUES;
        public static final LeftComponents AUTHOR;
        public static final LeftComponents BOTTOM_ACTION_BUTTON;
        public static final LeftComponents BOTTOM_BAR;
        public static final LeftComponents DESC;
        public static final LeftComponents LIGHT_FEED_BACK;
        public static final LeftComponents MUSIC;
        public static final LeftComponents RISK;
        public static final LeftComponents TAG;
        public static final LeftComponents TOP_CARD_LABEL;
        public final int id;
        public final String statisticName;

        public static EnumEntries<LeftComponents> getEntries() {
            return $ENTRIES;
        }

        public final int getId() {
            return this.id;
        }

        public final String getStatisticName() {
            return this.statisticName;
        }

        public static LeftComponents[] values() {
            return (LeftComponents[]) $VALUES.clone();
        }

        static {
            LeftComponents leftComponents = new LeftComponents("TAG", 0, R.id._4jo_res_0x7f0ac62f, "label_tag");
            TAG = leftComponents;
            LeftComponents leftComponents2 = new LeftComponents("AUTHOR", 1, R.id.nv7, "author_id");
            AUTHOR = leftComponents2;
            LeftComponents leftComponents3 = new LeftComponents("DESC", 2, R.id.fv__res_0x7f0a2a33, "video_theme");
            DESC = leftComponents3;
            LeftComponents leftComponents4 = new LeftComponents("MUSIC", 3, R.id.rur, "music_bar");
            MUSIC = leftComponents4;
            LeftComponents leftComponents5 = new LeftComponents("RISK", 4, R.id.ijz, "risk_alert");
            RISK = leftComponents5;
            LeftComponents leftComponents6 = new LeftComponents("BOTTOM_ACTION_BUTTON", 5, R.id.b37, "business_interact_button");
            BOTTOM_ACTION_BUTTON = leftComponents6;
            LeftComponents leftComponents7 = new LeftComponents("BOTTOM_BAR", 6, R.id.b_j_res_0x7f0a12b1, "bottom_bars");
            BOTTOM_BAR = leftComponents7;
            LeftComponents leftComponents8 = new LeftComponents("TOP_CARD_LABEL", 7, R.id.p___res_0x7f0a6c65, "business_lynxtop");
            TOP_CARD_LABEL = leftComponents8;
            LeftComponents leftComponents9 = new LeftComponents("LIGHT_FEED_BACK", 8, R.id.p___res_0x7f0a6c63, "business_feedback");
            LIGHT_FEED_BACK = leftComponents9;
            LeftComponents[] leftComponentsArr = {leftComponents, leftComponents2, leftComponents3, leftComponents4, leftComponents5, leftComponents6, leftComponents7, leftComponents8, leftComponents9};
            $VALUES = leftComponentsArr;
            $ENTRIES = EnumEntriesKt.enumEntries(leftComponentsArr);
        }

        public static LeftComponents valueOf(String str) {
            return (LeftComponents) Enum.valueOf(LeftComponents.class, str);
        }

        public LeftComponents(String str, int i, int i2, String str2) {
            this.id = i2;
            this.statisticName = str2;
        }
    }

    public final View T() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.t5__res_0x7f0a8427);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return getQuery().find(R.id.ikv).view();
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    static {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = ApplicationHolder.getApplication().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        e = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public FeedComponentSizeReportPresenter(AObjectS499S0100000_19 getPlayer) {
        Intrinsics.checkNotNullParameter(getPlayer, "getPlayer");
        this.a = getPlayer;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null) {
            return;
        }
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        QLiveData<Pair<Integer, Integer>> qLiveData = feedItemFragmentVM.N5;
        C1025120cfr feedItemFragment2 = videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        qLiveData.observe(feedItemFragment2, new AObserverS259S0100000_29(this, 81));
        feedItemFragmentVM.Q5.observe(videoItemParams.feedItemFragment, new C514210JzM(new ALambdaS913S0100000_29(this, 334)));
        QLiveData<Boolean> qLiveData2 = feedItemFragmentVM.b;
        C1025120cfr feedItemFragment3 = videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment3, "feedItemFragment");
        qLiveData2.observe(feedItemFragment3, new AObserverS259S0100000_29(this, 82));
        QLiveData<String> qLiveData3 = feedItemFragmentVM.k;
        C1025120cfr feedItemFragment4 = videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment4, "feedItemFragment");
        qLiveData3.observe(feedItemFragment4, new AObserverS396S0200000_29(this, videoItemParams, 1));
    }

    public static Map U(View view, int[] iArr) {
        if (view.isShown()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("lu_x", iArr[0]);
            eventMapBuilder.appendParam("lu_y", iArr[1]);
            eventMapBuilder.appendParam("rd_x", iArr[0] + view.getWidth());
            eventMapBuilder.appendParam("rd_y", iArr[1] + view.getHeight());
            Map<String, String> mapBuilder = eventMapBuilder.builder();
            Intrinsics.checkNotNull(mapBuilder);
            return mapBuilder;
        }
        EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
        eventMapBuilder2.appendParam("lu_x", 0);
        eventMapBuilder2.appendParam("lu_y", 0);
        eventMapBuilder2.appendParam("rd_x", 0);
        eventMapBuilder2.appendParam("rd_y", 0);
        Map<String, String> mapBuilder2 = eventMapBuilder2.builder();
        Intrinsics.checkNotNull(mapBuilder2);
        return mapBuilder2;
    }
}
