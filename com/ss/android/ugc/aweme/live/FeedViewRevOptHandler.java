package com.ss.android.ugc.aweme.live;

import X.C670810QCu;
import X.C908980ZeX;
import X.C909010Zea;
import X.InterfaceC21043117Gg;
import X.InterfaceC908850ZeK;
import X.InterfaceC908990ZeY;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.ss.android.ugc.aweme.live.FeedViewRevOptHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class FeedViewRevOptHandler implements OnMessageListener {
    public final InterfaceC908990ZeY a;
    public final List<IMessage> b;
    public boolean c;
    public MessageHub d;
    public String e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final C909010Zea i;
    public final C908980ZeX j;
    public final Lazy k;

    public final List<IMessage> LIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.b);
        return arrayList;
    }

    public final void LIZLLL() {
        if (this.c) {
            MessageHub messageHub = this.d;
            if (messageHub != null) {
                messageHub.removeMessageListener(MessageType.LINK_MIC_BATTLE.getIntType(), this);
            }
            MessageHub messageHub2 = this.d;
            if (messageHub2 != null) {
                messageHub2.removeMessageListener(MessageType.LINK_MIC_BATTLE_FINISH.getIntType(), this);
            }
            MessageHub messageHub3 = this.d;
            if (messageHub3 != null) {
                messageHub3.removeMessageListener(MessageType.PROFIT_INTERACTION_SCORE.getIntType(), this);
            }
            this.c = false;
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage == null) {
            return;
        }
        ((ArrayList) this.b).add(iMessage);
    }

    public final void LIZJ(MessageHub messageHub) {
        if (!this.h) {
            return;
        }
        LIZLLL();
        this.d = messageHub;
        if (!this.c) {
            this.c = true;
            if (messageHub != null) {
                messageHub.addMessageListener(MessageType.LINK_MIC_BATTLE.getIntType(), this);
            }
            MessageHub messageHub2 = this.d;
            if (messageHub2 != null) {
                messageHub2.addMessageListener(MessageType.LINK_MIC_BATTLE_FINISH.getIntType(), this);
            }
            MessageHub messageHub3 = this.d;
            if (messageHub3 != null) {
                messageHub3.addMessageListener(MessageType.PROFIT_INTERACTION_SCORE.getIntType(), this);
            }
        }
    }

    public final void LIZIZ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (this.f && StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "\\\"ver\\\":2,", false, 2, (Object) null)) {
            this.e = sei;
            InterfaceC908850ZeK interfaceC908850ZeK = (InterfaceC908850ZeK) this.k.getValue();
            if (interfaceC908850ZeK != null) {
                interfaceC908850ZeK.updateSei(sei);
            }
            this.a.LIZLLL(2);
            return;
        }
        if (!this.g || !StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "\\\"ver\\\":6,", false, 2, (Object) null)) {
            return;
        }
        this.e = sei;
        InterfaceC908850ZeK interfaceC908850ZeK2 = (InterfaceC908850ZeK) this.k.getValue();
        if (interfaceC908850ZeK2 != null) {
            interfaceC908850ZeK2.updateSei(sei);
        }
        this.a.LIZLLL(6);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0ZeX] */
    public FeedViewRevOptHandler(InterfaceC908990ZeY callback) {
        boolean z;
        C670810QCu c670810QCu;
        C670810QCu c670810QCu2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        this.b = new ArrayList();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (c670810QCu2 = (C670810QCu) liveService.getLiveSettingValue("live_player_rev_smooth_enter_room", new C670810QCu())) != null && c670810QCu2.LIZIZ(2)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        ILiveService liveService2 = TTLiveService.getLiveService();
        this.g = (liveService2 == null || (c670810QCu = (C670810QCu) liveService2.getLiveSettingValue("live_player_rev_smooth_enter_room", new C670810QCu())) == null || !c670810QCu.LIZIZ(6)) ? false : true;
        ILiveService liveService3 = TTLiveService.getLiveService();
        this.h = liveService3 != null ? Intrinsics.areEqual(liveService3.getLiveSettingValue("live_feed_rev_msg_opt", Boolean.FALSE), Boolean.TRUE) : false;
        this.i = C909010Zea.a;
        this.j = new InterfaceC21043117Gg() { // from class: X.0ZeX
            @Override // X.InterfaceC21043117Gg
            public final void F4(String str) {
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

            @Override // X.InterfaceC909140Zen
            public final void onSeiUpdated(SeiAppData seiAppData) {
                FeedViewRevOptHandler feedViewRevOptHandler = this.a;
                feedViewRevOptHandler.a.LIZ(seiAppData, feedViewRevOptHandler.e);
            }
        };
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 749));
    }
}
