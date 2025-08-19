package com.ss.android.ugc.aweme.challenge.ui.select.utils;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.model.LiveChallenge;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallenge;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS75S1000000_24;
import kotlin.jvm.internal.ALambdaS78S0201000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class ChallengeSelectAppLogger {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String entranceType) {
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        LIZ("livesdk_self_defined", new ALambdaS75S1000000_24(entranceType, 0));
    }

    public static void LJI(SearchSugChallengeList searchChallengeList) {
        Intrinsics.checkNotNullParameter(searchChallengeList, "searchChallengeList");
        LIZ("trending_show", new ALambdaS912S0100000_28(searchChallengeList, 38));
    }

    public static void LIZ(String str, Function1 function1) {
        try {
            JSONObject jSONObject = new JSONObject();
            function1.invoke(jSONObject);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.challenge.ui.select.utils.ChallengeSelectAppLogger", "com.ss.android.ugc.aweme.challenge.ui.select.utils.ChallengeSelectAppLogger", "sendAppLog", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.sel2.ut.cha88", "senappl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJFF(SearchSugChallengeList searchChallengeList, SearchSugChallenge challenge) {
        Intrinsics.checkNotNullParameter(searchChallengeList, "searchChallengeList");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        if (!TextUtils.isEmpty(challenge.getCid()) && !TextUtils.isEmpty(challenge.getGroupId())) {
            LIZ("search", new ALambdaS501S0200000_28(searchChallengeList, challenge, 15));
        }
    }

    public static void LIZIZ(final long j, final String liveType, final String functionType) {
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        LIZ("livesdk_live_takepage_circle_panel_show", new Function1<JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.challenge.ui.select.utils.ChallengeSelectAppLogger$sendChallengeDialogExposure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                JSONObject sendAppLog = jSONObject;
                Intrinsics.checkNotNullParameter(sendAppLog, "$this$sendAppLog");
                sendAppLog.put("anchor_id", String.valueOf(j));
                sendAppLog.put("live_type", liveType);
                sendAppLog.put("function_type", functionType);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJII(SearchSugChallengeList searchChallengeList, int i, SearchSugChallenge challenge) {
        Intrinsics.checkNotNullParameter(searchChallengeList, "searchChallengeList");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        if (!TextUtils.isEmpty(challenge.getCid()) && !TextUtils.isEmpty(challenge.getGroupId())) {
            LIZ("trending_words_click", new ALambdaS78S0201000_28(searchChallengeList, i, challenge, 0));
        }
    }

    public static void LJIIIIZZ(SearchSugChallengeList searchChallengeList, int i, SearchSugChallenge challenge) {
        Intrinsics.checkNotNullParameter(searchChallengeList, "searchChallengeList");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        if (!TextUtils.isEmpty(challenge.getCid()) && !TextUtils.isEmpty(challenge.getGroupId())) {
            LIZ("trending_words_show", new ALambdaS78S0201000_28(searchChallengeList, i, challenge, 1));
        }
    }

    public static void LJ(final String entranceType, final LiveChallenge liveChallenge, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(liveChallenge, "liveChallenge");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        LIZ("livesdk_self_defined_success", new Function1<JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.challenge.ui.select.utils.ChallengeSelectAppLogger$sendCustomChallengeCommitSuccessEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                String cid;
                String str3;
                JSONObject sendAppLog = jSONObject;
                Intrinsics.checkNotNullParameter(sendAppLog, "$this$sendAppLog");
                sendAppLog.put("anchor_id", AccountProxyService.userService().getCurUserId());
                sendAppLog.put("entrance_type", entranceType);
                Challenge challengeLIZ = liveChallenge.LIZ();
                if (challengeLIZ != null) {
                    cid = challengeLIZ.getCid();
                } else {
                    cid = null;
                }
                sendAppLog.put("tag_id", cid);
                if (liveChallenge.LIZJ()) {
                    str3 = "self_defined";
                } else {
                    str3 = "search";
                }
                sendAppLog.put("tag_source", str3);
                String str4 = str;
                if (str4 != null) {
                    sendAppLog.put("room_id", str4);
                }
                String str5 = str2;
                if (str5 != null) {
                    sendAppLog.put("creation_id", str5);
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(final Challenge challenge, final String entranceType, String source, final String str, final String str2, final ChallengeSelectParams params) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(params, "params");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = source;
        if (Intrinsics.areEqual(challenge.getCid(), params.LJII())) {
            objectRef.element = MiPushMessage.KEY_CONTENT;
        }
        LIZ("livesdk_challenge_list_click", new Function1<JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.challenge.ui.select.utils.ChallengeSelectAppLogger$sendClickJoinButtonEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                String str3;
                JSONObject sendAppLog = jSONObject;
                Intrinsics.checkNotNullParameter(sendAppLog, "$this$sendAppLog");
                sendAppLog.put("anchor_id", AccountProxyService.userService().getCurUserId());
                sendAppLog.put("entrance_type", entranceType);
                sendAppLog.put("tag_id", challenge.getCid());
                sendAppLog.put("tag_source", objectRef.element);
                if (Intrinsics.areEqual(challenge.getCid(), params.LJII())) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                sendAppLog.put("is_auto", str3);
                String str4 = str;
                if (str4 != null) {
                    sendAppLog.put("room_id", str4);
                }
                String str5 = str2;
                if (str5 != null) {
                    sendAppLog.put("creation_id", str5);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
