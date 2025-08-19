package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.AnonymousClass0930;
import X.AnonymousClass0941;
import X.C092P;
import X.C09C4;
import X.C09DR;
import X.C0HHR;
import X.C1694520u5X;
import X.C1D7C;
import X.C2297808sf;
import X.C2303208tX;
import X.C2307808uH;
import X.C2311308uq;
import X.C23482091x;
import X.InterfaceC1684230tow;
import Y.AConsumerS92S0100000_4;
import Y.AObjectS144S0100000_4;
import Y.AObjectS66S0200000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ott.cast.entity.play.OnCastPlayResultInfo;
import com.bytedance.ott.cast.entity.play.PlayMediaInfo;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.XiGuaLandscapeVideoCastSourceUIDependImpl;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.ml.video.api.LongVideoApi;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class OLandscapeCastIconPresenter extends LandscapeFragmentBasePresenter {
    public final Lazy A;
    public float u;
    public final LongVideoCastPlayerListener v;
    public CastSourceUIDepend w;
    public final Lazy x;
    public final AObjectS144S0100000_4 y;
    public final AObjectS66S0200000_4 z;

    public final class LongVideoCastPlayerListener implements ICastSourceUIPlayerListener {
        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onPlayError(int i, int i2, String errorMsg) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onPlayerDeviceChanged(ICastSourceUIDevice changedDevice) {
            Intrinsics.checkNotNullParameter(changedDevice, "changedDevice");
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onResolutionChanged(ResolutionInfo resolutionInfo) {
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onPlayCommandSuccess() {
            ICastSourceUIPlayerListener.DefaultImpls.onPlayCommandSuccess(this);
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onLoading() {
            OLandscapeCastIconPresenter.this.LLJZIJLIL().f1303t.setValue(0);
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onPaused() {
            OLandscapeCastIconPresenter.this.LLJZIJLIL().f1303t.setValue(2);
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onPlay() {
            OLandscapeCastIconPresenter.this.LLJZIJLIL().f1303t.setValue(1);
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onStopPlay() {
            C09DR player;
            InterfaceC1684230tow interfaceC1684230tow = OLandscapeCastIconPresenter.this.h;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                player.seek(OLandscapeCastIconPresenter.this.u);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x004c A[PHI: r4
          0x004c: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:23:0x004a, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onComplete() {
            /*
                r7 = this;
                com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter r0 = com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter.this
                X.0tow r0 = r0.h
                if (r0 == 0) goto L13
                X.09DR r1 = r0.getPlayer()
                if (r1 == 0) goto L13
                com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter r0 = com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter.this
                float r0 = r0.u
                r1.seek(r0)
            L13:
                com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter r0 = com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter.this
                com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r0.LLJZ()
                com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r0.A
                if (r0 == 0) goto L70
                com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getAweme()
                if (r2 == 0) goto L70
                com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter r6 = com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter.this
                boolean r0 = r2.isCopyRightLongVideo()
                if (r0 == 0) goto L70
                com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r6.LLJZ()
                androidx.lifecycle.MutableLiveData<X.0944> r0 = r0.D
                java.lang.Object r0 = r0.getValue()
                X.0944 r0 = (X.AnonymousClass0944) r0
                r5 = 0
                if (r0 == 0) goto L91
                java.util.List<com.ss.ugc.aweme.EpisodeInfoStructNew> r1 = r0.b
            L3c:
                com.ss.ugc.aweme.LVideoBriefStruct r2 = r2.lvideoBrief
                if (r2 == 0) goto L48
                com.ss.ugc.aweme.AlbumInfoStruct r0 = r2.albumInfo
                if (r0 == 0) goto L48
                java.lang.String r4 = r0.albumId
                if (r4 != 0) goto L4c
            L48:
                java.lang.String r4 = ""
                if (r2 == 0) goto L52
            L4c:
                com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r2.episodeInfo
                if (r0 == 0) goto L52
                java.lang.String r5 = r0.episodeId
            L52:
                r2 = 1
                if (r1 == 0) goto L5b
                boolean r0 = r1.isEmpty()
                if (r0 == 0) goto L65
            L5b:
                X.0944 r0 = X.C092P.LIZJ(r4)
                if (r0 == 0) goto L71
                java.util.List<com.ss.ugc.aweme.EpisodeInfoStructNew> r1 = r0.b
                if (r1 == 0) goto L71
            L65:
                boolean r0 = r1.isEmpty()
                r0 = r0 ^ 1
                if (r0 != r2) goto L71
                r7.LIZ(r5, r1)
            L70:
                return
            L71:
                com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r6.LLJZ()
                com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r3 = r0.A
                if (r3 == 0) goto L70
                com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r6.LLJZ()
                int r2 = r0.v1
                kotlin.jvm.internal.ALambdaS30S2100000_4 r1 = new kotlin.jvm.internal.ALambdaS30S2100000_4
                r0 = 3
                r1.<init>(r4, r7, r5, r0)
                r0 = 406(0x196, float:5.69E-43)
                kotlin.jvm.internal.AFLambdaS356S0000000_4 r0 = kotlin.jvm.internal.AFLambdaS356S0000000_4.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS356S0000000_4 r0 = (kotlin.jvm.internal.AFLambdaS356S0000000_4) r0
                com.ss.android.ugc.aweme.longervideo.landscape.utils.LongVideoMetaContainer.LIZ(r3, r2, r1, r0)
                return
            L91:
                r1 = r5
                goto L3c
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter.LongVideoCastPlayerListener.onComplete():void");
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onCastPlayResult(OnCastPlayResultInfo onCastPlayResultInfo) {
            ICastSourceUIPlayerListener.DefaultImpls.onCastPlayResult(this, onCastPlayResultInfo);
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onDeviceParamsUpdate(String str) {
            ICastSourceUIPlayerListener.DefaultImpls.onDeviceParamsUpdate(this, str);
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onReceiveMediaInfoChanged(PlayMediaInfo playMediaInfo) {
            ICastSourceUIPlayerListener.DefaultImpls.onReceiveMediaInfoChanged(this, playMediaInfo);
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onSwitchDecodeTypeResult(int i) {
            ICastSourceUIPlayerListener.DefaultImpls.onSwitchDecodeTypeResult(this, i);
        }

        public LongVideoCastPlayerListener() {
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onPositionUpdate(long j, long j2) {
            if (!Intrinsics.areEqual(OLandscapeCastIconPresenter.this.LLJZIJLIL().i.getValue(), Boolean.TRUE) && j > 0) {
                OLandscapeCastIconPresenter oLandscapeCastIconPresenter = OLandscapeCastIconPresenter.this;
                oLandscapeCastIconPresenter.u = (j2 / j) * 100.0f;
                long j3 = 100;
                oLandscapeCastIconPresenter.LLJZIJLIL().s.setValue(Integer.valueOf((int) (((j2 * j3) * j3) / j)));
            }
            OLandscapeCastIconPresenter.this.LLJZIJLIL().r.setValue(Integer.valueOf((int) j2));
        }

        public final void LIZ(String str, List list) {
            String str2;
            Object next;
            C09DR player;
            String str3;
            boolean z;
            Aweme awemeLIZLLL;
            Aweme aweme;
            LVideoBriefStruct lVideoBriefStruct;
            EpisodeInfoStructNew episodeInfoStructNew;
            Aweme aweme2;
            Aweme aweme3;
            LVideoBriefStruct lVideoBriefStruct2;
            AlbumInfoStruct albumInfoStruct;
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
                    OLandscapeCastIconPresenter.this.LLJZ().o4.setValue(Boolean.TRUE);
                    C2311308uq c2311308uq = new C2311308uq();
                    OLandscapeCastIconPresenter oLandscapeCastIconPresenter = OLandscapeCastIconPresenter.this;
                    c2311308uq.LIZIZ = ((EpisodeInfoStructNew) list.get(iIndexOf)).episodeId;
                    LandscapeFeedItem landscapeFeedItem = oLandscapeCastIconPresenter.l;
                    if (landscapeFeedItem != null && (aweme3 = landscapeFeedItem.getAweme()) != null && (lVideoBriefStruct2 = aweme3.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct2.albumInfo) != null) {
                        str3 = albumInfoStruct.albumId;
                    } else {
                        str3 = null;
                    }
                    c2311308uq.LIZ = str3;
                    c2311308uq.LIZJ = true;
                    OLandscapeCastIconPresenter.this.LLJZ().E.setValue(c2311308uq);
                    if (!OLandscapeCastIconPresenter.this.getFragment().isResumed() && ((Boolean) OLandscapeCastIconPresenter.this.A.getValue()).booleanValue()) {
                        OLandscapeCastIconPresenter.this.LLJZ().C.setValue(Boolean.FALSE);
                        LandscapeFeedItem landscapeFeedItem2 = OLandscapeCastIconPresenter.this.l;
                        if (landscapeFeedItem2 != null && (aweme2 = landscapeFeedItem2.getAweme()) != null && !aweme2.isCopyRightLongVideo()) {
                            return;
                        }
                        LandscapeFeedItem landscapeFeedItem3 = OLandscapeCastIconPresenter.this.l;
                        if (landscapeFeedItem3 != null && (aweme = landscapeFeedItem3.getAweme()) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                            str2 = episodeInfoStructNew.episodeId;
                        }
                        if (Intrinsics.areEqual(str2, c2311308uq.LIZIZ)) {
                            return;
                        }
                        String str4 = c2311308uq.LIZIZ;
                        if (str4 != null && (awemeLIZLLL = C092P.LIZLLL(str4)) != null) {
                            LandscapeFeedItem landscapeFeedItem4 = new LandscapeFeedItem();
                            landscapeFeedItem4.setAweme(awemeLIZLLL);
                            landscapeFeedItem4.setAutoPlay(c2311308uq.LIZJ);
                            OLandscapeCastIconPresenter.this.LLJZIJLIL().w.setValue(landscapeFeedItem4);
                            return;
                        }
                        LongVideoApi longVideoApi = LongVideoApi.LIZ;
                        LongVideoApi.Api apiLIZ = LongVideoApi.LIZ();
                        String str5 = c2311308uq.LIZ;
                        String str6 = "";
                        if (str5 == null) {
                            str5 = "";
                        }
                        String str7 = c2311308uq.LIZIZ;
                        if (str7 != null) {
                            str6 = str7;
                        }
                        if (str7 != null && str7.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        apiLIZ.queryLVideo(str5, str6, 0, 1, 0, "", "", "", z, "", "", "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS477S0200000_4(this, c2311308uq, 50), 21), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(407), 21));
                        return;
                    }
                    return;
                }
                return;
            }
            InterfaceC1684230tow interfaceC1684230tow = OLandscapeCastIconPresenter.this.h;
            if (interfaceC1684230tow == null || (player = interfaceC1684230tow.getPlayer()) == null) {
                return;
            }
            player.setLoop(true);
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public final void onVideoSwitched(String str, String str2, boolean z, int i) {
            ICastSourceUIPlayerListener.DefaultImpls.onVideoSwitched(this, str, str2, z, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        CastSourceUIDepend castSourceUIDepend = this.w;
        if (castSourceUIDepend != null && castSourceUIDepend.getSceneId() == 101) {
            AnonymousClass0930.LIZIZ();
        }
        LLJZIJLIL().w.removeObserver(this.z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLandscapeCastIconPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = new LongVideoCastPlayerListener();
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 363));
        this.y = new AObjectS144S0100000_4(this, 96);
        this.z = new AObjectS66S0200000_4(fragment, this, 10);
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(381));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, final QModel qModel) throws JSONException {
        Aweme aweme;
        Aweme aweme2;
        final LandscapeFeedItem landscapeFeedItem;
        String groupId;
        Object obj;
        VideoControl videoControl;
        boolean zAreEqual;
        VideoControl videoControl2;
        Intrinsics.checkNotNullParameter(view, "view");
        C2307808uH.LIZ(getQuery(), C2297808sf.LJIIJ);
        ICastService companion = ICastService.LIZ.getInstance();
        LandscapeFeedItem landscapeFeedItem2 = this.l;
        String aid = null;
        if (landscapeFeedItem2 != null) {
            aweme = landscapeFeedItem2.getAweme();
        } else {
            aweme = null;
        }
        boolean z = true;
        if ((companion.LJIIJ(aweme, LLJZ().y1, true) && !CastUtils.LJFF(qModel)) || C1D7C.LIZ()) {
            return;
        }
        C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
        LandscapeFeedItem landscapeFeedItem3 = this.l;
        if (landscapeFeedItem3 != null) {
            aweme2 = landscapeFeedItem3.getAweme();
        } else {
            aweme2 = null;
        }
        if (c1694520u5X.LJIIL(aweme2)) {
            return;
        }
        LLJZIJLIL().v.observe(getQContext().lifecycleOwner(), this.y);
        LLJZIJLIL().w.observeForever(this.z);
        FragmentActivity activity = getFragment().getActivity();
        if (activity == null || (landscapeFeedItem = this.l) == null) {
            return;
        }
        if (CastUtils.LJFF(qModel)) {
            this.w = new AnonymousClass0941(landscapeFeedItem, activity, LLJZIJLIL(), LLJZ(), LLJLLL(), new ALambdaS835S0100000_4(this, 364));
        } else {
            this.w = new XiGuaLandscapeVideoCastSourceUIDependImpl(landscapeFeedItem, activity, LLJZIJLIL(), LLJZ());
        }
        Aweme aweme3 = landscapeFeedItem.getAweme();
        if (aweme3 != null) {
            groupId = aweme3.getGroupId();
        } else {
            groupId = null;
        }
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("video_id", groupId);
        jSONObject.put("enter_from", LLJZ().g1);
        String str = ProfileManager.VERSION;
        jSONObject.put("is_landscape_status", ProfileManager.VERSION);
        LandscapeActivityVM landscapeActivityVMLLJZ = LLJZ();
        Aweme aweme4 = landscapeFeedItem.getAweme();
        if (aweme4 != null) {
            aid = aweme4.getAid();
        }
        if (!landscapeActivityVMLLJZ.ul1(aid)) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject.put("is_landscape_first", obj);
        CastSourceUIDepend castSourceUIDepend = this.w;
        if (castSourceUIDepend != null) {
            castSourceUIDepend.appendLogExtra(jSONObject);
        }
        if (CastUtils.LJFF(qModel)) {
            if (!C1D7C.LIZ()) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
            CastUtils.LIZ(qModel);
            Aweme aweme5 = landscapeFeedItem.getAweme();
            if (aweme5 != null && (videoControl2 = aweme5.getVideoControl()) != null) {
                zAreEqual = Intrinsics.areEqual(videoControl2.allowProjectScreen, Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (!zAreEqual) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p6__res_0x7f0a6b48);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.34f);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p6__res_0x7f0a6b48);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(1.0f);
                }
            }
        }
        final String str2 = groupId;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter$init$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, OLandscapeCastIconPresenter$init$2.class.getName());
                    LIZ(this, view2);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter$init$2 r7, android.view.View r8) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 352
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter$init$2.LIZ(com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter$init$2, android.view.View):void");
            }
        });
        C09C4 value = LLJLLL().H.getValue();
        if (value == null || !value.LIZ) {
            str = "0";
        }
        jSONObject.put("is_fitscreen", str);
        C23482091x.LIZ("castsdk_mobile_screen_cast_show", jSONObject);
        LLJZIJLIL().f1301Y.observe(getQContext().lifecycleOwner(), new C2303208tX(new ALambdaS477S0200000_4(jSONObject, this, 51)));
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        if (castSourceUIManager.getCastUISettings().optInt("should_weaken", 0) == 0) {
            z = false;
        }
        String strOptString = "鲜时光";
        if (z) {
            strOptString = castSourceUIManager.getCastUISettings().optString("offical_device_name", "鲜时光");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        }
        LLJZIJLIL().v.observe(getQContext().lifecycleOwner(), new C2303208tX(new ALambdaS888S0100000_4(this, 340)));
        C0HHR.LIZ(view, strOptString);
        Aweme aweme6 = landscapeFeedItem.getAweme();
        if (aweme6 == null || (videoControl = aweme6.getVideoControl()) == null || !Intrinsics.areEqual(videoControl.allowProjectScreen, Boolean.FALSE)) {
            AnonymousClass0930.LIZ();
        }
    }
}
