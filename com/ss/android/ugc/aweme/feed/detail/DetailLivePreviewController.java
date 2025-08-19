package com.ss.android.ugc.aweme.feed.detail;

import X.C0ZP4;
import X.C0ZTD;
import X.C0ZTE;
import X.C0ZTF;
import X.C0ZTL;
import X.C0ZTM;
import X.C903530ZPw;
import X.InterfaceC275220Ajl;
import X.InterfaceC282640Avj;
import X.InterfaceC927480a8N;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.setting.DetailFeedLivePrePreviewSetting;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DetailLivePreviewController implements InterfaceC927480a8N {
    public final FrameLayout LIZ;
    public final RemoteImageView LIZIZ;
    public final InterfaceC282640Avj LIZJ;
    public final Room LIZLLL;
    public final DetailLivePreviewContainer LJ;
    public final C0ZTM LJFF;
    public final Lazy LJI;
    public boolean LJII;

    @Override // X.InterfaceC927480a8N
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC927480a8N
    public final void LIZLLL() {
    }

    public final void LJ() {
        Long lValueOf;
        User owner;
        this.LJ.setPlayerEventCallback(this.LJFF);
        this.LIZIZ.setVisibility(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind ");
        Room room = this.LIZLLL;
        String nickName = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("- ");
        Room room2 = this.LIZLLL;
        if (room2 != null && (owner = room2.getOwner()) != null) {
            nickName = owner.getNickName();
        }
        sb.append(nickName);
        C0ZTD.LIZIZ("DetailLivePreviewController", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC927480a8N
    public final void unBind() {
        Long lValueOf;
        User owner;
        LJFF("unBind");
        this.LJII = false;
        LJI("unBind");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unBind ");
        Room room = this.LIZLLL;
        String nickName = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("- ");
        Room room2 = this.LIZLLL;
        if (room2 != null && (owner = room2.getOwner()) != null) {
            nickName = owner.getNickName();
        }
        sb.append(nickName);
        C0ZTD.LIZIZ("DetailLivePreviewController", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC927480a8N
    public final void LIZJ() {
        InterfaceC282640Avj interfaceC282640Avj;
        InterfaceC282640Avj realAction;
        Fragment fragmentSelf;
        Long lValueOf;
        User owner;
        InterfaceC282640Avj realAction2;
        InterfaceC275220Ajl currentFragment;
        InterfaceC275220Ajl realAction3;
        InterfaceC282640Avj realAction4;
        InterfaceC275220Ajl currentFragment2;
        InterfaceC275220Ajl realAction5;
        InterfaceC282640Avj interfaceC282640Avj2;
        InterfaceC282640Avj realAction6;
        Fragment fragmentSelf2;
        Long lValueOf2;
        String nickName;
        User owner2;
        String nickName2 = null;
        if (!this.LJII && (interfaceC282640Avj2 = this.LIZJ) != null && (realAction6 = interfaceC282640Avj2.getRealAction()) != null && (fragmentSelf2 = realAction6.self()) != null && !fragmentSelf2.isAdded()) {
            this.LIZIZ.setVisibility(0);
            this.LJ.LIZIZ(this.LIZLLL);
            this.LJII = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStartPreview real start ");
            Room room = this.LIZLLL;
            if (room != null) {
                lValueOf2 = Long.valueOf(room.getRoomId());
            } else {
                lValueOf2 = null;
            }
            sb.append(lValueOf2);
            sb.append("- ");
            Room room2 = this.LIZLLL;
            if (room2 != null && (owner2 = room2.getOwner()) != null) {
                nickName = owner2.getNickName();
            } else {
                nickName = null;
            }
            sb.append(nickName);
            C0ZTD.LIZIZ("DetailLivePreviewController", StringBuilderCache.release(sb));
        }
        if (!this.LJII && (interfaceC282640Avj = this.LIZJ) != null && (realAction = interfaceC282640Avj.getRealAction()) != null && (fragmentSelf = realAction.self()) != null && fragmentSelf.isAdded()) {
            InterfaceC282640Avj interfaceC282640Avj3 = this.LIZJ;
            if (interfaceC282640Avj3 != null && (realAction4 = interfaceC282640Avj3.getRealAction()) != null && (currentFragment2 = realAction4.getCurrentFragment()) != null && (realAction5 = currentFragment2.getRealAction()) != null) {
                realAction5.prePullStream(true, "detail_scroll");
            }
            InterfaceC282640Avj interfaceC282640Avj4 = this.LIZJ;
            if (interfaceC282640Avj4 != null && (realAction2 = interfaceC282640Avj4.getRealAction()) != null && (currentFragment = realAction2.getCurrentFragment()) != null && (realAction3 = currentFragment.getRealAction()) != null) {
                realAction3.attachSurfaceView();
            }
            this.LIZIZ.setVisibility(8);
            this.LJII = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onStartPreview fragment real start ");
            Room room3 = this.LIZLLL;
            if (room3 != null) {
                lValueOf = Long.valueOf(room3.getRoomId());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            sb2.append("- ");
            Room room4 = this.LIZLLL;
            if (room4 != null && (owner = room4.getOwner()) != null) {
                nickName2 = owner.getNickName();
            }
            sb2.append(nickName2);
            C0ZTD.LIZIZ("DetailLivePreviewController", StringBuilderCache.release(sb2));
        }
    }

    public final void LJI(String str) {
        Long lValueOf;
        User owner;
        FrameLayout frameLayout = this.LIZ;
        if (frameLayout != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C0ZTE) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" remove originPreview container ");
                Room room = this.LIZLLL;
                String nickName = null;
                if (room != null) {
                    lValueOf = Long.valueOf(room.getRoomId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append("- ");
                Room room2 = this.LIZLLL;
                if (room2 != null && (owner = room2.getOwner()) != null) {
                    nickName = owner.getNickName();
                }
                sb.append(nickName);
                sb.append(", childCount: ");
                sb.append(frameLayout.getChildCount());
                C0ZTD.LIZIZ("DetailLivePreviewController", StringBuilderCache.release(sb));
            }
        }
    }

    public final void LJFF(String str) {
        boolean z;
        Long lValueOf;
        User owner;
        InterfaceC282640Avj realAction;
        InterfaceC275220Ajl currentFragment;
        InterfaceC275220Ajl realAction2;
        InterfaceC282640Avj realAction3;
        InterfaceC275220Ajl currentFragment2;
        InterfaceC275220Ajl realAction4;
        C903530ZPw c903530ZPwContext;
        C0ZP4 c0zp4;
        C0ZP4 c0zp42;
        Long lValueOf2;
        User owner2;
        C0ZP4 c0zp43;
        C0ZP4 c0zp44;
        ILivePlayerClient client;
        C903530ZPw c903530ZPwContext2;
        ILivePlayerClient client2;
        C903530ZPw c903530ZPwContext3;
        ILivePlayerClient client3;
        InterfaceC282640Avj realAction5;
        Fragment fragmentSelf;
        if (this.LJII) {
            InterfaceC282640Avj interfaceC282640Avj = this.LIZJ;
            if (interfaceC282640Avj != null && (realAction5 = interfaceC282640Avj.getRealAction()) != null && (fragmentSelf = realAction5.self()) != null && !fragmentSelf.isAdded()) {
                z = true;
            } else {
                z = false;
            }
            String nickName = null;
            if (z) {
                DetailLivePreviewContainer detailLivePreviewContainer = this.LJ;
                LivePlayerView livePlayerView = detailLivePreviewContainer.b;
                if (livePlayerView != null && (client3 = livePlayerView.getClient()) != null) {
                    c903530ZPwContext = client3.context();
                } else {
                    c903530ZPwContext = null;
                }
                LivePlayerView livePlayerView2 = detailLivePreviewContainer.b;
                if (livePlayerView2 != null && (client2 = livePlayerView2.getClient()) != null && (c903530ZPwContext3 = client2.context()) != null) {
                    c0zp4 = c903530ZPwContext3.LIZIZ;
                } else {
                    c0zp4 = null;
                }
                LivePlayerView livePlayerView3 = detailLivePreviewContainer.b;
                if (livePlayerView3 != null && (client = livePlayerView3.getClient()) != null && (c903530ZPwContext2 = client.context()) != null) {
                    c0zp42 = c903530ZPwContext2.LIZJ;
                } else {
                    c0zp42 = null;
                }
                if (Intrinsics.areEqual(c0zp4, c0zp42)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onStopPreview player createScene(");
                    if (c903530ZPwContext != null) {
                        c0zp43 = c903530ZPwContext.LIZIZ;
                    } else {
                        c0zp43 = null;
                    }
                    sb.append(c0zp43);
                    sb.append("), useScene(");
                    if (c903530ZPwContext != null) {
                        c0zp44 = c903530ZPwContext.LIZJ;
                    } else {
                        c0zp44 = null;
                    }
                    sb.append(c0zp44);
                    sb.append(')');
                    C0ZTD.LIZ(StringBuilderCache.release(sb));
                    LivePlayerView livePlayerView4 = detailLivePreviewContainer.b;
                    if (livePlayerView4 != null) {
                        livePlayerView4.release();
                    }
                    detailLivePreviewContainer.d = true;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onStopPreviewInner real stop source:");
                sb2.append(str);
                sb2.append(' ');
                Room room = this.LIZLLL;
                if (room != null) {
                    lValueOf2 = Long.valueOf(room.getRoomId());
                } else {
                    lValueOf2 = null;
                }
                sb2.append(lValueOf2);
                sb2.append("- ");
                Room room2 = this.LIZLLL;
                if (room2 != null && (owner2 = room2.getOwner()) != null) {
                    nickName = owner2.getNickName();
                }
                sb2.append(nickName);
                C0ZTD.LIZIZ("DetailLivePreviewController", StringBuilderCache.release(sb2));
                this.LJII = false;
                return;
            }
            InterfaceC282640Avj interfaceC282640Avj2 = this.LIZJ;
            if (interfaceC282640Avj2 != null && (realAction3 = interfaceC282640Avj2.getRealAction()) != null && (currentFragment2 = realAction3.getCurrentFragment()) != null && (realAction4 = currentFragment2.getRealAction()) != null) {
                realAction4.stopPlayerForNextRoomPrePullStream();
            }
            InterfaceC282640Avj interfaceC282640Avj3 = this.LIZJ;
            if (interfaceC282640Avj3 != null && (realAction = interfaceC282640Avj3.getRealAction()) != null && (currentFragment = realAction.getCurrentFragment()) != null && (realAction2 = currentFragment.getRealAction()) != null) {
                realAction2.detachSurfaceView();
            }
            this.LJII = false;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onStopPreviewInner fragment real stop source:");
            sb3.append(str);
            sb3.append(' ');
            Room room3 = this.LIZLLL;
            if (room3 != null) {
                lValueOf = Long.valueOf(room3.getRoomId());
            } else {
                lValueOf = null;
            }
            sb3.append(lValueOf);
            sb3.append("- ");
            Room room4 = this.LIZLLL;
            if (room4 != null && (owner = room4.getOwner()) != null) {
                nickName = owner.getNickName();
            }
            sb3.append(nickName);
            C0ZTD.LIZIZ("DetailLivePreviewController", StringBuilderCache.release(sb3));
        }
    }

    @Override // X.InterfaceC927480a8N
    public final void LIZ(int i, String from) {
        Long lValueOf;
        User owner;
        Intrinsics.checkNotNullParameter(from, "from");
        if (i == 0) {
            this.LIZIZ.setVisibility(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStopPreview from ");
            sb.append(from);
            sb.append(' ');
            sb.append(i);
            sb.append(",  ");
            Room room = this.LIZLLL;
            String nickName = null;
            if (room != null) {
                lValueOf = Long.valueOf(room.getRoomId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append("- ");
            Room room2 = this.LIZLLL;
            if (room2 != null && (owner = room2.getOwner()) != null) {
                nickName = owner.getNickName();
            }
            sb.append(nickName);
            C0ZTD.LIZIZ("DetailLivePreviewController", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onStopPreview-");
            sb2.append(from);
            LJFF(StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ZTM] */
    public DetailLivePreviewController(FrameLayout liveContainer, RemoteImageView coverView, VideoViewHolderProducerParams params, InterfaceC282640Avj interfaceC282640Avj, Room room) {
        InterfaceC282640Avj realAction;
        Fragment fragmentSelf;
        Bundle arguments;
        boolean z;
        IImageModel iImageModel;
        ImageModel cover;
        User owner;
        IImageModel background;
        Intrinsics.checkNotNullParameter(liveContainer, "liveContainer");
        Intrinsics.checkNotNullParameter(coverView, "coverView");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = liveContainer;
        this.LIZIZ = coverView;
        this.LIZJ = interfaceC282640Avj;
        this.LIZLLL = room;
        this.LJFF = new C0ZTF() { // from class: X.0ZTM
            @Override // X.C0ZTF
            public final void onFirstFrame(boolean z2) {
                if (z2) {
                    this.LIZ.LIZIZ.setVisibility(8);
                }
            }
        };
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(767));
        this.LJI = lazy;
        Context context = liveContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DetailLivePreviewContainer detailLivePreviewContainer = new DetailLivePreviewContainer(context);
        this.LJ = detailLivePreviewContainer;
        LJI("init");
        detailLivePreviewContainer.getView();
        liveContainer.addView(detailLivePreviewContainer, new ViewGroup.LayoutParams(-1, -1));
        if (((C0ZTL) DetailFeedLivePrePreviewSetting.LIZIZ.getValue()).LIZIZ() && interfaceC282640Avj != null && (realAction = interfaceC282640Avj.getRealAction()) != null && (fragmentSelf = realAction.self()) != null && (arguments = fragmentSelf.getArguments()) != null) {
            arguments.putBoolean("enter_preview_smooth", true);
            arguments.putInt("enter_preview_smooth_cover_width", ((Number) ((Pair) lazy.getValue()).getFirst()).intValue());
            arguments.putInt("enter_preview_smooth_cover_height", ((Number) ((Pair) lazy.getValue()).getSecond()).intValue());
            if (room.isMergeVSRoom()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
                if (episodeExtraInfo == null || (iImageModel = episodeExtraInfo.background) == null || !iImageModel.isValid()) {
                    iImageModel = null;
                }
            } else {
                iImageModel = room.background;
            }
            if (iImageModel != null) {
                arguments.putBoolean("enter_preview_smooth_with_background", true);
            } else {
                arguments.putBoolean("enter_preview_smooth_with_background", false);
            }
            if (room.isMergeVSRoom()) {
                EpisodeExtraInfo episodeExtraInfo2 = room.episodeExtra;
                if (episodeExtraInfo2 == null || (background = episodeExtraInfo2.getBackground()) == null || (cover = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, background)) == null || !cover.isValid()) {
                    return;
                }
            } else {
                cover = room.background;
                if (cover == null && (cover = room.getCover()) == null && ((owner = room.getOwner()) == null || (cover = owner.getAvatarLarge()) == null)) {
                    return;
                }
            }
            List<String> list = cover.mUrls;
            if (list != null) {
                arguments.putStringArrayList("live.intent.extra.BG_URLS", new ArrayList<>(list));
            }
        }
    }
}
