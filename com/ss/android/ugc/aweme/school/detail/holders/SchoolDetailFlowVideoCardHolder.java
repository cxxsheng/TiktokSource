package com.ss.android.ugc.aweme.school.detail.holders;

import X.AbstractC868850Xw0;
import X.C0YWI;
import X.C10838045p;
import X.C1326650kWC;
import X.C1326670kWE;
import X.C1326850kWW;
import X.C1972707hK;
import X.C2227308hI;
import X.C858850Xfs;
import X.C860380XiL;
import X.C871210Xzo;
import X.C871930Y2i;
import X.C882420Ycn;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.flowfeed.view.MusicTimeView;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowVideoCardHolder;
import com.ss.android.ugc.aweme.school.detail.util.SchoolMobCheckPointHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes15.dex */
public final class SchoolDetailFlowVideoCardHolder extends SchoolDetailFlowCommonHolder {
    public ImageView A;
    public final PublishSubject<Integer> B;
    public MusicTimeView C;
    public final int D;
    public final float E;
    public final int F;
    public final String G;
    public boolean H;
    public final PlayStatusHelper I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11982J;
    public final C0YWI K;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public ViewGroup x;
    public ImageView y;
    public ImageView z;

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onPause() {
        super.onPause();
        this.H = true;
    }

