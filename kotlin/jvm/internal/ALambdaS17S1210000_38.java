package kotlin.jvm.internal;

import X.C1289380jY5;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse;
import com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetWithReqParam;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS17S1210000_38 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S1210000_38 aLambdaS17S1210000_38, Object obj) {
        ((BrowseRecordViewModel) aLambdaS17S1210000_38.l2).al1(aLambdaS17S1210000_38.s0, (BrowseListResponse) obj, aLambdaS17S1210000_38.z3, (Integer) aLambdaS17S1210000_38.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS17S1210000_38 r6, java.lang.Object r7) {
        /*
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.Object r5 = r6.l2
            com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel r5 = (com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel) r5
            boolean r4 = r6.z3
            java.lang.String r3 = r6.s0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.lang.Object r6 = r6.l1
            java.lang.Integer r6 = (java.lang.Integer) r6
            r5.getClass()
            if (r3 == 0) goto L33
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto L36
            r0 = r7
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r0
            if (r0 == 0) goto L36
            java.lang.Object r2 = r0.getRawResponse()
            int r1 = r0.getErrorCode()
            r0 = 4
            if (r1 != r0) goto L36
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse r2 = (com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse) r2
            r5.al1(r3, r2, r4, r6)
        L33:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L36:
            if (r4 == 0) goto L3d
            r0 = 1
            r5.bl1(r7, r0)
            goto L33
        L3d:
            X.0jfy r0 = new X.0jfy
            r0.<init>()
            io.reactivex.Observable r1 = io.reactivex.Observable.create(r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS119S1200000_38 r1 = new kotlin.jvm.internal.ALambdaS119S1200000_38
            r0 = 7
            r1.<init>(r5, r3, r6, r0)
            Y.AConsumerS125S0100000_38 r3 = new Y.AConsumerS125S0100000_38
            r0 = 100
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS511S0200000_38 r2 = new kotlin.jvm.internal.ALambdaS511S0200000_38
            r0 = 80
            r2.<init>(r5, r7, r0)
            Y.AConsumerS125S0100000_38 r1 = new Y.AConsumerS125S0100000_38
            r0 = 100
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            io.reactivex.disposables.CompositeDisposable r0 = r5.f10934m
            r0.add(r1)
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS17S1210000_38.invoke$1(kotlin.jvm.internal.ALambdaS17S1210000_38, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S1210000_38 aLambdaS17S1210000_38, Object obj) {
        PandaNetWithReqParam callProfileApiV2 = (PandaNetWithReqParam) obj;
        Intrinsics.checkNotNullParameter(callProfileApiV2, "$this$callProfileApiV2");
        UserPandaFragment userPandaFragment = (UserPandaFragment) aLambdaS17S1210000_38.l2;
        boolean z = aLambdaS17S1210000_38.z3;
        userPandaFragment.getClass();
        if (z) {
            C1289380jY5.LJIIL("profile", "info");
        }
        callProfileApiV2.LIZIZ = new ALambdaS163S1100000_38((UserPandaFragment) aLambdaS17S1210000_38.l2, aLambdaS17S1210000_38.s0, 16);
        callProfileApiV2.LIZJ = new ALambdaS169S0110000_38((UserPandaFragment) aLambdaS17S1210000_38.l2, aLambdaS17S1210000_38.z3, 0);
        callProfileApiV2.LJ = new ALambdaS169S0110000_38((UserPandaFragment) aLambdaS17S1210000_38.l2, aLambdaS17S1210000_38.z3, 1);
        callProfileApiV2.LJFF = AFLambdaS396S0000000_38.get$arr$(427);
        callProfileApiV2.LIZ = (Function0) aLambdaS17S1210000_38.l1;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1210000_38(BrowseRecordViewModel browseRecordViewModel, String str, boolean z, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l2 = browseRecordViewModel;
        this.s0 = str;
        this.z3 = z;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1210000_38(BrowseRecordViewModel browseRecordViewModel, boolean z, String str, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l2 = browseRecordViewModel;
        this.z3 = z;
        this.s0 = str;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S1210000_38(UserPandaFragment userPandaFragment, UserPandaFragment userPandaFragment2, boolean z, Function0<Unit> function0, String str) {
        super(1);
        this.$t = str;
        this.l2 = userPandaFragment;
        this.z3 = userPandaFragment2;
        this.l1 = z;
        this.s0 = function0;
    }
}
