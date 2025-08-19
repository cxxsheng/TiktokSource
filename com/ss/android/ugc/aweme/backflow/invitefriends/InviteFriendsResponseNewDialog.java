package com.ss.android.ugc.aweme.backflow.invitefriends;

import X.C1350610l8q;
import X.C1350800l99;
import X.InterfaceC1992507kW;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Button;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class InviteFriendsResponseNewDialog extends BaseInviteFriendsResponseDialog {
    public static final C1350800l99 Companion = new Object() { // from class: X.0l99
    };
    public int confirmAction;
    public final Context mContext;
    public boolean mHadClicked;
    public boolean mHadSetCloseFriend;
    public final C1350610l8q mParams;

    @Override // com.ss.android.ugc.aweme.backflow.invitefriends.BaseInviteFriendsResponseDialog
    public boolean enableEnterProfilePageByAvatar() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.backflow.invitefriends.BaseInviteFriendsResponseDialog
    public int getResId() {
        return R.layout.__res_0x7f0d336f;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    @Override // com.ss.android.ugc.aweme.backflow.invitefriends.BaseInviteFriendsResponseDialog
    public void initData() {
        super.initData();
        setMEnterFrom("token_find_popup");
    }

    private final boolean isCloseFriend() {
        SchemaDetail schemeDetail;
        Schema schema = this.mParams.LIZ;
        if (schema != null && (schemeDetail = schema.getSchemeDetail()) != null && schemeDetail.getCloseFriendStatus() == 1) {
            return true;
        }
        if (this.mHadSetCloseFriend && !this.mHadClicked) {
            return true;
        }
        return false;
    }

    private final boolean isFamiliar() {
        SchemaDetail schemeDetail;
        Schema schema = this.mParams.LIZ;
        if (schema == null || (schemeDetail = schema.getSchemeDetail()) == null || !schemeDetail.isFriend()) {
            return false;
        }
        return true;
    }

    private final boolean isPrivacy() {
        SchemaDetail schemeDetail;
        Schema schema = this.mParams.LIZ;
        if (schema == null || (schemeDetail = schema.getSchemeDetail()) == null || schemeDetail.getSecret() != 1) {
            return false;
        }
        return true;
    }

    private final User getUserByParams() {
        String shareUserId;
        int followStatus;
        SchemaDetail schemeDetail;
        SchemaDetail schemeDetail2;
        User user = new User();
        Schema schema = this.mParams.LIZ;
        String authorUserName = null;
        if (schema != null) {
            shareUserId = schema.getShareUserId();
        } else {
            shareUserId = null;
        }
        user.setUid(shareUserId);
        user.setAvatarThumb(this.mParams.LJ);
        Schema schema2 = this.mParams.LIZ;
        if (schema2 != null && (schemeDetail2 = schema2.getSchemeDetail()) != null) {
            authorUserName = schemeDetail2.getAuthorUserName();
        }
        user.setNickname(authorUserName);
        Schema schema3 = this.mParams.LIZ;
        if (schema3 != null && (schemeDetail = schema3.getSchemeDetail()) != null) {
            followStatus = schemeDetail.getFollowStatus();
        } else {
            followStatus = 0;
        }
        user.setFollowStatus(followStatus);
        return user;
    }

    private final void mobFollow() {
        String rid;
        Object logPbBean;
        FollowUserEvent followUserEvent = new FollowUserEvent("follow");
        followUserEvent.LIZJ = "close_friends_token_find_popup";
        followUserEvent.LJJLI = "follow_button";
        followUserEvent.LJJJJZI = "qr_code";
        followUserEvent.LJJJLIIL = "other_places";
        Schema schema = this.mParams.LIZ;
        String shareUserId = null;
        if (schema != null) {
            rid = schema.getRid();
        } else {
            rid = null;
        }
        followUserEvent.LJJJLZIJ = rid;
        Schema schema2 = this.mParams.LIZ;
        if (schema2 != null) {
            shareUserId = schema2.getShareUserId();
        }
        followUserEvent.LJJJLL = shareUserId;
        followUserEvent.LLFII = shareUserId;
        Gson gson = new Gson();
        Schema schema3 = this.mParams.LIZ;
        if (schema3 == null || (logPbBean = schema3.getLogPbBean()) == null) {
            logPbBean = "";
        }
        followUserEvent.LJ("log_pb", GsonProtectorUtils.toJson(gson, logPbBean), InterfaceC1992507kW.LIZ);
        followUserEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.backflow.invitefriends.BaseInviteFriendsResponseDialog
    public void onConfirmButtonClick() {
        String str = "";
        if (!AccountProxyService.userService().isLogin()) {
            Context context = this.mContext;
            String mEnterFrom = getMEnterFrom();
            if (mEnterFrom != null) {
                str = mEnterFrom;
            }
            AccountProxyService.showLogin(context, str, "story_reflow");
            return;
        }
        this.mHadClicked = true;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.__res_0x7f11806e).show();
            return;
        }
        int i = this.confirmAction;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        goToPersonPage();
                        dismiss();
                        return;
                    }
                    return;
                }
                mobFollow();
            }
            Button mConfirmButton = getMConfirmButton();
            if (mConfirmButton != null) {
                mConfirmButton.setEnabled(false);
            }
            User userByParams = getUserByParams();
            CloseFriendsRelationService closeFriendsRelationService = CloseFriendsRelationService.LIZIZ;
            String uid = userByParams.getUid();
            if (uid != null) {
                str = uid;
            }
            closeFriendsRelationService.s8(str, 1, 2, "close_friends_token_find_popup", "", new ALambdaS912S0100000_28(this, 11), new ALambdaS912S0100000_28(this, 12), MapsKt__MapsKt.emptyMap());
            return;
        }
        enterCloseFriendMoment(0L);
        dismiss();
    }

    @Override // com.ss.android.ugc.aweme.backflow.invitefriends.BaseInviteFriendsResponseDialog
    public void setDescText() {
        Schema schema;
        SchemaDetail schemeDetail;
        DmtTextView mDescTv = getMDescTv();
        if (mDescTv != null) {
            mDescTv.setText(this.mContext.getString(R.string.__res_0x7f118166));
        }
        updateViewStyleByState(false);
        Button mConfirmButton = getMConfirmButton();
        if (mConfirmButton != null) {
            mConfirmButton.setEnabled(true);
        }
        if (isCloseFriend()) {
            updateViewStyleByState(true);
            if (TextUtils.equals(this.mParams.LIZIZ, "token") || ((schema = this.mParams.LIZ) != null && (schemeDetail = schema.getSchemeDetail()) != null && schemeDetail.isItemVisible())) {
                this.confirmAction = 1;
                Button mConfirmButton2 = getMConfirmButton();
                if (mConfirmButton2 != null) {
                    mConfirmButton2.setText(this.mContext.getString(R.string.__res_0x7f118163));
                    return;
                }
                return;
            }
            this.confirmAction = 4;
            Button mConfirmButton3 = getMConfirmButton();
            if (mConfirmButton3 == null) {
                return;
            }
            mConfirmButton3.setText(this.mContext.getString(R.string.__res_0x7f118165));
            return;
        }
        if (isPrivacy() && !isFollowed()) {
            this.confirmAction = 4;
            updateViewStyleByState(true);
            Button mConfirmButton4 = getMConfirmButton();
            if (mConfirmButton4 == null) {
                return;
            }
            mConfirmButton4.setText(this.mContext.getString(R.string.__res_0x7f118165));
            return;
        }
        if (isFamiliar() && !this.mHadSetCloseFriend) {
            if (isFollowed()) {
                this.confirmAction = 2;
                Button mConfirmButton5 = getMConfirmButton();
                if (mConfirmButton5 == null) {
                    return;
                }
                mConfirmButton5.setText(this.mContext.getString(R.string.__res_0x7f118162));
                return;
            }
            this.confirmAction = 3;
            Button mConfirmButton6 = getMConfirmButton();
            if (mConfirmButton6 != null) {
                mConfirmButton6.setText(this.mContext.getString(R.string.__res_0x7f118164));
            }
            DmtTextView mDescTv2 = getMDescTv();
            if (mDescTv2 == null) {
                return;
            }
            mDescTv2.setText(this.mContext.getString(R.string.__res_0x7f118167));
            return;
        }
        this.confirmAction = 4;
        updateViewStyleByState(true);
        Button mConfirmButton7 = getMConfirmButton();
        if (mConfirmButton7 == null) {
            return;
        }
        mConfirmButton7.setText(this.mContext.getString(R.string.__res_0x7f118165));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void enterCloseFriendMoment(long r6) {
        /*
            r5 = this;
            X.0l8q r0 = r5.mParams
            java.lang.String r0 = r0.LJFF
            if (r0 != 0) goto L8
            java.lang.String r0 = ""
        L8:
            java.util.Map r1 = X.C022I.LIZ(r0)
            r4 = 0
            if (r1 == 0) goto L5f
            java.lang.String r0 = "cf_aweme_id"
            java.lang.Object r3 = r1.get(r0)
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto L5f
            java.lang.String r3 = (java.lang.String) r3
        L1b:
            X.0l8q r0 = r5.mParams
            com.ss.android.ugc.aweme.share.command.Schema r0 = r0.LIZ
            if (r0 == 0) goto L25
            java.lang.String r4 = r0.getShareUserId()
        L25:
            android.content.Context r1 = r5.mContext
            java.lang.String r0 = "//aweme/closefriends/moments"
            com.bytedance.router.SmartRoute r2 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r5.getMEnterFrom()
            r2.withParam(r1, r0)
            if (r3 == 0) goto L52
            java.lang.String r0 = "aweme_id"
            r2.withParam(r0, r3)
        L3d:
            java.lang.String r1 = "enter_type"
            if (r3 != 0) goto L4c
            if (r4 != 0) goto L4c
            java.lang.String r0 = "camera"
            r2.withParam(r1, r0)
        L48:
            r2.open()
            return
        L4c:
            java.lang.String r0 = "feed"
            r2.withParam(r1, r0)
            goto L48
        L52:
            if (r4 == 0) goto L3d
            java.lang.String r0 = "time_stamp"
            r2.withParam(r0, r6)
            java.lang.String r0 = "user_id"
            r2.withParam(r0, r4)
            goto L3d
        L5f:
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.invitefriends.InviteFriendsResponseNewDialog.enterCloseFriendMoment(long):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InviteFriendsResponseNewDialog(Context mContext, C1350610l8q mParams, boolean z) {
        super(mContext, mParams, z, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mParams, "mParams");
        this.mContext = mContext;
        this.mParams = mParams;
        this.confirmAction = 2;
    }
}
