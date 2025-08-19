package com.ss.android.ugc.aweme.plugin.common.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes14.dex */
public class PluginProgressDialog extends ProgressDialog {
    public boolean mCreated;
    public CharSequence mMessage;
    public int mProgress;
    public boolean mShowProgress;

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

    public PluginProgressDialog(Context context) {
        super(context, 3);
        this.mShowProgress = true;
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        TextView textView;
        super.setMessage(charSequence);
        if (this.mCreated && (textView = (TextView) findViewById(R.id.nhr)) != null) {
            textView.setText(charSequence);
        }
        this.mMessage = charSequence;
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d208d);
        setMessage(this.mMessage);
        setIndeterminate(false);
        setProgress(this.mProgress);
        setCancelable(true);
        setMax(100);
        this.mCreated = true;
    }

    @Override // android.app.ProgressDialog
    public void setIndeterminate(boolean z) {
        int i;
        super.setIndeterminate(z);
        if (this.mCreated) {
            PluginCircularProgressView pluginCircularProgressView = (PluginCircularProgressView) findViewById(R.id.kf__res_0x7f0a4712);
            if (pluginCircularProgressView != null) {
                pluginCircularProgressView.setIndeterminate(z);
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

    @Override // android.app.ProgressDialog
    public void setProgress(int i) {
        if (this.mProgress > i) {
            return;
        }
        super.setProgress(i);
        if (this.mCreated && isShowing()) {
            TextView textView = (TextView) findViewById(R.id.progress);
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append("%");
                textView.setText(StringBuilderCache.release(sb));
            }
            PluginCircularProgressView pluginCircularProgressView = (PluginCircularProgressView) findViewById(R.id.kf__res_0x7f0a4712);
            if (pluginCircularProgressView != null) {
                pluginCircularProgressView.setProgress(i);
            }
        }
        this.mProgress = i;
    }

    public PluginProgressDialog(Context context, int i) {
        super(context, 3);
        this.mShowProgress = true;
    }
}
