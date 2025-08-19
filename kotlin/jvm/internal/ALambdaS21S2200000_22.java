package kotlin.jvm.internal;

import X.C938690aQS;
import X.CallableC938590aQI;
import X.InterfaceC938610aQK;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livehostapi.business.ICheckLiveCallBack;
import com.bytedance.android.livesdkapi.depend.message.LiveStatusPushEvent;
import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.bytedance.android.livesdkapi.depend.message.SubscribeResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.live.feedpage.CheckLiveStateService;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public class ALambdaS21S2200000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S2200000_22 aLambdaS21S2200000_22, Object obj) {
        ((CheckLiveStateService) aLambdaS21S2200000_22.l3).f = false;
        if (TextUtils.equals("force_http", aLambdaS21S2200000_22.s1)) {
            CheckLiveStateService checkLiveStateService = (CheckLiveStateService) aLambdaS21S2200000_22.l3;
            String str = aLambdaS21S2200000_22.s0;
            SubscribeRequest subscribeRequest = (SubscribeRequest) aLambdaS21S2200000_22.l2;
            checkLiveStateService.getClass();
            Task.callInBackground(new CallableC938590aQI(checkLiveStateService, false, str, subscribeRequest));
        }
        ((CheckLiveStateService) aLambdaS21S2200000_22.l3).h = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S2200000_22 aLambdaS21S2200000_22, Object obj) {
        InterfaceC938610aQK interfaceC938610aQK;
        ICheckLiveCallBack iCheckLiveCallBack;
        C938690aQS c938690aQS = (C938690aQS) obj;
        ((CheckLiveStateService) aLambdaS21S2200000_22.l3).f = true;
        try {
            List<LiveStatusPushEvent> list = ((SubscribeResponse) GsonProtectorUtils.fromJson(GsonHelper.get(), c938690aQS.LIZ(), SubscribeResponse.class)).a;
            if (list != null) {
                CheckLiveStateService checkLiveStateService = (CheckLiveStateService) aLambdaS21S2200000_22.l3;
                String str = aLambdaS21S2200000_22.s0;
                for (LiveStatusPushEvent liveStatusPushEvent : list) {
                    Map<String, ICheckLiveCallBack> map = checkLiveStateService.l;
                    if (map != null && (iCheckLiveCallBack = (ICheckLiveCallBack) ((LinkedHashMap) map).get(str)) != null) {
                        iCheckLiveCallBack.LIZ(1, liveStatusPushEvent);
                    }
                    Map<String, InterfaceC938610aQK> map2 = checkLiveStateService.f11023m;
                    if (map2 != null && (interfaceC938610aQK = (InterfaceC938610aQK) ((LinkedHashMap) map2).get(str)) != null) {
                        interfaceC938610aQK.LIZ(liveStatusPushEvent);
                    }
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.fee9.CheckLiveStateService$report$1", "inv1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        if (TextUtils.equals("force_http", aLambdaS21S2200000_22.s1)) {
            CheckLiveStateService checkLiveStateService2 = (CheckLiveStateService) aLambdaS21S2200000_22.l3;
            if (!checkLiveStateService2.e) {
                Task.callInBackground(new CallableC938590aQI(checkLiveStateService2, true, aLambdaS21S2200000_22.s0, (SubscribeRequest) aLambdaS21S2200000_22.l2));
            }
        }
        CheckLiveStateService checkLiveStateService3 = (CheckLiveStateService) aLambdaS21S2200000_22.l3;
        if (checkLiveStateService3.e) {
            Disposable disposable = checkLiveStateService3.q;
            if (disposable != null) {
                disposable.dispose();
            }
            ((CheckLiveStateService) aLambdaS21S2200000_22.l3).q = null;
        }
        ((CheckLiveStateService) aLambdaS21S2200000_22.l3).h = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S2200000_22(CheckLiveStateService checkLiveStateService, String str, String str2, SubscribeRequest subscribeRequest, int i) {
        super(1);
        this.$t = i;
        this.l3 = checkLiveStateService;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = subscribeRequest;
    }
}