    public final SmartImageView getCoverView() {
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder
    public final View j2() {
        Object value = this.u.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final IPlayerManager r2() {
        return (IPlayerManager) this.f11982J.getValue();
    }

    public final C1326650kWC s2() {
        return (C1326650kWC) this.v.getValue();
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onCreate() {
        super.onCreate();
        C1326650kWC c1326650kWCS2 = s2();
        FeedParam feedParam = new FeedParam();
        feedParam.setEventType("school_detail");
        c1326650kWCS2.getClass();
        c1326650kWCS2.a = feedParam;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewDetachedFromWindow() {
        super.onViewDetachedFromWindow();
        C1326650kWC c1326650kWCS2 = s2();
        C0YWI c0ywi = this.K;
        if (c0ywi == null) {
            c1326650kWCS2.getClass();
        } else {
            if (!c1326650kWCS2.b.contains(c0ywi)) {
                return;
            }
            c1326650kWCS2.b.remove(c0ywi);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean l2() {
        /*
            r2 = this;
            X.0kWC r0 = r2.s2()
            X.0YbJ r0 = r0.c
            if (r0 == 0) goto L23
            X.0kWE r0 = r0.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = X.C1326850kWW.LIZ
            if (r0 == 0) goto L23
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IPlayState r0 = r0.getPlayState()
            if (r0 == 0) goto L23
            boolean r1 = r0.isPlaying()
            r0 = 1
            if (r1 != r0) goto L23
        L1e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L23:
            r0 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowVideoCardHolder.l2():java.lang.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewAttachedToWindow() {
        super.onViewAttachedToWindow();
        C1326650kWC c1326650kWCS2 = s2();
        C0YWI c0ywi = this.K;
        if (c0ywi == null) {
            c1326650kWCS2.getClass();
        } else if (!c1326650kWCS2.b.contains(c0ywi)) {
            c1326650kWCS2.b.add(c0ywi);
        }
        if (getCoverView().getVisibility() == 8) {
            getCoverView().setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder
    public final void stopPlay() {
        s2().LJ();
        k2().LIZ = 0;
        LJJLJLI(this.F);
        LLJJIJIIJIL(new C871930Y2i(12, r2().getDuration(), r2().getCurrentPosition()));
        SchoolMobCheckPointHelper.LIZIZ();
        this.H = true;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0YWI] */
    public SchoolDetailFlowVideoCardHolder() {
        super(R.layout.__res_0x7f0d459d);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 811));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 813));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 810));
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.B = publishSubjectCreate;
        this.D = 359;
        this.E = 0.5f;
        this.F = 1;
        this.G = "school_detail";
        this.I = new PlayStatusHelper();
        this.f11982J = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 812));
        this.K = new AbstractC868850Xw0() { // from class: X.0YWI
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompletedFirstTime(String str) {
                this.a.u2("video_play_finish");
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(MediaError mediaError) {
                SchoolDetailFlowVideoCardHolder schoolDetailFlowVideoCardHolder = this.a;
                schoolDetailFlowVideoCardHolder.LJJLJLI(schoolDetailFlowVideoCardHolder.F);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str) {
                this.a.I.LIZ = 1;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                SchoolDetailFlowVideoCardHolder schoolDetailFlowVideoCardHolder = this.a;
                PlayStatusHelper playStatusHelper = schoolDetailFlowVideoCardHolder.I;
                if (playStatusHelper.LIZ == 3) {
                    return;
                }
                playStatusHelper.LIZ = 3;
                schoolDetailFlowVideoCardHolder.B.onNext(0);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(float f) {
                if (f > 0.0f) {
                    SchoolDetailFlowVideoCardHolder schoolDetailFlowVideoCardHolder = this.a;
                    if (schoolDetailFlowVideoCardHolder.getCoverView().getVisibility() == 0) {
                        schoolDetailFlowVideoCardHolder.getCoverView().setVisibility(8);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                SchoolDetailFlowVideoCardHolder schoolDetailFlowVideoCardHolder = this.a;
                schoolDetailFlowVideoCardHolder.I.LIZ = 2;
                schoolDetailFlowVideoCardHolder.B.onNext(2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                SchoolDetailFlowVideoCardHolder schoolDetailFlowVideoCardHolder = this.a;
                schoolDetailFlowVideoCardHolder.LLJJIJIIJIL(new C871930Y2i(7, schoolDetailFlowVideoCardHolder.r2().getDuration(), this.a.r2().getCurrentPosition()));
                this.a.B.onNext(3);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                SchoolDetailFlowVideoCardHolder schoolDetailFlowVideoCardHolder = this.a;
                schoolDetailFlowVideoCardHolder.I.LIZ = 2;
                schoolDetailFlowVideoCardHolder.u2("video_play");
                SchoolDetailFlowVideoCardHolder schoolDetailFlowVideoCardHolder2 = this.a;
                schoolDetailFlowVideoCardHolder2.LLJJIJIIJIL(new C871930Y2i(5, schoolDetailFlowVideoCardHolder2.r2().getDuration(), this.a.r2().getCurrentPosition()));
                this.a.B.onNext(1);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
                this.a.LLJJIJIIJIL(new C871930Y2i(z));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder
    public final void LIZLLL() {
        Aweme aweme = this.b;
        if (aweme != null) {
            Video video = aweme.getVideo();
            if (video != null) {
                video.setSourceId(aweme.getAid());
            }
            if (this.H) {
                C1326650kWC c1326650kWCS2 = s2();
                c1326650kWCS2.getClass();
                if (c1326650kWCS2.LIZJ()) {
                    c1326650kWCS2.LIZ(aweme);
                    C1326670kWE c1326670kWE = c1326650kWCS2.c.LIZ;
                    c1326670kWE.getClass();
                    C1326850kWW.LIZ.setOnUIPlayListener(c1326670kWE.LIZ);
                    c1326670kWE.LIZ();
                    c1326650kWCS2.c.LIZ();
                    c1326650kWCS2.LJI(2);
                } else {
                    C1326650kWC.LIZIZ(c1326650kWCS2, aweme);
                }
                C1326650kWC c1326650kWCS22 = s2();
                if (c1326650kWCS22.LIZJ()) {
                    c1326650kWCS22.LJFF();
                }
                this.H = false;
            } else {
                C1326650kWC.LIZIZ(s2(), aweme);
            }
        }
        k2().LIZ = 1;
        LJJLJLI(0);
        LLJJIJIIJIL(new C871930Y2i(6, r2().getDuration(), r2().getCurrentPosition()));
        FeedParam feedParam = SchoolMobCheckPointHelper.LIZ;
        SchoolMobCheckPointHelper.LIZ(this.b, s2().a);
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder
    public final void q2() {
        String nickname;
        User author;
        s2().LJFF();
        k2().LIZ = 1;
        LJJLJLI(0);
        LLJJIJIIJIL(new C871930Y2i(3, r2().getDuration(), r2().getCurrentPosition()));
        FeedParam feedParam = SchoolMobCheckPointHelper.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumeLog: aweme(");
        Aweme aweme = SchoolMobCheckPointHelper.LIZJ;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(") enterFrom(");
        sb.append("school_detail");
        sb.append(") order(");
        sb.append(SchoolMobCheckPointHelper.LIZLLL);
        sb.append(") playTime(");
        sb.append(SchoolMobCheckPointHelper.LIZIZ);
        sb.append(')');
        StringBuilderCache.release(sb);
        if (SchoolMobCheckPointHelper.LIZLLL == 0) {
            SchoolMobCheckPointHelper.LIZ(SchoolMobCheckPointHelper.LIZJ, SchoolMobCheckPointHelper.LIZ);
        }
        SchoolMobCheckPointHelper.LIZIZ = System.currentTimeMillis();
        this.H = false;
    }

    public final void t2() {
        Video video;
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            return;
        }
        Aweme aweme = this.b;
        String aid = null;
        if (aweme != null && aweme.getVideo() != null) {
            int i = this.I.LIZ;
            if (i != 2 && i != 1) {
                if (i == 3 || i == 0) {
                    FollowStatisticsServiceImpl.LJJI().LJIIJJI(this.b);
                    Aweme aweme2 = this.b;
                    if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                        Aweme aweme3 = this.b;
                        if (aweme3 != null) {
                            aid = aweme3.getAid();
                        }
                        video.setRationAndSourceId(aid);
                    }
                    s2().LJFF();
                    k2().LIZ = 1;
                    LLJJIJIIJIL(new C871930Y2i(6, r2().getDuration(), r2().getCurrentPosition()));
                    LJJLJLI(0);
                    FeedParam feedParam = SchoolMobCheckPointHelper.LIZ;
                    SchoolMobCheckPointHelper.LIZ(this.b, s2().a);
                    return;
                }
                return;
            }
            FollowStatisticsServiceImpl.LJJI().LJIILLIIL(this.b, this.G);
            s2().LJ();
            k2().LIZ = 0;
            LLJJIJIIJIL(new C871930Y2i(12, r2().getDuration(), r2().getCurrentPosition()));
            LJJLJLI(this.F);
            SchoolMobCheckPointHelper.LIZIZ();
        }
    }

    public final void LLJJIJIIJIL(C871930Y2i c871930Y2i) {
        MusicTimeView musicTimeView = this.C;
        if (musicTimeView != null) {
            musicTimeView.LJIL((int) c871930Y2i.LIZ, c871930Y2i);
        }
    }

    public final void v2(boolean z) {
        ImageView imageView = this.y;
        if (imageView != null && imageView.getVisibility() == 8) {
            return;
        }
        ImageView imageView2 = this.y;
        if (imageView2 != null) {
            imageView2.clearAnimation();
        }
        ImageView imageView3 = this.y;
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(8);
    }

    public final void LJJLJLI(int i) {
        if (i == 0) {
            ImageView imageView = this.z;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            v2(false);
            ImageView imageView2 = this.A;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
                return;
            }
            return;
        }
        if (i != this.F) {
            return;
        }
        v2(false);
        ImageView imageView3 = this.A;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        ImageView imageView4 = this.z;
        if (imageView4 == null) {
            return;
        }
        imageView4.setVisibility(0);
    }

    public final void u2(String str) {
        String aid;
        String authorUid;
        String requestId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "school_detail");
        Aweme aweme = this.b;
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme3 = this.b;
        if (aweme3 != null) {
            numValueOf = Integer.valueOf(aweme3.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme4 = this.b;
        if (aweme4 == null || (requestId = aweme4.getRequestId()) == null) {
            requestId = "";
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        i2(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowVideoCardHolder", "com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowVideoCardHolder", "sendPlayMobEvent", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter m2(com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter r10) {
        /*
            r9 = this;
            java.lang.String r0 = "router"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.0Xfw r0 = r9.k2()
            int r0 = r0.LIZ
            r4 = 1
            if (r0 == r4) goto Lf
            return r10
        Lf:
            kotlin.Lazy r0 = r9.u
            java.lang.Object r5 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            android.view.View r5 = (android.view.View) r5
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r9.b
            if (r3 == 0) goto L53
            r0 = 2
            int[] r6 = new int[r0]
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r5, r6)
            com.ss.android.ugc.aweme.feed.model.Video r0 = r3.getVideo()
            r8 = 0
            if (r0 == 0) goto La1
            int r1 = r0.getWidth()
        L31:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r3.getVideo()
            if (r0 == 0) goto L9f
            int r0 = r0.getHeight()
        L3b:
            float r7 = (float) r0
            float r0 = (float) r1
            float r7 = r7 / r0
            int r0 = r5.getHeight()
            float r2 = (float) r0
            int r0 = r5.getWidth()
            float r0 = (float) r0
            float r2 = r2 / r0
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 >= 0) goto L6e
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L6e
        L53:
            com.ss.android.ugc.aweme.detail.model.VideoViewLocation r2 = new com.ss.android.ugc.aweme.detail.model.VideoViewLocation
            r2.<init>()
        L58:
            com.ss.android.ugc.aweme.video.IPlayerManager r4 = r9.r2()
            com.ss.android.ugc.aweme.video.IPlayerManager r3 = r9.r2()
            r0 = -1
            r10.continuePlay(r3, r0)
            X.145q r0 = new X.145q
            r0.<init>(r2, r4)
            r10.animConfig(r0)
            return r10
        L6e:
            com.ss.android.ugc.aweme.detail.model.VideoViewLocation r2 = new com.ss.android.ugc.aweme.detail.model.VideoViewLocation
            r2.<init>()
            r0 = r6[r8]
            r2.x = r0
            r0 = r6[r4]
            r2.y = r0
            int r0 = r5.getWidth()
            r2.width = r0
            int r0 = r5.getHeight()
            r2.height = r0
            java.lang.String r0 = r3.getAid()
            r2.aid = r0
            android.content.Context r0 = r5.getContext()
            com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
            r2.oneOff = r4
            com.ss.android.ugc.aweme.detail.model.VideoViewLocation.aweme = r3
            long r0 = java.lang.System.currentTimeMillis()
            r2.token = r0
            goto L58
        L9f:
            r0 = 0
            goto L3b
        La1:
            r1 = 0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowVideoCardHolder.m2(com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter):com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter");
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewCreated(View itemView) throws Resources.NotFoundException {
        int dimensionPixelOffset;
        Resources resources;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onViewCreated(itemView);
        s2();
        this.x = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lk0);
        this.y = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kf__res_0x7f0a4712);
        this.C = (MusicTimeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ruu);
        this.z = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_play);
        this.A = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.naa);
        ImageView imageView = this.z;
        if (imageView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, imageView, new ALambdaS905S0100000_21(this, 146));
        }
        ImageView imageView2 = this.A;
        if (imageView2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, imageView2, new ALambdaS905S0100000_21(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        }
        float f = this.D;
        float f2 = this.E;
        new RotateAnimation(0.0f, f, 1, f2, 1, f2);
        ViewGroup viewGroup = this.x;
        if (viewGroup != null) {
            ViewGroup viewGroup2 = this.x;
            if (viewGroup2 != null && (resources = viewGroup2.getResources()) != null) {
                dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.__res_0x7f0705dd);
            } else {
                dimensionPixelOffset = 0;
            }
            viewGroup.setOutlineProvider(new C10838045p(dimensionPixelOffset));
        }
        ViewGroup viewGroup3 = this.x;
        if (viewGroup3 != null) {
            viewGroup3.setClipToOutline(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final /* bridge */ /* synthetic */ void onBind(C858850Xfs c858850Xfs, int i, List list) throws JSONException {
        onBind(c858850Xfs, i, list);
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder
    /* renamed from: o2 */
    public final void onBind(C858850Xfs item, int i, List<? extends Object> list) throws JSONException {
        UrlModel cover;
        long duration;
        boolean z;
        Video video;
        ViewGroup viewGroup;
        Video video2;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        this.f = UGCMonitor.TYPE_VIDEO;
        Aweme aweme = this.b;
        if (aweme != null && (video2 = aweme.getVideo()) != null) {
            cover = video2.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
        lightenImageRequestBuilderLoad.callerId("SchoolDetailFlowVideoCardHolder");
        lightenImageRequestBuilderLoad.into(getCoverView());
        lightenImageRequestBuilderLoad.display();
        this.I.LIZ = 0;
        if (getCoverView().getVisibility() == 8) {
            getCoverView().setVisibility(0);
        }
        v2(false);
        ImageView imageView = this.A;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = this.z;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            Video video3 = aweme2.getVideo();
            if (video3 != null && (viewGroup = this.x) != null) {
                Context context = getContext();
                int width = video3.getWidth();
                int height = video3.getHeight();
                Intrinsics.checkNotNullParameter(context, "context");
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                int[] iArr = new int[2];
                int screenWidth = UIUtils.getScreenWidth(context);
                int screenHeight = UIUtils.getScreenHeight(context);
                if (C860380XiL.LIZ()) {
                    screenHeight = C860380XiL.LIZIZ();
                    screenWidth = C860380XiL.LIZJ();
                }
                C871210Xzo.LIZ(width, height, screenWidth, screenHeight, UIUtils.dip2Px(context, 16.0f), height / width, iArr);
                layoutParams.width = iArr[0];
                layoutParams.height = iArr[1];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            }
            Aweme aweme3 = this.b;
            if (aweme3 != null) {
                VideoItemParams videoItemParams = new VideoItemParams();
                videoItemParams.LJLIIIL(this.G);
                videoItemParams.LJJLIIIJJI(aweme3);
                videoItemParams.isInFlowFeed = true;
            }
        }
        Aweme aweme4 = this.b;
        if (aweme4 != null && (video = aweme4.getVideo()) != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        if (duration > TimeUnit.MINUTES.toMillis(1L)) {
            z = true;
        } else {
            z = false;
        }
        ViewUtils.LJIILJJIL(z, this.C);
    }
}
