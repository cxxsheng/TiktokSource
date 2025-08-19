package com.ss.android.ugc.aweme.search.video;

import X.C0Q80;
import X.C0Q92;
import X.C0ZON;
import X.C14HE;
import X.C670050Q9w;
import X.C670660QCf;
import X.C897660Z3h;
import X.InterfaceC311710C3q;
import X.InterfaceC669630Q8g;
import X.InterfaceC904320ZSx;
import X.InterfaceC909040Zed;
import X.InterfaceC909240Zex;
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
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.video.SearchLivePreviewMultiLinkWidget;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SearchLivePreviewMultiLinkWidget implements C0Q80, C0Q92, InterfaceC909040Zed {
    public final FrameLayout a;
    public final String b;
    public LivePreviewMultiLinkLoader c;
    public final FrameLayout d;
    public InterfaceC904320ZSx e;
    public InterfaceC311710C3q f;
    public boolean g;
    public MessageHub h;
    public Room i;
    public InterfaceC909240Zex j;
    public ItemMobParam k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f12149m;
    public final Lazy n;
    public final C0ZON o;
    public final C670660QCf p;

    @Override // X.C0Q80
    public final int LJJLIIIJLJLI() {
        return 5;
    }

    @Override // X.C0Q80
    public final int S6() {
        return 5;
    }

    @Override // X.C0Q80
    public final String Kc() {
        return this.f12149m;
    }

    @Override // X.C0Q80
    public final boolean X8() {
        return this.l;
    }

    @Override // X.C0Q80
    public final FrameLayout getContainerView() {
        return this.d;
    }

    @Override // X.C0Q80
    public final MessageHub getMessageHub() {
        return this.p;
    }

    @Override // X.C0Q80
    public final InterfaceC311710C3q z5() {
        return this.f;
    }

    @Override // X.InterfaceC909040Zed
    public final InterfaceC904320ZSx z6() {
        return this.e;
    }

    @Override // X.C0Q80
    public final int getDesiredTopSpaceHeight() {
        return C14HE.LJIIJJI();
    }

    public final boolean LIZ() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    @Override // X.C0Q80
    public final InterfaceC669630Q8g LJJIIJZLJL() {
        InterfaceC909240Zex interfaceC909240Zex = this.j;
        if (interfaceC909240Zex != null) {
            return interfaceC909240Zex.LJJIIJZLJL();
        }
        return null;
    }

    @Override // X.C0Q80
    public final Context getContext() {
        Context context = this.d.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // X.C0Q80
    public final ILivePlayerClient getLivePlayerClient() {
        InterfaceC909240Zex interfaceC909240Zex = this.j;
        if (interfaceC909240Zex != null) {
            return interfaceC909240Zex.getLivePlayerClient();
        }
        return null;
    }

    @Override // X.C0Q80
    public final LivePlayerView getLivePlayerView() {
        InterfaceC909240Zex interfaceC909240Zex = this.j;
        if (interfaceC909240Zex != null) {
            return interfaceC909240Zex.getPlayerView();
        }
        return null;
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
        InterfaceC311710C3q interfaceC311710C3q = this.f;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LIZLLL();
        }
    }

    @Override // X.C0Q80
    public final String getEnterFromMerge() {
        String str;
        Map<String, String> map;
        String str2;
        ItemMobParam itemMobParam = this.k;
        if (itemMobParam == null || (map = itemMobParam.LJJIIJZLJL) == null || (str2 = map.get("enter_from_merge")) == null) {
            ItemMobParam itemMobParam2 = this.k;
            if (itemMobParam2 == null || (str = itemMobParam2.LJII) == null) {
                return "";
            }
            return str;
        }
        return str2;
    }

    @Override // X.InterfaceC909040Zed
    public final void O3() {
        String str = this.b;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call unloadMultiLinkCommonWidget: multiLinkCommonWidget = ");
        sb.append(this.e);
        a8(iHashCode, str, StringBuilderCache.release(sb), true);
        InterfaceC904320ZSx interfaceC904320ZSx = this.e;
        if (interfaceC904320ZSx != null) {
            ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJJI();
        }
        this.e = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
        UtilityKotlinExtentionsKt.setVisibilityGone(this.d);
    }

    @Override // X.C0Q80
    public final String getEnterMethod() {
        ItemMobParam itemMobParam;
        String str;
        String strLIZ;
        Map<String, String> map;
        ItemMobParam itemMobParam2 = this.k;
        if (((itemMobParam2 == null || (map = itemMobParam2.LJJIIJZLJL) == null || (str = map.get("enter_method")) == null) && ((itemMobParam = this.k) == null || (str = itemMobParam.LJIIIIZZ) == null)) || (strLIZ = C897660Z3h.LIZ(str)) == null) {
            return "live_cell";
        }
        return strLIZ;
    }

    @Override // X.InterfaceC909040Zed
    public final void u4() {
        InterfaceC904320ZSx livePreviewMultiLinkCommonWidget;
        String str = this.b;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call loadMultiLinkCommonWidget: multiLinkCommonWidget = ");
        sb.append(this.e);
        a8(iHashCode, str, StringBuilderCache.release(sb), true);
        if (this.e != null) {
            return;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            livePreviewMultiLinkCommonWidget = liveService.getLivePreviewMultiLinkCommonWidget();
        } else {
            livePreviewMultiLinkCommonWidget = null;
        }
        this.e = livePreviewMultiLinkCommonWidget;
        InterfaceC311710C3q interfaceC311710C3q = this.f;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LJFF = livePreviewMultiLinkCommonWidget;
        }
        if (livePreviewMultiLinkCommonWidget != null) {
            ((LivePreviewMultiLinkCommonWidget) livePreviewMultiLinkCommonWidget).LJIILJJIL(this, this, false, 0L);
        }
        if (this.g) {
            InterfaceC904320ZSx interfaceC904320ZSx = this.e;
            if (interfaceC904320ZSx != null) {
                ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJIJ();
            }
        } else {
            InterfaceC904320ZSx interfaceC904320ZSx2 = this.e;
            if (interfaceC904320ZSx2 != null) {
                ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx2).LJIJI();
            }
        }
        UtilityKotlinExtentionsKt.setVisibilityVisible(this.d);
    }

    @Override // X.InterfaceC909040Zed
    public final void K(String str) {
        InterfaceC311710C3q interfaceC311710C3q;
        if (str != null && (interfaceC311710C3q = this.f) != null) {
            ((C670050Q9w) interfaceC311710C3q).LJI(str);
        }
    }

    @Override // X.InterfaceC909040Zed
    public final void LJLL(VideoStateSeiData videoStateSeiData) {
        InterfaceC311710C3q interfaceC311710C3q;
        if (videoStateSeiData != null && (interfaceC311710C3q = this.f) != null) {
            ((C670050Q9w) interfaceC311710C3q).LJFF(videoStateSeiData);
        }
    }

    @Override // X.InterfaceC909040Zed
    public final void c5(ParseSeiData parseSeiData) {
        Intrinsics.checkNotNullParameter(parseSeiData, "parseSeiData");
        InterfaceC311710C3q interfaceC311710C3q = this.f;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LJII(parseSeiData);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0QCf] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0ZON] */
    public SearchLivePreviewMultiLinkWidget(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
        this.b = "SearchLivePreviewMultiLinkWidget";
        this.f12149m = "";
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(979));
        this.o = new OnWRDSDataUpdateListener() { // from class: X.0ZON
            public OnRoomDataSyncListener a;

            @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
            public final OnRoomDataSyncListener getDataSyncListener() {
                return this.a;
            }

            @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
            public final void setDataSyncListener(OnRoomDataSyncListener onRoomDataSyncListener) {
                this.a = onRoomDataSyncListener;
            }

            @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
            public final void LIZLLL(Object obj, String syncKey) {
                InterfaceC669510Q7u interfaceC669510Q7u;
                Intrinsics.checkNotNullParameter(syncKey, "syncKey");
                SearchLivePreviewMultiLinkWidget searchLivePreviewMultiLinkWidget = this.b;
                String str = searchLivePreviewMultiLinkWidget.b;
                int iHashCode = searchLivePreviewMultiLinkWidget.hashCode();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onWRDSDataUpdate, syncKey: ");
                sb.append(syncKey);
                searchLivePreviewMultiLinkWidget.a8(iHashCode, str, StringBuilderCache.release(sb), false);
                InterfaceC904320ZSx interfaceC904320ZSx = this.b.e;
                if (interfaceC904320ZSx != null && (interfaceC669510Q7u = ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).s) != null) {
                    interfaceC669510Q7u.LJLIIL(obj, syncKey);
                }
            }
        };
        FrameLayout frameLayout = new FrameLayout(container.getContext());
        this.d = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        container.addView(frameLayout);
        UtilityKotlinExtentionsKt.setVisibilityGone(frameLayout);
        this.p = new MessageHub() { // from class: X.0QCf
            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void addMessageListener(int i, OnMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    messageHub.addMessageListener(i, listener);
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void removeMessageListener(int i, OnMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    messageHub.removeMessageListener(i, listener);
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final <T extends IMessage> T LJ(String messageMethod, String str) {
                Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    return (T) messageHub.LJ(messageMethod, str);
                }
                return null;
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void addMessageListener(String method, OnMessageListener listener) {
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(listener, "listener");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    messageHub.addMessageListener(method, listener);
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void removeMessageListener(String method, OnMessageListener listener) {
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(listener, "listener");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    messageHub.removeMessageListener(method, listener);
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void removeWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(listener, "listener");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    messageHub.removeWRDSListener(type, listener);
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void addWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener, boolean z) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(listener, "listener");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    messageHub.addWRDSListener(type, listener, z);
                }
            }
        };
    }

    @Override // X.InterfaceC909040Zed
    public final void ba(int i, int i2, ParseSeiData parseSeiData) {
        Intrinsics.checkNotNullParameter(parseSeiData, "parseSeiData");
        String str = this.b;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call updateUILayout: targetUILayout = ");
        sb.append(i);
        sb.append(", fromUILayout = ");
        sb.append(i2);
        sb.append(", parseSeiData = ");
        sb.append(parseSeiData);
        a8(iHashCode, str, StringBuilderCache.release(sb), true);
        InterfaceC904320ZSx interfaceC904320ZSx = this.e;
        if (interfaceC904320ZSx != null) {
            ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJJIFFI(i, i2, parseSeiData);
        }
        InterfaceC311710C3q interfaceC311710C3q = this.f;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LJ(getRoom());
        }
        InterfaceC311710C3q interfaceC311710C3q2 = this.f;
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
            ALogger.e("LPSMultiLink", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(subTag);
        sb2.append('#');
        sb2.append(i);
        sb2.append(", ");
        sb2.append(content);
        ALogger.i("LPSMultiLink", StringBuilderCache.release(sb2));
    }
}
