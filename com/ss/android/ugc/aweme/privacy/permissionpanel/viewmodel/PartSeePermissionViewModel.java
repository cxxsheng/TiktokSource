package com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel;

import X.C1316340kFZ;
import X.C23568095f;
import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PartSeePermissionViewModel extends ViewModel {
    public final PermissionPanelParams a;
    public final MutableLiveData<List<User>> b;
    public final MutableLiveData c;
    public List<User> d;
    public final MutableLiveData<Integer> e;
    public final MutableLiveData f;

    public final void Yk1() {
        if (this.a.getNeedRequestPartSee()) {
            C1316340kFZ.LIZ(this.a.getAwemeId()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 332), 88), new AConsumerS115S0100000_28((Function1) AFLambdaS365S0000000_12.get$arr$(605), 88));
        }
    }

    public PartSeePermissionViewModel(PermissionPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        MutableLiveData<List<User>> mutableLiveData = new MutableLiveData<>(params.getPartSeeUserList());
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        this.d = CollectionsKt___CollectionsKt.toMutableList((Collection) params.getPartSeeUserList());
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>(-1);
        this.e = mutableLiveData2;
        this.f = mutableLiveData2;
    }

    public final void Zk1(List<? extends User> list) {
        List<User> arrayList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePartSeeUserList newList-");
        sb.append(list);
        C23568095f.LIZ("PSPermissionVM", StringBuilderCache.release(sb));
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        this.d = arrayList;
        this.b.setValue(arrayList);
    }
}
