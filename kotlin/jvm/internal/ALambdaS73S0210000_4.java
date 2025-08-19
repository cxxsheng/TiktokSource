package kotlin.jvm.internal;

import X.C091O;
import X.C091P;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchBottomBarBugfixExperiment;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public class ALambdaS73S0210000_4 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS73S0210000_4 aLambdaS73S0210000_4) {
        AsyncQuery asyncQuery = (AsyncQuery) aLambdaS73S0210000_4.l0;
        asyncQuery.LJJ(new ALambdaS73S0210000_4(asyncQuery, (FeedSearchBaseBarPresenter) aLambdaS73S0210000_4.l1, aLambdaS73S0210000_4.z2, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS73S0210000_4 aLambdaS73S0210000_4) {
        String str;
        Object next;
        if (aLambdaS73S0210000_4.z2) {
            ((C091O) aLambdaS73S0210000_4.l0).onSuccess((List) aLambdaS73S0210000_4.l1);
        } else {
            C091O c091o = (C091O) aLambdaS73S0210000_4.l0;
            Iterator it = ((List) aLambdaS73S0210000_4.l1).iterator();
            while (true) {
                str = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (!((C091P) next).LIZ) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C091P c091p = (C091P) next;
            if (c091p != null) {
                str = c091p.LJ;
            }
            c091o.onFailure(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS73S0210000_4 aLambdaS73S0210000_4) throws Exception {
        String strLIZJ;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad;
        try {
            View viewLJJIJL = ((AsyncQuery) aLambdaS73S0210000_4.l0).LJIIJ(R.id.hp5).LJJIJL();
            if (viewLJJIJL != 0) {
                FeedSearchBaseBarPresenter feedSearchBaseBarPresenter = (FeedSearchBaseBarPresenter) aLambdaS73S0210000_4.l1;
                boolean z = aLambdaS73S0210000_4.z2;
                SearchBarModel searchBarModel = feedSearchBaseBarPresenter.C;
                if (searchBarModel != null) {
                    strLIZJ = searchBarModel.LIZJ();
                } else {
                    strLIZJ = null;
                }
                if (!z) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL, null);
                    viewLJJIJL.setClickable(false);
                    viewLJJIJL.setImportantForAccessibility(1);
                }
                if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                    lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsKt.arrayListOf(strLIZJ)));
                } else {
                    lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0813e6);
                }
                if (viewLJJIJL instanceof ImageView) {
                    lightenImageRequestBuilderLoad.intoImageView((ImageView) viewLJJIJL);
                } else if (viewLJJIJL instanceof ISmartImageView) {
                    lightenImageRequestBuilderLoad.into((ISmartImageView) viewLJJIJL);
                }
                lightenImageRequestBuilderLoad.display();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedSearchBaseBarPresenter$bindEndIcon$1$2$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ((FeedSearchBaseBarPresenter) aLambdaS73S0210000_4.l1).getClass();
            FeedSearchBaseBarPresenter.LJLLILLLL(2);
            EnsureManager.ensureNotReachHere("Search bar crash fixed.");
            ((FeedSearchBaseBarPresenter) aLambdaS73S0210000_4.l1).LJLL();
            if (!((Boolean) SearchBottomBarBugfixExperiment.LIZ.getValue()).booleanValue()) {
                throw e;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S0210000_4(AsyncQuery asyncQuery, FeedSearchBaseBarPresenter feedSearchBaseBarPresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = asyncQuery;
        this.l1 = feedSearchBaseBarPresenter;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS73S0210000_4(boolean z, boolean z2, C091O c091o, List<C091P> list) {
        super(0);
        this.$t = list;
        this.z2 = z;
        this.l0 = z2;
        this.l1 = c091o;
    }
}
