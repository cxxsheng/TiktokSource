package com.ss.android.ugc.aweme.profile.viewmodel;

import X.C411330Fxo;
import Y.AConsumerS138S0100000_51;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.api.EnterpriseSupplementaryApi;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class EnterpriseSupplementaryViewModel extends ViewModel {
    public int a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 309));
    public final CompositeDisposable c = new CompositeDisposable();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c.clear();
    }

    public final MutableLiveData Yk1(int i) {
        this.a = i;
        return (MutableLiveData) this.b.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.01N1] */
    public static void Zk1(final int i, List list, Function0 updateInfo) {
        Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
        if (list == null) {
            return;
        }
        final List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        if (list.size() != listFilterNotNull.size()) {
            return;
        }
        EnterpriseSupplementaryApi.LIZ.getClass();
        C411330Fxo.LIZ().submitAuditExtraInfo(new Object(i, listFilterNotNull) { // from class: X.01N1

            @SerializedName(Scene.SCENE_SERVICE)
            public final int LIZ;

            @SerializedName("image_uri_list")
            public final List<String> LIZIZ;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C01N1)) {
                    return false;
                }
                C01N1 c01n1 = (C01N1) obj;
                return this.LIZ == c01n1.LIZ && Intrinsics.areEqual(this.LIZIZ, c01n1.LIZIZ);
            }

            public final int hashCode() {
                int i2 = this.LIZ * 31;
                List<String> list2 = this.LIZIZ;
                return i2 + (list2 == null ? 0 : list2.hashCode());
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AuditExtraInfoRequestBody(scene=");
                sb.append(this.LIZ);
                sb.append(", imageUriList=");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = i;
                this.LIZIZ = listFilterNotNull;
            }
        }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS893S0100000_9(updateInfo, (Function0<Unit>) 293), 49), new AConsumerS138S0100000_51((Function1) AFLambdaS383S0000000_25.get$arr$(498), 49));
    }
}
