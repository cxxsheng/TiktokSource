package kotlin.jvm.internal;

import X.AbstractC1673700tXx;
import X.C03WN;
import X.C1062680deR;
import X.C13QS;
import X.C146D;
import X.C14FR;
import X.C14KG;
import X.C14LD;
import X.C1D7I;
import X.C2079207yV;
import X.C2079307yW;
import X.InterfaceC1673490tXc;
import X.InterfaceC20107713fE;
import X.InterfaceC20181713rA;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.aggregation.story.module.newstyle.FeedSocialDiggCommentModule;
import com.ss.android.ugc.aweme.commercialize.pitaya.similar.SimilarAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAb;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.SimilarAdInfo;
import com.ss.android.ugc.aweme.feed.model.SimilarAdModel;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.playerkit.exp.model.BitrateCondition;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.ugc.aweme.LabelCandidate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class AFLambdaS454S0000000_40 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(11);
    public final int $t;

    public static AFLambdaS454S0000000_40 get$arr$(int i) {
        AFLambdaS454S0000000_40 aFLambdaS454S0000000_40 = (AFLambdaS454S0000000_40) arr$.get(i);
        if (aFLambdaS454S0000000_40 != null) {
            return aFLambdaS454S0000000_40;
        }
        arr$.compareAndSet(i, null, new AFLambdaS454S0000000_40(i));
        return (AFLambdaS454S0000000_40) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS454S0000000_40(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS454S0000000_40 aFLambdaS454S0000000_40, Object obj, Object obj2) {
        ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        return C13QS.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS454S0000000_40 aFLambdaS454S0000000_40, Object obj, Object obj2) {
        long timestamp;
        InterfaceC20181713rA interfaceC20181713rA = (InterfaceC20181713rA) obj;
        InterfaceC20181713rA interfaceC20181713rA2 = (InterfaceC20181713rA) obj2;
        long timestamp2 = 0;
        if (interfaceC20181713rA != null) {
            timestamp = interfaceC20181713rA.getTimestamp();
        } else {
            timestamp = 0;
        }
        if (interfaceC20181713rA2 != null) {
            timestamp2 = interfaceC20181713rA2.getTimestamp();
        }
        return Integer.valueOf((int) (timestamp - timestamp2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS454S0000000_40 aFLambdaS454S0000000_40, Object obj, Object obj2) {
        InterfaceC20107713fE o1 = (InterfaceC20107713fE) obj;
        InterfaceC20107713fE o2 = (InterfaceC20107713fE) obj2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return Integer.valueOf(Integer.compare(o1.priority(), o2.priority()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS454S0000000_40 aFLambdaS454S0000000_40, Object obj, Object obj2) {
        int iIndexOf;
        SecType secType = (SecType) obj;
        SecType secType2 = (SecType) obj2;
        List<String> list = C03WN.LIZJ;
        int iIndexOf2 = -1;
        if (list != null) {
            iIndexOf = list.indexOf(secType.LIZJ);
            iIndexOf2 = list.indexOf(secType2.LIZJ);
        } else {
            iIndexOf = -1;
        }
        return Integer.valueOf(iIndexOf - iIndexOf2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS454S0000000_40 aFLambdaS454S0000000_40, Object obj, Object obj2) {
        C14FR invoke = (C14FR) obj;
        LabelCandidate it = (LabelCandidate) obj2;
        Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.priority);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS454S0000000_40 aFLambdaS454S0000000_40, Object obj, Object obj2) {
        C14KG c14kg = (C14KG) obj;
        if (c14kg != null) {
            String str = c14kg.LIZJ;
            Boolean bool = Boolean.TRUE;
            EventBusWrapper.post(new C2079207yV(0, bool, str));
            EventBusWrapper.post(new C2079307yW(c14kg.LIZJ, bool));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS454S0000000_40 aFLambdaS454S0000000_40, Object obj, Object obj2) {
        C1062680deR diggState = (C1062680deR) obj2;
        Intrinsics.checkNotNullParameter((QModel) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(diggState, "diggState");
        Lazy lazy = FeedSocialDiggCommentModule.LIZ;
        long j = diggState.LIZ;
        if (j <= 0) {
            return "赞";
        }
        if (j <= 99) {
            return String.valueOf(j);
        }
        return "99+";
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS454S0000000_40 aFLambdaS454S0000000_40, Object obj, Object obj2) {
        int iIntValue;
        C14LD extra;
        C1D7I c1d7iLIZJ;
        Integer numLIZ;
        C14LD extra2;
        C1D7I c1d7iLIZJ2;
        Integer numLIZ2;
        NoticeCount noticeCount = (NoticeCount) obj;
        NoticeCount noticeCount2 = (NoticeCount) obj2;
        int iIntValue2 = 0;
        if (noticeCount != null && (extra2 = noticeCount.getExtra()) != null && (c1d7iLIZJ2 = extra2.LIZJ()) != null && (numLIZ2 = c1d7iLIZJ2.LIZ()) != null) {
            iIntValue = numLIZ2.intValue();
        } else {
            iIntValue = 0;
        }
        if (noticeCount2 != null && (extra = noticeCount2.getExtra()) != null && (c1d7iLIZJ = extra.LIZJ()) != null && (numLIZ = c1d7iLIZJ.LIZ()) != null) {
            iIntValue2 = numLIZ.intValue();
        }
        return Integer.valueOf(iIntValue - iIntValue2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS454S0000000_40 aFLambdaS454S0000000_40, Object obj, Object obj2) {
        int iIntValue;
        C14LD extra;
        C1D7I c1d7iLIZJ;
        Integer numLIZ;
        C14LD extra2;
        C1D7I c1d7iLIZJ2;
        Integer numLIZ2;
        NoticeCount noticeCount = (NoticeCount) obj;
        NoticeCount noticeCount2 = (NoticeCount) obj2;
        int iIntValue2 = 0;
        if (noticeCount != null && (extra2 = noticeCount.getExtra()) != null && (c1d7iLIZJ2 = extra2.LIZJ()) != null && (numLIZ2 = c1d7iLIZJ2.LIZ()) != null) {
            iIntValue = numLIZ2.intValue();
        } else {
            iIntValue = 0;
        }
        if (noticeCount2 != null && (extra = noticeCount2.getExtra()) != null && (c1d7iLIZJ = extra.LIZJ()) != null && (numLIZ = c1d7iLIZJ.LIZ()) != null) {
            iIntValue2 = numLIZ.intValue();
        }
        return Integer.valueOf(iIntValue - iIntValue2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS454S0000000_40 aFLambdaS454S0000000_40, Object obj, Object obj2) {
        boolean enableSimilarAd;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        SimilarAdInfo similarAdInfo;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ2;
        SimilarAdInfo similarAdInfo2;
        AwemeRawAd awemeRawAdLIZIZ3;
        SimilarAdInfo similarAdInfo3;
        AwemeRawAd awemeRawAdLIZIZ4;
        final C146D provider = (C146D) obj;
        final InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        Aweme aweme3 = provider.getAweme();
        if (aweme3 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
            enableSimilarAd = awemeRawAdLIZIZ4.getEnableSimilarAd();
        } else {
            enableSimilarAd = false;
        }
        if (!enableSimilarAd) {
            return null;
        }
        if (AdPitayaReRankClientAb.LIZ().LIZ().LJIILJJIL()) {
            Aweme aweme4 = provider.getAweme();
            if ((aweme4 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme4)) == null || (similarAdInfo3 = awemeRawAdLIZIZ3.getSimilarAdInfo()) == null || !similarAdInfo3.isValidGapN()) && ((aweme2 = provider.getAweme()) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (similarAdInfo2 = awemeRawAdLIZIZ2.getSimilarAdInfo()) == null || !similarAdInfo2.isGap0NonFailed())) {
                return null;
            }
            return new AbstractC1673700tXx(provider, lokiProvider) { // from class: X.13HP
                public BaseAdFeedComponent A;
                public C13HQ y;
                public C13HO z;

                @Override // X.AbstractC1673700tXx
                public final boolean LJJLIIIIJ(InterfaceC21510018zv lokiComponent) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
                public final void LJJJJL() {
                    QArchLiveData<Boolean> qArchLiveData;
                    C13HO c13ho = this.z;
                    if (c13ho != null && (qArchLiveData = c13ho.d) != null) {
                        qArchLiveData.setValue(Boolean.FALSE);
                    }
                    this.z = null;
                    C13HQ c13hq = this.y;
                    if (c13hq != null && c13hq.LIZ()) {
                        this.A = null;
                    }
                }

                @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
                public final void LJJIJLIJ() {
                    Boolean boolValueOf;
                    SimilarAdModel similarAdModel;
                    SimilarAdFeedComponent similarAdFeedComponentLIZLLL;
                    AwemeRawAd awemeRawAdLIZIZ5;
                    SimilarAdInfo similarAdInfo4;
                    AwemeRawAd awemeRawAdLIZIZ6;
                    if (this.y == null) {
                        this.y = CommercializeFeedServiceImpl.LJJJJZI().LJJJ();
                    }
                    C13HQ c13hq = this.y;
                    if (c13hq != null && c13hq.LJ()) {
                        Aweme aweme5 = this.a.getAweme();
                        C13HO c13ho = null;
                        if (aweme5 != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null) {
                            boolValueOf = Boolean.valueOf(awemeRawAdLIZIZ6.getEnableSimilarAd());
                        } else {
                            boolValueOf = null;
                        }
                        Aweme aweme6 = this.a.getAweme();
                        if (aweme6 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme6)) != null && (similarAdInfo4 = awemeRawAdLIZIZ5.getSimilarAdInfo()) != null) {
                            similarAdModel = similarAdInfo4.getSimilarAdModel();
                        } else {
                            similarAdModel = null;
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || similarAdModel != null) {
                            if (this.A == null) {
                                C13HQ c13hq2 = this.y;
                                if (c13hq2 != null) {
                                    similarAdFeedComponentLIZLLL = c13hq2.LIZLLL(this.a);
                                } else {
                                    similarAdFeedComponentLIZLLL = null;
                                }
                                this.A = similarAdFeedComponentLIZLLL;
                            }
                            C13HQ c13hq3 = this.y;
                            if (c13hq3 != null) {
                                c13hq3.LIZJ(this.A, this.x.LIZIZ());
                            }
                            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
                            if (viewModelProviderLIZ != null) {
                                c13ho = (C13HO) viewModelProviderLIZ.get(C13HO.class);
                            }
                            this.z = c13ho;
                        }
                    }
                }

                @Override // X.AbstractC1673700tXx
                public final void LJJLIIIJ(InterfaceC21510018zv lokiComponent) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    C13HQ c13hq = this.y;
                    if (c13hq != null) {
                        c13hq.LJI(this.A);
                    }
                }

                @Override // X.AbstractC1673700tXx
                public final void LJJLIIIJJI(InterfaceC21510018zv lokiComponent) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    C13HQ c13hq = this.y;
                    if (c13hq != null) {
                        c13hq.LIZIZ(this.A, lokiComponent);
                    }
                }

                @Override // X.AbstractC1673700tXx
                public final boolean LJJLIIIJJIZ(InterfaceC21510018zv lokiComponent) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    Map<String, Object> hostData = lokiComponent.LJIIIZ().getHostData();
                    if (hostData != null) {
                        return Intrinsics.areEqual(hostData.get("is_similar_ad_full_screen_container"), Boolean.TRUE);
                    }
                    return false;
                }

                @Override // X.AbstractC1673700tXx
                public final void LJJLIIIJILLIZJL(InterfaceC21510018zv lokiComponent) {
                    SimilarAdInfo similarAdInfo4;
                    QArchLiveData<Boolean> qArchLiveData;
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    C13HO c13ho = this.z;
                    if (c13ho != null && (qArchLiveData = c13ho.d) != null) {
                        qArchLiveData.setValue(Boolean.TRUE);
                    }
                    AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(this.a.getAweme());
                    if (awemeRawAdLIZIZ5 != null && (similarAdInfo4 = awemeRawAdLIZIZ5.getSimilarAdInfo()) != null && similarAdInfo4.isGapN()) {
                        C938320aPr.LIZIZ.LIZJ(50, this.a.getAweme());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(provider, lokiProvider);
                    Intrinsics.checkNotNullParameter(provider, "provider");
                    Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
                }

                @Override // X.AbstractC1673700tXx
                public final void LJJLI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    Intrinsics.checkNotNullParameter(error, "error");
                    super.LJJLI(lokiComponent, error);
                    C13HQ c13hq = this.y;
                    if (c13hq != null) {
                        c13hq.LJII(this.A);
                    }
                }
            };
        }
        if (!AdPitayaReRankClientAb.LIZ().LIZ().LJIILL() || (aweme = provider.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (similarAdInfo = awemeRawAdLIZIZ.getSimilarAdInfo()) == null || !similarAdInfo.isValidGapN()) {
            return null;
        }
        return new AbstractC1673700tXx(provider, lokiProvider) { // from class: X.13HP
            public BaseAdFeedComponent A;
            public C13HQ y;
            public C13HO z;

            @Override // X.AbstractC1673700tXx
            public final boolean LJJLIIIIJ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJL() {
                QArchLiveData<Boolean> qArchLiveData;
                C13HO c13ho = this.z;
                if (c13ho != null && (qArchLiveData = c13ho.d) != null) {
                    qArchLiveData.setValue(Boolean.FALSE);
                }
                this.z = null;
                C13HQ c13hq = this.y;
                if (c13hq != null && c13hq.LIZ()) {
                    this.A = null;
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                Boolean boolValueOf;
                SimilarAdModel similarAdModel;
                SimilarAdFeedComponent similarAdFeedComponentLIZLLL;
                AwemeRawAd awemeRawAdLIZIZ5;
                SimilarAdInfo similarAdInfo4;
                AwemeRawAd awemeRawAdLIZIZ6;
                if (this.y == null) {
                    this.y = CommercializeFeedServiceImpl.LJJJJZI().LJJJ();
                }
                C13HQ c13hq = this.y;
                if (c13hq != null && c13hq.LJ()) {
                    Aweme aweme5 = this.a.getAweme();
                    C13HO c13ho = null;
                    if (aweme5 != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null) {
                        boolValueOf = Boolean.valueOf(awemeRawAdLIZIZ6.getEnableSimilarAd());
                    } else {
                        boolValueOf = null;
                    }
                    Aweme aweme6 = this.a.getAweme();
                    if (aweme6 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme6)) != null && (similarAdInfo4 = awemeRawAdLIZIZ5.getSimilarAdInfo()) != null) {
                        similarAdModel = similarAdInfo4.getSimilarAdModel();
                    } else {
                        similarAdModel = null;
                    }
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || similarAdModel != null) {
                        if (this.A == null) {
                            C13HQ c13hq2 = this.y;
                            if (c13hq2 != null) {
                                similarAdFeedComponentLIZLLL = c13hq2.LIZLLL(this.a);
                            } else {
                                similarAdFeedComponentLIZLLL = null;
                            }
                            this.A = similarAdFeedComponentLIZLLL;
                        }
                        C13HQ c13hq3 = this.y;
                        if (c13hq3 != null) {
                            c13hq3.LIZJ(this.A, this.x.LIZIZ());
                        }
                        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
                        if (viewModelProviderLIZ != null) {
                            c13ho = (C13HO) viewModelProviderLIZ.get(C13HO.class);
                        }
                        this.z = c13ho;
                    }
                }
            }

            @Override // X.AbstractC1673700tXx
            public final void LJJLIIIJ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                C13HQ c13hq = this.y;
                if (c13hq != null) {
                    c13hq.LJI(this.A);
                }
            }

            @Override // X.AbstractC1673700tXx
            public final void LJJLIIIJJI(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                C13HQ c13hq = this.y;
                if (c13hq != null) {
                    c13hq.LIZIZ(this.A, lokiComponent);
                }
            }

            @Override // X.AbstractC1673700tXx
            public final boolean LJJLIIIJJIZ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Map<String, Object> hostData = lokiComponent.LJIIIZ().getHostData();
                if (hostData != null) {
                    return Intrinsics.areEqual(hostData.get("is_similar_ad_full_screen_container"), Boolean.TRUE);
                }
                return false;
            }

            @Override // X.AbstractC1673700tXx
            public final void LJJLIIIJILLIZJL(InterfaceC21510018zv lokiComponent) {
                SimilarAdInfo similarAdInfo4;
                QArchLiveData<Boolean> qArchLiveData;
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                C13HO c13ho = this.z;
                if (c13ho != null && (qArchLiveData = c13ho.d) != null) {
                    qArchLiveData.setValue(Boolean.TRUE);
                }
                AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(this.a.getAweme());
                if (awemeRawAdLIZIZ5 != null && (similarAdInfo4 = awemeRawAdLIZIZ5.getSimilarAdInfo()) != null && similarAdInfo4.isGapN()) {
                    C938320aPr.LIZIZ.LIZJ(50, this.a.getAweme());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider, lokiProvider);
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
            }

            @Override // X.AbstractC1673700tXx
            public final void LJJLI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Intrinsics.checkNotNullParameter(error, "error");
                super.LJJLI(lokiComponent, error);
                C13HQ c13hq = this.y;
                if (c13hq != null) {
                    c13hq.LJII(this.A);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS454S0000000_40 aFLambdaS454S0000000_40, Object obj, Object obj2) {
        SimBitRate bitrate = (SimBitRate) obj;
        BitrateCondition bitrateCondition = (BitrateCondition) obj2;
        Intrinsics.checkNotNullParameter(bitrate, "bitrate");
        if (bitrateCondition == null) {
            return 38;
        }
        if (!bitrateCondition.getEnable()) {
            return 37;
        }
        int i = 2;
        if (!bitrateCondition.getHdrEnable() && (bitrate.getHdrType() == 1 || bitrate.getHdrType() == 2)) {
            return 35;
        }
        int iIsBytevc1 = bitrate.isBytevc1();
        if (iIsBytevc1 != 1) {
            if (iIsBytevc1 != 2) {
                i = 1;
            } else {
                i = 4;
            }
        }
        if ((bitrateCondition.getAllowCodecType() & i) == 0) {
            return 31;
        }
        if (bitrate.getBitRate() > bitrateCondition.getMaxBitrate()) {
            return 32;
        }
        if (bitrate.getFps() > bitrateCondition.getMaxFPS()) {
            return 36;
        }
        if (bitrate.getVideoHeight() > bitrateCondition.getMaxHeight()) {
            return 34;
        }
        if (bitrate.getVideoWidth() > bitrateCondition.getMaxWidth()) {
            return 33;
        }
        return 100;
    }
}
