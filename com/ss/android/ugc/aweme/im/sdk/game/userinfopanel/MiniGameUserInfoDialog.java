package com.ss.android.ugc.aweme.im.sdk.game.userinfopanel;

import X.C1273604rr;
import X.C1432405cN;
import X.C559630LqQ;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class MiniGameUserInfoDialog extends BottomSheetDialog {
    public static final C1432405cN Companion = new Object() { // from class: X.05cN
    };
    public String launchFrom;
    public DmtTextView mAge;
    public View mAgeAndGender;
    public DmtTextView mArea;
    public AppCompatImageView mBtnClose;
    public AppCompatButton mConcern;
    public ImageView mGender;
    public AppCompatButton mGoToMainPageButton;
    public boolean mHasBindUser;
    public AvatarImageView mIvAvatar;
    public DmtTextView mNickName;
    public DmtTextView mRelationship;
    public View mRelationshipView;
    public View mRootView;
    public DmtTextView mSchool;
    public DmtTextView mSignature;
    public final User user;

    public final String getLaunchFrom() {
        return this.launchFrom;
    }

    public final User getUser() {
        return this.user;
    }

    public final void setLaunchFrom(String str) {
        this.launchFrom = str;
    }

    public final void switchToSendMessage(IMUser iMUser) throws Resources.NotFoundException {
        Drawable drawable;
        AppCompatButton appCompatButton = this.mConcern;
        if (appCompatButton != null) {
            appCompatButton.setTextColor(-1);
        }
        AppCompatButton appCompatButton2 = this.mConcern;
        String string = null;
        if (appCompatButton2 != null) {
            Resources resources = getContext().getResources();
            if (resources != null) {
                drawable = resources.getDrawable(R.drawable.im_sgame_chatroom_concern);
            } else {
                drawable = null;
            }
            appCompatButton2.setBackgroundDrawable(drawable);
        }
        AppCompatButton appCompatButton3 = this.mConcern;
        if (appCompatButton3 != null) {
            Resources resources2 = getContext().getResources();
            if (resources2 != null) {
                string = resources2.getString(R.string.__res_0x7f1149c5);
            }
            appCompatButton3.setText(string);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logEnterDetail(java.lang.Integer r12) {
        /*
            r11 = this;
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r4 = "1"
            if (r12 == 0) goto L1c
            int r1 = r12.intValue()     // Catch: org.json.JSONException -> L2b
            r0 = 1
            if (r1 != r0) goto L12
            r2 = r4
            goto L1e
        L12:
            int r1 = r12.intValue()     // Catch: org.json.JSONException -> L2b
            r0 = 2
            if (r1 != r0) goto L1c
            java.lang.String r2 = "2"
            goto L1e
        L1c:
            java.lang.String r2 = "0"
        L1e:
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "game_room"
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L2b
            java.lang.String r0 = "relation_tag"
            r5.put(r0, r2)     // Catch: org.json.JSONException -> L2b
            goto L35
        L2b:
            r3 = move-exception
            java.lang.String r2 = "lendet"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "c.s.a.u.aw.i.sd.gam.use33.min63"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r2, r1, r4)
        L35:
            java.lang.String r4 = "enter_personal_detail"
            java.lang.String r6 = "com.ss.android.ugc.aweme.im.sdk.game.userinfopanel.MiniGameUserInfoDialog"
            java.lang.String r7 = "com.ss.android.ugc.aweme.im.sdk.game.userinfopanel.MiniGameUserInfoDialog"
            java.lang.String r8 = "logEnterDetail"
            java.lang.String r9 = "(Ljava/lang/Integer;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.appLogNewUtilsOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.game.userinfopanel.MiniGameUserInfoDialog.logEnterDetail(java.lang.Integer):void");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1c1e);
        View viewFindViewById = findViewById(R.id.root);
        this.mRootView = viewFindViewById;
        if (viewFindViewById != null) {
            C1273604rr.LIZ(this, viewFindViewById);
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.close);
        this.mBtnClose = appCompatImageView;
        if (appCompatImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS40S0100000_2(this, 2728));
        }
        this.mIvAvatar = (AvatarImageView) findViewById(R.id.bcw);
        this.mNickName = (DmtTextView) findViewById(R.id.r_z_res_0x7f0a7873);
        this.mSignature = (DmtTextView) findViewById(R.id.ybt);
        this.mRelationshipView = findViewById(R.id.vxv);
        this.mRelationship = (DmtTextView) findViewById(R.id.vxu);
        this.mGoToMainPageButton = (AppCompatButton) findViewById(R.id.j3c);
        this.mConcern = (AppCompatButton) findViewById(R.id.ev8);
        View view = this.mRootView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.05cM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object parent;
                    int measuredHeight;
                    View view2 = this.a.mRootView;
                    if (view2 != null) {
                        parent = view2.getParent();
                    } else {
                        parent = null;
                    }
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
                    if (bottomSheetBehaviorFrom != null) {
                        View view3 = this.a.mRootView;
                        if (view3 != null) {
                            measuredHeight = view3.getMeasuredHeight();
                        } else {
                            measuredHeight = 0;
                        }
                        bottomSheetBehaviorFrom.setPeekHeight(measuredHeight);
                    }
                }
            });
        }
        initIMViewAndData(this.user);
        if (getContext().getResources().getConfiguration().orientation == 2 && (window = getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = (int) UIUtils.dip2Px(getContext(), 375.0f);
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        if (this.launchFrom != null) {
            try {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_personal_card_show", new JSONObject(this.launchFrom), "com.ss.android.ugc.aweme.im.sdk.game.userinfopanel.MiniGameUserInfoDialog", "com.ss.android.ugc.aweme.im.sdk.game.userinfopanel.MiniGameUserInfoDialog", "onCreate", "(Landroid/os/Bundle;)V", "0");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gam.use33.min63", "oc", "org/json/JSONException", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initIMViewAndData(com.ss.android.ugc.aweme.profile.model.User r5) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.game.userinfopanel.MiniGameUserInfoDialog.initIMViewAndData(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameUserInfoDialog(Context context, User user) {
        super(context, R.style.__res_0x7f1208e9);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        this.user = user;
    }
}
