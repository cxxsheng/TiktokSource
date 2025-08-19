package com.ss.android.ugc.aweme.top.right;

import X.C20517915Ag;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import io.reactivex.subjects.BehaviorSubject;

/* loaded from: classes19.dex */
public interface ITopRightEntranceService {
    View getBtnEntranceInTopRight();

    Drawable getDefaultTopRightEntranceDrawable(Context context);

    Class<? extends C20517915Ag> getLuckyBagEntrance();

    String getTopRightEntranceUrl(Context context);

    void setEntranceBtnView(ImageView imageView);

    BehaviorSubject<String> skyChangeSubject();
}
