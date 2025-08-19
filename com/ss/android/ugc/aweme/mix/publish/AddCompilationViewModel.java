package com.ss.android.ugc.aweme.mix.publish;

import X.C090Q;
import X.C1700060uET;
import X.C20840716aA;
import Y.AActionS601S0100000_42;
import Y.AConsumerS92S0100000_4;
import android.app.Activity;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.api.MixDetailApi;
import com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow;
import com.ss.android.ugc.aweme.mix.model.MixItemMoveResponse;
import com.ss.android.ugc.aweme.mix.publish.ui.CollectionListViewHolder;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AddCompilationViewModel extends ViewModel {
    public boolean b;
    public boolean c;
    public MixStruct e;
    public CollectionListViewHolder f;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(396));
    public final CompositeDisposable d = new CompositeDisposable();
    public final CompilationCollectionListFlow g = new CompilationCollectionListFlow(this);
    public final NextLiveData<Unit> h = new NextLiveData<>();
    public final NextLiveData<Boolean> i = new NextLiveData<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.e = null;
        this.f = null;
        CompilationCollectionListFlow compilationCollectionListFlow = this.g;
        compilationCollectionListFlow.reset();
        compilationCollectionListFlow.y = 0L;
        this.d.dispose();
    }

    public final void Zk1(String mixId, final Function1<Object, Unit> callback) {
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.b) {
            return;
        }
        this.b = true;
        this.d.add(((MixDetailApi) this.a.getValue()).deleteMix(mixId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnTerminate(new AActionS601S0100000_42(this, 5)).subscribe(new Consumer() { // from class: X.01c6
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                callback.invoke(obj);
            }
        }, new AConsumerS92S0100000_4((Function1) AFLambdaS354S0000000_2.get$arr$(152), 26)));
    }

    public final void Yk1(final C1700060uET c1700060uET, final Aweme currAweme, final String itemId, final String targetMixId, final int i, final String enterFrom) {
        Intrinsics.checkNotNullParameter(currAweme, "currAweme");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(targetMixId, "targetMixId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (this.c) {
            return;
        }
        this.c = true;
        this.d.add(((MixDetailApi) this.a.getValue()).addOrMoveMix(itemId, targetMixId, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnTerminate(new AActionS601S0100000_42(this, 4)).subscribe(new AConsumerS92S0100000_4((Function1) new Function1<MixItemMoveResponse, Unit>() { // from class: com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel$requestAddOrMoveMix$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MixItemMoveResponse mixItemMoveResponse) {
                String str;
                String str2;
                String str3;
                MixItemMoveResponse mixItemMoveResponse2 = mixItemMoveResponse;
                if (mixItemMoveResponse2.status_code == 0 && mixItemMoveResponse2.LJJLIIIJLJLI() != null) {
                    MixStruct mixStructLJJLIIIJLJLI = mixItemMoveResponse2.LJJLIIIJLJLI();
                    if (mixStructLJJLIIIJLJLI != null) {
                        C1700060uET c1700060uET2 = c1700060uET;
                        Aweme aweme = currAweme;
                        int i2 = i;
                        String str4 = itemId;
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            if (i2 == 0) {
                                str3 = "加入合集成功";
                            } else {
                                str3 = "修改合集成功";
                            }
                            DuxToast.showText(currentActivity, str3);
                        }
                        if (c1700060uET2 != null) {
                            c1700060uET2.c.postValue(new C090Q(mixStructLJJLIIIJLJLI, str4));
                        }
                        aweme.setMixInfo(mixStructLJJLIIIJLJLI);
                        AwemeService.LJIJI().LLIIIZ(aweme);
                    }
                    AddCompilationViewModel addCompilationViewModel = this.this$0;
                    Aweme aweme2 = currAweme;
                    String str5 = itemId;
                    String str6 = targetMixId;
                    String str7 = enterFrom;
                    addCompilationViewModel.getClass();
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    if (aweme2.isVr()) {
                        str2 = "2";
                    } else if (aweme2.isMultiImage()) {
                        str2 = "3";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Intrinsics.checkNotNull(curUserId);
                    linkedHashMap.put("user_id", curUserId);
                    linkedHashMap.put("group_id", str5);
                    linkedHashMap.put("compilation_id", str6);
                    linkedHashMap.put("enter_from", str7);
                    linkedHashMap.put("enter_method", "add_compilation");
                    linkedHashMap.put("count", ProfileManager.VERSION);
                    linkedHashMap.put("group_type", str2);
                    linkedHashMap.put("create_type", "build");
                    linkedHashMap.put("previous_page", str7);
                    linkedHashMap.put("count", ProfileManager.VERSION);
                    C20840716aA.LIZ(linkedHashMap);
                } else {
                    Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity2 != null) {
                        if (i == 0) {
                            str = "加入合集失败";
                        } else {
                            str = "修改合集失败";
                        }
                        DuxToast.showText(currentActivity2, str);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 26), new AConsumerS92S0100000_4((Function1) AFLambdaS354S0000000_2.get$arr$(151), 26)));
    }
}
