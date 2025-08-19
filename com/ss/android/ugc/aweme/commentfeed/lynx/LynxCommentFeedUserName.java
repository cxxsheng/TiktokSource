package com.ss.android.ugc.aweme.commentfeed.lynx;

import X.AnonymousClass0442;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LynxCommentFeedUserName extends LynxUI<AnonymousClass0442> {
    @LynxProp(name = "maxwidth")
    public final void setMaxWidth(int i) {
    }

    public LynxCommentFeedUserName(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNull(context);
        return new AnonymousClass0442(context);
    }

    @LynxProp(name = "text")
    public final void setText(String str) {
        DmtTextView feedName = ((AnonymousClass0442) this.mView).getFeedName();
        if (feedName != null) {
            feedName.setText(str);
        }
    }
}
