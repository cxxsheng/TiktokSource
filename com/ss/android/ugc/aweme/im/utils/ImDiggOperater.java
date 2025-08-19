package com.ss.android.ugc.aweme.im.utils;

import O.O;
import X.C1731730v3Y;
import X.C1737120vCF;
import X.C1737140vCH;
import X.C1847680y4Z;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.im.abtest.ImDiggNotifySetting;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.experiment.ImDiggShareBugFixSetting;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ImDiggOperater {
    public static final boolean LIZ = ((Boolean) ImDiggNotifySetting.LIZ.getValue()).booleanValue();

    @JvmStatic
    public static final void LIZJ(Aweme data, String uid) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!LIZ) {
            return;
        }
        LJ(data, new ALambdaS85S1000000_34(uid, 20));
    }

    public static void LIZLLL(Message message, String failedReason) {
        Intrinsics.checkNotNullParameter(failedReason, "failedReason");
        C1847680y4Z.LIZIZ.LJIIJJI("chat", "like_share_notice", null, message, Boolean.TRUE, failedReason, ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZIZ(Aweme data, C1731730v3Y imAweme) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(imAweme, "imAweme");
        if (!LIZ) {
            return;
        }
        C1737120vCF c1737120vCF = imAweme.LJII;
        if (c1737120vCF == null) {
            LJ(data, AFLambdaS392S0000000_34.get$arr$(270));
        } else {
            LJ(data, new ALambdaS918S0100000_34(c1737120vCF, 891));
        }
    }

    @JvmStatic
    public static final void LJ(Aweme aweme, Function1<? super Aweme, Unit> function1) {
        List<StoryStruct> storyList;
        if (ImDiggShareBugFixSetting.LIZ() && C1737140vCH.LIZJ(aweme)) {
            StoryGroupStruct storyGroup = aweme.getStoryGroup();
            if (storyGroup != null && (storyList = storyGroup.getStoryList()) != null) {
                Iterator<T> it = storyList.iterator();
                while (it.hasNext()) {
                    Aweme story = ((StoryStruct) it.next()).getStory();
                    if (story != null) {
                        function1.invoke(story);
                    }
                }
                return;
            }
            return;
        }
        function1.invoke(aweme);
    }

    public static String LIZ(String str, String str2, String str3) {
        String strC = O.C("20220926,", Integer.valueOf(IIMAwemeIdProvider.DiggScene.IM_CHAT.ordinal()), Constants.ACCEPT_TIME_SEPARATOR_SP, str, Constants.ACCEPT_TIME_SEPARATOR_SP, str2, Constants.ACCEPT_TIME_SEPARATOR_SP, str3);
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }
}
