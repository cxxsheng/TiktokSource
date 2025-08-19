package com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension;

import X.C850003Dr;
import X.C858403Gx;
import X.C858503Gy;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commerce.sdk.preload.PitayaPreloadInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECAnchorComponentForAllPage extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ECAnchorComponentForAllPage";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAnchorComponentForAllPage(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        String aid;
        Fragment fragment = getFragment();
        if (fragment != null) {
            C858503Gy c858503Gy = C858503Gy.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register pitaya listener aid = ");
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            c858503Gy.LIZ("anchor_inner_preload", StringBuilderCache.release(sb));
            Gson gson = C858403Gx.LIZ;
            MutableLiveData<PitayaPreloadInfo> mutableLiveData = C858403Gx.LIZIZ;
            if (mutableLiveData != null) {
                mutableLiveData.observe(fragment, new C850003Dr(new ALambdaS908S0100000_24(this, 335)));
            }
        }
    }
}
