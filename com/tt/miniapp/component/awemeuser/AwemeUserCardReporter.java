package com.tt.miniapp.component.awemeuser;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.tt.miniapp.event.InnerEventHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class AwemeUserCardReporter {
    public String awemeId;
    public final BdpAppContext bdpAppContext;
    public boolean followedWhenInit;
    public String functionType;
    public String nickname;
    public String uid;

    public final BdpAppContext getBdpAppContext() {
        return this.bdpAppContext;
    }

    public AwemeUserCardReporter(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.bdpAppContext = bdpAppContext;
        this.awemeId = "";
        this.nickname = "";
        this.uid = "";
        this.functionType = "";
    }

    public final void reportCardClick(boolean z, String clickType) {
        String str;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        BdpAppContext bdpAppContext = this.bdpAppContext;
        String str2 = this.awemeId;
        String str3 = this.nickname;
        String str4 = this.uid;
        if (z) {
            str = "float";
        } else {
            str = "insert";
        }
        InnerEventHelper.mpFollowAwemeUserCardClick(bdpAppContext, str2, str3, str4, str, this.functionType, clickType);
    }

    public final void reportCardShow(boolean z, boolean z2) {
        String str;
        String str2;
        BdpAppContext bdpAppContext = this.bdpAppContext;
        String str3 = this.awemeId;
        String str4 = this.nickname;
        String str5 = this.uid;
        if (z) {
            str = "float";
        } else {
            str = "insert";
        }
        String str6 = this.functionType;
        if (z2) {
            str2 = "unfollow";
        } else {
            str2 = "follow";
        }
        InnerEventHelper.mpFollowAwemeUserCardShow(bdpAppContext, str3, str4, str5, str, str6, str2);
    }

    public final void reportFollowResult(boolean z, String str) {
        String str2;
        BdpAppContext bdpAppContext = this.bdpAppContext;
        String str3 = this.awemeId;
        String str4 = this.nickname;
        String str5 = this.uid;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (this.followedWhenInit) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        InnerEventHelper.mpAwemeFollowResult(bdpAppContext, str3, str4, str5, boolValueOf, str2, str, this.functionType);
    }

    public final void reportCardClickResult(boolean z, String clickType, String resultType) {
        String str;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        BdpAppContext bdpAppContext = this.bdpAppContext;
        String str2 = this.awemeId;
        String str3 = this.nickname;
        String str4 = this.uid;
        if (z) {
            str = "float";
        } else {
            str = "insert";
        }
        InnerEventHelper.mpFollowAwemeUserCardClickResult(bdpAppContext, str2, str3, str4, str, this.functionType, clickType, resultType);
    }

    public final void setUpCommonData(String awemeId, String nickname, String uid, String functionType, boolean z) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        this.awemeId = awemeId;
        this.nickname = nickname;
        this.uid = uid;
        this.functionType = functionType;
        this.followedWhenInit = z;
    }
}
