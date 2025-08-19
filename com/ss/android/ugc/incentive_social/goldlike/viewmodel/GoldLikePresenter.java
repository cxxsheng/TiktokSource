package com.ss.android.ugc.incentive_social.goldlike.viewmodel;

import X.AbstractC1079860e69;
import X.C1AWC;
import X.C1AWY;
import X.C1AWZ;
import X.C779860Ubl;
import Y.AConsumerS133S0100000_46;
import Y.AObserverS259S0100000_29;
import Y.AObserverS273S0100000_46;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.goldbooster.ExtKt;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeStorageUtils;
import com.ss.ugc.aweme.AwemeLiteInteractionStruct;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GoldLikePresenter extends AbstractC1079860e69 {
    public static final /* synthetic */ int i = 0;
    public ViewGroup a;
    public ImageView b;
    public RotateAnimation c;
    public Disposable d;
    public FeedItemFragmentVM e;
    public Aweme f;
    public final TransmitHandler g;
    public String h;

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public GoldLikePresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GoldLikePresenter_<init>_mHandler");
        this.g = transmitHandler;
    }

    public final void T() {
        String aid;
        RotateAnimation rotateAnimation = this.c;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
        }
        setModuleVisibility(8);
        LruCache<String, C1AWZ> lruCache = C1AWY.LIZ;
        Aweme aweme = this.f;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C1AWY.LIZIZ(aid, false, true, false);
    }

    public final void U(boolean z) {
        int i2;
        if (z) {
            i2 = R.string.__res_0x7f11368e;
        } else {
            i2 = R.string.__res_0x7f11368b;
        }
        String strLIZIZ = ExtKt.LIZIZ(i2);
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            viewGroup.setClickable(true);
        }
        getQuery().find(R.id.m3__res_0x7f0a57ef).visibility(0);
        getQuery().find(R.id._2cv_res_0x7f0ab87c).text(strLIZIZ);
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // X.AbstractC1079860e69
    public final void bind(VideoItemParams videoItemParams) {
        String aid;
        boolean z;
        String aid2;
        final boolean z2;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        super.bind(videoItemParams);
        this.a = (ViewGroup) getQuery().find(R.id.ocz).view();
        this.b = (ImageView) getQuery().find(R.id.m3_).view();
        if (videoItemParams != null) {
            Aweme aweme = videoItemParams.getAweme();
            this.f = aweme;
            LruCache<String, C1AWZ> lruCache = C1AWY.LIZ;
            String aid3 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            C1AWZ c1awzLIZ = C1AWY.LIZ(aid);
            if (c1awzLIZ != null && c1awzLIZ.LIZ && !c1awzLIZ.LIZIZ) {
                z = true;
            } else {
                z = false;
            }
            Aweme aweme2 = this.f;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            C1AWZ c1awzLIZ2 = C1AWY.LIZ(aid2);
            if (c1awzLIZ2 != null) {
                z2 = c1awzLIZ2.LIZJ;
            } else {
                z2 = false;
            }
            Aweme aweme3 = this.f;
            if (aweme3 != null && (liteInfoV2 = aweme3.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null && awemeLiteInteractionStruct.entranceType == 3 && z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("forceShow:");
                sb.append(z2);
                sb.append(' ');
                Aweme aweme4 = this.f;
                if (aweme4 != null) {
                    aid3 = aweme4.getAid();
                }
                sb.append(aid3);
                C779860Ubl.LIZIZ("gwxtest", StringBuilderCache.release(sb));
                setModuleVisibility(0);
                U(z2);
            } else {
                setModuleVisibility(8);
            }
            this.g.post(new Runnable() { // from class: com.ss.android.ugc.incentive_social.goldlike.viewmodel.GoldLikePresenter.bind.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Observable<Unit> observableThrottleClick;
                    ViewGroup viewGroup = GoldLikePresenter.this.a;
                    if (viewGroup != null && (observableThrottleClick = ViewKt.throttleClick(viewGroup, 1024L)) != null) {
                        observableThrottleClick.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(GoldLikePresenter.this, z2, 20), 128));
                    }
                }
            });
            return;
        }
        setModuleVisibility(8);
    }

    @Override // X.AbstractC1079860e69, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i2) {
        String aid;
        String authorUid;
        Aweme aweme;
        Aweme aweme2;
        if (!hasBind()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has not bind: ");
            sb.append(i2);
            C779860Ubl.LIZIZ("GoldLikePresenter", StringBuilderCache.release(sb));
            return true;
        }
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            viewGroup.setVisibility(i2);
        }
        if (i2 != 0) {
            return false;
        }
        if (this.h != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleModuleVisibility: ");
            sb2.append(this.h);
            C779860Ubl.LIZJ("GoldLikePresenter", StringBuilderCache.release(sb2));
            LruCache<String, C1AWZ> lruCache = C1AWY.LIZ;
            Aweme aweme3 = this.f;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            C1AWZ c1awzLIZ = C1AWY.LIZ(aid);
            if (c1awzLIZ == null || !c1awzLIZ.LIZJ) {
                VideoItemParams videoItemParams = this.videoItemParams;
                if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                    authorUid = aweme2.getAuthorUid();
                } else {
                    authorUid = null;
                }
                VideoItemParams videoItemParams2 = this.videoItemParams;
                if (videoItemParams2 != null) {
                    aweme = videoItemParams2.getAweme();
                } else {
                    aweme = null;
                }
                C1AWC.LJ(authorUid, aweme, "bottom_left");
                Integer num = GoldLikeStorageUtils.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("show_times_per_day_");
                sb3.append(GoldLikeStorageUtils.LIZJ());
                String strRelease = StringBuilderCache.release(sb3);
                int i3 = GoldLikeStorageUtils.LIZIZ().getInt(strRelease, 0);
                int i4 = GoldLikeStorageUtils.LIZIZ().getInt("show_days_without_click", 0);
                int i5 = i3 + 1;
                GoldLikeStorageUtils.LIZIZ().storeInt(strRelease, i5);
                GoldLikeStorageUtils.LIZ = Integer.valueOf(i5);
                int i6 = i4 + 1;
                GoldLikeStorageUtils.LIZIZ().storeInt("show_days_without_click", i6);
                GoldLikeStorageUtils.LIZIZ = Integer.valueOf(i6);
            }
            this.h = null;
        }
        return true;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<String> underTakeEvent;
        QLiveData<String> goldLikeSuccessEvent;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Pair<Float, String>> qLiveData;
        QLiveData<Boolean> qLiveData2;
        super.observeVM(fragment);
        if (fragment != null) {
            FeedItemFragmentVM feedItemFragmentVM2 = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
            this.e = feedItemFragmentVM2;
            if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.b) != null) {
                qLiveData2.observe(fragment, new AObserverS273S0100000_46(this, 52));
            }
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null && shouldShow(videoItemParams)) {
                if (GoldLikeStorageUtils.LIZ(false) < ((Number) GoldLikeStorageUtils.LJ.getValue()).intValue() && !GoldLikeStorageUtils.LIZLLL() && (feedItemFragmentVM = this.e) != null && (qLiveData = feedItemFragmentVM.v2) != null) {
                    qLiveData.observe(fragment, new AObserverS273S0100000_46(this, 53));
                }
                IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
                if (iGoldLikeInteractionLIZ != null && (goldLikeSuccessEvent = iGoldLikeInteractionLIZ.getGoldLikeSuccessEvent()) != null) {
                    goldLikeSuccessEvent.observe(fragment, new AObserverS259S0100000_29(this, 125));
                }
                IGoldLikeInteraction iGoldLikeInteractionLIZ2 = GoldLikeInteractionDowngradeImpl.LIZ();
                if (iGoldLikeInteractionLIZ2 != null && (underTakeEvent = iGoldLikeInteractionLIZ2.getUnderTakeEvent()) != null) {
                    underTakeEvent.observe(fragment, new AObserverS273S0100000_46(this, 54));
                }
            }
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct2;
        AwemeLiteStruct liteInfoV22;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct3;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String eventType = videoItemParams.getEventType();
        Aweme aweme = videoItemParams.getAweme();
        if (BottomActionReverseConfig.LIZIZ(aweme, getDelegate().LIZ(videoItemParams), eventType, null)) {
            return false;
        }
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            z = false;
        } else {
            z = true;
        }
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        String aid = videoItemParams.getAweme().getAid();
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 == null || (liteInfoV22 = aweme2.getLiteInfoV2()) == null || (awemeLiteInteractionStruct3 = liteInfoV22.awemeLiteInteractionInfo) == null || (str = awemeLiteInteractionStruct3.itemToken) == null) {
            str = "";
        }
        if (TextUtils.isEmpty(aid)) {
            return false;
        }
        int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(aweme);
        if (iLJIIIZ != 0 && iLJIIIZ != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        AwemeLiteStruct liteInfoV23 = videoItemParams.getAweme().getLiteInfoV2();
        if (liteInfoV23 != null && (awemeLiteInteractionStruct = liteInfoV23.awemeLiteInteractionInfo) != null && awemeLiteInteractionStruct.entranceType == 3 && (liteInfoV2 = videoItemParams.getAweme().getLiteInfoV2()) != null && (awemeLiteInteractionStruct2 = liteInfoV2.awemeLiteInteractionInfo) != null && !awemeLiteInteractionStruct2.userDigged) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z || !zIsLogin || !z3 || !z2 || zIsEmpty) {
            return false;
        }
        return true;
    }
}
