package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh;

import X.C0FF8;
import X.C1749930vWu;
import X.InterfaceC1857730yKm;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.view.WorkAroundAvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes31.dex */
public final class GroupChatViewHolder extends IMSessionViewHolder {
    public final Lazy H;

    public final ExViewStub M2() {
        return (ExViewStub) this.H.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.IMSessionViewHolder
    public final void J2(AvatarImageView avatarView) {
        Intrinsics.checkNotNullParameter(avatarView, "avatarView");
        C1749930vWu.LIZ(avatarView, true);
    }

    public final void L2(InterfaceC1857730yKm interfaceC1857730yKm) {
        ExViewStub exViewStubM2 = M2();
        if (exViewStubM2 != null) {
            exViewStubM2.setVisibility(8);
        }
        this.g.setVisibility(0);
        AvatarImageView avatarImageView = this.g;
        AppImageUri avatar = interfaceC1857730yKm.getAvatar();
        String title = interfaceC1857730yKm.getTitle();
        if (title == null) {
            title = "";
        }
        ImFrescoHelper.LJIIL(avatarImageView, avatar, title, R.drawable.__res_0x7f082898);
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x01c7  */
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(X.InterfaceC1857730yKm r9) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.GroupChatViewHolder.i2(X.0yKm):void");
    }

    public final void K2(WorkAroundAvatarImageView workAroundAvatarImageView, Long l) {
        if (l != null && l.longValue() > 0) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            String simpleName = Reflection.getOrCreateKotlinClass(GroupChatViewHolder.class).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            c0ff8.LIZ.LJ = simpleName;
            String string = l.toString();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = string;
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS486S0200000_13(workAroundAvatarImageView, this, 104));
            return;
        }
        if (workAroundAvatarImageView != null) {
            workAroundAvatarImageView.setActualImageResource(R.drawable.__res_0x7f082894);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatViewHolder(View itemView, String str, String str2) {
        super(itemView, str, str2);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 910));
    }
}
