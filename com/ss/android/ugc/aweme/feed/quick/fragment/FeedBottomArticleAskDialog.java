package com.ss.android.ugc.aweme.feed.quick.fragment;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.SharedPrefExtKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper;
import com.ss.android.ugc.aweme.feed.bottombar.helper.ReadingBarDataHelperKt;
import com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean.PopupData;
import com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean.ToutiaoReadingBarExtra;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.fragment.FeedBottomArticleAskDialog;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class FeedBottomArticleAskDialog extends BottomSheetDialog {
    public Aweme aweme;
    public CheckBox checkBox;
    public ImageView closeBtn;
    public RemoteImageView headerPic;
    public TextView readInAweme;
    public TextView readInToutiao;
    public TextView subTitle;
    public TextView title;
    public VideoItemParams videoItemParams;

    public int getLayoutId() {
        return R.layout.__res_0x7f0d07e4;
    }

    public final RemoteImageView getHeaderPic() {
        return this.headerPic;
    }

    public final TextView getReadInAweme() {
        return this.readInAweme;
    }

    public final TextView getReadInToutiao() {
        return this.readInToutiao;
    }

    public final TextView getSubTitle() {
        return this.subTitle;
    }

    public final TextView getTitle() {
        return this.title;
    }

    public void setOnCancelListener() {
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.0WOv
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                boolean zIsChecked;
                FeedBottomArticleAskDialog feedBottomArticleAskDialog = this.a;
                FeedBottomArticleBarHelper feedBottomArticleBarHelper = FeedBottomArticleBarHelper.LIZ;
                feedBottomArticleBarHelper.getClass();
                feedBottomArticleAskDialog.saveNotAskSp("NOT_CHOOSE_DEFAULT_IN_AWEME");
                FeedBottomArticleAskDialog feedBottomArticleAskDialog2 = this.a;
                feedBottomArticleBarHelper.getClass();
                CheckBox checkBox = this.a.checkBox;
                if (checkBox != null) {
                    zIsChecked = checkBox.isChecked();
                } else {
                    zIsChecked = false;
                }
                feedBottomArticleAskDialog2.reportShowOrClick(true, "NOT_CHOOSE_DEFAULT_IN_AWEME", zIsChecked);
            }
        });
    }

    public void initView() {
        String barImageUrl;
        ToutiaoReadingBarExtra toutiaoReadingBarExtraLIZIZ;
        PopupData popupData;
        String btnText;
        ToutiaoReadingBarExtra toutiaoReadingBarExtraLIZIZ2;
        PopupData popupData2;
        String subtitle;
        ToutiaoReadingBarExtra toutiaoReadingBarExtraLIZIZ3;
        PopupData popupData3;
        String title;
        ToutiaoReadingBarExtra toutiaoReadingBarExtraLIZIZ4;
        PopupData popupData4;
        CheckBox checkBox = (CheckBox) findViewById(R.id.b8a);
        RemoteImageView remoteImageView = null;
        if (checkBox != null) {
            FeedBottomArticleBarHelper.LIZ.getClass();
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "article_bottom_dialog_checkbox", 31744, 0) != 1) {
                z = false;
            }
            checkBox.setChecked(z);
        } else {
            checkBox = null;
        }
        this.checkBox = checkBox;
        ImageView imageView = (ImageView) findViewById(R.id.c_x_res_0x7f0a19ab);
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS57S0100000_20(this, 103));
        } else {
            imageView = null;
        }
        this.closeBtn = imageView;
        TextView textView = (TextView) findViewById(R.id.vgk);
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS57S0100000_20(this, 104));
        } else {
            textView = null;
        }
        this.readInAweme = textView;
        TextView textView2 = (TextView) findViewById(R.id.vgl);
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS57S0100000_20(this, 105));
        } else {
            textView2 = null;
        }
        this.readInToutiao = textView2;
        TextView textView3 = (TextView) findViewById(R.id.title);
        if (textView3 != null) {
            FeedBottomArticleBarHelper feedBottomArticleBarHelper = FeedBottomArticleBarHelper.LIZ;
            Aweme aweme = this.aweme;
            feedBottomArticleBarHelper.getClass();
            if (aweme == null || (toutiaoReadingBarExtraLIZIZ4 = ReadingBarDataHelperKt.LIZIZ(aweme)) == null || (popupData4 = toutiaoReadingBarExtraLIZIZ4.getPopupData()) == null || (title = popupData4.getTitle()) == null) {
                title = "一键获得更多优质内容";
            }
            textView3.setText(title);
        } else {
            textView3 = null;
        }
        this.title = textView3;
        TextView textView4 = (TextView) findViewById(R.id.uvg);
        if (textView4 != null) {
            FeedBottomArticleBarHelper feedBottomArticleBarHelper2 = FeedBottomArticleBarHelper.LIZ;
            Aweme aweme2 = this.aweme;
            feedBottomArticleBarHelper2.getClass();
            if (aweme2 == null || (toutiaoReadingBarExtraLIZIZ3 = ReadingBarDataHelperKt.LIZIZ(aweme2)) == null || (popupData3 = toutiaoReadingBarExtraLIZIZ3.getPopupData()) == null || (subtitle = popupData3.getSubtitle()) == null) {
                subtitle = "全网优质内容等你来看";
            }
            textView4.setText(subtitle);
        } else {
            textView4 = null;
        }
        this.subTitle = textView4;
        TextView textView5 = (TextView) findViewById(R.id.vgl);
        if (textView5 != null) {
            FeedBottomArticleBarHelper feedBottomArticleBarHelper3 = FeedBottomArticleBarHelper.LIZ;
            Aweme aweme3 = this.aweme;
            feedBottomArticleBarHelper3.getClass();
            if (aweme3 == null || (toutiaoReadingBarExtraLIZIZ2 = ReadingBarDataHelperKt.LIZIZ(aweme3)) == null || (popupData2 = toutiaoReadingBarExtraLIZIZ2.getPopupData()) == null || (btnText = popupData2.getBtnText()) == null) {
                btnText = "前往今日头条";
            }
            textView5.setText(btnText);
        } else {
            textView5 = null;
        }
        this.readInToutiao = textView5;
        RemoteImageView remoteImageView2 = (RemoteImageView) findViewById(R.id.kl__res_0x7f0a4802);
        if (remoteImageView2 != null) {
            FeedBottomArticleBarHelper feedBottomArticleBarHelper4 = FeedBottomArticleBarHelper.LIZ;
            Aweme aweme4 = this.aweme;
            feedBottomArticleBarHelper4.getClass();
            if (aweme4 == null || (toutiaoReadingBarExtraLIZIZ = ReadingBarDataHelperKt.LIZIZ(aweme4)) == null || (popupData = toutiaoReadingBarExtraLIZIZ.getPopupData()) == null || (barImageUrl = popupData.getBarImageUrl()) == null) {
                barImageUrl = "https://lf3-static.bytednsdoc.com/obj/eden-cn/tggeh7nuptlognuhog/ask_dialog_header_img.png";
            }
            remoteImageView2.setImageURI(Uri.parse(barImageUrl));
            remoteImageView = remoteImageView2;
        }
        this.headerPic = remoteImageView;
    }

    public final void setHeaderPic(RemoteImageView remoteImageView) {
        this.headerPic = remoteImageView;
    }

    public final void setReadInAweme(TextView textView) {
        this.readInAweme = textView;
    }

    public final void setReadInToutiao(TextView textView) {
        this.readInToutiao = textView;
    }

    public final void setSubTitle(TextView textView) {
        this.subTitle = textView;
    }

    public final void setTitle(TextView textView) {
        this.title = textView;
    }

    public final void setAweme(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.aweme = aweme;
    }

    public final void setVideoItemParams(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.videoItemParams = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedBottomArticleAskDialog(Context context) {
        super(context, R.style.__res_0x7f12030a);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void fix(BottomSheetDialog bottomSheetDialog) {
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            setDialogHeight(window);
            setDialogGravity(window);
            setDialogBackgroundAndBehavior(window);
        }
    }

    private final void setDialogGravity(Window window) {
        window.setGravity(80);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        window.setAttributes(attributes);
    }

    private final void setDialogHeight(Window window) {
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        if (screenHeight == 0) {
            screenHeight = -1;
        }
        window.setLayout(-1, screenHeight);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        fix(this);
        initView();
        reportShowOrClick(false, "", false);
        setOnCancelListener();
    }

    private final String getReadResult(String str) {
        FeedBottomArticleBarHelper feedBottomArticleBarHelper = FeedBottomArticleBarHelper.LIZ;
        feedBottomArticleBarHelper.getClass();
        if (Intrinsics.areEqual(str, "READ_IN_AWEME")) {
            return "micro";
        }
        feedBottomArticleBarHelper.getClass();
        if (Intrinsics.areEqual(str, "READ_IN_TOUTIAO")) {
            return "succeed";
        }
        feedBottomArticleBarHelper.getClass();
        if (Intrinsics.areEqual(str, "NOT_CHOOSE_DEFAULT_IN_AWEME")) {
            return "close";
        }
        return "";
    }

    private final void setDialogBackgroundAndBehavior(Window window) {
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
        viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackground(new ColorDrawable(0));
        BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById).setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0WOz
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View p0, float f) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View p0, int i) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                if (i == 5) {
                    this.LIZ.dismiss();
                }
            }
        });
        setCanceledOnTouchOutside(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
    }

    public final void saveNotAskSp(String str) {
        boolean zIsChecked;
        CheckBox checkBox = this.checkBox;
        if (checkBox != null) {
            zIsChecked = checkBox.isChecked();
        } else {
            zIsChecked = false;
        }
        Context context = getContext();
        if (context != null) {
            FeedBottomArticleBarHelper feedBottomArticleBarHelper = FeedBottomArticleBarHelper.LIZ;
            feedBottomArticleBarHelper.getClass();
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "feed_bottom_article_ask_dialog_not_ask_again", 0);
            if (sharedPreferences != null) {
                feedBottomArticleBarHelper.getClass();
                SharedPrefExtKt.putBoolean(sharedPreferences, "not_ask_again", zIsChecked);
                feedBottomArticleBarHelper.getClass();
                SharedPrefExtKt.putString(sharedPreferences, "read_scene", str);
            }
        }
    }

    public final void reportShowOrClick(boolean z, String readScene, boolean z2) {
        String str;
        Intrinsics.checkNotNullParameter(readScene, "readScene");
        if (z) {
            str = "click";
        } else {
            str = "show";
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("toutiao_bar_jumpoff_alert_".concat(str), getJumpOffAlertEvent(z, readScene, z2), "com.ss.android.ugc.aweme.feed.quick.fragment.FeedBottomArticleAskDialog", "com.ss.android.ugc.aweme.feed.quick.fragment.FeedBottomArticleAskDialog", "reportShowOrClick", "(ZLjava/lang/String;Z)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0161 A[PHI: r1 r16
      0x0161: PHI (r1v18 java.lang.String) = 
      (r1v14 java.lang.String)
      (r1v14 java.lang.String)
      (r1v14 java.lang.String)
      (r1v14 java.lang.String)
      (r1v14 java.lang.String)
      (r1v15 java.lang.String)
     binds: [B:38:0x00e2, B:53:0x0120, B:84:0x0161, B:61:0x0145, B:45:0x010a, B:67:0x015c] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r16v4 java.lang.String) = 
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v1 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v2 java.lang.String)
     binds: [B:38:0x00e2, B:53:0x0120, B:84:0x0161, B:61:0x0145, B:45:0x010a, B:67:0x015c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject getJumpOffAlertEvent(boolean r18, java.lang.String r19, boolean r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.fragment.FeedBottomArticleAskDialog.getJumpOffAlertEvent(boolean, java.lang.String, boolean):org.json.JSONObject");
    }
}
