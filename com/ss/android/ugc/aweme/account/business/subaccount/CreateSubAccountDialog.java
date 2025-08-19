package com.ss.android.ugc.aweme.account.business.subaccount;

import X.C012F;
import X.C0VKD;
import X.C0VKE;
import X.C0VKF;
import X.C0VKH;
import X.C0W3D;
import X.C1273204rn;
import X.C1273304ro;
import X.C2256591DDy;
import X.C793650Uy0;
import X.InterfaceC2256521DDr;
import Y.ACListenerS32S0200000_19;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.ui.AccountChooseLoginWayView;
import com.ss.android.ugc.aweme.account.model.SubAccountCallbackType;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarWithBorderView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CreateSubAccountDialog extends BottomSheetDialog implements InterfaceC2256521DDr {
    public static final C0VKE Companion = new Object() { // from class: X.0VKE
    };
    public final Activity activity;
    public CreateSubAccountLogicHandler dialogLogicHandler;
    public Integer dialogType;
    public final String enterFrom;
    public Function2<? super SubAccountCallbackType, ? super Map<String, ? extends Object>, Unit> mCallback;
    public final Integer mErrorCode;
    public final String mErrorMsg;
    public C0VKD params;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return true;
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final Integer getDialogType() {
        return this.dialogType;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Function2<SubAccountCallbackType, Map<String, ? extends Object>, Unit> getMCallback() {
        return this.mCallback;
    }

    public final Integer getMErrorCode() {
        return this.mErrorCode;
    }

    public final String getMErrorMsg() {
        return this.mErrorMsg;
    }

    public final C0VKD getParams() {
        return this.params;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    private final void hideAllBottomView() {
        View viewFindViewById = findViewById(R.id.rz);
        if (viewFindViewById != null) {
            ViewExtensionsKt.makeGone(viewFindViewById);
        }
        View viewFindViewById2 = findViewById(R.id.r3);
        if (viewFindViewById2 != null) {
            ViewExtensionsKt.makeGone(viewFindViewById2);
        }
    }

    private final void judgeRealDialogType() {
        if (!this.enterFrom.equals("privacy_setting") && !this.enterFrom.equals("personal_homepage_guide")) {
            this.dialogType = Integer.valueOf(DialogType.CREATE_WITH_SWITCH_VERTICALLY.getValue());
        }
    }

    private final void initView() {
        ((AvatarWithBorderView) findViewById(R.id.rx)).setBorderColor(R.color.BGReverse);
        ((AvatarWithBorderView) findViewById(R.id.rx)).setBorderWidth(3);
        FrescoHelper.LJIIJJI(C0W3D.LIZIZ(AccountProxyService.userService().getCurUser()), (RemoteImageView) findViewById(R.id.rx));
        ((SimpleDraweeView) findViewById(R.id.ry)).setActualImageResource(R.drawable.__res_0x7f0807ca);
        initDialogType();
        fitForPad();
    }

    private final void mobDialogNotify() {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        String str = this.enterFrom;
        if (str == null) {
            str = "";
        }
        c793650Uy0.LJFF("enter_from", str);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        CreateSubAccountHelper createSubAccountHelper = CreateSubAccountHelper.LIZ;
        C0VKH c0vkh = DialogType.Companion;
        Integer num = this.dialogType;
        c0vkh.getClass();
        DialogType dialogTypeLIZ = C0VKH.LIZ(num);
        createSubAccountHelper.getClass();
        c793650Uy0.LJFF("panel_type", CreateSubAccountHelper.LIZ(dialogTypeLIZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_account_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountDialog", "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountDialog", "mobDialogNotify", "()V", "0");
    }

    private final void fitForPad() {
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            findViewById(R.id._01h_res_0x7f0aafcd).setVisibility(8);
            ViewGroup.LayoutParams layoutParams = findViewById(R.id.r2).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = UnitUtils.dp2px(28.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.r2), layoutParams2);
            C0VKH c0vkh = DialogType.Companion;
            Integer num = this.dialogType;
            c0vkh.getClass();
            int i = C0VKF.LIZ[C0VKH.LIZ(num).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return;
                    }
                    View viewFindViewById = findViewById(R.id._0hf_res_0x7f0aac93);
                    if (viewFindViewById != null) {
                        ViewGroup.LayoutParams layoutParams3 = viewFindViewById.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams3).setMargins(UnitUtils.dp2px(16.0d), UnitUtils.dp2px(0.0d), UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d));
                        return;
                    }
                    return;
                }
                View viewFindViewById2 = findViewById(R.id._3_n_res_0x7f0ac49b);
                if (viewFindViewById2 != null) {
                    ViewGroup.LayoutParams layoutParams4 = viewFindViewById2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams4).setMargins(UnitUtils.dp2px(48.0d), UnitUtils.dp2px(24.0d), UnitUtils.dp2px(48.0d), UnitUtils.dp2px(16.0d));
                    return;
                }
                return;
            }
            ViewGroup.LayoutParams layoutParams5 = findViewById(R.id.r3).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams5).setMargins(UnitUtils.dp2px(48.0d), UnitUtils.dp2px(24.0d), UnitUtils.dp2px(48.0d), UnitUtils.dp2px(54.0d));
        }
    }

    private final void initDialogType() {
        CreateSubAccountLogicHandler$initCreateBtnClickListener$1 createSubAccountLogicHandler$initCreateBtnClickListener$1;
        judgeRealDialogType();
        hideAllBottomView();
        C0VKH c0vkh = DialogType.Companion;
        Integer num = this.dialogType;
        c0vkh.getClass();
        DialogType dialogTypeLIZ = C0VKH.LIZ(num);
        CreateSubAccountLogicHandler createSubAccountLogicHandler = this.dialogLogicHandler;
        if (createSubAccountLogicHandler != null) {
            createSubAccountLogicHandler$initCreateBtnClickListener$1 = new CreateSubAccountLogicHandler$initCreateBtnClickListener$1(createSubAccountLogicHandler);
        } else {
            createSubAccountLogicHandler$initCreateBtnClickListener$1 = null;
        }
        int i = C0VKF.LIZ[dialogTypeLIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        View viewFindViewById = findViewById(R.id.rz);
                        if (viewFindViewById != null) {
                            ViewExtensionsKt.LJIIIIZZ(viewFindViewById);
                        }
                        TextView textView = (TextView) findViewById(R.id.se);
                        if (textView != null) {
                            textView.setText("创建新账号，结交新朋友");
                        }
                        TextView textView2 = (TextView) findViewById(R.id.sd);
                        if (textView2 != null) {
                            textView2.setText("设置头像和昵称，两步轻松创建账号");
                        }
                        View viewFindViewById2 = findViewById(R.id.rt);
                        if (viewFindViewById2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS32S0200000_19(this, dialogTypeLIZ, 7));
                        }
                        View viewFindViewById3 = findViewById(R.id.r1);
                        if (viewFindViewById3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, createSubAccountLogicHandler$initCreateBtnClickListener$1);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                View viewFindViewById4 = findViewById(R.id.se);
                if (viewFindViewById4 != null) {
                    ViewExtensionsKt.makeGone(viewFindViewById4);
                }
                View viewFindViewById5 = findViewById(R.id.sd);
                if (viewFindViewById5 != null) {
                    ViewExtensionsKt.makeGone(viewFindViewById5);
                }
                ViewStub viewStub = (ViewStub) findViewById(R.id.b3__res_0x7f0a11b0);
                if (viewStub != null) {
                    viewStub.setLayoutResource(R.layout.__res_0x7f0d036a);
                }
                ViewStub viewStub2 = (ViewStub) findViewById(R.id.b3__res_0x7f0a11b0);
                if (viewStub2 != null) {
                    viewStub2.inflate();
                }
                AccountChooseLoginWayView accountChooseLoginWayView = (AccountChooseLoginWayView) findViewById(R.id.f1t);
                if (accountChooseLoginWayView != null) {
                    accountChooseLoginWayView.setTitle("添加已有账号");
                }
                AccountChooseLoginWayView accountChooseLoginWayView2 = (AccountChooseLoginWayView) findViewById(R.id.f1t);
                if (accountChooseLoginWayView2 != null) {
                    accountChooseLoginWayView2.setSubTitle("登录成功后可在切换列表快捷切换账号");
                }
                View viewFindViewById6 = findViewById(R.id.f1t);
                if (viewFindViewById6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById6, initAddAccountClickListener(dialogTypeLIZ));
                }
                AccountChooseLoginWayView accountChooseLoginWayView3 = (AccountChooseLoginWayView) findViewById(R.id.f3h);
                if (accountChooseLoginWayView3 != null) {
                    accountChooseLoginWayView3.setTitle("新手机号创建");
                }
                AccountChooseLoginWayView accountChooseLoginWayView4 = (AccountChooseLoginWayView) findViewById(R.id.f3h);
                if (accountChooseLoginWayView4 != null) {
                    accountChooseLoginWayView4.setSubTitle("使用其他手机号创建新账号");
                }
                View viewFindViewById7 = findViewById(R.id.f3h);
                if (viewFindViewById7 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById7, initCreateByMobileClickListener(dialogTypeLIZ));
                }
                AccountChooseLoginWayView accountChooseLoginWayView5 = (AccountChooseLoginWayView) findViewById(R.id.f3__res_0x7f0a2b72);
                if (accountChooseLoginWayView5 != null) {
                    accountChooseLoginWayView5.setTitle("当前账号辅助创建");
                }
                AccountChooseLoginWayView accountChooseLoginWayView6 = (AccountChooseLoginWayView) findViewById(R.id.f3__res_0x7f0a2b72);
                if (accountChooseLoginWayView6 != null) {
                    accountChooseLoginWayView6.setSubTitle("验证当前账号手机号即可创建新账号");
                }
                View viewFindViewById8 = findViewById(R.id.f3__res_0x7f0a2b72);
                if (viewFindViewById8 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById8, createSubAccountLogicHandler$initCreateBtnClickListener$1);
                return;
            }
            ViewStub viewStub3 = (ViewStub) findViewById(R.id.b3__res_0x7f0a11b0);
            if (viewStub3 != null) {
                viewStub3.setLayoutResource(R.layout.__res_0x7f0d036b);
            }
            ViewStub viewStub4 = (ViewStub) findViewById(R.id.b3__res_0x7f0a11b0);
            if (viewStub4 != null) {
                viewStub4.inflate();
            }
            View viewFindViewById9 = findViewById(R.id._3_n_res_0x7f0ac49b);
            if (viewFindViewById9 != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById9.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(UnitUtils.dp2px(16.0d), UnitUtils.dp2px(24.0d), UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById9, marginLayoutParams);
            }
            TextView textView3 = (TextView) findViewById(R.id.se);
            if (textView3 != null) {
                textView3.setText("创建新账号，结交新朋友");
            }
            TextView textView4 = (TextView) findViewById(R.id.sd);
            if (textView4 != null) {
                textView4.setText("设置头像和昵称，两步轻松创建账号");
            }
            View viewFindViewById10 = findViewById(R.id.ru);
            if (viewFindViewById10 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById10, initAddAccountClickListener(dialogTypeLIZ));
            }
            View viewFindViewById11 = findViewById(R.id.r0);
            if (viewFindViewById11 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById11, new ACListenerS32S0200000_19(this, dialogTypeLIZ, 8));
            return;
        }
        View viewFindViewById12 = findViewById(R.id.r3);
        if (viewFindViewById12 != null) {
            ViewExtensionsKt.LJIIIIZZ(viewFindViewById12);
        }
        if (C012F.LIZ == 2) {
            TextView textView5 = (TextView) findViewById(R.id.se);
            if (textView5 != null) {
                textView5.setText("快捷创建新账号");
            }
            TextView textView6 = (TextView) findViewById(R.id.sd);
            if (textView6 != null) {
                textView6.setText("无需新的手机号，两步轻松创建账号");
            }
        } else {
            TextView textView7 = (TextView) findViewById(R.id.se);
            if (textView7 != null) {
                textView7.setText("创建新账号，结交新朋友");
            }
            TextView textView8 = (TextView) findViewById(R.id.sd);
            if (textView8 != null) {
                textView8.setText("设置头像和昵称，两步轻松创建账号");
            }
        }
        View viewFindViewById13 = findViewById(R.id.r3);
        if (viewFindViewById13 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById13, createSubAccountLogicHandler$initCreateBtnClickListener$1);
    }

    public final void setDialogType(Integer num) {
        this.dialogType = num;
    }

    public final void setMCallback(Function2<? super SubAccountCallbackType, ? super Map<String, ? extends Object>, Unit> function2) {
        this.mCallback = function2;
    }

    private final View.OnClickListener initAddAccountClickListener(DialogType dialogType) {
        return new ACListenerS32S0200000_19(this, dialogType, 5);
    }

    private final View.OnClickListener initCreateByMobileClickListener(DialogType dialogType) {
        return new ACListenerS32S0200000_19(this, dialogType, 6);
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    public final void setParams(C0VKD c0vkd) {
        Intrinsics.checkNotNullParameter(c0vkd, "<set-?>");
        this.params = c0vkd;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0369);
        this.dialogLogicHandler = new CreateSubAccountLogicHandler(this.activity, this.enterFrom, this.dialogType, this.mErrorCode, this.mErrorMsg, this, this.mCallback);
        initView();
        View viewFindViewById = findViewById(R.id.kz__res_0x7f0a4a89);
        if (viewFindViewById == null) {
            return;
        }
        C1273304ro.LIZ(this, viewFindViewById);
        mobDialogNotify();
    }

    public CreateSubAccountDialog(Activity activity, Function2<? super SubAccountCallbackType, ? super Map<String, ? extends Object>, Unit> function2, C0VKD c0vkd) {
        super(activity, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120ccc, true));
        this.activity = activity;
        this.mCallback = function2;
        this.params = c0vkd;
        String str = c0vkd.LIZJ;
        this.enterFrom = str == null ? "" : str;
        this.dialogType = c0vkd.LIZLLL;
        this.mErrorCode = c0vkd.LIZ;
        this.mErrorMsg = c0vkd.LIZIZ;
    }
}
