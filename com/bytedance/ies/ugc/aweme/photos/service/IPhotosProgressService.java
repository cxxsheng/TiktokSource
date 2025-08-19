package com.bytedance.ies.ugc.aweme.photos.service;

import X.InterfaceC1395540mJJ;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes28.dex */
public interface IPhotosProgressService {
    InterfaceC1395540mJJ LIZ(View view, AttributeSet attributeSet);

    int LIZIZ();

    int LIZJ();

    boolean LIZLLL(boolean z);

    boolean checkShowNotesDotLineIndicator(Aweme aweme);

    ICustomProgressBar getNotesPhotosProgressBar(ViewGroup viewGroup);

    int getNotesPhotosProgressLayout();
}
