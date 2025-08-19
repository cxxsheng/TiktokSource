package com.ss.android.ugc.aweme.freeflowcard;

import X.C0L6U;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;

/* loaded from: classes5.dex */
public class FreeFlowCardPhoto_ViewBinding implements Unbinder {
    public C0L6U LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C0L6U c0l6u = this.LIZ;
        if (c0l6u != null) {
            this.LIZ = null;
            c0l6u.LIZ = null;
            c0l6u.LIZIZ = null;
            c0l6u.LIZJ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public FreeFlowCardPhoto_ViewBinding(C0L6U c0l6u, View view) {
        this.LIZ = c0l6u;
        c0l6u.LIZ = (RemoteImageView) Utils.findRequiredViewAsType(view, R.id.bec, "field 'mAvatarView'", RemoteImageView.class);
        c0l6u.LIZIZ = (TextView) Utils.findRequiredViewAsType(view, R.id.w0m, "field 'mNickNameView'", TextView.class);
        c0l6u.LIZJ = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_invite_code, "field 'mInviteCodeView'", TextView.class);
    }
}
