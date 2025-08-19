package com.ss.android.ugc.aweme.closefriends.moment.dialog;

import X.InterfaceC1659530tB6;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentTransBrowseGuideComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentTransBrowseGuideComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentTransBrowseGuideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Fragment fragmentP;
        super.onPageSelected(i);
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        if (currentItem == null || (fragmentP = this.a.getFragmentP()) == null) {
            return;
        }
        PopViewManager.LJIIIIZZ(fragmentP, new String[]{"MomentTransBrowseGuideRegistry"}, new ALambdaS832S0100000_1(currentItem, 122));
        ((LiveData) ((MomentTransBrowseGuideVM) ViewModelProviders.of(fragmentP).get(MomentTransBrowseGuideVM.class)).a.getValue()).setValue(Boolean.TRUE);
    }
}
