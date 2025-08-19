package com.ss.android.ugc.aweme.quick.uimodule;

import X.C21597019Xh;
import X.C21625419dR;
import X.C819040Vxr;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.ItemFeedPreloadLayoutIdProvider;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class FeedAnchorModule extends FeedEntryModule {
    public static final /* synthetic */ int c = 0;
    public final C21597019Xh b;

    /* loaded from: classes12.dex */
    public static final class FeedVideoTagDetailPreloadLayoutIdIdProvider implements ItemFeedPreloadLayoutIdProvider {
        public static volatile FeedVideoTagDetailPreloadLayoutIdIdProvider LIZ;

        public static FeedVideoTagDetailPreloadLayoutIdIdProvider LIZ() {
            if (LIZ == null) {
                synchronized (FeedVideoTagDetailPreloadLayoutIdIdProvider.class) {
                    if (LIZ == null) {
                        LIZ = new FeedVideoTagDetailPreloadLayoutIdIdProvider();
                    }
                }
            }
            return LIZ;
        }

        @Override // com.ss.android.ugc.aweme.legoImp.inflate.ItemFeedPreloadLayoutIdProvider
        public final int[] getLayoutId() {
            return new int[]{R.layout.__res_0x7f0d2147};
        }
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 1;
    }

    @Override // X.InterfaceC1666740tMj
    public final QEntry LJ() {
        return QEntry.ENTRY_ANCHOR;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public QUIModuleBusinessScene LJIJ() {
        return QUIModuleBusinessScene.FEED;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        return this.b;
    }

    public FeedAnchorModule() {
        super((Object) null);
        this.b = new C21597019Xh(LJIJ());
    }

    @Override // X.InterfaceC1666740tMj
    public final C819040Vxr LIZ(QModel qModel) {
        return new C819040Vxr(1);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public int LJJ(QModel qModel) {
        return C21625419dR.LIZ(qModel, LJIJ());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d2147);
        Intrinsics.checkNotNull(view);
        return view;
    }
}
