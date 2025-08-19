package com.ss.android.ugc.aweme.longervideo.landscape.cast;

import X.AnonymousClass0930;
import X.C092Q;
import X.C10W6;
import X.C16EO;
import X.C1972707hK;
import X.C2312108uy;
import X.InterfaceC2265001DeJ;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.PlayState;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.IGetPlayInfoCallback;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.util.CastUrlUtils;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS357S0300000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class XiGuaLandscapeVideoCastSourceUIDependImpl extends CastSourceUIDepend {
    public static C092Q e;
    public final LandscapeFeedItem a;
    public final Activity b;
    public final C2312108uy c;
    public final LandscapeActivityVM d;

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getSceneId() {
        return 101;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean searchNeedStartControl() {
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean supportChangeResolution() {
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getAlbumId() {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            return albumInfoStruct.albumId;
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getAuthorId() {
        Aweme aweme;
        LandscapeFeedItem landscapeFeedItem = this.a;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            return aweme.getAuthorUid();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getVideoId() {
        String groupId;
        Aweme aweme = this.a.getAweme();
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public final JSONObject LIZ() throws JSONException {
        String requestId;
        String groupIdForMob;
        User author;
        String uid;
        JSONObject jSONObject = new JSONObject();
        Aweme aweme = this.a.getAweme();
        String str = null;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        LandscapeActivityVM landscapeActivityVM = this.d;
        if (landscapeActivityVM != null) {
            str = landscapeActivityVM.g1;
        }
        jSONObject.put("aweme_enter_from", str);
        Aweme aweme2 = this.a.getAweme();
        String str2 = "";
        if (aweme2 == null || (groupIdForMob = aweme2.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        jSONObject.put("group_id", groupIdForMob);
        Aweme aweme3 = this.a.getAweme();
        if (aweme3 != null && (author = aweme3.getAuthor()) != null && (uid = author.getUid()) != null) {
            str2 = uid;
        }
        jSONObject.put("author_id", str2);
        jSONObject.put("impr_id", requestId);
        jSONObject.put("log_pb", C1972707hK.LIZ.LIZIZ(requestId));
        return jSONObject;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onExitCasting() {
        QArchLiveData<String> qArchLiveData;
        super.onExitCasting();
        LandscapeActivityVM landscapeActivityVM = this.d;
        if (landscapeActivityVM != null && (qArchLiveData = landscapeActivityVM.m4) != null) {
            qArchLiveData.setValue("");
        }
        final C092Q c092q = e;
        if (c092q != null) {
            final LandscapeActivityVM landscapeActivityVM2 = this.d;
            if (c092q.a > 0.0f) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "XiGuaLandscapeVideoCastSourceUIDependImpl$MidVideoCastPlayerListener_onPlayExit");
                transmitHandler.postDelayed(new Runnable() { // from class: X.092R
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ISimPlayer iSimPlayerLLIIJLIL;
                        try {
                            LandscapeActivityVM landscapeActivityVM3 = landscapeActivityVM2;
                            if (landscapeActivityVM3 != null && (iSimPlayerLLIIJLIL = landscapeActivityVM3.LLIIJLIL()) != null) {
                                iSimPlayerLLIIJLIL.seek(c092q.a);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.cas.XiGuaLandscapeVideoCastSourceUIDependImpl$MidVideoCastPlayerListener$onPlayExit$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                }, 500L);
            }
            CastSourceUIManager.INSTANCE.removeGlobalPlayListener(c092q);
            e = null;
        }
        AnonymousClass0930.LIZIZ();
        AnonymousClass0930.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.longervideo.landscape.cast.XiGuaLandscapeVideoCastSourceUIDependImpl$getPlayInfo$1] */
    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void getPlayInfo(final IGetPlayInfoCallback callback) {
        final Video video;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            video = aweme.getVideo();
        } else {
            video = null;
        }
        ICastService.LIZ.getInstance().LJII(this.a.getAweme(), new InterfaceC2265001DeJ() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.cast.XiGuaLandscapeVideoCastSourceUIDependImpl.getPlayInfo.1
            @Override // X.InterfaceC2265001DeJ
            public final void LIZ(PlayInfo playInfo) {
                Long lValueOf;
                boolean z;
                ISimPlayer iSimPlayerLLIIJLIL;
                ISimPlayer.IVideoInfoProvider videoInfoProvider;
                Intrinsics.checkNotNullParameter(playInfo, "playInfo");
                LandscapeActivityVM landscapeActivityVM = XiGuaLandscapeVideoCastSourceUIDependImpl.this.d;
                if (landscapeActivityVM != null && (iSimPlayerLLIIJLIL = landscapeActivityVM.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                    lValueOf = Long.valueOf(videoInfoProvider.getCurrentPosition());
                } else {
                    lValueOf = null;
                }
                playInfo.setStartPosition(lValueOf);
                if (CastSourceUIManager.INSTANCE.getPlayState() == PlayState.COMPLETE) {
                    z = true;
                } else {
                    z = false;
                }
                playInfo.setAutoPlay(z);
                CastUrlUtils castUrlUtils = CastUrlUtils.LIZ;
                Video video2 = video;
                castUrlUtils.getClass();
                int iLIZJ = (int) CastUrlUtils.LIZJ(video2);
                playInfo.setUrlExpire(iLIZJ);
                Iterator<T> it = playInfo.getResolutionInfoList().iterator();
                while (it.hasNext()) {
                    ((ResolutionInfo) it.next()).setUrlExpire(iLIZJ);
                }
                callback.setPlayInfo(playInfo);
            }

            @Override // X.InterfaceC2265001DeJ
            public final void onFailed(int i, String msg) {
                String requestId;
                Intrinsics.checkNotNullParameter(msg, "msg");
                CastUrlUtils castUrlUtils = CastUrlUtils.LIZ;
                XiGuaLandscapeVideoCastSourceUIDependImpl.this.getClass();
                Video video2 = video;
                Aweme aweme2 = XiGuaLandscapeVideoCastSourceUIDependImpl.this.a.getAweme();
                if (aweme2 != null) {
                    requestId = aweme2.getRequestId();
                } else {
                    requestId = null;
                }
                castUrlUtils.fetchCastUrlFromLocal(101, video2, requestId, new ALambdaS357S0300000_48(XiGuaLandscapeVideoCastSourceUIDependImpl.this, video, callback, 2));
            }
        });
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void appendLogExtra(JSONObject params) throws JSONException {
        String requestId;
        String aid;
        Object obj;
        Object groupIdForMob;
        Object groupIdForMob2;
        Object uid;
        Object obj2;
        Object objValueOf;
        int followStatus;
        Integer numValueOf;
        Object fromUserId;
        Object obj3;
        Video video;
        Video video2;
        Video video3;
        User author;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = this.a.getAweme();
        Integer numValueOf2 = null;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        params.put("position", "screencast");
        params.put("impr_id", requestId);
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        Aweme aweme2 = this.a.getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        params.put("impr_type", C16EO.LJIIJ(iAwemeServiceLJIJI.getAwemeById(aid)));
        params.put("log_pb", C1972707hK.LIZ.LIZIZ(requestId));
        LandscapeActivityVM landscapeActivityVM = this.d;
        Object obj4 = "";
        if (landscapeActivityVM == null || (obj = landscapeActivityVM.g1) == null) {
            obj = "";
        }
        params.put("aweme_enter_from", obj);
        Aweme aweme3 = this.a.getAweme();
        if (aweme3 == null || (groupIdForMob = aweme3.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        params.put("group_id", groupIdForMob);
        Aweme aweme4 = this.a.getAweme();
        if (aweme4 == null || (groupIdForMob2 = aweme4.getGroupIdForMob()) == null) {
            groupIdForMob2 = "";
        }
        params.put("item_id", groupIdForMob2);
        Aweme aweme5 = this.a.getAweme();
        if (aweme5 == null || (author = aweme5.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        params.put("author_id", uid);
        LandscapeActivityVM landscapeActivityVM2 = this.d;
        if (landscapeActivityVM2 == null || (obj2 = landscapeActivityVM2.g1) == null) {
            obj2 = "";
        }
        params.put("enter_from", obj2);
        Aweme aweme6 = this.a.getAweme();
        if (aweme6 != null && (video3 = aweme6.getVideo()) != null) {
            objValueOf = Integer.valueOf(video3.getDuration());
        } else {
            objValueOf = null;
        }
        params.put("content_duration", objValueOf);
        params.put("is_screen_cast", CastSourceUIManager.INSTANCE.isCasting() ? 1 : 0);
        Aweme aweme7 = this.a.getAweme();
        if (aweme7 != null) {
            followStatus = aweme7.getFollowStatus();
        } else {
            followStatus = 0;
        }
        params.put("is_following", C10W6.LJIILJJIL(followStatus));
        params.put("scene_id", 101);
        Aweme aweme8 = this.a.getAweme();
        if (aweme8 != null && (video2 = aweme8.getVideo()) != null) {
            numValueOf = Integer.valueOf(video2.getHeight());
        } else {
            numValueOf = null;
        }
        Aweme aweme9 = this.a.getAweme();
        if (aweme9 != null && (video = aweme9.getVideo()) != null) {
            numValueOf2 = Integer.valueOf(video.getWidth());
        }
        if (numValueOf != null && numValueOf2 != null && numValueOf2.intValue() > 0) {
            if (numValueOf.intValue() / numValueOf2.intValue() >= 1) {
                params.put("group_type", "no_landspace");
            } else {
                params.put("group_type", "landspace");
            }
        }
        params.put("item_height", numValueOf);
        params.put("item_width", numValueOf2);
        Aweme aweme10 = this.a.getAweme();
        if (aweme10 == null || (fromUserId = aweme10.getFromUserId()) == null) {
            fromUserId = "";
        }
        params.put("cast_user_id", fromUserId);
        LandscapeActivityVM landscapeActivityVM3 = this.d;
        if (landscapeActivityVM3 != null && (obj3 = landscapeActivityVM3.k4) != null) {
            obj4 = obj3;
        }
        params.put("previous_page", obj4);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onSearchPageClose(Context context, boolean z, int i) {
        C2312108uy c2312108uy;
        MutableLiveData<Boolean> mutableLiveData;
        if (z && (c2312108uy = this.c) != null && (mutableLiveData = c2312108uy.o) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onDeviceSelected(boolean z, ICastSourceUIDevice iCastSourceUIDevice, ICastSourceUIDevice newDevice) {
        QArchLiveData<String> qArchLiveData;
        String groupId;
        Intrinsics.checkNotNullParameter(newDevice, "newDevice");
        super.onDeviceSelected(z, iCastSourceUIDevice, newDevice);
        LandscapeActivityVM landscapeActivityVM = this.d;
        if (landscapeActivityVM != null && (qArchLiveData = landscapeActivityVM.m4) != null) {
            Aweme aweme = this.a.getAweme();
            if (aweme == null || (groupId = aweme.getGroupId()) == null) {
                groupId = "";
            }
            qArchLiveData.setValue(groupId);
        }
        if (e == null) {
            C092Q c092q = new C092Q();
            CastSourceUIManager.INSTANCE.addGlobalPlayListener(c092q);
            e = c092q;
        }
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onControlPageClose(Context context, boolean z, int i) {
        LandscapeActivityVM landscapeActivityVM;
        QArchLiveData<String> qArchLiveData;
        if (z) {
            if (i == 1) {
                CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
                if (castSourceUIManager.getCastUISettings().optBoolean("enable_back_play", false) && e != null) {
                    final LandscapeActivityVM landscapeActivityVM2 = this.d;
                    if (castSourceUIManager.getCurrentCastingSceneId() == 101) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "XiGuaLandscapeVideoCastSourceUIDependImpl$MidVideoCastPlayerListener_onPlayBack");
                        transmitHandler.postDelayed(new Runnable() { // from class: X.092x
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ISimPlayer iSimPlayerLLIIJLIL;
                                try {
                                    LandscapeActivityVM landscapeActivityVM3 = landscapeActivityVM2;
                                    if (landscapeActivityVM3 != null && (iSimPlayerLLIIJLIL = landscapeActivityVM3.LLIIJLIL()) != null) {
                                        iSimPlayerLLIIJLIL.resume();
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.cas.XiGuaLandscapeVideoCastSourceUIDependImpl$MidVideoCastPlayerListener$onPlayBack$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                        }, 1000L);
                    }
                }
                Activity activity = this.b;
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            if (i != 2 || (landscapeActivityVM = this.d) == null || (qArchLiveData = landscapeActivityVM.m4) == null) {
                return;
            }
            qArchLiveData.setValue("");
        }
    }

    public XiGuaLandscapeVideoCastSourceUIDependImpl(LandscapeFeedItem feedModel, FragmentActivity fragmentActivity, C2312108uy c2312108uy, LandscapeActivityVM landscapeActivityVM) {
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        this.a = feedModel;
        this.b = fragmentActivity;
        this.c = c2312108uy;
        this.d = landscapeActivityVM;
    }
}
