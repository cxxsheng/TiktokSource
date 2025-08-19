package com.bytedance.android.xr.widget.dialog;

import X.C1273404rp;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.lego.experiment.EnvDetectWindow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class XrUserInfoDialog extends BottomSheetDialog {
    public String FOLLOW_NO;
    public String FOLLOW_ONE;
    public DmtTextView mAge;
    public View mAgeAndGender;
    public DmtTextView mArea;
    public View mBtnClose;
    public View mButtonAll;
    public AppCompatButton mConcern;
    public View mEmptyRect;
    public DmtTextView mFollowerCount;
    public DmtTextView mFollowingCount;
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
    public final String mTAG;
    public DmtTextView mTotalFavorite;
    public ImageView mVerifyIcon;
    public DmtTextView mVerifyInfo;
    public View mVerifyLine;
    public LinearLayout mVerifyPanel;
    public final View.OnClickListener mZoomToFloatWindowClickListener;
    public final Boolean needDim;
    public final int scene;
    public final Long uid;

    private final boolean enableFloatWindow() {
        return false;
    }

    public final Boolean getNeedDim() {
        return this.needDim;
    }

    public final int getScene() {
        return this.scene;
    }

    public final Long getUid() {
        return this.uid;
    }

    public final boolean isInFeedShare() {
        if (this.scene == XrSceneEnum.INTERACT.getValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x030e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initViewAndData() {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.widget.dialog.XrUserInfoDialog.initViewAndData():void");
    }

    private final Pair<String, String> getDisplayCountWithPair(long j) {
        String strRelease;
        String str;
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            strRelease = String.valueOf(j);
            str = "";
        } else {
            strRelease = ProfileManager.VERSION;
            if (j < 100000000) {
                str = "万";
                if (j >= 11000.0d) {
                    long j2 = 10;
                    long j3 = (j * j2) / 10000;
                    if (j3 % j2 == 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(j3 / j2);
                        sb.append("");
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        strRelease = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j3 / 10.0f)}, 1));
                        Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
                    }
                }
            } else {
                str = "亿";
                if (j >= 1.1E8d) {
                    long j4 = 10;
                    long j5 = (j * j4) / EnvDetectWindow.WINDOW_MASK;
                    if (j5 % j4 == 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(j5 / j4);
                        sb2.append("");
                        strRelease = StringBuilderCache.release(sb2);
                    } else {
                        strRelease = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j5 / 10.0f)}, 1));
                        Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
                    }
                }
            }
        }
        return new Pair<>(strRelease, str);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d4522);
        View viewFindViewById = findViewById(R.id.root);
        this.mRootView = viewFindViewById;
        if (viewFindViewById != null) {
            C1273404rp.LIZ(this, viewFindViewById);
        }
        this.mBtnClose = findViewById(R.id.close);
        this.mIvAvatar = (AvatarImageView) findViewById(R.id._5di_res_0x7f0acb88);
        this.mNickName = (DmtTextView) findViewById(R.id.r_z_res_0x7f0a7873);
        this.mSignature = (DmtTextView) findViewById(R.id.ybt);
        this.mRelationshipView = findViewById(R.id._5ec_res_0x7f0acbaa);
        this.mRelationship = (DmtTextView) findViewById(R.id._5eb_res_0x7f0acba9);
        this.mGender = (ImageView) findViewById(R.id._5dz_res_0x7f0acb99);
        this.mAge = (DmtTextView) findViewById(R.id._9b_res_0x7f0a05da);
        this.mAgeAndGender = findViewById(R.id._5de_res_0x7f0acb84);
        this.mArea = (DmtTextView) findViewById(R.id._5df_res_0x7f0acb85);
        this.mSchool = (DmtTextView) findViewById(R.id._5ee_res_0x7f0acbac);
        this.mGoToMainPageButton = (AppCompatButton) findViewById(R.id._5d0_res_0x7f0acb9a);
        this.mConcern = (AppCompatButton) findViewById(R.id._5do_res_0x7f0acb8e);
        this.mButtonAll = findViewById(R.id._5dk_res_0x7f0acb8a);
        this.mEmptyRect = findViewById(R.id._5ds_res_0x7f0acb92);
        this.mTotalFavorite = (DmtTextView) findViewById(R.id._024_res_0x7f0ab00c);
        this.mFollowerCount = (DmtTextView) findViewById(R.id.je2);
        this.mFollowingCount = (DmtTextView) findViewById(R.id.je_);
        this.mVerifyIcon = (ImageView) findViewById(R.id._3_3_res_0x7f0ac483);
        this.mVerifyInfo = (DmtTextView) findViewById(R.id._3_4_res_0x7f0ac484);
        this.mVerifyPanel = (LinearLayout) findViewById(R.id.u1r);
        this.mVerifyLine = findViewById(R.id.u1q);
        View view = this.mRootView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0xDE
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
        initViewAndData();
        if (Intrinsics.areEqual(this.needDim, Boolean.TRUE)) {
            Window window = getWindow();
            if (window != null) {
                window.setDimAmount(0.75f);
                return;
            }
            return;
        }
        Window window2 = getWindow();
        if (window2 == null) {
            return;
        }
        window2.setDimAmount(0.5f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrUserInfoDialog(Context context, Long l, int i, Boolean bool, View.OnClickListener onClickListener) {
        super(context, R.style.__res_0x7f120cfb);
        Intrinsics.checkNotNullParameter(context, "context");
        this.uid = l;
        this.scene = i;
        this.needDim = bool;
        this.mZoomToFloatWindowClickListener = onClickListener;
        this.FOLLOW_NO = "0";
        this.FOLLOW_ONE = ProfileManager.VERSION;
        this.mTAG = "XrUserInfoDialog";
    }
}
