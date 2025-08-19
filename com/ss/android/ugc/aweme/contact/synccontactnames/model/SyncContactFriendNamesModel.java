package com.ss.android.ugc.aweme.contact.synccontactnames.model;

import X.C0G0B;
import X.C192214101p;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import Y.AObjectS175S0100000_38;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.contact.service.ContactPermissionListenerManager;
import com.ss.android.ugc.aweme.contact.synccontactnames.model.SyncContactFriendNamesApi;
import com.ss.android.ugc.aweme.profile.model.UserLiteStruct;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS65S1300000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SyncContactFriendNamesModel implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int g = 0;
    public final LifecycleOwner a;
    public Function2<? super C192214101p, ? super List<UserLiteStruct>, Unit> b;
    public volatile boolean c;
    public volatile List<UserLiteStruct> d;
    public final SyncContactFriendNamesFailedCache e;
    public final CompositeDisposable f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ALog.i("sync_contact_names", "owner destroy");
        this.a.getLifecycle().removeObserver(this);
        this.b = null;
        try {
            if (!this.f.isDisposed()) {
                this.f.dispose();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.syn.mo.syn19", "can1alre", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public final Observable<?> LIZIZ() {
        Observable observableDoOnNext;
        Observable observableDoOnError;
        Observable map = Observable.just("").flatMap(new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(this, 250), 10)).map(new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(this, 251), 10));
        if (map != null && (observableDoOnNext = map.doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 252), 37))) != null && (observableDoOnError = observableDoOnNext.doOnError(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 253), 37))) != null) {
            return observableDoOnError.onErrorReturn(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(155), 10));
        }
        return null;
    }

    public SyncContactFriendNamesModel(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = owner;
        owner.getLifecycle().addObserver(this);
        ContactPermissionListenerManager.LIZ.LIZ(owner, new AObjectS175S0100000_38(this, 26));
        this.e = new SyncContactFriendNamesFailedCache();
        this.f = new CompositeDisposable();
    }

    public static void LIZ(SyncContactFriendNamesApi.SetFriendRemarksResponse setFriendRemarksResponse, Function3 function3) {
        boolean z;
        List<String> listLJJLIIIJLLLLLLLZ;
        String str;
        List<String> listLJJLIIIJLLLLLLLZ2;
        if (setFriendRemarksResponse != null && setFriendRemarksResponse.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        List<String> listLJJLIIIJLLLLLLLZ3 = null;
        if (z) {
            List<String> listLJJLIIIJLJLI = setFriendRemarksResponse.LJJLIIIJLJLI();
            if ((listLJJLIIIJLJLI == null || listLJJLIIIJLJLI.isEmpty()) && ((listLJJLIIIJLLLLLLLZ2 = setFriendRemarksResponse.LJJLIIIJLLLLLLLZ()) == null || listLJJLIIIJLLLLLLLZ2.isEmpty())) {
                function3.invoke(Boolean.TRUE, FansNoticeSyncContactNameConfigSetting.LIZ().LJI(), null);
                return;
            }
        } else {
            if (setFriendRemarksResponse != null) {
            }
            function3.invoke(Boolean.FALSE, AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111ebd), null);
        }
        List<String> listLJJLIIIJLJLI2 = setFriendRemarksResponse.LJJLIIIJLJLI();
        if ((listLJJLIIIJLJLI2 != null && !listLJJLIIIJLJLI2.isEmpty()) || (setFriendRemarksResponse != null && (listLJJLIIIJLLLLLLLZ = setFriendRemarksResponse.LJJLIIIJLLLLLLLZ()) != null && !listLJJLIIIJLLLLLLLZ.isEmpty())) {
            Boolean bool = Boolean.TRUE;
            if (setFriendRemarksResponse != null) {
                str = setFriendRemarksResponse.status_msg;
                listLJJLIIIJLLLLLLLZ3 = setFriendRemarksResponse.LJJLIIIJLLLLLLLZ();
            } else {
                str = null;
            }
            function3.invoke(bool, str, listLJJLIIIJLLLLLLLZ3);
            return;
        }
        function3.invoke(Boolean.FALSE, AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111ebd), null);
    }

    public final void LIZJ(Set<String> selectedUidSet, List<UserLiteStruct> allUserList, String enterFrom, Function3<? super Boolean, ? super String, ? super List<String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(selectedUidSet, "selectedUidSet");
        Intrinsics.checkNotNullParameter(allUserList, "allUserList");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync uids=");
        sb.append(selectedUidSet.size());
        ALog.i("sync_contact_names", StringBuilderCache.release(sb));
        Observable map = Observable.just("").flatMap(new AFunctionS470S0100000_38(new ALambdaS65S1300000_38(this, (SyncContactFriendNamesModel) allUserList, (List<UserLiteStruct>) enterFrom, (String) selectedUidSet, (Set<String>) 1), 10)).map(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(156), 10));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        Disposable disposableSubscribe = C0G0B.LIZ(map).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS511S0200000_38(this, (SyncContactFriendNamesModel) callback, (Function3<? super Boolean, ? super String, ? super List<String>, Unit>) 22), 37), new AConsumerS125S0100000_38((Function1) new ALambdaS511S0200000_38(this, (SyncContactFriendNamesModel) callback, (Function3<? super Boolean, ? super String, ? super List<String>, Unit>) 23), 37));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.f.add(disposableSubscribe);
    }
}
