package com.ss.android.ugc.aweme.forward.entrance;

import X.C03CW;
import X.C1084410eDU;
import X.C1084420eDV;
import X.C1084430eDW;
import X.C1086660eH7;
import X.C1088680eKN;
import X.C1088690eKO;
import X.C1093580eSH;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPShareSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS102S0400000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPForward2StoryModule extends LongPressPanelAbsModule {
    public static final /* synthetic */ int i = 0;
    public final Function1<View, Unit> g = new ALambdaS908S0100000_24(this, 499);
    public final LPPShareSpace h = LPPShareSpace.PRIORITY_FORWARD_2_STORY;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPForward2StoryModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i2) {
        return !LJIL().LJFF();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIJZLJL(Context context) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        C1088690eKO c1088690eKOLIZ = C1088680eKN.LIZ(context, LJIL());
        c1088690eKOLIZ.E1(new ALambdaS908S0100000_24(c1088690eKOLIZ, LivePhotoEditExperiments.DEFAULT));
        LPPModuleItemStruct lPPModuleItemStruct = this.e;
        if (lPPModuleItemStruct == null || (string = lPPModuleItemStruct.getItemTitle()) == null) {
            string = BrandService.INSTANCE.getString("转发到{social_brand}");
        }
        c1088690eKOLIZ.I1(string);
        LJJIJL(c1088690eKOLIZ, this.g);
        return c1088690eKOLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        String aid;
        String groupIdForMob;
        Integer numValueOf;
        String str;
        String authorUid;
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1086660eH7.LIZ(params)) {
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C03CW(getAweme(), getEnterFrom()));
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", getEnterFrom());
            Aweme aweme = getAweme();
            String str2 = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            eventMapBuilder.appendParam("from_group_id", aid);
            eventMapBuilder.appendParam("enter_method", "long_press");
            Aweme aweme2 = getAweme();
            if (aweme2 == null || (groupIdForMob = aweme2.getGroupIdForMob()) == null) {
                groupIdForMob = "";
            }
            eventMapBuilder.appendParam("group_id", groupIdForMob);
            Aweme aweme3 = getAweme();
            if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
                str2 = authorUid;
            }
            eventMapBuilder.appendParam("author_id", str2);
            eventMapBuilder.appendParam("share_type", UGCMonitor.TYPE_VIDEO);
            Aweme aweme4 = getAweme();
            String authorUid2 = null;
            if (aweme4 != null) {
                numValueOf = Integer.valueOf(aweme4.getAwemeType());
            } else {
                numValueOf = null;
            }
            eventMapBuilder.appendParam("from_aweme_type", numValueOf);
            boolean zLJFF = LJIL().LJFF();
            String str3 = ProfileManager.VERSION;
            if (!zLJFF) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilder.appendParam("is_enable", str);
            eventMapBuilder.appendParam("pinch_zoom", FeedPinchService.INSTANCE.isFromPinchStableView(LJIJ().LIZIZ(), getEnterFrom(), getAweme()));
            Aweme aweme5 = getAweme();
            if (aweme5 != null) {
                authorUid2 = aweme5.getAuthorUid();
            }
            if (!Intrinsics.areEqual(authorUid2, AccountProxyService.userService().getCurUserId())) {
                str3 = "0";
            }
            eventMapBuilder.appendParam("is_own_video", str3);
            eventMapBuilder.appendParam("share_to_story_type", C1093580eSH.LIZIZ.LJFF().LJIIIIZZ(getAweme()));
            TrackerAttributionWrapper.LJFF("show_share_to_diary", eventMapBuilder.builder(), listListOf, "com.ss.android.ugc.aweme.forward.entrance.LPPForward2StoryModule", "com.ss.android.ugc.aweme.forward.entrance.LPPForward2StoryModule", "mobShowForwardEntrance", "()V");
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        C1084430eDW c1084430eDWLIZ = C1084410eDU.LIZ.LIZ(LJIL().getAweme(), null, Boolean.FALSE);
        longPressPanelCommonItemViewLIZ.X1(new ALambdaS102S0400000_24(this, longPressPanelCommonItemViewLIZ, context, c1084430eDWLIZ, 5));
        longPressPanelCommonItemViewLIZ.e2(BrandService.INSTANCE.getString("转发到{social_brand}"));
        if (C1084420eDV.LIZ() && !c1084430eDWLIZ.LIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressPanelCommonItemViewLIZ, new ACListenerS18S0200000_4(context, c1084430eDWLIZ, 171));
            return longPressPanelCommonItemViewLIZ;
        }
        LJJIJL(longPressPanelCommonItemViewLIZ, this.g);
        return longPressPanelCommonItemViewLIZ;
    }
}
