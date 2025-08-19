package kotlin.jvm.internal;

import X.C0JDC;
import X.C491500J9d;
import android.app.Activity;
import android.graphics.Bitmap;
import android.webkit.ValueCallback;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.subscribe.feed.SubscribeFeedServiceImpl;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchRuleList;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS17S1500000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S1500000_11 aLambdaS17S1500000_11) throws JSONException {
        PrefetchRuleList.Companion companion = PrefetchRuleList.Companion;
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS17S1500000_11.l2;
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS17S1500000_11.l5;
        String str = aLambdaS17S1500000_11.s0;
        boolean cookieConfigEnableStore = ((AppConfig) aLambdaS17S1500000_11.l1).getCookieConfigEnableStore();
        JSONObject jSONObject = (JSONObject) aLambdaS17S1500000_11.l4;
        JSONObject jSONObject2 = (JSONObject) aLambdaS17S1500000_11.l3;
        boolean zIsInnerApp = ((BdpAppContext) aLambdaS17S1500000_11.l2).getAppInfo().isInnerApp();
        final BdpAppContext bdpAppContext2 = (BdpAppContext) aLambdaS17S1500000_11.l2;
        final SchemaInfo schemaInfo2 = (SchemaInfo) aLambdaS17S1500000_11.l5;
        companion.create(bdpAppContext, schemaInfo, str, cookieConfigEnableStore, jSONObject, jSONObject2, zIsInnerApp, new ValueCallback() { // from class: com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager$prefetchOnLaunch$1$1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(PrefetchRuleList prefetchRuleList) {
                if (prefetchRuleList != null) {
                    PreTTRequestManager.INSTANCE.doPrefetchOnLaunch$miniapp_basic_release(bdpAppContext2, schemaInfo2, prefetchRuleList);
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S1500000_11 aLambdaS17S1500000_11) {
        try {
            ((PkgReader) aLambdaS17S1500000_11.l1).getPkgInfo();
            PkgReader pkgReader = (PkgReader) ((Ref.ObjectRef) aLambdaS17S1500000_11.l3).element;
            if (pkgReader != null) {
                pkgReader.getPkgInfo();
            }
            ((PageTimeline) aLambdaS17S1500000_11.l5).pkgHeadLoadEnd(aLambdaS17S1500000_11.s0, (String) ((Ref.ObjectRef) aLambdaS17S1500000_11.l2).element, (String) ((Ref.ObjectRef) aLambdaS17S1500000_11.l4).element);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.rep1.pag22.PageTimeline$pkgLoadEvent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S1500000_11 aLambdaS17S1500000_11) {
        Bitmap bitmapLJ = C491500J9d.LJ(((SubscribeFeedServiceImpl) aLambdaS17S1500000_11.l5).getAppContext().getCurrentActivity());
        if (bitmapLJ == null) {
            BdpLogger.i("SubscribeFeedCardService", "get snapshot failed");
        }
        BdpPool.runOnMain(new ALambdaS4S1600000_11((SubscribeFeedServiceImpl) aLambdaS17S1500000_11.l5, aLambdaS17S1500000_11.s0, (SubscribeFeedModel) aLambdaS17S1500000_11.l3, (SubscribeFeedTemplateModel) aLambdaS17S1500000_11.l4, bitmapLJ, (C0JDC) aLambdaS17S1500000_11.l2, (Activity) aLambdaS17S1500000_11.l1, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1500000_11(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, String str, AppConfig appConfig, JSONObject jSONObject, JSONObject jSONObject2, int i) {
        super(0);
        this.$t = i;
        this.l2 = bdpAppContext;
        this.l5 = schemaInfo;
        this.s0 = str;
        this.l1 = appConfig;
        this.l4 = jSONObject;
        this.l3 = jSONObject2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1500000_11(SubscribeFeedServiceImpl subscribeFeedServiceImpl, String str, SubscribeFeedModel subscribeFeedModel, SubscribeFeedTemplateModel subscribeFeedTemplateModel, C0JDC c0jdc, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l5 = subscribeFeedServiceImpl;
        this.s0 = str;
        this.l3 = subscribeFeedModel;
        this.l4 = subscribeFeedTemplateModel;
        this.l2 = c0jdc;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S1500000_11(PkgReader pkgReader, PkgReader pkgReader2, Ref.ObjectRef<PkgReader> objectRef, PageTimeline pageTimeline, String str, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3) {
        super(0);
        this.$t = objectRef3;
        this.l1 = pkgReader;
        this.l3 = pkgReader2;
        this.l5 = objectRef;
        this.s0 = pageTimeline;
        this.l2 = str;
        this.l4 = objectRef2;
    }
}
