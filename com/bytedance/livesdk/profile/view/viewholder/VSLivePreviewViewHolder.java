package com.bytedance.livesdk.profile.view.viewholder;

import X.AbstractC914530ZnU;
import X.C07V1;
import X.C0ZP5;
import X.C1621630sBy;
import X.C682060QiP;
import X.C903750ZQs;
import X.C913370Zlc;
import X.C913380Zld;
import X.C922720a0h;
import X.C922750a0k;
import X.C925570a5I;
import X.C930410aD6;
import X.C930750aDe;
import X.InterfaceC1621670sC2;
import X.InterfaceC930720aDb;
import X.InterfaceC931010aE4;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSWatermark;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSWatermarkIcon;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.PlayerClientType;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.profile.utils.VSItemType;
import com.bytedance.livesdk.profile.view.viewholder.VSLivePreviewViewHolder;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import com.bytedance.livesdk.view.LiveImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VSLivePreviewViewHolder extends AbstractC914530ZnU {
    public ILivePlayerClient A;
    public IRenderView B;
    public C922750a0k C;
    public IPaidLivePresenter D;
    public boolean E;
    public long F;
    public boolean G;
    public IMessageManager H;
    public final C922720a0h I;

    /* renamed from: J, reason: collision with root package name */
    public final C913370Zlc f7912J;
    public AlbumItem K;
    public HashMap<String, String> L;
    public final C913380Zld M;
    public final VSProgramViewModel c;
    public final float d;
    public final float e;
    public final AppCompatTextView f;
    public final AppCompatTextView g;
    public final LiveImageView h;
    public final FrameLayout i;
    public final RelativeLayout j;
    public final FrameLayout k;
    public final AppCompatTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final AppCompatTextView f7913m;
    public final AppCompatTextView n;
    public final AppCompatTextView o;
    public final ImageView p;
    public final LiveImageView q;
    public final View r;
    public final LiveImageView s;

    /* renamed from: t, reason: collision with root package name */
    public final AppCompatTextView f7914t;
    public final AppCompatTextView u;
    public final ImageView v;
    public final View w;
    public final View x;
    public final ViewGroup y;
    public LivePlayerView z;

    @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg
    public final void k2(InterfaceC930720aDb interfaceC930720aDb) {
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg
    public final void onViewRecycled() {
        q2();
    }

    public final boolean o2() {
        AlbumItem albumItem = this.K;
        if (albumItem != null && C930750aDe.LJ(albumItem) == VSItemType.FIRST_SHOW) {
            return true;
        }
        return false;
    }

    public final void r2() {
        ViewGroup viewGroup;
        LivePlayerView livePlayerView = this.z;
        if (livePlayerView != null) {
            livePlayerView.setVisibility(8);
            ViewParent parent = livePlayerView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.z);
            }
        }
    }

    public final void l2() {
        InterfaceC931010aE4 interfaceC931010aE4;
        long id;
        AlbumItem albumItem = this.K;
        if (albumItem != null && (interfaceC931010aE4 = this.c.g) != null) {
            Intrinsics.checkNotNull(albumItem);
            IRoom iRoom = albumItem.room;
            if (iRoom != null) {
                id = iRoom.getId();
            } else {
                id = 0;
            }
            interfaceC931010aE4.LJIIL(id, new ALambdaS906S0100000_22(this, 290));
        }
    }

    public final void q2() {
        IMessageManager iMessageManager = this.H;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.ROOM_STATS.getWsMethod(), this.I);
            IMessageManager iMessageManager2 = this.H;
            if (iMessageManager2 != null) {
                iMessageManager2.stopMessage(false);
            }
            IMessageManager iMessageManager3 = this.H;
            if (iMessageManager3 != null) {
                iMessageManager3.release();
            }
        }
        this.H = null;
    }

    @Override // X.AbstractC914530ZnU
    public final void stop() {
        LivePlayerView livePlayerView = this.z;
        if (livePlayerView != null) {
            livePlayerView.release();
        } else {
            ILivePlayerClient iLivePlayerClient = this.A;
            if (iLivePlayerClient != null) {
                iLivePlayerClient.stopAndRelease(this.itemView.getContext());
            }
        }
        this.q.setVisibility(0);
        IMessageManager iMessageManager = this.H;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        IPaidLivePresenter iPaidLivePresenter = this.D;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.LIZIZ();
        }
    }

    public final void s2() {
        boolean z;
        IPaidLivePresenter iPaidLivePresenter = this.D;
        boolean z2 = true;
        if (iPaidLivePresenter != null && iPaidLivePresenter.LJIIIZ()) {
            z = true;
        } else {
            z = false;
        }
        IPaidLivePresenter iPaidLivePresenter2 = this.D;
        if (iPaidLivePresenter2 == null || !iPaidLivePresenter2.checkTempWatchEndMaskShow()) {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                AppCompatTextView appCompatTextView = this.n;
                if (appCompatTextView != null) {
                    appCompatTextView.setVisibility(8);
                }
                AppCompatTextView appCompatTextView2 = this.f7913m;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setVisibility(8);
                }
                AppCompatTextView appCompatTextView3 = this.l;
                if (appCompatTextView3 != null) {
                    appCompatTextView3.setVisibility(8);
                }
                this.v.setVisibility(8);
                AppCompatTextView appCompatTextView4 = this.o;
                if (appCompatTextView4 != null) {
                    appCompatTextView4.setVisibility(0);
                }
                ImageView imageView = this.p;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                this.x.setVisibility(8);
                return;
            }
            AppCompatTextView appCompatTextView5 = this.n;
            if (appCompatTextView5 != null) {
                appCompatTextView5.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView6 = this.n;
            if (appCompatTextView6 != null) {
                appCompatTextView6.setVisibility(8);
            }
        }
        AppCompatTextView appCompatTextView7 = this.f7913m;
        if (appCompatTextView7 != null) {
            appCompatTextView7.setVisibility(0);
        }
        AppCompatTextView appCompatTextView8 = this.l;
        if (appCompatTextView8 != null) {
            appCompatTextView8.setVisibility(0);
        }
        this.v.setVisibility(0);
        AppCompatTextView appCompatTextView9 = this.o;
        if (appCompatTextView9 != null) {
            appCompatTextView9.setVisibility(8);
        }
        ImageView imageView2 = this.p;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        this.x.setVisibility(0);
    }

    /* JADX WARN: Type inference failed for: r15v0, types: [X.0a0j] */
    @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg
    public final void j2() {
        IRoom iRoom;
        IEpisodeExtraInfo episodeExtra;
        EpisodeExtraInfo episodeExtraInfo;
        VSWatermark vSWatermark;
        RelativeLayout.LayoutParams layoutParams;
        final VSWatermarkIcon vSWatermarkIcon;
        IImageModel iImageModel;
        int iIntValue;
        ViewGroup viewGroup;
        AlbumItem albumItem = this.K;
        if (albumItem != null && (iRoom = albumItem.room) != null && (episodeExtra = iRoom.getEpisodeExtra()) != null && (episodeExtraInfo = (EpisodeExtraInfo) ModelUtilsKt.LIZ(EpisodeExtraInfo.class, episodeExtra)) != null && (vSWatermark = episodeExtraInfo.vsWatermark) != null) {
            C922750a0k c922750a0k = this.C;
            Object obj = null;
            if (c922750a0k != null) {
                ViewParent parent = c922750a0k.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.C);
                }
                this.C = null;
            }
            Context context = this.j.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C922750a0k c922750a0k2 = new C922750a0k(context, vSWatermark, this.j.getWidth());
            this.C = c922750a0k2;
            this.j.addView(c922750a0k2);
            final C922750a0k c922750a0k3 = this.C;
            if (c922750a0k3 != null && c922750a0k3.b != null) {
                ViewGroup.LayoutParams layoutParams2 = c922750a0k3.getLayoutParams();
                if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                    c922750a0k3.e = layoutParams;
                    int iIntValue2 = 0;
                    if (c922750a0k3.c) {
                        c922750a0k3.i = c922750a0k3.d / 1080.0f;
                        Iterator<T> it = c922750a0k3.b.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            Long l = ((VSWatermarkIcon) next).iconType;
                            if (l != null && l.longValue() == 4) {
                                obj = next;
                                break;
                            }
                        }
                        vSWatermarkIcon = (VSWatermarkIcon) obj;
                    } else {
                        c922750a0k3.i = c922750a0k3.d / 1920.0f;
                        Iterator<T> it2 = c922750a0k3.b.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            Long l2 = ((VSWatermarkIcon) next2).iconType;
                            if (l2 != null && l2.longValue() == 4) {
                                obj = next2;
                                break;
                            }
                        }
                        vSWatermarkIcon = (VSWatermarkIcon) obj;
                    }
                    if (vSWatermarkIcon != null && (iImageModel = vSWatermarkIcon.icon) != null) {
                        Integer landscapeMargin = vSWatermarkIcon.getLandscapeMargin();
                        if (landscapeMargin != null) {
                            iIntValue = landscapeMargin.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        c922750a0k3.l = iIntValue;
                        Integer portraitMargin = vSWatermarkIcon.getPortraitMargin();
                        if (portraitMargin != null) {
                            iIntValue2 = portraitMargin.intValue();
                        }
                        c922750a0k3.f2701m = iIntValue2;
                        ImageModel imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
                        ?? r15 = new InterfaceC1621670sC2() { // from class: X.0a0j
                            @Override // X.InterfaceC1621670sC2
                            public final void onLoadFailed() {
                            }

                            @Override // X.InterfaceC1621670sC2
                            public final void onLoadStarted() {
                            }

                            @Override // X.InterfaceC1621670sC2
                            public final void LIZ(int i, int i2) {
                                Integer iconWidth = vSWatermarkIcon.getIconWidth();
                                if (iconWidth != null) {
                                    c922750a0k3.h = iconWidth.intValue();
                                }
                                C922750a0k c922750a0k4 = c922750a0k3;
                                c922750a0k4.f = i;
                                c922750a0k4.g = i2;
                                int i3 = c922750a0k4.h;
                                float f = c922750a0k4.i;
                                c922750a0k4.j = i3 * f;
                                c922750a0k4.k = ((i2 * i3) / i) * f;
                                if (c922750a0k4.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                                    RelativeLayout.LayoutParams layoutParams3 = null;
                                    if (c922750a0k4.c) {
                                        Integer num = c922750a0k4.a;
                                        if (num != null && num.intValue() == 0) {
                                            RelativeLayout.LayoutParams layoutParams4 = c922750a0k4.e;
                                            if (layoutParams4 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                                layoutParams4 = null;
                                            }
                                            layoutParams4.width = (int) (282 * c922750a0k4.i);
                                            RelativeLayout.LayoutParams layoutParams5 = c922750a0k4.e;
                                            if (layoutParams5 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                                layoutParams5 = null;
                                            }
                                            layoutParams5.height = (int) (((c922750a0k4.g * 282) / c922750a0k4.f) * c922750a0k4.i);
                                            RelativeLayout.LayoutParams layoutParams6 = c922750a0k4.e;
                                            if (layoutParams6 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                                layoutParams6 = null;
                                            }
                                            layoutParams6.addRule(11);
                                            RelativeLayout.LayoutParams layoutParams7 = c922750a0k4.e;
                                            if (layoutParams7 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                                layoutParams7 = null;
                                            }
                                            layoutParams7.addRule(10);
                                            RelativeLayout.LayoutParams layoutParams8 = c922750a0k4.e;
                                            if (layoutParams8 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                                layoutParams8 = null;
                                            }
                                            layoutParams8.rightMargin = (int) (36 * c922750a0k4.i);
                                            RelativeLayout.LayoutParams layoutParams9 = c922750a0k4.e;
                                            if (layoutParams9 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                                layoutParams9 = null;
                                            }
                                            layoutParams9.topMargin = (int) (254 * c922750a0k4.i);
                                            RelativeLayout.LayoutParams layoutParams10 = c922750a0k4.e;
                                            if (layoutParams10 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            } else {
                                                layoutParams3 = layoutParams10;
                                            }
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c922750a0k4, layoutParams3);
                                            return;
                                        }
                                        Integer num2 = c922750a0k4.a;
                                        if (num2 == null) {
                                            return;
                                        }
                                        int iIntValue3 = num2.intValue();
                                        int i4 = (int) c922750a0k4.j;
                                        int i5 = (int) c922750a0k4.k;
                                        float f2 = c922750a0k4.l;
                                        float f3 = c922750a0k4.i;
                                        c922750a0k4.LJI(i4, i5, iIntValue3, (int) (f2 * f3), (int) (c922750a0k4.f2701m * f3));
                                        return;
                                    }
                                    Integer num3 = c922750a0k4.a;
                                    if (num3 != null && num3.intValue() == 0) {
                                        RelativeLayout.LayoutParams layoutParams11 = c922750a0k4.e;
                                        if (layoutParams11 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            layoutParams11 = null;
                                        }
                                        layoutParams11.width = (int) (352 * c922750a0k4.i);
                                        RelativeLayout.LayoutParams layoutParams12 = c922750a0k4.e;
                                        if (layoutParams12 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            layoutParams12 = null;
                                        }
                                        layoutParams12.height = (int) (((c922750a0k4.g * 352) / c922750a0k4.f) * c922750a0k4.i);
                                        RelativeLayout.LayoutParams layoutParams13 = c922750a0k4.e;
                                        if (layoutParams13 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            layoutParams13 = null;
                                        }
                                        layoutParams13.addRule(11);
                                        RelativeLayout.LayoutParams layoutParams14 = c922750a0k4.e;
                                        if (layoutParams14 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            layoutParams14 = null;
                                        }
                                        layoutParams14.addRule(10);
                                        RelativeLayout.LayoutParams layoutParams15 = c922750a0k4.e;
                                        if (layoutParams15 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            layoutParams15 = null;
                                        }
                                        layoutParams15.rightMargin = (int) (84 * c922750a0k4.i);
                                        RelativeLayout.LayoutParams layoutParams16 = c922750a0k4.e;
                                        if (layoutParams16 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            layoutParams16 = null;
                                        }
                                        layoutParams16.topMargin = (int) (92 * c922750a0k4.i);
                                        RelativeLayout.LayoutParams layoutParams17 = c922750a0k4.e;
                                        if (layoutParams17 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                        } else {
                                            layoutParams3 = layoutParams17;
                                        }
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c922750a0k4, layoutParams3);
                                        return;
                                    }
                                    Integer num4 = c922750a0k4.a;
                                    if (num4 == null) {
                                        return;
                                    }
                                    int iIntValue4 = num4.intValue();
                                    int i6 = (int) c922750a0k4.j;
                                    int i7 = (int) c922750a0k4.k;
                                    float f4 = c922750a0k4.l;
                                    float f5 = c922750a0k4.i;
                                    c922750a0k4.LJI(i6, i7, iIntValue4, (int) (f4 * f5), (int) (c922750a0k4.f2701m * f5));
                                }
                            }
                        };
                        int i = C682060QiP.LIZ;
                        C682060QiP.LIZ(c922750a0k3, imageModel, C1621630sBy.LJI().getResources().getDrawable(R.drawable.__res_0x7f0866bc), -1, -1, null, r15);
                    }
                }
            }
        }
    }

    public final void p2(LifecycleOwner lifecycleOwner) {
        IRoomEventHub eventHub;
        ILivePlayerClient iLivePlayerClient = this.A;
        if (iLivePlayerClient != null && (eventHub = iLivePlayerClient.getEventHub()) != null) {
            eventHub.getPlayComplete().observe(lifecycleOwner, new AObjectS160S0100000_22(this, 192));
            eventHub.getFirstFrame().observe(lifecycleOwner, new AObjectS160S0100000_22(this, 193));
            eventHub.getStopped().observe(lifecycleOwner, new AObjectS160S0100000_22(this, 194));
        }
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg
    public final void i2(boolean z) {
        IRoom iRoom;
        String str;
        IRoom iRoom2;
        if (z) {
            AlbumItem albumItem = this.K;
            Room room = null;
            if (albumItem != null && (iRoom = albumItem.room) != null && ModelUtilsKt.LIZ(Room.class, iRoom) != null) {
                AlbumItem albumItem2 = this.K;
                if (albumItem2 != null && (iRoom2 = albumItem2.room) != null) {
                    room = (Room) ModelUtilsKt.LIZ(Room.class, iRoom2);
                }
                Intrinsics.checkNotNull(room);
                String str2 = this.c.n;
                boolean z2 = this.G;
                boolean zO2 = o2();
                VSProgramViewModel vSProgramViewModel = this.c;
                String str3 = vSProgramViewModel.r;
                int iBl1 = vSProgramViewModel.bl1(this.K);
                String str4 = this.c.p;
                Intrinsics.checkNotNullParameter(room, "room");
                HashMap map = new HashMap();
                map.put("enter_from_merge", "others_homepage");
                map.put("enter_method", "live_cell");
                map.put("room_id", String.valueOf(room.getId()));
                map.put("author_id", room.getOwnerUserIdString());
                map.put("anchor_id", room.getOwnerUserIdString());
                String str5 = ProfileManager.VERSION;
                map.put("is_vs", ProfileManager.VERSION);
                map.put("vr_type", String.valueOf(room.getVRType()));
                if (str2 == null) {
                    str2 = "";
                }
                map.put("vs_from_others_homepage_uid", str2);
                if (!z2) {
                    str5 = "0";
                }
                map.put("vs_is_portraid_content", str5);
                map.put("vs_window_type", "cover_preview_card");
                if (zO2) {
                    str = "premiere_ing";
                } else {
                    str = "living";
                }
                map.put("vs_play_status", str);
                if (str3 == null) {
                    str3 = "";
                }
                map.put("video_id", str3);
                map.put("vs_is_watched_video", String.valueOf(iBl1));
                if (str4 == null) {
                    str4 = "";
                }
                map.put("previous_page", str4);
                map.put("visibility_range", String.valueOf(room.visibilityRange));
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
                        map.put(entry.getKey(), String.valueOf(entry.getValue()));
                    }
                }
                map.putAll(C930410aD6.LIZ(room.episodeExtra));
                map.putAll(C925570a5I.LIZ(room));
                C925570a5I.LIZJ("livesdk_live_window_show", map);
                C925570a5I.LIZJ("livesdk_live_show", map);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem r24) {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.livesdk.profile.view.viewholder.VSLivePreviewViewHolder.h2(com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem):void");
    }

    public final void m2(Context context, Room room) {
        ILivePlayerService iLivePlayerServiceLivePlayerService;
        PlayerClientType playerClientType;
        IRenderView renderView;
        ViewGroup viewGroup;
        View selfView;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null && (iLivePlayerServiceLivePlayerService = liveService.livePlayerService()) != null) {
            if (this.B == null) {
                this.B = iLivePlayerServiceLivePlayerService.createRenderView(context, IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW);
            }
            r2();
            LivePlayerScene.LIZ.getClass();
            C0ZP5 c0zp5 = LivePlayerScene.LJIIJ;
            String strValueOf = String.valueOf(room.getRoomId());
            if (o2()) {
                playerClientType = PlayerClientType.FIRST_SHOW;
            } else {
                playerClientType = PlayerClientType.NORMAL;
            }
            LivePlayerView livePlayerView = new LivePlayerView(context, new C903750ZQs(c0zp5, strValueOf, playerClientType, false, false, false, null, false, 2040));
            this.z = livePlayerView;
            IRenderView renderView2 = livePlayerView.getRenderView();
            if (renderView2 != null && (selfView = renderView2.getSelfView()) != null) {
                selfView.setVisibility(8);
            }
            IRenderView iRenderView = this.B;
            ILivePlayerClient client = null;
            if (iRenderView != null && !Intrinsics.areEqual(iRenderView.getParent(), this.z)) {
                ViewParent parent = iRenderView.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, iRenderView.getSelfView());
                }
                LivePlayerView livePlayerView2 = this.z;
                if (livePlayerView2 != null) {
                    livePlayerView2.addView(iRenderView.getSelfView());
                }
                LivePlayerView livePlayerView3 = this.z;
                if (livePlayerView3 != null) {
                    livePlayerView3.setRenderView(iRenderView);
                }
            }
            LivePlayerView livePlayerView4 = this.z;
            if (livePlayerView4 != null) {
                client = livePlayerView4.getClient();
            }
            this.A = client;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            LivePlayerView livePlayerView5 = this.z;
            if (livePlayerView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView5, layoutParams);
            }
            LivePlayerView livePlayerView6 = this.z;
            if (livePlayerView6 != null && (renderView = livePlayerView6.getRenderView()) != null) {
                renderView.setLayoutParams(layoutParams);
            }
            LivePlayerView livePlayerView7 = this.z;
            if (livePlayerView7 != null) {
                livePlayerView7.setVisibility(0);
            }
            LivePlayerView livePlayerView8 = this.z;
            if (livePlayerView8 != null) {
                livePlayerView8.setScaleType(2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v63, types: [X.0a0h] */
    /* JADX WARN: Type inference failed for: r0v64, types: [X.0Zlc] */
    /* JADX WARN: Type inference failed for: r0v73, types: [X.0Zld] */
    public VSLivePreviewViewHolder(View itemView, VSProgramViewModel vm) {
        super(itemView, vm);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.c = vm;
        this.d = 0.5625f;
        this.e = 1.3333334f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uk__res_0x7f0a8722);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uk4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lf9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (LiveImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._49i_res_0x7f0aca45);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uho);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.k = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.l = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k2x);
        this.f7913m = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u15);
        this.n = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sz_);
        this.o = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.szt);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._48u_res_0x7f0aca29);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3_y_res_0x7f0ac4a6), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o3n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.q = (LiveImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o4_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.s = (LiveImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hqi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.f7914t = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uvg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.u = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rvv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.v = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ir_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j78);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u0j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.y = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        this.E = true;
        this.I = new OnMessageListener() { // from class: X.0a0h
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
            }
        };
        this.f7912J = new C07V1() { // from class: X.0Zlc
            @Override // X.C07V1
            public final void LIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.H;
                if (iMessageManager != null) {
                    iMessageManager.addMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.H;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }

            @Override // X.C07V1
            public final void LIZIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.H;
                if (iMessageManager != null) {
                    iMessageManager.removeMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.H;
                if (iMessageManager2 != null) {
                    iMessageManager2.removeMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }
        };
        this.L = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_method", "live_cell"), TuplesKt.to("enter_from_merge", "others_homepage"), TuplesKt.to("ticket_entrance", "paidlive_window_tryend_card"));
        this.M = new PaidLiveCallback() { // from class: X.0Zld
            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LLJJ(Bundle bundle) {
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void refreshStreamUrl(IRoom iRoom) {
                Room room;
                if ((iRoom instanceof Room) && (room = (Room) iRoom) != null) {
                    VSLivePreviewViewHolder vSLivePreviewViewHolder = this.a;
                    ILivePlayerClient iLivePlayerClient = vSLivePreviewViewHolder.A;
                    if (iLivePlayerClient != null) {
                        String multiStreamData = room.getMultiStreamData();
                        Intrinsics.checkNotNullExpressionValue(multiStreamData, "getMultiStreamData(...)");
                        iLivePlayerClient.switchStreamData(multiStreamData);
                    }
                    ILivePlayerClient iLivePlayerClient2 = vSLivePreviewViewHolder.A;
                    if (iLivePlayerClient2 != null) {
                        vSLivePreviewViewHolder.p2(iLivePlayerClient2.getLifecycleOwner());
                    }
                }
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LIZ(int i, Long l, String str, boolean z) {
                AppCompatTextView appCompatTextView;
                IPaidLivePresenter iPaidLivePresenter;
                C913390Zle.LIZLLL(this.a.f7913m, Float.valueOf(12.0f));
                C913390Zle.LIZLLL(this.a.n, Float.valueOf(13.0f));
                IPaidLivePresenter iPaidLivePresenter2 = this.a.D;
                if (iPaidLivePresenter2 == null || !iPaidLivePresenter2.LJIIIZ() || ((iPaidLivePresenter = this.a.D) != null && iPaidLivePresenter.checkTempWatchEndMaskShow())) {
                    IPaidLivePresenter iPaidLivePresenter3 = this.a.D;
                    if (iPaidLivePresenter3 == null || !iPaidLivePresenter3.checkTempWatchEndMaskShow()) {
                        AppCompatTextView appCompatTextView2 = this.a.f7913m;
                        if (appCompatTextView2 != null) {
                            appCompatTextView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1153cc));
                        }
                        if (l != null) {
                            VSLivePreviewViewHolder vSLivePreviewViewHolder = this.a;
                            long jLongValue = l.longValue();
                            AppCompatTextView appCompatTextView3 = vSLivePreviewViewHolder.n;
                            if (appCompatTextView3 != null) {
                                long j = 60;
                                String str2 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf((jLongValue / j) % j), Long.valueOf(jLongValue % j)}, 2));
                                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                appCompatTextView3.setText(str2);
                            }
                            AppCompatTextView appCompatTextView4 = vSLivePreviewViewHolder.n;
                            if (appCompatTextView4 != null) {
                                appCompatTextView4.setVisibility(0);
                            }
                            if (jLongValue <= 0 && (appCompatTextView = vSLivePreviewViewHolder.n) != null) {
                                appCompatTextView.setText("00:00");
                            }
                        } else {
                            AppCompatTextView appCompatTextView5 = this.a.n;
                            if (appCompatTextView5 != null) {
                                appCompatTextView5.setVisibility(8);
                            }
                        }
                    }
                } else {
                    AppCompatTextView appCompatTextView6 = this.a.f7913m;
                    if (appCompatTextView6 != null) {
                        appCompatTextView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1153b1));
                    }
                }
                this.a.s2();
            }
        };
    }
}
