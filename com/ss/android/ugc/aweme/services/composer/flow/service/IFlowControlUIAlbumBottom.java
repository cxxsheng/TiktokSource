package com.ss.android.ugc.aweme.services.composer.flow.service;

import android.view.View;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;

/* loaded from: classes12.dex */
public interface IFlowControlUIAlbumBottom {

    public static final class DefaultImpls {
        public static DuxCheckBox getCheckBoxOrigin(IFlowControlUIAlbumBottom iFlowControlUIAlbumBottom) {
            return null;
        }
    }

    DuxCheckBox getCheckBoxOrigin();

    View getHintTextView();

    DmtTextView getSureTextView();
}
