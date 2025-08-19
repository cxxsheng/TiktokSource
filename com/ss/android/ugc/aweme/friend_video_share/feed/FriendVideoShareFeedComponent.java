package com.ss.android.ugc.aweme.friend_video_share.feed;

import X.C1126770fJo;
import X.C1126780fJp;
import X.C1126800fJr;
import X.C1126820fJt;
import X.C1132900fTh;
import X.C1132940fTl;
import X.C1135130fXI;
import X.C1140320fff;
import X.C1140330ffg;
import X.C1140340ffh;
import X.C409680Fv9;
import X.C961460b1B;
import X.C995503o6;
import X.InterfaceC1126790fJq;
import X.InterfaceC1659530tB6;
import Y.AObserverS255S0100000_25;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.friend_video_share.vm.FriendVideoShareVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.ui.FontType;
import java.net.URLEncoder;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FriendVideoShareFeedComponent extends AbsFeedComponent {
    public final IDetailFeedContext<FriendVideoShareFeedParams> j;
    public C1140340ffh k;
    public boolean l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FriendVideoShareFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = this.j.getActivity();
        FriendVideoShareVM friendVideoShareVMLIZ = C995503o6.LIZ(activity);
        if (friendVideoShareVMLIZ != null) {
            QLiveData<C1140340ffh> qLiveData = friendVideoShareVMLIZ.a;
            if (qLiveData != null) {
                qLiveData.observe(activity, new AObserverS255S0100000_25(this, 3), true);
            }
            QLiveData<C961460b1B> qLiveData2 = friendVideoShareVMLIZ.b;
            if (qLiveData2 != null) {
                qLiveData2.observe(activity, new AObserverS255S0100000_25(this, 4), true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        if (!this.l) {
            this.l = true;
            C1140340ffh c1140340ffh = this.k;
            if (c1140340ffh != null) {
                LJJZ(c1140340ffh);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("activity_name", "friend_video_share");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_invite_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friend_video_share.app_log.FriendVideoShareAppLog", "com.ss.android.ugc.aweme.friend_video_share.app_log.FriendVideoShareAppLog", "mobFeedEntranceShow", "()V", "0");
        }
    }

    public final void LJJZ(C1140340ffh c1140340ffh) {
        C1140320fff c1140320fffLJFF;
        String strLIZIZ;
        String str;
        String strLJ;
        String strLIZJ;
        C1140330ffg c1140330ffg = c1140340ffh.LIZ;
        Aweme aweme = null;
        if (c1140340ffh.LIZIZ && c1140330ffg != null && Intrinsics.areEqual(c1140330ffg.LIZIZ(), Boolean.TRUE)) {
            try {
                FragmentActivity activity = this.j.getActivity();
                if (c1140330ffg != null && (strLIZJ = c1140330ffg.LIZJ()) != null && strLIZJ.length() != 0 && C995503o6.LIZ(activity) != null) {
                    FriendVideoShareVM.Zk1(activity, strLIZJ);
                    return;
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.friend_video_share.f.FriendVideoShareFeedComponent", "openGuideBanner", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("FriendVideoShareFeedComponent", "openGuideBanner err=" + th);
                return;
            }
        }
        if (c1140340ffh.LIZLLL && Intrinsics.areEqual(((FriendVideoShareFeedParams) this.j.LJJIL()).getAutoOpenSharePanel(), Boolean.TRUE)) {
            try {
                FragmentActivity activity2 = this.j.getActivity();
                if (c1140330ffg != null && (strLJ = c1140330ffg.LJ()) != null && strLJ.length() != 0) {
                    IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                    if (currentViewHolderP != null) {
                        aweme = currentViewHolderP.getAweme();
                    }
                    String str2 = strLJ + "&aweme_info=" + URLEncoder.encode(C409680Fv9.LIZ(aweme).LIZ(), "UTF-8");
                    if (C995503o6.LIZ(activity2) != null) {
                        FriendVideoShareVM.Zk1(activity2, str2);
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.friend_video_share.f.FriendVideoShareFeedComponent", "autoOpenSharePanel", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("FriendVideoShareFeedComponent", "autoOpenSharePanel err=" + th2);
                return;
            }
        }
        if (c1140340ffh.LIZJ && c1140330ffg != null && (c1140320fffLJFF = c1140330ffg.LJFF()) != null && (strLIZIZ = c1140320fffLJFF.LIZIZ()) != null && strLIZIZ.length() != 0 && c1140320fffLJFF.LIZJ() != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("activity_name", "friend_video_share");
            eventMapBuilderNewBuilder.appendParam("pop_name", "reward_pop");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friend_video_share.app_log.FriendVideoShareAppLog", "com.ss.android.ugc.aweme.friend_video_share.app_log.FriendVideoShareAppLog", "mobToastShow", "()V", "0");
            Integer numLIZLLL = c1140320fffLJFF.LIZLLL();
            if (numLIZLLL != null) {
                if (numLIZLLL.intValue() == 1) {
                    str = "现金";
                } else {
                    numLIZLLL.intValue();
                    str = "金币";
                }
            } else {
                str = "金币";
            }
            C1135130fXI c1135130fXI = new C1135130fXI("#393B44", Float.valueOf(1.0f), Float.valueOf(12.0f), 28);
            C1126820fJt c1126820fJt = new C1126820fJt(c1140320fffLJFF.LIZIZ(), null, null, 52, 52, 30);
            StringBuilder sb = StringBuilderCache.get();
            sb.append('+');
            sb.append(c1140320fffLJFF.LIZJ());
            C1126780fJp c1126780fJp = new C1126780fJp(c1135130fXI, c1126820fJt, new C1132900fTh(CollectionsKt__CollectionsKt.listOf((Object[]) new C1132940fTl[]{new C1132940fTl(StringBuilderCache.release(sb), "#FFFFFFFF", true, FontType.DOUYIN_NUMBER_EXTRA_BOLD.getFontName(), 20.0f, null), new C1132940fTl(str, "#FFFFFFFF", false, null, 16.0f, null)}), null, null, null, null, false, null, null, 254), new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(c1140320fffLJFF.LIZ(), "#FFFFFFFF", false, null, 14.0f, null)), null, null, null, null, false, null, null, 254), 3, 7, 1921);
            InterfaceC1126790fJq.LIZ.getClass();
            InterfaceC1126790fJq interfaceC1126790fJqLIZ = C1126800fJr.LIZ();
            if (interfaceC1126790fJqLIZ != null) {
                ((C1126770fJo) interfaceC1126790fJqLIZ).LIZJ(this.j.getActivity(), c1126780fJp);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendVideoShareFeedComponent(InterfaceC1659530tB6 feedContext, IDetailFeedContext<FriendVideoShareFeedParams> detailFeedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.j = detailFeedContext;
    }
}
