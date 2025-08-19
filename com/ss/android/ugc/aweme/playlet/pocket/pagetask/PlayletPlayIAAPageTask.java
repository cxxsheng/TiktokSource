package com.ss.android.ugc.aweme.playlet.pocket.pagetask;

import X.C1670160tSF;
import X.C1681230tk6;
import X.C1684710tpi;
import X.C1693260u3V;
import X.C1693280u3X;
import X.C1693290u3Y;
import X.C1693430u3m;
import X.C1693640u47;
import X.C1693930u4a;
import X.C1693940u4b;
import X.C1694090u4q;
import X.C1694220u53;
import X.C1694230u54;
import X.C1694240u55;
import X.C1694520u5X;
import X.C1694610u5g;
import X.C1695330u6q;
import X.C1695620u7J;
import X.C1CZ5;
import X.C778570UZg;
import X.C960790b06;
import X.C960800b07;
import X.C964790b6Y;
import X.InterfaceC1693070u3C;
import X.InterfaceC786110Ulq;
import Y.AConsumerS120S0100000_33;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletDetailGuideResponse;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.UnlockType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.trackevent.ContentType;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes28.dex */
public final class PlayletPlayIAAPageTask implements InterfaceC786110Ulq {
    public final C1681230tk6 LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final SeriesViewModel LJFF;
    public final Fragment LJI;
    public final String LJII;
    public Disposable LJIIIIZZ;
    public DialogFragment LJIIIZ;
    public DoubleBallLoadingDialog LJIIJ;
    public Aweme LJIIJJI;

