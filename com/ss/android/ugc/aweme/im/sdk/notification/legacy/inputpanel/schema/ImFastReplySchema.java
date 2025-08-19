package com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.schema;

import X.C1733320v67;
import X.C1752380var;
import X.C1848030y58;
import X.C1853520yDz;
import X.C1994307ko;
import X.C1ISK;
import X.C21629519e6;
import X.C562730LvQ;
import X.InterfaceC1733310v66;
import X.InterfaceC1854150yF0;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImReplyFriendsPushExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.BaseSessionAction;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.UIParams;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImFastReplySchema extends BaseSessionAction {
    public static final C1853520yDz Companion = new Object() { // from class: X.0yDz
    };

    private final void fillParams(C1848030y58 c1848030y58, Context context, Aweme aweme, Bundle bundle) {
        Map<String, String> map;
        String str;
        Map<String, String> map2;
        String str2;
        String str3;
        if (c1848030y58.LJIIIZ == null) {
            c1848030y58.LJIIIZ = new HashMap();
        }
        Map<String, String> map3 = c1848030y58.LJIIIZ;
        String str4 = ProfileManager.VERSION;
        if (map3 != null) {
            if (!C21629519e6.LJJIL(aweme)) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            map3.put("is_moment", str3);
        }
        Map<String, String> map4 = c1848030y58.LJIIIZ;
        if (map4 != null) {
            if (!C21629519e6.LJJJZ(aweme)) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            map4.put("is_new_story", str2);
        }
        C1994307ko.b.getClass();
        String str5 = "";
        if (Intrinsics.areEqual(C562730LvQ.LIZ(context).getEventType(), "close_friends_moment") && (map2 = c1848030y58.LJIIIZ) != null) {
            String enterFrom = C562730LvQ.LIZ(context).getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            map2.put("moment_enter_from", enterFrom);
        }
        if (c1848030y58.LJIIJ == null) {
            c1848030y58.LJIIJ = new HashMap();
        }
        Map<String, String> map5 = c1848030y58.LJIIJ;
        if (map5 != null) {
            if (!C21629519e6.LJJIL(aweme)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map5.put("is_moment", str);
        }
        Map<String, String> map6 = c1848030y58.LJIIJ;
        if (map6 != null) {
            if (!C21629519e6.LJJJZ(aweme)) {
                str4 = "0";
            }
            map6.put("is_new_story", str4);
        }
        if (Intrinsics.areEqual(C562730LvQ.LIZ(context).getEventType(), "close_friends_moment") && (map = c1848030y58.LJIIJ) != null) {
            String enterFrom2 = C562730LvQ.LIZ(context).getEnterFrom();
            if (enterFrom2 != null) {
                str5 = enterFrom2;
            }
            map.put("moment_enter_from", str5);
        }
        if ((ImReplyFriendsPushExp.LIZ & 1) != 0) {
            c1848030y58.LJIILIIL = true;
            c1848030y58.LJIILJJIL = bundle.getString("event_type");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.BaseSessionAction
    public Task<Object> doAction(Context context, String schema, SessionInfo sessionInfo, Bundle extra) {
        Aweme aweme;
        HashMap map;
        FragmentActivity fragmentActivity;
        boolean z;
        String string;
        C1848030y58 c1848030y58;
        String str;
        String str2;
        String string2;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Serializable serializable = extra.getSerializable("aweme");
        String str3 = null;
        if (serializable instanceof Aweme) {
            aweme = (Aweme) serializable;
        } else {
            aweme = null;
        }
        if (aweme == null) {
            Task<Object> taskForResult = Task.forResult(0);
            Intrinsics.checkNotNullExpressionValue(taskForResult, "forResult(...)");
            return taskForResult;
        }
        Serializable serializable2 = extra.getSerializable("log_map");
        if ((serializable2 instanceof HashMap) && (map = (HashMap) serializable2) != null) {
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                IMUser iMUserLIZJ = C1733320v67.LIZJ(aweme);
                if (iMUserLIZJ == null) {
                    Task<Object> taskForResult2 = Task.forResult(0);
                    Intrinsics.checkNotNullExpressionValue(taskForResult2, "forResult(...)");
                    return taskForResult2;
                }
                boolean zLJIILLIIL = C1ISK.LIZIZ.LJIILLIIL(aweme);
                String string3 = (String) map.get("custom_hint_left");
                if (string3 != null && string3.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                String str4 = "";
                if (!z) {
                    string = "";
                } else {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (!platformAbility.getCommonFeed().LJJIJIIJIL().equals(map.get("enter_method")) && !platformAbility.getCommonFeed().LJIILLIIL().equals(map.get("enter_method")) && !"fast_message_long_press".equals(map.get("enter_method"))) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        string3 = context.getString(R.string.__res_0x7f113f90);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        string = context.getString(R.string.__res_0x7f113f91);
                    } else if (Intrinsics.areEqual("send_message", map.get("send_reason"))) {
                        string3 = context.getString(R.string.__res_0x7f11495b);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        string = "";
                    } else {
                        string3 = "私信回复";
                        string = "的视频";
                    }
                }
                if (!Intrinsics.areEqual(map.get("REPLY_WHERE"), "NOTICE_PRIVATE_REPLY")) {
                    str3 = string;
                }
                if (zLJIILLIIL) {
                    InterfaceC1854150yF0 feedService = IMProxy.get().getFeedService();
                    User author = aweme.getAuthor();
                    Intrinsics.checkNotNull(author);
                    UIParams uIParamsLJIIIZ = feedService.LJIIIZ(author);
                    Intrinsics.checkNotNull(uIParamsLJIIIZ);
                    InterfaceC1733310v66 interfaceC1733310v66LJZL = IMProxy.get().getShareService().LJZL(1);
                    Intrinsics.checkNotNull(interfaceC1733310v66LJZL);
                    c1848030y58 = new C1848030y58(aweme, uIParamsLJIIIZ, new C1752380var(interfaceC1733310v66LJZL, 1, 1));
                    map.put("enter_method", "close_friends_moment_reply");
                    map.put(PushMessageHelper.MESSAGE_TYPE, "ref_message");
                    HashMap<String, String> mobParams = aweme.getMobParams();
                    if (mobParams == null || (str = mobParams.get("to_mode")) == null) {
                        str = "0";
                    }
                    map.put("to_mode", str);
                    User author2 = aweme.getAuthor();
                    if (author2 != null && (string2 = Integer.valueOf(author2.getFollowStatus()).toString()) != null) {
                        str4 = string2;
                    }
                    map.put("relation_tag", str4);
                    map.put("moment_type", C21629519e6.LJI(aweme));
                    if (aweme.original == 0) {
                        str2 = "upload";
                    } else {
                        str2 = "shoot";
                    }
                    map.put("content_source", str2);
                    c1848030y58.LJFF = map;
                } else {
                    UIParams uIParamsLJIIIIZZ = IMProxy.get().getFeedService().LJIIIIZZ(context, aweme);
                    Intrinsics.checkNotNull(uIParamsLJIIIIZZ);
                    uIParamsLJIIIIZZ.setAuthorLeftStr(string3);
                    uIParamsLJIIIIZZ.setAuthorRightStr(str3);
                    InterfaceC1733310v66 interfaceC1733310v66LJZL2 = IMProxy.get().getShareService().LJZL(1);
                    Intrinsics.checkNotNull(interfaceC1733310v66LJZL2);
                    c1848030y58 = new C1848030y58(aweme, uIParamsLJIIIIZZ, new C1752380var(interfaceC1733310v66LJZL2));
                    c1848030y58.LJFF = map;
                }
                fillParams(c1848030y58, context, aweme, extra);
                final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                IMLog.i("showReplyFragment");
                IMInternalProxy.get().getShareService().LJJLIIIJILLIZJL(fragmentActivity, c1848030y58, iMUserLIZJ, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.schema.ImFastReplySchema.doAction.1
                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareCancel(SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        IMLog.i("onShareCancel");
                        taskCompletionSource.trySetResult(2);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> contractList) {
                        Intrinsics.checkNotNullParameter(contractList, "contractList");
                        IMLog.i("onShareSuccessWithUser");
                        taskCompletionSource.trySetResult(1);
                    }
                });
                Task<Object> task = taskCompletionSource.getTask();
                Intrinsics.checkNotNull(task, "null cannot be cast to non-null type bolts.Task<kotlin.Any>");
                return task;
            }
            Task<Object> taskForResult3 = Task.forResult(0);
            Intrinsics.checkNotNullExpressionValue(taskForResult3, "forResult(...)");
            return taskForResult3;
        }
        Task<Object> taskForResult4 = Task.forResult(0);
        Intrinsics.checkNotNullExpressionValue(taskForResult4, "forResult(...)");
        return taskForResult4;
    }
}
