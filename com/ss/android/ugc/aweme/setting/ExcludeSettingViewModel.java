package com.ss.android.ugc.aweme.setting;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ExcludeSettingViewModel extends ViewModel {
    public final MutableLiveData<List<User>> excludeUserListLiveData = new MutableLiveData<>();
    public final List<User> mCachedUserList = new ArrayList();
    public final CompositeDisposable mCompositeDisposable = new CompositeDisposable();

    public final MutableLiveData<List<User>> getExcludeUserListLiveData() {
        return this.excludeUserListLiveData;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.mCompositeDisposable.dispose();
    }

    public final void getExcludeUser(String str) {
        if (!CollectionUtils.isEmpty(this.mCachedUserList)) {
            this.excludeUserListLiveData.setValue(this.mCachedUserList);
        }
        Observable<ExcludeUserResponse> excludeUserList = PublishPermissionApiManager.INSTANCE.getExcludeUserList(0, str);
        final Function1<ExcludeUserResponse, Unit> function1 = new Function1<ExcludeUserResponse, Unit>() { // from class: com.ss.android.ugc.aweme.setting.ExcludeSettingViewModel$getExcludeUser$disposable$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExcludeUserResponse excludeUserResponse) {
                ExcludeUserResponse excludeUserResponse2 = excludeUserResponse;
                if (excludeUserResponse2.status_code == 0) {
                    List<User> excludeUserList2 = excludeUserResponse2.getExcludeUserList();
                    if (excludeUserList2 != null) {
                        ExcludeSettingViewModel excludeSettingViewModel = this.this$0;
                        excludeSettingViewModel.mCachedUserList.addAll(excludeUserList2);
                        excludeSettingViewModel.getExcludeUserListLiveData().setValue(excludeUserList2);
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("code: ");
                    sb.append(excludeUserResponse2.status_code);
                    sb.append(", msg: ");
                    sb.append(excludeUserResponse2.status_msg);
                    CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        };
        Consumer<? super ExcludeUserResponse> consumer = new Consumer(function1) { // from class: com.ss.android.ugc.aweme.setting.ExcludeSettingViewModel$sam$io_reactivex_functions_Consumer$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.function = function1;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.function.invoke(obj);
            }
        };
        final ExcludeSettingViewModel$getExcludeUser$disposable$2 excludeSettingViewModel$getExcludeUser$disposable$2 = (ExcludeSettingViewModel$getExcludeUser$disposable$2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.setting.ExcludeSettingViewModel$getExcludeUser$disposable$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                CrashlyticsWrapper.logException(th);
                return Unit.INSTANCE;
            }
        };
        this.mCompositeDisposable.add(excludeUserList.subscribe(consumer, new Consumer(excludeSettingViewModel$getExcludeUser$disposable$2) { // from class: com.ss.android.ugc.aweme.setting.ExcludeSettingViewModel$sam$io_reactivex_functions_Consumer$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(excludeSettingViewModel$getExcludeUser$disposable$2, "function");
                this.function = excludeSettingViewModel$getExcludeUser$disposable$2;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.function.invoke(obj);
            }
        }));
    }
}
