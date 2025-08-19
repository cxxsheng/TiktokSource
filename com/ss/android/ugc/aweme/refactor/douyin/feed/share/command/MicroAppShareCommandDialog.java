package com.ss.android.ugc.aweme.refactor.douyin.feed.share.command;

import X.C08CP;
import X.C08CQ;
import X.C0J22;
import X.C10W6;
import X.C1261570ipE;
import X.C1350530l8i;
import X.C1351120l9f;
import X.C556160Lkp;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.ACListenerS65S0100000_28;
import Y.AConsumerS115S0100000_28;
import Y.AObjectS165S0100000_28;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.SmartRoundImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.CrossPlatformLegacyServiceImpl;
import com.ss.android.ugc.aweme.share.command.CommandTransMicroAppShareInfo;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MicroAppShareCommandDialog extends Dialog implements Observer<FollowStatus> {
    public static final C1351120l9f Companion = new Object() { // from class: X.0l9f
    };
    public final Function0<Unit> btnClickListener;
    public Disposable disposable;
    public boolean isDismissByClickBtn;
    public boolean isMobed;
    public DmtTextView mButton;
    public ImageView mCheckBox;
    public ImageView mClose;
    public final Context mContext;
    public DmtTextView mInviteText;
    public SmartRoundImageView mMicroAppImage;
    public DmtTextView mMicroAppName;
    public final Schema mSchema;
    public User mShareUser;
    public DmtTextView mShareUserNameView;
    public DmtTextView mTitle;
    public final String tag;
    public final String type;

    public void com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Context getMContext() {
        return this.mContext;
    }

    private final boolean isMicroApp() {
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(this.mSchema.getSchema());
        if (schemaInfo == null || schemaInfo.getHost() != SchemaInfo.Host.MICROAPP) {
            return false;
        }
        return true;
    }

    private final boolean needFetchShareUserInfo() {
        if (!TextUtils.isEmpty(this.mSchema.getSecUid()) && !TextUtils.isEmpty(this.mSchema.getShareUserId())) {
            return true;
        }
        return false;
    }

    public final boolean isToFollowPrivacyAccount() {
        if (AccountProxyService.userService().isLogin() && C10W6.LJIJJ(this.mShareUser)) {
            return true;
        }
        return false;
    }

    private final void initObserver() {
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS897S0100000_13(this, 634));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(c08cqLIZ, this);
        iUserService.LJIIZILJ(c08cqLIZ, new AObjectS165S0100000_28(this, 98));
        iUserService.LJJIIJ(c08cqLIZ, new AObjectS165S0100000_28(this, 99));
    }

    public final int dialogFollowTipStyle() {
        User user;
        User user2;
        if (!needFetchShareUserInfo()) {
            return 3;
        }
        if (AccountProxyService.userService().isLogin() && !AccountProxyService.userService().isMe(this.mSchema.getShareUserId()) && (user = this.mShareUser) != null && !user.isBlocked() && (user2 = this.mShareUser) != null && !user2.isBlock && user2.getFollowStatus() == 0) {
            return 1;
        }
        return 2;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        C556160Lkp.LIZ.LIZIZ(this);
        if (!this.isDismissByClickBtn && !this.isMobed) {
            C1350530l8i.LIZJ(this.mSchema, this.tag, this.type, "close");
            this.isMobed = true;
        }
    }

    public final String getEnterFrom() {
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(this.mSchema.getSchema());
        if (schemaInfo == null) {
            return "";
        }
        int i = C0J22.LIZ[schemaInfo.getHost().ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return "token_find_micro_game";
        }
        return "token_find_micro_app";
    }

    public final void initEvent() {
        ImageView imageView = this.mClose;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3628));
        }
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        this.isDismissByClickBtn = false;
        ImageView imageView2 = this.mCheckBox;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS50S0100000_13(this, 234));
        }
        DmtTextView dmtTextView = this.mButton;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS65S0100000_28(this, 72));
        }
    }

    public final String relationTag() {
        Integer numValueOf;
        if (!TextUtils.isEmpty(this.mSchema.getShareUserId()) && AccountProxyService.userService().isLogin() && this.mShareUser != null) {
            if (AccountProxyService.userService().isMe(this.mSchema.getShareUserId())) {
                return "5";
            }
            User user = this.mShareUser;
            if (user != null) {
                numValueOf = Integer.valueOf(user.getFollowStatus());
            } else {
                numValueOf = null;
            }
            return String.valueOf(numValueOf);
        }
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    public final void showDialog() {
        if (!needFetchShareUserInfo()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        } else {
            this.disposable = Observable.just(CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).queryUser(this.mSchema.getSecUid(), this.mSchema.getShareUserId())).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 350), 91), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 351), 91));
        }
    }

    public final void initView() {
        String imageUrl;
        int i;
        DmtTextView dmtTextView;
        int i2;
        CommandTransMicroAppShareInfo microAppShareInfo;
        CommandTransMicroAppShareInfo microAppShareInfo2;
        this.mClose = (ImageView) findViewById(R.id.close);
        this.mCheckBox = (ImageView) findViewById(R.id.jbv);
        this.mShareUserNameView = (DmtTextView) findViewById(R.id.x6w);
        this.mButton = (DmtTextView) findViewById(R.id.e6r);
        this.mInviteText = (DmtTextView) findViewById(R.id.l76);
        this.mMicroAppImage = (SmartRoundImageView) findViewById(R.id.qy1);
        this.mMicroAppName = (DmtTextView) findViewById(R.id.qy3);
        this.mTitle = (DmtTextView) findViewById(R.id.title);
        SchemaDetail schemeDetail = this.mSchema.getSchemeDetail();
        String name = null;
        if (schemeDetail != null && (microAppShareInfo2 = schemeDetail.getMicroAppShareInfo()) != null) {
            imageUrl = microAppShareInfo2.getImageUrl();
        } else {
            imageUrl = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) imageUrl);
        lightenImageRequestBuilderLoad.into(this.mMicroAppImage);
        lightenImageRequestBuilderLoad.display();
        DmtTextView dmtTextView2 = this.mMicroAppName;
        if (dmtTextView2 != null) {
            SchemaDetail schemeDetail2 = this.mSchema.getSchemeDetail();
            if (schemeDetail2 != null && (microAppShareInfo = schemeDetail2.getMicroAppShareInfo()) != null) {
                name = microAppShareInfo.getName();
            }
            dmtTextView2.setText(name);
        }
        DmtTextView dmtTextView3 = this.mTitle;
        if (dmtTextView3 != null) {
            Context context = this.mContext;
            if (isMicroApp()) {
                i2 = R.string.__res_0x7f11808c;
            } else {
                i2 = R.string.__res_0x7f11808d;
            }
            dmtTextView3.setText(context.getString(i2));
        }
        if (this.mShareUser != null && (dmtTextView = this.mShareUserNameView) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS50S0100000_13(this, 235));
        }
        int iDialogFollowTipStyle = dialogFollowTipStyle();
        if (iDialogFollowTipStyle != 1) {
            if (iDialogFollowTipStyle != 2) {
                if (iDialogFollowTipStyle == 3) {
                    ImageView imageView = this.mCheckBox;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    DmtTextView dmtTextView4 = this.mShareUserNameView;
                    if (dmtTextView4 != null) {
                        dmtTextView4.setVisibility(8);
                    }
                    DmtTextView dmtTextView5 = this.mInviteText;
                    if (dmtTextView5 != null) {
                        Context context2 = this.mContext;
                        if (isMicroApp()) {
                            i = R.string.__res_0x7f11808e;
                        } else {
                            i = R.string.__res_0x7f11808f;
                        }
                        dmtTextView5.setText(context2.getString(i));
                    }
                    DmtTextView dmtTextView6 = this.mButton;
                    if (dmtTextView6 != null) {
                        dmtTextView6.setText(this.mContext.getString(R.string.__res_0x7f1180db));
                        return;
                    }
                    return;
                }
                return;
            }
            ImageView imageView2 = this.mCheckBox;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            DmtTextView dmtTextView7 = this.mInviteText;
            if (dmtTextView7 != null) {
                dmtTextView7.setText(this.mContext.getString(R.string.__res_0x7f1180fc));
            }
            DmtTextView dmtTextView8 = this.mShareUserNameView;
            if (dmtTextView8 != null) {
                dmtTextView8.setText(this.mSchema.getShareUserName());
            }
            DmtTextView dmtTextView9 = this.mButton;
            if (dmtTextView9 == null) {
                return;
            }
            dmtTextView9.setText(this.mContext.getString(R.string.__res_0x7f1180db));
            return;
        }
        ImageView imageView3 = this.mCheckBox;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        ImageView imageView4 = this.mCheckBox;
        if (imageView4 != null) {
            imageView4.setSelected(true);
        }
        DmtTextView dmtTextView10 = this.mButton;
        if (dmtTextView10 != null) {
            dmtTextView10.setText(this.mContext.getString(R.string.__res_0x7f1180d2));
        }
        DmtTextView dmtTextView11 = this.mShareUserNameView;
        if (dmtTextView11 == null) {
            return;
        }
        dmtTextView11.setText(this.mSchema.getShareUserName());
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(MicroAppShareCommandDialog microAppShareCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microAppShareCommandDialog, false);
        }
        microAppShareCommandDialog.com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(MicroAppShareCommandDialog microAppShareCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microAppShareCommandDialog, true);
        }
        microAppShareCommandDialog.com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(MicroAppShareCommandDialog microAppShareCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microAppShareCommandDialog, false);
        }
        microAppShareCommandDialog.com_ss_android_ugc_aweme_refactor_douyin_feed_share_command_MicroAppShareCommandDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d33bb);
        initView();
        initEvent();
        initObserver();
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(FollowStatus status) {
        String uid;
        User user;
        User user2;
        Intrinsics.checkNotNullParameter(status, "status");
        String userId = status.getUserId();
        User user3 = this.mShareUser;
        if (user3 != null) {
            uid = user3.getUid();
        } else {
            uid = null;
        }
        if (!Intrinsics.areEqual(userId, uid)) {
            return;
        }
        User user4 = this.mShareUser;
        if (user4 != null) {
            user4.setFollowStatus(status.getFollowStatus());
        }
        User user5 = this.mShareUser;
        if (user5 != null && user5.isBlock && status.getFollowStatus() != 0 && (user2 = this.mShareUser) != null) {
            user2.isBlock = false;
        }
        if (status.getFollowerStatus() != -1 && (user = this.mShareUser) != null) {
            user.setFollowerStatus(status.getFollowerStatus());
        }
        initView();
        initEvent();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MicroAppShareCommandDialog(Context mContext, Schema mSchema, String tag, String str, Function0<Unit> function0) {
        super(mContext, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mSchema, "mSchema");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.mContext = mContext;
        this.mSchema = mSchema;
        this.tag = tag;
        this.type = str;
        this.btnClickListener = function0;
    }
}
