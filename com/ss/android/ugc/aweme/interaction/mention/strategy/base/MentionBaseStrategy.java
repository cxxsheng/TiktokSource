package com.ss.android.ugc.aweme.interaction.mention.strategy.base;

import X.C0G0D;
import X.C2243941ClR;
import X.C2244041Clb;
import X.InterfaceC2244081Clf;
import X.InterfaceC2244091Clg;
import Y.AFunctionS479S0100000_48;
import android.text.TextUtils;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.friends.model.RecentFriendModel;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS172S1100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class MentionBaseStrategy implements InterfaceC2244081Clf {
    public final String LIZ;
    public final long LIZIZ;
    public final TimeUnit LIZJ;
    public InterfaceC2244091Clg LIZLLL;
    public final C2243941ClR LJ;
    public List<? extends SummonFriendItem> LJFF;
    public boolean LJI;
    public int LJII;

    @Override // X.InterfaceC2244081Clf
    public final void LIZIZ(InterfaceC2244091Clg callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZLLL = callback;
    }

    public final RecentFriendModel LJFF(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        ALog.e("MentionStrategyTag", t2.toString());
        if ((t2 instanceof NetworkNotAvailabeException) || (t2 instanceof TimeoutException)) {
            this.LJII = 1;
        }
        return new RecentFriendModel();
    }

    public MentionBaseStrategy(String discoverFrom) {
        Intrinsics.checkNotNullParameter(discoverFrom, "discoverFrom");
        this.LIZ = discoverFrom;
        this.LIZIZ = 10L;
        this.LIZJ = TimeUnit.SECONDS;
        this.LJ = new C2243941ClR();
        this.LJFF = new ArrayList();
    }

    public static SummonFriendList LJ(List recentFriendModels) {
        List<SummonFriendItem> recentlyAtItems;
        String uid;
        String uid2;
        Intrinsics.checkNotNullParameter(recentFriendModels, "recentFriendModels");
        SummonFriendList summonFriendList = new SummonFriendList(new ArrayList(), 0L, false, "");
        Iterator it = recentFriendModels.iterator();
        while (it.hasNext()) {
            RecentFriendModel recentFriendModel = (RecentFriendModel) it.next();
            if (recentFriendModel != null) {
                List<User> users = recentFriendModel.getUsers();
                if (users != null) {
                    for (User user : users) {
                        if (!TextUtils.isEmpty(user.getUid())) {
                            List listLIZIZ = C0G0D.LIZIZ(summonFriendList.getItems());
                            if (!(listLIZIZ instanceof Collection) || !listLIZIZ.isEmpty()) {
                                Iterator it2 = listLIZIZ.iterator();
                                while (it2.hasNext()) {
                                    User user2 = ((SummonFriendItem) it2.next()).getUser();
                                    if (user2 != null) {
                                        uid2 = user2.getUid();
                                    } else {
                                        uid2 = null;
                                    }
                                    if (Intrinsics.areEqual(uid2, user.getUid())) {
                                        break;
                                    }
                                }
                            }
                            SummonFriendItem summonFriendItem = new SummonFriendItem();
                            summonFriendItem.setUser(user);
                            List<SummonFriendItem> items = summonFriendList.getItems();
                            if (items != null) {
                                items.add(summonFriendItem);
                            }
                        }
                    }
                }
                List<User> recentlyAtUsers = recentFriendModel.getRecentlyAtUsers();
                if (recentlyAtUsers != null) {
                    for (User user3 : recentlyAtUsers) {
                        if (!TextUtils.isEmpty(user3.getUid()) && (recentlyAtItems = summonFriendList.getRecentlyAtItems()) != null) {
                            if (!(recentlyAtItems instanceof Collection) || !recentlyAtItems.isEmpty()) {
                                Iterator<T> it3 = recentlyAtItems.iterator();
                                while (it3.hasNext()) {
                                    User user4 = ((SummonFriendItem) it3.next()).getUser();
                                    if (user4 != null) {
                                        uid = user4.getUid();
                                    } else {
                                        uid = null;
                                    }
                                    if (Intrinsics.areEqual(uid, user3.getUid())) {
                                        break;
                                    }
                                }
                            }
                            SummonFriendItem summonFriendItem2 = new SummonFriendItem();
                            summonFriendItem2.setUser(user3);
                            List<SummonFriendItem> recentlyAtItems2 = summonFriendList.getRecentlyAtItems();
                            if (recentlyAtItems2 != null) {
                                recentlyAtItems2.add(summonFriendItem2);
                            }
                        }
                    }
                }
            }
        }
        List<SummonFriendItem> recentlyAtItems3 = summonFriendList.getRecentlyAtItems();
        if (recentlyAtItems3 != null && recentlyAtItems3.size() <= 1) {
            summonFriendList.setRecentlyAtItems(null);
        }
        return summonFriendList;
    }

    public final SummonFriendList LJI(String keyword, Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        ALog.e("MentionStrategyTag", t2.toString());
        if ((t2 instanceof NetworkNotAvailabeException) || (t2 instanceof TimeoutException)) {
            this.LJII = 1;
        }
        return new SummonFriendList(new ArrayList(), 0L, false, keyword);
    }

    public final void LIZLLL(String keyword, SummonFriendList summonFriendList) {
        List<SummonFriendItem> items;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        boolean z = true;
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            InterfaceC2244091Clg interfaceC2244091Clg = this.LIZLLL;
            if (interfaceC2244091Clg != null) {
                interfaceC2244091Clg.LJ(1, keyword, true);
                return;
            }
            return;
        }
        Observable observableObserveOn = this.LJ.LIZ(keyword, summonFriendList, this.LIZ).onErrorReturn(new AFunctionS479S0100000_48((Function1) new ALambdaS172S1100000_48(this, keyword, 16), 12)).timeout(this.LIZIZ, this.LIZJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        if (summonFriendList == null || (items = summonFriendList.getItems()) == null || !(!items.isEmpty())) {
            z = false;
        }
        observableObserveOn.subscribe(new C2244041Clb(this, keyword, z, "mention_sug_api"));
    }
}
