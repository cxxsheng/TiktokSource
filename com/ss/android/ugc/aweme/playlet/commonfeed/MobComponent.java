package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C03FJ;
import X.C1351760lAh;
import X.C1690660tzJ;
import X.C1691750u14;
import X.C1695730u7U;
import X.C1697090u9g;
import X.C1697100u9h;
import X.C1697140u9l;
import X.C1697250u9w;
import X.C1697370uA8;
import X.C1697690uAe;
import X.C1698720uCJ;
import X.C1700320uEt;
import X.C1BN0;
import X.C649602Yp;
import X.C787870Uog;
import X.C857520Xdj;
import X.InterfaceC1234520i7b;
import X.InterfaceC1659530tB6;
import X.InterfaceC1697150u9m;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.exp.PlayletInsertAdPageEventSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdPlayletExtraInfo;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.player.PlayerHelper;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.aweme.playlet.mob.SeriesMobParams;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.setting.PlayletPlayMethodSetting;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes28.dex */
public final class MobComponent extends AbsFeedComponent {
    public final Lazy A;
    public final C1700320uEt j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f11619m;
    public final String n;
    public Aweme o;
    public boolean p;
    public String q;
    public Pair<String, Long> r;
    public Pair<String, Integer> s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<String, Boolean> f11620t;
    public boolean u;
    public final Lazy v;
    public final Lazy w;
    public String x;
    public final Set<String> y;
    public final Map<String, Set<String>> z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MobComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        MobTrackerChain.Companion.LJIIIZ(getEventType());
    }

    public final void LJL() {
        String strKey;
        InterfaceC1697150u9m interfaceC1697150u9mLIZLLL = C1697140u9l.LIZLLL();
        if (interfaceC1697150u9mLIZLLL == null || !Intrinsics.areEqual(interfaceC1697150u9mLIZLLL.key(), getEventType())) {
            String str = this.n;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fixMobContext ");
            if (interfaceC1697150u9mLIZLLL != null) {
                strKey = interfaceC1697150u9mLIZLLL.key();
            } else {
                strKey = null;
            }
            sb.append(strKey);
            LJLLI(str, StringBuilderCache.release(sb));
            LJLJI();
        }
    }

    public final void LJLLJ() {
        String seriesId;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return;
        }
        String str = "";
        if (currentAweme.isSeriesContinueAdAweme()) {
            FeedAdPlayletExtraInfo feedAdPlayletExtraInfo = currentAweme.getFeedAdPlayletExtraInfo();
            if (feedAdPlayletExtraInfo == null || (seriesId = feedAdPlayletExtraInfo.getSeriesId()) == null) {
                seriesId = "";
            }
            if (!this.z.containsKey(seriesId)) {
                Map<String, Set<String>> map = this.z;
                String[] strArr = new String[1];
                String aid = currentAweme.getAid();
                if (aid != null) {
                    str = aid;
                }
                strArr[0] = str;
                map.put(seriesId, SetsKt__SetsKt.mutableSetOf(strArr));
                C1691750u14 c1691750u14 = (C1691750u14) this.v.getValue();
                if (c1691750u14 != null) {
                    c1691750u14.Yk1(getEventType(), seriesId);
                    return;
                }
                return;
            }
            Set set = (Set) ((LinkedHashMap) this.z).get(seriesId);
            if (set == null || CollectionsKt___CollectionsKt.contains(set, currentAweme.getAid())) {
                return;
            }
            Set set2 = (Set) ((LinkedHashMap) this.z).get(seriesId);
            if (set2 != null) {
                String aid2 = currentAweme.getAid();
                if (aid2 != null) {
                    str = aid2;
                }
                set2.add(str);
            }
            C1691750u14 c1691750u142 = (C1691750u14) this.v.getValue();
            if (c1691750u142 == null) {
                return;
            }
            c1691750u142.Yk1(getEventType(), seriesId);
            return;
        }
        if (Intrinsics.areEqual(getEventType(), "playlet")) {
            if (!Intrinsics.areEqual(currentAweme.getSeriesId(), "")) {
                String seriesId2 = currentAweme.getSeriesId();
                Intrinsics.checkNotNullExpressionValue(seriesId2, "getSeriesId(...)");
                this.x = seriesId2;
            } else {
                if (!currentAweme.isAd() || CollectionsKt___CollectionsKt.contains(this.y, currentAweme.getAid())) {
                    return;
                }
                C1691750u14 c1691750u143 = (C1691750u14) this.v.getValue();
                if (c1691750u143 != null) {
                    c1691750u143.Yk1(getEventType(), this.x);
                }
                Set<String> set3 = this.y;
                String aid3 = currentAweme.getAid();
                if (aid3 != null) {
                    str = aid3;
                }
                set3.add(str);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        boolean z;
        Aweme currentAweme;
        int i;
        Aweme aweme;
        Map<String, String> mapLJII;
        LJL();
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null && currentAweme2.isSeriesContinueAdAweme()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 != null && currentAweme3.isSeriesContinueAdAweme()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Map<String, String> mapLJII2 = C1697090u9g.LJII(getEventType(), "ce_adpage_show", MapsKt__MapsKt.emptyMap(), C1697690uAe.LIZIZ(currentAweme3), null, Boolean.FALSE);
                if (mapLJII2 != null) {
                    LJZ(linkedHashMap, false, mapLJII2);
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        currentAweme3.appendMobParam((String) entry.getKey(), (String) entry.getValue());
                    }
                    InterfaceC1697150u9m interfaceC1697150u9mLIZLLL = C1697140u9l.LIZLLL();
                    if (interfaceC1697150u9mLIZLLL != null && interfaceC1697150u9mLIZLLL.LJIILLIIL()) {
                        String playletFromGroupId = currentAweme3.getPlayletFromGroupId();
                        if (playletFromGroupId == null) {
                            playletFromGroupId = currentAweme3.getAid();
                        }
                        currentAweme3.appendMobParam("from_group_id", playletFromGroupId);
                    }
                }
            }
            LJLLJ();
        }
        Aweme currentAweme4 = getCurrentAweme();
        String playSlideMethod = null;
        if (currentAweme4 != null) {
            int iLJJLIL = LJJLIL();
            int i2 = iLJJLIL + 1;
            List<Aweme> listV3 = this.a.feedDataContext().v3();
            if (i2 >= 0 && i2 < listV3.size()) {
                Aweme aweme2 = this.a.feedDataContext().v3().get(i2);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (aweme2.isAd() && !aweme2.isSeriesContinueAdAweme()) {
                    aweme = currentAweme4;
                    currentAweme4 = aweme2;
                } else if (currentAweme4.isAd() && !currentAweme4.isSeriesContinueAdAweme()) {
                    String aid = currentAweme4.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    AdPlayletExtraInfo adPlayletExtraInfo = currentAweme4.getAdPlayletExtraInfo();
                    if (adPlayletExtraInfo != null && adPlayletExtraInfo.isForcePlayFinished()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    this.s = new Pair<>(aid, Integer.valueOf(i));
                    int i3 = iLJJLIL - 1;
                    if (i3 >= 0) {
                        aweme = this.a.feedDataContext().v3().get(i3);
                    }
                }
                if (currentAweme4.isAd() && (mapLJII = C1697090u9g.LJII(getEventType(), "ce_adpage_show", MapsKt__MapsKt.emptyMap(), aweme, null, Boolean.FALSE)) != null) {
                    LJZ(linkedHashMap2, false, mapLJII);
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        currentAweme4.appendMobParam((String) entry2.getKey(), (String) entry2.getValue());
                    }
                    InterfaceC1697150u9m interfaceC1697150u9mLIZLLL2 = C1697140u9l.LIZLLL();
                    if (interfaceC1697150u9mLIZLLL2 != null && interfaceC1697150u9mLIZLLL2.LJIILLIIL()) {
                        String playletFromGroupId2 = aweme2.getPlayletFromGroupId();
                        if (playletFromGroupId2 == null) {
                            playletFromGroupId2 = aweme2.getAid();
                        }
                        currentAweme4.appendMobParam("from_group_id", playletFromGroupId2);
                    }
                }
            }
        }
        LJLJL(this.o, "slide");
        LJLL(getCurrentAweme());
        this.o = getCurrentAweme();
        Aweme currentAweme5 = getCurrentAweme();
        if (currentAweme5 != null) {
            playSlideMethod = currentAweme5.getPlaySlideMethod();
        }
        if (!Intrinsics.areEqual(playSlideMethod, "nature_slide") && C1698720uCJ.LIZJ(getEventType()) && (currentAweme = getCurrentAweme()) != null) {
            currentAweme.setPlayletSourceExtraMob(C1698720uCJ.LIZIZ(getCurrentAweme(), getEventType()));
        }
    }

    public final void LJLJI() {
        Serializable serializable;
        EnterData enterDataLIZ;
        String string;
        String previousPage;
        FeedParam paramP;
        Fragment fragmentP;
        Bundle arguments;
        FeedParam paramP2;
        String previousPage2;
        String previousPage3;
        FeedParam paramP3;
        String previousPage4;
        FeedParam paramP4;
        FeedParam paramP5;
        PlayletVideoParam playletVideoParam;
        Fragment fragmentP2;
        Bundle arguments2;
        String previousPage5;
        FeedParam paramP6;
        String previousPage6 = null;
        String str = "";
        if (this.j.LIZ(getContext(), null)) {
            InterfaceC1697150u9m interfaceC1697150u9mLJI = C1697140u9l.LJI(getEventType());
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                previousPage6 = topTabAbility.currentSelectTab(false);
            }
            if (interfaceC1697150u9mLJI == null) {
                String str2 = this.n;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InitMobContext ");
                sb.append(getEventType());
                sb.append(' ');
                sb.append(previousPage6);
                LJLLI(str2, StringBuilderCache.release(sb));
                String eventType = getEventType();
                InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
                if (interfaceC1659530tB6 == null || (paramP6 = interfaceC1659530tB6.getParamP()) == null || (previousPage5 = paramP6.getPreviousPage()) == null) {
                    previousPage5 = "";
                }
                EnterData enterData = new EnterData(previousPage5, null, null, null, null, null, null, null, null, null);
                Map<String, String> map = C1351760lAh.LIZ;
                if (previousPage6 != null) {
                    str = previousPage6;
                }
                ((HashMap) map).put(str, eventType);
                C1697140u9l.LJIIJ(eventType, enterData);
                return;
            }
            String str3 = this.n;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("changeRootContext ");
            sb2.append(getEventType());
            sb2.append(' ');
            sb2.append(previousPage6);
            LJLLI(str3, StringBuilderCache.release(sb2));
            C1697140u9l.LIZJ(getEventType());
            return;
        }
        InterfaceC1697150u9m interfaceC1697150u9mLIZLLL = C1697140u9l.LIZLLL();
        String str4 = this.n;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("create new context ");
        sb3.append(getEventType());
        LJLLI(str4, StringBuilderCache.release(sb3));
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.a;
        if (interfaceC1659530tB62 != null && (fragmentP2 = interfaceC1659530tB62.getFragmentP()) != null && (arguments2 = fragmentP2.getArguments()) != null) {
            serializable = arguments2.getSerializable("playlet_video_list_params");
        } else {
            serializable = null;
        }
        if ((serializable instanceof PlayletVideoParam) && (playletVideoParam = (PlayletVideoParam) serializable) != null) {
            enterDataLIZ = playletVideoParam.getEnterData();
        } else {
            enterDataLIZ = null;
        }
        if (Intrinsics.areEqual(getEventType(), "ysz_structure_player_page") || enterDataLIZ == null) {
            InterfaceC1659530tB6 interfaceC1659530tB63 = this.a;
            if (interfaceC1659530tB63 == null || (fragmentP = interfaceC1659530tB63.getFragmentP()) == null || (arguments = fragmentP.getArguments()) == null || (string = arguments.getString("initial_data")) == null) {
                string = "";
            }
            String str5 = this.n;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("inheritNewInstance ");
            sb4.append(getEventType());
            sb4.append(", with str=");
            sb4.append(string);
            LJLLI(str5, StringBuilderCache.release(sb4));
            EnterData.Companion.getClass();
            enterDataLIZ = C1697100u9h.LIZ(string);
            if (enterDataLIZ == null) {
                InterfaceC1659530tB6 interfaceC1659530tB64 = this.a;
                if (interfaceC1659530tB64 == null || (paramP = interfaceC1659530tB64.getParamP()) == null || (previousPage = paramP.getPreviousPage()) == null) {
                    previousPage = "";
                }
                enterDataLIZ = new EnterData(previousPage, null, null, null, null, null, null, null, null, null);
            }
        }
        InterfaceC1659530tB6 interfaceC1659530tB65 = this.a;
        if (interfaceC1659530tB65 != null && (paramP2 = interfaceC1659530tB65.getParamP()) != null && (previousPage2 = paramP2.getPreviousPage()) != null && previousPage2.length() != 0) {
            InterfaceC1659530tB6 interfaceC1659530tB66 = this.a;
            if (interfaceC1659530tB66 != null && (paramP5 = interfaceC1659530tB66.getParamP()) != null) {
                previousPage3 = paramP5.getPreviousPage();
            } else {
                previousPage3 = null;
            }
            if (!Intrinsics.areEqual(previousPage3, "video_anchor")) {
                String str6 = this.n;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("previousPage ");
                InterfaceC1659530tB6 interfaceC1659530tB67 = this.a;
                if (interfaceC1659530tB67 != null && (paramP4 = interfaceC1659530tB67.getParamP()) != null) {
                    previousPage6 = paramP4.getPreviousPage();
                }
                sb5.append(previousPage6);
                LJLLI(str6, StringBuilderCache.release(sb5));
                InterfaceC1659530tB6 interfaceC1659530tB68 = this.a;
                if (interfaceC1659530tB68 != null && (paramP3 = interfaceC1659530tB68.getParamP()) != null && (previousPage4 = paramP3.getPreviousPage()) != null) {
                    str = previousPage4;
                }
                enterDataLIZ.setPreviousPage(str);
            }
        }
        if (interfaceC1697150u9mLIZLLL == null) {
            C1697140u9l.LIZ(new C1697250u9w(getEventType(), enterDataLIZ));
            return;
        }
        String str7 = this.n;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("inheritNewInstance ");
        sb6.append(getEventType());
        LJLLI(str7, StringBuilderCache.release(sb6));
        MobTrackerChain.Companion.LJII(getEventType(), enterDataLIZ, AFLambdaS446S0000000_33.get$arr$(47));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        LJLJL(this.o, "leave_page");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        String aid;
        this.k = i;
        if (i == 1) {
            this.p = true;
            return;
        }
        if (i != 0) {
            return;
        }
        this.p = false;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        this.q = aid;
    }

    public final String LJLIL(Aweme aweme) {
        if (aweme.isSeriesContinueAdAweme()) {
            return "auto_play";
        }
        if (Intrinsics.areEqual(getEventType(), "playlet")) {
            return "playlet_slide";
        }
        if (Intrinsics.areEqual(getEventType(), "homepage_playlet_stream")) {
            return "tab";
        }
        if (!Intrinsics.areEqual(getEventType(), "playlet_center_page_stream")) {
            return "playlet_slide";
        }
        return "center";
    }

    public final boolean LJLJJLL(Aweme aweme) {
        if (aweme == null || !aweme.isAd()) {
            return false;
        }
        if ((CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_playlet_stream", "playlet_center_page_stream", "homepage_hot"}).contains(getEventType()) && aweme.isSeriesContinueAdAweme()) || CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_playlet_stream", "playlet_center_page_stream", "playlet"}).contains(getEventType())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new C1700320uEt(true);
        this.k = -1;
        this.f11619m = "";
        this.n = "MobComponent";
        this.r = new Pair<>("", 0L);
        this.s = new Pair<>("", 0);
        this.f11620t = new LinkedHashMap();
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 624));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 913));
        this.x = "";
        this.y = new LinkedHashSet();
        this.z = new LinkedHashMap();
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(705));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ == 2) {
            MobTrackerChain.Companion.LJIIIZ("others_homepage");
        }
        if (MobExp.LIZ()) {
            if (this.j.LIZ(getContext(), null)) {
                if (!C1697140u9l.LIZJ(getEventType())) {
                    LJL();
                }
            } else {
                MobTracker mobTracker = MobTracker.INSTANCE;
                String eventType = getEventType();
                mobTracker.getClass();
                if (!MobTracker.LJ(eventType)) {
                    LJL();
                }
            }
        } else {
            MobTracker mobTracker2 = MobTracker.INSTANCE;
            String eventType2 = getEventType();
            mobTracker2.getClass();
            MobTracker.LJ(eventType2);
        }
        super.handleResumeP(params);
        LJLL(getCurrentAweme());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        int i2;
        String str;
        super.onPageSelected(i);
        if (getCurrentAweme() != null && (i2 = i + 1) < this.a.feedDataContext().v3().size()) {
            Aweme aweme = this.a.feedDataContext().v3().get(i2);
            if (aweme.isAd()) {
                String eventType = getEventType();
                if (C1695730u7U.LJJIJIIJIL(aweme)) {
                    str = "block";
                } else {
                    str = "unblock";
                }
                MobTrackerChain.Companion.LIZIZ(eventType, "ce_item_insert", str);
            } else {
                MobTrackerChain.Companion.LIZIZ(getEventType(), "ce_item_insert", "no");
            }
        }
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && !currentAweme.isSeriesContinueAdAweme()) {
            LJLLJ();
        }
    }

    public final void LJLL(Aweme aweme) {
        String ceAdSource;
        long insertTime;
        String seriesId;
        LifecycleCoroutineScope lifecycleScope;
        Integer numValueOf;
        if (aweme == null || !LJLJJLL(aweme)) {
            return;
        }
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        this.r = new Pair<>(aid, Long.valueOf(System.currentTimeMillis()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap<String, String> mobParams = aweme.getMobParams();
        if (mobParams != null) {
            LJZ(linkedHashMap, true, mobParams);
        }
        AdPlayletExtraInfo adPlayletExtraInfo = aweme.getAdPlayletExtraInfo();
        if (adPlayletExtraInfo == null || (ceAdSource = adPlayletExtraInfo.getCeAdSource()) == null) {
            ceAdSource = "";
        }
        linkedHashMap.put("ce_ad_source", ceAdSource);
        String previousPage = null;
        if (C1695730u7U.LJJIJIIJIL(aweme)) {
            linkedHashMap.put("ce_ad_type", "block");
            if (Intrinsics.areEqual(this.s.getFirst(), aweme.getAid())) {
                linkedHashMap.put("is_task_finish", String.valueOf(this.s.getSecond().intValue()));
            }
            AdPlayletExtraInfo adPlayletExtraInfo2 = aweme.getAdPlayletExtraInfo();
            if (adPlayletExtraInfo2 != null) {
                numValueOf = Integer.valueOf(adPlayletExtraInfo2.getForcePlayTime());
            } else {
                numValueOf = null;
            }
            linkedHashMap.put("ce_task_duration", String.valueOf(numValueOf));
        } else {
            linkedHashMap.put("ce_ad_type", "unblock");
            linkedHashMap.put("is_task_finish", "unblock");
        }
        linkedHashMap.put("ce_item_insert", "unblock");
        linkedHashMap.put("aweme_type", String.valueOf(aweme.getAwemeType()));
        AdPlayletExtraInfo adPlayletExtraInfo3 = aweme.getAdPlayletExtraInfo();
        if (adPlayletExtraInfo3 != null) {
            insertTime = adPlayletExtraInfo3.getInsertTime();
        } else {
            insertTime = 0;
        }
        AdPlayletExtraInfo adPlayletExtraInfo4 = aweme.getAdPlayletExtraInfo();
        if (adPlayletExtraInfo4 != null && adPlayletExtraInfo4.getInsertToShowTime() > 0) {
            AdPlayletExtraInfo adPlayletExtraInfo5 = aweme.getAdPlayletExtraInfo();
            if (adPlayletExtraInfo5 != null) {
                adPlayletExtraInfo5.setInsertToShowTime(0L);
            }
        } else if (insertTime > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - insertTime;
            AdPlayletExtraInfo adPlayletExtraInfo6 = aweme.getAdPlayletExtraInfo();
            if (adPlayletExtraInfo6 != null) {
                adPlayletExtraInfo6.setInsertTime(0L);
            }
            AdPlayletExtraInfo adPlayletExtraInfo7 = aweme.getAdPlayletExtraInfo();
            if (adPlayletExtraInfo7 != null) {
                adPlayletExtraInfo7.setInsertToShowTime(jCurrentTimeMillis);
            }
            linkedHashMap.put("insert_to_show_time", String.valueOf(jCurrentTimeMillis));
        }
        C649602Yp c649602Yp = C649602Yp.LIZIZ;
        String seriesId2 = aweme.getSeriesId();
        if (seriesId2 != null) {
            str = seriesId2;
        }
        String strLIZIZ = c649602Yp.LIZIZ((int) aweme.getSeriesCurrentEpisode(), str);
        if (strLIZIZ.length() > 0) {
            linkedHashMap.put("req_id", strLIZIZ);
        }
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(nullableActivity)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new MobComponent$mobCeAdPageShowIfNeed$3(this, aweme, linkedHashMap, null), 3, null);
        }
        if (aweme.isSeriesContinueAdAweme()) {
            StringBuilder sb = StringBuilderCache.get();
            FeedAdPlayletExtraInfo feedAdPlayletExtraInfo = aweme.getFeedAdPlayletExtraInfo();
            if (feedAdPlayletExtraInfo != null) {
                seriesId = feedAdPlayletExtraInfo.getSeriesId();
            } else {
                seriesId = null;
            }
            sb.append(seriesId);
            sb.append('_');
            sb.append(LJJLIL());
            String strRelease = StringBuilderCache.release(sb);
            if (!this.f11620t.containsKey(strRelease)) {
                this.f11620t.put(strRelease, Boolean.TRUE);
            } else {
                return;
            }
        } else if (this.u) {
            return;
        } else {
            this.u = true;
        }
        String eventType = getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getEventType());
        FeedParam paramP = this.a.getParamP();
        if (paramP != null) {
            previousPage = paramP.getPreviousPage();
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam("enter_method", LJLIL(aweme));
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) linkedHashMap);
        C1697090u9g.LJIILJJIL(eventType, "ce_adpage_show_once", eventMapBuilderNewBuilder.builder(), aweme, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        InterfaceC1697150u9m interfaceC1697150u9mLIZLLL;
        super.onCreate(bundle);
        if (!MobTrackerChain.LJIILIIL) {
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(new InterfaceC1234520i7b() { // from class: X.0u9n
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
                    @Override // X.InterfaceC1234520i7b
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJLLLLLL(java.lang.String r5, X.C14ED r6) {
                        /*
                            r4 = this;
                            java.lang.String r0 = "tabId"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                            java.lang.String r0 = "otherTabChangeInfo"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                            java.lang.String r1 = "homepage_familiar"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
                            java.lang.String r3 = ""
                            if (r0 != 0) goto L45
                            java.lang.String r0 = "homepage_home"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                            if (r0 == 0) goto L44
                            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                            r0 = 0
                            if (r1 == 0) goto L29
                            java.lang.String r2 = r1.currentSelectTab(r0)
                            if (r2 != 0) goto L2a
                        L29:
                            r2 = r3
                        L2a:
                            java.util.Map<java.lang.String, java.lang.String> r1 = X.C1351760lAh.LIZ
                            java.util.HashMap r1 = (java.util.HashMap) r1
                            java.lang.Object r0 = r1.get(r2)
                            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                            if (r0 == 0) goto L44
                            int r0 = r0.length()
                            if (r0 == 0) goto L44
                            java.lang.Object r1 = r1.get(r2)
                            java.lang.String r1 = (java.lang.String) r1
                            if (r1 != 0) goto L45
                        L44:
                            r1 = r3
                        L45:
                            boolean r0 = android.text.TextUtils.isEmpty(r1)
                            if (r0 != 0) goto L5c
                            X.0u9m r0 = X.C1697140u9l.LJI(r1)
                            if (r0 != 0) goto L5d
                            java.util.Map<java.lang.String, java.lang.String> r0 = X.C1351760lAh.LIZ
                            java.util.HashMap r0 = (java.util.HashMap) r0
                            r0.put(r3, r1)
                            r0 = 0
                            X.C1697140u9l.LJIIJ(r1, r0)
                        L5c:
                            return
                        L5d:
                            X.C1697140u9l.LIZJ(r1)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1697160u9n.LJLLLLLL(java.lang.String, X.14ED):void");
                    }
                });
            }
            InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
            if (homeSideBarAbility != null) {
                homeSideBarAbility.LJLJJLL(new InterfaceC565180LzN() { // from class: X.0u9q
                    @Override // X.InterfaceC565180LzN
                    public final void onClose() {
                        MobTrackerChain.Companion.LJIIJ("navigation");
                    }

                    @Override // X.InterfaceC565180LzN
                    public final void onOpen() {
                        ((HashMap) C1351760lAh.LIZ).put("", "navigation");
                        C1697140u9l.LJIIJ("navigation", null);
                    }
                });
            }
            MobTrackerChain.LJIILIIL = true;
        }
        if (MobExp.LIZ()) {
            LJLJI();
        } else if (this.j.LIZ(getContext(), null)) {
            MobTracker mobTracker = MobTracker.INSTANCE;
            String eventType = getEventType();
            mobTracker.getClass();
            if (MobTracker.LJIIIIZZ(eventType) == null) {
                String str = this.n;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InitMobContext ");
                sb.append(getEventType());
                LJLLI(str, StringBuilderCache.release(sb));
                MobTracker.LIZIZ(new SeriesMobParams(getEventType(), Boolean.TRUE));
            } else {
                String str2 = this.n;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("changeMobContextToTop ");
                sb2.append(getEventType());
                LJLLI(str2, StringBuilderCache.release(sb2));
                MobTracker.LJ(getEventType());
            }
        } else {
            MobTracker.INSTANCE.getClass();
            InterfaceC1697150u9m interfaceC1697150u9mLJFF = MobTracker.LJFF();
            String str3 = this.n;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("create new context ");
            sb3.append(getEventType());
            LJLLI(str3, StringBuilderCache.release(sb3));
            if (interfaceC1697150u9mLJFF == null) {
                MobTracker.LIZIZ(new SeriesMobParams(getEventType()));
            } else {
                String str4 = this.n;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("inheritNewInstance ");
                sb4.append(getEventType());
                LJLLI(str4, StringBuilderCache.release(sb4));
                InterfaceC1697150u9m interfaceC1697150u9mLJI = interfaceC1697150u9mLJFF.LJI(getEventType());
                if (interfaceC1697150u9mLJI != null) {
                    MobTracker.LIZIZ(interfaceC1697150u9mLJI);
                }
            }
        }
        if (Intrinsics.areEqual(getEventType(), "playlet") && (interfaceC1697150u9mLIZLLL = C1697140u9l.LIZLLL()) != null) {
            interfaceC1697150u9mLIZLLL.LJIJI("enter_timestamp", String.valueOf(System.currentTimeMillis()));
        }
    }

    public final void LJLLI(String str, String str2) {
        ALog.i(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        LifecycleOwner viewLifecycleOwner;
        FragmentActivity nullableActivity;
        String previousPage;
        FeedParam paramP;
        if (Intrinsics.areEqual(getEventType(), "playlet") && (fragment = getFragment()) != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null && (nullableActivity = getNullableActivity()) != null) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
            if (interfaceC1659530tB6 != null && (paramP = interfaceC1659530tB6.getParamP()) != null) {
                previousPage = paramP.getPreviousPage();
            } else {
                previousPage = null;
            }
            boolean zEquals = TextUtils.equals(previousPage, "playlet_detail");
            C857520Xdj.LIZ.getClass();
            SeriesViewModel seriesViewModel = (SeriesViewModel) C857520Xdj.LJ(nullableActivity, null, zEquals).get(SeriesViewModel.class);
            seriesViewModel.V1.observe(viewLifecycleOwner, new C03FJ(new MobComponent$onViewCreated$1$1$1(this)));
            seriesViewModel.b2.observe(viewLifecycleOwner, new C03FJ(new MobComponent$onViewCreated$1$1$2(this)));
        }
    }

    public final void LJJZ(Aweme aweme, Map<String, String> map) {
        Integer numValueOf;
        String str = "0";
        if (C1695730u7U.LJJIJIIJIL(aweme)) {
            map.put("ce_ad_type", "block");
            if (Intrinsics.areEqual(this.s.getFirst(), aweme.getAid())) {
                map.put("is_task_finish", String.valueOf(this.s.getSecond().intValue()));
            }
            AdPlayletExtraInfo adPlayletExtraInfo = aweme.getAdPlayletExtraInfo();
            if (adPlayletExtraInfo != null && adPlayletExtraInfo.isForcePlayFinished()) {
                str = ProfileManager.VERSION;
            }
            map.put("ce_task_schedule", str);
            AdPlayletExtraInfo adPlayletExtraInfo2 = aweme.getAdPlayletExtraInfo();
            if (adPlayletExtraInfo2 != null) {
                numValueOf = Integer.valueOf(adPlayletExtraInfo2.getForcePlayTime());
            } else {
                numValueOf = null;
            }
            map.put("ce_task_duration", String.valueOf(numValueOf));
        } else {
            map.put("ce_ad_type", "unblock");
            map.put("ce_task_duration", "0");
            map.put("is_task_finish", "unblock");
            map.put("ce_task_schedule", "unblock");
        }
        if (Intrinsics.areEqual(this.r.getFirst(), aweme.getAid())) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.r.getSecond().longValue();
            map.put("ce_stay_duration_ms", String.valueOf(jCurrentTimeMillis));
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(jCurrentTimeMillis / 1000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            map.put("ce_stay_duration", str2);
        }
    }

    public final void LJLJL(Aweme aweme, String str) {
        String ceAdSource;
        String previousPage;
        C1697370uA8 c1697370uA8;
        String str2;
        if (aweme == null || !LJLJJLL(aweme)) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap<String, String> mobParams = aweme.getMobParams();
        if (mobParams != null) {
            LJZ(linkedHashMap, true, mobParams);
        }
        AdPlayletExtraInfo adPlayletExtraInfo = aweme.getAdPlayletExtraInfo();
        String str3 = "";
        if (adPlayletExtraInfo == null || (ceAdSource = adPlayletExtraInfo.getCeAdSource()) == null) {
            ceAdSource = "";
        }
        linkedHashMap.put("ce_ad_source", ceAdSource);
        C649602Yp c649602Yp = C649602Yp.LIZIZ;
        String seriesId = aweme.getSeriesId();
        if (seriesId != null) {
            str3 = seriesId;
        }
        String strLIZIZ = c649602Yp.LIZIZ((int) aweme.getSeriesCurrentEpisode(), str3);
        if (strLIZIZ.length() > 0) {
            linkedHashMap.put("req_id", strLIZIZ);
        }
        LJJZ(aweme, linkedHashMap);
        String eventType = getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getEventType());
        FeedParam paramP = this.a.getParamP();
        if (paramP != null) {
            previousPage = paramP.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam("enter_method", LJLIL(aweme));
        if (aweme.isSeriesContinueAdAweme() && (c1697370uA8 = (C1697370uA8) this.w.getValue()) != null && (str2 = c1697370uA8.e) != null) {
            C1697370uA8 c1697370uA82 = (C1697370uA8) this.w.getValue();
            if (c1697370uA82 != null) {
                c1697370uA82.e = null;
            }
            str = str2;
        }
        eventMapBuilderNewBuilder.appendParam("exit_method", str);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) linkedHashMap);
        C1697090u9g.LJIILJJIL(eventType, "ce_adpage_exit", eventMapBuilderNewBuilder.builder(), aweme, null);
    }

    public static void LJLLLL(String str, Map map, Map map2) {
        String str2 = (String) map2.get(str);
        if (str2 != null && str2.length() != 0) {
            map.put(str, str2);
        }
    }

    public static void LJZ(Map map, boolean z, Map map2) {
        LJLLLL("ce_content_id", map, map2);
        LJLLLL("ce_content_pany_type", map, map2);
        LJLLLL("ce_item_pany_type", map, map2);
        LJLLLL("ce_item_pany_status", map, map2);
        LJLLLL("ce_item_succ_type", map, map2);
        LJLLLL("ce_current_group_id", map, map2);
        LJLLLL("episode_rank", map, map2);
        LJLLLL("ce_material_type", map, map2);
        if (z) {
            LJLLLL("from_group_id", map, map2);
            Object obj = map2.get("from_group_material_type_temp");
            if (obj == null) {
                obj = "";
            }
            map.put("from_group_material_type", obj);
        } else {
            LJLLLL("from_group_material_type_temp", map, map2);
        }
        LJLLLL("native_playlet_trigger_reqid", map, map2);
        LJLLLL("native_playlet_trigger_cid", map, map2);
        LJLLLL("playlet_origin_ad_id", map, map2);
        Iterator it = ((List) PlayletInsertAdPageEventSettings.LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            LJLLLL((String) it.next(), map, map2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
        Aweme currentAweme;
        String str;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        HashMap<String, String> map4;
        int i3 = this.k;
        if (i3 == 1) {
            if (i == LJJLIL() && f > 0.0f) {
                this.l = true;
                this.f11619m = "up_slide";
                return;
            }
            if (i >= LJJLIL()) {
                return;
            }
            PlayerHelper.LIZ.getClass();
            int i4 = C787870Uog.LIZJ;
            if (i4 > -1) {
                if (i4 != 1) {
                    return;
                }
            } else if (!((Boolean) PlayerHelper.LJIIIIZZ.getValue()).booleanValue()) {
                return;
            }
            this.l = true;
            this.f11619m = "down_slide";
            return;
        }
        if (i3 != 2 || (currentAweme = getCurrentAweme()) == null) {
            return;
        }
        if (Intrinsics.areEqual(currentAweme.getPlaySlideMethod(), "nature_slide")) {
            MobTracker mobTracker = MobTracker.INSTANCE;
            String eventType = getEventType();
            mobTracker.getClass();
            MobTracker.LIZJ(eventType, "play_video_method", "nature_slide");
            MobTrackerChain.Companion.LIZIZ(getEventType(), "play_video_method", "nature_slide");
            this.l = false;
        } else if (TextUtils.isEmpty(currentAweme.getPlaySlideMethod()) || this.l) {
            if (TextUtils.equals(this.f11619m, "")) {
                str = "top1";
            } else {
                str = this.f11619m;
            }
            currentAweme.setPlaySlideMethod(str);
            MobTracker mobTracker2 = MobTracker.INSTANCE;
            String eventType2 = getEventType();
            mobTracker2.getClass();
            MobTracker.LIZJ(eventType2, "play_video_method", str);
            MobTrackerChain.Companion.LIZIZ(getEventType(), "play_video_method", str);
            this.l = false;
        }
        if (!Intrinsics.areEqual(getEventType(), "playlet") || ((Number) PlayletPlayMethodSetting.LIZ.getValue()).intValue() != 1) {
            return;
        }
        if (!this.p && this.q != null && !Intrinsics.areEqual(currentAweme.getPlaySlideMethod(), "click_panel")) {
            String str2 = this.q;
            if (str2 != null && !Intrinsics.areEqual(str2, currentAweme.getAid())) {
                MobTrackerChain.Companion.LIZIZ(getEventType(), "is_auto_slide", ProfileManager.VERSION);
            }
        } else {
            MobTrackerChain.Companion.LIZIZ(getEventType(), "is_auto_slide", "0");
        }
        if (this.p) {
            FeedParam paramP = this.a.getParamP();
            if (paramP == null || (map4 = paramP.logExtra) == null) {
                return;
            }
            map4.put("play_method", "slide");
            return;
        }
        String str3 = this.q;
        if (str3 != null && Intrinsics.areEqual(str3, currentAweme.getAid())) {
            FeedParam paramP2 = this.a.getParamP();
            if (paramP2 == null || (map3 = paramP2.logExtra) == null) {
                return;
            }
            map3.put("play_method", "refresh_after_unlock");
            return;
        }
        String str4 = this.q;
        if (str4 != null && !Intrinsics.areEqual(str4, currentAweme.getAid()) && !Intrinsics.areEqual(currentAweme.getPlaySlideMethod(), "click_panel")) {
            FeedParam paramP3 = this.a.getParamP();
            if (paramP3 == null || (map2 = paramP3.logExtra) == null) {
                return;
            }
            map2.put("play_method", "auto_slide");
            return;
        }
        FeedParam paramP4 = this.a.getParamP();
        if (paramP4 == null || (map = paramP4.logExtra) == null) {
            return;
        }
        map.put("play_method", "click");
    }
}
