package com.ss.android.ugc.aweme.shortvideo.view;

import Y.ARunnableS364S0100000_28;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.widget.CircularProgressView;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class AwemeProgressDialog extends ProgressDialog implements DialogInterface.OnKeyListener {
    public Drawable mBackground;
    public boolean mCreated;
    public CharSequence mMessage;
    public boolean mShowProgress;
    public long mStartTime;
    public String mTipContent;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismiss$0() {
        CircularProgressView circularProgressView = (CircularProgressView) findViewById(R.id.kf__res_0x7f0a4712);
        if (circularProgressView != null) {
            circularProgressView.LIZIZ();
        }
        super.dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ARunnableS364S0100000_28 aRunnableS364S0100000_28 = new ARunnableS364S0100000_28(this, 21);
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            aRunnableS364S0100000_28.run();
        } else {
            Worker.postMain(aRunnableS364S0100000_28);
        }
    }

    public void rotate() {
        View viewFindViewById = findViewById(R.id.progress);
        if (viewFindViewById == null) {
            return;
        }
        if (this.mShowProgress) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(4);
        }
    }

    public void setShowProgress(boolean z) {
        this.mShowProgress = z;
    }

    public AwemeProgressDialog(Context context) {
        super(context, 3);
        this.mShowProgress = true;
    }

    public void setProgress(String str) {
        ((TextView) findViewById(R.id.progress)).setText(str);
    }

    private void setTipContent(String str) {
        TextView textView;
        if (this.mCreated && (textView = (TextView) findViewById(R.id._0k0_res_0x7f0aad20)) != null && !StringUtils.isEmpty(str)) {
            textView.setText(str);
            UIUtils.setViewVisibility(textView, 0);
        }
        this.mTipContent = str;
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1f39);
        this.mCreated = true;
        setMessage(this.mMessage);
        setIndeterminate(false);
        setTipContent(this.mTipContent);
        Drawable drawable = this.mBackground;
        if (drawable != null) {
            setBackground(drawable);
        }
        setOnKeyListener(this);
        this.mStartTime = System.currentTimeMillis();
    }

    public void setBackground(Drawable drawable) {
        View viewFindViewById;
        if (this.mCreated && (viewFindViewById = findViewById(R.id.root)) != null) {
            viewFindViewById.setBackground(new LayerDrawable(new Drawable[]{drawable, ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f080a59)}));
        }
        this.mBackground = drawable;
    }

    @Override // android.app.ProgressDialog
    public void setIndeterminate(boolean z) {
        int i;
        super.setIndeterminate(z);
        if (this.mCreated) {
            CircularProgressView circularProgressView = (CircularProgressView) findViewById(R.id.kf__res_0x7f0a4712);
            if (circularProgressView != null) {
                circularProgressView.setIndeterminate(z);
            }
            View viewFindViewById = findViewById(R.id.progress);
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            viewFindViewById.setVisibility(i);
        }
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        TextView textView;
        int i;
        super.setMessage(charSequence);
        if (this.mCreated && (textView = (TextView) findViewById(R.id.nhr)) != null) {
            textView.setText(charSequence);
            if (TextUtils.isEmpty(charSequence)) {
                i = 8;
            } else {
                i = 0;
            }
            textView.setVisibility(i);
        }
        this.mMessage = charSequence;
    }

    @Override // android.app.ProgressDialog
    public void setProgress(int i) {
        super.setProgress(i);
        TextView textView = (TextView) findViewById(R.id.progress);
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("%");
            textView.setText(StringBuilderCache.release(sb));
        }
        CircularProgressView circularProgressView = (CircularProgressView) findViewById(R.id.kf__res_0x7f0a4712);
        if (circularProgressView != null) {
            circularProgressView.setProgress(i);
        }
    }

    public AwemeProgressDialog(Context context, int i) {
        super(context, 3);
        this.mShowProgress = true;
    }

    public static AwemeProgressDialog show(Context context, String str) {
        AwemeProgressDialog awemeProgressDialog = new AwemeProgressDialog(context, 3);
        awemeProgressDialog.setCancelable(false);
        awemeProgressDialog.setIndeterminate(false);
        awemeProgressDialog.setMax(100);
        if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(awemeProgressDialog);
        }
        awemeProgressDialog.setMessage(str);
        awemeProgressDialog.rotate();
        return awemeProgressDialog;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) throws JSONException {
        if (i == 4 && keyEvent.getAction() == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("time", (jCurrentTimeMillis - this.mStartTime) / 1000);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.v.AwemeProgressDialog", "ok", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            TerminalMonitor.monitorCommonLog("ug_save_video_click_back", jSONObject);
            return false;
        }
        return false;
    }

    public static AwemeProgressDialog show(Context context, String str, String str2) {
        AwemeProgressDialog awemeProgressDialog = new AwemeProgressDialog(context, 3);
        awemeProgressDialog.setCancelable(false);
        awemeProgressDialog.setIndeterminate(false);
        awemeProgressDialog.setMax(100);
        if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(awemeProgressDialog);
        }
        awemeProgressDialog.setMessage(str);
        awemeProgressDialog.setTipContent(str2);
        awemeProgressDialog.rotate();
        return awemeProgressDialog;
    }
}
