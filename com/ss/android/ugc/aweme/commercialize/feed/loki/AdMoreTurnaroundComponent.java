package com.ss.android.ugc.aweme.commercialize.feed.loki;

import X.AbstractC21394618hJ;
import X.C146D;
import X.C1568270qnu;
import X.C19818112Zc;
import X.C21394918hM;
import X.C21395318hQ;
import X.C21396218hZ;
import X.C951690alQ;
import X.InterfaceC944310aZW;
import Y.AObjectS181S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedAdPreloadData;
import com.ss.android.ugc.aweme.feed.model.TransitionEggMore;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdMoreTurnaroundComponent extends AbstractC21394618hJ {
    public C1568270qnu G;
    public List<TransitionEggMore> H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f9147J;
    public final AObjectS181S0100000_44 K;
    public final AObjectS181S0100000_44 L;
    public final AObjectS181S0100000_44 M;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.LOKI_EGG_MORE;
    }

    @Override // X.AbstractC21394618hJ, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        this.I = null;
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLIIIJLJLI() {
        super.LJJLIIIJLJLI();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        C1568270qnu c1568270qnu = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1568270qnu = (C1568270qnu) viewModelProviderLIZ.get(C1568270qnu.class);
        }
        this.G = c1568270qnu;
        if (c1568270qnu != null) {
            c1568270qnu.b.observe(fragment, this.K, false);
            c1568270qnu.c.observe(fragment, this.L, false);
        }
        C21395318hQ c21395318hQ = this.A;
        if (c21395318hQ != null) {
            c21395318hQ.k.observe(fragment, this.M, false);
        }
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLIL() {
        Pair[] pairArr = new Pair[2];
        String str = this.f9147J;
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("image_url", str);
        pairArr[1] = TuplesKt.to("result", Boolean.TRUE);
        LJJZ("feed_ad_transition_egg_show", "fs_lynx", MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLJ() {
        super.LJJLJ();
        C1568270qnu c1568270qnu = this.G;
        if (c1568270qnu != null) {
            c1568270qnu.b.removeObserver(this.K);
            c1568270qnu.c.removeObserver(this.L);
        }
        C21395318hQ c21395318hQ = this.A;
        if (c21395318hQ != null) {
            c21395318hQ.k.removeObserver(this.M);
        }
    }

    @Override // X.AbstractC21394618hJ
    public final C21396218hZ LJJLIIIJJIZ() {
        Context context;
        Fragment fragment;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        FeedAdPreloadData feedAdPreloadData;
        List<TransitionEggMore> transitionEggMore;
        String aid;
        Activity activity;
        SimpleDraweeView simpleDraweeView;
        Activity activity2;
        View viewFindViewById;
        View rootView = this.a.getRootView();
        if (rootView != null && (context = rootView.getContext()) != null && (fragment = this.a.getFragment()) != null && (aweme = this.a.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (feedAdPreloadData = awemeRawAdLIZIZ.getFeedAdPreloadData()) != null && (transitionEggMore = feedAdPreloadData.getTransitionEggMore()) != null) {
            this.H = transitionEggMore;
            Aweme aweme2 = this.a.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            boolean z = context instanceof Activity;
            if (z && (activity = (Activity) context) != null && (simpleDraweeView = (SimpleDraweeView) activity.findViewById(R.id._27_res_0x7f0a04e2)) != null && z && (activity2 = (Activity) context) != null && (viewFindViewById = activity2.findViewById(R.id._25_res_0x7f0a04e0)) != null) {
                this.C = simpleDraweeView;
                return new C21396218hZ(simpleDraweeView, viewFindViewById, fragment, 2, true, true, true, 0, 0, 0, LJJLIIIJL(), "/lokibox/more/image/", aid, false, null, new ALambdaS928S0100000_44(this, 68));
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMoreTurnaroundComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.K = new AObjectS181S0100000_44(this, 103);
        this.L = new AObjectS181S0100000_44(this, 102);
        this.M = new AObjectS181S0100000_44(this, 104);
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLIIJ(C21394918hM result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ == 0) {
            Pair[] pairArr = new Pair[3];
            String str = this.f9147J;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("image_url", str);
            pairArr[1] = TuplesKt.to("result", Boolean.FALSE);
            String str3 = result.LIZIZ;
            if (str3 != null) {
                str2 = str3;
            }
            pairArr[2] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, str2);
            LJJZ("feed_ad_transition_egg_show", "fs_lynx", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
    }

    public final void LJJLL(String name) {
        UrlModel imageUrl;
        List<String> urlList;
        String str;
        QArchLiveData<Object> qArchLiveData;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(name, "name");
        this.I = name;
        LJJLJLI(false);
        List<TransitionEggMore> list = this.H;
        if (list != null) {
            for (TransitionEggMore transitionEggMore : list) {
                if (Intrinsics.areEqual(name, transitionEggMore.getImageName())) {
                    UrlModel imageUrl2 = transitionEggMore.getImageUrl();
                    if ((imageUrl2 != null && (urlList2 = imageUrl2.getUrlList()) != null && urlList2.isEmpty()) || (imageUrl = transitionEggMore.getImageUrl()) == null || (urlList = imageUrl.getUrlList()) == null || (str = urlList.get(0)) == null) {
                        return;
                    }
                    this.f9147J = str;
                    C21395318hQ c21395318hQ = this.A;
                    if (c21395318hQ != null && (qArchLiveData = c21395318hQ.c) != null) {
                        qArchLiveData.setValue(Md5Utils.hexDigest(str));
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void LJJZ(String str, String str2, Map map) {
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            Long groupId = awemeRawAdLIZIZ.getGroupId();
            if (groupId == null || (string = groupId.toString()) == null) {
                string = "";
            }
            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", str, creativeIdStr, logExtra, string, null);
            c19818112ZcLIZ.LIZLLL("fs_lynx", "refer");
            c19818112ZcLIZ.LIZ(map);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
