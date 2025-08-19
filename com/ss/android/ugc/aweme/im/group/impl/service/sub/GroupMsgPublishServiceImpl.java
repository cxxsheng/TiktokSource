package com.ss.android.ugc.aweme.im.group.impl.service.sub;

import X.C1727130uw8;
import X.C1831010xdg;
import android.content.Context;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.GroupMsgPublishHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupMsgPublishCheckServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMsgPublishServiceImpl {
    public static final GroupMsgPublishServiceImpl LIZ = new GroupMsgPublishServiceImpl();

    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GroupMsgPublishCheckServiceLogic groupMsgPublishCheckServiceLogic = (GroupMsgPublishCheckServiceLogic) RipsDslKt.getRipsService(context, GroupMsgPublishCheckServiceLogic.class, RipsScene.ChatRoom);
        if (groupMsgPublishCheckServiceLogic != null) {
            groupMsgPublishCheckServiceLogic.LJIIZILJ();
        }
    }

    public final void LIZ(C1831010xdg params, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GroupMsgPublishHelper.LIZIZ(params, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.service.sub.GroupMsgPublishServiceImpl$checkEnterPublish$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                callback.invoke(Boolean.valueOf(bool.booleanValue()));
                return Unit.INSTANCE;
            }
        });
    }

    public final boolean LIZIZ(SessionInfo sessionInfo, List msgList, String enterFrom, Map mobExt) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(mobExt, "mobExt");
        if (sessionInfo instanceof SessionInfo) {
            GroupMsgPublishHelper.LIZJ(new C1727130uw8(sessionInfo, msgList, "long_press_publish", enterFrom, "long_press_publish", mobExt));
            return true;
        }
        return false;
    }
}
