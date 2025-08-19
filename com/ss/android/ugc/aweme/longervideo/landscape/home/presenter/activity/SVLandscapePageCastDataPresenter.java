package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C094B;
import X.C094F;
import X.C094H;
import X.C1671140tTp;
import X.C20848816bT;
import X.C2264901De9;
import X.C2264931DeC;
import X.C2311308uq;
import Y.AObjectS144S0100000_4;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.CastLongVideoPlusApi;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.CastLvEpisodeApi;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.lvideo.AwemeListResp;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastLongVideoAutoPlayOptExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.SVCastIconShowExperiment;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class SVLandscapePageCastDataPresenter extends LandscapeActivityBasePresenter {
    public final ICastService g;
    public final C094F h;
    public final ICastInnerService i;
    public final C094H j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final List<LandscapeFeedItem> f11104m;
    public String n;
    public final List<LandscapeFeedItem> o;
    public final List<LandscapeFeedItem> p;
    public boolean q;
    public final AObjectS144S0100000_4 r;

    public final void e0() {
        C20848816bT c20848816bTLIZ;
        C2264931DeC c2264931DeCLIZLLL;
        C20848816bT c20848816bTLIZ2;
        C2264931DeC c2264931DeCLJII;
        C094F c094f = this.h;
        if (c094f != null && (c2264931DeCLJII = c094f.LJII()) != null) {
            c2264931DeCLJII.setValue(null);
        }
        C094F c094f2 = this.h;
        if (c094f2 != null && (c20848816bTLIZ2 = c094f2.LIZ()) != null) {
            c20848816bTLIZ2.setValue(null);
        }
        C094F c094f3 = this.h;
        if (c094f3 != null && (c2264931DeCLIZLLL = c094f3.LIZLLL()) != null) {
            c2264931DeCLIZLLL.setValue(null);
        }
        C094F c094f4 = this.h;
        if (c094f4 != null && (c20848816bTLIZ = c094f4.LIZ()) != null) {
            c20848816bTLIZ.setValue(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C2264931DeC c2264931DeCLJIILLIIL;
        super.onUnBind();
        ((ArrayList) this.o).clear();
        ((ArrayList) this.f11104m).clear();
        C094F c094f = this.h;
        if (c094f != null && (c2264931DeCLJIILLIIL = c094f.LJIILLIIL()) != null) {
            c2264931DeCLJIILLIIL.removeObserver(this.r);
        }
        this.g.LIZ();
    }

    public SVLandscapePageCastDataPresenter() {
        ICastService.Companion companion = ICastService.LIZ;
        this.g = companion.getInstance();
        this.h = companion.getInstance().getViewModel();
        ICastInnerService.Companion companion2 = ICastInnerService.LIZ;
        this.i = companion2.getInstance();
        this.j = companion2.getInstance().LJIIIIZZ();
        this.f11104m = new ArrayList();
        this.n = "";
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.r = new AObjectS144S0100000_4(this, 148);
    }

    public final void b0() {
        Aweme aweme;
        String aid;
        ArrayList arrayList = new ArrayList();
        List<LandscapeFeedItem> listMl1 = V().ml1();
        if (listMl1 != null) {
            for (LandscapeFeedItem landscapeFeedItem : listMl1) {
                if (this.g.LJIILLIIL(landscapeFeedItem.getAweme()) && (aweme = landscapeFeedItem.getAweme()) != null && (aid = aweme.getAid()) != null) {
                    arrayList.add(aid);
                }
            }
        }
        this.g.LJIIJJI(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        C2264931DeC c2264931DeCLJIIL;
        String strRelease;
        Aweme aweme;
        C20848816bT c20848816bTLIZIZ;
        C20848816bT c20848816bTLIZ;
        C2264931DeC c2264931DeCLJIILLIIL;
        C094F c094f;
        C2264931DeC c2264931DeCLJIIL2;
        if (SVCastIconShowExperiment.LIZ() && SVCastIconShowExperiment.LIZJ(V().y1)) {
            U().o.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
            if (CastLongVideoAutoPlayOptExperiment.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(SVLandscapePageCastDataPresenter.class.getName());
                sb.append('@');
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                this.k = StringBuilderCache.release(sb);
            } else {
                LandscapeFeedItem landscapeFeedItem = V().A;
                if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && !aweme.isCopyRightLongVideo()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(SVLandscapePageCastDataPresenter.class.getName());
                    sb2.append('@');
                    sb2.append(Integer.toHexString(System.identityHashCode(this)));
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = "longVideo";
                }
                this.k = strRelease;
            }
            String str = this.k;
            if (str != null && (c094f = this.h) != null && (c2264931DeCLJIIL2 = c094f.LJIIL()) != null) {
                c2264931DeCLJIIL2.setValue(str);
            }
            C094F c094f2 = this.h;
            if (c094f2 != null && (c2264931DeCLJIILLIIL = c094f2.LJIILLIIL()) != null) {
                c2264931DeCLJIILLIIL.observeForever(this.r);
            }
            C094F c094f3 = this.h;
            if (c094f3 != null && (c20848816bTLIZ = c094f3.LIZ()) != null) {
                c20848816bTLIZ.observe(getQContext().lifecycleOwner(), new C094B(new ALambdaS888S0100000_4(this, 483)));
            }
            V().T.observe(getQContext().lifecycleOwner(), new C094B(new ALambdaS888S0100000_4(this, 484)));
            U().q.observe(getQContext().lifecycleOwner(), new C094B(new ALambdaS888S0100000_4(this, 485)));
            V().V0.observe(getQContext().lifecycleOwner(), new C094B(new ALambdaS888S0100000_4(this, 486)), true);
            V().V.observe(getQContext().lifecycleOwner(), new C094B(new ALambdaS888S0100000_4(this, 487)));
            C094H c094h = this.j;
            if (c094h != null && (c20848816bTLIZIZ = c094h.LIZIZ()) != null) {
                c20848816bTLIZIZ.observe(getQContext().lifecycleOwner(), new C094B(new ALambdaS888S0100000_4(this, 488)));
                return;
            }
            return;
        }
        C094F c094f4 = this.h;
        if (c094f4 != null && (c2264931DeCLJIIL = c094f4.LJIIL()) != null) {
            c2264931DeCLJIIL.setValue("");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0(Aweme aweme) {
        String aid;
        C2264931DeC c2264931DeCLJ;
        C2264931DeC c2264931DeCLIZLLL;
        C2264931DeC c2264931DeCLJII;
        C2264901De9 c2264901De9;
        Aweme aweme2;
        if (aweme != null) {
            C094F c094f = this.h;
            if (c094f != null && (c2264931DeCLJII = c094f.LJII()) != null && (c2264901De9 = (C2264901De9) c2264931DeCLJII.getValue()) != null && (aweme2 = c2264901De9.LIZ) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid, aweme.getAid())) {
                C2264901De9 c2264901De9LIZ = C1671140tTp.LIZ(aweme, new ALambdaS932S0100000_48(this, 261));
                C094F c094f2 = this.h;
                if (c094f2 != null && (c2264931DeCLIZLLL = c094f2.LIZLLL()) != null) {
                    c2264931DeCLIZLLL.setValue(this.k);
                }
                C094F c094f3 = this.h;
                if (c094f3 != null && (c2264931DeCLJ = c094f3.LJ()) != null) {
                    c2264931DeCLJ.setValue(c2264901De9LIZ);
                }
            }
        }
    }

    public final String c0(Aweme aweme) {
        String videoModelStrDirectly;
        String aid;
        String videoModelStrDirectly2;
        String strOptString;
        Video video;
        DashVideoInfo dashVideoInfo;
        Video video2;
        Video video3;
        DashVideoInfo dashVideoInfo2;
        String videoId;
        Video video4;
        String aid2 = null;
        if (aweme != null && (video4 = aweme.getVideo()) != null) {
            videoModelStrDirectly = video4.getVideoModelStrDirectly();
        } else {
            videoModelStrDirectly = null;
        }
        if (videoModelStrDirectly == null) {
            if (aweme != null && (video3 = aweme.getVideo()) != null && (dashVideoInfo2 = video3.getDashVideoInfo()) != null && (videoId = dashVideoInfo2.getVideoId()) != null) {
                return videoId;
            }
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            if (aid2 == null) {
                return "";
            }
            return aid2;
        }
        try {
            if (aweme != null && (video2 = aweme.getVideo()) != null) {
                videoModelStrDirectly2 = video2.getVideoModelStrDirectly();
            } else {
                videoModelStrDirectly2 = null;
            }
            Intrinsics.checkNotNull(videoModelStrDirectly2);
            strOptString = new JSONObject(videoModelStrDirectly2).optString("video_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.pre.act.svl", "glonviid", "java/lang/Exception", ProfileManager.VERSION);
            if (aweme != null && (aid = aweme.getAid()) != null) {
                return aid;
            }
        }
        if (strOptString == null) {
            if (aweme != null && (video = aweme.getVideo()) != null && (dashVideoInfo = video.getDashVideoInfo()) != null) {
                strOptString = dashVideoInfo.getVideoId();
            } else {
                strOptString = null;
            }
            if (strOptString == null) {
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                if (aid2 == null) {
                    return "";
                }
                return aid2;
            }
        }
        return strOptString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(final String str) {
        boolean z;
        T tMl1;
        C2264931DeC c2264931DeCLJII;
        C2264901De9 c2264901De9;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str2;
        Aweme aweme2;
        LVideoBriefStruct lVideoBriefStruct2;
        EpisodeInfoStructNew episodeInfoStructNew;
        Integer numValueOf;
        C094F c094f;
        C2264931DeC c2264931DeCLJII2;
        C2264901De9 c2264901De92;
        Aweme aweme3;
        if (str == null) {
            return;
        }
        this.n = str;
        int iIntValue = 0;
        this.q = false;
        if (CastLongVideoAutoPlayOptExperiment.LIZ() && (c094f = this.h) != null && (c2264931DeCLJII2 = c094f.LJII()) != null && (c2264901De92 = (C2264901De9) c2264931DeCLJII2.getValue()) != null && (aweme3 = c2264901De92.LIZ) != null && aweme3.isCopyRightLongVideo()) {
            z = true;
        } else {
            z = false;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (this.l && !Intrinsics.areEqual(V().r4.getValue(), Boolean.TRUE)) {
            tMl1 = this.f11104m;
        } else {
            tMl1 = V().ml1();
        }
        objectRef.element = tMl1;
        if (z) {
            List<LandscapeFeedItem> list = this.p;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(str, c0(((LandscapeFeedItem) it.next()).getAweme()))) {
                        if (i != -1 && i != CollectionsKt__CollectionsKt.getLastIndex(list)) {
                            List<LandscapeFeedItem> list2 = this.p;
                            if (list2 != null) {
                                k0(str, TypeIntrinsics.asMutableList(list2));
                                return;
                            }
                            return;
                        }
                    } else {
                        i++;
                    }
                }
            }
            C094F c094f2 = this.h;
            if (c094f2 == null || (c2264931DeCLJII = c094f2.LJII()) == null || (c2264901De9 = (C2264901De9) c2264931DeCLJII.getValue()) == null || (aweme = c2264901De9.LIZ) == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str2 = albumInfoStruct.albumId) == null) {
                return;
            }
            C2264901De9 c2264901De93 = (C2264901De9) this.h.LJII().getValue();
            if (c2264901De93 != null && (aweme2 = c2264901De93.LIZ) != null && (lVideoBriefStruct2 = aweme2.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) != null && (numValueOf = Integer.valueOf(episodeInfoStructNew.rank)) != null && numValueOf.intValue() > 0) {
                iIntValue = numValueOf.intValue() - 1;
            }
            CastLongVideoPlusApi castLongVideoPlusApi = (CastLongVideoPlusApi) CastLvEpisodeApi.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(castLongVideoPlusApi, "<get-castLongVideoPlusApi>(...)");
            castLongVideoPlusApi.queryAwemeList(str2, "", iIntValue, 10).enqueue(new Callback<AwemeListResp>() { // from class: X.094M
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<AwemeListResp> call, Throwable t2) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    this.a.m0(str, TypeIntrinsics.asMutableList(objectRef.element));
                }

                /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Object, java.util.List<com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem>] */
                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<AwemeListResp> call, SsResponse<AwemeListResp> response) {
                    List<LandscapeFeedItem> list3;
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    List<Aweme> awemeList = response.body().getAwemeList();
                    List<LandscapeFeedItem> list4 = this.a.p;
                    if (list4 != null) {
                        ((ArrayList) list4).clear();
                    }
                    if (awemeList != null && (!awemeList.isEmpty())) {
                        if (awemeList.size() != 1 || ((list3 = objectRef.element) != null && list3.size() == 1)) {
                            for (Aweme aweme4 : awemeList) {
                                List<LandscapeFeedItem> list5 = this.a.p;
                                if (list5 != null) {
                                    LandscapeFeedItem landscapeFeedItem = new LandscapeFeedItem();
                                    landscapeFeedItem.setAweme(aweme4);
                                    ((ArrayList) list5).add(landscapeFeedItem);
                                }
                            }
                            Ref.ObjectRef<List<LandscapeFeedItem>> objectRef2 = objectRef;
                            ?? r0 = this.a.p;
                            objectRef2.element = r0;
                            this.a.k0(str, TypeIntrinsics.asMutableList(r0));
                            return;
                        }
                        this.a.m0(str, TypeIntrinsics.asMutableList(objectRef.element));
                        return;
                    }
                    this.a.m0(str, TypeIntrinsics.asMutableList(objectRef.element));
                }
            });
            return;
        }
        m0(str, TypeIntrinsics.asMutableList(tMl1));
    }

    public final void k0(String str, List list) {
        C2264931DeC c2264931DeCLJIILIIL;
        C2264931DeC c2264931DeCLJIILIIL2;
        this.q = true;
        C094F c094f = this.h;
        if (c094f != null && (c2264931DeCLJIILIIL2 = c094f.LJIILIIL()) != null && Intrinsics.areEqual(c2264931DeCLJIILIIL2.getValue(), Boolean.FALSE)) {
            this.h.LJIIJJI().setValue(Boolean.TRUE);
        }
        C094F c094f2 = this.h;
        if (c094f2 != null && (c2264931DeCLJIILIIL = c094f2.LJIILIIL()) != null) {
            c2264931DeCLJIILIIL.setValue(Boolean.TRUE);
        }
        n0(str, list, true);
    }

    public final void m0(String str, List list) {
        C2264931DeC c2264931DeCLJIILIIL;
        C2264931DeC c2264931DeCLJIILIIL2;
        C094F c094f = this.h;
        if (c094f != null && (c2264931DeCLJIILIIL2 = c094f.LJIILIIL()) != null && Intrinsics.areEqual(c2264931DeCLJIILIIL2.getValue(), Boolean.TRUE)) {
            this.h.LJIIJJI().setValue(Boolean.TRUE);
        }
        C094F c094f2 = this.h;
        if (c094f2 != null && (c2264931DeCLJIILIIL = c094f2.LJIILIIL()) != null) {
            c2264931DeCLJIILIIL.setValue(Boolean.FALSE);
        }
        n0(str, list, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(String str, List list) {
        String str2;
        Object next;
        C2264931DeC c2264931DeCLJII;
        C2264901De9 c2264901De9;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        C2264931DeC c2264931DeCLJIJJ;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            str2 = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(str, ((EpisodeInfoStructNew) next).episodeId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) list, next) + 1;
        if (iIndexOf > 0 && iIndexOf < list.size()) {
            if (iIndexOf < list.size()) {
                C094F c094f = this.h;
                if (c094f != null && (c2264931DeCLJIJJ = c094f.LJIJJ()) != null) {
                    c2264931DeCLJIJJ.setValue(Boolean.TRUE);
                }
                MutableLiveData<C2311308uq> mutableLiveData = V().E;
                C2311308uq c2311308uq = new C2311308uq();
                c2311308uq.LIZIZ = ((EpisodeInfoStructNew) list.get(iIndexOf)).episodeId;
                C094F c094f2 = this.h;
                if (c094f2 != null && (c2264931DeCLJII = c094f2.LJII()) != null && (c2264901De9 = (C2264901De9) c2264931DeCLJII.getValue()) != null && (aweme = c2264901De9.LIZ) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                    str2 = albumInfoStruct.albumId;
                }
                c2311308uq.LIZ = str2;
                c2311308uq.LIZJ = true;
                mutableLiveData.setValue(c2311308uq);
                return;
            }
            return;
        }
        e0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n0(java.lang.String r11, java.util.List r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 767
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.SVLandscapePageCastDataPresenter.n0(java.lang.String, java.util.List, boolean):void");
    }
}
