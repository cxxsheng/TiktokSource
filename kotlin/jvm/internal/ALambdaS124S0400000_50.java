package kotlin.jvm.internal;

import X.AbstractC2301711EwQ;
import X.AbstractC2325061Fsz;
import X.C1483450ob6;
import X.C14S8;
import X.C1919380zwD;
import X.C1F5J;
import X.C2305221F4z;
import X.C2305481F5z;
import X.C2324411Frw;
import X.C2324941Fsn;
import X.C937270aOA;
import X.InterfaceC19788512Ns;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.android.live.browser.schema.core.RedirectRuleSettingsHandler;
import com.bytedance.android.live.schema.api.WebcastRedirect;
import com.bytedance.android.live.schema.api.WebcastRedirectException;
import com.bytedance.android.live.schema.api.WebcastRedirectReportInfo;
import com.bytedance.android.live.schema.poll.RedirectPollHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.salamander.anniex.AnnieXRedirectImplProcessor;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render.MessageMoreCardRenderAITask;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveMoreRecommendCardDataItem;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS124S0400000_50 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS124S0400000_50 aLambdaS124S0400000_50, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("resumed_page", ((Ref.ObjectRef) aLambdaS124S0400000_50.l3).element);
        jSONObject.put("resumed_btm_page", ((Ref.ObjectRef) aLambdaS124S0400000_50.l2).element);
        Regex regex = BtmFormatUtils.LIZ;
        jSONObject.put("btm", BtmFormatUtils.LJII(((BtmItem) aLambdaS124S0400000_50.l0).getBtm()));
        jSONObject.put("last_btm", BtmFormatUtils.LJII((String) ((Ref.ObjectRef) aLambdaS124S0400000_50.l1).element));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [T, X.1F5z, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS124S0400000_50 aLambdaS124S0400000_50, Object obj) {
        ?? output = (C2305481F5z) obj;
        Intrinsics.checkNotNullParameter(output, "output");
        ((Ref.ObjectRef) aLambdaS124S0400000_50.l1).element = output;
        ((Function1) aLambdaS124S0400000_50.l2).invoke(new ALambdaS522S0200000_50((Ref.ObjectRef) aLambdaS124S0400000_50.l0, (Ref.ObjectRef<Function1<Integer, Unit>>) aLambdaS124S0400000_50.l3, (AnnieXRedirectImplProcessor) 18));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS124S0400000_50 aLambdaS124S0400000_50, Object obj) {
        C2305221F4z c2305221F4z = (C2305221F4z) obj;
        ((WebcastRedirectReportInfo) aLambdaS124S0400000_50.l2).LIZ("ugsettings_exist", ProfileManager.VERSION);
        Intrinsics.checkNotNull(c2305221F4z);
        C1919380zwD c1919380zwDLIZ = new RedirectRuleSettingsHandler(c2305221F4z, (WebcastRedirectReportInfo) aLambdaS124S0400000_50.l2).LIZ(((C1F5J) aLambdaS124S0400000_50.l1).LIZIZ);
        if (c1919380zwDLIZ != null) {
            WebcastRedirectReportInfo webcastRedirectReportInfo = (WebcastRedirectReportInfo) aLambdaS124S0400000_50.l2;
            Function1 function1 = (Function1) aLambdaS124S0400000_50.l3;
            webcastRedirectReportInfo.LIZ("get_type", "local");
            function1.invoke(c1919380zwDLIZ);
        } else {
            ((Function3) aLambdaS124S0400000_50.l0).invoke(1001, "UG Settings exists", Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS124S0400000_50 aLambdaS124S0400000_50, Object obj) {
        C2324941Fsn saveHistoryData = (C2324941Fsn) obj;
        Intrinsics.checkNotNullParameter(saveHistoryData, "$this$saveHistoryData");
        C14S8 c14s8 = (C14S8) aLambdaS124S0400000_50.l1;
        List list = (List) aLambdaS124S0400000_50.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((AbstractC2325061Fsz) it.next()).LIZ()));
        }
        return new HistoryReceiveMoreRecommendCardDataItem(c14s8, arrayList, ((C2324411Frw) aLambdaS124S0400000_50.l2).LJIIJ, ((MessageMoreCardRenderAITask) aLambdaS124S0400000_50.l3).LIZLLL.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS124S0400000_50 aLambdaS124S0400000_50, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        if (th instanceof WebcastRedirectException) {
            StringWriter stringWriter = new StringWriter();
            WebcastRedirect webcastRedirect = (WebcastRedirect) aLambdaS124S0400000_50.l2;
            PrintWriter printWriter = new PrintWriter(stringWriter);
            webcastRedirect.getClass();
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                String message = cause.getMessage();
                if (message != null && message.length() != 0) {
                    printWriter.print(" | ");
                    printWriter.print(cause.getMessage());
                }
            }
            String string = stringWriter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            InterfaceC19788512Ns interfaceC19788512Ns = (InterfaceC19788512Ns) aLambdaS124S0400000_50.l0;
            if (interfaceC19788512Ns != null) {
                int code = ((WebcastRedirectException) th).getCode();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not match any redirect rule for ");
                sb.append(((C1F5J) aLambdaS124S0400000_50.l1).LIZ);
                interfaceC19788512Ns.onFail(code, StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("redirect FAILED: schema ");
            sb2.append(((C1F5J) aLambdaS124S0400000_50.l1).LIZ);
            sb2.append(", reason ");
            sb2.append(string);
            C937270aOA.LIZIZ("processor", StringBuilderCache.release(sb2), null);
            ((WebcastRedirect.WebcastRedirectProcessorImpl) aLambdaS124S0400000_50.l3).LIZIZ.LIZIZ().put("error", "0");
            ((WebcastRedirect.WebcastRedirectProcessorImpl) aLambdaS124S0400000_50.l3).LIZIZ.LIZIZ().put("failed_reason", string);
            ((WebcastRedirect.WebcastRedirectProcessorImpl) aLambdaS124S0400000_50.l3).LIZIZ.LIZIZ().put("poll_config", RedirectPollHelper.LIZ());
            ((WebcastRedirect.WebcastRedirectProcessorImpl) aLambdaS124S0400000_50.l3).LIZIZ.LIZJ().put(MiPushCommandMessage.KEY_REASON, string);
            WebcastRedirect webcastRedirect2 = (WebcastRedirect) aLambdaS124S0400000_50.l2;
            C1F5J c1f5j = (C1F5J) aLambdaS124S0400000_50.l1;
            webcastRedirect2.getClass();
            if (!c1f5j.equals(C1483450ob6.LIZ)) {
                ((WebcastRedirect) aLambdaS124S0400000_50.l2).LIZIZ((C1F5J) aLambdaS124S0400000_50.l1, ((WebcastRedirect.WebcastRedirectProcessorImpl) aLambdaS124S0400000_50.l3).LIZIZ);
                ((WebcastRedirect) aLambdaS124S0400000_50.l2).LIZ((C1F5J) aLambdaS124S0400000_50.l1, ((WebcastRedirect.WebcastRedirectProcessorImpl) aLambdaS124S0400000_50.l3).LIZIZ);
            }
        } else {
            StringWriter stringWriter2 = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter2));
            String string2 = stringWriter2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            InterfaceC19788512Ns interfaceC19788512Ns2 = (InterfaceC19788512Ns) aLambdaS124S0400000_50.l0;
            String str = "";
            if (interfaceC19788512Ns2 != null) {
                String message2 = th.getMessage();
                if (message2 == null) {
                    message2 = "";
                }
                interfaceC19788512Ns2.onFail(1000, message2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("unknown error, schema ");
            sb3.append(((C1F5J) aLambdaS124S0400000_50.l1).LIZ);
            C937270aOA.LIZIZ("processor", StringBuilderCache.release(sb3), th);
            ((WebcastRedirect.WebcastRedirectProcessorImpl) aLambdaS124S0400000_50.l3).LIZIZ.LIZIZ().put("error", ProfileManager.VERSION);
            Map<String, String> mapLIZIZ = ((WebcastRedirect.WebcastRedirectProcessorImpl) aLambdaS124S0400000_50.l3).LIZIZ.LIZIZ();
            String message3 = th.getMessage();
            if (message3 == null) {
                message3 = "";
            }
            mapLIZIZ.put("failed_reason", message3);
            ((WebcastRedirect.WebcastRedirectProcessorImpl) aLambdaS124S0400000_50.l3).LIZIZ.LIZIZ().put("poll_config", RedirectPollHelper.LIZ());
            Map<String, String> mapLIZJ = ((WebcastRedirect.WebcastRedirectProcessorImpl) aLambdaS124S0400000_50.l3).LIZIZ.LIZJ();
            String message4 = th.getMessage();
            if (message4 != null) {
                str = message4;
            }
            mapLIZJ.put(MiPushCommandMessage.KEY_REASON, str);
            ((WebcastRedirect.WebcastRedirectProcessorImpl) aLambdaS124S0400000_50.l3).LIZIZ.LIZJ().put("stackTrace", string2);
            WebcastRedirect webcastRedirect3 = (WebcastRedirect) aLambdaS124S0400000_50.l2;
            C1F5J c1f5j2 = (C1F5J) aLambdaS124S0400000_50.l1;
            webcastRedirect3.getClass();
            if (!c1f5j2.equals(C1483450ob6.LIZ)) {
                ((WebcastRedirect) aLambdaS124S0400000_50.l2).LIZIZ((C1F5J) aLambdaS124S0400000_50.l1, ((WebcastRedirect.WebcastRedirectProcessorImpl) aLambdaS124S0400000_50.l3).LIZIZ);
                ((WebcastRedirect) aLambdaS124S0400000_50.l2).LIZ((C1F5J) aLambdaS124S0400000_50.l1, ((WebcastRedirect.WebcastRedirectProcessorImpl) aLambdaS124S0400000_50.l3).LIZIZ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0400000_50(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, BtmItem btmItem, Ref.ObjectRef objectRef3, int i) {
        super(1);
        this.$t = i;
        this.l3 = objectRef;
        this.l2 = objectRef2;
        this.l0 = btmItem;
        this.l1 = objectRef3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS124S0400000_50(WebcastRedirectReportInfo webcastRedirectReportInfo, WebcastRedirectReportInfo webcastRedirectReportInfo2, C1F5J c1f5j, Function3<? super Integer, ? super String, ? super Boolean, Unit> function3, Function1<? super C1919380zwD, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = webcastRedirectReportInfo;
        this.l1 = webcastRedirectReportInfo2;
        this.l0 = c1f5j;
        this.l3 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS124S0400000_50(C14S8 c14s8, C14S8 c14s82, List<? extends AbstractC2301711EwQ> list, C2324411Frw c2324411Frw, MessageMoreCardRenderAITask messageMoreCardRenderAITask) {
        super(1);
        this.$t = messageMoreCardRenderAITask;
        this.l1 = c14s8;
        this.l0 = c14s82;
        this.l2 = list;
        this.l3 = c2324411Frw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS124S0400000_50(Ref.ObjectRef objectRef, Ref.ObjectRef<C2305481F5z> objectRef2, Function1<? super Function1<? super Boolean, ? extends Object>, Unit> function1, Ref.ObjectRef<Function1<Integer, Unit>> objectRef3, AnnieXRedirectImplProcessor annieXRedirectImplProcessor) {
        super(1);
        this.$t = annieXRedirectImplProcessor;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.l0 = function1;
        this.l3 = objectRef3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0400000_50(WebcastRedirect webcastRedirect, InterfaceC19788512Ns interfaceC19788512Ns, C1F5J c1f5j, WebcastRedirect.WebcastRedirectProcessorImpl webcastRedirectProcessorImpl, int i) {
        super(1);
        this.$t = i;
        this.l2 = webcastRedirect;
        this.l0 = interfaceC19788512Ns;
        this.l1 = c1f5j;
        this.l3 = webcastRedirectProcessorImpl;
    }
}
