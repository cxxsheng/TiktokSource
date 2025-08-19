package com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel;

import X.C1316330kFY;
import X.C23568095f;
import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.commonpanel.CommonPanelApi;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ExcludePermissionViewModel extends ViewModel {
    public final MutableLiveData<List<User>> a;
    public final MutableLiveData b;
    public List<User> c;
    public final CompositeDisposable d;
    public final List<User> e;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.d.dispose();
    }

    public ExcludePermissionViewModel(PermissionPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        MutableLiveData<List<User>> mutableLiveData = new MutableLiveData<>(params.getExcludeUserList());
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        this.c = CollectionsKt___CollectionsKt.toMutableList((Collection) params.getExcludeUserList());
        this.d = new CompositeDisposable();
        this.e = new ArrayList();
    }

    public final void Yk1(List<? extends User> list) {
        List<User> arrayList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newList-");
        sb.append(list);
        C23568095f.LIZ("EPermissionVM", StringBuilderCache.release(sb));
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        this.c = arrayList;
        this.a.setValue(arrayList);
    }

    public final void getExcludeUser(String str) {
        if (!CollectionUtils.isEmpty(this.e)) {
            Yk1(this.e);
            return;
        }
        CommonPanelApi.LIZ.getClass();
        this.d.add(C1316330kFY.LIZ().getExcludeUserList(0, str).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 331), 87), new AConsumerS115S0100000_28((Function1) AFLambdaS356S0000000_4.get$arr$(524), 87)));
    }
}
