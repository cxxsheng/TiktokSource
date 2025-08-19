package com.ss.android.ugc.aweme.closefriends.dialog.vm;

import X.C03WC;
import X.C0G0B;
import X.C1033440ctH;
import X.C1033460ctJ;
import X.C1080120e6Z;
import X.C1748690vUu;
import X.InterfaceC1033450ctI;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsOperation;
import com.ss.android.ugc.aweme.closefriends.ICloseFriendsOperationApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes33.dex */
public final class CFSelectPanelFirstViewModel extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public final CompositeDisposable a = new CompositeDisposable();
    public final MutableLiveData<Unit> b;
    public final List<C1033440ctH> c;
    public final List<C1033440ctH> d;
    public final List<InterfaceC1033450ctI> e;
    public final MutableLiveData<List<InterfaceC1033450ctI>> f;
    public final MutableLiveData g;
    public final MutableLiveData h;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
    }

    public CFSelectPanelFirstViewModel() {
        MutableLiveData<Unit> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        MutableLiveData<List<InterfaceC1033450ctI>> mutableLiveData2 = new MutableLiveData<>();
        this.f = mutableLiveData2;
        this.g = mutableLiveData2;
        this.h = mutableLiveData;
    }

    public final void Yk1(List<C1033440ctH> list, List<C1033440ctH> list2) {
        ((ArrayList) this.e).clear();
        if (C1748690vUu.LIZIZ(list)) {
            List<InterfaceC1033450ctI> list3 = this.e;
            String string = ActivityStack.getValidTopActivity().getString(R.string.__res_0x7f111055);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ((ArrayList) list3).add(new C1033460ctJ(string));
            ((ArrayList) this.e).addAll(list);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cf_panel_first_vm: combineShowMateList cfList.size = ");
            sb.append(((ArrayList) list).size());
            C1080120e6Z.LIZ(StringBuilderCache.release(sb));
        }
        if (C1748690vUu.LIZIZ(list2)) {
            List<InterfaceC1033450ctI> list4 = this.e;
            String string2 = ActivityStack.getValidTopActivity().getString(R.string.__res_0x7f11105a);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ((ArrayList) list4).add(new C1033460ctJ(string2));
            ((ArrayList) this.e).addAll(list2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cf_panel_first_vm: combineShowMateList onlyMate.size = ");
            sb2.append(((ArrayList) list2).size());
            C1080120e6Z.LIZ(StringBuilderCache.release(sb2));
        }
        this.f.setValue(this.e);
    }

    public final void Zk1(List<C1033440ctH> list, Function1<? super Integer, Unit> requestCallback) {
        long jLongValue;
        String string;
        String uid;
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (!NetworkUtils.isNetworkAvailable(applicationContext)) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext, applicationContext.getString(R.string.__res_0x7f11106d), null, null, 0, false, null, false, 252, null);
            requestCallback.invoke(3);
            return;
        }
        Lazy lazy = CloseFriendsOperation.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(curUserId);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        if (list == null) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            Iterator<C1033440ctH> it = list.iterator();
            while (it.hasNext()) {
                User user = it.next().LIZ;
                if (user != null && (uid = user.getUid()) != null) {
                    sb.append(uid);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            if (sb.length() > 0 && StringsKt___StringsKt.last(sb) == ',') {
                sb.deleteCharAt(sb.length() - 1);
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        C03WC.LIZ(C0G0B.LIZ(((ICloseFriendsOperationApi) CloseFriendsOperation.LIZ.getValue()).changeCloseFriendsStatus(jLongValue, 2, 5, string)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS907S0100000_23(requestCallback, (Function1<Object, ? extends Object>) 303), 27), new AConsumerS125S0100000_38((Function1) new ALambdaS496S0200000_23((Function1) requestCallback, (Function1<? super Integer, Unit>) applicationContext, (Context) 38), 27)), this.a);
    }
}
