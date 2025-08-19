package kotlin.jvm.internal;

import X.C1723450uqC;
import X.C1754240vdr;
import X.C1835810xlQ;
import X.C2253641D2p;
import X.InterfaceC1863300yTl;
import android.text.Editable;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelMultiShareModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes18.dex */
public class ALambdaS31S2300000_24 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:4|(2:6|(1:43)(2:8|(2:10|(2:12|(2:14|(2:16|(25:18|(1:20)|25|(1:27)(1:38)|28|(1:30)|31|(3:33|(1:35)|36)|37|104|45|(1:47)|48|51|(1:53)|54|(1:56)|57|(1:59)(1:103)|60|(1:62)(1:102)|63|(1:101)(1:67)|68|(4:100|92|(1:94)|95)(7:73|(6:76|(1:78)|79|(3:81|(5:84|(1:86)|87|(2:111|98)(2:107|91)|82)|109)(1:108)|99|74)|106|100|92|(0)|95))(1:39))(0))(1:40))(1:41))(1:42)))(1:44)|(2:22|(1:24))|25|(0)(0)|28|(0)|31|(0)|37|104|45|(0)|48|51|(0)|54|(0)|57|(0)(0)|60|(0)(0)|63|(4:65|101|68|(4:100|92|(0)|95)(0))(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0110, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0111, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getEC_SHARE_REFLOW_RISK_KEYWORD", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010b A[Catch: Exception -> 0x0110, TryCatch #0 {Exception -> 0x0110, blocks: (B:45:0x00fd, B:47:0x010b), top: B:104:0x00fd }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS31S2300000_24 r19, java.lang.Object r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS31S2300000_24.invoke$0(kotlin.jvm.internal.ALambdaS31S2300000_24, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S2300000_24 aLambdaS31S2300000_24, Object obj, Object obj2) {
        boolean z;
        Integer numValueOf;
        String statusMsg;
        CheckMsgInfo checkMsgInfoLIZ;
        IMConversation iMConversation = (IMConversation) obj;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj2;
        if (c1835810xlQ != null && c1835810xlQ.LIZLLL == 0) {
            z = true;
        } else {
            z = false;
        }
        Editable text = null;
        String conversationId = null;
        if (!z) {
            FragmentActivity fragmentActivityLIZIZ = ((LongPressPanelMultiShareModule) aLambdaS31S2300000_24.l4).LJIJ().LIZIZ();
            if (c1835810xlQ != null && (checkMsgInfoLIZ = c1835810xlQ.LIZ()) != null) {
                statusMsg = checkMsgInfoLIZ.getStatusMsg();
            } else {
                statusMsg = null;
            }
            ToastUtils.showToast(fragmentActivityLIZIZ, statusMsg);
            InterfaceC1863300yTl mobService = ((IIMService) aLambdaS31S2300000_24.l2).getMobService();
            if (iMConversation != null) {
                conversationId = iMConversation.getConversationId();
            }
            ((C1754240vdr) mobService).LJIJ(conversationId, false, aLambdaS31S2300000_24.s1, aLambdaS31S2300000_24.s0, null, null, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lpp multi share: iMConversation=");
            sb.append(iMConversation);
            sb.append(", imError=");
            sb.append(c1835810xlQ);
            CrashlyticsWrapper.log("lpp_multi_share", StringBuilderCache.release(sb));
        } else if (iMConversation != null) {
            IIMService iIMService = (IIMService) aLambdaS31S2300000_24.l2;
            String str = aLambdaS31S2300000_24.s1;
            String str2 = aLambdaS31S2300000_24.s0;
            LongPressPanelMultiShareModule longPressPanelMultiShareModule = (LongPressPanelMultiShareModule) aLambdaS31S2300000_24.l4;
            InterfaceC1863300yTl mobService2 = iIMService.getMobService();
            String conversationId2 = iMConversation.getConversationId();
            String groupTypeMob = iMConversation.getGroupTypeMob();
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
            if (conversationLJII != null) {
                numValueOf = Integer.valueOf(conversationLJII.getMemberCount());
            } else {
                numValueOf = null;
            }
            ((C1754240vdr) mobService2).LJIJ(conversationId2, true, str, str2, groupTypeMob, String.valueOf(numValueOf), null);
            FragmentBundleDataDelegateKt.put(longPressPanelMultiShareModule.LJIL().y.getExtras(), "is_with_create_group", ProfileManager.VERSION);
            C2253641D2p.LIZIZ.LJJZZIII(longPressPanelMultiShareModule.LJIL().getAweme(), longPressPanelMultiShareModule.LJIL().b, null);
            ALambdaS497S0200000_24 aLambdaS497S0200000_24 = new ALambdaS497S0200000_24(longPressPanelMultiShareModule, iMConversation, 75);
            TakeMessageServiceImpl takeMessageServiceImplLIZ = TakeMessageServiceFactory.LIZ();
            LongPressPanelParams longPressPanelParamsLJIL = longPressPanelMultiShareModule.LJIL();
            longPressPanelParamsLJIL.getClass();
            longPressPanelParamsLJIL.g = "long_press_group";
            LongPressPanelContext longPressPanelContextLJIJ = longPressPanelMultiShareModule.LJIJ();
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(iMConversation);
            EditText editText = longPressPanelMultiShareModule.i;
            if (editText != null) {
                text = editText.getText();
            }
            String strValueOf = String.valueOf(text);
            SharePackage sharePackage = longPressPanelMultiShareModule.LJIL().y;
            sharePackage.getExtras().putString("enter_method", "long_press_group");
            takeMessageServiceImplLIZ.LJI(longPressPanelParamsLJIL, longPressPanelContextLJIJ, arrayListArrayListOf, strValueOf, sharePackage, null, null, aLambdaS497S0200000_24);
        } else {
            ((C1754240vdr) ((IIMService) aLambdaS31S2300000_24.l2).getMobService()).LJIJ(null, false, aLambdaS31S2300000_24.s1, aLambdaS31S2300000_24.s0, null, null, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S2300000_24(LongPressPanelMultiShareModule longPressPanelMultiShareModule, IIMService iIMService, String str, String str2, CreateGroupParams createGroupParams, int i) {
        super(2);
        this.$t = i;
        this.l4 = longPressPanelMultiShareModule;
        this.l2 = iIMService;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = createGroupParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS31S2300000_24(Schema schema, Schema schema2, ECShareService eCShareService, String str, Map<String, String> map, String str2) {
        super(2);
        this.$t = str2;
        this.l3 = schema;
        this.l4 = schema2;
        this.s1 = eCShareService;
        this.l2 = str;
        this.s0 = map;
    }
}
