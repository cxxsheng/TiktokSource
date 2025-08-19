package com.ss.android.ugc.aweme.discover.discuss.module;

import X.C850710XIs;
import X.C896350YzG;
import X.InterfaceC1071160ds7;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class InterestIntentionBottomBarComponent implements InterfaceC1071160ds7 {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC1071160ds7
    public final View getView() {
        return (View) this.LIZJ.getValue();
    }

    public final void LIZLLL() {
        int iLIZIZ;
        int iLIZIZ2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        final IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL.userService().isLogin()) {
            User curUser = iAccountServiceLIZLLL.userService().getCurUser();
            ImageView imageView = (ImageView) this.LJ.getValue();
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ViewExtensionFunctionsKt.setMargin((View) this.LIZLLL.getValue(), (int) C850710XIs.LIZIZ(4), -1, -1, -1);
            if (curUser != null) {
                View view = (View) this.LJ.getValue();
                if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
                    iLIZIZ = layoutParams2.width;
                } else {
                    iLIZIZ = (int) C850710XIs.LIZIZ(30);
                }
                View view2 = (View) this.LJ.getValue();
                if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                    iLIZIZ2 = layoutParams.height;
                } else {
                    iLIZIZ2 = (int) C850710XIs.LIZIZ(30);
                }
                FrescoHelper.LJI((SimpleDraweeView) this.LJ.getValue(), curUser.getAvatarThumb(), iLIZIZ, iLIZIZ2, "InterestIntentionBottomBarComponent");
                return;
            }
            return;
        }
        iAccountServiceLIZLLL.addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0dsA
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "InterestIntentionBottomBarComponent";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z && i == 1) {
                    this.a.LIZLLL();
                    iAccountServiceLIZLLL.removeLoginOrLogoutListener(this);
                }
            }
        });
        ImageView imageView2 = (ImageView) this.LJ.getValue();
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        ViewExtensionFunctionsKt.setMargin((View) this.LIZLLL.getValue(), (int) C850710XIs.LIZIZ(12), -1, -1, -1);
    }

    @Override // X.InterfaceC1071160ds7
    public final void LIZ(ACListenerS42S0100000_4 listener) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l49)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, listener);
        }
    }

    @Override // X.InterfaceC1071160ds7
    public final void LIZJ(View.OnClickListener listener) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l4__res_0x7f0a51bc)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, listener);
        }
    }

    @Override // X.InterfaceC1071160ds7
    public final void LIZIZ(C896350YzG c896350YzG) {
        TextView textView;
        if (c896350YzG != null && !c896350YzG.LIZLLL()) {
            View view = getView();
            if (view != null) {
                view.setVisibility(0);
            }
            LIZLLL();
            String strLJFF = c896350YzG.LJFF();
            if (strLJFF != null && (textView = (TextView) this.LIZLLL.getValue()) != null) {
                textView.setText(strLJFF);
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public InterestIntentionBottomBarComponent(Context context, ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LIZ = context;
        this.LIZIZ = parentView;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 452));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 450));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 451));
    }
}
