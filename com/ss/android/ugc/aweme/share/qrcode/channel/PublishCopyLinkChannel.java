package com.ss.android.ugc.aweme.share.qrcode.channel;

import X.C1094360eTX;
import X.C20671215nv;
import X.C20673115oE;
import X.C21692819oJ;
import android.content.Context;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.config.ShareLinkConfig;
import com.ss.android.ugc.aweme.share.improve.channel.CopyLinkChannel;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.link.ShareLinkManager;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PublishCopyLinkChannel extends CopyLinkChannel {
    @Override // com.ss.android.ugc.aweme.share.improve.channel.CopyLinkChannel
    public final boolean LIZ(C20673115oE content, Context context) throws Resources.NotFoundException {
        String nickname;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(this.b instanceof AwemeSharePackage)) {
            return false;
        }
        StringBuilder sb = new StringBuilder("%s @");
        User author = ((AwemeSharePackage) this.b).a.getAuthor();
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(' ');
        String string = sb.toString();
        String string2 = context.getResources().getString(R.string.__res_0x7f11814a);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = string + string2;
        Lazy<Map<String, String>> lazy = LinkSharePlatformAction.h;
        ShareLinkParams shareLinkParamsLIZ = C1094360eTX.LIZ(1);
        if (shareLinkParamsLIZ == null) {
            shareLinkParamsLIZ = new ShareLinkParams();
        }
        C20671215nv c20671215nv = new C20671215nv();
        c20671215nv.LJFF = 1;
        String longUrl = shareLinkParamsLIZ.LJIILIIL(this.b);
        Intrinsics.checkNotNullParameter(longUrl, "longUrl");
        c20671215nv.LIZ = longUrl;
        c20671215nv.LJIIIZ = -1;
        String strLIZIZ = C21692819oJ.LIZIZ(str);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        c20671215nv.LJIIIIZZ = strLIZIZ;
        c20671215nv.LJIILLIIL = this.b.getIdentifier();
        String string3 = this.b.getExtras().getString("enter_from", "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        c20671215nv.LIZ(string3);
        ShareLinkManager.LIZIZ(new ShareLinkConfig(c20671215nv), context, new ALambdaS897S0100000_13(context, 644));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_video", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", this.b.getExtras().getString(ExtraKey.enterFrom.getValue())), TuplesKt.to("enter_method", this.b.getExtras().getString("enter_method")), TuplesKt.to("platform", "copy")), "com.ss.android.ugc.aweme.share.qrcode.channel.PublishCopyLinkChannel", "com.ss.android.ugc.aweme.share.qrcode.channel.PublishCopyLinkChannel", "shareLink", "(Lcom/ss/android/ugc/aweme/sharer/ShareLinkContent;Landroid/content/Context;)Z", "0");
        return true;
    }
}
