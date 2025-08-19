package com.ss.android.ugc.aweme.sharer.ui;

import X.InterfaceC549240LZf;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes6.dex */
public interface SheetAction extends InterfaceC549240LZf {
    boolean badge();

    boolean dismissForDisableAction();

    boolean enable();

    void execute(Context context, SharePackage sharePackage);

    int iconId();

    String key();

    int labelId();

    String labelText();

    void onFirstVisibleToUser(Context context);

    void onIconViewAttachedToWindow(ImageView imageView);

    void setLabel(TextView textView);

    int thinIconId();
}
