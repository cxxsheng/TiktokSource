package com.ss.android.ugc.aweme.discover.discuss.module;

import X.C0ZHL;
import X.C874120YAt;
import X.InterfaceC887610YlA;
import X.InterfaceC887980Yll;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.mixfeed.helper.deduplication.SearchDeleteItemAdapterHelper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS72S1000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;

/* loaded from: classes15.dex */
public final class DiscussDeleteItemModule extends BaseModule implements InterfaceC887980Yll {
    public final SearchDeleteItemAdapterHelper d = new SearchDeleteItemAdapterHelper(this);
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 301));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        this.d.getClass();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        this.d.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onStop() {
        this.d.LIZJ();
    }

    @Override // X.InterfaceC887980Yll
    public final int LLLLLLLLLL() {
        Fragment fragment;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            return fragment.hashCode();
        }
        return 0;
    }

    @Override // X.InterfaceC887980Yll
    public final void LLLLZIL(Aweme aweme, String str, String str2, String str3, Map map) {
        InterfaceC887610YlA interfaceC887610YlA;
        List<FeedStructModel> listY;
        C874120YAt c874120YAt;
        Object next;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        TreeEditApi treeEditApiLLZZ;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        if (str != null && str.length() != 0 && (interfaceC887610YlA = (InterfaceC887610YlA) this.e.getValue()) != null && (listY = interfaceC887610YlA.y(new ALambdaS72S1000000_21(str, 1))) != null) {
            for (FeedStructModel feedStructModel : listY) {
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof InterfaceC891850Ys0) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof InterfaceC891850Ys0)) {
                        next = null;
                    }
                    InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
                    if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys0.a0()) != null && (treeEditApiLLZZ = interfaceC896970Z0qA0.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApiLLZZ.LIZ(feedStructModel)) != null) {
                        flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.remove();
                    }
                }
            }
        }
    }
}
