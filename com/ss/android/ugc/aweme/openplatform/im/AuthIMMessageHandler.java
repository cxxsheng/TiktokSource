package com.ss.android.ugc.aweme.openplatform.im;

import X.C0LIX;
import X.C0LK4;
import X.C0LK5;
import X.C0LK7;
import X.C0LKA;
import X.C535900KtF;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform.ui.AuthLoadingDialog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class AuthIMMessageHandler {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final C0LKA LIZ;
    public final C0LIX LIZIZ;
    public final Lazy LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public C0LK4 LJII;
    public C0LK7 LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    public final void LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Object obj = this.LIZ.LIZJ;
        if (!(obj instanceof C0LK5)) {
            C535900KtF.LIZJ("AuthIMMessageHandler", "request.model !is AuthIMModel", null);
            LIZJ("params error", 20002, null, false);
            return;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.openplatform.api.model.AuthIMModel");
        C0LK5 c0lk5 = (C0LK5) obj;
        this.LIZLLL = c0lk5.LIZ;
        this.LJ = c0lk5.LIZIZ;
        this.LJFF = c0lk5.LIZJ;
        this.LJI = c0lk5.LIZLLL;
        if (TextUtils.isEmpty((String) this.LIZJ.getValue()) || TextUtils.isEmpty(this.LIZLLL)) {
            C535900KtF.LJ("AuthIMMessageHandler", "param error");
            LIZJ("params error", 20002, null, false);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AuthIMMessageHandler$handle$1(this, activity, null), 2, null);
        }
    }

    public AuthIMMessageHandler(C0LKA request, C0LIX c0lix) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = request;
        this.LIZIZ = c0lix;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 227));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 70));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 71));
    }

    public final void LIZIZ(String str, Function1<? super EventMapBuilder, Unit> function1) {
        String str2;
        Integer numValueOf;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        for (Map.Entry entry : ((Map) this.LJIIIZ.getValue()).entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
        if (function1 != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            function1.invoke(eventMapBuilderNewBuilder);
        }
        eventMapBuilderNewBuilder.appendParam("client_key", (String) this.LIZJ.getValue());
        C0LK7 c0lk7 = this.LJIIIIZZ;
        if (c0lk7 == null || (str2 = c0lk7.LJFF) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("client_name", str2);
        C0LK7 c0lk72 = this.LJIIIIZZ;
        String str3 = null;
        if (c0lk72 != null) {
            numValueOf = Integer.valueOf(c0lk72.LJI);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("client_app_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("from_user_id", this.LIZLLL);
        C0LK7 c0lk73 = this.LJIIIIZZ;
        if (c0lk73 != null) {
            str3 = c0lk73.LJIIIZ;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", str3);
        eventMapBuilderNewBuilder.appendParam("im_auth_enter_from", this.LIZ.LJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.im.AuthIMMessageHandler", "com.ss.android.ugc.aweme.openplatform.im.AuthIMMessageHandler", "mobEvent", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "0");
    }

    public final void LIZJ(final String str, final int i, JSONObject jSONObject, final boolean z) {
        FragmentManager fragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        AuthLoadingDialog authLoadingDialog;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFinish errCode=");
        sb.append(i);
        sb.append(" msg=");
        sb.append(str);
        C535900KtF.LIZ("AuthIMMessageHandler", StringBuilderCache.release(sb));
        C0LK4 c0lk4 = this.LJII;
        if (c0lk4 != null && (authLoadingDialog = c0lk4.d) != null) {
            authLoadingDialog.dismissAllowingStateLoss();
            c0lk4.d = null;
        }
        Fragment fragment = this.LJII;
        if (fragment != null && fragment.isAdded() && (fragmentManager = fragment.getFragmentManager()) != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.remove(fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        LIZIZ("aweme_im_auth_push_monitor_result", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.im.AuthIMMessageHandler$onFinish$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str2;
                EventMapBuilder eventBuilder = eventMapBuilder;
                Intrinsics.checkNotNullParameter(eventBuilder, "eventBuilder");
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                eventBuilder.appendParam("result", str2);
                eventBuilder.appendParam("error_code", i);
                eventBuilder.appendParam("error_msg", str);
                eventBuilder.builder();
                return Unit.INSTANCE;
            }
        });
        C0LIX c0lix = this.LIZIZ;
        if (c0lix != null) {
            c0lix.onResult(z, i, str, jSONObject);
        }
    }
}
