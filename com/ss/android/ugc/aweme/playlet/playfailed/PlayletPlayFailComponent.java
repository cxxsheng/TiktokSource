package com.ss.android.ugc.aweme.playlet.playfailed;

import X.C03FN;
import X.C1312000k8Z;
import X.C1680040tiB;
import X.C1680080tiF;
import X.C1680090tiG;
import X.C1691390u0U;
import X.C1692520u2J;
import X.InterfaceC1310080k5T;
import X.InterfaceC1659530tB6;
import X.InterfaceC1678770tg8;
import X.InterfaceC1688750twE;
import X.InterfaceC1972907hM;
import X.InterfaceC2264641Ddj;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.exp.PlayletPlayFailedRefreshSettings;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelKt;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailComponent;
import com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailMonitorEnable;
import com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.component.CastInnerPageControlComponent;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes28.dex */
public final class PlayletPlayFailComponent extends AbsFeedComponent {
    public final Lazy j;
    public final List<Aweme> k;
    public final List<Aweme> l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f11636m;
    public final C1680040tiB n;
    public String o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletPlayFailComponent";
    }

    public final SeriesRefreshVM LJLJI() {
        return (SeriesRefreshVM) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        Disposable disposable;
        super.onDestroyView();
        C1680040tiB c1680040tiB = this.n;
        List<InterfaceC1678770tg8> list = PlayletPlayFailedUtils.LIZLLL;
        TypeIntrinsics.asMutableCollection(list).remove(c1680040tiB);
        if (((ArrayList) list).isEmpty() && (disposable = PlayletPlayFailedUtils.LJ) != null) {
            disposable.dispose();
        }
    }

    public final void LJLJJLL() {
        if (!((Boolean) PlayletPlayFailedRefreshSettings.LIZJ.getValue()).booleanValue() || Intrinsics.areEqual(getEventType(), "playlet")) {
            return;
        }
        LJL(this.a.feedDataContext().v3());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        if (PlayletPlayFailedUtils.LIZLLL(getCurrentAweme(), "onResume")) {
            PlayletPlayFailedUtils.LJII(this.a.getFeedParamP(), MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, "onResume")));
        }
    }

    public final List<String> LJLIL() {
        InterfaceC1310080k5T legacy;
        SimVideoUrlModel simVideoUrlModel;
        List<SimBitRate> bitRate;
        SimBitRate simBitRate;
        SimUrlModel playAddr;
        ISimPlayer iSimPlayerLLIIJLIL = this.a.feedPlayerContext().LJIIJ().LLIIJLIL();
        if (iSimPlayerLLIIJLIL != null && (legacy = iSimPlayerLLIIJLIL.getLegacy()) != null && (simVideoUrlModel = ((C1312000k8Z) legacy).LIZ.LIZLLL) != null) {
            if (Intrinsics.areEqual(simVideoUrlModel.getBitrateFormat(), "dash")) {
                bitRate = simVideoUrlModel.getDashBitRate();
            } else {
                bitRate = simVideoUrlModel.getBitRate();
            }
            if (bitRate != null && (simBitRate = (SimBitRate) CollectionsKt___CollectionsKt.getOrNull(bitRate, 0)) != null && (playAddr = simBitRate.getPlayAddr()) != null) {
                return playAddr.getUrlList();
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || !LJJZ(null, null)) {
            return;
        }
        if (PlayletPlayFailedRefreshSettings.LIZ().LJIIIZ() || PlayletPlayFailedRefreshSettings.LIZ().LJII()) {
            if (!PlayletPlayFailedRefreshSettings.LIZ().LJIILL() || Intrinsics.areEqual(getEventType(), "playlet")) {
                String aid = currentAweme.getAid();
                String eventType = getEventType();
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                if (aid != null) {
                    Integer num = (Integer) ((LinkedHashMap) PlayletPlayFailedUtils.LIZ).get(aid);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        Integer num2 = (Integer) ((LinkedHashMap) PlayletPlayFailedUtils.LIZIZ).get(aid);
                        if (num2 != null) {
                            int iIntValue2 = num2.intValue();
                            Map<String, Integer> map = PlayletPlayFailedUtils.LIZJ;
                            Integer num3 = (Integer) ((LinkedHashMap) map).get(aid);
                            int i = iIntValue + iIntValue2;
                            if (num3 != null && num3.intValue() == i) {
                                return;
                            } else {
                                map.put(aid, Integer.valueOf(i));
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (!PlayletPlayFailedUtils.LIZLLL(currentAweme, "tryViewHolderSelected")) {
                    return;
                }
                IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                if (currentViewHolderP != null) {
                    currentViewHolderP.onViewHolderSelected(LJJLIL());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryViewHolderSelected for currentIndex:");
                sb.append(LJJLIL());
                LJLL(StringBuilderCache.release(sb));
            }
        }
    }

    public final void LJLL(String str) {
        ALog.i("PlayletPlayFailComponent", str);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJLJJLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0tiB] */
    public PlayletPlayFailComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 945));
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.n = new InterfaceC1678770tg8() { // from class: X.0tiB
            @Override // X.InterfaceC1678770tg8
            public final String getEnterFrom() {
                return this.LIZ.getEventType();
            }

            @Override // X.InterfaceC1678770tg8
            public final C1680050tiC LIZIZ() {
                String aid;
                Video video;
                PlayletPlayFailComponent playletPlayFailComponent = this.LIZ;
                playletPlayFailComponent.LJLL("getExpiredData");
                Long lValueOf = null;
                if (PlayletPlayFailedRefreshSettings.LIZ().LJIIJJI()) {
                    List<Aweme> listV3 = playletPlayFailComponent.a.feedDataContext().v3();
                    if (listV3.isEmpty()) {
                        ((ArrayList) playletPlayFailComponent.k).clear();
                        ((ArrayList) playletPlayFailComponent.l).clear();
                    } else {
                        int iLJJLIL = playletPlayFailComponent.LJJLIL() - PlayletPlayFailedRefreshSettings.LIZ().LJIILIIL();
                        if (iLJJLIL < 0) {
                            iLJJLIL = 0;
                        }
                        int iLJJLIL2 = playletPlayFailComponent.LJJLIL() + PlayletPlayFailedRefreshSettings.LIZ().LJIIL();
                        if (iLJJLIL2 > listV3.size() - 1) {
                            iLJJLIL2 = listV3.size() - 1;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getNearbyCanExpireList, fromIndex=");
                        sb.append(iLJJLIL);
                        sb.append(", toIndex=");
                        sb.append(iLJJLIL2);
                        playletPlayFailComponent.LJLL(StringBuilderCache.release(sb));
                        if (iLJJLIL > iLJJLIL2) {
                            ((ArrayList) playletPlayFailComponent.k).clear();
                        } else {
                            playletPlayFailComponent.f11636m = null;
                            playletPlayFailComponent.LJL(listV3.subList(iLJJLIL, iLJJLIL2));
                        }
                    }
                }
                if (PlayletPlayFailedUtils.LIZLLL(playletPlayFailComponent.f11636m, "check_earliest_expired_aweme")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getExpiredData, earliestExpiredAweme available = ");
                    Aweme aweme = playletPlayFailComponent.f11636m;
                    if (aweme != null && (video = aweme.getVideo()) != null) {
                        lValueOf = Long.valueOf(video.cdnUrlExpired);
                    }
                    sb2.append(lValueOf);
                    playletPlayFailComponent.LJLL(StringBuilderCache.release(sb2));
                    return new C1680050tiC();
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = ((ArrayList) playletPlayFailComponent.k).iterator();
                while (it.hasNext()) {
                    Aweme aweme2 = (Aweme) it.next();
                    if (!PlayletPlayFailedUtils.LIZLLL(aweme2, "refresh_feed_data") && (aid = aweme2.getAid()) != null) {
                        arrayList.add(aid);
                    }
                }
                Iterator it2 = ((ArrayList) playletPlayFailComponent.l).iterator();
                while (it2.hasNext()) {
                    Aweme aweme3 = (Aweme) it2.next();
                    if (!PlayletPlayFailedUtils.LIZLLL(aweme3, "refresh_feed_temporary_data")) {
                        arrayList2.add(aweme3);
                    }
                }
                StringBuilder sb3 = new StringBuilder("getExpiredData, result = ");
                sb3.append(arrayList);
                sb3.append(", temporaryResult = ");
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((Aweme) it3.next()).getAid());
                }
                sb3.append(arrayList3);
                playletPlayFailComponent.LJLL(sb3.toString());
                C1680050tiC c1680050tiC = new C1680050tiC();
                c1680050tiC.LIZ = arrayList;
                c1680050tiC.LIZIZ = arrayList2;
                return c1680050tiC;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1678770tg8
            public final void LIZ(List<? extends Aweme> newData) {
                long j;
                List<Aweme> list;
                String aid;
                InterfaceC2264641Ddj interfaceC2264641Ddj;
                String aid2;
                Intrinsics.checkNotNullParameter(newData, "newData");
                PlayletPlayFailComponent playletPlayFailComponent = this.LIZ;
                playletPlayFailComponent.getClass();
                if (!((ArrayList) newData).isEmpty()) {
                    Iterator<? extends Aweme> it = newData.iterator();
                    while (true) {
                        Integer numValueOf = null;
                        String aid3 = null;
                        boolValueOf = null;
                        Boolean boolValueOf = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Aweme next = it.next();
                        int awemePosition = playletPlayFailComponent.a.feedDataContext().getAwemePosition(next.getAid());
                        Aweme item = playletPlayFailComponent.a.feedDataContext().getItem(awemePosition);
                        if (playletPlayFailComponent.h) {
                            String aid4 = next.getAid();
                            Aweme currentAweme = playletPlayFailComponent.getCurrentAweme();
                            if (currentAweme != null) {
                                aid2 = currentAweme.getAid();
                            } else {
                                aid2 = null;
                            }
                            if (!Intrinsics.areEqual(aid4, aid2)) {
                            }
                        }
                        if (awemePosition > 0 && PlayletPlayFailedUtils.LIZLLL(next, "updateFeedDataIfNeed")) {
                            if (PlayletPlayFailedUtils.LIZ(item)) {
                                list = playletPlayFailComponent.k;
                            } else {
                                list = playletPlayFailComponent.l;
                            }
                            TypeIntrinsics.asMutableCollection(list).remove(item);
                            list.add(next);
                            if (PlayletPlayFailedRefreshSettings.LIZ().LIZJ() && !C1692520u2J.LIZIZ.LJFF(next)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("replaceOtherAweme[partially], oldAweme: ");
                                if (item != null) {
                                    aid3 = item.getAid();
                                }
                                sb.append(aid3);
                                sb.append(", newAweme: ");
                                sb.append(next.getAid());
                                sb.append(", replaceIndex: ");
                                sb.append(awemePosition);
                                playletPlayFailComponent.LJLL(StringBuilderCache.release(sb));
                                PlayletPlayFailComponent.LJLLJ(item, next);
                                AwemeService.LJIJI().LJIILJJIL(next, next.getAid());
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("replaceOtherAweme[replace], oldAweme: ");
                                if (item != null) {
                                    aid = item.getAid();
                                } else {
                                    aid = null;
                                }
                                sb2.append(aid);
                                sb2.append(", newAweme: ");
                                sb2.append(next.getAid());
                                sb2.append(", replaceIndex: ");
                                sb2.append(awemePosition);
                                playletPlayFailComponent.LJLL(StringBuilderCache.release(sb2));
                                if (playletPlayFailComponent.getFragment() instanceof InterfaceC1972907hM) {
                                    ReplaceResult replaceResultLJIILJJIL = playletPlayFailComponent.a.feedDataContext().LJIILJJIL("feed_refresh", next, awemePosition);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("IReplaceItemListener replaceItem success: ");
                                    if (replaceResultLJIILJJIL != null) {
                                        numValueOf = Integer.valueOf(replaceResultLJIILJJIL.LIZ);
                                    }
                                    sb3.append(numValueOf);
                                    playletPlayFailComponent.LJLL(StringBuilderCache.release(sb3));
                                    AwemeService.LJIJI().LJIILJJIL(next, next.getAid());
                                } else if (playletPlayFailComponent.getFragment() instanceof InterfaceC1688750twE) {
                                    Fragment fragment = playletPlayFailComponent.getFragment();
                                    Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ui.IDetailPageFragment");
                                    IBaseListFragmentPanel iBaseListFragmentPanelR2 = ((InterfaceC1688750twE) fragment).r2();
                                    if ((iBaseListFragmentPanelR2 instanceof InterfaceC2264641Ddj) && (interfaceC2264641Ddj = (InterfaceC2264641Ddj) iBaseListFragmentPanelR2) != null) {
                                        boolValueOf = Boolean.valueOf(interfaceC2264641Ddj.R8(awemePosition, next));
                                    }
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("replaceDetailItems success: ");
                                    sb4.append(boolValueOf);
                                    playletPlayFailComponent.LJLL(StringBuilderCache.release(sb4));
                                    AwemeService.LJIJI().LJIILJJIL(next, next.getAid());
                                }
                            }
                        }
                    }
                    if (((Boolean) PlayletPlayFailedRefreshSettings.LIZJ.getValue()).booleanValue()) {
                        playletPlayFailComponent.f11636m = null;
                        Iterator it2 = ((ArrayList) playletPlayFailComponent.k).iterator();
                        while (true) {
                            long j2 = 0;
                            if (!it2.hasNext()) {
                                break;
                            }
                            Aweme aweme = (Aweme) it2.next();
                            Video video = aweme.getVideo();
                            if (video != null) {
                                long j3 = video.cdnUrlExpired;
                                Aweme aweme2 = playletPlayFailComponent.f11636m;
                                if (aweme2 != null) {
                                    Video video2 = aweme2.getVideo();
                                    if (video2 != null) {
                                        j2 = video2.cdnUrlExpired;
                                    }
                                    if (j3 < j2) {
                                    }
                                }
                                playletPlayFailComponent.f11636m = aweme;
                            }
                        }
                        Iterator it3 = ((ArrayList) playletPlayFailComponent.l).iterator();
                        while (it3.hasNext()) {
                            Aweme aweme3 = (Aweme) it3.next();
                            Video video3 = aweme3.getVideo();
                            if (video3 != null) {
                                long j4 = video3.cdnUrlExpired;
                                Aweme aweme4 = playletPlayFailComponent.f11636m;
                                if (aweme4 != null) {
                                    Video video4 = aweme4.getVideo();
                                    if (video4 != null) {
                                        j = video4.cdnUrlExpired;
                                    } else {
                                        j = 0;
                                    }
                                    if (j4 < j) {
                                    }
                                }
                                playletPlayFailComponent.f11636m = aweme3;
                            }
                        }
                    }
                }
            }
        };
        this.o = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0086 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJL(java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r11) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailComponent.LJL(java.util.List):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJLJJLL();
    }

    public static void LJLLJ(Aweme aweme, Aweme aweme2) {
        if (aweme == null) {
            return;
        }
        String aid = aweme2.getAid();
        String aid2 = aweme.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        if (TextUtils.equals(aid, aid2)) {
            aweme.setVideo(aweme2.getVideo());
        }
    }

    public final boolean LJJZ(Aweme aweme, String str) {
        String aid;
        String aid2 = null;
        if (aweme != null) {
            String aid3 = aweme.getAid();
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid3, aid)) {
                return false;
            }
        }
        if (str != null) {
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                aid2 = currentAweme2.getAid();
            }
            if (!Intrinsics.areEqual(str, aid2)) {
                return false;
            }
        }
        if (aweme == null && (aweme = getCurrentAweme()) == null) {
            return false;
        }
        return PlayletPlayFailedUtils.LIZIZ(aweme);
    }

    public final void LJLJL(Aweme aweme, Map<String, String> extra) {
        MutableLiveData<C1680080tiF> mutableLiveData;
        LifecycleOwner viewLifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        InterfaceC1688750twE interfaceC1688750twE;
        DmtStatusView statusView;
        ActivityResultCaller fragment = getFragment();
        if ((fragment instanceof InterfaceC1688750twE) && (interfaceC1688750twE = (InterfaceC1688750twE) fragment) != null && (statusView = interfaceC1688750twE.getStatusView()) != null) {
            statusView.showLoading();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadNewData，");
        sb.append(aweme.getAid());
        LJLL(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.o, aweme.getAid())) {
            return;
        }
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        this.o = aid;
        Fragment fragment2 = getFragment();
        if (fragment2 != null && (viewLifecycleOwner = fragment2.getViewLifecycleOwner()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new PlayletPlayFailComponent$loadNewData$1(this, null), 3, null);
        }
        if (Intrinsics.areEqual(getEventType(), "playlet")) {
            C1691390u0U.LIZ(aweme, this.a.getFeedParamP(), extra);
            SeriesRefreshVM seriesRefreshVMLJLJI = LJLJI();
            if (seriesRefreshVMLJLJI != null && (mutableLiveData = seriesRefreshVMLJLJI.b) != null) {
                C1680080tiF c1680080tiF = new C1680080tiF();
                c1680080tiF.LIZ = aweme.getSeriesId();
                mutableLiveData.setValue(c1680080tiF);
            }
            PlayletPlayFailedUtils.LJII(this.a.getFeedParamP(), MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, "after_refreshSeries")));
            return;
        }
        C1691390u0U.LIZ(aweme, this.a.getFeedParamP(), extra);
        SeriesRefreshVM seriesRefreshVMLJLJI2 = LJLJI();
        if (seriesRefreshVMLJLJI2 != null) {
            FeedParam feedParam = this.a.getFeedParamP();
            Intrinsics.checkNotNullParameter(feedParam, "feedParam");
            Intrinsics.checkNotNullParameter(extra, "extra");
            BuildersKt__Builders_commonKt.launch$default(QViewModelKt.getViewModelScope(seriesRefreshVMLJLJI2), null, null, new SeriesRefreshVM$loadDetailAweme$1(seriesRefreshVMLJLJI2, aweme, feedParam, extra, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1680040tiB c1680040tiB;
        SeriesRefreshVM seriesRefreshVMLJLJI;
        MutableLiveData<C1680080tiF> mutableLiveData;
        MutableLiveData<C1680090tiG> mutableLiveData2;
        Fragment fragment;
        LifecycleOwner viewLifecycleOwner;
        if (PlayletPlayFailedRefreshSettings.LIZ().LJII() && (fragment = getFragment()) != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null) {
            this.a.feedPlayerContext().observer(viewLifecycleOwner, new FeedPlayContextObserver() { // from class: X.0tp7
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.I0 | FeedPlayContextObserver.z0;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam feedPausePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam feedResumePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                    FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void wm(FeedResumeParam feedResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yF(boolean z) {
                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void I1(FeedTryPreRenderParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void In(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void OG(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void SL(FeedSubtitleInfoParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onRenderReady(this, param);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam param) {
                    Aweme currentAweme;
                    String str;
                    String aid;
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(param, "param");
                    PlayletPlayFailComponent playletPlayFailComponent = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("播放失败：ErrorCode: ");
                    sb.append(param.LIZJ().errorCode);
                    sb.append(" \n ");
                    sb.append(this.a.LJLIL());
                    playletPlayFailComponent.LJLL(StringBuilderCache.release(sb));
                    if (!this.a.LJJZ(null, param.getId()) || (currentAweme = this.a.getCurrentAweme()) == null) {
                        return;
                    }
                    Pair[] pairArr = new Pair[8];
                    pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, "play_failed");
                    pairArr[1] = TuplesKt.to("error_code", String.valueOf(param.LIZJ().errorCode));
                    pairArr[2] = TuplesKt.to("error_internal_code", String.valueOf(param.LIZJ().errorExtra));
                    pairArr[3] = TuplesKt.to("error_info", param.LIZJ().extraInfo.toString());
                    pairArr[4] = TuplesKt.to("is_h265", String.valueOf(param.LIZJ().codecType));
                    if (param.LIZJ().isDash) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    pairArr[5] = TuplesKt.to("is_dash", str);
                    pairArr[6] = TuplesKt.to("target_aid", String.valueOf(param.getId()));
                    pairArr[7] = TuplesKt.to("play_addr", String.valueOf(this.a.LJLIL()));
                    Map<String, String> extra = MapsKt__MapsKt.mutableMapOf(pairArr);
                    FeedParam feedParam = this.a.a.getFeedParamP();
                    Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    if (PlayletPlayFailMonitorEnable.LIZ()) {
                        C1691390u0U.LJFF(currentAweme, feedParam, extra, "897_play_fail", "monitorPlayFail", false);
                    }
                    if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{-203, -499897}).contains(Integer.valueOf(param.LIZJ().errorCode)) && (aid = currentAweme.getAid()) != null) {
                        Map<String, Integer> map = PlayletPlayFailedUtils.LIZIZ;
                        if (map.containsKey(aid)) {
                            Integer num = (Integer) ((LinkedHashMap) map).get(aid);
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (iIntValue < PlayletPlayFailedRefreshSettings.LIZ().LJIIIIZZ()) {
                                map.put(aid, Integer.valueOf(iIntValue + 1));
                            } else {
                                return;
                            }
                        } else {
                            map.put(aid, 1);
                        }
                        this.a.LJLJL(currentAweme, extra);
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity != null) {
            SeriesRefreshVM seriesRefreshVMLJLJI2 = LJLJI();
            if (seriesRefreshVMLJLJI2 != null && (mutableLiveData2 = seriesRefreshVMLJLJI2.d) != null) {
                mutableLiveData2.observe(nullableActivity, new C03FN(new ALambdaS917S0100000_33(this, 554)));
            }
            if (Intrinsics.areEqual(getEventType(), "playlet") && (seriesRefreshVMLJLJI = LJLJI()) != null && (mutableLiveData = seriesRefreshVMLJLJI.b) != null) {
                mutableLiveData.observe(nullableActivity, new C03FN(new ALambdaS917S0100000_33(this, 555)));
            }
        }
        if (((Boolean) PlayletPlayFailedRefreshSettings.LIZLLL.getValue()).booleanValue() && !Intrinsics.areEqual(getEventType(), "playlet") && (c1680040tiB = this.n) != null) {
            ((ArrayList) PlayletPlayFailedUtils.LIZLLL).add(c1680040tiB);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJLLI(Aweme aweme, Map<String, String> map) {
        String aid;
        int iLJJLIL;
        InterfaceC2264641Ddj interfaceC2264641Ddj;
        SeriesRefreshVM seriesRefreshVMLJLJI;
        MutableLiveData<Aweme> mutableLiveData;
        SeriesRefreshVM seriesRefreshVMLJLJI2;
        MutableLiveData<Aweme> mutableLiveData2;
        IFeedPlayerView feedPlayerView;
        Surface surface;
        if (aweme == null) {
            return;
        }
        Boolean boolValueOf = null;
        String aid2 = null;
        Integer numValueOf = null;
        boolValueOf = null;
        if (PlayletPlayFailedRefreshSettings.LIZ().LJIILL()) {
            C1692520u2J c1692520u2J = C1692520u2J.LIZIZ;
            if (!c1692520u2J.LJFF(aweme)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("replaceCurrentAweme[partially], ");
                sb.append(aweme.getAid());
                LJLL(StringBuilderCache.release(sb));
                LJLLJ(getCurrentAweme(), aweme);
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null) {
                    aid2 = currentAweme.getAid();
                }
                iAwemeServiceLJIJI.LJIILJJIL(getCurrentAweme(), aid2);
                IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                if (currentViewHolderP != null && (feedPlayerView = currentViewHolderP.getFeedPlayerView()) != null && (surface = feedPlayerView.getSurface()) != null) {
                    this.a.feedPlayerContext().LJIIJ().setSurface(surface);
                }
                Video video = aweme.getVideo();
                if (video != null) {
                    video.setSourceId(aweme.getAid());
                }
                if (!c1692520u2J.LJFF(aweme)) {
                    this.a.feedPlayerContext().LJIIJ().LLII(aweme.getVideo(), true);
                    this.a.feedPlayerContext().LJ().hidePlayIcon();
                }
                map.put("refresh_type", "partially_refresh");
                map.put("play_addr", String.valueOf(LJLIL()));
                C1691390u0U.LJ(aweme, this.a.getFeedParamP(), map);
                if (!Intrinsics.areEqual(getEventType(), "playlet") && (seriesRefreshVMLJLJI2 = LJLJI()) != null && (mutableLiveData2 = seriesRefreshVMLJLJI2.e) != null) {
                    mutableLiveData2.setValue(aweme);
                    return;
                }
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("replaceCurrentAweme[replace], ");
        sb2.append(aweme.getAid());
        LJLL(StringBuilderCache.release(sb2));
        String aid3 = aweme.getAid();
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 == null || (aid = currentAweme2.getAid()) == null) {
            aid = "";
        }
        if (TextUtils.equals(aid3, aid) && (iLJJLIL = LJJLIL()) >= 0) {
            if (getFragment() instanceof InterfaceC1972907hM) {
                ReplaceResult replaceResultLJIILJJIL = this.a.feedDataContext().LJIILJJIL("feed_refresh", aweme, iLJJLIL);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("IReplaceItemListener replaceItem success: ");
                if (replaceResultLJIILJJIL != null) {
                    numValueOf = Integer.valueOf(replaceResultLJIILJJIL.LIZ);
                }
                sb3.append(numValueOf);
                LJLL(StringBuilderCache.release(sb3));
            } else if (getFragment() instanceof InterfaceC1688750twE) {
                Fragment fragment = getFragment();
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ui.IDetailPageFragment");
                IBaseListFragmentPanel iBaseListFragmentPanelR2 = ((InterfaceC1688750twE) fragment).r2();
                if ((iBaseListFragmentPanelR2 instanceof InterfaceC2264641Ddj) && (interfaceC2264641Ddj = (InterfaceC2264641Ddj) iBaseListFragmentPanelR2) != null) {
                    boolValueOf = Boolean.valueOf(interfaceC2264641Ddj.R8(iLJJLIL, aweme));
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("replaceDetailItems success: ");
                sb4.append(boolValueOf);
                LJLL(StringBuilderCache.release(sb4));
            }
            AwemeService.LJIJI().LJIILJJIL(aweme, aweme.getAid());
            map.put("refresh_type", "replace");
            map.put("play_addr", String.valueOf(LJLIL()));
            C1691390u0U.LJ(aweme, this.a.getFeedParamP(), map);
            if (!Intrinsics.areEqual(getEventType(), "playlet") && (seriesRefreshVMLJLJI = LJLJI()) != null && (mutableLiveData = seriesRefreshVMLJLJI.e) != null) {
                mutableLiveData.setValue(aweme);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean checkCanPlay(Aweme aweme, int i) {
        String aid;
        String aid2;
        boolean z;
        String aid3;
        String aid4;
        String aid5;
        int iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCanPlay，aid[");
        String aid6 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append("]，currentAid[");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid2 = currentAweme.getAid();
        } else {
            aid2 = null;
        }
        sb.append(aid2);
        sb.append(']');
        LJLL(StringBuilderCache.release(sb));
        if (aweme == null) {
            z = this instanceof CastInnerPageControlComponent;
        } else {
            if (!PlayletPlayFailedRefreshSettings.LIZ().LJIIIZ() || !PlayletPlayFailedUtils.LIZIZ(aweme) || C1692520u2J.LIZIZ.LJ(aweme)) {
                return true;
            }
            if (!PlayletPlayFailedUtils.LIZLLL(aweme, "checkCanPlay")) {
                String aid7 = aweme.getAid();
                Aweme currentAweme2 = getCurrentAweme();
                if (currentAweme2 != null) {
                    aid3 = currentAweme2.getAid();
                } else {
                    aid3 = null;
                }
                String str = "";
                if (Intrinsics.areEqual(aid7, aid3) && (aid5 = aweme.getAid()) != null) {
                    Map<String, Integer> map = PlayletPlayFailedUtils.LIZ;
                    if (map.containsKey(aid5)) {
                        Integer num = (Integer) ((LinkedHashMap) map).get(aid5);
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (iIntValue < PlayletPlayFailedRefreshSettings.LIZ().LJIIJ()) {
                            map.put(aid5, Integer.valueOf(iIntValue + 1));
                        }
                    } else {
                        map.put(aid5, 1);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkCanPlay，当前数据过期 ");
                    sb2.append(aweme.getAid());
                    LJLL(StringBuilderCache.release(sb2));
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, "url_expired");
                    String aid8 = aweme.getAid();
                    if (aid8 != null) {
                        str = aid8;
                    }
                    pairArr[1] = TuplesKt.to("target_aid", str);
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    LJLJL(aweme, mapMutableMapOf);
                    C1691390u0U.LIZLLL(aweme, this.a.getFeedParamP(), mapMutableMapOf);
                    return false;
                }
                String aid9 = aweme.getAid();
                Aweme currentAweme3 = getCurrentAweme();
                if (currentAweme3 != null) {
                    aid6 = currentAweme3.getAid();
                }
                if (!Intrinsics.areEqual(aid9, aid6)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("checkCanPlay，准备预渲染的数据过期 ");
                    sb3.append(aweme.getAid());
                    LJLL(StringBuilderCache.release(sb3));
                    Pair[] pairArr2 = new Pair[3];
                    pairArr2[0] = TuplesKt.to(Scene.SCENE_SERVICE, "pre_render_url_expired");
                    String aid10 = aweme.getAid();
                    if (aid10 == null) {
                        aid10 = "";
                    }
                    pairArr2[1] = TuplesKt.to("target_aid", aid10);
                    Aweme currentAweme4 = getCurrentAweme();
                    if (currentAweme4 != null && (aid4 = currentAweme4.getAid()) != null) {
                        str = aid4;
                    }
                    pairArr2[2] = TuplesKt.to("current_aid", str);
                    C1691390u0U.LIZLLL(aweme, this.a.getFeedParamP(), MapsKt__MapsKt.mutableMapOf(pairArr2));
                    return false;
                }
            }
            z = this instanceof CastInnerPageControlComponent;
        }
        return !z;
    }
}
