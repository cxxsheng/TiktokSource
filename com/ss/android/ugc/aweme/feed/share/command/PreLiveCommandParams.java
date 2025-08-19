package com.ss.android.ugc.aweme.feed.share.command;

import O.O;
import X.C14NT;
import X.C20662215mT;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PreLiveCommandParams extends ShareCommandParams {
    public static final PreLiveCommandParams INSTANCE = new PreLiveCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("author_name");
        if (string == null) {
            string = "";
        }
        return CollectionsKt__CollectionsJVMKt.listOf(string);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        ShareParams shareParams = liveSharePackage.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://live?roomId=");
        sb.append(shareParams.getRoomId());
        sb.append("&user_id=");
        sb.append(shareParams.getOwnerId());
        sb.append("&liveId=");
        sb.append(shareParams.getRoomId());
        sb.append("&from=share&style=share&enter_method=click_share");
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
        String ownerId = liveSharePackage.a.getOwnerId();
        ownerId.toString();
        return new CommandMessageV1(ownerId, new HashMap(), strRelease);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final HashMap<String, String> LJIILJJIL(SharePackage sharePackage) {
        boolean z;
        HashMap map;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        HashMap<String, String> map2 = new HashMap<>();
        String string = sharePackage.getExtras().getString("announcement", "");
        if (string != null && !StringsKt__StringsKt.isBlank(string)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            map = new HashMap();
        } else {
            try {
                JSONObject jSONObject = new JSONObject(string);
                map = new HashMap();
                map.put("announcement_id", jSONObject.optString("announcement_id"));
                map.put("announcement_type", jSONObject.optString("announcement_type"));
                map.put("anchor_id", jSONObject.optString("anchor_id"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sha.com9.pre173", "glivann1exp", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                Log.e("PreLiveCommandParams", O.C(e.getMessage(), ""));
                map = new HashMap();
            }
        }
        if (!map.isEmpty()) {
            map2.put("extra_params", FormatExtensionKtKt.toJSONString(map));
        }
        return map2;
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
