package com.ss.android.ugc.aweme.feed.quick.component.digg;

import X.C09EF;
import X.C0VSS;
import X.C0YR2;
import X.C1062680deR;
import X.C1341520kuB;
import X.C1341530kuC;
import X.C1348120l4p;
import X.C16EO;
import X.C20267114Bu;
import X.InterfaceC1067880dmp;
import X.InterfaceC1666690tMe;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.util.DiggGroupEventListeners;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.o.common.logger.LoggerType;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS8S2500000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DiggViewModel extends ViewModel {
    public C1062680deR a;
    public Aweme b;
    public InterfaceC1666690tMe c;
    public String d = "unknown";
    public C1341530kuC e = C1341520kuB.LIZIZ(LoggerType.DIGG);
    public final CompositeDisposable f = new CompositeDisposable();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 125));
    public final MutableLiveData<C1062680deR> h = new MutableLiveData<>();
    public final DiggGroupEventListeners i = new DiggGroupEventListeners();
    public final C20267114Bu j = new InterfaceC1067880dmp() { // from class: X.14Bu
        @Override // X.InterfaceC1067880dmp
        public final void LIZIZ(Set<String> aids, boolean z) {
            String aid;
            Intrinsics.checkNotNullParameter(aids, "aids");
            Aweme aweme = this.a.b;
            C1062680deR c1062680deRLIZLLL = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (CollectionsKt___CollectionsKt.contains(aids, aid)) {
                if (z) {
                    C1062680deR c1062680deR = this.a.a;
                    if (c1062680deR != null) {
                        c1062680deRLIZLLL = c1062680deR.LIZ();
                    }
                } else {
                    C1062680deR c1062680deR2 = this.a.a;
                    if (c1062680deR2 != null) {
                        c1062680deRLIZLLL = c1062680deR2.LIZLLL();
                    }
                }
                this.a.h.postValue(c1062680deRLIZLLL);
            }
        }
    };

    public final LiveData<C1062680deR> al1() {
        return (LiveData) this.g.getValue();
    }

    public final void Yk1(Activity activity, String enterMethod, final Function2<? super Boolean, ? super String, Unit> function2) {
        String aid;
        String enterFrom;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C1341530kuC c1341530kuC = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("digg for ");
        Aweme aweme = this.b;
        String enterFrom2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", enterFrom: ");
        InterfaceC1666690tMe interfaceC1666690tMe = this.c;
        if (interfaceC1666690tMe != null) {
            enterFrom2 = interfaceC1666690tMe.getEnterFrom();
        }
        sb.append(enterFrom2);
        sb.append(" , enterMethod: ");
        sb.append(enterMethod);
        C1341530kuC.LIZJ(c1341530kuC, "DiggViewModel", StringBuilderCache.release(sb));
        C1062680deR c1062680deR = this.a;
        if (c1062680deR == null) {
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, "DiggViewModel should bind first, originState is null");
                return;
            }
            return;
        }
        Aweme aweme2 = this.b;
        if (aweme2 == null) {
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, "DiggViewModel should bind first, aweme is null");
                return;
            }
            return;
        }
        InterfaceC1666690tMe interfaceC1666690tMe2 = this.c;
        if (interfaceC1666690tMe2 != null && (enterFrom = interfaceC1666690tMe2.getEnterFrom()) != null) {
            DiggAction diggAction = DiggAction.DIGG;
            if (!C1348120l4p.LIZ(activity, diggAction, aweme2)) {
                C1341530kuC.LIZJ(this.e, "DiggViewModel", "digg permission not match, ignore");
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE, "digg permission not match");
                    return;
                }
                return;
            }
            if (!AccountProxyService.userService().isLogin()) {
                this.i.LIZIZ(diggAction);
            }
            Zk1(activity, aweme2, enterFrom, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.quick.component.digg.DiggViewModel$digg$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, "user cancel login, skip digg");
                    }
                    return Unit.INSTANCE;
                }
            }, new ALambdaS8S2500000_40(this, aweme2, enterFrom, enterMethod, function2, c1062680deR, activity, 0));
            return;
        }
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, "DiggViewModel should bind first, enterFrom is null");
        }
    }

    public final void dl1(FragmentActivity activity, String enterMethod, final Function2 function2) {
        String aid;
        String enterFrom;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C1341530kuC c1341530kuC = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unDigg for ");
        Aweme aweme = this.b;
        String enterFrom2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", enterFrom: ");
        InterfaceC1666690tMe interfaceC1666690tMe = this.c;
        if (interfaceC1666690tMe != null) {
            enterFrom2 = interfaceC1666690tMe.getEnterFrom();
        }
        sb.append(enterFrom2);
        sb.append(" , enterMethod: ");
        sb.append(enterMethod);
        C1341530kuC.LIZJ(c1341530kuC, "DiggViewModel", StringBuilderCache.release(sb));
        C1062680deR c1062680deR = this.a;
        if (c1062680deR == null) {
            function2.invoke(Boolean.FALSE, "DiggViewModel should bind first, originState is null");
            return;
        }
        Aweme aweme2 = this.b;
        if (aweme2 == null) {
            function2.invoke(Boolean.FALSE, "DiggViewModel should bind first, aweme is null");
            return;
        }
        InterfaceC1666690tMe interfaceC1666690tMe2 = this.c;
        if (interfaceC1666690tMe2 != null && (enterFrom = interfaceC1666690tMe2.getEnterFrom()) != null) {
            DiggAction diggAction = DiggAction.UNDIGG;
            if (!C1348120l4p.LIZ(activity, diggAction, aweme2)) {
                C1341530kuC.LIZJ(this.e, "DiggViewModel", "unDigg permission not match, ignore");
                function2.invoke(Boolean.FALSE, "unDigg permission not match");
                return;
            } else {
                if (!AccountProxyService.userService().isLogin()) {
                    this.i.LIZIZ(diggAction);
                }
                Zk1(activity, aweme2, enterFrom, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.quick.component.digg.DiggViewModel$unDigg$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        Function2<Boolean, String, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(Boolean.FALSE, "user cancel login, skip unDigg");
                        }
                        return Unit.INSTANCE;
                    }
                }, new ALambdaS8S2500000_40(this, aweme2, enterFrom, enterMethod, function2, c1062680deR, activity, 1));
                return;
            }
        }
        function2.invoke(Boolean.FALSE, "DiggViewModel should bind first, enterFrom is null");
    }

    public final void bl1(Aweme aweme, DiggAction diggAction, String str, String str2) {
        String str3;
        if (diggAction == DiggAction.DIGG) {
            str3 = "like";
        } else {
            str3 = "like_cancel";
        }
        LikeVideoEvent likeVideoEvent = new LikeVideoEvent(str3);
        this.i.LJI(aweme, diggAction, likeVideoEvent, str, str2);
        likeVideoEvent.LIZJ = str;
        likeVideoEvent.LJJJJIZL(aweme);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        likeVideoEvent.LJJIIZI = aid;
        likeVideoEvent.appendExtraParams(C0YR2.LIZLLL(aweme, str3, str));
        likeVideoEvent.appendExtraParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", str2)));
        likeVideoEvent.post();
    }

    public final void cl1(Aweme aweme, DiggAction diggAction, String str, String str2) {
        int pageType;
        String str3 = "";
        if (diggAction == DiggAction.DIGG) {
            EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
            this.i.LIZJ(aweme, diggAction, eventJsonBuilder, str, str2);
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("like");
            mobClickObtain.setLabelName(str);
            String aid = aweme.getAid();
            if (aid != null) {
                str3 = aid;
            }
            mobClickObtain.setValue(str3);
            mobClickObtain.setJsonObject(eventJsonBuilder.build());
            MobClickHelper.onEvent(mobClickObtain);
            return;
        }
        InterfaceC1666690tMe interfaceC1666690tMe = this.c;
        if (interfaceC1666690tMe != null) {
            pageType = interfaceC1666690tMe.getPageType();
        } else {
            pageType = 0;
        }
        EventJsonBuilder eventJsonBuilderFromJSONObject = EventJsonBuilder.fromJSONObject(C09EF.LIZ(str2, pageType, aweme, str));
        DiggGroupEventListeners diggGroupEventListeners = this.i;
        Intrinsics.checkNotNull(eventJsonBuilderFromJSONObject);
        diggGroupEventListeners.LIZJ(aweme, diggAction, eventJsonBuilderFromJSONObject, str, str2);
        MobClick mobClickObtain2 = MobClick.obtain();
        mobClickObtain2.setEventName("like_cancel");
        mobClickObtain2.setLabelName(str);
        String aid2 = aweme.getAid();
        if (aid2 != null) {
            str3 = aid2;
        }
        mobClickObtain2.setValue(str3);
        mobClickObtain2.setJsonObject(eventJsonBuilderFromJSONObject.build());
        MobClickHelper.onEvent(mobClickObtain2);
    }

    public static void Zk1(Activity activity, Aweme aweme, String str, final Function0 function0, final Function0 function02) {
        if (AccountProxyService.userService().isLogin()) {
            function02.invoke();
            return;
        }
        String string = activity.getString(R.string.__res_0x7f115099);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("login_title", string);
        c0vss.LIZ.putString("group_id", aweme.getAid());
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
        AccountProxyService.showLogin(activity, str, "click_like", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0JXq
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                Function0<Unit> function03 = function02;
                if (function03 != null) {
                    function03.invoke();
                }
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle) {
                Function0<Unit> function03 = function0;
                if (function03 != null) {
                    function03.invoke();
                }
            }
        });
    }
}
