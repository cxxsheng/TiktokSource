package com.ss.android.ugc.aweme.feed.share.command;

import X.C1027220cjF;
import X.C1027510cji;
import X.C1094460eTh;
import X.C1440650nU4;
import X.C207487161a;
import X.C21629519e6;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV3;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.link.UrlShorter;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VideoShareCommandParams extends ShareCommandParams {
    public static final VideoShareCommandParams INSTANCE = new VideoShareCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String shareWeiboDesc = ((AwemeSharePackage) sharePackage).a.getShareInfo().getShareWeiboDesc();
        if (shareWeiboDesc == null) {
            shareWeiboDesc = "";
        }
        return CollectionsKt__CollectionsJVMKt.listOf(shareWeiboDesc);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final Integer LJIILL(SharePackage sharePackage) {
        String string;
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareInfo shareInfo = ((AwemeSharePackage) sharePackage).a.getShareInfo();
        if (shareInfo == null || (string = sharePackage.getExtras().getString("click_button")) == null || (numLIZJ = C207487161a.LIZJ(shareInfo, string)) == null) {
            return null;
        }
        return Integer.valueOf(numLIZJ.intValue());
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final String LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareInfo shareInfo = ((AwemeSharePackage) sharePackage).a.getShareInfo();
        if (shareInfo == null) {
            return null;
        }
        String shareWeiboDesc = shareInfo.getShareWeiboDesc();
        String channel = sharePackage.getExtras().getString("click_button", "");
        String origin = sharePackage.getUrl();
        Intrinsics.checkNotNull(channel);
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(channel, "channel");
        String strLIZ = UrlShorter.LIZ(origin, channel, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(shareWeiboDesc);
        sb.append(strLIZ);
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f118043);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"{1}"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("force_command_message_share_scene");
        String str = "";
        if (TextUtils.isEmpty(string)) {
            String strLJIJI = LJIJI(sharePackage);
            Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage");
            String aid = ((AwemeSharePackage) sharePackage).a.getAid();
            if (aid != null) {
                str = aid;
            }
            return new CommandMessageV1(str, new HashMap(), strLJIJI);
        }
        String strLJIJI2 = LJIJI(sharePackage);
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage");
        String aid2 = ((AwemeSharePackage) sharePackage).a.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        if (string != null) {
            str = string;
        }
        return new CommandMessageV3(aid2, new HashMap(), strLJIJI2, str);
    }

    public final String LJIJI(SharePackage sharePackage) {
        String string;
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage");
        Aweme aweme = ((AwemeSharePackage) sharePackage).a;
        if (C21629519e6.LJIJI(aweme)) {
            return "aweme://aweme/closefriends/moments";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://aweme/detail/");
        sb.append(aweme.getAid());
        C1440650nU4 c1440650nU4 = new C1440650nU4(StringBuilderCache.release(sb));
        VideoShareCommandParams videoShareCommandParams = INSTANCE;
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType());
        videoShareCommandParams.getClass();
        C1094460eTh.LIZ(c1440650nU4, mapLIZ);
        String string2 = sharePackage.getExtras().getString("life_share_ext");
        if (string2 != null) {
            c1440650nU4.LIZLLL("life_share_ext", string2);
        }
        if (C1027220cjF.LIZIZ().getShareService().LJIJI() && (string = sharePackage.getExtras().getString("bcm")) != null && C1027510cji.LIZ(string)) {
            c1440650nU4.LIZLLL("bcm", string);
        }
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
        return strLJ;
    }
}
