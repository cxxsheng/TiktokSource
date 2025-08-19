package com.ss.android.ugc.aweme.poi.dcard;

import X.C09BC;
import X.C812302ze;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.poi.dcard.DCardVH;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import com.ss.ugc.aweme.PoiDcardStruct;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes17.dex */
public final class DCardVH extends DynamicVideoViewHolder {
    public static int u4;
    public static final C812302ze v4 = new IPoiDCardVHDelegateProvider() { // from class: X.02ze
        @Override // com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider
        public final boolean LIZ(VideoViewHolderProducerParams params, DCardVH viewHolder, Aweme aweme, PoiDcardStruct poiDCardStruct) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
            return true;
        }

        @Override // com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider
        public final DCardVHDelegate LIZIZ(VideoViewHolderProducerParams params, DCardVH viewHolder, Aweme aweme, PoiDcardStruct poiDCardStruct) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
            return new DCardVHDelegate(params, viewHolder, aweme, poiDCardStruct);
        }
    };
    public final VideoViewHolderProducerParams o4;
    public final String p4;
    public boolean q4;
    public IPoiDCardVHDelegateProvider r4;
    public DCardVHDelegate s4;
    public final QUIManager t4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 37;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
        DCardVHDelegate dCardVHDelegate = this.s4;
        if (dCardVHDelegate != null) {
            dCardVHDelegate.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, X.InterfaceC1654930t3g
    public final void doAdaptation() {
        DCardVHDelegate dCardVHDelegate = this.s4;
        if (dCardVHDelegate != null) {
            ALog.d(dCardVHDelegate.LIZJ, "do adaption");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPanelHandlePageResume() {
        this.q4 = true;
        DCardVHDelegate dCardVHDelegate = this.s4;
        if (dCardVHDelegate != null) {
            dCardVHDelegate.LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
        DCardVHDelegate dCardVHDelegate;
        if (this.q4 && (dCardVHDelegate = this.s4) != null) {
            dCardVHDelegate.LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        super.onViewHolderUnSelected();
        DCardVHDelegate dCardVHDelegate = this.s4;
        if (dCardVHDelegate != null) {
            dCardVHDelegate.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() throws JSONException {
        ALog.i(this.p4, "on unbind");
        super.unBind();
        this.t4.unbind(DCardRootModule.class);
        DCardVHDelegate dCardVHDelegate = this.s4;
        if (dCardVHDelegate != null) {
            dCardVHDelegate.LJII();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() throws JSONException {
        ALog.i(this.p4, "on destroy view");
        super.onDestroyView();
        Fragment fragment = this.o4.LJ;
        if (fragment.getActivity() != null) {
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.c);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        this.t4.unbind(DCardRootModule.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((C09BC) obj);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        super.bind(aweme);
        this.t4.bind(DCardRootModule.class, getVideoItemParams());
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderResume(int i) {
        DCardVHDelegate dCardVHDelegate;
        if (this.q4 && (dCardVHDelegate = this.s4) != null) {
            dCardVHDelegate.LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderPause(int i) {
        if (i == 1 || i == 4 || i == 5) {
            this.q4 = false;
        }
        DCardVHDelegate dCardVHDelegate = this.s4;
        if (dCardVHDelegate != null) {
            dCardVHDelegate.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        this.q4 = true;
        LJJLL(false);
        DCardVHDelegate dCardVHDelegate = this.s4;
        if (dCardVHDelegate != null) {
            dCardVHDelegate.LJIIIIZZ(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DCardVH(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.o4 = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardVH(");
        int i = u4;
        u4 = i + 1;
        sb.append(i);
        sb.append(')');
        this.p4 = StringBuilderCache.release(sb);
        QUIManager qUIManager = new QUIManager();
        this.t4 = qUIManager;
        DCardRootModule dCardRootModule = new DCardRootModule(params.LIZ, params);
        Context context = this.I;
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(dCardRootModule, context);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    /* renamed from: LJJLIIIJLLLLLLLZ */
    public final void onChanged(C09BC c09bc) {
        String str;
        ALog.d(this.p4, "on changed");
        DCardVHDelegate dCardVHDelegate = this.s4;
        if (dCardVHDelegate != null) {
            String str2 = dCardVHDelegate.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onChanged ");
            if (c09bc != null) {
                str = c09bc.LIZ;
            } else {
                str = null;
            }
            sb.append(str);
            ALog.d(str2, StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015a  */
    /* JADX WARN: Type inference failed for: r0v40, types: [com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider] */
    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.Aweme r11, int r12) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dcard.DCardVH.bind(com.ss.android.ugc.aweme.feed.model.Aweme, int):void");
    }
}
