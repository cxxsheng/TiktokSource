package com.ss.android.ugc.aweme.invite.util;

import X.C10W6;
import X.C20695415rp;
import X.C2247561CrH;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum;
import com.ss.android.ugc.aweme.invite.model.FamiliarInviteShareConfig;
import com.ss.android.ugc.aweme.invite.model.FamiliarInviteShareScene;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS65S0210000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FamiliarInviteShareHelper {
    public static Disposable LIZ;

    public static FamiliarInviteShareConfig LIZ(InvitePanelConfig invitePanelConfig) {
        Room room;
        FamiliarInviteShareScene familiarInviteShareScene;
        String idStr;
        String ownerUserIdString;
        String nickName;
        String ownerUserIdString2;
        String title;
        String str;
        String secUid;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        HashMap<String, String> mapLIZIZ;
        String str7;
        HashMap<String, String> mapLIZIZ2;
        HashMap<String, String> mapLIZIZ3;
        HashMap<String, String> mapLIZIZ4;
        Room room2;
        HashMap<String, String> mapLIZIZ5;
        HashMap<String, String> mapLIZIZ6;
        User owner;
        User owner2;
        ImageModel avatarMedium;
        List<String> urls;
        User owner3;
        DIAweTypeEnum dIAweTypeEnum;
        Long lValueOf = null;
        if (invitePanelConfig != null) {
            room = invitePanelConfig.LJIIIIZZ;
        } else {
            room = null;
        }
        FamiliarInviteShareConfig familiarInviteShareConfig = new FamiliarInviteShareConfig();
        if (invitePanelConfig != null && (dIAweTypeEnum = invitePanelConfig.LJJIJIL) != null && C20695415rp.LIZ[dIAweTypeEnum.ordinal()] == 1) {
            familiarInviteShareScene = FamiliarInviteShareScene.FEED_LIVE_SHARE;
        } else {
            familiarInviteShareScene = null;
        }
        familiarInviteShareConfig.LIZLLL = familiarInviteShareScene;
        familiarInviteShareConfig.LIZ = "口令已复制";
        String str8 = "";
        if (room == null || (idStr = room.getIdStr()) == null) {
            idStr = "";
        }
        familiarInviteShareConfig.LIZIZ = idStr;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        familiarInviteShareConfig.LIZJ = ownerUserIdString;
        familiarInviteShareConfig.LIZIZ();
        familiarInviteShareConfig.LIZIZ().putString("vs_room_log_params", "");
        Bundle bundleLIZIZ = familiarInviteShareConfig.LIZIZ();
        if (room == null || (owner3 = room.getOwner()) == null || (nickName = owner3.getNickName()) == null) {
            nickName = "";
        }
        bundleLIZIZ.putString("author_name", nickName);
        Bundle bundleLIZIZ2 = familiarInviteShareConfig.LIZIZ();
        if (room != null) {
            ownerUserIdString2 = room.getOwnerUserIdString();
        } else {
            ownerUserIdString2 = null;
        }
        bundleLIZIZ2.putString("author_id", ownerUserIdString2);
        familiarInviteShareConfig.LIZIZ().putString("room_id", familiarInviteShareConfig.LIZIZ);
        Bundle bundleLIZIZ3 = familiarInviteShareConfig.LIZIZ();
        if (room == null || (title = room.getTitle()) == null) {
            title = "";
        }
        bundleLIZIZ3.putString("room_title", title);
        Bundle bundleLIZIZ4 = familiarInviteShareConfig.LIZIZ();
        if (room == null || (owner2 = room.getOwner()) == null || (avatarMedium = owner2.getAvatarMedium()) == null || (urls = avatarMedium.getUrls()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) == null) {
            str = "";
        }
        bundleLIZIZ4.putString("video_cover", str);
        familiarInviteShareConfig.LIZIZ().putString("room_member_count", "");
        Bundle bundleLIZIZ5 = familiarInviteShareConfig.LIZIZ();
        if (room == null || (owner = room.getOwner()) == null || (secUid = owner.getSecUid()) == null) {
            secUid = "";
        }
        bundleLIZIZ5.putString("anchor_sec_uid", secUid);
        familiarInviteShareConfig.LIZIZ().putString("episode_stage", "");
        familiarInviteShareConfig.LIZIZ().putString("vs_room_log_params", "");
        Bundle bundleLIZIZ6 = familiarInviteShareConfig.LIZIZ();
        if (invitePanelConfig == null || (mapLIZIZ6 = invitePanelConfig.LIZIZ()) == null || (str2 = mapLIZIZ6.get("function_type")) == null) {
            str2 = "";
        }
        bundleLIZIZ6.putString("function_type", str2);
        Bundle bundleLIZIZ7 = familiarInviteShareConfig.LIZIZ();
        if (invitePanelConfig == null || (mapLIZIZ5 = invitePanelConfig.LIZIZ()) == null || (str3 = mapLIZIZ5.get("enter_from")) == null) {
            str3 = "";
        }
        bundleLIZIZ7.putString("enter_from", str3);
        Bundle bundleLIZIZ8 = familiarInviteShareConfig.LIZIZ();
        if (invitePanelConfig != null && (room2 = invitePanelConfig.LJIIIIZZ) != null) {
            lValueOf = Long.valueOf(room2.getAcquaintanceStatus());
        }
        bundleLIZIZ8.putString("privacy_status", C2247561CrH.LIZ(lValueOf));
        Bundle bundleLIZIZ9 = familiarInviteShareConfig.LIZIZ();
        if (invitePanelConfig == null || (mapLIZIZ4 = invitePanelConfig.LIZIZ()) == null || (str4 = mapLIZIZ4.get("event_page")) == null) {
            str4 = "";
        }
        bundleLIZIZ9.putString("event_page", str4);
        Bundle bundleLIZIZ10 = familiarInviteShareConfig.LIZIZ();
        if (invitePanelConfig == null || (mapLIZIZ3 = invitePanelConfig.LIZIZ()) == null || (str5 = mapLIZIZ3.get("enter_from_merge")) == null) {
            str5 = "";
        }
        bundleLIZIZ10.putString("enter_from_merge", str5);
        Bundle bundleLIZIZ11 = familiarInviteShareConfig.LIZIZ();
        if (invitePanelConfig == null || (mapLIZIZ2 = invitePanelConfig.LIZIZ()) == null || (str6 = mapLIZIZ2.get("enter_method")) == null) {
            str6 = "";
        }
        bundleLIZIZ11.putString("enter_method", str6);
        Bundle bundleLIZIZ12 = familiarInviteShareConfig.LIZIZ();
        if (invitePanelConfig != null && (mapLIZIZ = invitePanelConfig.LIZIZ()) != null && (str7 = mapLIZIZ.get("action_type")) != null) {
            str8 = str7;
        }
        bundleLIZIZ12.putString("action_type", str8);
        return familiarInviteShareConfig;
    }

    public static void LIZIZ(Context context, FamiliarInviteShareConfig familiarInviteShareConfig) {
        int iIntValue;
        String str;
        Integer schemaType;
        String schema;
        Integer schemaType2;
        Intrinsics.checkNotNullParameter(context, "context");
        Disposable disposable = LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        String str2 = "";
        String string = familiarInviteShareConfig.LIZIZ().getString("room_id", "");
        String string2 = familiarInviteShareConfig.LIZIZ().getString("author_id", "");
        String uid = C10W6.LIZJ().getUid();
        boolean zEquals = TextUtils.equals(string2, uid);
        FamiliarInviteShareScene familiarInviteShareScene = familiarInviteShareConfig.LIZLLL;
        if (familiarInviteShareScene != null && (schemaType2 = familiarInviteShareScene.getSchemaType()) != null) {
            iIntValue = schemaType2.intValue();
        } else {
            iIntValue = 0;
        }
        FamiliarInviteShareScene familiarInviteShareScene2 = familiarInviteShareConfig.LIZLLL;
        if (familiarInviteShareScene2 == null || (schemaType = familiarInviteShareScene2.getSchemaType()) == null || (schemaType.intValue() != 5 && schemaType.intValue() != 36)) {
            str = "";
        } else {
            FamiliarInviteShareScene familiarInviteShareScene3 = familiarInviteShareConfig.LIZLLL;
            if (familiarInviteShareScene3 == null || (schema = familiarInviteShareScene3.getSchema()) == null) {
                schema = "";
            }
            str = String.format(schema, Arrays.copyOf(new Object[]{string, uid, string}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        String str3 = familiarInviteShareConfig.LIZIZ;
        if (str3 != null) {
            str2 = str3;
        }
        LIZ = ShareUtilImpl.LJJJLIIL().LJIIJJI(context, iIntValue, str, str2).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS65S0210000_42(zEquals, familiarInviteShareConfig, context, 0), 66));
    }
}
