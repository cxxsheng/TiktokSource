package com.ss.android.ugc.aweme.profile.ui;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes5.dex */
public class ProfileCoverLibActivity_ViewBinding implements Unbinder {
    public ProfileCoverLibActivity LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        ProfileCoverLibActivity profileCoverLibActivity = this.LIZ;
        if (profileCoverLibActivity != null) {
            this.LIZ = null;
            profileCoverLibActivity.a = null;
            profileCoverLibActivity.b = null;
            profileCoverLibActivity.c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public ProfileCoverLibActivity_ViewBinding(ProfileCoverLibActivity profileCoverLibActivity, View view) {
        this.LIZ = profileCoverLibActivity;
        profileCoverLibActivity.a = (TextTitleBar) Utils.findRequiredViewAsType(view, R.id.title_bar, "field 'mTitleBar'", TextTitleBar.class);
        profileCoverLibActivity.b = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.wm5, "field 'mCoverRecycleView'", RecyclerView.class);
        profileCoverLibActivity.c = (DmtStatusView) Utils.findRequiredViewAsType(view, R.id.uje, "field 'mStatusView'", DmtStatusView.class);
    }
}
