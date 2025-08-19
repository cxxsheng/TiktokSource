package kotlin.jvm.internal;

import X.C1569310qpa;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.PreloadConfig;
import com.bytedance.ies.bullet.service.base.PreloadFontConfig;
import com.bytedance.ies.bullet.service.base.PreloadImageConfig;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.preload.PreLoadService;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.telvideo.AdEffect3dVideoTurnaroundComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS37S1101000_31 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S1101000_31 aLambdaS37S1101000_31) throws JSONException {
        boolean z;
        String aid;
        int i;
        JSONObject jSONObject;
        String str;
        String str2 = aLambdaS37S1101000_31.s0;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Object string = null;
        if (!z) {
            Uri uri = Uri.parse(aLambdaS37S1101000_31.s0);
            if (aLambdaS37S1101000_31.i2 == 1) {
                AdEffect3dVideoTurnaroundComponent adEffect3dVideoTurnaroundComponent = (AdEffect3dVideoTurnaroundComponent) aLambdaS37S1101000_31.l1;
                if (adEffect3dVideoTurnaroundComponent.H != null) {
                    Aweme aweme = adEffect3dVideoTurnaroundComponent.a.getAweme();
                    if (aweme == null || (aid = aweme.getAid()) == null) {
                        aid = "";
                    }
                    if (Intrinsics.areEqual("challenge", uri.getHost())) {
                        Uri.Builder builderBuildUpon = uri.buildUpon();
                        C1569310qpa c1569310qpa = ((AdEffect3dVideoTurnaroundComponent) aLambdaS37S1101000_31.l1).H;
                        if (c1569310qpa != null) {
                            str = c1569310qpa.LIZJ;
                        } else {
                            str = null;
                        }
                        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("feed_turnarounds_path", String.valueOf(str)).appendQueryParameter("feed_turnarounds", ProfileManager.VERSION);
                        C1569310qpa c1569310qpa2 = ((AdEffect3dVideoTurnaroundComponent) aLambdaS37S1101000_31.l1).H;
                        if (c1569310qpa2 != null) {
                            string = Integer.valueOf(c1569310qpa2.LIZIZ);
                        }
                        string = builderAppendQueryParameter.appendQueryParameter("feed_turnarounds_frame", String.valueOf(string)).appendQueryParameter("aweme_id", aid).toString();
                    } else {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("feed_turnarounds", 1);
                        C1569310qpa c1569310qpa3 = ((AdEffect3dVideoTurnaroundComponent) aLambdaS37S1101000_31.l1).H;
                        if (c1569310qpa3 != null) {
                            i = c1569310qpa3.LIZIZ;
                        } else {
                            i = 0;
                        }
                        jSONObject2.put("feed_turnarounds_frame", i);
                        jSONObject2.put("feed_turnarounds_view_id", R.id._27_res_0x7f0a04e2);
                        C1569310qpa c1569310qpa4 = ((AdEffect3dVideoTurnaroundComponent) aLambdaS37S1101000_31.l1).H;
                        if (c1569310qpa4 != null) {
                            string = c1569310qpa4.LIZJ;
                        }
                        jSONObject2.put("feed_turnarounds_path", String.valueOf(string));
                        jSONObject2.put("aweme_id", aid);
                        String queryParameter = uri.getQueryParameter("ad_ui_control_params");
                        if (queryParameter != null && queryParameter.length() != 0) {
                            jSONObject = new JSONObject(queryParameter);
                        } else {
                            jSONObject = new JSONObject();
                        }
                        jSONObject.put("feed_turnarounds_params", jSONObject2);
                        Intrinsics.checkNotNull(uri);
                        string = SchemaUtilsKt.removeQueryParameterSafely(uri, "ad_ui_control_params").buildUpon().appendQueryParameter("ad_ui_control_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).toString();
                    }
                }
            } else {
                string = aLambdaS37S1101000_31.s0;
            }
            Intrinsics.checkNotNull(string);
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S1101000_31 aLambdaS37S1101000_31) throws JSONException {
        String str;
        Object next;
        boolean z;
        String str2 = aLambdaS37S1101000_31.s0;
        if (((PreLoadService) aLambdaS37S1101000_31.l1).mUrlMap.containsKey(str2) && (str2 = ((PreLoadService) aLambdaS37S1101000_31.l1).mUrlMap.get(aLambdaS37S1101000_31.s0)) == null) {
            str2 = aLambdaS37S1101000_31.s0;
        }
        int i = aLambdaS37S1101000_31.i2;
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "font";
            }
        } else {
            str = "image";
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Set<Map.Entry<String, PreloadConfig>> setEntrySet = ((PreLoadService) aLambdaS37S1101000_31.l1).mPreloadConfigs.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "mPreloadConfigs.entries");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            List<PreloadImageConfig> image = ((PreloadConfig) entry.getValue()).getImage();
            if (image != null) {
                Iterator<T> it2 = image.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((PreloadImageConfig) next).getUrl(), str2)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
            } else {
                next = null;
            }
            boolean z2 = false;
            if (next != null) {
                z = true;
            } else {
                z = false;
            }
            booleanRef.element = z;
            if (!z) {
                List<PreloadFontConfig> font = ((PreloadConfig) entry.getValue()).getFont();
                if (font != null) {
                    Iterator<T> it3 = font.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next2 = it3.next();
                        if (Intrinsics.areEqual(((PreloadFontConfig) next2).getUrl(), str2)) {
                            if (next2 != null) {
                                z2 = true;
                            }
                        }
                    }
                }
                booleanRef.element = z2;
            }
        }
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ((PreLoadService) aLambdaS37S1101000_31.l1).getService(IMonitorReportService.class);
        if (iMonitorReportService == null) {
            return null;
        }
        ReportInfo reportInfo = new ReportInfo("bdx_resourceloader_fetch", null, null, null, null, Boolean.FALSE, null, null);
        reportInfo.setUrl(str2);
        reportInfo.setPlatform("unknown");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("res_from", "preloadCache");
        String str3 = ProfileManager.VERSION;
        jSONObject.put("res_memory", ProfileManager.VERSION);
        jSONObject.put("res_type", str);
        if (!booleanRef.element) {
            str3 = "0";
        }
        jSONObject.put("res_in_preload_config", str3);
        jSONObject.put("res_state", "success");
        reportInfo.setCategory(jSONObject);
        iMonitorReportService.report(reportInfo);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S1101000_31(String str, int i, AdEffect3dVideoTurnaroundComponent adEffect3dVideoTurnaroundComponent, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.l1 = adEffect3dVideoTurnaroundComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S1101000_31(String str, PreLoadService preLoadService, int i, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.l1 = preLoadService;
        this.i2 = i;
    }
}
