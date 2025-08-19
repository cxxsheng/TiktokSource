package com.ss.android.ugc.aweme.im.sdk.chat.viewholder;

import X.C1748700vUv;
import X.C1854550yFe;
import X.C20453514tu;
import X.C2249371CuC;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.consult.event.IMLiveRoomCloseEvent;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.live.settings.ChatMsgEnterLiveOpt;
import com.ss.android.ugc.aweme.live.settings.ChatMsgEnterLiveOptV2;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ShareLiveStateController implements View.OnAttachStateChangeListener {
    public final View a;
    public Message b;
    public ILiveContent c;
    public boolean d;
    public SessionInfo e;
    public Room f;
    public C2249371CuC g;
    public boolean h;
    public boolean i;
    public String j;
    public final Lazy k;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public ShareLiveStateController(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(395));
        itemView.addOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ((CompositeDisposable) this.k.getValue()).clear();
    }

    public final void LIZIZ(Bundle bundle) {
        String roomOwnerId;
        String roomSecOwnerId;
        EventBusWrapper.post(new IMLiveRoomCloseEvent());
        C1748700vUv c1748700vUv = C1748700vUv.LIZ;
        ILiveContent iLiveContent = this.c;
        String roomOwnerId2 = null;
        if (iLiveContent != null) {
            roomOwnerId = iLiveContent.getRoomOwnerId();
        } else {
            roomOwnerId = null;
        }
        ILiveContent iLiveContent2 = this.c;
        if (iLiveContent2 != null) {
            roomSecOwnerId = iLiveContent2.getRoomSecOwnerId();
        } else {
            roomSecOwnerId = null;
        }
        c1748700vUv.LIZIZ(bundle, roomOwnerId, roomSecOwnerId);
        C1854550yFe c1854550yFe = new C1854550yFe();
        ILiveContent iLiveContent3 = this.c;
        if (iLiveContent3 != null) {
            roomOwnerId2 = iLiveContent3.getRoomOwnerId();
        }
        c1854550yFe.LJIILIIL(roomOwnerId2, "chat", "click_head");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(long r10, android.os.Bundle r12, com.bytedance.android.livesdkapi.depend.model.live.Room r13) {
        /*
            r9 = this;
            r0 = 0
            r9.d = r0
            r1 = 0
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 != 0) goto Ld
            r9.LIZIZ(r12)
        Lc:
            return
        Ld:
            com.ss.android.ugc.aweme.im.consult.event.IMLiveRoomCloseEvent r0 = new com.ss.android.ugc.aweme.im.consult.event.IMLiveRoomCloseEvent
            r0.<init>()
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            if (r12 == 0) goto L1f
            r7.putAll(r12)
        L1f:
            com.bytedance.im.core.model.Message r0 = r9.b
            r2 = 1
            if (r0 == 0) goto L48
            long r0 = r0.getSender()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "share_user_id"
            r7.putString(r0, r1)
            com.bytedance.im.core.model.Message r0 = r9.b
            if (r0 == 0) goto Lb0
            int r1 = r0.getConversationType()
            int r0 = com.bytedance.im.core.client.IMEnum.ConversationType.GROUP_CHAT
            if (r1 != r0) goto Lb0
            java.lang.String r1 = "group"
        L43:
            java.lang.String r0 = "chat_type"
            r7.putString(r0, r1)
        L48:
            com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent r0 = r9.c
            if (r0 == 0) goto Lc
            boolean r0 = r0.isGroupLive()
            if (r0 != r2) goto L78
            java.lang.String r5 = "group_live_cover"
        L54:
            android.view.View r0 = r9.a
            android.content.Context r1 = r0.getContext()
            com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent r0 = r9.c
            r3 = 0
            if (r0 == 0) goto L76
            java.lang.String r2 = r0.getRoomOwnerId()
        L63:
            com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent r0 = r9.c
            if (r0 == 0) goto L6b
            java.lang.String r3 = r0.getRoomSecOwnerId()
        L6b:
            java.lang.String r4 = java.lang.String.valueOf(r10)
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r6 = r9.e
            r8 = r13
            X.C1865790yXm.LJIIZILJ(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        L76:
            r2 = r3
            goto L63
        L78:
            com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent r0 = r9.c
            if (r0 == 0) goto L85
            boolean r0 = r0.isShowBottomCardFix()
            if (r0 != r2) goto L85
            java.lang.String r5 = "video_bar"
            goto L54
        L85:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r2 = r9.e
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo
            if (r0 == 0) goto Lad
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r2 = (com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo) r2
            java.lang.String r1 = r2.getGroupType()
            java.lang.String r0 = "fans"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Laa
            java.lang.String r1 = r2.getGroupType()
            java.lang.String r0 = "creator_fans"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lad
        Laa:
            java.lang.String r5 = "fansgroup_live_cover"
            goto L54
        Lad:
            java.lang.String r5 = "live_cover"
            goto L54
        Lb0:
            java.lang.String r1 = "private"
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ShareLiveStateController.LIZLLL(long, android.os.Bundle, com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0265  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final com.bytedance.android.livesdkapi.depend.model.live.Room r36, final android.os.Bundle r37, java.lang.String r38, boolean r39) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ShareLiveStateController.LIZJ(com.bytedance.android.livesdkapi.depend.model.live.Room, android.os.Bundle, java.lang.String, boolean):void");
    }

    public final void LIZ(Room room, Room room2, C2249371CuC c2249371CuC, String str, Bundle bundle, boolean z) {
        Long lValueOf;
        Long lValueOf2;
        long id;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleDataIfSuccess notJump=");
        sb.append(z);
        sb.append(" oldRoom=");
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(" newRoom=");
        if (room != null) {
            lValueOf2 = Long.valueOf(room.getId());
        } else {
            lValueOf2 = null;
        }
        sb.append(lValueOf2);
        IMLog.i(StringBuilderCache.release(sb));
        if (room2 != null) {
            id = room2.getId();
        } else {
            id = 0;
        }
        EventBusWrapper.post(new C20453514tu(str, room, c2249371CuC, this.e));
        if (room != null) {
            long id2 = room.getId();
            if (id2 != 0) {
                id = id2;
            }
        }
        if (z) {
            return;
        }
        if (ChatMsgEnterLiveOptV2.INSTANCE.prePullStream() && ChatMsgEnterLiveOpt.INSTANCE.enablePrePullStream()) {
            LIZLLL(id, bundle, room);
        } else {
            LIZLLL(id, bundle, null);
        }
    }
}
