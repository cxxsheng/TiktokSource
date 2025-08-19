package com.ss.android.ugc.aweme.payment.qpresenter.ads;

import X.C1025120cfr;
import X.C1348700l5l;
import X.C1355740lH7;
import X.C1681230tk6;
import X.C1681250tk8;
import X.C1691750u14;
import X.C510530JtQ;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import Y.AObjectS170S0100000_33;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobExecuteInterceptor;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.payment.service.IAAMobFilterInterceptor;
import com.ss.android.ugc.aweme.payment.util.PreloadAdUtils;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedAdsPaymentSlideBlockPresenterV2 extends C1348700l5l {
    public InterfaceC1685090tqK u;
    public C1681250tk8 v;
    public boolean w;
    public C1691750u14 x;
    public boolean y;
    public final String z = "auto_inner_slide";

    /* JADX WARN: Removed duplicated region for block: B:60:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJIL() {
        /*
            r7 = this;
            X.0u14 r0 = r7.x
            r6 = 0
            r2 = 0
            if (r0 == 0) goto Ld4
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r1 = r0.i
            if (r1 == 0) goto Ld4
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.g
            if (r0 == 0) goto Ld1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Ld1
            java.lang.String r0 = r0.getAid()
        L18:
            java.lang.Object r0 = r1.get(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Ld4
            boolean r4 = r0.booleanValue()
        L24:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fromComplete: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ": aid:"
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.g
            if (r0 == 0) goto Lce
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Lce
            java.lang.String r0 = r0.getAid()
        L43:
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            X.0u14 r0 = r7.x
            if (r0 == 0) goto Lcc
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r0 = r0.i
        L51:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.g
            if (r0 == 0) goto Lca
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.getAweme()
        L5f:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.g
            if (r0 == 0) goto L69
            java.lang.String r1 = r0.getEventType()
            if (r1 != 0) goto L6b
        L69:
            java.lang.String r1 = "playlet"
        L6b:
            android.view.View r0 = r7.getView()
            if (r0 == 0) goto Lc8
            android.content.Context r3 = r0.getContext()
        L75:
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lc6
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
        L7b:
            X.0u14 r0 = r7.x
            if (r0 == 0) goto Lc4
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r0 = r0.i
            if (r0 == 0) goto Lc4
            if (r5 == 0) goto L89
            java.lang.String r2 = r5.getAid()
        L89:
            java.lang.Object r0 = r0.get(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lc4
            boolean r2 = r0.booleanValue()
        L95:
            java.lang.String r0 = "play_video_method"
            java.lang.String r1 = com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain.Companion.LJI(r1, r0)
            java.lang.String r0 = "up_slide"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = 1
            if (r0 == 0) goto Lb8
            if (r5 == 0) goto Lb9
            boolean r0 = X.C1692800u2l.LIZLLL(r5)
            if (r0 == r1) goto Lb8
            boolean r0 = X.C1693080u3D.LIZLLL(r5)
            if (r0 == r1) goto Lb8
            boolean r0 = X.C1693090u3E.LJIILIIL(r5)
            if (r0 != r1) goto Lb9
        Lb8:
            return r6
        Lb9:
            if (r2 != 0) goto Lb8
            boolean r0 = com.ss.android.ugc.aweme.exp.FeedPaymentIAASlideModeExp.LIZJ(r3, r5)
            if (r0 == 0) goto Lb8
            if (r4 != 0) goto Lb8
            return r1
        Lc4:
            r2 = 0
            goto L95
        Lc6:
            r3 = r2
            goto L7b
        Lc8:
            r3 = r2
            goto L75
        Lca:
            r5 = r2
            goto L5f
        Lcc:
            r0 = r2
            goto L51
        Lce:
            r0 = r2
            goto L43
        Ld1:
            r0 = r2
            goto L18
        Ld4:
            r4 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentSlideBlockPresenterV2.LJJJIL():boolean");
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData;
        ViewModelProvider viewModelProviderOf;
        if (fragment == null) {
            return;
        }
        FragmentActivity activity = fragment.getActivity();
        C1681250tk8 c1681250tk8 = null;
        if (activity != null) {
            c1691750u14 = (C1691750u14) ViewModelProviders.of(activity).get(C1691750u14.class);
        } else {
            c1691750u14 = null;
        }
        this.x = c1691750u14;
        FragmentActivity activity2 = fragment.getActivity();
        if (activity2 != null && (viewModelProviderOf = ViewModelProviders.of(activity2)) != null) {
            c1681250tk8 = (C1681250tk8) viewModelProviderOf.get(C1681250tk8.class);
        }
        this.v = c1681250tk8;
        if (c1681250tk8 != null && (mutableLiveData = c1681250tk8.i) != null) {
            mutableLiveData.observe(fragment, new C510530JtQ(new ALambdaS917S0100000_33(this, 518)));
        }
        ((FeedItemFragmentVM) ViewModelProviders.of(fragment).get(FeedItemFragmentVM.class)).b.observe(fragment, new AObjectS170S0100000_33(this, 320));
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        Fragment fragment;
        String eventType;
        int iHashCode;
        Aweme aweme;
        Aweme aweme2;
        FeedParam feedParamLJJ;
        if (this.h != null) {
            VideoItemParams videoItemParams2 = this.g;
            String desc = null;
            if (videoItemParams2 != null) {
                fragment = videoItemParams2.fragment;
            } else {
                fragment = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                eventType = feedParamLJJ.getEventType();
            } else {
                eventType = null;
            }
            sb.append(eventType);
            sb.append('_');
            if (fragment != null) {
                iHashCode = fragment.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            String strRelease = StringBuilderCache.release(sb);
            VideoItemParams videoItemParams3 = this.g;
            if (videoItemParams3 != null) {
                aweme = videoItemParams3.getAweme();
            } else {
                aweme = null;
            }
            this.u = PreloadAdUtils.LIZIZ(aweme, videoItemParams3);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("asyncbind get paymentBusinessManager: ");
            sb2.append(this.u);
            StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("check manager: aid=$");
            VideoItemParams videoItemParams4 = this.g;
            if (videoItemParams4 != null && (aweme2 = videoItemParams4.getAweme()) != null) {
                desc = aweme2.getDesc();
            }
            sb3.append(desc);
            sb3.append(", entranceKey=");
            sb3.append(strRelease);
            sb3.append(", paymentBusinessManager=");
            sb3.append(this.u);
            StringBuilderCache.release(sb3);
        }
        if (LJJJIL()) {
            LJJJJ("onSyncBind", true);
        } else {
            LJJJJ("onSyncBind", false);
        }
    }

    public final void LJJJJI(String reason) {
        String aid;
        String aid2;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        FragmentActivity activity;
        Aweme aweme;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        Aweme aweme2;
        Aweme aweme3;
        Intrinsics.checkNotNullParameter(reason, "reason");
        VideoItemParams videoItemParams2 = this.g;
        String desc = null;
        if (videoItemParams2 != null && (aweme3 = videoItemParams2.getAweme()) != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        VideoItemParams videoItemParams3 = this.g;
        if (videoItemParams3 != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (aweme2 = currentViewHolderP.getAweme()) != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid, aid2) && (videoItemParams = this.g) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (activity = c1025120cfr.getActivity()) != null) {
            MutableLiveData<C1355740lH7> mutableLiveData = ((C1681230tk6) ViewModelProviders.of(activity).get(C1681250tk8.class)).j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show in  presenter ");
            sb.append(reason);
            sb.append(": ");
            VideoItemParams videoItemParams4 = this.g;
            if (videoItemParams4 != null && (aweme = videoItemParams4.getAweme()) != null) {
                desc = aweme.getDesc();
            }
            sb.append(desc);
            mutableLiveData.setValue(new C1355740lH7(StringBuilderCache.release(sb), true, TextUtils.equals(reason, "onPageSelect")));
        }
    }

    public final void LJJJJ(String reason, boolean z) {
        String aid;
        IMobExecuteInterceptor iMobExecuteInterceptorLIZLLL;
        Aweme aweme;
        String aid2;
        String aid3;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        FragmentActivity activity;
        Aweme aweme2;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        Aweme aweme3;
        Aweme aweme4;
        if (z && this.w) {
            getView().setVisibility(0);
            Intrinsics.checkNotNullParameter(reason, "reason");
            VideoItemParams videoItemParams2 = this.g;
            String desc = null;
            if (videoItemParams2 != null && (aweme4 = videoItemParams2.getAweme()) != null) {
                aid2 = aweme4.getAid();
            } else {
                aid2 = null;
            }
            VideoItemParams videoItemParams3 = this.g;
            if (videoItemParams3 != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (aweme3 = currentViewHolderP.getAweme()) != null) {
                aid3 = aweme3.getAid();
            } else {
                aid3 = null;
            }
            if (Intrinsics.areEqual(aid2, aid3) && (videoItemParams = this.g) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (activity = c1025120cfr.getActivity()) != null) {
                MutableLiveData<C1355740lH7> mutableLiveData = ((C1681230tk6) ViewModelProviders.of(activity).get(C1681250tk8.class)).j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dismiss in  presenter ");
                sb.append(reason);
                sb.append(": ");
                VideoItemParams videoItemParams4 = this.g;
                if (videoItemParams4 != null && (aweme2 = videoItemParams4.getAweme()) != null) {
                    desc = aweme2.getDesc();
                }
                sb.append(desc);
                mutableLiveData.setValue(new C1355740lH7(StringBuilderCache.release(sb), false, false));
                return;
            }
            return;
        }
        getView().setVisibility(8);
        LJJJJI(reason);
        VideoItemParams videoItemParams5 = this.g;
        if (videoItemParams5 == null || (aweme = videoItemParams5.getAweme()) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Map<String, String> extra = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(extra, "extra");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMobExecuteInterceptor.class, false);
        if (serviceFromMap != null) {
            iMobExecuteInterceptorLIZLLL = (IMobExecuteInterceptor) serviceFromMap;
        } else {
            iMobExecuteInterceptorLIZLLL = IAAMobFilterInterceptor.LIZLLL();
        }
        if (iMobExecuteInterceptorLIZLLL == null) {
            return;
        }
        iMobExecuteInterceptorLIZLLL.LIZJ(aid, extra);
    }
}
