package com.ss.android.ugc.aweme.im.service;

import X.C1728580uyT;
import X.C1754270vdu;
import X.C1754620veT;
import X.InterfaceC399080Fe3;
import X.InterfaceC530110Kju;
import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceImpl;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.SingleChatProfileActivity2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.sub.SingleShareService;
import com.ss.android.ugc.aweme.im.single.api.ISingleBizService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes54.dex */
public final class SingleBizServiceImpl implements ISingleBizService {
    public static volatile SingleBizServiceImpl LIZ;

    public static SingleBizServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (SingleBizServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SingleBizServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.single.api.ISingleBizService
    public final InterfaceC399080Fe3 LIZ() {
        return SingleShareService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.single.api.ISingleBizService
    public final InterfaceC530110Kju LIZIZ() {
        return PetAIServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.single.api.ISingleBizService
    public final void LIZJ(Activity context, IMUser user, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        String strLIZIZ;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intent intent = new Intent(context, (Class<?>) SingleChatProfileActivity2.class);
        String uid = user.getUid();
        if (uid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
            strLIZIZ = C1754620veT.LIZIZ(longOrNull.longValue());
        } else {
            strLIZIZ = null;
        }
        C1728580uyT.LIZ(intent, strLIZIZ);
        intent.putExtra("simple_uesr", user);
        intent.putExtra("is_stranger", z);
        intent.putExtra("is_author_supporter", z2);
        intent.putExtra("can_show_chat_call", z3);
        intent.putExtra("is_user_online", z5);
        intent.putExtra("open_block_setting_dialog", false);
        intent.putExtra("from_user_sec_uid", user.getSecUid());
        intent.putExtra("from_user_uid", user.getUid());
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(context, intent, 1);
        C1754270vdu.LIZ().LJI();
    }
}
