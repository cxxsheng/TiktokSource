package com.ss.android.ugc.aweme.feed.share.command;

import X.C14NT;
import X.C20662215mT;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class VsCommandParams extends ShareCommandParams {
    public static final VsCommandParams INSTANCE = new VsCommandParams();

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
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("current_period");
        if (string != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(' ');
            sb.append(sharePackage.getTitle());
            return CollectionsKt__CollectionsJVMKt.listOf(StringBuilderCache.release(sb));
        }
        return CollectionsKt__CollectionsJVMKt.listOf(sharePackage.getTitle());
    }

    public static HashMap LJIJI(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("click_button", "");
        HashMap map = new HashMap();
        map.put("is_vs", ProfileManager.VERSION);
        map.put("platform", string);
        String string2 = sharePackage.getExtras().getString("vs_room_log_params");
        if (StringUtilsKt.isNonNullOrEmpty(string2)) {
            Map map2 = (Map) GsonProtectorUtils.fromJson(GsonUtil.getGson(), string2, new TypeToken<Map<String, ? extends String>>() { // from class: X.088U
            }.getType());
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    map.put(key, value);
                }
            }
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        String strRelease;
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        ShareParams shareParams = liveSharePackage.a;
        int episodeStage = shareParams.getEpisodeStage();
        if (episodeStage != 1) {
            if (episodeStage != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sslocal://webcast_vs_room?episode_stage=3&episode_id=");
                sb.append(shareParams.getEpisodeId());
                sb.append("&enter_from_merge=share&enter_method=click_share");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sslocal://webcast_vs_room?episode_stage=2&room_id=");
                sb2.append(shareParams.getRoomId());
                sb2.append("&user_id=");
                sb2.append(shareParams.getUserIdStr());
                sb2.append("&enter_from_merge=share&enter_method=click_share");
                strRelease = StringBuilderCache.release(sb2);
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sslocal://webcast_vs_room?episode_stage=1&room_id=");
            sb3.append(shareParams.getRoomId());
            sb3.append("&user_id=");
            sb3.append(shareParams.getUserIdStr());
            sb3.append("&enter_from_merge=share&enter_method=click_share");
            strRelease = StringBuilderCache.release(sb3);
        }
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
        String strValueOf = String.valueOf(liveSharePackage.a.getEpisodeId());
        if (!(sharePackage instanceof LiveSharePackage) || (map = liveSharePackage.a.getActivityInfo()) == null) {
            map = new HashMap<>();
        }
        return new CommandMessageV1(strValueOf, map, strRelease);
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

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final void LJIJ(int i, String enterFrom, SharePackage sharePackage) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (((LiveSharePackage) sharePackage).a.getEpisodeStage() == 1) {
            str = "vs_livesdk_token_show";
        } else {
            str = "vs_video_token_show";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, LJIJI(sharePackage), "com.ss.android.ugc.aweme.feed.share.command.VsCommandParams", "com.ss.android.ugc.aweme.feed.share.command.VsCommandParams", "onShowDialogMob", "(ILjava/lang/String;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
    }

    @Override // X.C1094460eTh
    public final void LJII(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        Object obj;
        String str;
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
        if (((LiveSharePackage) sharePackage).a.getEpisodeStage() == 1) {
            str = "vs_livesdk_token_click";
        } else {
            str = "vs_video_token_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(LJIJI(sharePackage));
        eventMapBuilderNewBuilder.appendParam("click_position", "attach");
        eventMapBuilderNewBuilder.appendParam("schema_type", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.command.VsCommandParams", "com.ss.android.ugc.aweme.feed.share.command.VsCommandParams", "onSuccessMob", "(ILcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
    }
}
