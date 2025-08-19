package kotlin.jvm.internal;

import X.C2249521CuR;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import com.ss.android.ugc.flow.api.SendMessageParam;
import com.ss.android.ugc.flow.api.VideoMessageParam;
import com.ss.android.ugc.flow.impl.FlowBizServiceImpl;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes44.dex */
public class ALambdaS17S2400000_48 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S2400000_48 aLambdaS17S2400000_48) throws JSONException {
        FlowBizServiceImpl flowBizServiceImpl = (FlowBizServiceImpl) aLambdaS17S2400000_48.l5;
        SharePackage sharePackage = (SharePackage) aLambdaS17S2400000_48.l4;
        IMContact iMContact = (IMContact) aLambdaS17S2400000_48.l3;
        String str = aLambdaS17S2400000_48.s0;
        String str2 = aLambdaS17S2400000_48.s1;
        Function1 function1 = (Function1) aLambdaS17S2400000_48.l2;
        flowBizServiceImpl.getClass();
        flowBizServiceImpl.LJII("share#sendMessage", false, false, new ALambdaS965S0100000_28(new ALambdaS17S2400000_48(sharePackage, (SharePackage) str, str2, (String) flowBizServiceImpl, (FlowBizServiceImpl) iMContact, (IMContact) function1, (Function1<? super C2249521CuR, Unit>) 1), (Function0<Unit>) 52));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S2400000_48 aLambdaS17S2400000_48) throws JSONException {
        String str;
        String str2;
        String str3;
        UrlModel urlModel;
        List<String> urlList;
        UrlModel urlModel2;
        List<String> urlList2;
        Object obj = ((SharePackage) aLambdaS17S2400000_48.l4).getExtras().get("extra_send_text");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMessage: content is ");
        sb.append(str);
        ALog.i("FlowBizServiceImpl", StringBuilderCache.release(sb));
        String string = ((SharePackage) aLambdaS17S2400000_48.l4).getExtras().getString("aweme_id");
        String str4 = "";
        if (string == null) {
            string = "";
        }
        Serializable serializable = ((SharePackage) aLambdaS17S2400000_48.l4).getExtras().getSerializable("video_cover");
        if (serializable == null || !(serializable instanceof UrlModel) || (urlModel2 = (UrlModel) serializable) == null || (urlList2 = urlModel2.getUrlList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) == null) {
            str2 = "";
        }
        String string2 = ((SharePackage) aLambdaS17S2400000_48.l4).getExtras().getString("author_id");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = ((SharePackage) aLambdaS17S2400000_48.l4).getExtras().getString("author_name");
        if (string3 == null) {
            string3 = "";
        }
        Serializable serializable2 = ((SharePackage) aLambdaS17S2400000_48.l4).getExtras().getSerializable("thumb_for_share");
        if (serializable2 == null || !(serializable2 instanceof UrlModel) || (urlModel = (UrlModel) serializable2) == null || (urlList = urlModel.getUrlList()) == null || (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
            str3 = "";
        }
        int i = ((SharePackage) aLambdaS17S2400000_48.l4).getExtras().getInt("aweme_type");
        if (StringExtKt.isNotNullOrEmpty(string)) {
            ALog.i("FlowBizServiceImpl", "sendMessage: send with video");
            IFlowPluginService iFlowPluginService = (IFlowPluginService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IFlowPluginService.class));
            if (iFlowPluginService != null) {
                String str5 = aLambdaS17S2400000_48.s0;
                String str6 = aLambdaS17S2400000_48.s1;
                VideoMessageParam videoMessageParam = new VideoMessageParam(str2, string2, string3, str3, Integer.valueOf(i));
                if (str != null) {
                    str4 = str;
                }
                iFlowPluginService.sendMessage(new SendMessageParam(str5, str6, string, videoMessageParam, str4, "share", new ALambdaS270S0300000_48((FlowBizServiceImpl) aLambdaS17S2400000_48.l5, (FlowBizServiceImpl) aLambdaS17S2400000_48.l3, (IMContact) aLambdaS17S2400000_48.l2, (Function1<? super C2249521CuR, Unit>) 27)));
            }
        } else if (StringExtKt.isNotNullOrEmpty(str)) {
            FlowBizServiceImpl flowBizServiceImpl = (FlowBizServiceImpl) aLambdaS17S2400000_48.l5;
            if (str != null) {
                str4 = str;
            }
            flowBizServiceImpl.LJIJJ(str4, (IMContact) aLambdaS17S2400000_48.l3, aLambdaS17S2400000_48.s0, aLambdaS17S2400000_48.s1, (Function1) aLambdaS17S2400000_48.l2);
        } else {
            ALog.i("FlowBizServiceImpl", "sendMessage: aid & content all empty");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S2400000_48(FlowBizServiceImpl flowBizServiceImpl, FlowBizServiceImpl flowBizServiceImpl2, SharePackage sharePackage, IMContact iMContact, String str, String str2, Function1<? super C2249521CuR, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l5 = flowBizServiceImpl;
        this.l4 = flowBizServiceImpl2;
        this.l3 = sharePackage;
        this.s0 = iMContact;
        this.s1 = str;
        this.l2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S2400000_48(SharePackage sharePackage, SharePackage sharePackage2, String str, String str2, FlowBizServiceImpl flowBizServiceImpl, IMContact iMContact, Function1<? super C2249521CuR, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l4 = sharePackage;
        this.s0 = sharePackage2;
        this.s1 = str;
        this.l5 = str2;
        this.l3 = flowBizServiceImpl;
        this.l2 = iMContact;
    }
}
