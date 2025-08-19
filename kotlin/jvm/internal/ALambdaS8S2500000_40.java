package kotlin.jvm.internal;

import X.C1062680deR;
import X.C14A8;
import X.C14AA;
import android.app.Activity;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggViewModel;
import com.ss.android.ugc.aweme.feed.quick.component.digg.GlobalDiggStateManager;
import com.ss.android.ugc.aweme.feed.quick.component.digg.util.DiggGroupEventListeners;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes36.dex */
public class ALambdaS8S2500000_40 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S2500000_40 aLambdaS8S2500000_40) throws JSONException {
        DiggViewModel diggViewModel = (DiggViewModel) aLambdaS8S2500000_40.l6;
        Aweme aweme = (Aweme) aLambdaS8S2500000_40.l3;
        DiggAction diggAction = DiggAction.DIGG;
        diggViewModel.bl1(aweme, diggAction, aLambdaS8S2500000_40.s0, aLambdaS8S2500000_40.s1);
        ((DiggViewModel) aLambdaS8S2500000_40.l6).cl1((Aweme) aLambdaS8S2500000_40.l3, diggAction, aLambdaS8S2500000_40.s0, aLambdaS8S2500000_40.s1);
        ((DiggViewModel) aLambdaS8S2500000_40.l6).i.LJII(diggAction);
        final C1062680deR value = ((DiggViewModel) aLambdaS8S2500000_40.l6).al1().getValue();
        if (value != null && !value.LIZIZ) {
            final C1062680deR c1062680deRLIZ = ((C1062680deR) aLambdaS8S2500000_40.l5).LIZ();
            ((DiggViewModel) aLambdaS8S2500000_40.l6).h.postValue(c1062680deRLIZ);
            if (((Aweme) aLambdaS8S2500000_40.l3).getAwemeType() == 34) {
                FeedRawAdLogServiceImpl.LJLLI().LJJLIIJ((Activity) aLambdaS8S2500000_40.l2, (Aweme) aLambdaS8S2500000_40.l3);
                Function2 function2 = (Function2) aLambdaS8S2500000_40.l4;
                if (function2 != null) {
                    function2.invoke(Boolean.TRUE, "digg native adx ad onSuccess");
                }
            } else {
                Aweme aweme2 = (Aweme) aLambdaS8S2500000_40.l3;
                final String str = aLambdaS8S2500000_40.s0;
                final DiggViewModel diggViewModel2 = (DiggViewModel) aLambdaS8S2500000_40.l6;
                final String str2 = aLambdaS8S2500000_40.s1;
                final Function2 function22 = (Function2) aLambdaS8S2500000_40.l4;
                final Activity activity = (Activity) aLambdaS8S2500000_40.l2;
                C14A8.LIZ(aweme2, diggAction, str, new C14AA() { // from class: X.14Bw
                    @Override // X.C14AA
                    public final void LIZIZ(Aweme aweme3, DiggAction action) throws JSONException {
                        Intrinsics.checkNotNullParameter(aweme3, "aweme");
                        Intrinsics.checkNotNullParameter(action, "action");
                        DiggGroupEventListeners diggGroupEventListeners = diggViewModel2.i;
                        DiggAction diggAction2 = DiggAction.DIGG;
                        diggGroupEventListeners.LJFF(aweme3, diggAction2);
                        diggViewModel2.i.LJIIIIZZ(aweme3, diggAction2);
                        WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
                        String aid = aweme3.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        GlobalDiggStateManager.LJ(aid, c1062680deRLIZ, str, str2);
                        Function2<Boolean, String, Unit> function23 = function22;
                        if (function23 != null) {
                            function23.invoke(Boolean.TRUE, "request digg onSuccess");
                        }
                    }

                    @Override // X.C14AA
                    public final void LIZ(final Aweme aweme3, DiggAction action, final Exception exc) throws JSONException {
                        Intrinsics.checkNotNullParameter(aweme3, "aweme");
                        Intrinsics.checkNotNullParameter(action, "action");
                        diggViewModel2.h.postValue(value);
                        DiggGroupEventListeners diggGroupEventListeners = diggViewModel2.i;
                        DiggAction diggAction2 = DiggAction.DIGG;
                        diggGroupEventListeners.LIZ(aweme3, diggAction2, exc);
                        if (Intrinsics.areEqual(str, "homepage_hot")) {
                            final Activity activity2 = activity;
                            final DiggViewModel diggViewModel3 = diggViewModel2;
                            final String str3 = str2;
                            final Function2<Boolean, String, Unit> function23 = function22;
                            if (!C813750VpK.LIZ(activity2, exc, new SingleObserver<String>() { // from class: X.14Bx
                                @Override // io.reactivex.SingleObserver
                                public final void onSubscribe(Disposable d) {
                                    Intrinsics.checkNotNullParameter(d, "d");
                                    diggViewModel3.f.add(d);
                                }

                                @Override // io.reactivex.SingleObserver
                                public final void onError(Throwable e) throws JSONException {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    diggViewModel3.i.LJ(aweme3, DiggAction.DIGG, exc);
                                    Function2<Boolean, String, Unit> function24 = function23;
                                    if (function24 != null) {
                                        function24.invoke(Boolean.FALSE, "request digg onFailure");
                                    }
                                }

                                @Override // io.reactivex.SingleObserver
                                public final void onSuccess(String t2) {
                                    Intrinsics.checkNotNullParameter(t2, "t");
                                    diggViewModel3.Yk1(activity2, str3, function23);
                                }
                            })) {
                                diggViewModel2.i.LJ(aweme3, diggAction2, exc);
                                Function2<Boolean, String, Unit> function24 = function22;
                                if (function24 != null) {
                                    function24.invoke(Boolean.FALSE, "request digg onFailure");
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        diggViewModel2.i.LJ(aweme3, diggAction2, exc);
                        Function2<Boolean, String, Unit> function25 = function22;
                        if (function25 == null) {
                            return;
                        }
                        function25.invoke(Boolean.FALSE, "request digg onFailure");
                    }
                });
                ((DiggViewModel) aLambdaS8S2500000_40.l6).i.LIZLLL((Aweme) aLambdaS8S2500000_40.l3, diggAction);
            }
        } else {
            Function2 function23 = (Function2) aLambdaS8S2500000_40.l4;
            if (function23 != null) {
                function23.invoke(Boolean.FALSE, "digg state error, already digged");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S2500000_40 aLambdaS8S2500000_40) throws JSONException {
        DiggViewModel diggViewModel = (DiggViewModel) aLambdaS8S2500000_40.l6;
        Aweme aweme = (Aweme) aLambdaS8S2500000_40.l3;
        DiggAction diggAction = DiggAction.UNDIGG;
        diggViewModel.bl1(aweme, diggAction, aLambdaS8S2500000_40.s0, aLambdaS8S2500000_40.s1);
        ((DiggViewModel) aLambdaS8S2500000_40.l6).cl1((Aweme) aLambdaS8S2500000_40.l3, diggAction, aLambdaS8S2500000_40.s0, aLambdaS8S2500000_40.s1);
        ((DiggViewModel) aLambdaS8S2500000_40.l6).i.LJII(diggAction);
        final C1062680deR value = ((DiggViewModel) aLambdaS8S2500000_40.l6).al1().getValue();
        if (value != null && value.LIZIZ) {
            final C1062680deR c1062680deRLIZLLL = ((C1062680deR) aLambdaS8S2500000_40.l5).LIZLLL();
            ((DiggViewModel) aLambdaS8S2500000_40.l6).h.postValue(c1062680deRLIZLLL);
            if (((Aweme) aLambdaS8S2500000_40.l3).getAwemeType() == 34) {
                FeedRawAdLogServiceImpl.LJLLI().LJLJLJ((Activity) aLambdaS8S2500000_40.l2, (Aweme) aLambdaS8S2500000_40.l3);
                Function2 function2 = (Function2) aLambdaS8S2500000_40.l4;
                if (function2 != null) {
                    function2.invoke(Boolean.TRUE, "unDigg native adx ad onSuccess");
                }
            } else {
                Aweme aweme2 = (Aweme) aLambdaS8S2500000_40.l3;
                final String str = aLambdaS8S2500000_40.s0;
                final DiggViewModel diggViewModel2 = (DiggViewModel) aLambdaS8S2500000_40.l6;
                final String str2 = aLambdaS8S2500000_40.s1;
                final Function2 function22 = (Function2) aLambdaS8S2500000_40.l4;
                C14A8.LIZ(aweme2, diggAction, str, new C14AA() { // from class: X.14Bv
                    @Override // X.C14AA
                    public final void LIZIZ(Aweme aweme3, DiggAction action) throws JSONException {
                        Intrinsics.checkNotNullParameter(aweme3, "aweme");
                        Intrinsics.checkNotNullParameter(action, "action");
                        DiggGroupEventListeners diggGroupEventListeners = diggViewModel2.i;
                        DiggAction diggAction2 = DiggAction.UNDIGG;
                        diggGroupEventListeners.LJFF(aweme3, diggAction2);
                        diggViewModel2.i.LJIIIIZZ(aweme3, diggAction2);
                        WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
                        String aid = aweme3.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        GlobalDiggStateManager.LJ(aid, c1062680deRLIZLLL, str, str2);
                        Function2<Boolean, String, Unit> function23 = function22;
                        if (function23 != null) {
                            function23.invoke(Boolean.TRUE, "request unDigg onSuccess");
                        }
                    }

                    @Override // X.C14AA
                    public final void LIZ(Aweme aweme3, DiggAction action, Exception exc) throws JSONException {
                        Intrinsics.checkNotNullParameter(aweme3, "aweme");
                        Intrinsics.checkNotNullParameter(action, "action");
                        diggViewModel2.h.postValue(value);
                        diggViewModel2.i.LIZ(aweme3, action, exc);
                        diggViewModel2.i.LJ(aweme3, DiggAction.UNDIGG, exc);
                        Function2<Boolean, String, Unit> function23 = function22;
                        if (function23 != null) {
                            function23.invoke(Boolean.TRUE, "request unDigg onFailure");
                        }
                    }
                });
                ((DiggViewModel) aLambdaS8S2500000_40.l6).i.LIZLLL((Aweme) aLambdaS8S2500000_40.l3, diggAction);
            }
        } else {
            Function2 function23 = (Function2) aLambdaS8S2500000_40.l4;
            if (function23 != null) {
                function23.invoke(Boolean.FALSE, "digg state error, already unDigged");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S2500000_40(DiggViewModel diggViewModel, DiggViewModel diggViewModel2, Aweme aweme, String str, String str2, Function2<? super Boolean, ? super String, Unit> function2, C1062680deR c1062680deR, Activity activity) {
        super(0);
        this.$t = activity;
        this.l6 = diggViewModel;
        this.l3 = diggViewModel2;
        this.s0 = aweme;
        this.s1 = str;
        this.l4 = str2;
        this.l5 = function2;
        this.l2 = c1062680deR;
    }
}
