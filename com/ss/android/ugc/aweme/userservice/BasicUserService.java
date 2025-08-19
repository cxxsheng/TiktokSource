package com.ss.android.ugc.aweme.userservice;

import X.C19342210f3;
import X.C19342310f4;
import X.C19342410f5;
import X.C329110CoU;
import X.C346030Dag;
import X.InterfaceC19339910eg;
import Y.AConsumerS125S0100000_38;
import android.text.TextUtils;
import com.bytedance.jedi.model.ext.cache.guava.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compliance.api.event.TeenageModeChangeEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.BasicUserHelper;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class BasicUserService implements InterfaceC19339910eg {
    public static final BasicUserService LIZ;
    public static final C346030Dag LIZIZ;
    public static final Lazy LIZJ;
    public static Disposable LIZLLL;

    public static C329110CoU LIZJ() {
        return (C329110CoU) LIZJ.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Dag] */
    static {
        BasicUserService basicUserService = new BasicUserService();
        LIZ = basicUserService;
        LIZIZ = new LruCache<String, C19342310f4>() { // from class: X.0Dag
        };
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(740));
        EventBusWrapper.register(basicUserService);
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.10fD
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "BasicUserService";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    if (i == 1 || i == 3 || i == 2) {
                        BasicUserService basicUserService2 = BasicUserService.LIZ;
                        Disposable disposable = BasicUserService.LIZLLL;
                        if (disposable != null && !disposable.isDisposed()) {
                            disposable.dispose();
                        }
                        BasicUserService.LIZIZ.clear();
                        BasicUserService.LIZJ().clear();
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC19339910eg
    public final C19342310f4 LIZ(String str) {
        if (str == null) {
            return null;
        }
        C346030Dag c346030Dag = LIZIZ;
        c346030Dag.getClass();
        return c346030Dag.getActual(str);
    }

    public final String LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        C329110CoU c329110CoULIZJ = LIZJ();
        c329110CoULIZJ.getClass();
        return c329110CoULIZJ.getActual(str);
    }

    @Subscribe
    public final void onTeenageEvent(TeenageModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Disposable disposable = LIZLLL;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        LIZIZ.clear();
        LIZJ().clear();
    }

    public final void LIZLLL(String str, String remarkName) {
        Intrinsics.checkNotNullParameter(remarkName, "remarkName");
        if (str == null) {
            return;
        }
        LIZJ().put(str, remarkName);
    }

    public final void LJ(final SyncConfig config, final List<User> userList) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(userList, "userList");
        LIZLLL = Observable.create(new ObservableOnSubscribe() { // from class: X.10fC
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<Function0<Unit>>> it) {
                C19342210f3<String> c19342210f3;
                Intrinsics.checkNotNullParameter(it, "it");
                ArrayList arrayList = new ArrayList();
                List<User> list = userList;
                SyncConfig syncConfig = config;
                for (User user : list) {
                    if (TextUtils.equals(AccountProxyService.get().userService().getCurUserId(), user.getUid())) {
                        BasicUserService basicUserService = BasicUserService.LIZ;
                    } else {
                        C19342310f4 c19342310f4LIZ = BasicUserService.LIZ.LIZ(user.getUid());
                        String str = "";
                        if (c19342310f4LIZ != null) {
                            C19342410f5 c19342410f5LIZIZ = BasicUserHelper.LIZIZ(syncConfig, c19342310f4LIZ, user);
                            arrayList.addAll(c19342410f5LIZIZ.LIZIZ);
                            C19342310f4 c19342310f4 = c19342410f5LIZIZ.LIZ;
                            C346030Dag c346030Dag = BasicUserService.LIZIZ;
                            String uid = user.getUid();
                            if (uid == null) {
                                uid = "";
                            }
                            c346030Dag.put(uid, c19342310f4);
                            if (c19342310f4 != null && (c19342210f3 = c19342310f4.LJII) != null && c19342210f3.LIZ != null) {
                                C329110CoU c329110CoULIZJ = BasicUserService.LIZJ();
                                String uid2 = user.getUid();
                                if (uid2 != null) {
                                    str = uid2;
                                }
                                c329110CoULIZJ.put(str, c19342310f4.LJII.LIZ);
                            } else {
                                C329110CoU c329110CoULIZJ2 = BasicUserService.LIZJ();
                                String uid3 = user.getUid();
                                if (uid3 == null) {
                                    uid3 = "";
                                }
                                c329110CoULIZJ2.put(uid3, "");
                            }
                        } else {
                            C19342310f4 c19342310f4LIZ2 = BasicUserHelper.LIZ(syncConfig, user);
                            C346030Dag c346030Dag2 = BasicUserService.LIZIZ;
                            String uid4 = user.getUid();
                            if (uid4 == null) {
                                uid4 = "";
                            }
                            c346030Dag2.put(uid4, c19342310f4LIZ2);
                            C19342210f3<String> c19342210f32 = c19342310f4LIZ2.LJII;
                            if (c19342210f32 != null && c19342210f32.LIZ != null) {
                                C329110CoU c329110CoULIZJ3 = BasicUserService.LIZJ();
                                String uid5 = user.getUid();
                                if (uid5 != null) {
                                    str = uid5;
                                }
                                c329110CoULIZJ3.put(str, c19342310f4LIZ2.LJII.LIZ);
                            } else {
                                C329110CoU c329110CoULIZJ4 = BasicUserService.LIZJ();
                                String uid6 = user.getUid();
                                if (uid6 == null) {
                                    uid6 = "";
                                }
                                c329110CoULIZJ4.put(uid6, "");
                            }
                        }
                    }
                }
                it.onNext(arrayList);
                it.onComplete();
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38(new Function1<List<? extends Function0<? extends Unit>>, Unit>() { // from class: com.ss.android.ugc.aweme.userservice.BasicUserService$syncUserListToBasicUser$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends Function0<? extends Unit>> list) {
                List<? extends Function0<? extends Unit>> list2 = list;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("actions size = ");
                sb.append(list2.size());
                StringBuilderCache.release(sb);
                Intrinsics.checkNotNull(list2);
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                return Unit.INSTANCE;
            }
        }, 148));
    }

    public final void LJFF(SyncConfig config, User user) {
        C19342210f3<String> c19342210f3;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(user, "user");
        if (TextUtils.equals(AccountProxyService.get().userService().getCurUserId(), user.getUid()) || user.getUid() == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        C19342310f4 c19342310f4LIZ = LIZ(user.getUid());
        String str = "";
        if (c19342310f4LIZ != null) {
            C19342410f5 c19342410f5LIZIZ = BasicUserHelper.LIZIZ(config, c19342310f4LIZ, user);
            arrayList.addAll(c19342410f5LIZIZ.LIZIZ);
            C19342310f4 c19342310f4 = c19342410f5LIZIZ.LIZ;
            C346030Dag c346030Dag = LIZIZ;
            String uid = user.getUid();
            Intrinsics.checkNotNull(uid);
            c346030Dag.put(uid, c19342310f4);
            if (c19342310f4 != null && (c19342210f3 = c19342310f4.LJII) != null && c19342210f3.LIZ != null) {
                C329110CoU c329110CoULIZJ = LIZJ();
                String uid2 = user.getUid();
                if (uid2 != null) {
                    str = uid2;
                }
                c329110CoULIZJ.put(str, c19342310f4.LJII.LIZ);
            } else {
                C329110CoU c329110CoULIZJ2 = LIZJ();
                String uid3 = user.getUid();
                if (uid3 == null) {
                    uid3 = "";
                }
                c329110CoULIZJ2.put(uid3, "");
            }
        } else {
            C19342310f4 c19342310f4LIZ2 = BasicUserHelper.LIZ(config, user);
            C346030Dag c346030Dag2 = LIZIZ;
            String uid4 = user.getUid();
            Intrinsics.checkNotNull(uid4);
            c346030Dag2.put(uid4, c19342310f4LIZ2);
            C19342210f3<String> c19342210f32 = c19342310f4LIZ2.LJII;
            if (c19342210f32 != null && c19342210f32.LIZ != null) {
                C329110CoU c329110CoULIZJ3 = LIZJ();
                String uid5 = user.getUid();
                if (uid5 != null) {
                    str = uid5;
                }
                c329110CoULIZJ3.put(str, c19342310f4LIZ2.LJII.LIZ);
            } else {
                C329110CoU c329110CoULIZJ4 = LIZJ();
                String uid6 = user.getUid();
                if (uid6 == null) {
                    uid6 = "";
                }
                c329110CoULIZJ4.put(uid6, "");
            }
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.01Pa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
            }
        });
    }
}
