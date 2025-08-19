package com.ss.android.ugc.aweme.socialnotice.quick.vm;

import X.AbstractC1758430vkc;
import X.C0LRA;
import X.C14G8;
import X.C1758410vka;
import X.C194880116d;
import X.C194881116e;
import X.C2240861CgT;
import X.C2241071Cgo;
import X.C2241081Cgp;
import X.C2241091Cgq;
import X.C2241111Cgs;
import X.C2241141Cgv;
import X.C2241171Cgy;
import X.C2241181Cgz;
import X.C2241191Ch0;
import X.C2241431ChO;
import X.C2242301Cin;
import X.C280560AsN;
import X.InterfaceC2241031Cgk;
import X.InterfaceC2241131Cgu;
import X.RunnableC2241161Cgx;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.bean.VoteNotice;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeConsistencyGroupMonitorExp;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeContentVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeRootVM;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.QuickExtensionKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS28S0001000_13;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class NoticeContentVM extends BaseNoticeVM<AbstractC1758430vkc> {
    public boolean e;
    public IUserActiveViewModel f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 202));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 203));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 204));
    public final Map<Integer, Integer> j = new LinkedHashMap();
    public final Map<Integer, InterfaceC2241131Cgu<? extends C14G8>> k = new LinkedHashMap();
    public final C2241191Ch0 l = new InterfaceC2241031Cgk() { // from class: X.1Ch0
        @Override // X.InterfaceC2241031Cgk
        public final void LIZJ(boolean z) throws JSONException {
            MutableLiveData<?> mutableLiveData;
            MutableLiveData<?> mutableLiveDataPutIfAbsent;
            BaseNoticeVM baseNoticeVM;
            MutableLiveData<?> mutableLiveData2;
            MutableLiveData<?> mutableLiveDataPutIfAbsent2;
            NoticeContentVM noticeContentVM = this.LIZ;
            C2241241Ch5 c2241241Ch5 = new C2241241Ch5();
            String qualifiedName = Reflection.getOrCreateKotlinClass(C2241241Ch5.class).getQualifiedName();
            if (qualifiedName != null) {
                ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = noticeContentVM.Zk1();
                MutableLiveData<?> mutableLiveData3 = concurrentHashMapZk1.get(qualifiedName);
                if (mutableLiveData3 == null && (mutableLiveDataPutIfAbsent2 = concurrentHashMapZk1.putIfAbsent(qualifiedName, (mutableLiveData3 = new MutableLiveData<>()))) != null) {
                    mutableLiveData3 = mutableLiveDataPutIfAbsent2;
                }
                if ((mutableLiveData3 instanceof MutableLiveData) && (mutableLiveData2 = mutableLiveData3) != null) {
                    C280560AsN.LIZIZ(mutableLiveData2, c2241241Ch5);
                }
            }
            NoticeContentVM noticeContentVM2 = this.LIZ;
            noticeContentVM2.e = true;
            noticeContentVM2.j.put(Integer.valueOf(C2241431ChO.LJ(noticeContentVM2.c)), Integer.valueOf(C2241221Ch3.LIZ(C2241431ChO.LJ(noticeContentVM2.c))));
            NoticeRootVM noticeRootVM = (NoticeRootVM) noticeContentVM2.h.getValue();
            if (noticeRootVM != null) {
                noticeRootVM.fl1();
            }
            if (noticeContentVM2.fl1() && z && (baseNoticeVM = (BaseNoticeVM) noticeContentVM2.g.getValue()) != null) {
                baseNoticeVM.setState(new ALambdaS28S0001000_13(0, 6));
            }
            if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                int iLJ = C2241431ChO.LJ(noticeContentVM2.c);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("request_group", iLJ);
                    C157Y.LIZIZ(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.int22", "lint9grreli", "org/json/JSONException", ProfileManager.VERSION);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("interactive_group_request_notice_list", jSONObject, "com.ss.android.ugc.aweme.socialnotice.utils.InteractiveGroupValueLogger", "com.ss.android.ugc.aweme.socialnotice.utils.InteractiveGroupValueLogger", "logInteractiveGroupRequestList", "(I)V", "0");
                CrashlyticsWrapper.log(4, "Interactive_group", "notice list requestGroup " + iLJ);
                return;
            }
            if (!noticeContentVM2.fl1()) {
                Object obj = new Object() { // from class: X.1Ch7
                };
                String qualifiedName2 = Reflection.getOrCreateKotlinClass(C2241261Ch7.class).getQualifiedName();
                if (qualifiedName2 != null) {
                    ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk12 = noticeContentVM2.Zk1();
                    MutableLiveData<?> mutableLiveData4 = concurrentHashMapZk12.get(qualifiedName2);
                    if (mutableLiveData4 == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk12.putIfAbsent(qualifiedName2, (mutableLiveData4 = new MutableLiveData<>()))) != null) {
                        mutableLiveData4 = mutableLiveDataPutIfAbsent;
                    }
                    if ((mutableLiveData4 instanceof MutableLiveData) && (mutableLiveData = mutableLiveData4) != null) {
                        C280560AsN.LIZIZ(mutableLiveData, obj);
                    }
                }
            }
        }

        @Override // X.InterfaceC2241031Cgk
        public final void LIZIZ(Throwable throwable, int i, C2240991Cgg<? extends C14G8> payLoads) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Intrinsics.checkNotNullParameter(payLoads, "payLoads");
            boolean z = true;
            if (i == 1) {
                this.LIZ.e = false;
            }
            NoticeContentVM noticeContentVM = this.LIZ;
            if (i != 1) {
                z = false;
            }
            C1758420vkb c1758420vkb = new C1758420vkb(throwable, z);
            noticeContentVM.getClass();
            C280560AsN.LIZIZ((MutableLiveData) noticeContentVM.a.getValue(), c1758420vkb);
            InterfaceC2241131Cgu<? extends C14G8> interfaceC2241131CguGl1 = this.LIZ.gl1();
            if (interfaceC2241131CguGl1 != null) {
                boolValueOf = Boolean.valueOf(interfaceC2241131CguGl1.LIZLLL());
            } else {
                boolValueOf = null;
            }
            C2241281Ch9.LIZ(payLoads, i, false, boolValueOf);
        }

        @Override // X.InterfaceC2241031Cgk
        public final void LIZ(List<? extends BaseNotice> list, int i, boolean z, C2240991Cgg<? extends C14G8> payLoads) {
            boolean z2;
            MutableLiveData<?> mutableLiveData;
            MutableLiveData<?> mutableLiveDataPutIfAbsent;
            C2241511ChW c2241511ChW;
            String str;
            String str2;
            C2241511ChW c2241511ChW2;
            MutableLiveData<?> mutableLiveData2;
            MutableLiveData<?> mutableLiveDataPutIfAbsent2;
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(payLoads, "payLoads");
            T t2 = payLoads.LIZ;
            if (i == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (t2 instanceof NoticeResponse) {
                if (!Intrinsics.areEqual(payLoads.LIZIZ, "type_cache")) {
                    NoticeContentVM noticeContentVM = this.LIZ;
                    NoticeResponse noticeResponse = (NoticeResponse) t2;
                    C2241271Ch8 c2241271Ch8 = new C2241271Ch8(noticeResponse, z2);
                    String qualifiedName = Reflection.getOrCreateKotlinClass(C2241271Ch8.class).getQualifiedName();
                    if (qualifiedName != null) {
                        ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = noticeContentVM.Zk1();
                        MutableLiveData<?> mutableLiveData3 = concurrentHashMapZk1.get(qualifiedName);
                        if (mutableLiveData3 == null && (mutableLiveDataPutIfAbsent2 = concurrentHashMapZk1.putIfAbsent(qualifiedName, (mutableLiveData3 = new MutableLiveData<>()))) != null) {
                            mutableLiveData3 = mutableLiveDataPutIfAbsent2;
                        }
                        if ((mutableLiveData3 instanceof MutableLiveData) && (mutableLiveData2 = mutableLiveData3) != null) {
                            C280560AsN.LIZIZ(mutableLiveData2, c2241271Ch8);
                        }
                    }
                    NoticeContentVM noticeContentVM2 = this.LIZ;
                    C2241141Cgv c2241141Cgv = noticeContentVM2.c;
                    if (c2241141Cgv != null && (c2241511ChW = c2241141Cgv.a) != null && (str = c2241511ChW.LIZLLL) != null && str.length() != 0 && (str2 = noticeResponse.deleteNoticeToast) != null && str2.length() != 0) {
                        QuickExtensionKt.LIZIZ(noticeContentVM2.al1(), noticeResponse.deleteNoticeToast);
                        C2241141Cgv c2241141Cgv2 = noticeContentVM2.c;
                        if (c2241141Cgv2 != null && (c2241511ChW2 = c2241141Cgv2.a) != null) {
                            c2241511ChW2.LIZLLL = null;
                        }
                        BaseNotice baseNotice = (BaseNotice) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                        if (baseNotice != null) {
                            C158Z.LIZIZ.LJIILLIIL(C2241431ChO.LJ(noticeContentVM2.c), baseNotice);
                        }
                    }
                } else {
                    NoticeContentVM noticeContentVM3 = this.LIZ;
                    C2241231Ch4 c2241231Ch4 = new C2241231Ch4((NoticeResponse) t2);
                    String qualifiedName2 = Reflection.getOrCreateKotlinClass(C2241231Ch4.class).getQualifiedName();
                    if (qualifiedName2 != null) {
                        ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk12 = noticeContentVM3.Zk1();
                        MutableLiveData<?> mutableLiveData4 = concurrentHashMapZk12.get(qualifiedName2);
                        if (mutableLiveData4 == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk12.putIfAbsent(qualifiedName2, (mutableLiveData4 = new MutableLiveData<>()))) != null) {
                            mutableLiveData4 = mutableLiveDataPutIfAbsent;
                        }
                        if ((mutableLiveData4 instanceof MutableLiveData) && (mutableLiveData = mutableLiveData4) != null) {
                            C280560AsN.LIZIZ(mutableLiveData, c2241231Ch4);
                        }
                    }
                }
            }
            C2241201Ch1 c2241201Ch1 = new C2241201Ch1(z2, list, z, payLoads);
            NoticeContentVM noticeContentVM4 = this.LIZ;
            noticeContentVM4.getClass();
            C280560AsN.LIZIZ((MutableLiveData) noticeContentVM4.a.getValue(), c2241201Ch1);
            C2241281Ch9.LIZ(payLoads, i, true, Boolean.FALSE);
            if (C2241211Ch2.LIZ(c2241201Ch1)) {
                NoticeContentVM noticeContentVM5 = this.LIZ;
                noticeContentVM5.e = false;
                Lazy lazy = NoticeConstantsHelper.LIZ;
                if (!NoticeConstantsHelper.LJIIL(C2241431ChO.LJ(noticeContentVM5.c))) {
                    NoticeManager.LJ().maybeSyncLatestSessionWithRefreshList(c2241201Ch1.LIZIZ, C2241431ChO.LJ(noticeContentVM5.c), false, null);
                }
                noticeContentVM5.il1(c2241201Ch1.LIZIZ);
                return;
            }
            if (!(!Intrinsics.areEqual(c2241201Ch1.LIZLLL.LIZIZ, "type_cache")) || c2241201Ch1.LIZ) {
                return;
            }
            NoticeContentVM noticeContentVM6 = this.LIZ;
            noticeContentVM6.getClass();
            noticeContentVM6.il1(c2241201Ch1.LIZIZ);
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final FpsMonitor f12722m = FpsMonitorFactory.Companion.create("notice_fps_fragment");
    public final RunnableC2241161Cgx n = new Runnable() { // from class: X.1Cgx
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.f12722m.stop();
        }
    };

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final C0LRA dl1() {
        return new C1758410vka(0);
    }

    public final boolean fl1() {
        List<BaseNotice> listLIZJ;
        InterfaceC2241131Cgu<? extends C14G8> interfaceC2241131CguGl1 = gl1();
        if (interfaceC2241131CguGl1 != null && (listLIZJ = interfaceC2241131CguGl1.LIZJ()) != null && !listLIZJ.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void clearData() {
        MutableLiveData<?> mutableLiveData;
        MutableLiveData<?> mutableLiveDataPutIfAbsent;
        InterfaceC2241131Cgu<? extends C14G8> interfaceC2241131CguGl1 = gl1();
        if (interfaceC2241131CguGl1 != null) {
            interfaceC2241131CguGl1.clear();
        }
        Object obj = new Object() { // from class: X.1Cgy
        };
        String qualifiedName = Reflection.getOrCreateKotlinClass(C2241171Cgy.class).getQualifiedName();
        if (qualifiedName != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = Zk1();
            MutableLiveData<?> mutableLiveData2 = concurrentHashMapZk1.get(qualifiedName);
            if (mutableLiveData2 == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk1.putIfAbsent(qualifiedName, (mutableLiveData2 = new MutableLiveData<>()))) != null) {
                mutableLiveData2 = mutableLiveDataPutIfAbsent;
            }
            if ((mutableLiveData2 instanceof MutableLiveData) && (mutableLiveData = mutableLiveData2) != null) {
                C280560AsN.LIZIZ(mutableLiveData, obj);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        IUserActiveViewModel iUserActiveViewModel = this.f;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
        for (InterfaceC2241131Cgu interfaceC2241131Cgu : ((LinkedHashMap) this.k).values()) {
            if (interfaceC2241131Cgu != null) {
                interfaceC2241131Cgu.unBind();
            }
        }
    }

    public final InterfaceC2241131Cgu<? extends C14G8> gl1() {
        Map<Integer, InterfaceC2241131Cgu<? extends C14G8>> map = this.k;
        Integer numValueOf = Integer.valueOf(C2241431ChO.LJ(this.c));
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object c2241071Cgo = linkedHashMap.get(numValueOf);
        if (c2241071Cgo == null) {
            C2241141Cgv c2241141Cgv = this.c;
            if (c2241141Cgv == null) {
                c2241071Cgo = null;
            } else {
                int iLJ = C2241431ChO.LJ(c2241141Cgv);
                Lazy lazy = NoticeConstantsHelper.LIZ;
                if (iLJ == -101) {
                    c2241071Cgo = new C2241091Cgq(this.l, c2241141Cgv);
                } else if (C2241431ChO.LJ(c2241141Cgv) == -102) {
                    c2241071Cgo = new C2241111Cgs(this.l, c2241141Cgv);
                } else if (C2241431ChO.LIZ(c2241141Cgv) == 66) {
                    c2241071Cgo = new C2241081Cgp(this.l, c2241141Cgv);
                } else {
                    c2241071Cgo = new C2241071Cgo(this.l, c2241141Cgv);
                }
            }
            linkedHashMap.put(numValueOf, c2241071Cgo);
        }
        return (InterfaceC2241131Cgu) c2241071Cgo;
    }

    public static String hl1(BaseNotice baseNotice) {
        User user;
        User user2;
        User user3;
        User user4;
        User user5;
        User user6;
        User user7;
        if (baseNotice == null) {
            return null;
        }
        if (baseNotice.getDiggNotice() != null) {
            DiggNotice diggNotice = baseNotice.getDiggNotice();
            if (diggNotice == null || (user7 = diggNotice.getUser()) == null) {
                return null;
            }
            return user7.getSecUid();
        }
        if (baseNotice.getAtMe() != null) {
            AtMe atMe = baseNotice.getAtMe();
            if (atMe == null || (user6 = atMe.getUser()) == null) {
                return null;
            }
            return user6.getSecUid();
        }
        if (baseNotice.getCommentNotice() != null) {
            CommentNotice commentNotice = baseNotice.getCommentNotice();
            if (commentNotice == null || (user5 = commentNotice.getUser()) == null) {
                return null;
            }
            return user5.getSecUid();
        }
        if (baseNotice.getVoteNotice() != null) {
            VoteNotice voteNotice = baseNotice.getVoteNotice();
            if (voteNotice == null || (user4 = voteNotice.getUser()) == null) {
                return null;
            }
            return user4.getSecUid();
        }
        if (baseNotice.getFollowNotice() != null) {
            FollowNotice followNotice = baseNotice.getFollowNotice();
            if (followNotice == null || (user3 = followNotice.getUser()) == null) {
                return null;
            }
            return user3.getSecUid();
        }
        if (baseNotice.getViewNotice() != null) {
            VoteNotice voteNotice2 = baseNotice.getVoteNotice();
            if (voteNotice2 == null || (user2 = voteNotice2.getUser()) == null) {
                return null;
            }
            return user2.getSecUid();
        }
        C2240861CgT c2240861CgT = baseNotice.visitorNoticeStruct;
        if (c2240861CgT != null) {
            User user8 = c2240861CgT.h;
            if (user8 == null) {
                return null;
            }
            return user8.getSecUid();
        }
        C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
        if (c2242301Cin == null || (user = c2242301Cin.getUser()) == null) {
            return null;
        }
        return user.getSecUid();
    }

    public final void il1(List<? extends BaseNotice> list) {
        Activity activityActivityNullable;
        IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("light_interaction_reverse_receiver");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String strHl1 = hl1((BaseNotice) it.next());
            if (strHl1 != null) {
                arrayList.add(strHl1);
            }
        }
        experimentService.LJJLIIIJ(listListOf, CollectionsKt___CollectionsKt.toList(arrayList));
        if (this.f == null) {
            IImUserActiveService userActiveStatusService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService();
            QContext qContextAl1 = al1();
            Activity activity = null;
            if (qContextAl1 != null) {
                activityActivityNullable = qContextAl1.activityNullable();
            } else {
                activityActivityNullable = null;
            }
            if (activityActivityNullable instanceof Context) {
                activity = activityActivityNullable;
            }
            this.f = userActiveStatusService.LIZJ(activity, UserActiveFetchScene.SOCIAL_HEARTBEAT);
        }
        IUserActiveViewModel iUserActiveViewModel = this.f;
        if (iUserActiveViewModel != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(hl1((BaseNotice) it2.next()));
            }
            iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.filterNotNull(arrayList2)), UserActiveFetchScene.SOCIAL_HEARTBEAT, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final void el1(QContext qContext, C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        EventBusWrapper.post(new C2241181Cgz());
        if (NoticeConsistencyGroupMonitorExp.LIZ()) {
            C194881116e c194881116e = C194880116d.LIZJ.get(Integer.valueOf(C2241431ChO.LIZ(nContext)));
            if (c194881116e != null) {
                c194881116e.LIZ(C2241431ChO.LJ(nContext));
            }
        }
        InterfaceC2241131Cgu<? extends C14G8> interfaceC2241131CguGl1 = gl1();
        if (interfaceC2241131CguGl1 != null) {
            interfaceC2241131CguGl1.LIZ(true);
        }
    }
}
