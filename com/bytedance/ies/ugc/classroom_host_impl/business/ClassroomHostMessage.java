package com.bytedance.ies.ugc.classroom_host_impl.business;

import X.C0LKR;
import X.C1836420xmP;
import X.C1837700xoT;
import android.content.Context;
import com.bytedance.classroom.hostapi.business.IHostMessage;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class ClassroomHostMessage implements IHostMessage {
    public static final C1837700xoT Companion = new Object() { // from class: X.0xoT
    };

    @Override // com.bytedance.classroom.hostapi.business.base.IBaseHostMessage
    public void jumpToGroupChat(Context context, String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
            c0lkr.LIZLLL = str;
            iIMServiceCreateIIMServicebyMonsterPlugin.getConversationService().LJIILL(context, c0lkr.LIZ(), null);
        }
    }

    @Override // com.bytedance.classroom.hostapi.business.base.IBaseHostMessage
    public void joinClassGroup(String str, String str2, Function1<? super Integer, Unit> function1, Function2<? super Integer, ? super String, Unit> function2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            IExternalGroupService groupService = IMProxy.get().getGroupService();
            AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(str);
            addGroupMemberParams.LIZ(C1836420xmP.LIZ(10, Long.parseLong(str2), null));
            addGroupMemberParams.LIZIZ(Long.valueOf(Long.parseLong(str2)));
            addGroupMemberParams.LJIIIIZZ = "edu";
            addGroupMemberParams.LJI("edu");
            addGroupMemberParams.LJII("ClassroomHostMessage");
            addGroupMemberParams.LJII = new ALambdaS481S0200000_8((Function2) function2, (Function2<? super Integer, ? super String, Unit>) function1, (Function1<? super Integer, Unit>) 41);
            groupService.LJIIIIZZ(addGroupMemberParams);
        }
    }
}
