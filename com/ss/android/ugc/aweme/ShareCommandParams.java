package com.ss.android.ugc.aweme;

import X.C1094460eTh;
import X.C20655115lK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV2;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.share.CommandShareParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class ShareCommandParams extends C1094460eTh {
    public String LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return null;
    }

    @Deprecated(message = "已废弃，请勿使用。", replaceWith = @ReplaceWith(expression = "在分享平台配置ShareScene，并在getCommandMessage()方法中赋值", imports = {}))
    public String LJIIJJI(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return "";
    }

    public Command LJIIL(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return null;
    }

    public Integer LJIILL(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return null;
    }

    public boolean LJIILLIIL(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return false;
    }

    public void LJIJ(int i, String enterFrom, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public HashMap<String, String> LJIIIZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new HashMap<>();
    }

    public HashMap<String, String> LJIILJJIL(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new HashMap<>();
    }

    public List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new CommandMessageV2("", new HashMap(), "");
    }

    public String LJIILIIL(SharePackage sharePackage, String str) {
        String extraParams;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CommandShareParams commandShareParamsLIZ = C20655115lK.LIZ(sharePackage);
        String json = null;
        if (commandShareParamsLIZ != null) {
            extraParams = commandShareParamsLIZ.getExtraParams();
        } else {
            extraParams = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(extraParams)) {
            CommandShareParams commandShareParamsLIZ2 = C20655115lK.LIZ(sharePackage);
            if (commandShareParamsLIZ2 == null) {
                return null;
            }
            return commandShareParamsLIZ2.getExtraParams();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLJIIJJI = LJIIJJI(sharePackage);
        if (StringUtilsKt.isNonNullOrEmpty(strLJIIJJI)) {
            linkedHashMap.put("config_id", strLJIIJJI);
        }
        Integer numLJIILL = LJIILL(sharePackage);
        if (numLJIILL != null) {
            linkedHashMap.put("share_channel_config", numLJIILL.toString());
        }
        if (LJIILLIIL(sharePackage)) {
            linkedHashMap.put("allow_degrade", ProfileManager.VERSION);
        }
        linkedHashMap.putAll(LJIIIZ(sharePackage));
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        try {
            json = GsonUtil.toJson(linkedHashMap);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ShareCommandParams", "getExtraCommandShareParams", "java/lang/Exception", ProfileManager.VERSION);
            return json;
        }
    }
}
