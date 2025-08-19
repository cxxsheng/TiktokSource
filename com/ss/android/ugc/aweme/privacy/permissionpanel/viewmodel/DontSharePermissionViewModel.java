package com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel;

import X.C23568095f;
import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.commonpanel.CommonPanelApiManager;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DontSharePermissionViewModel extends ViewModel {
    public final PermissionPanelParams a;
    public final List<String> b;
    public final MutableLiveData<List<String>> c;
    public List<String> d;
    public final MutableLiveData e;
    public boolean f;

    public final void Yk1() {
        CommonPanelApiManager.LIZ(this.a.getAwemeId()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 330), 86), new AConsumerS115S0100000_28((Function1) AFLambdaS356S0000000_4.get$arr$(523), 86));
    }

    public DontSharePermissionViewModel(PermissionPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = new ArrayList();
        MutableLiveData<List<String>> mutableLiveData = new MutableLiveData<>(params.getDontShareSelectUidList());
        this.c = mutableLiveData;
        this.d = CollectionsKt___CollectionsKt.toMutableList((Collection) params.getDontShareSelectUidList());
        this.e = mutableLiveData;
    }

    public final void Zk1(List<String> list) {
        List<String> arrayList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDontShareUserList newList-");
        sb.append(list);
        C23568095f.LIZ("DSPermissionVM", StringBuilderCache.release(sb));
        this.f = true;
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        this.d = arrayList;
        this.c.setValue(arrayList);
    }
}
