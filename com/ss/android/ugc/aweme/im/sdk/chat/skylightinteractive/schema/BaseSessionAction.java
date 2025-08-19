package com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema;

import X.C0FF8;
import X.C1726000uuJ;
import X.C1754620veT;
import X.InterfaceC1726190uuc;
import Y.AContinuationS49S1000000_34;
import android.content.Context;
import android.os.Bundle;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.BaseSessionAction;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.ttm.player.MediaPlayer;
import java.io.Serializable;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class BaseSessionAction implements IRouteAction, InterfaceC1726190uuc {
    public abstract Task<Object> doAction(Context context, String str, SessionInfo sessionInfo, Bundle bundle);

    private final Task<SessionInfo> generateSessionInfo(Bundle bundle) {
        Task taskContinueWith = fetchIMUser(bundle).continueWith(new AContinuationS49S1000000_34(bundle.getString("conversation_key"), 0));
        Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
        return taskContinueWith;
    }

    private final SessionInfo resolveSessionInfoFromBundle(Bundle bundle) {
        Serializable serializable;
        if (bundle == null) {
            serializable = null;
        } else {
            try {
                serializable = bundle.getSerializable("session_info");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sky3.sc.bas124", "res5sesifbun", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (serializable instanceof SessionInfo) {
            return (SessionInfo) serializable;
        }
        return null;
    }

    private final Task<IMUser> fetchIMUser(Bundle bundle) {
        String string = bundle.getString("other_uid_key");
        String string2 = bundle.getString("other_sec_uid_key");
        String string3 = bundle.getString("conversation_key");
        if (IMExtensionsKt.isNonNullOrEmpty(string) && IMExtensionsKt.isNonNullOrEmpty(string2)) {
            Intrinsics.checkNotNull(string);
            Intrinsics.checkNotNull(string2);
            return fetchIMUserById(string, string2);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(string3)) {
            return fetchImUserByConversation(string3);
        }
        Task<IMUser> taskForError = Task.forError(new NullPointerException("can not fetch user"));
        Intrinsics.checkNotNull(taskForError);
        return taskForError;
    }

    private final Task<IMUser> fetchImUserByConversation(String str) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        String strValueOf = String.valueOf(C1754620veT.LJ(str));
        String strLJIJI = ConversationExtKt.LJIJI(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchImUserByConversation getUser: ");
        sb.append(strValueOf);
        sb.append(", ");
        sb.append(strLJIJI);
        IMLog.i(StringBuilderCache.release(sb));
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strValueOf;
        userRequestParam.LIZIZ = strLJIJI;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "quick-interactive--getUser";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS897S0100000_13(taskCompletionSource, (TaskCompletionSource<IMUser>) 512));
        Task<IMUser> task = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        return task;
    }

    @Override // X.InterfaceC1726190uuc
    public boolean isSupport(String schema, C1726000uuJ c1726000uuJ) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return true;
    }

    private final Task<IMUser> fetchIMUserById(String str, String str2) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchIMUserById getUser: ");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        IMLog.i(StringBuilderCache.release(sb));
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "quick-interactive--getUser";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS897S0100000_13(taskCompletionSource, (TaskCompletionSource<IMUser>) MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        Task<IMUser> task = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        return task;
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(final Context context, final String str, final Bundle bundle) {
        if (context != null && str != null && bundle != null) {
            SessionInfo sessionInfoResolveSessionInfoFromBundle = resolveSessionInfoFromBundle(bundle);
            if (sessionInfoResolveSessionInfoFromBundle != null) {
                return Task.forResult(doAction(context, str, sessionInfoResolveSessionInfoFromBundle, bundle));
            }
            return generateSessionInfo(bundle).continueWithTask(new Continuation() { // from class: X.0y7S
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    if (task.getError() != null) {
                        Exception error = task.getError();
                        Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
                        C559630LqQ.LJI(error, false, false, 14);
                        Exception error2 = task.getError();
                        Intrinsics.checkNotNullExpressionValue(error2, "getError(...)");
                        IMLog.e(error2);
                        return Task.forError(task.getError());
                    }
                    BaseSessionAction baseSessionAction = this.a;
                    Context context2 = context;
                    String str2 = str;
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    return baseSessionAction.doAction(context2, str2, (SessionInfo) result, bundle);
                }
            });
        }
        return null;
    }
}
