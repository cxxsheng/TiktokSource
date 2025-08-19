package com.ss.android.ugc.aweme.im.sdk.chat.view;

import X.AbstractC569940MGv;
import X.C0FF8;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C1838840xqJ;
import X.C555440Ljf;
import X.C569830MGk;
import android.graphics.Bitmap;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ParticipantUserViewHolder extends AbstractC569940MGv {
    public final RemoteImageView a;
    public final DuxTextView b;
    public final View c;
    public final RemoteImageView d;

    public final void i2(C569830MGk c569830MGk) {
        Long uid;
        IExternalSTService.AIPhotoUserInfoModel aIPhotoUserInfoModel = c569830MGk.LIZLLL;
        if (aIPhotoUserInfoModel != null && (uid = aIPhotoUserInfoModel.getUid()) != null) {
            uid.longValue();
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(c569830MGk.LIZLLL.getUid());
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "ParticipantUserViewHolder";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS486S0200000_13(this, c569830MGk, 99));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParticipantUserViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mec);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.med);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.meb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mea);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    @Override // X.AbstractC569940MGv
    public final void h2(C569830MGk user) {
        Long uid;
        Intrinsics.checkNotNullParameter(user, "user");
        if (user.LJ != null) {
            C1707880uR5.LJFF(this.c);
            C555440Ljf c555440Ljf = new C555440Ljf(this.d);
            c555440Ljf.LIZ("ParticipantUserViewHolder bind");
            c555440Ljf.LIZ.setConfig(Bitmap.Config.RGB_565);
            c555440Ljf.LIZ.LJFF = DimensUtilKt.LIZIZ(24);
            int iLIZIZ = DimensUtilKt.LIZIZ(24);
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJI = iLIZIZ;
            frescoLoadParams.setUrlModel(user.LJ);
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        } else if (user.LJFF != null) {
            C1707880uR5.LJFF(this.c);
            C555440Ljf c555440Ljf2 = new C555440Ljf(this.d);
            c555440Ljf2.LIZ.setConfig(Bitmap.Config.RGB_565);
            c555440Ljf2.LIZ.LJFF = DimensUtilKt.LIZIZ(24);
            c555440Ljf2.LIZ.LJI = DimensUtilKt.LIZIZ(24);
            c555440Ljf2.LIZ("ParticipantUserViewHolder bind");
            int iIntValue = user.LJFF.intValue();
            FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
            frescoLoadParams2.LJ = iIntValue;
            ImFrescoHelper.loadFresco(frescoLoadParams2);
        } else {
            C1707880uR5.LIZLLL(this.c);
        }
        IExternalSTService.AIPhotoUserInfoModel aIPhotoUserInfoModel = user.LIZLLL;
        if (aIPhotoUserInfoModel != null && (uid = aIPhotoUserInfoModel.getUid()) != null) {
            uid.longValue();
            Conversation conversationLJI = C1723450uqC.LIZ().LJI(user.LIZIZ);
            if (conversationLJI != null && conversationLJI.isGroupChat() && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJI)) {
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                String conversationId = conversationLJI.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                Long uid2 = user.LIZLLL.getUid();
                Intrinsics.checkNotNull(uid2);
                GroupMemberManager.LJIIIIZZ(uid2.longValue(), new ALambdaS236S0300000_13(this, user, conversationLJI, 23), conversationId, "ParticipantUserViewHolder");
                return;
            }
            i2(user);
        }
    }
}
