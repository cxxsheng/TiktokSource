package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.sug;

import X.AbstractC2301711EwQ;
import X.C1353620lDh;
import X.C21324518Qm;
import X.C2324241Frf;
import X.C2325021Fsv;
import X.C2325511Fti;
import X.C2325971FuS;
import X.C2325981FuT;
import X.C2326511FvK;
import X.C414240G5z;
import X.C550160Lb9;
import X.C958970axA;
import X.C965790b8A;
import X.C965820b8D;
import X.InterfaceC1101290eei;
import X.InterfaceC2325051Fsy;
import X.InterfaceC2325201FtD;
import X.InterfaceC2325711Fu2;
import Y.AObjectS66S0200000_4;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.net.configdata.GetDataOpType;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryWelcomeDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.ExtRequestInfo;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS174S1200000_50;
import kotlin.jvm.internal.ALambdaS33S2200000_50;
import kotlin.jvm.internal.ALambdaS4S1220000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class SystemAIMsgMiddleware implements InterfaceC2325201FtD {
    public final ShoppingGuideViewModel LIZ;
    public final Context LIZIZ;
    public final Fragment LIZJ;
    public final InterfaceC2325051Fsy LIZLLL;
    public final C2326511FvK LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC2325201FtD
    public final void onDestroy() {
        ((TextRender) this.LJFF.getValue()).LIZ();
    }

    @Override // X.InterfaceC2325201FtD
    public final void LIZ(String sessionId, Function1<? super InterfaceC1101290eei, Unit> messageCallback) throws JSONException {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(messageCallback, "messageCallback");
        LJI(new ALambdaS33S2200000_50(this, (SystemAIMsgMiddleware) sessionId, "success_clear", (String) messageCallback, (Function1<? super InterfaceC1101290eei, Unit>) 1), sessionId, new ALambdaS174S1200000_50(this, (SystemAIMsgMiddleware) "success_clear", (String) messageCallback, (Function1<? super InterfaceC1101290eei, Unit>) 16));
    }

    public final void LIZJ(String str, Function1 function1) {
        Context context = this.LIZIZ;
        if (context == null) {
            return;
        }
        String string = context.getString(R.string.__res_0x7f11180b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R.string.__res_0x7f11180a);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LJ(string, string2, str, false, function1);
    }

    public final void LJI(Function1 function1, String sessionId, Function0 function0) throws JSONException {
        String strLIZJ = C2325021Fsv.LIZJ(this.LIZ);
        String strLJFF = C2325021Fsv.LJFF(this.LIZ);
        String strLIZIZ = C2325021Fsv.LIZIZ(this.LIZ);
        final C2325981FuT c2325981FuT = (C2325981FuT) this.LJI.getValue();
        ShoppingGuideViewModel shoppingGuideViewModel = this.LIZ;
        final String monitorKey = C2325021Fsv.LIZLLL(shoppingGuideViewModel);
        c2325981FuT.getClass();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        if (c2325981FuT.b != null) {
            function0.invoke();
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final C2325511Fti c2325511Fti = new C2325511Fti();
        final MutableLiveData mutableLiveData = new MutableLiveData();
        C2325971FuS.LJFF(monitorKey, "request_dynamic_start");
        c2325511Fti.LJ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("session_id", sessionId);
        jSONObject.put("page_name", C2325021Fsv.LJ(shoppingGuideViewModel));
        jSONObject.put("api_name", "dynamic");
        c2325511Fti.LIZJ(jSONObject);
        Call<C965790b8A> dynamicData = c2325981FuT.a.getDynamicData(new C21324518Qm(GetDataOpType.HOME.getValue(), sessionId, strLIZJ, null, new ExtRequestInfo(strLJFF, strLIZIZ)));
        c2325981FuT.b = dynamicData;
        if (dynamicData != null) {
            dynamicData.enqueue(new Callback<C965790b8A>() { // from class: X.1Fu0
                /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<C965790b8A> call, Throwable t2) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error: ");
                    sb.append(t2.getMessage());
                    C2324781FsX.LIZ("SystemSugViewModel", StringBuilderCache.release(sb));
                    c2325981FuT.b = null;
                    mutableLiveData.setValue(null);
                    intRef.element = BuildConfig.VERSION_CODE;
                    objectRef.element = String.valueOf(t2.getMessage());
                    c2325511Fti.LIZLLL(intRef.element, objectRef.element);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<C965790b8A> call, SsResponse<C965790b8A> response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("susscee: ");
                    sb.append(response.message());
                    C2324781FsX.LIZ("SystemSugViewModel", StringBuilderCache.release(sb));
                    c2325981FuT.b = null;
                    mutableLiveData.setValue(response.body());
                    C2325971FuS.LJFF(monitorKey, "request_dynamic_end");
                    C2325511Fti c2325511Fti2 = c2325511Fti;
                    String strLIZ = C2322421Foj.LIZ(response);
                    if (strLIZ != null) {
                        c2325511Fti2.LIZ(strLIZ, "log_id");
                    } else {
                        c2325511Fti2.getClass();
                    }
                    if (response.isSuccessful()) {
                        intRef.element = 0;
                        objectRef.element = "success";
                    } else {
                        intRef.element = response.code();
                        Ref.ObjectRef<String> objectRef2 = objectRef;
                        String strMessage = response.message();
                        T t2 = strMessage;
                        if (strMessage == null) {
                            t2 = "";
                        }
                        objectRef2.element = t2;
                    }
                    c2325511Fti.LIZLLL(intRef.element, objectRef.element);
                }
            });
        }
        mutableLiveData.observe(this.LIZJ.getViewLifecycleOwner(), new AObjectS66S0200000_4(function1, function0, 6));
    }

    @Override // X.InterfaceC2325201FtD
    public final void LIZIZ(final String sessionId, final Function1 messageCallback, final boolean z, final boolean z2) throws JSONException {
        final String str;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(messageCallback, "messageCallback");
        if (z) {
            str = "new_recommend";
        } else {
            str = "old_recommend";
        }
        LJI(new Function1<C965790b8A, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.sug.SystemAIMsgMiddleware$addHello$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C965790b8A c965790b8A) {
                C965790b8A response = c965790b8A;
                Intrinsics.checkNotNullParameter(response, "response");
                if (!this.this$0.LJFF(response, sessionId, str, z2, messageCallback)) {
                    SystemAIMsgMiddleware systemAIMsgMiddleware = this.this$0;
                    boolean z3 = z;
                    systemAIMsgMiddleware.LIZLLL(str, messageCallback, z3, z2);
                }
                return Unit.INSTANCE;
            }
        }, sessionId, new ALambdaS4S1220000_50(this, (SystemAIMsgMiddleware) z, (boolean) str, (String) z2, (boolean) messageCallback, (Function1<? super InterfaceC1101290eei, Unit>) 0));
    }

    public final void LIZLLL(String str, Function1 function1, boolean z, boolean z2) {
        Context context = this.LIZIZ;
        if (context == null) {
            return;
        }
        if (!z) {
            String string = context.getString(R.string.__res_0x7f111802);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getString(R.string.__res_0x7f111801);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            LJ(string, string2, str, z2, function1);
            return;
        }
        String string3 = context.getString(R.string.__res_0x7f111810);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = context.getString(R.string.__res_0x7f11180f);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        LJ(string3, string4, str, z2, function1);
    }

    public final void LJ(String str, String str2, String str3, boolean z, Function1<? super InterfaceC1101290eei, Unit> function1) {
        if (str.length() != 0 && str2.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<title>");
            sb.append(str);
            sb.append("</title>\n");
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            String strLIZ = C1353620lDh.LIZ();
            long jLIZIZ = this.LJ.LIZIZ();
            this.LIZLLL.LJ(new HistoryWelcomeDataItem(str3, new C958970axA(strRelease), null, null, z, jLIZIZ), strLIZ);
            C2324241Frf c2324241Frf = new C2324241Frf(strLIZ, TextRender.LIZJ((TextRender) this.LJFF.getValue(), strRelease, null, false, 0, 62), null, str3, z, jLIZIZ);
            c2324241Frf.LIZIZ = true;
            c2324241Frf.LIZJ = true;
            c2324241Frf.LJIIL = 1;
            function1.invoke(c2324241Frf);
        }
    }

    public final boolean LJFF(C965790b8A c965790b8A, String str, String str2, boolean z, Function1<? super InterfaceC1101290eei, Unit> function1) {
        C958970axA c958970axALIZIZ;
        String strLIZ;
        Object objCreateFailure;
        String string;
        C965820b8D c965820b8DLIZ = c965790b8A.LIZ();
        int iLIZ = 0;
        if (c965820b8DLIZ == null || (c958970axALIZIZ = c965820b8DLIZ.LIZIZ()) == null || (strLIZ = C550160Lb9.LIZ(c958970axALIZIZ.LIZ())) == null) {
            return false;
        }
        try {
            objCreateFailure = (C414240G5z) DataUtil.LIZIZ().fromJson(c965820b8DLIZ.LIZJ(), C414240G5z.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.aia.mid.sug1.sys23", "prres1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        AbstractC2301711EwQ abstractC2301711EwQLIZJ = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C414240G5z c414240G5z = (C414240G5z) objCreateFailure;
        JsonObject jsonObjectLIZ = c965820b8DLIZ.LIZ();
        if (jsonObjectLIZ != null) {
            string = jsonObjectLIZ.toString();
        } else {
            string = null;
        }
        if (c414240G5z != null) {
            iLIZ = c414240G5z.LIZ();
        }
        String strLIZ2 = C1353620lDh.LIZ();
        long jLIZIZ = this.LJ.LIZIZ();
        if (iLIZ > 0 && string != null) {
            Lazy lazy = DataUtil.LIZ;
            abstractC2301711EwQLIZJ = DataUtil.LIZJ(this.LIZ, string, iLIZ, null, null, this.LIZIZ, jLIZIZ);
        }
        C2324241Frf c2324241Frf = new C2324241Frf(strLIZ2, TextRender.LIZJ((TextRender) this.LJFF.getValue(), strLIZ, null, false, 0, 62), abstractC2301711EwQLIZJ, str2, z, jLIZIZ);
        c2324241Frf.LJIIJJI = str;
        c2324241Frf.LJIIL = 1;
        function1.invoke(c2324241Frf);
        this.LIZLLL.LJ(new HistoryWelcomeDataItem(str2, c958970axALIZIZ, string, c414240G5z, z, jLIZIZ), strLIZ2);
        return true;
    }

    public SystemAIMsgMiddleware(ShoppingGuideViewModel shoppingGuideViewModel, Context context, Fragment fragment, HistoryMsgAIMiddleware historyOperator, InterfaceC2325711Fu2 neiApi, C2326511FvK snowFlake) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(historyOperator, "historyOperator");
        Intrinsics.checkNotNullParameter(neiApi, "neiApi");
        Intrinsics.checkNotNullParameter(snowFlake, "snowFlake");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = context;
        this.LIZJ = fragment;
        this.LIZLLL = historyOperator;
        this.LJ = snowFlake;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 179));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS575S0200000_50(this, neiApi, 25));
    }
}
