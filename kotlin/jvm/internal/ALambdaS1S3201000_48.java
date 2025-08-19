package kotlin.jvm.internal;

import X.C545970LMq;
import X.C821320W3r;
import X.C821330W3s;
import X.InterfaceC765190TtC;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS1S3201000_48 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S3201000_48 aLambdaS1S3201000_48, Object obj) {
        FacialState setState = (FacialState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        FacialState facialState = (FacialState) aLambdaS1S3201000_48.l3;
        return facialState.copy(facialState.isDarkMode, null, aLambdaS1S3201000_48.s2, facialState.contentBg, facialState.contentBgDefault, facialState.title, facialState.subNameTitle, facialState.subTitle, aLambdaS1S3201000_48.s1, Integer.valueOf(aLambdaS1S3201000_48.i5), facialState.btnTextAlpha, aLambdaS1S3201000_48.s0, (Drawable) aLambdaS1S3201000_48.l4, facialState.onCardClick, facialState.mobAttachCallback);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S3201000_48 aLambdaS1S3201000_48, Object obj) {
        String str;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        BaseResponse baseResponse = (BaseResponse) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = "";
        if (baseResponse == null || (serverTimeExtra = baseResponse.extra) == null || (str = serverTimeExtra.logid) == null) {
            str = "";
        }
        linkedHashMap.put("log_id", str);
        if (baseResponse.error_code == 0) {
            ((Aweme) aLambdaS1S3201000_48.l3).setDuetSetting(aLambdaS1S3201000_48.i5);
            ((Aweme) aLambdaS1S3201000_48.l3).setReactSetting(aLambdaS1S3201000_48.i5);
            InterfaceC765190TtC bridgeService = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getBridgeService();
            Aweme aweme = (Aweme) aLambdaS1S3201000_48.l3;
            bridgeService.getClass();
            EventBusWrapper.post(new C545970LMq(aweme));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "published");
            eventMapBuilderNewBuilder.appendParam("enter_from", "others");
            eventMapBuilderNewBuilder.appendParam("aweme_type", ((Aweme) aLambdaS1S3201000_48.l3).getAwemeType());
            eventMapBuilderNewBuilder.appendParam("to_status", aLambdaS1S3201000_48.s2);
            eventMapBuilderNewBuilder.appendParam("from_status", aLambdaS1S3201000_48.s1);
            String aid = ((Aweme) aLambdaS1S3201000_48.l3).getAid();
            if (aid != null) {
                str2 = aid;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str2);
            eventMapBuilderNewBuilder.appendParam("type", aLambdaS1S3201000_48.s0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("allow_duet", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog$changeDuetRequest$1$1", "invoke", "(Lcom/ss/android/ugc/aweme/base/api/BaseResponse;)V", "0");
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.isVisibleAndPermissionDecoupled()) {
                ((Aweme) aLambdaS1S3201000_48.l3).setDuetIgnoreVisibility(true);
            }
            ((DuetAndDownloadPermissionDialog) aLambdaS1S3201000_48.l4).showToast(R.string.__res_0x7f116bd9);
            int i = aLambdaS1S3201000_48.i5;
            C821320W3r c821320W3r = new C821320W3r("awe_privacy_published_permission_change_result", 1, "duet");
            c821320W3r.LIZLLL = i;
            c821320W3r.LJI = linkedHashMap;
            privacyPermissionService.LJJIFFI(new C821330W3s(c821320W3r));
        } else {
            ((DuetAndDownloadPermissionDialog) aLambdaS1S3201000_48.l4).showToast(R.string.__res_0x7f116bd8);
            PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
            int i2 = aLambdaS1S3201000_48.i5;
            C821320W3r c821320W3r2 = new C821320W3r("awe_privacy_published_permission_change_result", 0, "duet");
            c821320W3r2.LIZLLL = i2;
            c821320W3r2.LJ = baseResponse.error_code;
            c821320W3r2.LJI = linkedHashMap;
            privacyPermissionService2.LJJIFFI(new C821330W3s(c821320W3r2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S3201000_48 aLambdaS1S3201000_48, Object obj) {
        if (((BaseResponse) obj).error_code == 0) {
            CrashlyticsWrapper.log("duet_share", "change " + ((Aweme) aLambdaS1S3201000_48.l3).getAid() + " item_share " + ((Aweme) aLambdaS1S3201000_48.l3).itemShare + "->" + aLambdaS1S3201000_48.i5);
            ((Aweme) aLambdaS1S3201000_48.l3).itemShare = Integer.valueOf(aLambdaS1S3201000_48.i5);
            InterfaceC765190TtC bridgeService = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getBridgeService();
            Aweme aweme = (Aweme) aLambdaS1S3201000_48.l3;
            bridgeService.getClass();
            EventBusWrapper.post(new C545970LMq(aweme));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "published");
            eventMapBuilderNewBuilder.appendParam("enter_from", "others");
            eventMapBuilderNewBuilder.appendParam("aweme_type", ((Aweme) aLambdaS1S3201000_48.l3).getAwemeType());
            eventMapBuilderNewBuilder.appendParam("to_status", aLambdaS1S3201000_48.s2);
            eventMapBuilderNewBuilder.appendParam("from_status", aLambdaS1S3201000_48.s1);
            String aid = ((Aweme) aLambdaS1S3201000_48.l3).getAid();
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("type", aLambdaS1S3201000_48.s0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("allow_share", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog$changeShareToDailyRequest$1$1", "invoke", "(Lcom/ss/android/ugc/aweme/base/api/BaseResponse;)V", "0");
            if (PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) {
                ((Aweme) aLambdaS1S3201000_48.l3).setShareIgnoreVisibility(true);
            }
            ((DuetAndDownloadPermissionDialog) aLambdaS1S3201000_48.l4).showToast(R.string.__res_0x7f116bd9);
        } else {
            ((DuetAndDownloadPermissionDialog) aLambdaS1S3201000_48.l4).showToast(R.string.__res_0x7f116bd8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S3201000_48(Aweme aweme, int i, String str, String str2, String str3, DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog, int i2) {
        super(1);
        this.$t = i2;
        this.l3 = aweme;
        this.i5 = i;
        this.s2 = str;
        this.s1 = str2;
        this.s0 = str3;
        this.l4 = duetAndDownloadPermissionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S3201000_48(FacialState facialState, String str, String str2, int i, String str3, Drawable drawable, int i2) {
        super(1);
        this.$t = i2;
        this.l3 = facialState;
        this.s2 = str;
        this.s1 = str2;
        this.i5 = i;
        this.s0 = str3;
        this.l4 = drawable;
    }
}
