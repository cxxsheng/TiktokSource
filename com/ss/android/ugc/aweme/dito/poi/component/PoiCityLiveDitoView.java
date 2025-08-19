package com.ss.android.ugc.aweme.dito.poi.component;

import X.C0XNL;
import X.C0ZTC;
import X.C1002310c54;
import X.C160M;
import X.C166S;
import X.C1HGI;
import X.C2227308hI;
import X.C283020AwL;
import X.C284040Axz;
import X.InterfaceC1917140zsb;
import Y.ACListenerS39S0300000_42;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.dito.poi.entity.PoiTag;
import com.ss.android.ugc.aweme.dito.poi.entity.PoiTagOptionType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import defpackage.v2;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiCityLiveDitoView extends BaseDitoView<C166S> implements InterfaceC1917140zsb {
    public LinearLayout A;
    public DmtTextView B;
    public CircleImageView C;
    public DmtTextView D;
    public DmtTextView E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f9566J;
    public Aweme K;
    public boolean L;
    public PoiBundle v;
    public PoiDetail w;
    public LivePlayerView x;
    public FrameLayout y;
    public SmartImageView z;

    @Override // X.InterfaceC1917140zsb
    public final void LJ() {
    }

    @Override // X.InterfaceC1917140zsb
    public final void LJJII(int i) {
    }

    @Override // X.InterfaceC1917140zsb
    public final boolean LJJIIJ() {
        return this.L;
    }

    @Override // X.InterfaceC1917140zsb
    public final boolean LJJIIZI() {
        return this.I;
    }

    @Override // X.InterfaceC1917140zsb
    public Aweme getAweme() {
        return this.K;
    }

    @Override // X.InterfaceC1917140zsb
    public int getStatus() {
        return this.f9566J;
    }

    @Override // X.InterfaceC1917140zsb
    public int getItemPosition() {
        return getPosition();
    }

    @Override // X.InterfaceC1917140zsb
    public final void LJJIJ() {
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        if (this.H && (livePlayerView = this.x) != null && (client = livePlayerView.getClient()) != null) {
            client.pause();
        }
    }

    @Override // X.InterfaceC1917140zsb
    public Rect getLocation() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], getWidth() + i, iArr[1] + getHeight());
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        ILivePlayerClient client;
        super.onDestroy();
        FrameLayout frameLayout = this.y;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        LivePlayerView livePlayerView = this.x;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null) {
            client.release();
        }
    }

    @Override // X.InterfaceC1917140zsb
    public Rect getPlayerLocation() {
        int width;
        int[] iArr = new int[2];
        FrameLayout frameLayout = this.y;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(frameLayout, iArr);
        }
        int height = 0;
        int i = iArr[0];
        int i2 = iArr[1];
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            width = frameLayout2.getWidth();
        } else {
            width = 0;
        }
        int i3 = width + i;
        int i4 = iArr[1];
        FrameLayout frameLayout3 = this.y;
        if (frameLayout3 != null) {
            height = frameLayout3.getHeight();
        }
        return new Rect(i, i2, i3, i4 + height);
    }

    private final void getLiveStream() {
        Aweme awemeLIZJ;
        IRoom liveRoom;
        Room room;
        ILivePlayerClient client;
        C166S model = getModel();
        if (model != null && (awemeLIZJ = model.LIZJ()) != null && (liveRoom = awemeLIZJ.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
            String multiStreamData = room.getMultiStreamData();
            if (!room.isFinish() && multiStreamData != null) {
                LiveRequest.Builder builder = new LiveRequest.Builder();
                builder.mute(true);
                String resolution = C283020AwL.LIZ(room);
                builder.getClass();
                Intrinsics.checkNotNullParameter(resolution, "resolution");
                builder.LIZIZ = resolution;
                String multiStreamData2 = room.getMultiStreamData();
                Intrinsics.checkNotNullExpressionValue(multiStreamData2, "getMultiStreamData(...)");
                builder.streamData(multiStreamData2);
                LiveMode streamType = room.getStreamType();
                Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
                builder.LIZJ(C0ZTC.LIZ(streamType));
                LiveRequest liveRequestBuild = builder.build();
                LivePlayerView livePlayerView = this.x;
                if (livePlayerView != null && (client = livePlayerView.getClient()) != null) {
                    client.stream(liveRequestBuild, new ALambdaS926S0100000_42(this, 196));
                }
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        super.onCreate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2922, this);
        this.y = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t5y);
        this.z = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0t);
        this.A = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t55);
        this.B = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t01);
        this.C = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t5w);
        this.D = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t5x);
        this.E = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ttv);
        Object obj = getDitoViewModel().z.get("poi_bundle");
        PoiDetail poiDetail = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.v = poiBundle;
        Object obj2 = getDitoViewModel().z.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        }
        this.w = poiDetail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() throws JSONException {
        Object obj;
        boolean z;
        Aweme awemeLIZJ;
        String title;
        Room room;
        IUser iUserAuthor;
        UrlModel avatarMedium;
        PoiTag poiTag;
        super.LJJJJI();
        this.G = false;
        boolean z2 = true;
        JSONObject jSONObject = (JSONObject) getDataCenter().LJJJJZ(1, "pn_select_poi_common_tag").getValue();
        String nickName = null;
        if (jSONObject != null) {
            obj = jSONObject.get("data");
        } else {
            obj = null;
        }
        if ((obj instanceof PoiTag) && (poiTag = (PoiTag) obj) != null && poiTag.getOptionType() == PoiTagOptionType.CityLiveTag.getValue()) {
            z = true;
        } else {
            z = false;
        }
        this.F = z;
        if (z && getPosition() % 4 != 0) {
            z2 = false;
        }
        this.H = z2;
        C166S model = getModel();
        if (model != null) {
            awemeLIZJ = model.LIZJ();
        } else {
            awemeLIZJ = null;
        }
        setAweme(awemeLIZJ);
        if (awemeLIZJ != null && awemeLIZJ.isLive()) {
            setVisibility(0);
            FrameLayout frameLayout = this.y;
            if (frameLayout != null) {
                frameLayout.setVisibility(4);
            }
            SmartImageView smartImageView = this.z;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
            }
            User author = awemeLIZJ.getAuthor();
            if (author != null) {
                UrlModel avatarLarger = author.roomCover;
                if (avatarLarger == null) {
                    avatarLarger = author.getAvatarLarger();
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarLarger));
                lightenImageRequestBuilderLoad.with(getContext());
                lightenImageRequestBuilderLoad.callerId("poi_city_feed");
                lightenImageRequestBuilderLoad.into(this.z);
                lightenImageRequestBuilderLoad.display();
            }
            User author2 = awemeLIZJ.getAuthor();
            if (author2 != null && (avatarMedium = author2.getAvatarMedium()) != null) {
                FrescoHelper.LJIIJJI(avatarMedium, this.C);
            }
            DmtTextView dmtTextView = this.D;
            if (dmtTextView != null) {
                IRoom liveRoom = awemeLIZJ.getLiveRoom();
                if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null && (iUserAuthor = room.author()) != null) {
                    nickName = iUserAuthor.getNickName();
                }
                dmtTextView.setText(nickName);
            }
            IRoom liveRoom2 = awemeLIZJ.getLiveRoom();
            if (liveRoom2 != null) {
                int userCount = liveRoom2.getUserCount();
                if (userCount >= 5) {
                    LinearLayout linearLayout = this.A;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(0);
                    }
                    DmtTextView dmtTextView2 = this.B;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setText(C1HGI.LIZ(userCount));
                    }
                } else {
                    LinearLayout linearLayout2 = this.A;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(8);
                    }
                }
            }
            DmtTextView dmtTextView3 = this.E;
            if (dmtTextView3 != null) {
                IRoom liveRoom3 = awemeLIZJ.getLiveRoom();
                if (liveRoom3 == null || (title = liveRoom3.getTitle()) == null) {
                    title = "";
                }
                dmtTextView3.setText(title);
            }
            IRoom liveRoom4 = awemeLIZJ.getLiveRoom();
            if (liveRoom4 != null) {
                long roomId = liveRoom4.getRoomId();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                LivePlayerScene.LIZ.getClass();
                LivePlayerView livePlayerView = new LivePlayerView(context, C284040Axz.LIZ(LivePlayerScene.LIZJ, String.valueOf(roomId)));
                this.x = livePlayerView;
                FrameLayout frameLayout2 = this.y;
                if (frameLayout2 != null) {
                    frameLayout2.addView(livePlayerView, new FrameLayout.LayoutParams(-1, -1));
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS39S0300000_42(this, awemeLIZJ, this, 2));
            return;
        }
        setVisibility(8);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws JSONException {
        HashSet hashSet;
        String string;
        Integer numValueOf;
        String str;
        String str2;
        Object obj;
        String backendType;
        String poiId;
        String str3;
        String str4;
        String string2;
        Room room;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        IRoom liveRoom;
        super.onAttachedToWindow();
        if (this.H) {
            getLiveStream();
        }
        Object obj2 = getDitoViewModel().z.get("grid_mob_set");
        String cityCode = null;
        if ((obj2 instanceof HashSet) && (hashSet = (HashSet) obj2) != null) {
            Aweme aweme = getAweme();
            if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
                string = Long.valueOf(liveRoom.getRoomId()).toString();
            } else {
                string = null;
            }
            if (!TextUtils.isEmpty(string)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string);
                sb.append(this.F);
                String strRelease = StringBuilderCache.release(sb);
                if (!hashSet.contains(strRelease)) {
                    hashSet.add(strRelease);
                    Aweme aweme2 = getAweme();
                    if (aweme2 != null) {
                        IRoom liveRoom2 = aweme2.getLiveRoom();
                        if (liveRoom2 != null) {
                            numValueOf = Integer.valueOf(liveRoom2.getUserCount());
                        } else {
                            numValueOf = null;
                        }
                        JSONObject jSONObject = new JSONObject();
                        PoiBundle poiBundle = this.v;
                        String str5 = "";
                        if (poiBundle == null || (str = poiBundle.from) == null) {
                            str = "";
                        }
                        jSONObject.put("poi_enter_page", str);
                        PoiBundle poiBundle2 = this.v;
                        if (poiBundle2 == null || (str2 = poiBundle2.enterMethod) == null) {
                            str2 = "";
                        }
                        jSONObject.put("poi_enter_method", str2);
                        PoiDetail poiDetail = this.w;
                        if (poiDetail != null) {
                            cityCode = poiDetail.getCityCode();
                        }
                        boolean zLIZJ = C160M.LIZJ(cityCode);
                        String str6 = ProfileManager.VERSION;
                        if (!zLIZJ) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        jSONObject.put("page_poi_device_samecity", obj);
                        PoiDetail poiDetail2 = this.w;
                        if (poiDetail2 == null || (backendType = poiDetail2.getBackendType()) == null) {
                            backendType = "";
                        }
                        jSONObject.put("page_poi_backend_type", backendType);
                        PoiDetail poiDetail3 = this.w;
                        if (poiDetail3 == null || (poiId = poiDetail3.getPoiId()) == null) {
                            poiId = "";
                        }
                        jSONObject.put("page_poi_id", poiId);
                        jSONObject.put("rank_index", String.valueOf(getPosition() + 1));
                        if (numValueOf != null && numValueOf.intValue() >= 5) {
                            str3 = "people_num";
                        } else {
                            str3 = "null";
                        }
                        jSONObject.put("display_type", str3);
                        IRoom liveRoom3 = aweme2.getLiveRoom();
                        if (liveRoom3 == null || (room = AwemeUtilsKt.toRoom(liveRoom3)) == null || (roomSpecificSceneTypeInfo = room.sceneTypeInfo) == null || !roomSpecificSceneTypeInfo.isLife()) {
                            str6 = "0";
                        }
                        if (this.F) {
                            str4 = "city_live_feeds";
                        } else {
                            str4 = "city_rec_feeds";
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("anchor_id", aweme2.getAuthorUid());
                        IRoom liveRoom4 = aweme2.getLiveRoom();
                        if (liveRoom4 != null && (string2 = Long.valueOf(liveRoom4.getRoomId()).toString()) != null) {
                            str5 = string2;
                        }
                        eventMapBuilderNewBuilder.appendParam("room_id", str5);
                        eventMapBuilderNewBuilder.appendParam("action_type", "click");
                        eventMapBuilderNewBuilder.appendParam("is_life", str6);
                        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "poi_page");
                        eventMapBuilderNewBuilder.appendParam("enter_method", str4);
                        eventMapBuilderNewBuilder.appendParam("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
                        if (!(!mapCreateReportParams.isEmpty())) {
                            PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
                            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                            mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
                        }
                        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                            if (entry.getValue() != null) {
                                eventMapBuilderNewBuilder.appendParam(entry.getKey(), String.valueOf(entry.getValue()));
                            }
                        }
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        C1002310c54.LIZJ("livesdk_live_show", mapBuilder);
                    }
                }
            }
        }
    }

    public void setAweme(Aweme aweme) {
        this.K = aweme;
    }

    @Override // X.InterfaceC1917140zsb
    public void setHalfShown(boolean z) {
        this.I = z;
    }

    @Override // X.InterfaceC1917140zsb
    public void setRandomSelected(boolean z) {
        this.L = z;
    }

    @Override // X.InterfaceC1917140zsb
    public void setStatus(int i) {
        this.f9566J = i;
    }

    @Override // X.InterfaceC1917140zsb
    public final void LJJIII(int i) {
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        if (this.H && (livePlayerView = this.x) != null && (client = livePlayerView.getClient()) != null) {
            client.resume();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.p.com3.PoiCityLiveDitoView", "com_ss_android_ugc_aweme_dito_poi_component_PoiCityLiveDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