    @Override // X.InterfaceC786110Ulq
    public final void LIZ(Context context, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC786110Ulq
    public final void LIZJ() {
    }

    @Override // X.InterfaceC786110Ulq
    public final int getPriority() {
        return 1000;
    }

    @Override // X.InterfaceC786110Ulq
    public final boolean isMeetCondition(Aweme aweme) {
        SeriesStructV2 seriesStructV2;
        String uid;
        User user;
        if (!C1693260u3V.LIZIZ.LJIILIIL() || aweme == null || (seriesStructV2 = aweme.seriesInfo) == null || seriesStructV2.isIaa != 1) {
            return false;
        }
        SeriesStructV2 seriesStructV22 = aweme.seriesInfo;
        if (seriesStructV22 != null && (user = seriesStructV22.author) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> LJ(Aweme aweme) {
        String seriesId;
        String str;
        String str2;
        String aid;
        String playletFromGroupId;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        String string;
        String authorUid;
        EntertainmentProductStruct entertainmentProductStruct;
        EntertainmentProductStruct entertainmentProductStruct2;
        HashMap<String, String> map = new HashMap<>();
        String str3 = "";
        if (aweme == null || (seriesId = aweme.getSeriesId()) == null) {
            seriesId = "";
        }
        map.put("ce_content_id", seriesId);
        if (aweme == null || (entertainmentProductStruct2 = aweme.entertainmentProductInfo) == null || (str = entertainmentProductStruct2.productIdStr) == null) {
            str = "";
        }
        map.put("ce_spu_id", str);
        if (aweme == null || (entertainmentProductStruct = aweme.entertainmentProductInfo) == null || (str2 = entertainmentProductStruct.skuIdStr) == null) {
            str2 = "";
        }
        map.put("ce_sku_id", str2);
        map.put("ce_content_type", ContentType.SERIES.getValue());
        String str4 = "0";
        map.put("is_playlet_compilation", "0");
        Aweme aweme2 = this.LJIIJJI;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        map.put("group_id", aid);
        Aweme aweme3 = this.LJIIJJI;
        if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
            str3 = authorUid;
        }
        map.put("author_id", str3);
        Aweme aweme4 = this.LJIIJJI;
        if (aweme4 != null && (mixInfo = aweme4.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null && (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) != null) {
            str4 = string;
        }
        map.put("episode_rank", str4);
        Aweme aweme5 = this.LJIIJJI;
        if (aweme5 == null || (playletFromGroupId = aweme5.getPlayletFromGroupId()) == null) {
            playletFromGroupId = this.LIZLLL;
        }
        map.put("from_group_id", playletFromGroupId);
        map.put("enter_from", this.LIZIZ);
        map.put("previous_page", this.LIZJ);
        map.putAll(C1694610u5g.LIZIZ.LJII(this.LJ));
        MobTracker mobTracker = MobTracker.INSTANCE;
        String str5 = this.LIZIZ;
        mobTracker.getClass();
        Map mapLJII = MobTracker.LJII(aweme, str5, false);
        if (mapLJII != null) {
            Object obj = mapLJII.get("from_ce_item_id");
            if (obj != null) {
                map.put("from_ce_item_id", obj);
            }
            Object obj2 = mapLJII.get("from_group_type");
            if (obj2 != null) {
                map.put("from_group_type", obj2);
            }
        }
        return map;
    }

    public final void LIZLLL(Aweme aweme, boolean z) {
        DoubleBallLoadingDialog doubleBallLoadingDialog = this.LJIIJ;
        if (doubleBallLoadingDialog != null) {
            doubleBallLoadingDialog.dismiss();
        }
        this.LJIIJ = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ad charge success ");
            sb.append(aweme.getAid());
            StringBuilderCache.release(sb);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ad charge fail ");
        sb2.append(aweme.getAid());
        StringBuilderCache.release(sb2);
    }

    public final void LJFF(Aweme aweme, final FragmentActivity fragmentActivity, final Map<String, String> map) {
        Long lValueOf;
        Long lValueOf2;
        int i;
        C1695330u6q c1695330u6qLIZLLL = C1693430u3m.LIZIZ.LIZLLL(aweme);
        Integer numValueOf = null;
        Map<String, String> mapLIZ = C778570UZg.LIZIZ.LIZ(aweme, this.LIZIZ, this.LIZJ, null, null, false);
        InterfaceC1693070u3C interfaceC1693070u3CLIZJ = PlayletServiceProvider.INSTANCE.getPlayletHelper().LIZJ(fragmentActivity);
        Integer numValueOf2 = null;
        if (interfaceC1693070u3CLIZJ != null) {
            lValueOf = Long.valueOf(((C1694090u4q) interfaceC1693070u3CLIZJ).LIZJ(aweme.getSeriesId()));
        } else {
            lValueOf = null;
        }
        mapLIZ.put("pre_current_episode", String.valueOf(lValueOf));
        if (interfaceC1693070u3CLIZJ != null) {
            lValueOf2 = Long.valueOf(((C1694090u4q) interfaceC1693070u3CLIZJ).LIZIZ(aweme.getSeriesId()));
        } else {
            lValueOf2 = null;
        }
        mapLIZ.put("enter_episode", String.valueOf(lValueOf2));
        if (interfaceC1693070u3CLIZJ != null) {
            SeriesViewModel seriesViewModel = ((C1694090u4q) interfaceC1693070u3CLIZJ).LIZ;
            if (seriesViewModel != null) {
                i = seriesViewModel.K;
            } else {
                i = 0;
            }
            numValueOf = Integer.valueOf(i);
        }
        mapLIZ.put("is_related_bar", String.valueOf(numValueOf));
        if (interfaceC1693070u3CLIZJ != null) {
            numValueOf2 = Integer.valueOf(((C1694090u4q) interfaceC1693070u3CLIZJ).LIZLLL(aweme.getSeriesId()));
        }
        mapLIZ.put("is_free_watch_btn", String.valueOf(numValueOf2));
        if (interfaceC1693070u3CLIZJ != null) {
            String strLIZ = ((C1694090u4q) interfaceC1693070u3CLIZJ).LIZ(aweme.getSeriesId());
            if (strLIZ != null) {
                mapLIZ.put("advertise_param", strLIZ);
            }
        }
        if (c1695330u6qLIZLLL != null) {
            C1693280u3X c1693280u3X = new C1693280u3X(c1695330u6qLIZLLL, "");
            c1693280u3X.LIZJ = fragmentActivity;
            c1693280u3X.LJ = mapLIZ;
            C1693290u3Y c1693290u3YLIZ = c1693280u3X.LIZ();
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                iPaymentServiceLJIILJJIL.LJIIIZ(c1693290u3YLIZ, new C1CZ5() { // from class: com.ss.android.ugc.aweme.playlet.pocket.pagetask.PlayletPlayIAAPageTask$openGrowthAd$2$1
                    @Override // X.C1CZ5
                    public final void LJI(Long l) {
                    }

                    @Override // X.C1CZ5
                    public final void LJIJI() {
                    }

                    @Override // X.C1CZ5
                    public final void LJLJJI(C1670160tSF params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C1CZ5
                    public final void LJII(C960790b06 params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C1CZ5
                    public final void LJIIJ(C960800b07 params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C1CZ5
                    public final void LJIILIIL(C1684710tpi params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C1CZ5
                    public final void LJIILJJIL(C1695330u6q paymentData) {
                        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
                    }

                    @Override // X.C1CZ5
                    public final void LJJI(C1694220u53 params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C1CZ5
                    public final void LJJJLZIJ(C964790b6Y params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C1CZ5
                    public final void LJJ(C1694230u54 params) {
                        Integer numValueOf3;
                        NextLiveData<C1694240u55> nextLiveData;
                        Intrinsics.checkNotNullParameter(params, "params");
                        C1694240u55 c1694240u55 = new C1694240u55();
                        FragmentActivity fragmentActivity2 = fragmentActivity;
                        c1694240u55.LIZ = UnlockType.UNLOCK_PROGRESS.getType();
                        c1694240u55.LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(params.LIZIZ, Integer.valueOf(params.LIZ)));
                        if (fragmentActivity2 != null) {
                            numValueOf3 = Integer.valueOf(fragmentActivity2.hashCode());
                        } else {
                            numValueOf3 = null;
                        }
                        c1694240u55.LJFF = String.valueOf(numValueOf3);
                        c1694240u55.LIZJ = params.LIZJ;
                        c1694240u55.LIZLLL = params.LIZLLL;
                        c1694240u55.LJ = params.LJ;
                        PlayletPlayIAAPageTask playletPlayIAAPageTask = this.a;
                        C1681230tk6 c1681230tk6 = playletPlayIAAPageTask.LIZ;
                        if (c1681230tk6 != null && (nextLiveData = c1681230tk6.c) != null) {
                            String str = playletPlayIAAPageTask.LJII;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("更新解锁进度，");
                            sb.append(params);
                            sb.append(' ');
                            ALog.i(str, StringBuilderCache.release(sb));
                            nextLiveData.postValue(c1694240u55);
                        }
                    }

                    @Override // X.C1CZ5
                    public final void LJFF(C1694220u53 params) {
                        List<Integer> list;
                        C1693640u47 c1693640u47;
                        int type;
                        OrderType orderType;
                        Integer numValueOf3;
                        LifecycleCoroutineScope lifecycleScope;
                        LifecycleCoroutineScope lifecycleScope2;
                        Intrinsics.checkNotNullParameter(params, "params");
                        String str = params.LIZLLL;
                        if (str == null || str.length() == 0 || (list = params.LIZIZ) == null || list.isEmpty() || params.LIZ == 2) {
                            return;
                        }
                        PlayletPlayIAAPageTask playletPlayIAAPageTask = this.a;
                        Integer num = params.LJFF;
                        String str2 = params.LJ;
                        playletPlayIAAPageTask.getClass();
                        int type2 = VideoType.SERIES.getType();
                        if (num != null && num.intValue() == type2) {
                            C1693940u4b c1693940u4b = new C1693940u4b();
                            c1693940u4b.LJIIZILJ = str2;
                            c1693640u47 = c1693940u4b;
                        } else {
                            int type3 = VideoType.MIX.getType();
                            if (num != null && num.intValue() == type3) {
                                C1693930u4a c1693930u4a = new C1693930u4a();
                                c1693930u4a.LJIIZILJ = str2;
                                c1693640u47 = c1693930u4a;
                            } else {
                                c1693640u47 = new C1693640u47();
                            }
                        }
                        FragmentActivity fragmentActivity2 = fragmentActivity;
                        c1693640u47.LIZ = PayStatus.SUCCESS.getType();
                        c1693640u47.LIZIZ = params.LIZLLL;
                        Integer num2 = params.LJFF;
                        if (num2 != null) {
                            type = num2.intValue();
                        } else {
                            type = VideoType.AWEME.getType();
                        }
                        c1693640u47.LIZJ = type;
                        List<Integer> arrayList = params.LIZIZ;
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        c1693640u47.LJFF = arrayList;
                        List<String> list2 = params.LIZJ;
                        Intrinsics.checkNotNullParameter(list2, "<set-?>");
                        c1693640u47.LJIILL = list2;
                        List<Integer> list3 = params.LIZIZ;
                        if (list3 != null && list3.size() > 1) {
                            orderType = OrderType.MULTIPLE_CONTENT;
                        } else {
                            orderType = OrderType.SINGLE_CONTENT;
                        }
                        c1693640u47.LIZLLL = orderType.getType();
                        if (fragmentActivity2 != null) {
                            numValueOf3 = Integer.valueOf(fragmentActivity2.hashCode());
                        } else {
                            numValueOf3 = null;
                        }
                        c1693640u47.LJ = String.valueOf(numValueOf3);
                        c1693640u47.LJI = Boolean.TRUE;
                        c1693640u47.LJIIJJI = "iaa";
                        C1695620u7J.LIZIZ.LJIL(c1693640u47, "iaa");
                        FragmentActivity fragmentActivity3 = fragmentActivity;
                        if (fragmentActivity3 != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(fragmentActivity3)) != null) {
                            BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new PlayletPlayIAAPageTask$openGrowthAd$2$1$onHasFullRight$1(this.a, c1693640u47, params, null), 3, null);
                        }
                        FragmentActivity fragmentActivity4 = fragmentActivity;
                        if (fragmentActivity4 != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragmentActivity4)) != null) {
                            lifecycleScope.launchWhenResumed(new PlayletPlayIAAPageTask$openGrowthAd$2$1$onHasFullRight$2(fragmentActivity, params, map, null));
                        }
                    }
                }, map, new ALambdaS506S0200000_33(this, aweme, 87));
            }
        }
    }

    @Override // X.InterfaceC786110Ulq
    public final void LIZIZ(Context context, Aweme aweme, String str, int i) {
        String aid;
        long j;
        long j2;
        int i2;
        Disposable disposableSubscribe;
        Observable<PlayletDetailGuideResponse> observableSubscribeOn;
        Observable<PlayletDetailGuideResponse> observableObserveOn;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected: ");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        this.LJIIJJI = aweme;
        Disposable disposable = this.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIIIZZ = null;
        DialogFragment dialogFragment = this.LJIIIZ;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        this.LJIIIZ = null;
        DoubleBallLoadingDialog doubleBallLoadingDialog = this.LJIIJ;
        if (doubleBallLoadingDialog != null) {
            doubleBallLoadingDialog.dismiss();
        }
        this.LJIIJ = null;
        if (!C1694520u5X.LIZIZ.LJIIJJI(aweme) && !TextUtils.equals(str, "click_panel") && !TextUtils.equals(str, "first_enter") && (context instanceof FragmentActivity) && aweme != null) {
            String seriesId = aweme.getSeriesId();
            String aid2 = aweme.getAid();
            long seriesCurrentEpisode = aweme.getSeriesCurrentEpisode();
            if (seriesId != null && aid2 != null) {
                Disposable disposable2 = this.LJIIIIZZ;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.LJIIIIZZ = null;
                C1693260u3V c1693260u3V = C1693260u3V.LIZIZ;
                String strUl1 = this.LJFF.Ul1();
                SeriesViewModel seriesViewModel = this.LJFF;
                if (Intrinsics.areEqual(seriesId, seriesViewModel.B)) {
                    j = seriesViewModel.f11642J;
                } else {
                    j = 0;
                }
                SeriesViewModel seriesViewModel2 = this.LJFF;
                int i3 = seriesViewModel2.K;
                CampaignAdExtra campaignAdExtra = seriesViewModel2.T1;
                if (Intrinsics.areEqual(seriesId, seriesViewModel2.B)) {
                    j2 = seriesViewModel2.p1;
                } else {
                    j2 = 0;
                }
                SeriesViewModel seriesViewModel3 = this.LJFF;
                if (Intrinsics.areEqual(seriesId, seriesViewModel3.B)) {
                    i2 = seriesViewModel3.L;
                } else {
                    i2 = 0;
                }
                Observable<PlayletDetailGuideResponse> playletDetailGuide = c1693260u3V.getPlayletDetailGuide(seriesId, aid2, seriesCurrentEpisode, strUl1, j, i3, campaignAdExtra, j2, i2);
                if (playletDetailGuide != null && (observableSubscribeOn = playletDetailGuide.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS506S0200000_33(this, context, 85), 76), new AConsumerS120S0100000_33((Function1) new ALambdaS477S0200000_4(this, aweme, 103), 76));
                } else {
                    disposableSubscribe = null;
                }
                this.LJIIIIZZ = disposableSubscribe;
            }
        }
    }

    public PlayletPlayIAAPageTask(C1681230tk6 c1681230tk6, String previousPage, String fromGroupId, String str, SeriesViewModel seriesVm, Fragment fragment) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(fromGroupId, "fromGroupId");
        Intrinsics.checkNotNullParameter(seriesVm, "seriesVm");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = c1681230tk6;
        this.LIZIZ = "playlet";
        this.LIZJ = previousPage;
        this.LIZLLL = fromGroupId;
        this.LJ = str;
        this.LJFF = seriesVm;
        this.LJI = fragment;
        this.LJII = "PlayletPlayIAAPageTask";
    }
}
