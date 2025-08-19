package com.ss.android.ugc.aweme.backflow.command;

import X.C1350760l95;
import X.C14BS;
import X.C1776390wDa;
import X.C19273510Lq;
import X.C19358710hi;
import X.C19358810hj;
import X.InterfaceC19319110bK;
import X.InterfaceC19359610hr;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RoomBean;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarListView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feedliveshare.api.service.ICommonUserService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.share.command.FeedLiveShareCommandStruct;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FeedLiveShareCommandDialog extends AppCompatDialog implements InterfaceC19359610hr {
    public static final C1350760l95 Companion = new Object() { // from class: X.0l95
    };
    public final String command;
    public CircleImageView mAvatarIv;
    public View mAvatarListContainer;
    public AvatarListView mAvatarListView;
    public ImageView mCloseIv;
    public final Context mContext;
    public DmtTextView mDescriptionTv;
    public FeedLiveShareCommandStruct mFeedLiveShareRoomInfo;
    public DmtTextView mFollowAndEnterTv;
    public final Lazy mFollowPresenter$delegate;
    public DmtTextView mInviteCountTv;
    public DmtTextView mNameTv;
    public ReportTextView mReportTv;
    public RemoteImageView mRoomCoverIv;
    public RoomBean mRoomInfo;
    public final View mRootView;
    public final Lazy onLoginCallback$delegate;
    public final Schema schema;
    public final String tag;
    public final String type;

    public final Schema getSchema() {
        return this.schema;
    }

    private final InterfaceC19319110bK getMFollowPresenter() {
        return (InterfaceC19319110bK) this.mFollowPresenter$delegate.getValue();
    }

    public final AccountProxyService.OnLoginCallback getOnLoginCallback() {
        return (AccountProxyService.OnLoginCallback) this.onLoginCallback$delegate.getValue();
    }

    private final String getRoomStatus() {
        RoomBean roomBean = this.mRoomInfo;
        if (roomBean != null && roomBean.isLiving()) {
            return "on";
        }
        return "off";
    }

    private final void initView() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCloseIv, new ACListenerS50S0100000_13(this, 19));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mFollowAndEnterTv, new ACListenerS50S0100000_13(this, 20));
        reportOnShow();
    }

    public final void followAndEnterRoom() {
        FeedLiveShareCommandStruct feedLiveShareCommandStruct = this.mFeedLiveShareRoomInfo;
        if (feedLiveShareCommandStruct != null && feedLiveShareCommandStruct.getFollowStatus() == 0) {
            follow();
        } else {
            enterFeedLiveShareRoom();
        }
    }

    private final void enterFeedLiveShareRoom() {
        Long lValueOf;
        if (this.mRoomInfo != null) {
            ICommonUserService iCommonUserServiceLJFF = C14BS.LIZIZ.LJFF();
            Context context = this.mContext;
            new C19273510Lq();
            RoomBean roomBean = this.mRoomInfo;
            if (roomBean != null) {
                lValueOf = Long.valueOf(roomBean.ownerUserId);
            } else {
                lValueOf = null;
            }
            String.valueOf(lValueOf);
            getRoomStatus();
            iCommonUserServiceLJFF.LIZIZ(context);
        }
        dismiss();
    }

    private final void follow() {
        int i;
        String userId;
        SchemaDetail schemeDetail;
        FeedLiveShareCommandStruct feedLiveShareCommandStruct;
        SchemaDetail schemeDetail2;
        FeedLiveShareCommandStruct feedLiveShareCommandStruct2;
        SchemaDetail schemeDetail3;
        FeedLiveShareCommandStruct feedLiveShareCommandStruct3;
        Schema schema = this.schema;
        if (schema != null && (schemeDetail3 = schema.getSchemeDetail()) != null && (feedLiveShareCommandStruct3 = schemeDetail3.getFeedLiveShareCommandStruct()) != null && feedLiveShareCommandStruct3.getFollowStatus() == 0) {
            i = 1;
        } else {
            i = 0;
        }
        InterfaceC19319110bK mFollowPresenter = getMFollowPresenter();
        C19358810hj c19358810hj = new C19358810hj();
        Schema schema2 = this.schema;
        String secUid = null;
        if (schema2 != null && (schemeDetail2 = schema2.getSchemeDetail()) != null && (feedLiveShareCommandStruct2 = schemeDetail2.getFeedLiveShareCommandStruct()) != null) {
            userId = feedLiveShareCommandStruct2.getUserId();
        } else {
            userId = null;
        }
        c19358810hj.LIZJ(userId);
        Schema schema3 = this.schema;
        if (schema3 != null && (schemeDetail = schema3.getSchemeDetail()) != null && (feedLiveShareCommandStruct = schemeDetail.getFeedLiveShareCommandStruct()) != null) {
            secUid = feedLiveShareCommandStruct.getSecUid();
        }
        c19358810hj.LIZIZ(secUid);
        C19358710hi c19358710hi = c19358810hj.LIZ;
        c19358710hi.LIZJ = i;
        c19358710hi.LIZLLL = 0;
        mFollowPresenter.LJIIZILJ(c19358810hj.LIZ());
    }

    private final void reportOnShow() {
        Long lValueOf;
        IMobService mobService = C14BS.LIZIZ.getMobService();
        RoomBean roomBean = this.mRoomInfo;
        Long lValueOf2 = null;
        if (roomBean != null) {
            lValueOf = Long.valueOf(roomBean.ownerUserId);
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        RoomBean roomBean2 = this.mRoomInfo;
        if (roomBean2 != null) {
            lValueOf2 = Long.valueOf(roomBean2.id);
        }
        mobService.LIZIZ("share_alert", strValueOf, "", String.valueOf(lValueOf2), "", "", "share_alert", "click", getRoomStatus(), 0, 0L);
    }

    private final void bind() {
        String shareUserName;
        String subheadTemplate;
        SchemaDetail schemeDetail;
        FeedLiveShareCommandStruct feedLiveShareCommandStruct;
        DmtTextView dmtTextView = this.mNameTv;
        Resources resources = getContext().getResources();
        Object[] objArr = new Object[1];
        Schema schema = this.schema;
        String subheadTemplate2 = null;
        if (schema != null) {
            shareUserName = schema.getShareUserName();
        } else {
            shareUserName = null;
        }
        objArr[0] = shareUserName;
        dmtTextView.setText(resources.getString(R.string.__res_0x7f1180bd, objArr));
        Schema schema2 = this.schema;
        if (schema2 != null) {
            subheadTemplate = schema2.getSubheadTemplate();
        } else {
            subheadTemplate = null;
        }
        if (!TextUtils.isEmpty(subheadTemplate)) {
            DmtTextView dmtTextView2 = this.mDescriptionTv;
            Schema schema3 = this.schema;
            if (schema3 != null) {
                subheadTemplate2 = schema3.getSubheadTemplate();
            }
            dmtTextView2.setText(subheadTemplate2);
        }
        Schema schema4 = this.schema;
        if (schema4 != null && (schemeDetail = schema4.getSchemeDetail()) != null && (feedLiveShareCommandStruct = schemeDetail.getFeedLiveShareCommandStruct()) != null) {
            FrescoHelper.LIZLLL(this.mRoomCoverIv, feedLiveShareCommandStruct.getRoomOwnerAvatar(), -1, -1, new C1776390wDa((int) UIUtils.dip2Px(this.mContext, 2.0f)));
            FrescoHelper.LJIIJJI(feedLiveShareCommandStruct.getRoomOwnerAvatar(), this.mAvatarIv);
            if (feedLiveShareCommandStruct.isBlocked()) {
                this.mFollowAndEnterTv.setBackground(this.mContext.getResources().getDrawable(R.drawable.__res_0x7f08595b));
                this.mFollowAndEnterTv.setEnabled(false);
                this.mFollowAndEnterTv.setText(this.mContext.getResources().getString(R.string.__res_0x7f1180bf));
            } else if (feedLiveShareCommandStruct.getFollowStatus() == 0) {
                this.mFollowAndEnterTv.setBackground(this.mContext.getResources().getDrawable(R.drawable.__res_0x7f08595c));
                this.mFollowAndEnterTv.setEnabled(true);
                if (feedLiveShareCommandStruct.isPrivate()) {
                    this.mFollowAndEnterTv.setText(this.mContext.getResources().getString(R.string.__res_0x7f1180c1));
                } else {
                    this.mFollowAndEnterTv.setText(this.mContext.getResources().getString(R.string.__res_0x7f1180be));
                }
            } else {
                this.mFollowAndEnterTv.setBackground(this.mContext.getResources().getDrawable(R.drawable.__res_0x7f08595c));
                this.mFollowAndEnterTv.setEnabled(true);
                this.mFollowAndEnterTv.setText(this.mContext.getResources().getString(R.string.__res_0x7f1180c0));
            }
            if (feedLiveShareCommandStruct.getTotalUserCount() > 0) {
                this.mAvatarListContainer.setVisibility(0);
                this.mInviteCountTv.setVisibility(0);
                this.mAvatarListView.setMaxAvatarNumber(5);
                AvatarListView avatarListView = this.mAvatarListView;
                List<UrlModel> avatarList = feedLiveShareCommandStruct.getAvatarList();
                avatarListView.getClass();
                if (avatarList != null && !avatarList.isEmpty()) {
                    avatarListView.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(avatarListView);
                    int i = 0;
                    for (Object obj : avatarList) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        UrlModel urlModel = (UrlModel) obj;
                        if (i < avatarListView.a) {
                            Context context = avatarListView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            CircleImageView circleImageView = new CircleImageView(context);
                            FrescoHelper.LJIIJJI(urlModel, circleImageView);
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UIUtils.dip2Px(context, 24.0f), (int) UIUtils.dip2Px(context, 24.0f));
                            layoutParams.setMarginEnd((int) UIUtils.dip2Px(context, 4.0f));
                            layoutParams.rightMargin = (int) UIUtils.dip2Px(context, 4.0f);
                            avatarListView.addView(circleImageView, layoutParams);
                        }
                        i = i2;
                    }
                } else {
                    avatarListView.setVisibility(8);
                }
                this.mInviteCountTv.setText(this.mContext.getResources().getString(R.string.__res_0x7f1180c4, Integer.valueOf(feedLiveShareCommandStruct.getTotalUserCount())));
            } else {
                this.mAvatarListContainer.setVisibility(8);
            }
        }
        this.mReportTv.LJJ(this, this.type, this.tag, this.command, null, null);
    }

    private final void displayToast(String str) {
        DmtToast.makeNeutralToast(this.mContext, str).show();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.mRootView);
        initView();
        bind();
    }

    @Override // X.InterfaceC19359610hr
    public void onFollowFail(Exception exc) {
        displayToast(this.mContext.getString(R.string.__res_0x7f11316d));
        dismiss();
    }

    @Override // X.InterfaceC19359610hr
    public void onFollowSuccess(FollowStatus followStatus) {
        FeedLiveShareCommandStruct feedLiveShareCommandStruct = this.mFeedLiveShareRoomInfo;
        if (feedLiveShareCommandStruct != null && feedLiveShareCommandStruct.isPrivate()) {
            displayToast(this.mContext.getString(R.string.__res_0x7f1180c2));
            dismiss();
        } else {
            enterFeedLiveShareRoom();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedLiveShareCommandDialog(Context context, Schema schema, String type, String command, String tag) {
        FeedLiveShareCommandStruct feedLiveShareCommandStruct;
        SchemaDetail schemeDetail;
        SchemaDetail schemeDetail2;
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.schema = schema;
        this.type = type;
        this.command = command;
        this.tag = tag;
        this.mContext = context;
        String liveRoomData = null;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d336c, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootView = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wfu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mRoomCoverIv = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mAvatarIv = (CircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mCloseIv = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mNameTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.mDescriptionTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.be__res_0x7f0a0db0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.mAvatarListContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.mAvatarListView = (AvatarListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bdk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.mInviteCountTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jbn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.mFollowAndEnterTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v3a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.mReportTv = (ReportTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        if (schema != null && (schemeDetail2 = schema.getSchemeDetail()) != null) {
            feedLiveShareCommandStruct = schemeDetail2.getFeedLiveShareCommandStruct();
        } else {
            feedLiveShareCommandStruct = null;
        }
        this.mFeedLiveShareRoomInfo = feedLiveShareCommandStruct;
        this.mFollowPresenter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 33));
        this.onLoginCallback$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 74));
        try {
            Type type2 = new TypeToken<RoomBean>() { // from class: X.0l8n
            }.getType();
            Gson gson = GsonProvider.CC.get().getGson();
            if (schema != null && (schemeDetail = schema.getSchemeDetail()) != null) {
                liveRoomData = schemeDetail.getLiveRoomData();
            }
            this.mRoomInfo = (RoomBean) gson.fromJson(liveRoomData, type2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.fee245", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
