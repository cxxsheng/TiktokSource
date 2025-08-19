package kotlin.jvm.internal;

import X.C19810812Wh;
import X.C19810912Wi;
import X.C19SF;
import X.C21505818zF;
import X.InterfaceC1565110qio;
import X.InterfaceC877700YOn;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.mannor.api.download.IMannorDownloadHandler;
import com.ss.android.mannor.method.download.MannorSubscribeDownloadAppAdMethod;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TrackerDescObserver;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.tt.miniapphost.ad.ctrl.draw.AdInfoData;
import com.tt.miniapphost.ad.mannor.BdpMannorAdService;
import com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ALambdaS66S0500000_44 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS66S0500000_44 aLambdaS66S0500000_44) {
        IMannorDownloadHandler iMannorDownloadHandler;
        ((MannorSubscribeDownloadAppAdMethod) aLambdaS66S0500000_44.l4).LIZLLL();
        C21505818zF c21505818zF = (C21505818zF) aLambdaS66S0500000_44.l2;
        if (c21505818zF != null && (iMannorDownloadHandler = c21505818zF.LJIILIIL) != null) {
            Context context = (Context) aLambdaS66S0500000_44.l0;
            JSONObject jSONObject = (JSONObject) aLambdaS66S0500000_44.l3;
            InterfaceC1565110qio interfaceC1565110qio = (InterfaceC1565110qio) aLambdaS66S0500000_44.l1;
            iMannorDownloadHandler.subscribe(context, jSONObject);
            interfaceC1565110qio.onSuccess(new JSONObject());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS66S0500000_44 aLambdaS66S0500000_44) {
        String buttonText;
        String learnMoreBgColor;
        try {
            AdData adData = ((AdInfoData) aLambdaS66S0500000_44.l0).adData;
            if (adData != null && (learnMoreBgColor = adData.getLearnMoreBgColor()) != null) {
                ((View) aLambdaS66S0500000_44.l3).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(learnMoreBgColor));
            }
            AdData adData2 = ((AdInfoData) aLambdaS66S0500000_44.l0).adData;
            if (adData2 != null && (buttonText = adData2.getButtonText()) != null) {
                ((InterfaceC877700YOn) aLambdaS66S0500000_44.l2).sendEvent("mannor.onButtonLinkUI", new JSONObject().put("text", buttonText));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.BdpMannorAdServiceImpl$doRenderOnDowngrade$1$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpMannorAdServiceImpl", e);
        }
        ((ViewGroup) aLambdaS66S0500000_44.l1).addView((View) aLambdaS66S0500000_44.l3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ViewGroup) aLambdaS66S0500000_44.l4, R.id._7z_res_0x7f0a05a2);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        BdpMannorAdService bdpMannorAdService = (BdpMannorAdService) BdpManager.getInst().getService(BdpMannorAdService.class);
        String adTag = MicroAppDrawAdView.Companion.getAdTag();
        String logExtraStr = ((AdInfoData) aLambdaS66S0500000_44.l0).logExtraStr;
        Intrinsics.checkNotNullExpressionValue(logExtraStr, "logExtraStr");
        AdData adData3 = ((AdInfoData) aLambdaS66S0500000_44.l0).adData;
        Intrinsics.checkNotNullExpressionValue(adData3, "adData");
        bdpMannorAdService.reportOtherEvent(adTag, "othershow", logExtraStr, "button", adData3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS66S0500000_44 aLambdaS66S0500000_44) {
        List<TextExtraStruct> textExtra;
        boolean z;
        String str;
        List<TextExtraStruct> list = (List) aLambdaS66S0500000_44.l3;
        CharSequence charSequence = (CharSequence) aLambdaS66S0500000_44.l0;
        MensaParams mensaParams = (MensaParams) aLambdaS66S0500000_44.l2;
        MensaContext mensaContext = (MensaContext) aLambdaS66S0500000_44.l1;
        TrackerDescObserver trackerDescObserver = (TrackerDescObserver) aLambdaS66S0500000_44.l4;
        for (TextExtraStruct textExtraStruct : list) {
            String hashTagName = textExtraStruct.getHashTagName();
            if (hashTagName != null && hashTagName.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                if (textExtraStruct.getType() == 1) {
                    char cCharAt = hashTagName.charAt(0);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('#');
                    sb.append(cCharAt);
                    if (StringsKt__StringsKt.indexOf$default(charSequence, StringBuilderCache.release(sb), 0, false, 6, (Object) null) >= 0) {
                        mensaParams.LJI().put(textExtraStruct.hashCode(), true);
                        Intrinsics.checkNotNull(textExtraStruct);
                        C19SF.LIZLLL(mensaContext, textExtraStruct);
                        if (textExtraStruct.isCommerce()) {
                            trackerDescObserver.getClass();
                            TrackerDescObserver.LJIILL(mensaContext, "btn", "ad_hashtag");
                        } else {
                            trackerDescObserver.getClass();
                            TrackerDescObserver.LJIILL(mensaContext, "btn", "hashtag");
                        }
                    }
                }
            } else if (textExtraStruct.getType() == 0) {
                mensaParams.LJI().put(textExtraStruct.hashCode(), true);
                int subtype = textExtraStruct.getSubtype();
                if (subtype != 1) {
                    if (subtype != 2 && subtype != 5 && subtype != 9) {
                        str = "at";
                    } else {
                        str = UGCMonitor.EVENT_COMMENT;
                    }
                } else {
                    str = "co_shoot";
                }
                trackerDescObserver.getClass();
                TrackerDescObserver.LJIILL(mensaContext, "btn", str);
            } else if (textExtraStruct.getType() == 5 || textExtraStruct.getType() == 65285) {
                mensaParams.LJI().put(textExtraStruct.hashCode(), true);
                trackerDescObserver.getClass();
                TrackerDescObserver.LJIILL(mensaContext, "btn", "search_words");
            }
        }
        Aweme aweme = ((MensaParams) aLambdaS66S0500000_44.l2).LIZ;
        if (aweme == null) {
            return null;
        }
        if (aweme.isAd() && (textExtra = aweme.getTextExtra()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : textExtra) {
                if (((TextExtraStruct) obj).getType() == 1) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                c19810812WhLIZ.LIZIZ = "othershow";
                c19810812WhLIZ.LJ(aweme);
                c19810812WhLIZ.LIZ = "draw_ad";
                c19810812WhLIZ.LJIIIZ("hashtag");
                c19810812WhLIZ.LJIIJ(null);
                return aweme;
            }
        }
        return aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS66S0500000_44(List list, List<TextExtraStruct> list2, MensaParams mensaParams, CharSequence charSequence, MensaContext mensaContext, TrackerDescObserver trackerDescObserver) {
        super(0);
        this.$t = trackerDescObserver;
        this.l3 = list;
        this.l2 = list2;
        this.l0 = mensaParams;
        this.l1 = charSequence;
        this.l4 = mensaContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0500000_44(MannorSubscribeDownloadAppAdMethod mannorSubscribeDownloadAppAdMethod, C21505818zF c21505818zF, Context context, JSONObject jSONObject, InterfaceC1565110qio interfaceC1565110qio, int i) {
        super(0);
        this.$t = i;
        this.l4 = mannorSubscribeDownloadAppAdMethod;
        this.l2 = c21505818zF;
        this.l0 = context;
        this.l3 = jSONObject;
        this.l1 = interfaceC1565110qio;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0500000_44(AdInfoData adInfoData, ViewGroup viewGroup, View view, ViewGroup viewGroup2, InterfaceC877700YOn interfaceC877700YOn, int i) {
        super(0);
        this.$t = i;
        this.l0 = adInfoData;
        this.l1 = viewGroup;
        this.l3 = view;
        this.l4 = viewGroup2;
        this.l2 = interfaceC877700YOn;
    }
}
