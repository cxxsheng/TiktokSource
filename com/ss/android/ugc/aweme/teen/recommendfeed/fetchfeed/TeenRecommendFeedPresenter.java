package com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed;

import X.AbstractC1307960k23;
import X.C0XUE;
import X.C1304530jwW;
import X.C1304540jwX;
import X.C1304550jwY;
import X.C1304650jwi;
import X.C1305620jyH;
import X.InterfaceC1304690jwm;
import Y.AConsumerS115S0100000_28;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.guide.TeenModeEnterOptService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.model.TeenChannel;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.utils.SubscribeGuideHelper;
import com.ss.android.ugc.aweme.teen.homepage.api.channel.TeenFeedChannelSelectActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenAgeScopeInfo;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.recommendfeed.TeenRecommendPreCacheManager;
import com.ss.android.ugc.aweme.teen.recommendfeed.api.IRecommendFeedService;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenRecommendFeedPresenter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS11S0120000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS97S0110000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class TeenRecommendFeedPresenter implements InterfaceC1304690jwm {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public String LIZLLL;
    public final Lazy LJ;
    public Disposable LJFF;
    public boolean LJI;
    public boolean LJII;
    public final C1304550jwY LJIIIIZZ;
    public int LJIIIZ;

    public final MainPageDataViewModel LJFF() {
        return (MainPageDataViewModel) this.LJ.getValue();
    }

    public final C1304540jwX LJI() {
        return (C1304540jwX) this.LIZIZ.getValue();
    }

    public final C1304650jwi LJII() {
        return (C1304650jwi) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1304690jwm
    public final void onDestroy() {
        C1305620jyH.LIZIZ.removeTeenAccountChangeListener(this.LJIIIIZZ);
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final String LJ() {
        MutableLiveData<TeenChannel> selectChannel;
        TeenChannel value;
        String channelId;
        TeenFeedChannelSelectActivityVM teenFeedChannelSelectActivityVM = (TeenFeedChannelSelectActivityVM) this.LIZJ.getValue();
        if (teenFeedChannelSelectActivityVM == null || (selectChannel = teenFeedChannelSelectActivityVM.getSelectChannel()) == null || (value = selectChannel.getValue()) == null || (channelId = value.getChannelId()) == null) {
            return "";
        }
        return channelId;
    }

    @Override // X.InterfaceC1304690jwm
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1305620jyH.LIZIZ.addTeenAccountChangeListener(this.LJIIIIZZ);
    }

    public static void LJIIIIZZ(boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_feed_cache_hit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenRecommendFeedPresenter", "com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenRecommendFeedPresenter", "mobFeedCacheHit", "(Z)V", "0");
    }

    public final void LJIIIZ(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        this.LJI = z;
        TeenFeedChannelSelectActivityVM teenFeedChannelSelectActivityVM = (TeenFeedChannelSelectActivityVM) this.LIZJ.getValue();
        if (teenFeedChannelSelectActivityVM != null && (mutableLiveData = teenFeedChannelSelectActivityVM.b) != null) {
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0jwY] */
    public TeenRecommendFeedPresenter(TeenAmeBaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(fragment, 860));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(fragment, 859));
        this.LIZJ = C0XUE.LIZJ(TeenFeedChannelSelectActivityVM.class, new ALambdaS859S0100000_28(fragment, 857));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(fragment, 858));
        this.LJIIIIZZ = new AbstractC1307960k23() { // from class: X.0jwY
            @Override // X.AbstractC1307960k23
            public final void LIZ(TeenUserSelf oldUserSelf, TeenUserSelf newUserSelf) {
                Integer numValueOf;
                TeenAgeScopeInfo ageScopeInfo;
                Intrinsics.checkNotNullParameter(oldUserSelf, "oldUserSelf");
                Intrinsics.checkNotNullParameter(newUserSelf, "newUserSelf");
                TeenRecommendFeedPresenter teenRecommendFeedPresenter = this.LIZ;
                if (!teenRecommendFeedPresenter.LJI && !teenRecommendFeedPresenter.LJII) {
                    if (oldUserSelf.getAge() == newUserSelf.getAge() || newUserSelf.getAge() < 0) {
                        TeenAgeScopeInfo ageScopeInfo2 = oldUserSelf.getAgeScopeInfo();
                        Integer numValueOf2 = null;
                        if (ageScopeInfo2 != null) {
                            numValueOf = Integer.valueOf(ageScopeInfo2.getAgeScope());
                        } else {
                            numValueOf = null;
                        }
                        TeenAgeScopeInfo ageScopeInfo3 = newUserSelf.getAgeScopeInfo();
                        if (ageScopeInfo3 != null) {
                            numValueOf2 = Integer.valueOf(ageScopeInfo3.getAgeScope());
                        }
                        if (Intrinsics.areEqual(numValueOf, numValueOf2) || (ageScopeInfo = newUserSelf.getAgeScopeInfo()) == null || ageScopeInfo.getAgeScope() <= 0) {
                            return;
                        }
                    }
                    this.LIZ.LJII().p = true;
                    this.LIZ.LJII().o.setValue(Unit.INSTANCE);
                }
            }
        };
        this.LJIIIZ = 1;
    }

    @Override // X.InterfaceC1304690jwm
    public final void LIZJ(boolean z) {
        List<Aweme> listLIZIZ;
        MainPageDataViewModel mainPageDataViewModelLJFF;
        C1304530jwW c1304530jwW;
        MainPageDataViewModel mainPageDataViewModelLJFF2;
        MutableLiveData<Aweme> feedConsumeContent;
        MutableLiveData<Aweme> currentAweme;
        IRecommendFeedService iRecommendFeedService = (IRecommendFeedService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IRecommendFeedService.class));
        String str = null;
        if (iRecommendFeedService != null) {
            listLIZIZ = iRecommendFeedService.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        Lazy lazy = TeenRecommendPreCacheManager.LIZ;
        TeenRecommendPreCacheManager.LIZJ = true;
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            LJIIIIZZ(true);
            LIZLLL(listLIZIZ, true);
            LJII().a.setValue(listLIZIZ);
            LJII().d.setValue(0);
            MainPageDataViewModel mainPageDataViewModelLJFF3 = LJFF();
            if ((mainPageDataViewModelLJFF3 == null || (currentAweme = mainPageDataViewModelLJFF3.getCurrentAweme()) == null || currentAweme.getValue() == null) && (mainPageDataViewModelLJFF = LJFF()) != null) {
                mainPageDataViewModelLJFF.setCurrentAweme(listLIZIZ.get(0));
            }
            if (!z && (mainPageDataViewModelLJFF2 = LJFF()) != null && (feedConsumeContent = mainPageDataViewModelLJFF2.getFeedConsumeContent()) != null) {
                feedConsumeContent.setValue(listLIZIZ.get(0));
            }
            LJIIIZ(true);
            TeenFeedApi.LIZ.getClass();
            boolean z2 = TeenFeedApi.LIZIZ;
            int i = 1 ^ (z2 ? 1 : 0);
            TeenFeedApi.LIZIZ = false;
            C1304540jwX c1304540jwXLJI = LJI();
            if (c1304540jwXLJI != null && (c1304530jwW = c1304540jwXLJI.a) != null) {
                str = c1304530jwW.LIZ;
            }
            this.LJFF = TeenRecommendPreCacheManager.LIZLLL(i, str, new ALambdaS912S0100000_28(this, 546), z2, z);
            return;
        }
        LJIIIIZZ(false);
        LIZ(z, false);
    }

    @Override // X.InterfaceC1304690jwm
    public final void loadMore(boolean z) {
        Integer numValueOf;
        TeenAgeScopeInfo ageScopeInfo;
        if (!this.LJII && !this.LJI) {
            this.LJII = true;
            C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
            Pair<Integer, String> genderAndBirthday = c1305620jyH.getGenderAndBirthday();
            int currentAgeScope = TeenModeEnterOptService.INSTANCE.getCurrentAgeScope();
            Integer numValueOf2 = null;
            if (currentAgeScope <= 0) {
                TeenUserSelf curUser = c1305620jyH.getCurUser();
                if (curUser != null && (ageScopeInfo = curUser.getAgeScopeInfo()) != null) {
                    currentAgeScope = ageScopeInfo.getAgeScope();
                    numValueOf = Integer.valueOf(currentAgeScope);
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = Integer.valueOf(currentAgeScope);
            }
            if (c1305620jyH.getAge() > 0) {
                numValueOf2 = Integer.valueOf(c1305620jyH.getAge());
            }
            TeenFeedApi teenFeedApi = TeenFeedApi.LIZ;
            int iIntValue = genderAndBirthday.getFirst().intValue();
            String second = genderAndBirthday.getSecond();
            String strLJ = LJ();
            teenFeedApi.getClass();
            this.LJFF = TeenFeedApi.LIZ(2, iIntValue, second, "", strLJ, false, numValueOf, numValueOf2, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS97S0110000_28(this, false, 6), 119), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 544), 119));
        }
    }

    public final void LIZLLL(List<? extends Aweme> list, boolean z) {
        if (z) {
            this.LJIIIZ = 1;
        } else {
            this.LJIIIZ++;
        }
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((Aweme) it.next()).appendMobParam("req_cnt", String.valueOf(this.LJIIIZ));
            }
        }
    }

    @Override // X.InterfaceC1304690jwm
    public final void LIZ(boolean z, boolean z2) {
        String str;
        Integer numValueOf;
        TeenAgeScopeInfo ageScopeInfo;
        C1304530jwW c1304530jwW;
        if (!(!Intrinsics.areEqual(this.LIZLLL, LJ())) && this.LJI) {
            return;
        }
        LJIIIZ(true);
        Disposable disposable = this.LJFF;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.LJII = false;
        LJII().e.setValue(0);
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        Pair<Integer, String> genderAndBirthday = c1305620jyH.getGenderAndBirthday();
        C1304540jwX c1304540jwXLJI = LJI();
        Integer numValueOf2 = null;
        if (c1304540jwXLJI != null && (c1304530jwW = c1304540jwXLJI.a) != null) {
            str = c1304530jwW.LIZ;
        } else {
            str = null;
        }
        TeenFeedApi.LIZ.getClass();
        boolean z3 = TeenFeedApi.LIZIZ;
        this.LIZLLL = LJ();
        int i = !TeenFeedApi.LIZIZ ? 1 : 0;
        TeenFeedApi.LIZIZ = false;
        int currentAgeScope = TeenModeEnterOptService.INSTANCE.getCurrentAgeScope();
        if (currentAgeScope <= 0) {
            TeenUserSelf curUser = c1305620jyH.getCurUser();
            if (curUser != null && (ageScopeInfo = curUser.getAgeScopeInfo()) != null) {
                currentAgeScope = ageScopeInfo.getAgeScope();
                numValueOf = Integer.valueOf(currentAgeScope);
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = Integer.valueOf(currentAgeScope);
        }
        if (c1305620jyH.getAge() > 0) {
            numValueOf2 = Integer.valueOf(c1305620jyH.getAge());
        }
        this.LJFF = TeenFeedApi.LIZ(i, genderAndBirthday.getFirst().intValue(), genderAndBirthday.getSecond(), str, LJ(), z3, numValueOf, numValueOf2, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS11S0120000_28(this, z2, z, 1), 119), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 545), 119));
    }

    @Override // X.InterfaceC1304690jwm
    public final void LIZIZ(String uid, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        List<Aweme> value = LJII().a.getValue();
        if (value != null) {
            for (Aweme aweme : value) {
                if (Intrinsics.areEqual(aweme.getAuthorUid(), uid)) {
                    if (z) {
                        User author = aweme.getAuthor();
                        if (author != null) {
                            author.setMinorSubscribeStatus(1);
                        }
                    } else {
                        User author2 = aweme.getAuthor();
                        if (author2 != null) {
                            author2.setMinorSubscribeStatus(0);
                        }
                    }
                    if (z2) {
                        User author3 = aweme.getAuthor();
                        if (author3 != null) {
                            author3.setMinorBlockStatus(1);
                        }
                    } else {
                        User author4 = aweme.getAuthor();
                        if (author4 != null) {
                            author4.setMinorBlockStatus(0);
                        }
                    }
                }
            }
        }
        if (z) {
            SubscribeGuideHelper.LIZJ = false;
            Keva.getRepo("teen_subscribe_guide_repo").storeBoolean("teen_subscribe_guide_key", false);
        }
    }
}
