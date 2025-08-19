package com.ss.android.ugc.aweme.familiar.feed.api.ui;

import X.InterfaceC1076330e0S;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.photos.IPhotosViewPager;

/* loaded from: classes28.dex */
public interface ICustomProgressBar {
    void LIZ(IPhotosViewPager iPhotosViewPager);

    void LIZIZ(InterfaceC1076330e0S interfaceC1076330e0S);

    void LIZJ(boolean z);

    void LIZLLL();

    ViewPager.OnPageChangeListener asOnPageChangeListener();

    boolean canShow();

    int getCurrentPosition();

    View getView();

    void reset();

    void setCurrentPosition(int i, boolean z);

    void showProgressBar(Aweme aweme);

    public static final class DefaultImpls {
        public static /* synthetic */ void setCurrentPosition$default(ICustomProgressBar iCustomProgressBar, int i, boolean z, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    z = false;
                }
                iCustomProgressBar.setCurrentPosition(i, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCurrentPosition");
        }
    }
}
