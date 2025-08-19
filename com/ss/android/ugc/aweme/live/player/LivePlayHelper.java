package com.ss.android.ugc.aweme.live.player;

import X.C0ZP4;
import X.C0ZTC;
import X.C0ZTJ;
import X.C0ZUU;
import X.C0ZUV;
import X.C0ZVU;
import X.C1776360wDX;
import X.C1EWD;
import X.C2134008Hn;
import X.C2206508dw;
import X.C269030AZm;
import X.C284070Ay2;
import X.C846090X0y;
import X.C903750ZQs;
import X.C904840ZUx;
import X.C907730ZcW;
import X.C912940Zkv;
import X.C914630Zne;
import X.C915890Zpg;
import X.InterfaceC21043117Gg;
import X.InterfaceC284080Ay3;
import X.InterfaceC669630Q8g;
import X.InterfaceC903910ZRi;
import X.InterfaceC906620Zaj;
import X.InterfaceC908850ZeK;
import X.InterfaceC909070Zeg;
import X.InterfaceC909140Zen;
import X.InterfaceC909240Zex;
import X.InterfaceC925600a5L;
import Y.AObjectS157S0100000_19;
import Y.AUListenerS207S0100000_22;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.depend.model.live.PicoInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.android.livesdkapi.preview.IPreviewSeiService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.PlayerClientType;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.livesdk.impl.VrPerviewEffectInitilizer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.player.LivePlayHelper;
import com.ss.android.ugc.aweme.live.settings.SearchLiveCoverOpt;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LivePlayHelper implements InterfaceC909240Zex, InterfaceC909140Zen, InterfaceC909070Zeg, InterfaceC21043117Gg, InterfaceC284080Ay3 {
    public static final boolean w;
    public final Runnable a;
    public boolean b;
    public Room e;
    public FrameLayout f;
    public C2134008Hn g;
    public IRenderView j;
    public LivePlayerView k;
    public InterfaceC906620Zaj l;

    /* renamed from: m, reason: collision with root package name */
    public ILivePlayerClient f11056m;
    public C284070Ay2 n;
    public InterfaceC908850ZeK o;
    public C907730ZcW p;
    public long q;
    public float r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public List<? extends SeiRegion> f11057t;
    public String u;
    public String v;
    public boolean c = true;
    public boolean d = true;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(941));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(940));

    @Override // X.InterfaceC21043117Gg
    public final void F4(String str) {
    }

    @Override // X.InterfaceC909070Zeg
    public final void K(String str) {
    }

    @Override // X.InterfaceC284080Ay3
    public final void LIZIZ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // X.InterfaceC284080Ay3
    public final void LIZJ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // X.InterfaceC21043117Gg
    public final void LJLL(VideoStateSeiData videoStateSeiData) {
    }

    @Override // X.InterfaceC909140Zen
    public final boolean Pd(int i, int i2) {
        return true;
    }

    @Override // X.InterfaceC21043117Gg
    public final void ca(String str) {
    }

    @Override // X.InterfaceC21043117Gg
    public final void db(String str) {
    }

    @Override // X.InterfaceC21043117Gg
    public final void oa(JSONObject seiObj) {
        Intrinsics.checkNotNullParameter(seiObj, "seiObj");
    }

    @Override // X.InterfaceC21043117Gg
    public final /* synthetic */ void s7(String str) {
    }

    @Override // X.InterfaceC909240Zex
    public final InterfaceC669630Q8g LJJIIJZLJL() {
        return this.g;
    }

    @Override // X.InterfaceC909240Zex
    public final ILivePlayerClient getLivePlayerClient() {
        return this.f11056m;
    }

    @Override // X.InterfaceC909240Zex
    public final LivePlayerView getPlayerView() {
        return this.k;
    }

    static {
        Boolean value = C904840ZUx.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        w = value.booleanValue();
    }

    @Override // X.InterfaceC909240Zex
    public final void stop() {
        LivePlayerView livePlayerView = this.k;
        if (livePlayerView != null) {
            livePlayerView.stop();
        } else {
            ILivePlayerClient iLivePlayerClient = this.f11056m;
            if (iLivePlayerClient != null) {
                iLivePlayerClient.stop();
            }
        }
        this.q = -1L;
        LJIIL();
    }

    public final void LJIIL() {
        LivePlayerView livePlayerView;
        ViewGroup viewGroup;
        ILivePlayerClient iLivePlayerClient = this.f11056m;
        if ((iLivePlayerClient != null && iLivePlayerClient.getStopBarrier()) || (livePlayerView = this.k) == null) {
            return;
        }
        livePlayerView.setVisibility(8);
        LivePlayerView livePlayerView2 = this.k;
        ViewParent parent = null;
        if (livePlayerView2 != null) {
            parent = livePlayerView2.getParent();
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.k);
        }
    }

    @Override // X.InterfaceC909240Zex
    public final boolean showCover() {
        ILivePlayerClient iLivePlayerClient = this.f11056m;
        if (iLivePlayerClient != null && iLivePlayerClient.getStopBarrier()) {
            return false;
        }
        C907730ZcW c907730ZcW = this.p;
        if (c907730ZcW != null && c907730ZcW.LIZ != null) {
            c907730ZcW.LIZ();
            C2206508dw c2206508dw = c907730ZcW.LIZJ;
            if (c2206508dw != null) {
                c2206508dw.setVisibility(0);
                c2206508dw.setAlpha(1.0f);
            }
        }
        return true;
    }

    public final C0ZUV LJIIIZ() {
        String multiStreamDefaultQualitySdkKey;
        C0ZUV c0zuv;
        ILiveMiscService iLiveMiscServiceLIZJ;
        Room room = this.e;
        if (room == null || (multiStreamDefaultQualitySdkKey = room.getMultiStreamDefaultQualitySdkKey()) == null) {
            multiStreamDefaultQualitySdkKey = "origin";
        }
        C0ZTJ c0ztj = (C0ZTJ) this.h.getValue();
        if (c0ztj == null || (c0zuv = c0ztj.LIZLLL(this.e, multiStreamDefaultQualitySdkKey)) == null) {
            c0zuv = new C0ZUV(multiStreamDefaultQualitySdkKey, "4", null, 12);
        }
        Room room2 = this.e;
        if (room2 != null && room2.isMergeVSRoom() && Intrinsics.areEqual(c0zuv.LIZIZ, ProfileManager.VERSION) && (iLiveMiscServiceLIZJ = C912940Zkv.LIZJ()) != null) {
            iLiveMiscServiceLIZJ.setLiveProperties("live_vs_use_default_resolution", Boolean.FALSE);
        }
        this.u = c0zuv.LIZIZ;
        this.v = c0zuv.LIZJ;
        return c0zuv;
    }

    @Override // X.InterfaceC909240Zex
    public final void destroy() {
        Context context;
        LivePlayerView livePlayerView = this.k;
        if (livePlayerView != null) {
            livePlayerView.release();
        } else {
            ILivePlayerClient iLivePlayerClient = this.f11056m;
            if (iLivePlayerClient != null) {
                FrameLayout frameLayout = this.f;
                if (frameLayout != null) {
                    context = frameLayout.getContext();
                } else {
                    context = null;
                }
                iLivePlayerClient.stopAndRelease(context);
            }
        }
        ILivePlayerClient iLivePlayerClient2 = this.f11056m;
        if (iLivePlayerClient2 != null && iLivePlayerClient2.getStopBarrier()) {
            return;
        }
        this.f11056m = null;
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L == null || !((Boolean) interfaceC925600a5L.getLiveSettingValue("live_detail_surfaceview", Boolean.FALSE)).booleanValue()) {
            LJIIL();
        }
        C907730ZcW c907730ZcW = this.p;
        if (c907730ZcW != null) {
            c907730ZcW.LIZ();
            c907730ZcW.LIZIZ = null;
            c907730ZcW.LIZLLL = null;
        }
        this.p = null;
    }

    public final HashMap<String, String> LJII() {
        String idStr;
        String string;
        String log_pb;
        String str;
        String string2;
        User owner;
        HashMap<String, String> map = new HashMap<>();
        Room room = this.e;
        String str2 = "";
        if (room == null || (owner = room.getOwner()) == null || (idStr = owner.getIdStr()) == null) {
            idStr = "";
        }
        map.put("anchor_id", idStr);
        Room room2 = this.e;
        if (room2 == null || (string = Long.valueOf(room2.getId()).toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        Room room3 = this.e;
        if (room3 == null || (log_pb = room3.getLog_pb()) == null) {
            log_pb = "";
        }
        map.put("room_log_pb", log_pb);
        map.put("action_type", "click");
        map.put("enter_from_merge", "live_cover");
        map.put("enter_method", "live_cell");
        Room room4 = this.e;
        if (room4 != null && room4.isMergeVSRoom()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_vs", str);
        Room room5 = this.e;
        if (room5 != null && (string2 = Integer.valueOf(room5.getVRType()).toString()) != null) {
            str2 = string2;
        }
        map.put("vr_type", str2);
        map.put("resolution_strategy", this.u);
        map.put("strategy_info", this.v);
        return map;
    }

    public static IRenderView.RenderViewType LJIIIIZZ(Room room) {
        boolean z;
        if (room != null && room.liveTypeAudio) {
            z = true;
        } else {
            z = false;
        }
        if (ABManager.getInstance().getIntValue(true, "live_share_player_opt", 31744, 1) == 1 && !z) {
            return IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW;
        }
        return IRenderView.RenderViewType.TEXTURE_VIEW;
    }

    @Override // X.InterfaceC909240Zex
    public final void LJJIIZI(InterfaceC906620Zaj interfaceC906620Zaj) {
        this.l = interfaceC906620Zaj;
        long j = this.s;
        if (j != 0) {
            interfaceC906620Zaj.LIZ(j, true);
            this.s = 0L;
        }
    }

    @Override // X.InterfaceC909240Zex
    public final void setMute(boolean z) {
        try {
            if (z) {
                ILivePlayerClient iLivePlayerClient = this.f11056m;
                if (iLivePlayerClient != null) {
                    iLivePlayerClient.mute("LivePlayHelper.setMute");
                    return;
                }
                return;
            }
            ILivePlayerClient iLivePlayerClient2 = this.f11056m;
            if (iLivePlayerClient2 != null) {
                iLivePlayerClient2.unmute("LivePlayHelper.setMute");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.pl.liv198", "semut", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("LivePlayHelper", Log.getStackTraceString(e));
        }
    }

    public LivePlayHelper(Runnable runnable) {
        this.a = runnable;
        TuplesKt.to(0, 0);
        this.q = -1L;
        System.currentTimeMillis();
        this.r = 16.0f;
        this.u = GeckoXAdapter.INVALID_BUCKET_ID;
        this.v = "";
    }

    public final void LJFF(FrameLayout frameLayout) {
        if (frameLayout != null && frameLayout.indexOfChild(this.k) < 0) {
            LJIIL();
            LivePlayerView livePlayerView = this.k;
            if (livePlayerView != null) {
                livePlayerView.setVisibility(0);
            }
            C907730ZcW c907730ZcW = this.p;
            if (c907730ZcW != null && frameLayout.indexOfChild(c907730ZcW.LIZJ) > -1) {
                C907730ZcW c907730ZcW2 = this.p;
                if (c907730ZcW2 != null) {
                    frameLayout.addView(this.k, frameLayout.indexOfChild(c907730ZcW2.LIZJ));
                    return;
                }
                return;
            }
            Room room = this.e;
            if (room != null && room.getLiveRoomMode() == LiveRoomMode.Audio.getValue()) {
                frameLayout.addView(this.k, 0);
            } else {
                frameLayout.addView(this.k);
            }
        }
    }

    @Override // X.InterfaceC909240Zex
    public final void LJJJJZ(boolean z) {
        AnimatorSet animatorSet;
        long j;
        final C907730ZcW c907730ZcW = this.p;
        if (c907730ZcW != null && c907730ZcW.LIZJ != null) {
            if (z) {
                Lazy lazy = SearchLiveCoverOpt.LIZ;
                if (((Number) lazy.getValue()).intValue() != 1) {
                    C2206508dw c2206508dw = c907730ZcW.LIZJ;
                    if (c2206508dw != null && c2206508dw.getVisibility() == 0) {
                        if (c907730ZcW.LIZLLL == null) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            Animator[] animatorArr = new Animator[2];
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            long j2 = 300;
                            if (((Number) lazy.getValue()).intValue() != 2) {
                                j = 500;
                            } else {
                                j = 300;
                            }
                            valueAnimatorOfFloat.setDuration(j);
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS207S0100000_22(c907730ZcW, 20));
                            animatorArr[0] = valueAnimatorOfFloat;
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            int iIntValue = ((Number) lazy.getValue()).intValue();
                            if (iIntValue != 2) {
                                if (iIntValue != 3) {
                                    j2 = 1000;
                                } else {
                                    j2 = 500;
                                }
                            }
                            valueAnimatorOfFloat2.setDuration(j2);
                            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS207S0100000_22(c907730ZcW, 21));
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0ZcV
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation, boolean z2) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    C2206508dw c2206508dw2 = c907730ZcW.LIZJ;
                                    if (c2206508dw2 != null) {
                                        c2206508dw2.setVisibility(8);
                                    }
                                    C2206508dw c2206508dw3 = c907730ZcW.LIZJ;
                                    if (c2206508dw3 != null) {
                                        c2206508dw3.d = 1.0f;
                                        RemoteImageView remoteImageView = c2206508dw3.b;
                                        if (remoteImageView != null) {
                                            remoteImageView.setAlpha(1.0f);
                                        }
                                    }
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation, boolean z2) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    C2206508dw c2206508dw2 = c907730ZcW.LIZJ;
                                    if (c2206508dw2 != null) {
                                        c2206508dw2.setVisibility(0);
                                    }
                                    C2206508dw c2206508dw3 = c907730ZcW.LIZJ;
                                    if (c2206508dw3 != null) {
                                        c2206508dw3.d = 1.0f;
                                        RemoteImageView remoteImageView = c2206508dw3.b;
                                        if (remoteImageView != null) {
                                            remoteImageView.setAlpha(1.0f);
                                        }
                                    }
                                }
                            });
                            animatorArr[1] = valueAnimatorOfFloat2;
                            animatorSet2.playTogether(animatorArr);
                            c907730ZcW.LIZLLL = animatorSet2;
                        }
                        AnimatorSet animatorSet3 = c907730ZcW.LIZLLL;
                        if ((animatorSet3 != null && animatorSet3.isRunning()) || (animatorSet = c907730ZcW.LIZLLL) == null) {
                            return;
                        }
                        animatorSet.start();
                        return;
                    }
                    return;
                }
            }
            c907730ZcW.LIZ();
            C2206508dw c2206508dw2 = c907730ZcW.LIZJ;
            if (c2206508dw2 == null) {
                return;
            }
            c2206508dw2.setVisibility(8);
        }
    }

    @Override // X.InterfaceC909140Zen
    public final void onSeiUpdated(SeiAppData seiAppData) {
        int i = 0;
        if (seiAppData.LJFF() != null && (!r0.isEmpty())) {
            List<SeiRegion> listLJFF = seiAppData.LJFF();
            List<? extends SeiRegion> list = this.f11057t;
            if (list != null && list.size() == listLJFF.size()) {
                List<? extends SeiRegion> listEmptyList = this.f11057t;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Intrinsics.checkNotNull(listLJFF);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
                Iterator<T> it = listEmptyList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((SeiRegion) it.next()).uidStr);
                }
                Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
                mutableSet.size();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
                Iterator<T> it2 = listLJFF.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((SeiRegion) it2.next()).uidStr);
                }
                mutableSet.addAll(arrayList2);
                mutableSet.size();
            }
            this.f11057t = listLJFF;
            int size = listLJFF.size();
            HashMap map = new HashMap();
            for (int i2 = 0; i2 < size; i2++) {
                SeiRegion seiRegion = listLJFF.get(i2);
                seiRegion.getInteractId().toString();
                map.put(seiRegion.getInteractId(), Integer.valueOf(seiRegion.getType()));
            }
        }
        Integer numValueOf = Integer.valueOf(seiAppData.LJIILIIL());
        Object[] objArr = {7, 9};
        TransmitHandler transmitHandler = C915890Zpg.LIZ;
        Intrinsics.checkNotNullParameter(numValueOf, "<this>");
        while (!Intrinsics.areEqual(objArr[i], numValueOf) && (i = i + 1) < 2) {
        }
        if (seiAppData.LIZLLL() != 0) {
            seiAppData.LIZLLL();
        }
    }

    public static String LJIIJ(Room room, C0ZP4 c0zp4) {
        LivePlayerScene.LIZ.getClass();
        if (!Intrinsics.areEqual(c0zp4, LivePlayerScene.LJIIIZ) && !Intrinsics.areEqual(c0zp4, LivePlayerScene.LJIIJJI)) {
            String multiStreamData = room.getMultiStreamData();
            Intrinsics.checkNotNull(multiStreamData);
            return multiStreamData;
        }
        String compoundStreamData = room.getCompoundStreamData();
        Intrinsics.checkNotNull(compoundStreamData);
        return compoundStreamData;
    }

    @Override // X.InterfaceC909240Zex
    public final void LJJIJIIJI(Room room, FrameLayout frameLayout) {
        ScalingUtils.ScaleType CENTER_INSIDE;
        ViewParent parent;
        ViewGroup viewGroup;
        Context context;
        Intrinsics.checkNotNullParameter(room, "room");
        if (this.p == null) {
            this.p = new C907730ZcW();
        }
        ImageModel cover = room.getCover();
        User owner = room.getOwner();
        if (cover == null) {
            if (owner != null && owner.getAvatarLarge() != null) {
                cover = owner.getAvatarLarge();
            } else {
                cover = null;
            }
        }
        C907730ZcW c907730ZcW = this.p;
        if (c907730ZcW != null) {
            UrlModel urlModelLIZIZ = C269030AZm.LIZIZ(cover);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
            Intrinsics.checkNotNullParameter(scaleType, "scaleType");
            c907730ZcW.LIZ = urlModelLIZIZ;
            c907730ZcW.LIZIZ = frameLayout;
            if (frameLayout != null) {
                if (c907730ZcW.LIZJ == null) {
                    FrameLayout frameLayout2 = c907730ZcW.LIZIZ;
                    if (frameLayout2 != null) {
                        context = frameLayout2.getContext();
                    } else {
                        context = null;
                    }
                    Intrinsics.checkNotNull(context);
                    c907730ZcW.LIZJ = new C2206508dw(context);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                C2206508dw c2206508dw = c907730ZcW.LIZJ;
                if (c2206508dw != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2206508dw, layoutParams);
                    c2206508dw.setVisibility(0);
                }
                C2206508dw c2206508dw2 = c907730ZcW.LIZJ;
                if (c2206508dw2 != null && c907730ZcW.LIZIZ != null) {
                    c2206508dw2.setVisibility(8);
                    C2206508dw c2206508dw3 = c907730ZcW.LIZJ;
                    if (c2206508dw3 != null) {
                        parent = c2206508dw3.getParent();
                    } else {
                        parent = null;
                    }
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c907730ZcW.LIZJ);
                    }
                    FrameLayout frameLayout3 = c907730ZcW.LIZIZ;
                    if (frameLayout3 != null && frameLayout3.indexOfChild(c907730ZcW.LIZJ) < 0) {
                        C2206508dw c2206508dw4 = c907730ZcW.LIZJ;
                        if (c2206508dw4 != null) {
                            c2206508dw4.setVisibility(0);
                        }
                        FrameLayout frameLayout4 = c907730ZcW.LIZIZ;
                        if (frameLayout4 != null) {
                            frameLayout4.addView(c907730ZcW.LIZJ);
                        }
                    }
                }
                C2206508dw c2206508dw5 = c907730ZcW.LIZJ;
                if (c2206508dw5 != null) {
                    UrlModel urlModel = c907730ZcW.LIZ;
                    switch (C846090X0y.LIZ[scaleType.ordinal()]) {
                        case 1:
                            CENTER_INSIDE = ScalingUtils.ScaleType.FIT_XY;
                            Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "FIT_XY");
                            break;
                        case 2:
                            CENTER_INSIDE = ScalingUtils.ScaleType.FIT_START;
                            Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "FIT_START");
                            break;
                        case 3:
                            CENTER_INSIDE = ScalingUtils.ScaleType.FIT_CENTER;
                            Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "FIT_CENTER");
                            break;
                        case 4:
                            CENTER_INSIDE = ScalingUtils.ScaleType.FIT_END;
                            Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "FIT_END");
                            break;
                        case 5:
                            CENTER_INSIDE = ScalingUtils.ScaleType.CENTER;
                            Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER");
                            break;
                        case 6:
                            CENTER_INSIDE = ScalingUtils.ScaleType.CENTER_CROP;
                            Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER_CROP");
                            break;
                        case 7:
                            CENTER_INSIDE = ScalingUtils.ScaleType.CENTER_INSIDE;
                            Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER_INSIDE");
                            break;
                        default:
                            CENTER_INSIDE = ScalingUtils.ScaleType.CENTER_CROP;
                            Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER_CROP");
                            break;
                    }
                    c2206508dw5.c = 15;
                    c2206508dw5.d = 1.0f;
                    RemoteImageView remoteImageView = c2206508dw5.a;
                    if (remoteImageView != null) {
                        FrescoHelper.LIZLLL(remoteImageView, urlModel, remoteImageView.getWidth(), remoteImageView.getHeight(), new C1776360wDX(c2206508dw5.c));
                        GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                        if (hierarchy != null) {
                            hierarchy.setActualImageScaleType(CENTER_INSIDE);
                        }
                    }
                    RemoteImageView remoteImageView2 = c2206508dw5.b;
                    if (remoteImageView2 != null) {
                        FrescoHelper.LIZLLL(remoteImageView2, urlModel, remoteImageView2.getWidth(), remoteImageView2.getHeight(), null);
                        GenericDraweeHierarchy hierarchy2 = remoteImageView2.getHierarchy();
                        if (hierarchy2 != null) {
                            hierarchy2.setActualImageScaleType(CENTER_INSIDE);
                        }
                        remoteImageView2.setAlpha(1.0f);
                    }
                }
                if (c907730ZcW.LIZ != null) {
                    c907730ZcW.LIZ();
                    C2206508dw c2206508dw6 = c907730ZcW.LIZJ;
                    if (c2206508dw6 != null) {
                        c2206508dw6.setVisibility(0);
                        c2206508dw6.setAlpha(1.0f);
                    }
                }
            }
        }
    }

    public final void LJI(C0ZP4 c0zp4, long j, Context context) {
        PlayerClientType playerClientType;
        C0ZVU liveSettingService;
        Integer num;
        IRenderView iRenderView;
        ViewGroup viewGroup;
        View selfView;
        EpisodeMod episodeMod;
        C0ZP4 c0zp42 = c0zp4;
        Room room = this.e;
        if (room == null || context == null) {
            return;
        }
        if (this.j == null) {
            this.j = ((ILivePlayerService) this.i.getValue()).createRenderView(context, LJIIIIZZ(this.e));
        }
        LJIIL();
        EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
        int i = 2;
        if (episodeExtraInfo != null && (episodeMod = episodeExtraInfo.episodeMod) != null && episodeMod.episodeStage == 2) {
            playerClientType = PlayerClientType.FIRST_SHOW;
        } else {
            playerClientType = PlayerClientType.NORMAL;
        }
        LivePlayerScene.LIZ.getClass();
        if (Intrinsics.areEqual(c0zp42, LivePlayerScene.LJIILJJIL)) {
            this.c = false;
            this.d = false;
        }
        if (c0zp42 == null) {
            c0zp42 = LivePlayerScene.LJIIIZ;
        }
        C903750ZQs c903750ZQs = new C903750ZQs(c0zp42, String.valueOf(room.getId()), playerClientType, this.d, this.c, false, LJIIIIZZ(this.e), false, 1872);
        c903750ZQs.LJIIJ = j;
        LivePlayerView livePlayerView = new LivePlayerView(context, c903750ZQs);
        this.k = livePlayerView;
        IRenderView renderView = livePlayerView.getRenderView();
        if (renderView != null && (selfView = renderView.getSelfView()) != null) {
            selfView.setVisibility(8);
        }
        IRenderView iRenderView2 = this.j;
        ILivePlayerClient client = null;
        if (iRenderView2 != null && (!Intrinsics.areEqual(iRenderView2.getParent(), this.k))) {
            ViewParent parent = iRenderView2.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, iRenderView2.getSelfView());
            }
            LivePlayerView livePlayerView2 = this.k;
            if (livePlayerView2 != null) {
                livePlayerView2.addView(iRenderView2.getSelfView());
            }
            LivePlayerView livePlayerView3 = this.k;
            if (livePlayerView3 != null) {
                livePlayerView3.setRenderView(iRenderView2);
            }
        }
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null && (liveSettingService = interfaceC925600a5L.getLiveSettingService()) != null && (num = (Integer) liveSettingService.LIZ(new C914630Zne("live_feed_stream_surface_render", 0, 0, Integer.TYPE))) != null && num.intValue() > 0 && (iRenderView = this.j) != null) {
            iRenderView.setVisibility(0);
        }
        LivePlayerView livePlayerView4 = this.k;
        if (livePlayerView4 != null) {
            client = livePlayerView4.getClient();
        }
        this.f11056m = client;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        LivePlayerView livePlayerView5 = this.k;
        if (livePlayerView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView5, layoutParams);
            livePlayerView5.getRenderView().setLayoutParams(layoutParams);
            livePlayerView5.getRenderView().getSelfView().setTranslationX(0.0f);
            livePlayerView5.getRenderView().getSelfView().setTranslationY(0.0f);
            livePlayerView5.setVisibility(0);
            if (C0ZUU.LIZIZ()) {
                i = 0;
            }
            livePlayerView5.setScaleType(i);
        }
    }

    @Override // X.InterfaceC909240Zex
    public final void LJJIJIIJIL(PlayerConfig playerConfig, Room room, FrameLayout frameLayout, Function1<? super LifecycleOwner, Unit> function1) {
        InterfaceC908850ZeK interfaceC908850ZeKCreateLiveSeiHelper;
        Intrinsics.checkNotNullParameter(playerConfig, "playerConfig");
        Intrinsics.checkNotNullParameter(room, "room");
        if (frameLayout == null) {
            CrashlyticsWrapper.log(FunctoolsKt.LIZIZ(this), "liveStreamContainer is null");
            return;
        }
        this.c = playerConfig.LIZLLL;
        this.d = playerConfig.LJ;
        this.b = playerConfig.LIZ;
        this.r = playerConfig.LIZIZ;
        this.e = room;
        this.f = frameLayout;
        this.g = new C2134008Hn(frameLayout);
        LJIIJJI(this, playerConfig.LIZJ, function1, playerConfig.LJFF, 8);
        this.n = new C284070Ay2(this);
        IPreviewSeiService iPreviewSeiService = (IPreviewSeiService) ServiceManager.getService(IPreviewSeiService.class);
        if (iPreviewSeiService != null) {
            interfaceC908850ZeKCreateLiveSeiHelper = iPreviewSeiService.createLiveSeiHelper(this, this, this);
        } else {
            interfaceC908850ZeKCreateLiveSeiHelper = null;
        }
        this.o = interfaceC908850ZeKCreateLiveSeiHelper;
    }

    @Override // X.InterfaceC909240Zex
    public final void LJJIJ(boolean z, Room room, FrameLayout frameLayout, C0ZP4 scene, Function1<? super LifecycleOwner, Unit> function1) {
        InterfaceC908850ZeK interfaceC908850ZeKCreateLiveSeiHelper;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (frameLayout == null) {
            CrashlyticsWrapper.log(FunctoolsKt.LIZIZ(this), "liveStreamContainer is null");
            return;
        }
        this.b = z;
        this.e = room;
        this.f = frameLayout;
        this.g = new C2134008Hn(frameLayout);
        LJIIJJI(this, scene, function1, 0L, 12);
        this.n = new C284070Ay2(this);
        IPreviewSeiService iPreviewSeiService = (IPreviewSeiService) ServiceManager.getService(IPreviewSeiService.class);
        if (iPreviewSeiService != null) {
            interfaceC908850ZeKCreateLiveSeiHelper = iPreviewSeiService.createLiveSeiHelper(this, this, this);
        } else {
            interfaceC908850ZeKCreateLiveSeiHelper = null;
        }
        this.o = interfaceC908850ZeKCreateLiveSeiHelper;
    }

    public static void LJIIJJI(final LivePlayHelper livePlayHelper, C0ZP4 c0zp4, final Function1 function1, long j, int i) {
        final boolean z;
        String string;
        final boolean z2;
        LiveData factor;
        Integer num;
        IPlayerLogger iPlayerLoggerLogger;
        InterfaceC903910ZRi interfaceC903910ZRiAppLog;
        Context context;
        Object context2;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        StreamUrl streamUrl;
        long j2 = j;
        if ((i & 4) != 0) {
            j2 = -1;
        }
        int iIntValue = 0;
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        livePlayHelper.getClass();
        String strLIZIZ = FunctoolsKt.LIZIZ(livePlayHelper);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("innerPlay: createNewPlayer ");
        sb.append(z);
        sb.append(", stream url ");
        Room room = livePlayHelper.e;
        JSONObject jSONObject = null;
        if (room != null && (streamUrl = room.getStreamUrl()) != null) {
            string = streamUrl.toString();
        } else {
            string = null;
        }
        sb.append(string);
        C1EWD.LIZJ(4, strLIZIZ, StringBuilderCache.release(sb));
        try {
            if (w) {
                FrameLayout frameLayout = livePlayHelper.f;
                if (frameLayout != null) {
                    context2 = frameLayout.getContext();
                } else {
                    context2 = null;
                }
                if ((context2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && !currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                    return;
                }
            }
            final Room room2 = livePlayHelper.e;
            if (room2 != null) {
                if (z) {
                    FrameLayout frameLayout2 = livePlayHelper.f;
                    if (frameLayout2 != null) {
                        context = frameLayout2.getContext();
                    } else {
                        context = null;
                    }
                    livePlayHelper.LJI(c0zp4, j2, context);
                    livePlayHelper.LJFF(livePlayHelper.f);
                }
                LivePlayerScene.LIZ.getClass();
                if (!Intrinsics.areEqual(c0zp4, LivePlayerScene.LJIIIZ) && !Intrinsics.areEqual(c0zp4, LivePlayerScene.LJIIJJI)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                String strLJIIJ = LJIIJ(room2, c0zp4);
                LiveRequest.Builder builder = new LiveRequest.Builder();
                builder.streamData(strLJIIJ);
                LiveMode streamType = room2.getStreamType();
                Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
                builder.LIZJ(C0ZTC.LIZ(streamType));
                builder.LJI = true;
                builder.mute(livePlayHelper.b);
                builder.LJIIJ = false;
                builder.LJIIJJI = livePlayHelper.r;
                String str = livePlayHelper.LJIIIZ().LIZ;
                if (str != null && str.length() > 0) {
                    builder.LIZIZ = str;
                }
                ILivePlayerClient iLivePlayerClient = livePlayHelper.f11056m;
                if (iLivePlayerClient != null && (iPlayerLoggerLogger = iLivePlayerClient.logger()) != null && (interfaceC903910ZRiAppLog = iPlayerLoggerLogger.appLog()) != null) {
                    interfaceC903910ZRiAppLog.LJIIL(livePlayHelper.LJII());
                }
                VrPerviewEffectInitilizer vrPerviewEffectInitilizer = new VrPerviewEffectInitilizer();
                ILivePlayerClient iLivePlayerClient2 = livePlayHelper.f11056m;
                if (iLivePlayerClient2 != null) {
                    LiveRequest liveRequestBuild = builder.build();
                    liveRequestBuild.LJJIFFI = room2.getVRType();
                    IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                    if (iStrategyService != null && (factor = iStrategyService.getFactor("vr_stream_downgrade_level", (String) 0, false, true)) != null && (num = (Integer) factor.getValue()) != null) {
                        iIntValue = num.intValue();
                    }
                    liveRequestBuild.LJJI = iIntValue;
                    vrPerviewEffectInitilizer.LIZ(livePlayHelper.f11056m, liveRequestBuild, room2);
                    iLivePlayerClient2.stream(liveRequestBuild, new Function1<LifecycleOwner, Unit>() { // from class: com.ss.android.ugc.aweme.live.player.LivePlayHelper$innerPlay$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        /* JADX WARN: Type inference failed for: r5v0, types: [X.0Uc1] */
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(LifecycleOwner lifecycleOwner2) {
                            IRoomEventHub eventHub;
                            LifecycleOwner owner = lifecycleOwner2;
                            Intrinsics.checkNotNullParameter(owner, "owner");
                            if (z) {
                                final LivePlayHelper livePlayHelper2 = livePlayHelper;
                                Function1<LifecycleOwner, Unit> function12 = function1;
                                livePlayHelper2.getClass();
                                final ?? r5 = new Runnable() { // from class: X.0Uc1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                    }
                                };
                                ILivePlayerClient iLivePlayerClient3 = livePlayHelper2.f11056m;
                                if (iLivePlayerClient3 != null && (eventHub = iLivePlayerClient3.getEventHub()) != null) {
                                    eventHub.getFirstFrame().observe(owner, new Observer() { // from class: X.0Zai
                                        @Override // androidx.lifecycle.Observer
                                        public final void onChanged(Object obj) {
                                            Runnable runnable;
                                            Boolean bool = (Boolean) obj;
                                            if (bool != null) {
                                                bool.booleanValue();
                                                if (bool.booleanValue() && (runnable = livePlayHelper2.a) != null) {
                                                    runnable.run();
                                                }
                                                livePlayHelper2.getClass();
                                                InterfaceC906620Zaj interfaceC906620Zaj = livePlayHelper2.l;
                                                if (interfaceC906620Zaj != null) {
                                                    interfaceC906620Zaj.LIZ(System.currentTimeMillis(), bool.booleanValue());
                                                }
                                                if (livePlayHelper2.l == null && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                                                    livePlayHelper2.s = System.currentTimeMillis();
                                                }
                                            }
                                        }
                                    });
                                    eventHub.getPlayPrepared().observe(owner, new Observer() { // from class: X.0Uc0
                                        @Override // androidx.lifecycle.Observer
                                        public final void onChanged(Object obj) {
                                            Runnable runnable;
                                            Boolean bool = (Boolean) obj;
                                            if (bool != null) {
                                                bool.booleanValue();
                                                if (bool.booleanValue() && (runnable = r5) != null) {
                                                    runnable.run();
                                                }
                                            }
                                        }
                                    });
                                    eventHub.getSeiUpdate().observe(owner, new Observer() { // from class: X.0Zc1
                                        @Override // androidx.lifecycle.Observer
                                        public final void onChanged(Object obj) throws JSONException {
                                            String str2 = (String) obj;
                                            if (str2 != null) {
                                                InterfaceC906620Zaj interfaceC906620Zaj = livePlayHelper2.l;
                                                if (interfaceC906620Zaj != null) {
                                                    interfaceC906620Zaj.onSei(str2);
                                                }
                                                C284070Ay2 c284070Ay2 = livePlayHelper2.n;
                                                if (c284070Ay2 != null) {
                                                    c284070Ay2.LIZ(str2);
                                                }
                                                InterfaceC908850ZeK interfaceC908850ZeK = livePlayHelper2.o;
                                                if (interfaceC908850ZeK != null) {
                                                    interfaceC908850ZeK.updateSei(str2);
                                                }
                                                if (!TextUtils.isEmpty(str2)) {
                                                    try {
                                                        JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str2);
                                                        LivePlayHelper livePlayHelper3 = livePlayHelper2;
                                                        rawSeiJsonObject.optLong("ts", System.currentTimeMillis());
                                                        livePlayHelper3.getClass();
                                                        if (TextUtils.equals(rawSeiJsonObject.optString("source"), "TTLiveSDK_Android") || TextUtils.equals(rawSeiJsonObject.optString("source"), "TTLiveSDK_IOS") || TextUtils.equals(rawSeiJsonObject.optString("source"), "TTLiveSDK_Windows")) {
                                                            livePlayHelper2.getClass();
                                                        }
                                                    } catch (JSONException e) {
                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.pl.LivePlayHelper$registerPlayerEventListener$3", "ocha1", "org/json/JSONException", ProfileManager.VERSION);
                                                        CrashlyticsWrapper.log("LivePlayHelper", Log.getStackTraceString(e));
                                                    }
                                                }
                                            }
                                        }
                                    });
                                    eventHub.getVideoSizeChanged().observe(owner, new Observer() { // from class: X.0UWN
                                        @Override // androidx.lifecycle.Observer
                                        public final void onChanged(Object obj) {
                                            Pair pair = (Pair) obj;
                                            if (pair != null) {
                                                LivePlayHelper livePlayHelper3 = livePlayHelper2;
                                                ((Number) pair.getFirst()).intValue();
                                                livePlayHelper3.getClass();
                                                LivePlayHelper livePlayHelper4 = livePlayHelper2;
                                                ((Number) pair.getSecond()).intValue();
                                                livePlayHelper4.getClass();
                                            }
                                        }
                                    });
                                    eventHub.getStopped().observe(owner, new Observer() { // from class: X.0UWO
                                        @Override // androidx.lifecycle.Observer
                                        public final void onChanged(Object obj) {
                                            if (((Boolean) obj).booleanValue()) {
                                                livePlayHelper2.getClass();
                                            }
                                        }
                                    });
                                    eventHub.getPlayComplete().observe(owner, new AObjectS157S0100000_19(livePlayHelper2, 75));
                                }
                                if (function12 != null) {
                                    function12.invoke(owner);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
                PicoInfo picoInfo = room2.picoInfo;
                if (picoInfo != null) {
                    jSONObject = FormatExtensionKtKt.toJSONObject(picoInfo);
                }
                ILivePlayerClient iLivePlayerClient3 = livePlayHelper.f11056m;
                if (iLivePlayerClient3 != null) {
                    iLivePlayerClient3.updateVRBgImage(jSONObject);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.pl.liv198", "innpl", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("LivePlayHelper", Log.getStackTraceString(e));
        }
    }

    @Override // X.InterfaceC909240Zex
    public final void LJJIIZ(boolean z, C0ZP4 scene, Room room, FrameLayout frameLayout, String reason, Function1<? super LifecycleOwner, Unit> function1) {
        String string;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.e = room;
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeStreamUrl: start change url ");
        StreamUrl streamUrl = room.getStreamUrl();
        LifecycleOwner lifecycleOwner = null;
        if (streamUrl != null) {
            string = streamUrl.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", reason ");
        sb.append(reason);
        C1EWD.LIZJ(4, strLIZIZ, StringBuilderCache.release(sb));
        if (this.k == null) {
            String strLIZIZ2 = FunctoolsKt.LIZIZ(this);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("changeStreamUrl: player view is null, reason ");
            sb2.append(reason);
            C1EWD.LIZJ(4, strLIZIZ2, StringBuilderCache.release(sb2));
            return;
        }
        ILivePlayerClient iLivePlayerClient = this.f11056m;
        if (iLivePlayerClient == null) {
            String strLIZIZ3 = FunctoolsKt.LIZIZ(this);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("changeStreamUrl: player client is null, reason ");
            sb3.append(reason);
            C1EWD.LIZJ(4, strLIZIZ3, StringBuilderCache.release(sb3));
            return;
        }
        if (iLivePlayerClient.isPlaying()) {
            ILivePlayerClient iLivePlayerClient2 = this.f11056m;
            if (iLivePlayerClient2 != null) {
                iLivePlayerClient2.switchStreamData(LJIIJ(room, scene));
            }
            ILivePlayerClient iLivePlayerClient3 = this.f11056m;
            if (iLivePlayerClient3 != null) {
                lifecycleOwner = iLivePlayerClient3.getLifecycleOwner();
            }
            function1.invoke(lifecycleOwner);
            return;
        }
        LivePlayerView livePlayerView = this.k;
        if (livePlayerView != null) {
            livePlayerView.disableDelayStopOrRelease();
        }
        ILivePlayerClient iLivePlayerClient4 = this.f11056m;
        if (iLivePlayerClient4 != null) {
            iLivePlayerClient4.stop();
        }
        LJJIJ(z, room, frameLayout, scene, function1);
    }
}
