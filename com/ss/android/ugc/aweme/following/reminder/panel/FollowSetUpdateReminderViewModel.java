package com.ss.android.ugc.aweme.following.reminder.panel;

import X.C029C;
import X.C0HDD;
import X.C10W6;
import X.C1104720ekF;
import X.C2238901CdJ;
import X.C232900oO;
import X.C817760Vvn;
import Y.AConsumerS135S0100000_48;
import android.content.Context;
import android.widget.Toast;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.bean.FollowBellPushResp;
import com.ss.android.ugc.aweme.following.reminder.FollowSetUpdateApi;
import com.ss.android.ugc.aweme.following.reminder.LiveSetUpdateApi;
import com.ss.android.ugc.aweme.following.reminder.bean.LivePushStatusUpdateResp;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function3;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS461S0000000_47;
import kotlin.jvm.internal.AFLambdaS462S0000000_48;
import kotlin.jvm.internal.AFLambdaS499S0000000_47;
import kotlin.jvm.internal.ALambdaS150S0101000_2;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FollowSetUpdateReminderViewModel extends ViewModel {
    public Disposable k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f10226m;
    public boolean n;
    public boolean q;
    public Function0<Unit> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10227t;
    public boolean u;
    public boolean v;
    public final NextLiveData<Boolean> a = new NextLiveData<>();
    public final NextLiveData<Boolean> b = new NextLiveData<>();
    public final NextLiveData<Boolean> c = new NextLiveData<>();
    public final NextLiveData<Integer> d = new NextLiveData<>();
    public final NextLiveData<Integer> e = new NextLiveData<>();
    public final NextLiveData<Integer> f = new NextLiveData<>();
    public final NextLiveData<Integer> g = new NextLiveData<>();
    public final NextLiveData<Integer> h = new NextLiveData<>();
    public final NextLiveData<Integer> i = new NextLiveData<>();
    public final NextLiveData<Integer> j = new NextLiveData<>();
    public String o = "";
    public String p = "";

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable;
        super.onCleared();
        Disposable disposable2 = this.k;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.k) != null) {
            disposable.dispose();
        }
    }

    public static boolean cl1(int i) {
        if (C232900oO.LIZ()) {
            if (i < 2) {
                return true;
            }
            return false;
        }
        if (i == 0) {
            return true;
        }
        return false;
    }

    public final void hl1(boolean z) {
        boolean z2;
        this.v = z;
        NextLiveData<Boolean> nextLiveData = this.b;
        if (this.f10227t && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        nextLiveData.setValue(Boolean.valueOf(z2));
    }

    public final void jl1(boolean z) {
        boolean z2;
        this.u = z;
        NextLiveData<Boolean> nextLiveData = this.a;
        if (this.f10227t && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        nextLiveData.setValue(Boolean.valueOf(z2));
    }

    public final int Zk1(Integer num) {
        if (this.n && num != null && num.intValue() == 2) {
            return 1;
        }
        if (this.n && num != null && num.intValue() == 0) {
            return 3;
        }
        if ((this.n || num == null || num.intValue() != 3) && !this.n && num != null && num.intValue() == 0) {
            return 2;
        }
        return 1;
    }

    public final void il1(boolean z) {
        boolean z2;
        this.f10227t = z;
        NextLiveData<Boolean> nextLiveData = this.a;
        boolean z3 = true;
        if (this.u && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        nextLiveData.setValue(Boolean.valueOf(z2));
        NextLiveData<Boolean> nextLiveData2 = this.b;
        if (!this.v || !z) {
            z3 = false;
        }
        nextLiveData2.setValue(Boolean.valueOf(z3));
        this.c.setValue(Boolean.valueOf(z));
    }

    public final void bl1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Observable observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: X.023L
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<PushSettings> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    PushSettings pushSettingsFetchUserSettings = C2397761Imx.LIZIZ.fetchUserSettings();
                    if (pushSettingsFetchUserSettings != null) {
                        it.onNext(pushSettingsFetchUserSettings);
                        return;
                    }
                    PushSettings pushSettings = new PushSettings();
                    pushSettings.status_code = -1;
                    it.onNext(pushSettings);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.rem1.pa.FollowSetUpdateReminderViewModel$initNotificationStatus$fetchSettings$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    PushSettings pushSettings2 = new PushSettings();
                    pushSettings2.status_code = -1;
                    it.onNext(pushSettings2);
                }
            }
        }).subscribeOn(Schedulers.io());
        FollowSetUpdateApi.LIZ.getClass();
        Observable<FollowBellPushResp> observableOnErrorResumeNext = C1104720ekF.LIZ().getBellPushStatus(this.o).onErrorResumeNext(new ObservableSource() { // from class: X.0mO3
            @Override // io.reactivex.ObservableSource
            public final void subscribe(Observer<? super FollowBellPushResp> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FollowBellPushResp followBellPushResp = new FollowBellPushResp(2, 2);
                followBellPushResp.status_code = -1;
                it.onNext(followBellPushResp);
            }
        });
        this.i.setValue(1);
        this.k = Observable.zip(observableSubscribeOn, observableOnErrorResumeNext, new C2238901CdJ(AFLambdaS462S0000000_48.get$arr$(4))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this, context, 38), 24));
    }

    public final void dl1(Context context) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.q) {
            if (C0HDD.LIZJ(context)) {
                Integer value = this.f.getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                il1(cl1(iIntValue));
                if (this.f10227t && ((this.v || !this.s) && this.u)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, context.getString(R.string.__res_0x7f113237), 0));
                    Function0<Unit> function0 = this.r;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    el1(context, this.r, this.s);
                }
            } else {
                il1(false);
            }
            this.q = false;
            this.s = false;
            this.r = null;
        }
    }

    public final void setUser(User user) {
        Integer value;
        Integer value2;
        Intrinsics.checkNotNullParameter(user, "user");
        String uid = user.getUid();
        String str = "";
        if (uid == null) {
            uid = "";
        }
        this.o = uid;
        this.n = C10W6.LJIIJ(user);
        String secUid = user.getSecUid();
        if (secUid != null) {
            str = secUid;
        }
        this.p = str;
        Integer value3 = this.g.getValue();
        boolean z = true;
        if ((value3 == null || value3.intValue() != 1) && ((this.n || (value2 = this.g.getValue()) == null || value2.intValue() != 2) && (!this.n || (value = this.g.getValue()) == null || value.intValue() != 3))) {
            z = false;
        }
        jl1(z);
    }

    public static Observable al1(int i, String str) {
        final Pair pair;
        if (C232900oO.LIZ() && Intrinsics.areEqual(str, "live_push")) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        pair = new Pair("live_push", Integer.valueOf(i));
                    } else {
                        pair = new Pair("friend_live_push", 1);
                    }
                } else {
                    pair = new Pair("follow_live_push", 1);
                }
            } else {
                pair = new Pair("live_push", Integer.valueOf(i));
            }
        } else {
            pair = new Pair(str, Integer.valueOf(i));
        }
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0236
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<BaseResponse> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                try {
                    BaseResponse pushSettingItem = C2397761Imx.LIZIZ.setPushSettingItem(pair.getFirst(), pair.getSecond().intValue());
                    if (pushSettingItem != null) {
                        emitter.onNext(pushSettingItem);
                        return;
                    }
                    BaseResponse baseResponse = new BaseResponse();
                    baseResponse.status_code = -1;
                    emitter.onNext(baseResponse);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.rem1.pa.FollowSetUpdateReminderViewModel$getUpdateSettingObservable$updateSetting$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    BaseResponse baseResponse2 = new BaseResponse();
                    baseResponse2.status_code = -1;
                    emitter.onNext(baseResponse2);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return RxExtKt.LIZ(observableCreate);
    }

    public final String Yk1(Context context, boolean z) {
        int iIntValue;
        if (context == null) {
            return "";
        }
        boolean zLIZJ = C0HDD.LIZJ(context);
        Integer value = this.f.getValue();
        boolean z2 = false;
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        if (cl1(iIntValue) && this.u && (!z || this.v)) {
            z2 = true;
        }
        if (!zLIZJ) {
            if (!z2) {
                String string = context.getString(R.string.__res_0x7f11321a);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = context.getString(R.string.__res_0x7f11321b);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        String string3 = context.getString(R.string.__res_0x7f113219);
        Intrinsics.checkNotNull(string3);
        return string3;
    }

    public static void fl1(List list, List list2, final List list3) {
        Observable observableAl1;
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        if (size != 1) {
            if (size != 2) {
                Observable observableAl12 = al1(((Number) list2.get(0)).intValue(), (String) list.get(0));
                Observable observableAl13 = al1(((Number) list2.get(1)).intValue(), (String) list.get(1));
                Observable observableAl14 = al1(((Number) list2.get(2)).intValue(), (String) list.get(2));
                final AFLambdaS499S0000000_47 aFLambdaS499S0000000_47 = AFLambdaS499S0000000_47.get$arr$(2);
                observableAl1 = Observable.zip(observableAl12, observableAl13, observableAl14, new Function3(aFLambdaS499S0000000_47) { // from class: X.1CdI
                    public final /* synthetic */ kotlin.jvm.functions.Function3 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS499S0000000_47, "function");
                        this.LIZ = aFLambdaS499S0000000_47;
                    }

                    @Override // io.reactivex.functions.Function3
                    public final /* synthetic */ Object apply(Object obj, Object obj2, Object obj3) {
                        return this.LIZ.invoke(obj, obj2, obj3);
                    }
                });
            } else {
                observableAl1 = Observable.zip(al1(((Number) list2.get(0)).intValue(), (String) list.get(0)), al1(((Number) list2.get(1)).intValue(), (String) list.get(1)), new C2238901CdJ(AFLambdaS461S0000000_47.get$arr$(1)));
            }
        } else {
            observableAl1 = al1(((Number) list2.get(0)).intValue(), (String) list.get(0));
        }
        Intrinsics.checkNotNull(observableAl1);
        RxExtKt.LIZ(observableAl1).subscribe(new AConsumerS135S0100000_48((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderViewModel$openPushSettings$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                if (baseResponse.status_code == 0) {
                    Iterator<Function0<Unit>> it = list3.iterator();
                    while (it.hasNext()) {
                        it.next().invoke();
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(C817760Vvn.LIZ(), "设置失败，请稍后重试", 0));
                }
                return Unit.INSTANCE;
            }
        }, 24));
    }

    public final void el1(Context context, Function0 function0, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C0HDD.LIZJ(context)) {
            this.q = true;
            this.r = function0;
            this.s = z;
            C0HDD.LIZLLL(context);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (C232900oO.LIZ()) {
            Integer value = this.f.getValue();
            if (value != null && value.intValue() == 2) {
                arrayList.add("when_to_push");
                arrayList2.add(1);
                arrayList3.add(new ALambdaS879S0100000_48(this, 152));
            }
        } else {
            Integer value2 = this.f.getValue();
            if (value2 == null || value2.intValue() != 0) {
                arrayList.add("when_to_push");
                arrayList2.add(0);
                arrayList3.add(new ALambdaS879S0100000_48(this, 153));
            }
        }
        if (!this.u) {
            arrayList.add("follow_new_video_push");
            int iZk1 = Zk1(this.g.getValue());
            arrayList2.add(Integer.valueOf(iZk1));
            arrayList3.add(new ALambdaS150S0101000_2(this, iZk1, 2));
        }
        if (!this.v && z) {
            arrayList.add("live_push");
            int iZk12 = Zk1(this.h.getValue());
            arrayList2.add(Integer.valueOf(iZk12));
            arrayList3.add(new ALambdaS150S0101000_2(this, iZk12, 3));
        }
        arrayList3.add(new ALambdaS851S0100000_20(context, 419));
        if (function0 != null) {
            arrayList3.add(function0);
        }
        fl1(arrayList, arrayList2, arrayList3);
    }

    public final void gl1(final int i, final Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            Integer value = this.d.getValue();
            if (value == null || i != value.intValue()) {
                Disposable disposable = this.f10226m;
                if (disposable != null && !disposable.isDisposed()) {
                    return;
                }
                FollowSetUpdateApi.LIZ.getClass();
                this.f10226m = RxExtKt.LIZ(C1104720ekF.LIZ().setBellPushStatus(this.o, String.valueOf(i))).subscribe(new AConsumerS135S0100000_48((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderViewModel$setBellPushStatus$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                        String string;
                        BaseResponse baseResponse2 = baseResponse;
                        if (baseResponse2.status_code == 0) {
                            this.this$0.d.setValue(Integer.valueOf(i));
                            Context context2 = context;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, context2.getString(R.string.__res_0x7f113267), 0));
                        } else {
                            String str = baseResponse2.status_msg;
                            if (str != null && str.length() != 0) {
                                string = baseResponse2.status_msg;
                            } else {
                                string = context.getString(R.string.__res_0x7f113266);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, string, 0));
                        }
                        return Unit.INSTANCE;
                    }
                }, 24), new AConsumerS135S0100000_48((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderViewModel$setBellPushStatus$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        String string;
                        Throwable th2 = th;
                        if (th2 instanceof ApiServerException) {
                            ApiServerException apiServerException = (ApiServerException) th2;
                            if (apiServerException.getErrorCode() == 3002169) {
                                this.this$0.j.setValue(0);
                            } else {
                                String errorMsg = apiServerException.getErrorMsg();
                                if (errorMsg != null && errorMsg.length() != 0) {
                                    string = apiServerException.getErrorMsg();
                                } else {
                                    string = context.getString(R.string.__res_0x7f113266);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, string, 0));
                            }
                        } else {
                            Context context2 = context;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, context2.getString(R.string.__res_0x7f113266), 0));
                        }
                        return Unit.INSTANCE;
                    }
                }, 24));
                return;
            }
            return;
        }
        Integer value2 = this.e.getValue();
        if (value2 == null || i != value2.intValue()) {
            Disposable disposable2 = this.l;
            if (disposable2 != null && !disposable2.isDisposed()) {
                return;
            }
            LiveSetUpdateApi.LIZ.getClass();
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            LiveOuterService.LLLLLLIL().LLL().getClass();
            sb.append(Live.getLiveDomain());
            Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(LiveSetUpdateApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            this.l = RxExtKt.LIZ(((LiveSetUpdateApi) objCreate).setLiveBellPushStatus(Long.parseLong(this.o), this.p, String.valueOf(i))).subscribe(new AConsumerS135S0100000_48((Function1) new Function1<LivePushStatusUpdateResp, Unit>() { // from class: com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderViewModel$setBellPushStatus$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LivePushStatusUpdateResp livePushStatusUpdateResp) {
                    Integer numLIZ;
                    C029C c029cLJJLIIIJLJLI = livePushStatusUpdateResp.LJJLIIIJLJLI();
                    if (c029cLJJLIIIJLJLI != null && (numLIZ = c029cLJJLIIIJLJLI.LIZ()) != null && numLIZ.intValue() == 0) {
                        this.this$0.e.setValue(Integer.valueOf(i));
                        Context context2 = context;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, context2.getString(R.string.__res_0x7f117086), 0));
                    }
                    return Unit.INSTANCE;
                }
            }, 24), new AConsumerS135S0100000_48((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderViewModel$setBellPushStatus$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    if ((th2 instanceof ApiServerException) && ((ApiException) th2).getErrorCode() == 20010) {
                        this.this$0.j.setValue(1);
                    } else {
                        Context context2 = context;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, context2.getString(R.string.__res_0x7f113266), 0));
                    }
                    return Unit.INSTANCE;
                }
            }, 24));
        }
    }

    public final void kl1(Context context, int i, int i2, int i3) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z3 = false;
        if (C0HDD.LIZJ(context) && cl1(i)) {
            z = true;
        } else {
            z = false;
        }
        il1(z);
        if (i2 != 1 && (this.n ? i2 != 3 : i2 != 2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        jl1(z2);
        if (i3 != 0) {
            z3 = true;
        }
        hl1(z3);
        this.f.setValue(Integer.valueOf(i));
        this.g.setValue(Integer.valueOf(i2));
        this.h.setValue(Integer.valueOf(i3));
    }
}
