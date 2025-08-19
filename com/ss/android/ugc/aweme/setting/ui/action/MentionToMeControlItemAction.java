package com.ss.android.ugc.aweme.setting.ui.action;

import X.C0W06;
import X.C2397761Imx;
import X.C511680JvH;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.model.MentionToMeControl;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.ui.action.MentionToMeControlItemAction;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import kotlin.jvm.internal.ALambdaS123S0101000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MentionToMeControlItemAction extends C0W06 {
    public static boolean e;
    public final CommonItemView c;
    public Integer d;

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0W2P
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "MentionToMeControlItemAction";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 1 && i != 2 && i != 5) {
                    return;
                }
                MentionToMeControlItemAction.e = false;
            }
        });
    }

    @Override // X.C0W08
    public final boolean isVisible() {
        MentionToMeControl mentionToMeControlLLLLLLIL;
        PushSettings pushSettingsCache = C2397761Imx.LIZIZ.getPushSettingsCache();
        if (pushSettingsCache != null && (mentionToMeControlLLLLLLIL = pushSettingsCache.LLLLLLIL()) != null) {
            return mentionToMeControlLLLLLLIL.LIZIZ();
        }
        return false;
    }

    public final void LIZ(int i) {
        this.b.al1(i, "allow_mention_to_me", new ALambdaS123S0101000_19(this, i, 11));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, MentionToMeControlItemAction.class.getName());
            LIZIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionToMeControlItemAction(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.Q.getValue().observe(fragmentActivity, new C511680JvH(new ALambdaS903S0100000_19(this, 609)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.setting.ui.action.MentionToMeControlItemAction r15, android.view.View r16) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.action.MentionToMeControlItemAction.LIZIZ(com.ss.android.ugc.aweme.setting.ui.action.MentionToMeControlItemAction, android.view.View):void");
    }
}
