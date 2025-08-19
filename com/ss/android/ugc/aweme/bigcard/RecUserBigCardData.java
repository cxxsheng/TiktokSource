package com.ss.android.ugc.aweme.bigcard;

import X.C014X;
import X.C03WC;
import X.C0G0B;
import X.C0G0O;
import X.C19336010e3;
import X.C19337610eJ;
import X.C19337910eM;
import X.C19377810kn;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bigcard.api.RecUserBigCardApi;
import com.ss.android.ugc.aweme.bigcard.utils.RecCardDuplicateManager;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserUserObserver;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class RecUserBigCardData implements LifecycleOwner {
    public final String a;
    public final String b;
    public final List<RecUserUser> c;
    public final Map<String, Object> d;
    public final Map<String, Object> e;
    public List<? extends User> f;
    public int g;
    public final CompositeDisposable h;
    public final LifecycleRegistry i;
    public final Lazy j;
    public final Lazy k;
    public boolean l;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.i;
    }

    public final RecUserRepository LIZLLL() {
        return (RecUserRepository) this.k.getValue();
    }

    public final void LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadUser: userList.size=");
        sb.append(((ArrayList) this.c).size());
        sb.append(", hasMore=");
        sb.append(LIZLLL().LIZLLL());
        sb.append(", refreshed=");
        sb.append(this.l);
        LJ(StringBuilderCache.release(sb));
        if (((ArrayList) this.c).size() <= 5 && LIZLLL().LIZLLL()) {
            if (!this.l) {
                this.l = true;
                LIZLLL().LJFF();
            } else {
                LIZLLL().LJ();
            }
        }
    }

    public static void LJFF(List list) throws Throwable {
        final ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(list, (List<RecUserUser>) 42);
        if (C014X.LIZ()) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.bigcard.RecUserBigCardData$preloadPalletBgColorInner$1
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ String key() {
                    return getClass().getSimpleName();
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    aLambdaS869S0100000_38.invoke();
                }
            });
            transaction.commit();
            return;
        }
        aLambdaS869S0100000_38.invoke();
    }

    public final void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uniqueKey=");
        sb.append(this.b);
        sb.append(", eventType=");
        sb.append(this.a);
        sb.append(' ');
        sb.append(str);
        RelationLog.i("RecUserBigCardData", StringBuilderCache.release(sb));
    }

    public final void LIZ(Map<String, ? extends Object> queryMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        List<RecUserUser> list = this.c;
        ArrayList arrayList = new ArrayList();
        Iterator<RecUserUser> it = list.iterator();
        while (it.hasNext()) {
            String uid = it.next().getUid();
            if (uid != null) {
                arrayList.add(uid);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C03WC.LIZ(C0G0B.LIZ(((RecUserBigCardApi) C0G0O.LIZIZ.create(RecUserBigCardApi.class)).fetchRecUserAwemeWithQueryMap(queryMap)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS893S0100000_9(this, 103), 16), new AConsumerS125S0100000_38((Function1) AFLambdaS378S0000000_20.get$arr$(71), 16)), this.h);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRecUserBigCardImpression(C19337610eJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            if (C19336010e3.LIZ() || Intrinsics.areEqual(this.a, event.LIZJ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRecUserBigCardImpression: event.uid=");
                sb.append(event.LIZIZ);
                LJ(StringBuilderCache.release(sb));
                LJII(this.c, new ALambdaS922S0100000_38(event, 76));
            }
        }
    }

    public final RecUserUser LIZIZ(boolean z) {
        Integer numValueOf;
        RecUserUser recUserUser;
        String nickname;
        RecLargeCardUserExtra recLargeCardUserExtra;
        while (true) {
            numValueOf = null;
            if (!((ArrayList) this.c).isEmpty()) {
                recUserUser = (RecUserUser) ((ArrayList) this.c).remove(0);
                C19337910eM c19337910eM = C19337910eM.LIZ;
                if (C19337910eM.LJFF(recUserUser.getUid())) {
                    Map<String, Set<String>> map = RecCardDuplicateManager.LIZ;
                    String str = this.a;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    String uid = recUserUser.getUid();
                    if (uid != null) {
                        str2 = uid;
                    }
                    if (RecCardDuplicateManager.LIZ(str, str2)) {
                        recUserUser.setRecLargeCardUserExtra(new RecLargeCardUserExtra(recUserUser.getImprOrder(), z, "default"));
                        break;
                    }
                }
            } else {
                recUserUser = null;
                break;
            }
        }
        if (z && recUserUser != null) {
            LJI();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNextUser: isNextUser=");
        sb.append(z);
        sb.append(", nextUser.nickname=");
        if (recUserUser != null) {
            nickname = recUserUser.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(", order=");
        if (recUserUser != null && (recLargeCardUserExtra = recUserUser.getRecLargeCardUserExtra()) != null) {
            numValueOf = Integer.valueOf(recLargeCardUserExtra.getOrder());
        }
        sb.append(numValueOf);
        LJ(StringBuilderCache.release(sb));
        return recUserUser;
    }

    public final void LJII(List<RecUserUser> list, Function1<? super RecUserUser, Boolean> function1) {
        if (CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) function1)) {
            LJI();
            if (((ArrayList) this.c).isEmpty()) {
                EventBusWrapper.post(new C19377810kn(3, "", "", this.a, this.b));
            }
        }
    }

    public RecUserBigCardData(String str, String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.a = str;
        this.b = uniqueKey;
        this.c = new ArrayList();
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.h = new CompositeDisposable();
        this.i = new LifecycleRegistry(this);
        new RecUserUserObserver(this, new ALambdaS888S0100000_4(this, 143), new ALambdaS922S0100000_38(this, 77), AFLambdaS356S0000000_4.get$arr$(184), AFLambdaS336S0000000_38.get$arr$(48), true, false, false, false, false, 960).LIZ();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(47));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 43));
        EventBusWrapper.register(this);
        this.i.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }
}
