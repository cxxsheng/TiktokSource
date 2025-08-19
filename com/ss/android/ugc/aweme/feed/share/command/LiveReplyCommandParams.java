package com.ss.android.ugc.aweme.feed.share.command;

import X.C14NT;
import X.C20662215mT;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveReplyCommandParams extends ShareCommandParams {
    public static final LiveReplyCommandParams INSTANCE = new LiveReplyCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return CollectionsKt__CollectionsJVMKt.listOf(sharePackage.getTitle());
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final String LJIIJJI(SharePackage sharePackage) {
        LiveSharePackage liveSharePackage;
        String shareConfigId;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (sharePackage instanceof LiveSharePackage) {
            liveSharePackage = (LiveSharePackage) sharePackage;
        } else {
            liveSharePackage = null;
        }
        if (liveSharePackage == null || (shareConfigId = liveSharePackage.a.getShareConfigId()) == null) {
            return "";
        }
        return shareConfigId;
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final HashMap<String, String> LJIILJJIL(SharePackage sharePackage) {
        LiveSharePackage liveSharePackage;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            HashMap<String, String> extraParams = liveSharePackage.a.getExtraParams();
            if (extraParams == null) {
                return new HashMap<>();
            }
            return extraParams;
        }
        return new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        ShareParams shareParams = liveSharePackage.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_room?replay_id=");
        sb.append(shareParams.getEpisodeId());
        sb.append("&enter_from_merge=share&enter_method=click_share");
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
        String strValueOf = String.valueOf(liveSharePackage.a.getEpisodeId());
        if (!(sharePackage instanceof LiveSharePackage) || (map = liveSharePackage.a.getActivityInfo()) == null) {
            map = new HashMap<>();
        }
        return new CommandMessageV1(strValueOf, map, strRelease);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        LiveSharePackage liveSharePackage;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        HashMap<String, String> map = null;
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            String str = "";
            String string = sharePackage.getExtras().getString("click_button", "");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("room_id", String.valueOf(liveSharePackage.a.getRoomId()));
            eventMapBuilderNewBuilder.appendParam("platform", string);
            String userIdStr = liveSharePackage.a.getUserIdStr();
            if (userIdStr != null) {
                str = userIdStr;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str);
            eventMapBuilderNewBuilder.appendParam("share_type", "token");
            eventMapBuilderNewBuilder.appendParam("panel_type", "one_level");
            HashMap<String, String> logExtraParams = liveSharePackage.a.getLogExtraParams();
            if (logExtraParams instanceof HashMap) {
                map = logExtraParams;
            }
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_live", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.command.LiveReplyCommandParams", "com.ss.android.ugc.aweme.feed.share.command.LiveReplyCommandParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
        }
    }

    @Override // X.C1094460eTh
    public final void LIZLLL(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        C14NT c14nt;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Object obj = null;
        if (c20662215mT != null) {
            obj = c20662215mT.LIZ;
        }
        if ((obj instanceof C14NT) && (c14nt = (C14NT) obj) != null) {
            c14nt.LIZ(new Throwable());
        }
    }

    @Override // X.C1094460eTh
    public final void LJII(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        Object obj;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C14NT c14nt = null;
        if (c20662215mT != null) {
            obj = c20662215mT.LIZ;
        } else {
            obj = null;
        }
        if (obj instanceof C14NT) {
            c14nt = (C14NT) obj;
        }
        String string = sharePackage.getExtras().getString("click_button", "");
        if (c14nt != null) {
            c14nt.onSuccess(string, MiPushCommandMessage.KEY_COMMAND);
        }
    }
}
