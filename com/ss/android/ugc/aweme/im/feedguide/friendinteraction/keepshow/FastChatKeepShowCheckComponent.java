package com.ss.android.ugc.aweme.im.feedguide.friendinteraction.keepshow;

import X.AbstractC894203Ur;
import X.C10881047g;
import X.C846503Ci;
import X.C894103Uq;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.im.abtest.IMFastChatKeepShowExp;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.IMFastChatFragmentVM;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FastChatKeepShowCheckComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FastChatKeepShowCheckComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastChatKeepShowCheckComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        IMFastChatFragmentVM iMFastChatFragmentVMLIZ;
        super.onPageSelected(i);
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null && (iMFastChatFragmentVMLIZ = C10881047g.LIZ(fragmentP)) != null && getCurrentAweme() != null && IMFastChatKeepShowExp.LIZIZ() != -1) {
            Iterator<Map.Entry<C846503Ci, AbstractC894203Ur>> it = iMFastChatFragmentVMLIZ.b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<C846503Ci, AbstractC894203Ur> next = it.next();
                AbstractC894203Ur value = next.getValue();
                if ((value instanceof C894103Uq) && Math.abs(i - ((C894103Uq) value).LIZ) > IMFastChatKeepShowExp.LIZIZ()) {
                    it.remove();
                    IMModuleTag iMModuleTag = IMModuleTag.FAST_REPLY;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("vm onPageSelected remove cache,key= ");
                    sb.append(next.getKey());
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
            }
        }
    }
}
