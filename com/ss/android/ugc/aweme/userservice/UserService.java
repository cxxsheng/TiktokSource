package com.ss.android.ugc.aweme.userservice;

import X.C08CP;
import X.C08CQ;
import X.C1024740cfF;
import X.C1050920dLT;
import X.C10W7;
import X.C1383900m0X;
import X.C19312810aJ;
import X.C19339210eZ;
import X.C19339510ec;
import X.C19339610ed;
import X.C19339810ef;
import X.C19340010eh;
import X.C19340310ek;
import X.C2046607tF;
import X.C2396831IlS;
import X.C285080Azf;
import X.C556160Lkp;
import X.C845903Cc;
import X.C928630aAE;
import X.C953303hI;
import X.C960900b0H;
import X.C964150b5W;
import Y.AObjectS141S0100000_1;
import Y.AObjectS166S0100000_29;
import Y.AObjectS175S0100000_38;
import com.GlobalProxyLancet;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.CommitRemarkNameResponse;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.UserService;
import com.ss.android.ugc.aweme.userservice.api.BlockUserResponse;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.api.RemoveFollowerModel;
import com.ss.android.ugc.aweme.userservice.bean.FollowDetailInfo;
import com.ss.android.ugc.aweme.userservice.jedi.repository.UserRepository;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UserService implements IUserService {
    public static volatile UserService LJIJ;
    public final UserRepository LIZ;
    public final C19339810ef LIZIZ;
    public final Map<Observer<C10W7>, C285080Azf<Observer<C10W7>>> LIZJ;
    public final Map<Observer<FollowStatus>, C285080Azf<Observer<FollowStatus>>> LIZLLL;
    public final Map<Observer<User>, C285080Azf<Observer<User>>> LJ;
    public final Map<Observer<User>, C285080Azf<Observer<User>>> LJFF;
    public final Map<Observer<User>, C285080Azf<Observer<User>>> LJI;
    public final Map<Observer<C19312810aJ>, C285080Azf<Observer<C19312810aJ>>> LJII;
    public final Map<Observer<C1383900m0X>, C285080Azf<Observer<C1383900m0X>>> LJIIIIZZ;
    public final Map<Observer<C1050920dLT>, C285080Azf<Observer<C1050920dLT>>> LJIIIZ;
    public final Map<Observer<C960900b0H>, C285080Azf<Observer<C960900b0H>>> LJIIJ;
    public final Map<Observer<C964150b5W>, C285080Azf<Observer<C964150b5W>>> LJIIJJI;
    public final Map<Observer<C1024740cfF>, C285080Azf<Observer<C1024740cfF>>> LJIIL;
    public final Map<Observer<C19340010eh>, C285080Azf<Observer<C19340010eh>>> LJIILIIL;
    public final Map<Observer<C2046607tF>, C285080Azf<Observer<C2046607tF>>> LJIILJJIL;
    public final Map<Observer<C953303hI>, C285080Azf<Observer<C953303hI>>> LJIILL;
    public final Map<Observer<C845903Cc>, C285080Azf<Observer<C845903Cc>>> LJIILLIIL;
    public final Map<Observer<C845903Cc>, C285080Azf<Observer<C845903Cc>>> LJIIZILJ;

    public static UserService LJJLIIIJILLIZJL() {
        if (LJIJ == null) {
            synchronized (UserService.class) {
                if (LJIJ == null) {
                    LJIJ = new UserService();
                }
            }
        }
        return LJIJ;
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJJJ() {
        BasicUserService basicUserService = BasicUserService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJJLL() {
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final C19339810ef LJJLI() {
        return this.LIZIZ;
    }

    public static IUserService LJJLIIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserService.class, false);
        if (serviceFromMap != null) {
            return (IUserService) serviceFromMap;
        }
        return LJJLIIIJILLIZJL();
    }

    public UserService() {
        C19339610ed.LIZ.getClass();
        this.LIZ = C19339610ed.LIZIZ;
        BasicUserService basicUserService = BasicUserService.LIZ;
        this.LIZIZ = new C19339810ef();
        new HashMap();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = new LinkedHashMap();
        this.LJIIJ = new LinkedHashMap();
        this.LJIIJJI = new LinkedHashMap();
        this.LJIIL = new LinkedHashMap();
        this.LJIILIIL = new LinkedHashMap();
        this.LJIILJJIL = new LinkedHashMap();
        this.LJIILL = new LinkedHashMap();
        this.LJIILLIIL = new LinkedHashMap();
        this.LJIIZILJ = new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LIZ(Observer<User> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJI(listener, this.LJFF);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LIZIZ(Observer<FollowStatus> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJI(listener, this.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJI(Observer<C1050920dLT> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJI(listener, this.LJIIIZ);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJIILJJIL(Observer<C10W7> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJI(listener, this.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJIILL(Observer<C1024740cfF> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJI(listener, this.LJIIL);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJIILLIIL(Observer<C964150b5W> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJI(listener, this.LJIIJJI);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJIL(AObjectS141S0100000_1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJI(listener, this.LJIILLIIL);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJIJIIJIL(AObjectS175S0100000_38 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJI(listener, this.LJ);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJJIZL(Observer<C953303hI> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJI(listener, this.LJIILL);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final Observable<CommitRemarkNameResponse> LJJJJLI(C19340310ek params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LJJIFFI(params);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJLL(Observer<C19312810aJ> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJI(listener, this.LJII);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LIZJ(Observer<C1050920dLT> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIJI(C08CP.LIZ(AFLambdaS360S0000000_8.get$arr$(341)), listener);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJIIIIZZ(AObjectS141S0100000_1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(C08CP.LIZ(AFLambdaS360S0000000_8.get$arr$(341)), listener, this.LJIILLIIL);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJIIIZ(Observer<C10W7> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJIIJ(C08CP.LIZ(AFLambdaS360S0000000_8.get$arr$(341)), listener);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final BlockUserResponse LJIILIIL(C19339210eZ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C19339610ed.LIZ.getClass();
        return C19339610ed.LIZIZ.LJJ(params);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJI(Observer<C953303hI> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(C08CP.LIZ(AFLambdaS360S0000000_8.get$arr$(341)), listener, this.LJIILL);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJIII(Observer<FollowStatus> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJJ(C08CP.LIZ(AFLambdaS360S0000000_8.get$arr$(341)), listener);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJIJLIJ(Observer<User> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJIZ(C08CP.LIZ(AFLambdaS360S0000000_8.get$arr$(341)), listener);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJIL(Observer<User> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJJJI(C08CP.LIZ(AFLambdaS360S0000000_8.get$arr$(341)), listener);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJJZI(Observer<C19312810aJ> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIIZILJ(C08CP.LIZ(AFLambdaS360S0000000_8.get$arr$(341)), listener);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final FollowStatus LJJIIZI(C19339510ec followRequestInfo) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(followRequestInfo, "followRequestInfo");
        FollowStatus followStatus = CommonFollowApi.LIZ.face2FaceFollow(followRequestInfo.LIZ, followRequestInfo.LIZIZ, followRequestInfo.LIZJ, -1, followRequestInfo.LIZLLL, followRequestInfo.LJ.booleanValue(), followRequestInfo.LJFF.intValue()).get();
        followStatus.setUserId(followRequestInfo.LIZ);
        C2396831IlS.LIZIZ.LJFF().LIZJ(followStatus);
        return followStatus;
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJJ(C2046607tF model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Iterator it = ((LinkedHashMap) this.LJIILJJIL).entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(model);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LIZLLL(C1024740cfF model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Map<Observer<C1024740cfF>, C285080Azf<Observer<C1024740cfF>>> map = this.LJIIL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, model.LIZ)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(model);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJIJJ(C19340010eh model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Map<Observer<C19340010eh>, C285080Azf<Observer<C19340010eh>>> map = this.LJIILIIL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, model.LIZ)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(model);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJIJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Map<Observer<User>, C285080Azf<Observer<User>>> map = this.LJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, user.getUid())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(user);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJ(C19312810aJ status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Map<Observer<C19312810aJ>, C285080Azf<Observer<C19312810aJ>>> map = this.LJII;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, status.LIZ)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(status);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJIFFI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Map<Observer<User>, C285080Azf<Observer<User>>> map = this.LJFF;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, user.getUid())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(user);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJII(FollowStatus followStatus) {
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        Map<Observer<FollowStatus>, C285080Azf<Observer<FollowStatus>>> map = this.LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, followStatus.getUserId())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(followStatus);
        }
        if (followStatus.getFollowStatus() == 0) {
            LJIIL(new C953303hI(followStatus.getUserId(), 0, followStatus.getFollowFromAction()));
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJIIJZLJL(C1383900m0X model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Map<Observer<C1383900m0X>, C285080Azf<Observer<C1383900m0X>>> map = this.LJIIIIZZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, model.LIZ)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(model);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJIIZ(C845903Cc model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Map<Observer<C845903Cc>, C285080Azf<Observer<C845903Cc>>> map = this.LJIILLIIL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, model.LIZ)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(model);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJIJ(C964150b5W model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Map<Observer<C964150b5W>, C285080Azf<Observer<C964150b5W>>> map = this.LJIIJJI;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, model.LIZ)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(model);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJIJIIJI(C960900b0H model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Map<Observer<C960900b0H>, C285080Azf<Observer<C960900b0H>>> map = this.LJIIJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, model.LIZ)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(model);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJJJL(C845903Cc model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Map<Observer<C845903Cc>, C285080Azf<Observer<C845903Cc>>> map = this.LJIIZILJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, model.LIZ)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(model);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJJL(C10W7 user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Map<Observer<C10W7>, C285080Azf<Observer<C10W7>>> map = this.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, user.LIZ)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(user);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJLIIL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Map<Observer<User>, C285080Azf<Observer<User>>> map = this.LJI;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, user.getUid())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(user);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJZ(C1050920dLT newV) {
        Intrinsics.checkNotNullParameter(newV, "newV");
        Map<Observer<C1050920dLT>, C285080Azf<Observer<C1050920dLT>>> map = this.LJIIIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, newV.LIZ)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(newV);
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJIIL(final C953303hI model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            Map<Observer<C953303hI>, C285080Azf<Observer<C953303hI>>> map = this.LJIILL;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (LJJLIIIIJ(((C285080Azf) entry.getValue()).b, model.LIZ)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(model);
            }
        } else {
            Worker.postMain(new Runnable() { // from class: X.10eb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Map<Observer<C953303hI>, C285080Azf<Observer<C953303hI>>> map2 = this.a.LJIILL;
                    C953303hI c953303hI = model;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry2 : ((LinkedHashMap) map2).entrySet()) {
                        if (UserService.LJJLIIIIJ(((C285080Azf) entry2.getValue()).b, c953303hI.LIZ)) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    C953303hI c953303hI2 = model;
                    Iterator it2 = linkedHashMap2.entrySet().iterator();
                    while (it2.hasNext()) {
                        ((androidx.lifecycle.Observer) ((Map.Entry) it2.next()).getKey()).onChanged(c953303hI2);
                    }
                }
            });
        }
        if (model.LIZIZ == 1) {
            LJIJJ(new C19340010eh(-1, model.LIZ, "special_follow", false));
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJ(C08CQ config, Observer<User> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LJI);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJFF(C08CQ config, Observer<C964150b5W> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LJIIJJI);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJII(C08CQ config, Observer<C1024740cfF> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LJIIL);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJIIJ(C08CQ config, Observer<C845903Cc> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LJIIZILJ);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJIIZILJ(C08CQ config, Observer<C19312810aJ> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LJII);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJIJ(int i, User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LJJJLZIJ(i, user);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJIJI(C08CQ config, Observer<C1050920dLT> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LJIIIZ);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJIIJ(C08CQ config, Observer<C10W7> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJIL(C08CQ config, Observer<C845903Cc> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LJIILLIIL);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJIZ(C08CQ config, Observer<User> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LJFF);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJ(C08CQ config, Observer<FollowStatus> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJI(C08CQ config, Observer<C953303hI> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LJIILL);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJJI(C08CQ config, Observer<User> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LJ);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJJZ(C08CQ config, AObjectS166S0100000_29 listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LJIIIIZZ);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJJLZIJ(int i, User user) {
        if (user == null) {
            return;
        }
        EventBusWrapper.post(new C928630aAE(i, user));
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final void LJJL(C08CQ config, Observer<C19340010eh> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJLIIIJJIZ(config, listener, this.LJIILIIL);
    }

    public static boolean LJJLIIIIJ(C08CQ c08cq, String str) {
        if (!ArraysKt___ArraysKt.contains(c08cq.LIZIZ, C556160Lkp.LIZIZ) && !ArraysKt___ArraysKt.contains(c08cq.LIZIZ, str)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final Observable<RemoveFollowerModel> LJIIJJI(String uid, String secUserId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        return this.LIZ.LJJII(uid, secUserId);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final Observable<RemoveFollowerModel> removeHtsFollower(String uid, String secUserId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        this.LIZ.getClass();
        return UserRepository.LJJIII(uid, secUserId);
    }

    public static void LJJLIIIJJI(final Object obj, final Map map) {
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            CrashlyticsWrapper.log(" UserService", "[UserService] unregister user service not in main thread");
            Worker.postMain(new Runnable() { // from class: X.07vD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    map.remove(obj);
                }
            });
        } else {
            map.remove(obj);
        }
    }

    public static void LJJLIIIJJIZ(final C08CQ c08cq, final Object obj, final Map map) {
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            CrashlyticsWrapper.log(" UserService", "[UserService] register user service not in main thread");
            Worker.postMain(new Runnable() { // from class: X.0Azg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Map<Object, C285080Azf<Object>> map2 = map;
                    Object obj2 = obj;
                    map2.put(obj2, new C285080Azf<>(c08cq, obj2, map2));
                }
            });
        } else {
            map.put(obj, new C285080Azf(c08cq, obj, map));
        }
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final FollowStatus LJJIJIL(int i, int i2, String id, String secUserId, String str, int i3, int i4, String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        return this.LIZ.LJJI(id, secUserId, i, i2, i3, str, i4, str2, "", 0, -1, null, 0, 0, false, null);
    }

    @Override // com.ss.android.ugc.aweme.userservice.api.IUserService
    public final FollowStatus LJJIJL(String id, String secUserId, int i, int i2, int i3, String str, int i4, String str2, String str3, int i5, int i6, FollowDetailInfo followDetailInfo, int i7, int i8, boolean z, String str4) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        return this.LIZ.LJJI(id, secUserId, i, i2, i3, str, i4, str2, str3, i5, i6, followDetailInfo, i7, i8, z, str4);
    }
}
