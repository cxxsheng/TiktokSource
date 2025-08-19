package com.ss.android.ugc.aweme.playlet.uimodule;

import X.C1535710pxO;
import X.C1697090u9g;
import X.C818150VwQ;
import X.C920703c2;
import Y.AObserverS236S0100000_2;
import android.app.Application;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class PlayletOutDescCardPresenter extends C818150VwQ {
    public C1535710pxO a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 406));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 407));

    public static abstract class CardLabel {
        public final List<String> LIZ;
        public final int LIZIZ;

        public final String LIZ() {
            List<String> list = this.LIZ;
            if (list != null && list.size() > 1) {
                return CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, " ", null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(247), 30, null);
            }
            List<String> list2 = this.LIZ;
            if (list2 != null) {
                return (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
            }
            return null;
        }

        public CardLabel(List list, int i) {
            this.LIZ = list;
            this.LIZIZ = i;
        }
    }

    public final void W() throws JSONException {
        String seriesId;
        String aid;
        String str = (String) PlayletOutDescPopSchemaSetting.LIZ.getValue();
        String eventType = this.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        Uri.Builder builderBuildUpon = Uri.parse(C1697090u9g.LJJIFFI(str, eventType, this.videoItemParams.getAweme(), null, 60)).buildUpon();
        Aweme aweme = this.videoItemParams.getAweme();
        String str2 = "";
        if (aweme == null || (seriesId = aweme.getSeriesId()) == null) {
            seriesId = "";
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("series_id", seriesId);
        Aweme aweme2 = this.videoItemParams.getAweme();
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            str2 = aid;
        }
        String string = builderAppendQueryParameter.appendQueryParameter("aweme_id", str2).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        JSONObject jSONObject = new JSONObject();
        Aweme aweme3 = this.videoItemParams.getAweme();
        if (aweme3 != null) {
            JSONObject jSONObject2 = FormatExtensionKtKt.toJSONObject(aweme3);
            for (String str3 : (String[]) PlayletOutDescPopDataSetting.LIZIZ.getValue()) {
                jSONObject.put(str3, jSONObject2.opt(str3));
            }
        }
        final FragmentActivity fragmentActivityLIZ = C920703c2.LIZ(getQContext());
        final Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("client_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        if (fragmentActivityLIZ != null) {
            AnnieX annieX = AnnieX.INSTANCE;
            Application application = fragmentActivityLIZ.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            annieX.getClass();
            AnnieX.LJFF(application).redirect(string, new IAnnieXRedirectProcessor.RedirectCallback() { // from class: com.ss.android.ugc.aweme.playlet.uimodule.PlayletOutDescCardPresenter$openLynxPopWithInitData$1
                @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                public final void onFail(int i, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                public final void onSuccess(String finalSchema) {
                    Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                    AnnieX annieX2 = AnnieX.INSTANCE;
                    ALambdaS254S0300000_31 aLambdaS254S0300000_31 = new ALambdaS254S0300000_31(fragmentActivityLIZ, (FragmentActivity) mapMapOf, (Map<String, ? extends Object>) this, (PlayletOutDescCardPresenter) 31);
                    annieX2.getClass();
                    C1535710pxO c1535710pxOLIZ = AnnieX.LIZ(aLambdaS254S0300000_31);
                    this.a = c1535710pxOLIZ;
                    c1535710pxOLIZ.LIZIZ(finalSchema);
                    c1535710pxOLIZ.LIZLLL("annie_x_dialog");
                }
            });
        }
    }

    public final void V(String str) {
        String eventType;
        Aweme aweme;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        C1697090u9g.LJIILJJIL(eventType, str, null, aweme, null);
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        super.observeVM(fragment);
        if (fragment != null && (feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)) != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS236S0100000_2(this, 38));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e7  */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel r13) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.uimodule.PlayletOutDescCardPresenter.onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public static boolean T(CardLabel cardLabel, CardLabel cardLabel2) {
        if (cardLabel != null) {
            if (cardLabel2 == null || cardLabel.LIZIZ != cardLabel2.LIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.playlet.uimodule.PlayletOutDescCardPresenter.CardLabel U(com.ss.android.ugc.aweme.feed.model.Aweme r11, com.ss.android.ugc.aweme.playlet.uimodule.PlayletOutDescCardPresenter.CardLabel r12) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.uimodule.PlayletOutDescCardPresenter.U(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.playlet.uimodule.PlayletOutDescCardPresenter$CardLabel):com.ss.android.ugc.aweme.playlet.uimodule.PlayletOutDescCardPresenter$CardLabel");
    }
}
