package com.ss.android.ugc.aweme.im.sdk.providedservices;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes9.dex */
public interface IImplService {
    boolean enableMediaRecord();

    boolean enableSendEmoji();

    boolean enableSendVoice();

    RecyclerView.ItemDecoration getItemDecoration(Context context);

    boolean isMtCase();

    boolean needAwemeMsgShowFollow();

    boolean needSessionListShowMore();

    void setTitleStyle(TextView textView);

    void setupStatusBar(Activity activity);

    void setupStatusBarWithHolder(Activity activity, View view);
}
