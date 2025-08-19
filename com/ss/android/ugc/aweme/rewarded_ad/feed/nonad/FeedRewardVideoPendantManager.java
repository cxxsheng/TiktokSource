package com.ss.android.ugc.aweme.rewarded_ad.feed.nonad;

import X.AnonymousClass0195;
import X.C0LPF;
import X.C1223610hq0;
import X.C197303121i;
import X.C19AK;
import X.C19AO;
import X.C19AW;
import Y.AObjectS138S0300000_44;
import Y.AObjectS181S0100000_44;
import android.net.Uri;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardPendantGuideView;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardPendantShowStyle;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class FeedRewardVideoPendantManager {
    public final RewardVideoDualWidgetInfo LIZ;
    public final FragmentActivity LIZIZ;
    public FeedAdRewardPendantGuideView LIZJ;
    public FeedAdRewardLynxPendant LIZLLL;
    public C19AO LJ;
    public FeedAdRewardPendantShowStyle LJFF;
    public int LJI;
    public boolean LJII;
    public Disposable LJIIIIZZ;
    public final Lazy LJIIIZ;
    public AObjectS138S0300000_44 LJIIJ;
    public final Lazy LJIIJJI;
    public final AObjectS181S0100000_44 LJIIL;
    public final AObjectS181S0100000_44 LJIILIIL;

    public final void LIZIZ() {
        C19AO c19ao = this.LJ;
        if (c19ao != null) {
            c19ao.b.removeObserver(this.LJIIL);
            c19ao.c.removeObserver(this.LJIILIIL);
            c19ao.Yk1();
        }
        Disposable disposable = this.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIIIZZ = null;
        FeedAdRewardLynxPendant feedAdRewardLynxPendant = this.LIZLLL;
        if (feedAdRewardLynxPendant != null) {
            Object visibilityChangeListener = this.LJIIJJI.getValue();
            Intrinsics.checkNotNullParameter(visibilityChangeListener, "visibilityChangeListener");
            feedAdRewardLynxPendant.i.remove(visibilityChangeListener);
        }
        this.LJII = false;
    }

    public final void LIZ(ViewGroup viewGroup) {
        C19AW c19aw;
        FeedAdRewardPendantGuideView feedAdRewardPendantGuideView = this.LIZJ;
        if (feedAdRewardPendantGuideView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, feedAdRewardPendantGuideView);
            feedAdRewardPendantGuideView.setCallback(null);
        }
        this.LIZJ = null;
        AObjectS138S0300000_44 aObjectS138S0300000_44 = this.LJIIJ;
        if (aObjectS138S0300000_44 != null && (c19aw = (C19AW) this.LJIIIZ.getValue()) != null) {
            c19aw.LIZIZ(aObjectS138S0300000_44);
        }
        this.LJIIJ = null;
    }

    public final void LIZJ(Function0<Unit> function0) {
        FeedAdRewardLynxPendant feedAdRewardLynxPendant = this.LIZLLL;
        if (feedAdRewardLynxPendant != null) {
            this.LJII = true;
            AObjectS181S0100000_44 aObjectS181S0100000_44 = new AObjectS181S0100000_44(this, 233);
            C19AW c19aw = (C19AW) this.LJIIIZ.getValue();
            if (c19aw != null) {
                c19aw.LIZ(this.LIZIZ, aObjectS181S0100000_44);
            }
            feedAdRewardLynxPendant.setVisibility(0);
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FeedRewardVideoPendantManager(RewardVideoDualWidgetInfo dualWidgetInfo, FragmentActivity activity) throws JSONException {
        GeckoClient normalGeckoXClient;
        Intrinsics.checkNotNullParameter(dualWidgetInfo, "dualWidgetInfo");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = dualWidgetInfo;
        this.LIZIZ = activity;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 209, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        FeedAdRewardPendantShowStyle feedAdRewardPendantShowStyle = FeedAdRewardPendantShowStyle.SHOW_DIRECTLY;
        this.LJFF = feedAdRewardPendantShowStyle;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 535));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 536));
        this.LJIIJJI = lazy;
        this.LJIIL = new AObjectS181S0100000_44(this, 232);
        this.LJIILIIL = new AObjectS181S0100000_44(this, 234);
        int i = FeedAdRewardLynxPendant.j;
        FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ = C1223610hq0.LIZ(activity, R.id.ij0, iRoundToInt, iRoundToInt2);
        if (feedAdRewardLynxPendantLIZ != null) {
            Uri.Builder builderBuildUpon = Uri.parse(dualWidgetInfo.getUri()).buildUpon();
            builderBuildUpon.appendQueryParameter("is_non_ad", ProfileManager.VERSION);
            feedAdRewardLynxPendantLIZ.LIZ(builderBuildUpon.build().toString());
        } else {
            feedAdRewardLynxPendantLIZ = null;
        }
        this.LIZLLL = feedAdRewardLynxPendantLIZ;
        if (feedAdRewardLynxPendantLIZ != null) {
            Object visibilityChangeListener = lazy.getValue();
            Intrinsics.checkNotNullParameter(visibilityChangeListener, "visibilityChangeListener");
            feedAdRewardLynxPendantLIZ.i.add(visibilityChangeListener);
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("taskId", dualWidgetInfo.getLogId());
            jSONObject.putOpt("data", dualWidgetInfo.getRawData());
            feedAdRewardLynxPendantLIZ.LIZLLL("inspire.feedRewardPendantOnDataChange", jSONObject);
        }
        if (!C19AK.LIZ() && (normalGeckoXClient = GeckoUtils.getNormalGeckoXClient()) != null) {
            normalGeckoXClient.checkUpdateTarget(CollectionsKt__CollectionsJVMKt.listOf("aweme_lite_commerce_widget_resource"), new C197303121i());
        }
        if (!dualWidgetInfo.getEnableMaskGuide()) {
            this.LJFF = feedAdRewardPendantShowStyle;
        }
        int iLJ = AnonymousClass0195.LIZ().LJ();
        Keva repo = Keva.getRepo("feed_ad_reward_pendant");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LJFF = new C0LPF(repo, iLJ).LIZ(dualWidgetInfo.getLogId()) <= iLJ ? FeedAdRewardPendantShowStyle.SHOW_GUIDE : feedAdRewardPendantShowStyle;
    }

    public final void LIZLLL(int i, Integer num, String str) throws JSONException {
        FeedAdRewardLynxPendant feedAdRewardLynxPendant = this.LIZLLL;
        if (feedAdRewardLynxPendant != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("taskId", this.LIZ.getLogId());
            jSONObject.putOpt("status", Integer.valueOf(i));
            jSONObject.putOpt("inspireNum", num);
            jSONObject.putOpt("errorMsg", str);
            feedAdRewardLynxPendant.LIZLLL("inspire.feedRewardPendantOnStatusUpdate", jSONObject);
        }
    }
}
