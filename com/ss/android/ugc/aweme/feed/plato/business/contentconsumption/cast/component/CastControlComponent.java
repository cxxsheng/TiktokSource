package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.component;

import X.C094F;
import X.C094Q;
import X.C1671140tTp;
import X.C1D7C;
import X.C20848816bT;
import X.C2264901De9;
import X.C2264931DeC;
import X.C23542094f;
import X.C23543094g;
import X.InterfaceC1659530tB6;
import X.InterfaceC23545094i;
import Y.AObjectS144S0100000_4;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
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
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.component.CastControlComponent;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.share.viewmodel.FeedPanelStateViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class CastControlComponent extends AbsFeedComponent {
    public final Lazy j;
    public final ICastService k;
    public final C094F l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC23545094i f9938m;
    public String n;
    public boolean o;
    public List<Aweme> p;
    public boolean q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS144S0100000_4 f9939t;
    public boolean u;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CastControlComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        super.onPause();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        C2264931DeC c2264931DeCLJIILLIIL;
        C094F c094f = this.l;
        if (c094f != null && (c2264931DeCLJIILLIIL = c094f.LJIILLIIL()) != null) {
            c2264931DeCLJIILLIIL.removeObserver(this.f9939t);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStart() {
        C2264931DeC c2264931DeCLJIIL;
        C094F c094f = this.l;
        if (c094f != null && (c2264931DeCLJIIL = c094f.LJIIL()) != null) {
            c2264931DeCLJIIL.setValue(this.n);
        }
    }

    public final void LJJZ() {
        String aid;
        ArrayList arrayList = new ArrayList();
        for (Aweme aweme : this.a.feedDataContext().v3()) {
            if (this.k.LJIILLIIL(aweme) && (aid = aweme.getAid()) != null) {
                arrayList.add(aid);
            }
        }
        this.k.LJIIJJI(arrayList);
    }

    public final boolean LJLIL() {
        C20848816bT c20848816bTLJIIIZ;
        DialogShowingManager dialogShowingManager = (DialogShowingManager) this.j.getValue();
        if (dialogShowingManager != null && dialogShowingManager.isAnyDialogShowing(true)) {
            return true;
        }
        C094F c094f = this.l;
        if (c094f != null && (c20848816bTLJIIIZ = c094f.LJIIIZ()) != null && Intrinsics.areEqual(c20848816bTLJIIIZ.getValue(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        C2264931DeC c2264931DeCLJIILL;
        C2264931DeC c2264931DeCLJIIL;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        if (currentItem == null || (lVideoBriefStruct = currentItem.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.albumId) == null || !Intrinsics.areEqual(str, this.s)) {
            this.r = false;
            C094F c094f = this.l;
            if (c094f != null && (c2264931DeCLJIILL = c094f.LJIILL()) != null) {
                c2264931DeCLJIILL.setValue(0);
            }
        }
        C094F c094f2 = this.l;
        if (c094f2 != null && (c2264931DeCLJIIL = c094f2.LJIIL()) != null) {
            c2264931DeCLJIIL.setValue(this.n);
        }
        LJLJI(getCurrentAweme(), true);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        if (C1D7C.LJ()) {
            LJLJI(this.a.feedDataContext().getItem(i), false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastControlComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 179));
        ICastService.Companion companion = ICastService.LIZ;
        this.k = companion.getInstance();
        this.l = companion.getInstance().getViewModel();
        this.f9939t = new AObjectS144S0100000_4(this, 50);
    }

    public final String LJL(Aweme aweme) {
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.cas.com3.cas19", "glonviid", "java/lang/Exception", ProfileManager.VERSION);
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
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleResumeP(X.C1690660tzJ r6) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.component.CastControlComponent.handleResumeP(X.0tzJ):void");
    }

    public final void LJLJJLL(String str, List list) {
        C2264931DeC c2264931DeCLJIILIIL;
        C2264931DeC c2264931DeCLJIILIIL2;
        this.q = true;
        C094F c094f = this.l;
        if (c094f != null && (c2264931DeCLJIILIIL2 = c094f.LJIILIIL()) != null && Intrinsics.areEqual(c2264931DeCLJIILIIL2.getValue(), Boolean.FALSE)) {
            this.l.LJIIJJI().setValue(Boolean.TRUE);
        }
        C094F c094f2 = this.l;
        if (c094f2 != null && (c2264931DeCLJIILIIL = c094f2.LJIILIIL()) != null) {
            c2264931DeCLJIILIIL.setValue(Boolean.TRUE);
        }
        LJLLI(str, list);
    }

    public final void LJLJL(String str, List list) {
        C2264931DeC c2264931DeCLJIILIIL;
        C2264931DeC c2264931DeCLJIILIIL2;
        C094F c094f = this.l;
        if (c094f != null && (c2264931DeCLJIILIIL2 = c094f.LJIILIIL()) != null && Intrinsics.areEqual(c2264931DeCLJIILIIL2.getValue(), Boolean.TRUE)) {
            this.l.LJIIJJI().setValue(Boolean.TRUE);
        }
        C094F c094f2 = this.l;
        if (c094f2 != null && (c2264931DeCLJIILIIL = c094f2.LJIILIIL()) != null) {
            c2264931DeCLJIILIIL.setValue(Boolean.FALSE);
        }
        LJLLI(str, list);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Object value;
        String aid;
        C2264931DeC c2264931DeCLJIIZILJ;
        C2264931DeC c2264931DeCLJIIL;
        C2264931DeC c2264931DeCLIZLLL;
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        C094F c094f = this.l;
        Object value2 = null;
        if (c094f != null && (c2264931DeCLIZLLL = c094f.LIZLLL()) != null) {
            value = c2264931DeCLIZLLL.getValue();
        } else {
            value = null;
        }
        if (!Intrinsics.areEqual(value, this.n)) {
            C094F c094f2 = this.l;
            if (c094f2 != null && (c2264931DeCLJIIZILJ = c094f2.LJIIZILJ()) != null && Intrinsics.areEqual(c2264931DeCLJIIZILJ.getValue(), Boolean.TRUE)) {
                C094F c094f3 = this.l;
                if (c094f3 != null && (c2264931DeCLJIIL = c094f3.LJIIL()) != null) {
                    value2 = c2264931DeCLJIIL.getValue();
                }
                if (!Intrinsics.areEqual(value2, this.n)) {
                    return;
                }
            } else {
                return;
            }
        }
        for (Aweme aweme : list) {
            if (this.k.LJIILLIIL(aweme) && (aid = aweme.getAid()) != null) {
                arrayList.add(aid);
            }
        }
        this.k.LJIIJJI(arrayList);
    }

    public final void LJLJI(Aweme aweme, boolean z) {
        Fragment fragmentP;
        C2264931DeC c2264931DeCLJIIJJI;
        C2264931DeC c2264931DeCLIZJ;
        C094F c094f;
        C2264931DeC c2264931DeCLIZJ2;
        C2264931DeC c2264931DeCLJI;
        if (aweme != null && (fragmentP = this.a.getFragmentP()) != null) {
            C2264901De9 c2264901De9LIZ = C1671140tTp.LIZ(aweme, new ALambdaS270S0300000_48(fragmentP, this, aweme, 3));
            C094F c094f2 = this.l;
            if (c094f2 != null && (c2264931DeCLJI = c094f2.LJI()) != null) {
                c2264931DeCLJI.setValue(c2264901De9LIZ);
            }
            boolean z2 = false;
            if (z && (c094f = this.l) != null && (c2264931DeCLIZJ2 = c094f.LIZJ()) != null && Intrinsics.areEqual(c2264931DeCLIZJ2.getValue(), Boolean.TRUE) && Intrinsics.areEqual(this.l.LJIJJ().getValue(), Boolean.TRUE)) {
                z2 = true;
            }
            this.k.LIZLLL(c2264901De9LIZ);
            if (z2) {
                C094F c094f3 = this.l;
                if (c094f3 != null && (c2264931DeCLIZJ = c094f3.LIZJ()) != null) {
                    c2264931DeCLIZJ.setValue(Boolean.FALSE);
                }
                C094F c094f4 = this.l;
                if (c094f4 != null && (c2264931DeCLJIIJJI = c094f4.LJIIJJI()) != null) {
                    c2264931DeCLJIIJJI.setValue(Boolean.TRUE);
                }
                this.k.LJIIZILJ(c2264901De9LIZ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLZIJ(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r6, boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = "list"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.094F r0 = r5.l
            r2 = 0
            if (r0 == 0) goto L71
            X.1DeC r0 = r0.LIZLLL()
            if (r0 == 0) goto L71
            java.lang.Object r1 = r0.getValue()
        L14:
            java.lang.String r0 = r5.n
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L48
            X.094F r0 = r5.l
            if (r0 == 0) goto L78
            X.1DeC r0 = r0.LJIIZILJ()
            if (r0 == 0) goto L78
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L78
            X.094F r0 = r5.l
            if (r0 == 0) goto L6f
            X.1DeC r0 = r0.LJIIL()
            if (r0 == 0) goto L6f
            java.lang.Object r1 = r0.getValue()
        L40:
            java.lang.String r0 = r5.n
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L78
        L48:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r6.iterator()
        L51:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r1 = r3.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            com.ss.android.ugc.aweme.projectscreen_api.api.ICastService r0 = r5.k
            boolean r0 = r0.LJIILLIIL(r1)
            if (r0 == 0) goto L51
            java.lang.String r0 = r1.getAid()
            if (r0 == 0) goto L51
            r4.add(r0)
            goto L51
        L6f:
            r1 = r2
            goto L40
        L71:
            r1 = r2
            goto L14
        L73:
            com.ss.android.ugc.aweme.projectscreen_api.api.ICastService r0 = r5.k
            r0.LJIIJJI(r4)
        L78:
            X.094F r0 = r5.l
            if (r0 == 0) goto L8f
            X.1DeC r0 = r0.LIZLLL()
            if (r0 == 0) goto L8f
            java.lang.Object r1 = r0.getValue()
        L86:
            java.lang.String r0 = r5.n
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L91
            return
        L8f:
            r1 = r2
            goto L86
        L91:
            X.094F r0 = r5.l
            if (r0 == 0) goto Ld4
            X.1DeC r0 = r0.LJII()
            if (r0 == 0) goto Ld4
            java.lang.Object r0 = r0.getValue()
            X.1De9 r0 = (X.C2264901De9) r0
            if (r0 == 0) goto Ld4
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZ
            if (r0 == 0) goto Ld4
            boolean r1 = r0.isCopyRightLongVideo()
            r0 = 1
            if (r1 != r0) goto Ld4
            X.094F r0 = r5.l
            if (r0 == 0) goto Lc2
            X.1DeC r0 = r0.LJII()
            if (r0 == 0) goto Lc2
            java.lang.Object r0 = r0.getValue()
            X.1De9 r0 = (X.C2264901De9) r0
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.LIZ
        Lc2:
            java.lang.String r2 = r5.LJL(r2)
        Lc6:
            X.094F r0 = r5.l
            if (r0 == 0) goto Ld3
            X.1DeC r0 = r0.LJIILLIIL()
            if (r0 == 0) goto Ld3
            r0.setValue(r2)
        Ld3:
            return
        Ld4:
            X.094F r0 = r5.l
            if (r0 == 0) goto Lc6
            X.1DeC r0 = r0.LJII()
            if (r0 == 0) goto Lc6
            java.lang.Object r0 = r0.getValue()
            X.1De9 r0 = (X.C2264901De9) r0
            if (r0 == 0) goto Lc6
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZ
            if (r0 == 0) goto Lc6
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto Lc6
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = r0.getPlayAddr()
            if (r0 == 0) goto Lc6
            java.lang.String r2 = r0.getOriginUri()
            goto Lc6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.component.CastControlComponent.LJJJLZIJ(java.util.List, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJLL(String str, List list) {
        String originUri;
        String aid;
        String aid2;
        String originUri2;
        C2264931DeC c2264931DeCLJ;
        C2264931DeC c2264931DeCLIZLLL;
        C2264931DeC c2264931DeCLJII;
        C2264901De9 c2264901De9;
        Aweme aweme;
        Aweme aweme2;
        Object value;
        C094F c094f;
        C2264931DeC c2264931DeCLJIJJ;
        C20848816bT c20848816bTLIZ;
        Integer num;
        C2264931DeC c2264931DeCLJIIL;
        C2264931DeC c2264931DeCLJII2;
        C2264901De9 c2264901De92;
        C2264931DeC c2264931DeCLJII3;
        C2264901De9 c2264901De93;
        Aweme aweme3;
        Video video;
        VideoUrlModel playAddr;
        C2264931DeC c2264931DeCLJII4;
        C2264901De9 c2264901De94;
        Aweme aweme4;
        C2264931DeC c2264931DeCLJI;
        C2264901De9 c2264901De95;
        Aweme aweme5;
        Video video2;
        VideoUrlModel playAddr2;
        if (list != null && !list.isEmpty()) {
            LJJZ();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Aweme aweme6 = (Aweme) list.get(i);
                String aid3 = null;
                if (aweme6 != null && (video2 = aweme6.getVideo()) != null && (playAddr2 = video2.getPlayAddr()) != null) {
                    originUri = playAddr2.getOriginUri();
                } else {
                    originUri = null;
                }
                if (Intrinsics.areEqual(originUri, str) || Intrinsics.areEqual(LJL((Aweme) list.get(i)), str)) {
                    C094F c094f2 = this.l;
                    if (c094f2 != null && (c2264931DeCLJI = c094f2.LJI()) != null && (c2264901De95 = (C2264901De9) c2264931DeCLJI.getValue()) != null && (aweme5 = c2264901De95.LIZ) != null) {
                        aid = aweme5.getAid();
                    } else {
                        aid = null;
                    }
                    C094F c094f3 = this.l;
                    if (c094f3 != null && (c2264931DeCLJII4 = c094f3.LJII()) != null && (c2264901De94 = (C2264901De9) c2264931DeCLJII4.getValue()) != null && (aweme4 = c2264901De94.LIZ) != null) {
                        aid2 = aweme4.getAid();
                    } else {
                        aid2 = null;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(aid, aid2);
                    C094F c094f4 = this.l;
                    if (c094f4 != null && (c2264931DeCLJII3 = c094f4.LJII()) != null && (c2264901De93 = (C2264901De9) c2264931DeCLJII3.getValue()) != null && (aweme3 = c2264901De93.LIZ) != null && (video = aweme3.getVideo()) != null && (playAddr = video.getPlayAddr()) != null) {
                        originUri2 = playAddr.getOriginUri();
                    } else {
                        originUri2 = null;
                    }
                    if (!Intrinsics.areEqual(str, originUri2)) {
                        C094F c094f5 = this.l;
                        if (c094f5 != null && (c2264931DeCLJII2 = c094f5.LJII()) != null && (c2264901De92 = (C2264901De9) c2264931DeCLJII2.getValue()) != null) {
                            aweme2 = c2264901De92.LIZ;
                        } else {
                            aweme2 = null;
                        }
                        if (!Intrinsics.areEqual(str, LJL(aweme2))) {
                            C094F c094f6 = this.l;
                            if (c094f6 != null && (c2264931DeCLJIIL = c094f6.LJIIL()) != null) {
                                value = c2264931DeCLJIIL.getValue();
                            } else {
                                value = null;
                            }
                            if (Intrinsics.areEqual(value, this.n) && (((c094f = this.l) == null || (c20848816bTLIZ = c094f.LIZ()) == null || (num = (Integer) c20848816bTLIZ.getValue()) == null || num.intValue() != 4) && zAreEqual && !LJLIL() && !ActivityStack.isAppBackGround())) {
                                C094F c094f7 = this.l;
                                if (c094f7 != null && (c2264931DeCLJIJJ = c094f7.LJIJJ()) != null) {
                                    c2264931DeCLJIJJ.setValue(Boolean.TRUE);
                                }
                                if (this.q) {
                                    LJLJI((Aweme) list.get(i), false);
                                    this.a.feedDataContext().LJFF("none", (Aweme) list.get(i), this.a.feedDataContext().getCurrentPosition());
                                    return;
                                } else {
                                    this.a.feedViewPagerContext().LJIILJJIL(i);
                                    return;
                                }
                            }
                        }
                    }
                    Aweme aweme7 = (Aweme) list.get(i);
                    Intrinsics.checkNotNullParameter(aweme7, "aweme");
                    C094F c094f8 = this.l;
                    if (c094f8 != null && (c2264931DeCLJII = c094f8.LJII()) != null && (c2264901De9 = (C2264901De9) c2264931DeCLJII.getValue()) != null && (aweme = c2264901De9.LIZ) != null) {
                        aid3 = aweme.getAid();
                    }
                    if (!Intrinsics.areEqual(aid3, aweme7.getAid())) {
                        C2264901De9 c2264901De9LIZ = C1671140tTp.LIZ(aweme7, new ALambdaS520S0200000_48(this, aweme7, 28));
                        C094F c094f9 = this.l;
                        if (c094f9 != null && (c2264931DeCLIZLLL = c094f9.LIZLLL()) != null) {
                            c2264931DeCLIZLLL.setValue(this.n);
                        }
                        C094F c094f10 = this.l;
                        if (c094f10 != null && (c2264931DeCLJ = c094f10.LJ()) != null) {
                            c2264931DeCLJ.setValue(c2264901De9LIZ);
                        }
                        LJLJI(getCurrentAweme(), false);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLI(java.lang.String r9, java.util.List r10) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.component.CastControlComponent.LJLLI(java.lang.String, java.util.List):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C20848816bT c20848816bTLJIIIZ;
        C2264931DeC c2264931DeCLJIILLIIL;
        C2264931DeC c2264931DeCLJII;
        C2264931DeC c2264931DeCLJIIZILJ;
        C20848816bT c20848816bTLIZ;
        C2264931DeC c2264931DeCLJIJ;
        C2264931DeC c2264931DeCLIZJ;
        C20848816bT c20848816bTLIZIZ;
        C2264931DeC c2264931DeCLJIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(CastControlComponent.class.getName());
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        this.n = StringBuilderCache.release(sb);
        C094F c094f = this.l;
        if (c094f != null && (c2264931DeCLJIIL = c094f.LJIIL()) != null) {
            c2264931DeCLJIIL.setValue(this.n);
        }
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP == null) {
            return;
        }
        ViewModelProviders.of(LJJLIIJ()).get(FeedPanelStateViewModel.class);
        this.a.feedPlayerContext().observer(fragmentP, new FeedPlayContextObserver() { // from class: X.0mO7
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.FLAG_RenderFirstFrame;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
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
            public final void LI(FeedPausePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam param) {
                Object value;
                C094F c094f2;
                C20848816bT c20848816bTLIZIZ2;
                C2264931DeC c2264931DeCLJIIL2;
                Intrinsics.checkNotNullParameter(param, "param");
                C094F c094f3 = this.a.l;
                String aid = null;
                if (c094f3 != null && (c2264931DeCLJIIL2 = c094f3.LJIIL()) != null) {
                    value = c2264931DeCLJIIL2.getValue();
                } else {
                    value = null;
                }
                if (!Intrinsics.areEqual(value, this.a.n)) {
                    return;
                }
                CastControlComponent castControlComponent = this.a;
                ICastService iCastService = castControlComponent.k;
                Aweme currentItem = castControlComponent.a.feedDataContext().getCurrentItem();
                if (currentItem != null) {
                    aid = currentItem.getAid();
                }
                if (iCastService.LJIIL(aid) || ((c094f2 = this.a.l) != null && (c20848816bTLIZIZ2 = c094f2.LIZIZ()) != null && Intrinsics.areEqual(c20848816bTLIZIZ2.getValue(), Boolean.TRUE))) {
                    this.a.a.feedPlayerContext().LJJIJIL(this.a.a.feedDataContext().getCurrentItem(), false);
                } else {
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                String aid;
                C094F c094f2;
                C20848816bT c20848816bTLIZIZ2;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                CastControlComponent castControlComponent = this.a;
                ICastService iCastService = castControlComponent.k;
                Aweme currentItem = castControlComponent.a.feedDataContext().getCurrentItem();
                if (currentItem != null) {
                    aid = currentItem.getAid();
                } else {
                    aid = null;
                }
                if (!iCastService.LJIIL(aid) && (((c094f2 = this.a.l) == null || (c20848816bTLIZIZ2 = c094f2.LIZIZ()) == null || !Intrinsics.areEqual(c20848816bTLIZIZ2.getValue(), Boolean.TRUE)) && !this.a.o)) {
                    return;
                }
                CastControlComponent castControlComponent2 = this.a;
                castControlComponent2.u = true;
                castControlComponent2.o = false;
                castControlComponent2.a.feedPlayerContext().LJJIJIL(this.a.a.feedDataContext().getCurrentItem(), false);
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
        C094F c094f2 = this.l;
        if (c094f2 != null && (c20848816bTLIZIZ = c094f2.LIZIZ()) != null) {
            c20848816bTLIZIZ.observe(fragmentP, new C094Q(new ALambdaS888S0100000_4(this, 212)));
        }
        C094F c094f3 = this.l;
        if (c094f3 != null && (c2264931DeCLIZJ = c094f3.LIZJ()) != null) {
            c2264931DeCLIZJ.observe(fragmentP, new C094Q(new ALambdaS888S0100000_4(this, 213)));
        }
        C094F c094f4 = this.l;
        if (c094f4 != null && (c2264931DeCLJIJ = c094f4.LJIJ()) != null) {
            c2264931DeCLJIJ.observe(fragmentP, new C094Q(new ALambdaS888S0100000_4(this, 214)));
        }
        C094F c094f5 = this.l;
        if (c094f5 != null && (c20848816bTLIZ = c094f5.LIZ()) != null) {
            c20848816bTLIZ.observe(fragmentP, new C094Q(new ALambdaS477S0200000_4(this, fragmentP, 28)));
        }
        C23543094g c23543094g = C23542094f.b;
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        c23543094g.getClass();
        C23543094g.LIZ(fragmentActivityLJJLIIJ).a.observe(fragmentP, new C094Q(new ALambdaS888S0100000_4(this, 215)));
        C094F c094f6 = this.l;
        if (c094f6 != null && (c2264931DeCLJIIZILJ = c094f6.LJIIZILJ()) != null) {
            c2264931DeCLJIIZILJ.observe(fragmentP, new C094Q(new ALambdaS888S0100000_4(this, 216)));
        }
        C094F c094f7 = this.l;
        if (c094f7 != null && (c2264931DeCLJII = c094f7.LJII()) != null) {
            c2264931DeCLJII.observe(fragmentP, new C094Q(new ALambdaS888S0100000_4(this, 217)));
        }
        C094F c094f8 = this.l;
        if (c094f8 != null && (c2264931DeCLJIILLIIL = c094f8.LJIILLIIL()) != null) {
            c2264931DeCLJIILLIIL.observeForever(this.f9939t);
        }
        C094F c094f9 = this.l;
        if (c094f9 != null && (c20848816bTLJIIIZ = c094f9.LJIIIZ()) != null) {
            c20848816bTLJIIIZ.observe(fragmentP, new C094Q(new ALambdaS888S0100000_4(this, 218)));
        }
    }
}
