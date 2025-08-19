package com.ss.android.ugc.aweme.following.refactor.blocks;

import X.AbstractC19460410y7;
import X.C03OY;
import X.C0HHR;
import X.C0T9N;
import X.C10931049e;
import X.C19463010yX;
import X.C19464110yi;
import X.C194748111b;
import X.C786510UmU;
import X.InterfaceC19460610y9;
import Y.ACListenerS75S0100000_38;
import android.content.res.Resources;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.CheckLiveStateEntranceOpt;
import com.ss.android.ugc.aweme.experiment.PreciseCheckLiveStateEntranceOpt;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class AvatarCellBlock extends AbstractC19460410y7<C19463010yX, C19464110yi> {
    public final AvatarImageWithVerify LJIIIZ;
    public final FrameLayout LJIIJ;
    public C10931049e LJIIJJI;

    @Override // X.InterfaceC19460510y8
    public final String getTag() {
        return "avatar_block";
    }

    @Override // X.AbstractC19460410y7
    public final ArrayList<String> LIZJ() {
        ArrayList<String> arrayList = new ArrayList<>();
        if (UIUtils.isViewVisible(this.LJIIIZ)) {
            arrayList.add("avatar");
        }
        return arrayList;
    }

    public final boolean LJIIJ(User user) {
        C19464110yi c19464110yi = (C19464110yi) this.LIZIZ;
        if (c19464110yi != null && c19464110yi.LIZ && !user.isCache && user.roomId > 0) {
            return true;
        }
        return false;
    }

    @Subscribe
    public final void onBindAvatarEvent(C786510UmU event) {
        User user;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZJ, "onDestroy")) {
            EventBusWrapper.unregister(this);
            return;
        }
        T t2 = this.LJII;
        if (t2 != 0 && (user = t2.LIZ) != null && Intrinsics.areEqual(String.valueOf(event.LIZIZ), user.getUid())) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS563S0200000_38(this, user, 56));
        }
    }

    @Override // X.AbstractC19460410y7
    public final void LIZIZ(C19463010yX data) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        C19464110yi c19464110yi = (C19464110yi) this.LIZIZ;
        if (c19464110yi != null && c19464110yi.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        UserVerify userVerify = null;
        if (z) {
            C03OY.LIZ(UnitUtils.dp2px(56.0d), this.LJIIIZ, null);
            C03OY.LIZ(UnitUtils.dp2px(66.0d), this.LIZ, null);
            C03OY.LIZ(UnitUtils.dp2px(64.0d), this.LJIIJ, null);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIJ, R.id.avatar_live_tag);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            C03OY.LIZ(UnitUtils.dp2px(40.0d), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(UnitUtils.dp2px(17.0d)));
            this.LIZ.requestLayout();
        }
        C19464110yi c19464110yi2 = (C19464110yi) this.LIZIZ;
        if (c19464110yi2 != null && c19464110yi2.LIZ) {
            LJIIIZ(data.LIZ);
        }
        User user = data.LIZ;
        AvatarImageWithVerify avatarImageWithVerify = this.LJIIIZ;
        UrlModel avatarThumb = user.avatar168x168;
        if (avatarThumb == null) {
            avatarThumb = user.getAvatarThumb();
        }
        if (avatarThumb != null) {
            userVerify = new UserVerify(avatarThumb, user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct());
        }
        avatarImageWithVerify.setUserData(userVerify);
        this.LJIIIZ.LIZJ();
        final String strLIZIZ = UserNameUtils.LIZIZ(data.LIZ, "");
        C0HHR.LJ(this.LJIIIZ, new C0T9N() { // from class: X.0X5V
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat info) throws Resources.NotFoundException {
                String strRelease;
                Intrinsics.checkNotNullParameter(info, "info");
                info.setClassName(Button.class.getName());
                if (ViewExtensionsKt.isVisibile(this.LIZ.LJIIJ)) {
                    String string = this.LIZ.LJIIJ.getContext().getResources().getString(R.string.__res_0x7f11514e);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZIZ);
                    sb.append("头像");
                    strRelease = String.format(string, Arrays.copyOf(new Object[]{StringBuilderCache.release(sb)}, 1));
                    Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLIZIZ);
                    sb2.append("头像");
                    strRelease = StringBuilderCache.release(sb2);
                }
                info.setContentDescription(strRelease);
            }
        });
        if (!((C194748111b) CheckLiveStateEntranceOpt.LIZIZ.getValue()).LIZ() && !PreciseCheckLiveStateEntranceOpt.INSTANCE.enableFollowList()) {
            z2 = false;
        } else {
            z2 = true;
        }
        C19464110yi c19464110yi3 = (C19464110yi) this.LIZIZ;
        if (c19464110yi3 != null && c19464110yi3.LJFF && z2) {
            EventBusWrapper.register(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.ss.android.ugc.aweme.profile.model.User r18) {
        /*
            Method dump skipped, instructions count: 823
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.refactor.blocks.AvatarCellBlock.LJIIIZ(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarCellBlock(View view, C19464110yi config, InterfaceC19460610y9 interfaceC19460610y9) {
        super(view, config, interfaceC19460610y9);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AvatarImageWithVerify avatarImageWithVerify = (AvatarImageWithVerify) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIIIZ = avatarImageWithVerify;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.bfc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIJ = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        avatarImageWithVerify.LJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageWithVerify, new ACListenerS75S0100000_38(this, 17));
    }
}
