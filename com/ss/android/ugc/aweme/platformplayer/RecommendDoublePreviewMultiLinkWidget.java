package com.ss.android.ugc.aweme.platformplayer;

import X.C0Q80;
import X.C0Q92;
import X.C14HE;
import X.C2134008Hn;
import X.C670050Q9w;
import X.C670670QCg;
import X.InterfaceC311710C3q;
import X.InterfaceC669630Q8g;
import X.InterfaceC904320ZSx;
import X.InterfaceC909040Zed;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.multilink.LivePreviewMultiLinkLoader;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RecommendDoublePreviewMultiLinkWidget implements C0Q80, C0Q92, InterfaceC909040Zed {
    public final ViewGroup a;
    public final int b;
    public final String c;
    public LivePreviewMultiLinkLoader d;
    public final FrameLayout e;
    public InterfaceC904320ZSx f;
    public InterfaceC311710C3q g;
    public boolean h;
    public Room i;
    public boolean j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC669630Q8g f11586m;
    public LivePlayerView n;
    public String o;
    public final Lazy p;
    public final C670670QCg q;

    @Override // X.C0Q80
    public final ILivePlayerClient getLivePlayerClient() {
        return null;
    }

    @Override // X.C0Q80
    public final String Kc() {
        return this.o;
    }

    @Override // X.C0Q80
    public final InterfaceC669630Q8g LJJIIJZLJL() {
        return this.f11586m;
    }

    @Override // X.C0Q80
    public final int LJJLIIIJLJLI() {
        return this.b;
    }

    @Override // X.C0Q80
    public final int S6() {
        return this.b;
    }

    @Override // X.C0Q80
    public final boolean X8() {
        return this.j;
    }

    @Override // X.C0Q80
    public final FrameLayout getContainerView() {
        return this.e;
    }

    @Override // X.C0Q80
    public final String getEnterFromMerge() {
        return this.k;
    }

    @Override // X.C0Q80
    public final String getEnterMethod() {
        return this.l;
    }

    @Override // X.C0Q80
    public final LivePlayerView getLivePlayerView() {
        return this.n;
    }

    @Override // X.C0Q80
    public final MessageHub getMessageHub() {
        return this.q;
    }

    @Override // X.C0Q80
    public final InterfaceC311710C3q z5() {
        return this.g;
    }

    @Override // X.InterfaceC909040Zed
    public final InterfaceC904320ZSx z6() {
        return this.f;
    }

    @Override // X.C0Q80
    public final int getDesiredTopSpaceHeight() {
        return C14HE.LJIIJJI();
    }

    @Override // X.C0Q80
    public final Context getContext() {
        Context context = this.e.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // X.C0Q80
    public final IRoom getRoom() {
        Room room = this.i;
        if (room == null) {
            return new Room();
        }
        return room;
    }

    @Override // X.C0Q80
    public final void z8() {
        InterfaceC311710C3q interfaceC311710C3q = this.g;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LIZLLL();
        }
    }

    @Override // X.InterfaceC909040Zed
    public final void O3() {
        String str = this.c;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call unloadMultiLinkCommonWidget: multiLinkCommonWidget = ");
        sb.append(this.f);
        a8(iHashCode, str, StringBuilderCache.release(sb), true);
        InterfaceC904320ZSx interfaceC904320ZSx = this.f;
        if (interfaceC904320ZSx != null) {
            ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJJI();
        }
        this.f = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.e);
        UtilityKotlinExtentionsKt.setVisibilityGone(this.e);
        if (this.a.getVisibility() == 0) {
            UtilityKotlinExtentionsKt.setVisibilityGone(this.a);
        }
    }

    @Override // X.InterfaceC909040Zed
    public final void u4() {
        InterfaceC904320ZSx livePreviewMultiLinkCommonWidget;
        String str = this.c;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call loadMultiLinkCommonWidget: multiLinkCommonWidget = ");
        sb.append(this.f);
        a8(iHashCode, str, StringBuilderCache.release(sb), true);
        if (this.f != null) {
            return;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            livePreviewMultiLinkCommonWidget = liveService.getLivePreviewMultiLinkCommonWidget();
        } else {
            livePreviewMultiLinkCommonWidget = null;
        }
        this.f = livePreviewMultiLinkCommonWidget;
        InterfaceC311710C3q interfaceC311710C3q = this.g;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LJFF = livePreviewMultiLinkCommonWidget;
        }
        if (livePreviewMultiLinkCommonWidget != null) {
            ((LivePreviewMultiLinkCommonWidget) livePreviewMultiLinkCommonWidget).LJIILJJIL(this, this, false, 0L);
        }
        if (this.h) {
            InterfaceC904320ZSx interfaceC904320ZSx = this.f;
            if (interfaceC904320ZSx != null) {
                ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJIJ();
            }
        } else {
            InterfaceC904320ZSx interfaceC904320ZSx2 = this.f;
            if (interfaceC904320ZSx2 != null) {
                ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx2).LJIJI();
            }
        }
        if (this.a.getVisibility() == 8) {
            UtilityKotlinExtentionsKt.setVisibilityVisible(this.a);
        }
        UtilityKotlinExtentionsKt.setVisibilityVisible(this.e);
    }

    @Override // X.InterfaceC909040Zed
    public final void K(String str) {
        InterfaceC311710C3q interfaceC311710C3q;
        if (str != null && (interfaceC311710C3q = this.g) != null) {
            ((C670050Q9w) interfaceC311710C3q).LJI(str);
        }
    }

    @Override // X.InterfaceC909040Zed
    public final void LJLL(VideoStateSeiData videoStateSeiData) {
        InterfaceC311710C3q interfaceC311710C3q;
        if (videoStateSeiData != null && (interfaceC311710C3q = this.g) != null) {
            ((C670050Q9w) interfaceC311710C3q).LJFF(videoStateSeiData);
        }
    }

    @Override // X.InterfaceC909040Zed
    public final void c5(ParseSeiData parseSeiData) {
        Intrinsics.checkNotNullParameter(parseSeiData, "parseSeiData");
        InterfaceC311710C3q interfaceC311710C3q = this.g;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LJII(parseSeiData);
        }
    }

    public final void LIZ(C2134008Hn c2134008Hn) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer width;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        String str = this.c;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPreviewPlayerContainerAbility lpWidth=");
        Integer height = null;
        if (c2134008Hn != null && (layoutParams2 = c2134008Hn.getLayoutParams()) != null) {
            numValueOf = Integer.valueOf(layoutParams2.width);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", lpHeight=");
        if (c2134008Hn != null && (layoutParams = c2134008Hn.getLayoutParams()) != null) {
            numValueOf2 = Integer.valueOf(layoutParams.height);
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(", width=");
        if (c2134008Hn != null) {
            width = c2134008Hn.getWidth();
        } else {
            width = null;
        }
        sb.append(width);
        sb.append(", height=");
        if (c2134008Hn != null) {
            height = c2134008Hn.getHeight();
        }
        sb.append(height);
        a8(iHashCode, str, StringBuilderCache.release(sb), true);
        this.f11586m = c2134008Hn;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0QCg] */
    public RecommendDoublePreviewMultiLinkWidget(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
        this.b = i;
        this.c = "RecommendDoublePreviewMultiLinkWidget";
        this.o = "";
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(966));
        this.q = new MessageHub() { // from class: X.0QCg
            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final <T extends IMessage> T LJ(String messageMethod, String str) {
                Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
                return null;
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void addMessageListener(int i2, OnMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void addMessageListener(String method, OnMessageListener listener) {
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void addWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener, boolean z) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void removeMessageListener(int i2, OnMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void removeMessageListener(String method, OnMessageListener listener) {
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void removeWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(listener, "listener");
            }
        };
        FrameLayout frameLayout = new FrameLayout(container.getContext());
        this.e = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        container.addView(frameLayout);
        UtilityKotlinExtentionsKt.setVisibilityGone(frameLayout);
    }

    @Override // X.InterfaceC909040Zed
    public final void ba(int i, int i2, ParseSeiData parseSeiData) {
        Intrinsics.checkNotNullParameter(parseSeiData, "parseSeiData");
        String str = this.c;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call updateUILayout: targetUILayout = ");
        sb.append(i);
        sb.append(", fromUILayout = ");
        sb.append(i2);
        sb.append(", parseSeiData = ");
        sb.append(parseSeiData);
        a8(iHashCode, str, StringBuilderCache.release(sb), true);
        InterfaceC904320ZSx interfaceC904320ZSx = this.f;
        if (interfaceC904320ZSx != null) {
            ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJJIFFI(i, i2, parseSeiData);
        }
        InterfaceC311710C3q interfaceC311710C3q = this.g;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LJ(getRoom());
        }
        InterfaceC311710C3q interfaceC311710C3q2 = this.g;
        if (interfaceC311710C3q2 != null) {
            ((C670050Q9w) interfaceC311710C3q2).LJII(parseSeiData);
        }
    }

    @Override // X.C0Q80
    public final void a8(int i, String subTag, String content, boolean z) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(subTag);
            sb.append('#');
            sb.append(i);
            sb.append(", ");
            sb.append(content);
            ALogger.e("LPRDMultiLink", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(subTag);
        sb2.append('#');
        sb2.append(i);
        sb2.append(", ");
        sb2.append(content);
        ALogger.i("LPRDMultiLink", StringBuilderCache.release(sb2));
    }
}
