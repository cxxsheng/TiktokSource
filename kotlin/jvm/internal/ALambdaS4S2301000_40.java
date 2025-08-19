package kotlin.jvm.internal;

import X.AnonymousClass1477;
import X.AnonymousClass1487;
import X.C147P;
import X.C19273010Ll;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareCommandParams;
import com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class ALambdaS4S2301000_40 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l2;
    public Object l3;
    public Object l4;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S2301000_40 aLambdaS4S2301000_40, Object obj) {
        String errorMsg;
        FragmentActivity activity;
        Throwable th = (Throwable) obj;
        if (!C147P.c) {
            C147P.e = SystemClock.elapsedRealtime();
        }
        int errorCode = 0;
        if (aLambdaS4S2301000_40.i5 == 1) {
            if (Intrinsics.areEqual(aLambdaS4S2301000_40.s0, "cold_apply")) {
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                AnonymousClass1487 anonymousClass1487 = AnonymousClass1477.r;
                if (anonymousClass1487 != null) {
                    anonymousClass1487.LIZ(false);
                }
            }
            ((FeedShareCommandViewModel) aLambdaS4S2301000_40.l4).getClass();
            Object obj2 = ((FeedShareCommandViewModel) aLambdaS4S2301000_40.l4).a;
            if ((obj2 instanceof Fragment) && (activity = ((Fragment) obj2).getActivity()) != null) {
                DmtToast.makeNeutralToast(activity, R.string.__res_0x7f1130ec).show();
            }
        }
        Function1 function1 = (Function1) aLambdaS4S2301000_40.l3;
        String roomId = null;
        if (function1 != null) {
            function1.invoke(null);
        }
        if (!TextUtils.isEmpty(aLambdaS4S2301000_40.s0)) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                errorCode = apiServerException.getErrorCode();
                errorMsg = apiServerException.getErrorMsg();
                Intrinsics.checkNotNullExpressionValue(errorMsg, "getErrorMsg(...)");
            } else {
                errorMsg = "";
            }
            if (th instanceof Exception) {
                String str = aLambdaS4S2301000_40.s0;
                FeedShareCommandParams feedShareCommandParams = (FeedShareCommandParams) aLambdaS4S2301000_40.l2;
                if (feedShareCommandParams != null) {
                    roomId = feedShareCommandParams.getRoomId();
                }
                C19273010Ll.LIZLLL(str, roomId, aLambdaS4S2301000_40.s1, "", String.valueOf(errorCode), errorMsg);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS4S2301000_40 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS4S2301000_40.invoke$0(kotlin.jvm.internal.ALambdaS4S2301000_40, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S2301000_40(int i, int i2, String str, FeedShareCommandViewModel feedShareCommandViewModel, Function1<Object, Unit> function1, FeedShareCommandParams feedShareCommandParams, String str2) {
        super(1);
        this.$t = str2;
        this.i5 = i;
        this.s0 = i2;
        this.l4 = str;
        this.l3 = feedShareCommandViewModel;
        this.l2 = function1;
        this.s1 = feedShareCommandParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S2301000_40(int i, int i2, String str, FeedShareCommandViewModel feedShareCommandViewModel, FeedShareCommandParams feedShareCommandParams, String str2, Function1<Object, Unit> function1) {
        super(1);
        this.$t = function1;
        this.i5 = i;
        this.s0 = i2;
        this.l4 = str;
        this.l2 = feedShareCommandViewModel;
        this.s1 = feedShareCommandParams;
        this.l3 = str2;
    }
}
