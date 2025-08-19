package com.ss.android.ugc.aweme.im.sdk.widget;

import X.C1102804Cx;
import X.C1720800ulv;
import X.C1740710vI2;
import X.C1843530xxs;
import X.C1845780y1V;
import X.C397360FbH;
import X.C555440Ljf;
import X.InterfaceC579580MhV;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.ToastLengthFilter;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ttm.player.MediaPlayer;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class ImShareDialog extends AppCompatDialog {
    public int contentHeight;
    public int contentWidth;
    public EditText editTextLeaveMsg;
    public final InterfaceC579580MhV mCancelAction;
    public final InterfaceC579580MhV mConfirmAction;
    public final IMContact[] mContactList;
    public Context mContext;
    public View mRootView;
    public SharePackage mSharePackage;
    public final IMUser[] mUserList;
    public String msg;
    public TextView sendToTv;
    public Button shareCancel;
    public Button shareConfirm;
    public RemoteImageView shareCover;
    public DmtTextView shareText;
    public ViewGroup userListLL;

    private void bindShareToView() {
        bindUserList();
        bindContactList();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        hideKeyboard();
        super.cancel();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        hideKeyboard();
        super.dismiss();
    }

    private void bindContactList() {
        IMContact[] iMContactArr = this.mContactList;
        if (iMContactArr != null && iMContactArr.length > 0) {
            bindShareToView(iMContactArr);
        }
    }

    private void bindUserList() {
        IMUser[] iMUserArr = this.mUserList;
        if (iMUserArr != null && iMUserArr.length > 0) {
            bindShareToView(iMUserArr);
        }
    }

    private void hideKeyboard() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.editTextLeaveMsg.getWindowToken(), 0);
    }

    public void measureContentSize() throws Resources.NotFoundException {
        Resources resources = getContext().getResources();
        float f = (this.mSharePackage.getExtras().getInt("aweme_width") * 1.0f) / this.mSharePackage.getExtras().getInt("aweme_height");
        if (f <= 0.7516f) {
            this.contentWidth = resources.getDimensionPixelSize(R.dimen.__res_0x7f07065f);
            this.contentHeight = resources.getDimensionPixelSize(R.dimen.__res_0x7f070660);
        } else if (f >= 1.65f) {
            this.contentWidth = resources.getDimensionPixelSize(R.dimen.__res_0x7f070660);
            this.contentHeight = resources.getDimensionPixelSize(R.dimen.__res_0x7f07065e);
        } else {
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070660);
            this.contentHeight = dimensionPixelSize;
            this.contentWidth = dimensionPixelSize;
        }
    }

    public ImShareDialog(C1845780y1V c1845780y1V) {
        super(c1845780y1V.LIZ, R.style.__res_0x7f1208ca);
        this.mContext = c1845780y1V.LIZ;
        this.mUserList = c1845780y1V.LIZJ;
        this.mContactList = c1845780y1V.LIZIZ;
        this.mSharePackage = c1845780y1V.LIZLLL;
        this.mCancelAction = c1845780y1V.LJ;
        this.mConfirmAction = c1845780y1V.LJFF;
        this.msg = c1845780y1V.LJI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(TextView textView) {
        if (textView.getWidth() > C1102804Cx.LIZIZ(getContext(), 90)) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = C1102804Cx.LIZIZ(C1740710vI2.LIZJ(), 90);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        }
    }

    private <T extends IMContact> void bindShareToView(T[] tArr) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.userListLL);
        if (tArr.length == 1) {
            this.sendToTv.setText(R.string.__res_0x7f11495b);
            this.shareConfirm.setText(R.string.__res_0x7f114952);
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1c47, (ViewGroup) null);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bed);
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3_8_res_0x7f0ac488);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.user_name);
            T t2 = tArr[0];
            C555440Ljf c555440Ljf = new C555440Ljf(imageView);
            c555440Ljf.LIZ("cause_ImShareDialog27");
            c555440Ljf.LIZ.setUrlModel(t2.getDisplayAvatar());
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            textView.setText(t2.getDisplayName());
            bindVerifyIcon(imageView2, t2);
            this.userListLL.addView(viewInflate);
            return;
        }
        this.sendToTv.setText(R.string.__res_0x7f114501);
        int length = tArr.length;
        for (T t3 : tArr) {
            View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1c39, (ViewGroup) null);
            ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.bed);
            ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id._3_8_res_0x7f0ac488);
            C555440Ljf c555440Ljf2 = new C555440Ljf(imageView3);
            c555440Ljf2.LIZ("cause_ImShareDialog28");
            c555440Ljf2.LIZ.setUrlModel(t3.getDisplayAvatar());
            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
            bindVerifyIcon(imageView4, t3);
            this.userListLL.addView(viewInflate2);
        }
        Button button = this.shareConfirm;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) getContext().getResources().getText(R.string.__res_0x7f114952));
        sb.append("(");
        sb.append(length);
        sb.append(")");
        button.setText(StringBuilderCache.release(sb));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setLayout(-1, -2);
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.__res_0x7f0d1793, (ViewGroup) null);
        this.mRootView = viewInflate;
        setContentView(viewInflate);
        setCancelable(false);
        this.sendToTv = (TextView) findViewById(R.id.xtm);
        this.userListLL = (ViewGroup) findViewById(R.id._31w_res_0x7f0ac2c1);
        this.shareCover = (RemoteImageView) findViewById(R.id.x2a);
        this.shareText = (DmtTextView) findViewById(R.id.x6b);
        EditText editText = (EditText) findViewById(R.id.hgd);
        this.editTextLeaveMsg = editText;
        editText.setText(this.msg);
        EditText editText2 = this.editTextLeaveMsg;
        editText2.setSelection(editText2.getText().length());
        this.shareCancel = (Button) findViewById(R.id.x1x);
        this.shareConfirm = (Button) findViewById(R.id.x15);
        C1720800ulv.LIZIZ(this.shareCancel);
        C1720800ulv.LIZIZ(this.shareConfirm);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.shareCancel, new ACListenerS43S0100000_6(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.shareConfirm, new ACListenerS50S0100000_13(this, 196));
        if ((TextUtils.equals("aweme", this.mSharePackage.getItemType()) && this.mSharePackage.getExtras().getInt("aweme_type") == 2) || TextUtils.equals("pic", this.mSharePackage.getItemType())) {
            measureContentSize();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.shareCover.getLayoutParams();
            layoutParams.width = this.contentWidth;
            layoutParams.height = this.contentHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.shareCover, layoutParams);
        }
        if (!TextUtils.equals("text", this.mSharePackage.getItemType()) && !TextUtils.equals("coupon", this.mSharePackage.getItemType())) {
            this.shareCover.setVisibility(0);
            this.shareText.setVisibility(8);
            setImage(this.shareCover, this.mSharePackage);
        } else {
            String string = this.mSharePackage.getExtras().getString("share_text");
            this.shareText.setText(string);
            this.shareCover.setVisibility(8);
            this.shareText.setVisibility(0);
            if (string != null && string.length() <= Constants.LIZLLL) {
                EmojiViewHelper.checkEmoji(this.shareText);
            }
        }
        String itemType = this.mSharePackage.getItemType();
        String title = this.mSharePackage.getTitle();
        String string2 = this.mSharePackage.getExtras().getString("name");
        if (TextUtils.equals("good", itemType) || TextUtils.equals("good_window", itemType) || TextUtils.equals("good_window_v3", itemType)) {
            final TextView textView = (TextView) findViewById(R.id.x3b);
            if (TextUtils.equals("good", itemType) && !TextUtils.isEmpty(title)) {
                findViewById(R.id.prs).setVisibility(0);
                findViewById(R.id.x3c).setVisibility(8);
                textView.setText(title);
                textView.setVisibility(0);
                ViewGroup.LayoutParams layoutParams2 = this.shareCover.getLayoutParams();
                layoutParams2.width = C1102804Cx.LIZIZ(C1740710vI2.LIZJ(), 165);
                layoutParams2.height = C1102804Cx.LIZIZ(C1740710vI2.LIZJ(), 165);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.shareCover, layoutParams2);
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setCornersRadius(UIUtils.dip2Px(C1740710vI2.LIZJ(), 2.0f));
                this.shareCover.getHierarchy().setRoundingParams(roundingParams);
                this.shareCover.getHierarchy().setPlaceholderImage(R.drawable.im_img_im_good_placeholder);
            } else if ((TextUtils.equals("good_window", itemType) || TextUtils.equals("good_window_v3", itemType)) && !TextUtils.isEmpty(string2)) {
                findViewById(R.id.prs).setVisibility(0);
                textView.setText(string2);
                textView.setVisibility(0);
                TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0y2u
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onCreate$0(textView);
                    }
                });
                ViewGroup.LayoutParams layoutParams3 = this.shareCover.getLayoutParams();
                layoutParams3.width = C1102804Cx.LIZIZ(C1740710vI2.LIZJ(), 120);
                layoutParams3.height = C1102804Cx.LIZIZ(C1740710vI2.LIZJ(), 120);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.shareCover, layoutParams3);
                RoundingParams roundingParams2 = new RoundingParams();
                roundingParams2.setRoundAsCircle(true);
                this.shareCover.getHierarchy().setRoundingParams(roundingParams2);
                this.shareCover.getHierarchy().setPlaceholderImage(R.drawable.im_img_im_store_placeholder);
            }
        }
        this.editTextLeaveMsg.setFilters(new InputFilter[]{new ToastLengthFilter(Constants.LIZIZ)});
        this.editTextLeaveMsg.setOnKeyListener(new View.OnKeyListener() { // from class: X.0y2v
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return i == 66;
            }
        });
        bindShareToView();
    }

    public /* synthetic */ ImShareDialog(C1845780y1V c1845780y1V, ACListenerS43S0100000_6 aCListenerS43S0100000_6) {
        this(c1845780y1V);
    }

    private <T extends IMContact> void bindVerifyIcon(ImageView imageView, T t2) {
        C1843530xxs.LIZ(imageView, C397360FbH.LIZJ(t2, "ImShareDialog-bindVerifyIcon"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x023c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean setImage(com.facebook.drawee.view.SimpleDraweeView r18, com.ss.android.ugc.aweme.sharer.ui.SharePackage r19) {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.widget.ImShareDialog.setImage(com.facebook.drawee.view.SimpleDraweeView, com.ss.android.ugc.aweme.sharer.ui.SharePackage):boolean");
    }
}
