package com.ss.android.ugc.aweme.live.ui;

import X.C073D;
import X.C0XNL;
import X.C925280a4p;
import X.C930760aDf;
import X.InterfaceC2266921DhP;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSBar;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSItemBar;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.area.api.PreviewRoomApi;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LivePlayActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VSBarView extends FrameLayout implements View.OnClickListener {

    /* renamed from: t, reason: collision with root package name */
    public static final List<Long> f11064t = new ArrayList();
    public AlbumItem a;
    public EpisodeExtraInfo b;
    public Bundle c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final View h;
    public String i;
    public Map<String, String> j;
    public String k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f11065m;
    public boolean n;
    public String o;
    public final String p;
    public String q;
    public String r;
    public C073D s;

    public final void LJIIIIZZ() {
        C073D c073dLIZIZ;
        InterfaceC2266921DhP replayPlayService;
        if (this.s == null) {
            Lazy lazy = ServiceCache.LIZ;
            ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
            if (liveService != null && (replayPlayService = liveService.getReplayPlayService()) != null) {
                c073dLIZIZ = replayPlayService.LIZIZ();
            } else {
                c073dLIZIZ = null;
            }
            this.s = c073dLIZIZ;
        }
    }

    private final String getContentType() {
        String str;
        String str2;
        Episode episode;
        VSBar vSBar;
        VSItemBar vSItemBar;
        Episode episode2;
        VSBar vSBar2;
        VSItemBar vSItemBar2;
        VSBar vSBar3;
        VSItemBar vSItemBar3;
        VSBar vSBar4;
        VSItemBar vSItemBar4;
        EpisodeExtraInfo episodeExtraInfo = this.b;
        String str3 = null;
        if (episodeExtraInfo != null && (vSBar4 = episodeExtraInfo.vsBar) != null && (vSItemBar4 = vSBar4.itemBar) != null) {
            str = vSItemBar4.contentType;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            EpisodeExtraInfo episodeExtraInfo2 = this.b;
            if (episodeExtraInfo2 != null && (vSBar3 = episodeExtraInfo2.vsBar) != null && (vSItemBar3 = vSBar3.itemBar) != null) {
                str3 = vSItemBar3.contentType;
            }
            Intrinsics.checkNotNull(str3);
            return str3;
        }
        AlbumItem albumItem = this.a;
        if (albumItem != null && (episode2 = albumItem.episode) != null && (vSBar2 = episode2.vsBar) != null && (vSItemBar2 = vSBar2.itemBar) != null) {
            str2 = vSItemBar2.contentType;
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            AlbumItem albumItem2 = this.a;
            if (albumItem2 != null && (episode = albumItem2.episode) != null && (vSBar = episode.vsBar) != null && (vSItemBar = vSBar.itemBar) != null) {
                str3 = vSItemBar.contentType;
            }
            Intrinsics.checkNotNull(str3);
            return str3;
        }
        return "";
    }

    public final void LIZ() {
        Episode episode;
        VSBar vSBar;
        VSItemBar vSItemBar;
        VSBar vSBar2;
        VSItemBar vSItemBar2;
        EpisodeExtraInfo episodeExtraInfo = this.b;
        if (episodeExtraInfo != null && (vSBar2 = episodeExtraInfo.vsBar) != null && (vSItemBar2 = vSBar2.itemBar) != null) {
            Bundle bundle = this.c;
            if (bundle != null) {
                bundle.putLong("multitab_select_tabid", vSItemBar2.tabId);
            }
            Bundle bundle2 = this.c;
            if (bundle2 != null) {
                bundle2.putLong("collection_id", vSItemBar2.collectionId);
            }
        }
        AlbumItem albumItem = this.a;
        if (albumItem != null && (episode = albumItem.episode) != null && (vSBar = episode.vsBar) != null && (vSItemBar = vSBar.itemBar) != null) {
            Bundle bundle3 = this.c;
            if (bundle3 != null) {
                bundle3.putLong("multitab_select_tabid", vSItemBar.tabId);
            }
            Bundle bundle4 = this.c;
            if (bundle4 != null) {
                bundle4.putLong("collection_id", vSItemBar.collectionId);
            }
        }
    }

    public final void LIZIZ() {
        IRoom iRoom;
        IBaseStreamUrl streamUrl;
        EpisodeMod episodeModLIZIZ;
        AlbumItem albumItem;
        VSCameraInfo vSCameraInfoLJFF;
        AlbumItem albumItem2;
        IRoom iRoom2;
        Room room;
        StreamUrl streamUrl2;
        VSCameraInfo vSCameraInfoLJFF2;
        IBaseStreamUrl iBaseStreamUrl;
        AlbumItem albumItem3 = this.a;
        if (albumItem3 != null && (episodeModLIZIZ = C930760aDf.LIZIZ(albumItem3)) != null && episodeModLIZIZ.episodeStage == 1 && (albumItem = this.a) != null && (vSCameraInfoLJFF = C930760aDf.LJFF(albumItem)) != null && vSCameraInfoLJFF.cameraId > 0 && (albumItem2 = this.a) != null && (iRoom2 = albumItem2.room) != null && (room = (Room) ModelUtilsKt.LIZ(Room.class, iRoom2)) != null) {
            AlbumItem albumItem4 = this.a;
            if (albumItem4 != null && (vSCameraInfoLJFF2 = C930760aDf.LJFF(albumItem4)) != null && (iBaseStreamUrl = vSCameraInfoLJFF2.streamUrl) != null) {
                streamUrl2 = (StreamUrl) ModelUtilsKt.LIZ(StreamUrl.class, iBaseStreamUrl);
            } else {
                streamUrl2 = null;
            }
            room.setStreamUrl(streamUrl2);
        }
        AlbumItem albumItem5 = this.a;
        if (albumItem5 != null && (iRoom = albumItem5.room) != null && (streamUrl = iRoom.getStreamUrl()) != null) {
            Bundle bundle = this.c;
            if (bundle != null) {
                bundle.putString("live.intent.extra.PULL_STREAM_DATA", streamUrl.getMultiStreamData());
            }
            Bundle bundle2 = this.c;
            if (bundle2 != null) {
                bundle2.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", streamUrl.getMultiStreamDefaultQualitySdkKey());
            }
        }
    }

    public final void LJ() {
        IRoom iRoom;
        AlbumItem albumItem = this.a;
        if (albumItem != null && (iRoom = albumItem.room) != null && iRoom.getStreamUrl() == null) {
            PreviewRoomApi.LIZ.getClass();
            this.f11065m = C925280a4p.LIZ().fetchRoomInfo(iRoom.getRoomId(), "vs_bar_preview").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS906S0100000_22(this, 609), 172), new AConsumerS106S0100000_19((Function1) AFLambdaS380S0000000_22.get$arr$(235), 172));
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, VSBarView.class.getName());
            LIZJ(this, view);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ui.vsb", "com_ss_android_ugc_aweme_live_ui_VSBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSBarView(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = "";
        this.p = BottomBarName.SHOW.getNameValue();
        this.q = "";
        this.r = "";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2285, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._43k_res_0x7f0ac94f);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._47a_res_0x7f0ac9ed);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._46__res_0x7f0ac9eb);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._43l_res_0x7f0ac950);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._46v_res_0x7f0ac9d9);
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        }
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.0aDi
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                CharSequence text;
                CharSequence string;
                Object tag;
                CharSequence text2;
                CharSequence text3;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
                TextView textView = this.a.d;
                CharSequence text4 = null;
                if (textView != null) {
                    text = textView.getText();
                } else {
                    text = null;
                }
                if (!TextUtils.isEmpty(text)) {
                    TextView textView2 = this.a.d;
                    if (textView2 != null) {
                        string = textView2.getText();
                    } else {
                        string = null;
                    }
                } else {
                    TextView textView3 = this.a.d;
                    if (textView3 == null || (tag = textView3.getTag()) == null || (string = tag.toString()) == null) {
                        string = "";
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) string);
                sb.append(' ');
                TextView textView4 = this.a.f;
                if (textView4 != null) {
                    text2 = textView4.getText();
                } else {
                    text2 = null;
                }
                sb.append((Object) text2);
                sb.append(' ');
                TextView textView5 = this.a.e;
                if (textView5 != null) {
                    text3 = textView5.getText();
                } else {
                    text3 = null;
                }
                sb.append((Object) text3);
                sb.append(' ');
                TextView textView6 = this.a.g;
                if (textView6 != null) {
                    text4 = textView6.getText();
                }
                sb.append((Object) text4);
                info.setContentDescription(StringBuilderCache.release(sb));
            }
        });
    }

    public final void LJFF(Long l) {
        Episode episode;
        EpisodeMod episodeMod;
        Episode episode2;
        String strLIZJ;
        Bundle bundle;
        if (l != null && this.c != null) {
            AlbumItem albumItem = this.a;
            if (albumItem != null && (episode = albumItem.episode) != null && (episodeMod = episode.episodeMod) != null && episodeMod.episodeStage == 4) {
                LJIIIIZZ();
                AlbumItem albumItem2 = this.a;
                if (albumItem2 != null && (episode2 = albumItem2.episode) != null) {
                    long id = episode2.getId();
                    C073D c073d = this.s;
                    if (c073d != null && (strLIZJ = c073d.LIZJ(id)) != null && (bundle = this.c) != null) {
                        bundle.putString("live.intent.extra.VIDEO_MODEL", strLIZJ);
                    }
                }
            }
            Bundle bundle2 = this.c;
            if (bundle2 != null) {
                bundle2.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
            }
            LivePlayActivity.L4(l.longValue(), this.c, getContext());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x02b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(boolean r25) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.ui.VSBarView.LJI(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setBlockContent(int r19) {
        /*
            Method dump skipped, instructions count: 1169
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.ui.VSBarView.setBlockContent(int):void");
    }

    public static void LIZJ(VSBarView vSBarView, View view) {
        EpisodeMod episodeModLIZIZ;
        Integer numValueOf;
        Long lValueOf;
        Episode episode;
        Long lLIZ;
        Long lLIZ2;
        vSBarView.LJI(false);
        AlbumItem albumItem = vSBarView.a;
        String simpleName = null;
        if (albumItem != null && (episodeModLIZIZ = C930760aDf.LIZIZ(albumItem)) != null && (numValueOf = Integer.valueOf(episodeModLIZIZ.episodeStage)) != null) {
            if (numValueOf.intValue() == 1) {
                vSBarView.LIZIZ();
                vSBarView.LIZ();
                AlbumItem albumItem2 = vSBarView.a;
                if (albumItem2 != null) {
                    lLIZ2 = C930760aDf.LIZ(albumItem2);
                } else {
                    lLIZ2 = null;
                }
                vSBarView.LJFF(lLIZ2);
            } else if (numValueOf.intValue() == 2) {
                vSBarView.LIZIZ();
                vSBarView.LIZ();
                AlbumItem albumItem3 = vSBarView.a;
                if (albumItem3 != null) {
                    lLIZ = C930760aDf.LIZ(albumItem3);
                } else {
                    lLIZ = null;
                }
                vSBarView.LJFF(lLIZ);
            } else if (numValueOf.intValue() == 4) {
                vSBarView.LIZ();
                AlbumItem albumItem4 = vSBarView.a;
                if (albumItem4 != null && (episode = albumItem4.episode) != null) {
                    lValueOf = Long.valueOf(episode.getId());
                } else {
                    lValueOf = null;
                }
                vSBarView.LJFF(lValueOf);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(vSBarView.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ui.vsb", "com_ss_android_ugc_aweme_live_ui_VSBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle LIZLLL(int r15, java.lang.Long r16) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.ui.VSBarView.LIZLLL(int, java.lang.Long):android.os.Bundle");
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0101, code lost:
    
        if (kotlin.collections.CollectionsKt___CollectionsKt.contains(r1, r0) != false) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.lang.String r16, java.util.Map<java.lang.String, java.lang.String> r17) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.ui.VSBarView.LJII(java.lang.String, java.util.Map):void");
    }
}
