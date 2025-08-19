package com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.viewmodel;

import X.C1027860ckH;
import X.C1049840dJj;
import X.C399901aE;
import X.InterfaceC1033230csw;
import Y.AFunctionS457S0100000_24;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.model.SpuCommentsResponse;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.net.ICommentListApi;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS94S0110000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CmtDialogViewModel extends ViewModel implements InterfaceC1033230csw {
    public Long a;
    public Long b;
    public String c;
    public long d;
    public Map<String, String> e;
    public boolean f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(714));
    public final MutableLiveData<SpuCommentsResponse> h = new MutableLiveData<>();
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(260));
    public String j;

    @Override // X.InterfaceC1033230csw
    public final Observable<CommentItemList> On(C1049840dJj params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return al1(params, false);
    }

    @Override // X.InterfaceC1033230csw
    public final Observable<CommentItemList> Pd1(C1049840dJj params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.j = null;
        return al1(params, true);
    }

    public static Map Yk1(String str, View view) {
        Object objCreateFailure;
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null && view != null) {
            try {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(view);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                objCreateFailure = C399901aE.LIZ(FormatExtensionKtKt.toJSONObject(btmSDK.createReportParams(str, pageFinderVia)));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.cmtpage.vie1.CmtDialogViewModel", "getBtmParams", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            HashMap map = (HashMap) objCreateFailure;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    boolean z2 = true;
                    if (str2.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (str3.length() <= 0) {
                            z2 = false;
                        }
                        if (z2) {
                            linkedHashMap.put(str2, str3);
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public final Observable<CommentItemList> al1(C1049840dJj c1049840dJj, boolean z) {
        Object objCreateFailure;
        String str;
        ICommentListApi iCommentListApi = (ICommentListApi) this.i.getValue();
        Long l = this.a;
        Long lValueOf = Long.valueOf(c1049840dJj.LIZIZ);
        Long lValueOf2 = Long.valueOf(c1049840dJj.LIZJ);
        Long lValueOf3 = Long.valueOf(this.d);
        Long l2 = this.b;
        String str2 = this.c;
        String str3 = this.j;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Map<String, String> map = this.e;
            if (map == null || (str = map.get("entrance_info")) == null) {
                str = "{}";
            }
            linkedHashMap.put("entrance_info", str);
            objCreateFailure = FormatExtensionKtKt.toJSONString(linkedHashMap);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.cmtpage.vie1.CmtDialogViewModel", "getCompleteClientPassThrough", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str4 = (String) objCreateFailure;
        if (str4 == null) {
            str4 = "";
        }
        Observable map2 = iCommentListApi.querySpuComments(l, lValueOf, lValueOf2, lValueOf3, l2, str2, str3, str4).map(new AFunctionS457S0100000_24(new ALambdaS94S0110000_24(this, z, 7), 2));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return map2;
    }

    public final void Zk1(View view, String event, String str, Map map) {
        Intrinsics.checkNotNullParameter(event, "event");
        ICommerceService iCommerceService = (ICommerceService) this.g.getValue();
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LIZLLL = map;
        c1027860ckH.LJLILLLLZI = Yk1(str, view);
        iCommerceService.logCommerceEvents(event, c1027860ckH);
    }
}
