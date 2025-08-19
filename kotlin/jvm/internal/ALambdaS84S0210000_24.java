package kotlin.jvm.internal;

import X.C1083570eC8;
import Y.ACallableS411S0100000_24;
import Y.AContinuationS309S0200000_24;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public class ALambdaS84S0210000_24 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS84S0210000_24 aLambdaS84S0210000_24) {
        boolean z;
        LongPressPanelViewModel longPressPanelViewModelLIZLLL;
        MutableLiveData<String> mutableLiveData;
        C1083570eC8 c1083570eC8 = (C1083570eC8) aLambdaS84S0210000_24.l1;
        if (PrivacyPermissionService.LIZIZ.LJII(c1083570eC8.LIZ) && aLambdaS84S0210000_24.z2) {
            z = true;
        } else {
            z = false;
        }
        c1083570eC8.LJIIIZ = z;
        if (Intrinsics.areEqual(((C1083570eC8) aLambdaS84S0210000_24.l1).LJIIL, "text") && C1083570eC8.LJIILIIL.get(((C1083570eC8) aLambdaS84S0210000_24.l1).LIZ.getAid()) == null) {
            C1083570eC8 c1083570eC82 = (C1083570eC8) aLambdaS84S0210000_24.l1;
            View view = (View) aLambdaS84S0210000_24.l0;
            c1083570eC82.getClass();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                DmtToast.makeNegativeToast(appContextManager.getApplicationContext(), R.string.network_unavailable).show();
            } else {
                Task.callInBackground(new ACallableS411S0100000_24(c1083570eC82, 15)).continueWith(new AContinuationS309S0200000_24(c1083570eC82, view, 2), Task.UI_THREAD_EXECUTOR);
            }
        } else {
            ((C1083570eC8) aLambdaS84S0210000_24.l1).LIZ((View) aLambdaS84S0210000_24.l0);
            C1083570eC8 c1083570eC83 = (C1083570eC8) aLambdaS84S0210000_24.l1;
            if (c1083570eC83.LJIIJJI && (longPressPanelViewModelLIZLLL = c1083570eC83.LIZJ.LIZLLL()) != null && (mutableLiveData = longPressPanelViewModelLIZLLL.a) != null) {
                mutableLiveData.postValue("button");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS84S0210000_24 r5) {
        /*
            java.lang.Object r2 = r5.l1
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction r2 = (com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction) r2
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.b
            boolean r0 = r1.LJII(r0)
            if (r0 == 0) goto La5
            boolean r0 = r5.z2
            if (r0 == 0) goto La5
            r0 = 1
        L13:
            r2.f10111m = r0
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction r0 = (com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction) r0
            X.0eCA r0 = r0.r
            if (r0 == 0) goto L20
            r0.LIZ()
        L20:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction r0 = (com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction) r0
            java.lang.String r1 = r0.q
            java.lang.String r0 = "text"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L85
            android.util.LruCache<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction.f10110t
            android.util.LruCache<java.lang.String, java.lang.String> r1 = com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction.f10110t
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction r0 = (com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.b
            if (r0 == 0) goto L83
            java.lang.String r0 = r0.getAid()
        L3e:
            java.lang.Object r0 = r1.get(r0)
            if (r0 != 0) goto L85
            java.lang.Object r4 = r5.l1
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction r4 = (com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction) r4
            java.lang.Object r3 = r5.l0
            android.view.View r3 = (android.view.View) r3
            r4.getClass()
            com.bytedance.ies.ugc.appcontext.AppContextManager r1 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r1.getApplicationContext()
            boolean r0 = com.ss.android.common.util.NetworkUtils.isNetworkAvailable(r0)
            if (r0 != 0) goto L6c
            android.content.Context r1 = r1.getApplicationContext()
            r0 = 2131845674(0x7f11622a, float:1.9324776E38)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNegativeToast(r1, r0)
            r0.show()
        L69:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6c:
            Y.ACallableS411S0100000_24 r1 = new Y.ACallableS411S0100000_24
            r0 = 19
            r1.<init>(r4, r0)
            bolts.Task r2 = bolts.Task.callInBackground(r1)
            Y.AContinuationS309S0200000_24 r1 = new Y.AContinuationS309S0200000_24
            r0 = 3
            r1.<init>(r4, r3, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            r2.continueWith(r1, r0)
            goto L69
        L83:
            r0 = 0
            goto L3e
        L85:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction r0 = (com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction) r0
            r0.getClass()
            java.lang.Object r1 = r5.l1
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction r1 = (com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction) r1
            java.lang.Object r0 = r5.l0
            android.view.View r0 = (android.view.View) r0
            r1.LIZ(r0)
            java.lang.Object r1 = r5.l1
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction r1 = (com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction) r1
            boolean r0 = r1.o
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager r0 = r1.h
            r0.LJJJJI()
            goto L69
        La5:
            r0 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS84S0210000_24.invoke$1(kotlin.jvm.internal.ALambdaS84S0210000_24):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0210000_24(IMShareAction iMShareAction, boolean z, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMShareAction;
        this.z2 = z;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0210000_24(C1083570eC8 c1083570eC8, boolean z, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1083570eC8;
        this.z2 = z;
        this.l0 = view;
    }
}
