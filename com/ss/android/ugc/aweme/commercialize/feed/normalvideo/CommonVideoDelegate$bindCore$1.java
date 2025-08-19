package com.ss.android.ugc.aweme.commercialize.feed.normalvideo;

import X.C1025120cfr;
import X.InterfaceC21402318iY;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CommonVideoDelegate$bindCore$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CommonVideoDelegate a;

    public CommonVideoDelegate$bindCore$1(CommonVideoDelegate commonVideoDelegate) {
        this.a = commonVideoDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoItemParams videoItemParams;
        Context context;
        C1025120cfr c1025120cfr;
        CommonVideoDelegate commonVideoDelegate = this.a;
        if (commonVideoDelegate.LJIIIZ == null) {
            IFeedViewHolder iFeedViewHolder = commonVideoDelegate.LIZLLL;
            Fragment fragment = null;
            if (iFeedViewHolder != null) {
                videoItemParams = iFeedViewHolder.getVideoItemParams();
            } else {
                videoItemParams = null;
            }
            IFeedViewHolder iFeedViewHolder2 = this.a.LIZLLL;
            if (iFeedViewHolder2 != null) {
                context = iFeedViewHolder2.getContext();
            } else {
                context = null;
            }
            if (videoItemParams != null) {
                c1025120cfr = videoItemParams.feedItemFragment;
                fragment = videoItemParams.fragment;
            } else {
                c1025120cfr = null;
            }
            final CommonVideoDelegate commonVideoDelegate2 = this.a;
            Function4<IFeedViewHolder, Context, C1025120cfr, Fragment, Unit> function4 = new Function4<IFeedViewHolder, Context, C1025120cfr, Fragment, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.normalvideo.CommonVideoDelegate$bindCore$1.1
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(IFeedViewHolder iFeedViewHolder3, Context context2, C1025120cfr c1025120cfr2, Fragment fragment2) {
                    IFeedViewHolder nonullViewHolder = iFeedViewHolder3;
                    Context context3 = context2;
                    C1025120cfr feedItemFragment = c1025120cfr2;
                    Fragment fragment3 = fragment2;
                    Intrinsics.checkNotNullParameter(nonullViewHolder, "nonullViewHolder");
                    Intrinsics.checkNotNullParameter(context3, "context");
                    Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
                    Intrinsics.checkNotNullParameter(fragment3, "fragment");
                    if (context3 instanceof FragmentActivity) {
                        CommonVideoDelegate commonVideoDelegate3 = commonVideoDelegate2;
                        commonVideoDelegate3.LJIIIZ = CommercializeGlueService.LJJIFFI().LJFF((FragmentActivity) context3, nonullViewHolder, feedItemFragment, fragment3, commonVideoDelegate3.LJIIJ);
                    }
                    return Unit.INSTANCE;
                }
            };
            if (iFeedViewHolder2 != null && context != null && c1025120cfr != null && fragment != null) {
                function4.invoke(iFeedViewHolder2, context, c1025120cfr, fragment);
            }
        }
        InterfaceC21402318iY interfaceC21402318iY = this.a.LJIIIZ;
        if (interfaceC21402318iY != null) {
            interfaceC21402318iY.LIZ();
        }
    }
}
