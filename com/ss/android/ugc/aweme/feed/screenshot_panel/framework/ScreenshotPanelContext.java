package com.ss.android.ugc.aweme.feed.screenshot_panel.framework;

import X.C782960Ugl;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.IScreenshotCommonModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ScreenshotPanelContext {
    public final Activity LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public Fragment LJI;
    public Aweme LJII;
    public IScreenshotCommonModel LJIIIIZZ;
    public String LJIIIZ;

    public final Aweme getAweme() {
        return this.LJII;
    }

    public final Activity getContext() {
        return this.LIZ;
    }

    public final String getEnterForm() {
        return this.LIZLLL;
    }

    public final String getEnterMethod() {
        return this.LJ;
    }

    public final Fragment getFragment() {
        return this.LJI;
    }

    public final String getOriginImagePath() {
        return this.LIZJ;
    }

    public final IScreenshotCommonModel getOutsideQrCodeModel() {
        return this.LJIIIIZZ;
    }

    public final String getPanelType() {
        return this.LJFF;
    }

    public final String getSsKey() {
        return this.LIZIZ;
    }

    public final C782960Ugl LIZ() {
        ViewModel viewModel;
        Fragment fragment = this.LJI;
        if (fragment != null && fragment.getActivity() != null) {
            viewModel = ViewModelProviders.of(fragment).get((Class<ViewModel>) C782960Ugl.class);
        } else {
            viewModel = null;
        }
        return (C782960Ugl) viewModel;
    }

    public final void setFragment(Fragment fragment) {
        this.LJI = fragment;
    }

    public final void setOutsideQrCodeModel(IScreenshotCommonModel iScreenshotCommonModel) {
        this.LJIIIIZZ = iScreenshotCommonModel;
    }

    public final void setEnterForm(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void setOriginImagePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void setSsKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public ScreenshotPanelContext(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "screen_shot";
        this.LJFF = "screen_shot";
    }
}
