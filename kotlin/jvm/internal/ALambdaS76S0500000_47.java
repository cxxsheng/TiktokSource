package kotlin.jvm.internal;

import X.C1808920x43;
import X.C1808930x44;
import X.C1808980x49;
import X.C1808990x4A;
import X.C1809010x4C;
import X.C1C2L;
import X.C1C2M;
import X.C2218311BlC;
import X.C2218641Blj;
import X.InterfaceC2218821Bm1;
import android.content.DialogInterface;
import android.os.Bundle;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback;
import com.minigame.merge.miniapp.business.rank.RankListRequester;
import com.minigame.merge.miniapp.business.rank.RankServiceImpl;
import com.minigame.merge.miniapp.business.rank.RelationType;
import com.minigame.merge.miniapp.business.rank.ResultType;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS76S0500000_47 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS76S0500000_47 aLambdaS76S0500000_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (zBooleanValue) {
            C1C2L c1c2l = (C1C2L) aLambdaS76S0500000_47.l3;
            String str = c1c2l.LIZLLL;
            String str2 = c1c2l.LJ;
            String str3 = c1c2l.LIZ;
            int i = c1c2l.LIZIZ;
            C1C2M c1c2m = RelationType.Companion;
            String str4 = c1c2l.LIZJ;
            c1c2m.getClass();
            RelationType relationTypeLIZ = C1C2M.LIZ(str4);
            T t2 = ((Ref.ObjectRef) aLambdaS76S0500000_47.l4).element;
            Intrinsics.checkNotNull(t2);
            return new C1808990x4A((C1808920x43) ((Ref.ObjectRef) aLambdaS76S0500000_47.l1).element, (C1808920x43) ((Ref.ObjectRef) aLambdaS76S0500000_47.l2).element, str, str2, str3, i, relationTypeLIZ, (C1808980x49) t2, (String) ((Ref.ObjectRef) aLambdaS76S0500000_47.l0).element, ((C1C2L) aLambdaS76S0500000_47.l3).LJFF);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS76S0500000_47 aLambdaS76S0500000_47, Object obj, Object obj2) {
        final DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        TranscodeDialog transcodeDialog = TranscodeDialog.LIZ;
        final JSONObject jSONObject = (JSONObject) aLambdaS76S0500000_47.l1;
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS76S0500000_47.l0;
        final WebView webView = (WebView) aLambdaS76S0500000_47.l4;
        final IAccountUserService iAccountUserService = (IAccountUserService) aLambdaS76S0500000_47.l3;
        final InterfaceC2218821Bm1 interfaceC2218821Bm1 = (InterfaceC2218821Bm1) aLambdaS76S0500000_47.l2;
        transcodeDialog.getClass();
        C2218641Blj.LIZJ(ProfileManager.VERSION, jSONObject);
        if (!iAccountUserService.isLogin()) {
            AccountProxyService.showLogin(fragmentActivity, "search", "search_", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Blw
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    String curUserId = iAccountUserService.getCurUserId();
                    Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                    C2218311BlC.LJIIIIZZ(curUserId, true);
                    String curUserId2 = iAccountUserService.getCurUserId();
                    Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
                    C2218311BlC.LJII(curUserId2, true);
                    dialog.dismiss();
                    TranscodeDialog.LIZ.getClass();
                    TranscodeDialog.LJ = false;
                    InterfaceC2218821Bm1 interfaceC2218821Bm12 = interfaceC2218821Bm1;
                    if (interfaceC2218821Bm12 != null) {
                        interfaceC2218821Bm12.LIZ(fragmentActivity, webView, jSONObject);
                    }
                }
            });
        } else {
            String curUserId = iAccountUserService.getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            C2218311BlC.LJIIIIZZ(curUserId, true);
            String curUserId2 = iAccountUserService.getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
            C2218311BlC.LJII(curUserId2, true);
            if (interfaceC2218821Bm1 != null) {
                interfaceC2218821Bm1.LIZ(fragmentActivity, webView, jSONObject);
            }
            dialog.dismiss();
            TranscodeDialog.LJ = false;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, X.0x43] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, X.0x49] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS76S0500000_47 aLambdaS76S0500000_47, Object obj, Object obj2) {
        T t2;
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        boolean z = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request /rank/get end, relationType:");
        sb.append(((C1C2L) aLambdaS76S0500000_47.l2).LIZJ);
        sb.append(" errNo:");
        sb.append(netResult.errInfo.errCode);
        sb.append(" errMsg:");
        sb.append(netResult.errInfo.msg);
        BdpLogger.i("RankService", StringBuilderCache.release(sb));
        RankListRequester netRequester = ((RankServiceImpl) aLambdaS76S0500000_47.l4).getNetRequester();
        int i = netResult.errInfo.errCode;
        netRequester.getClass();
        ResultType resultTypeLIZIZ = RankListRequester.LIZIZ(i);
        if (resultTypeLIZIZ == ResultType.SUCCESS && (t2 = netResult.data) != 0) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS76S0500000_47.l1;
            Intrinsics.checkNotNull(t2);
            String str = ((C1C2L) aLambdaS76S0500000_47.l2).LIZJ;
            Intrinsics.checkNotNull(str);
            objectRef.element = C1808930x44.LIZ((C1809010x4C) t2, str);
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS76S0500000_47.l3;
            T t3 = netResult.data;
            Intrinsics.checkNotNull(t3);
            objectRef2.element = ((C1809010x4C) t3).LIZJ();
        } else {
            ((RankServiceImpl) aLambdaS76S0500000_47.l4).showFailDialogOrCallbackDirectly((C1C2L) aLambdaS76S0500000_47.l2, resultTypeLIZIZ, netResult.errInfo.msg, (RankListDataCallback) aLambdaS76S0500000_47.l0);
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, X.0x43] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, X.0x49] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS76S0500000_47 aLambdaS76S0500000_47, Object obj, Object obj2) {
        T t2;
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        boolean z = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request /rank/get end, relationType:");
        sb.append(((C1C2L) aLambdaS76S0500000_47.l2).LIZJ);
        sb.append(" errNo:");
        sb.append(netResult.errInfo.errCode);
        sb.append(" errMsg:");
        sb.append(netResult.errInfo.msg);
        BdpLogger.i("RankService", StringBuilderCache.release(sb));
        RankListRequester netRequester = ((RankServiceImpl) aLambdaS76S0500000_47.l4).getNetRequester();
        int i = netResult.errInfo.errCode;
        netRequester.getClass();
        ResultType resultTypeLIZIZ = RankListRequester.LIZIZ(i);
        if (resultTypeLIZIZ == ResultType.SUCCESS && (t2 = netResult.data) != 0) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS76S0500000_47.l1;
            Intrinsics.checkNotNull(t2);
            String str = ((C1C2L) aLambdaS76S0500000_47.l2).LIZJ;
            Intrinsics.checkNotNull(str);
            objectRef.element = C1808930x44.LIZ((C1809010x4C) t2, str);
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS76S0500000_47.l3;
            T t3 = netResult.data;
            Intrinsics.checkNotNull(t3);
            objectRef2.element = ((C1809010x4C) t3).LIZJ();
        } else {
            ((RankServiceImpl) aLambdaS76S0500000_47.l4).showFailDialogOrCallbackDirectly((C1C2L) aLambdaS76S0500000_47.l2, resultTypeLIZIZ, netResult.errInfo.msg, (RankListDataCallback) aLambdaS76S0500000_47.l0);
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS76S0500000_47(C1C2L c1c2l, C1C2L c1c2l2, RankServiceImpl rankServiceImpl, Ref.ObjectRef<C1808920x43> objectRef, Ref.ObjectRef<C1808980x49> objectRef2, RankListDataCallback rankListDataCallback) {
        super(2);
        this.$t = rankListDataCallback;
        this.l2 = c1c2l;
        this.l4 = c1c2l2;
        this.l1 = rankServiceImpl;
        this.l3 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0500000_47(JSONObject jSONObject, FragmentActivity fragmentActivity, WebView webView, IAccountUserService iAccountUserService, InterfaceC2218821Bm1 interfaceC2218821Bm1, int i) {
        super(2);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = fragmentActivity;
        this.l4 = webView;
        this.l3 = iAccountUserService;
        this.l2 = interfaceC2218821Bm1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS76S0500000_47(C1C2L c1c2l, C1C2L c1c2l2, Ref.ObjectRef<C1808980x49> objectRef, Ref.ObjectRef<C1808920x43> objectRef2, Ref.ObjectRef<C1808920x43> objectRef3, Ref.ObjectRef<String> objectRef4) {
        super(2);
        this.$t = objectRef4;
        this.l3 = c1c2l;
        this.l4 = c1c2l2;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.l0 = objectRef3;
    }
}
