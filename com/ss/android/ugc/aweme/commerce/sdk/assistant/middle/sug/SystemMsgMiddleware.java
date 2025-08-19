package com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.sug;

import X.C2325021Fsv;
import X.C2325511Fti;
import X.C2325701Fu1;
import X.C2326011FuW;
import X.C2326511FvK;
import X.InterfaceC1101290eei;
import X.InterfaceC2325051Fsy;
import X.InterfaceC2325201FtD;
import X.InterfaceC2325711Fu2;
import Y.AObjectS66S0200000_4;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.retrofit2.Call;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.TipSugResponse;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS134S0201000_50;
import kotlin.jvm.internal.ALambdaS28S1201000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class SystemMsgMiddleware implements InterfaceC2325201FtD {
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
        LJI(2, sessionId, new ALambdaS134S0201000_50(this, (SystemMsgMiddleware) 2, (int) messageCallback, (Function1<? super InterfaceC1101290eei, Unit>) 2), new ALambdaS28S1201000_50(this, (SystemMsgMiddleware) sessionId, (String) 2, (int) messageCallback, (Function1<? super InterfaceC1101290eei, Unit>) 2));
    }

    public final void LIZJ(int i, Function1 function1) {
        Context context = this.LIZIZ;
        if (context == null) {
            return;
        }
        String string = context.getString(R.string.__res_0x7f11180b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R.string.__res_0x7f11180a);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LJ(i, string, string2, function1, false);
    }

    public final void LIZLLL(boolean z, boolean z2, Function1<? super InterfaceC1101290eei, Unit> function1) {
        int i;
        Context context = this.LIZIZ;
        if (context == null) {
            return;
        }
        if (z) {
            i = 4;
        } else {
            i = 5;
        }
        if (!z) {
            String string = context.getString(R.string.__res_0x7f111802);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getString(R.string.__res_0x7f111801);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            LJ(i, string, string2, function1, z2);
            return;
        }
        String string3 = context.getString(R.string.__res_0x7f111810);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = context.getString(R.string.__res_0x7f11180f);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        LJ(i, string3, string4, function1, z2);
    }

    @Override // X.InterfaceC2325201FtD
    public final void LIZIZ(final String sessionId, final Function1 messageCallback, final boolean z, final boolean z2) throws JSONException {
        final int i;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(messageCallback, "messageCallback");
        if (z) {
            i = 4;
        } else {
            i = 5;
        }
        LJI(i, sessionId, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.sug.SystemMsgMiddleware$addHello$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.LIZLLL(z, z2, messageCallback);
                return Unit.INSTANCE;
            }
        }, new Function1<TipSugResponse, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.sug.SystemMsgMiddleware$addHello$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TipSugResponse tipSugResponse) {
                TipSugResponse response = tipSugResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                if (!this.this$0.LJFF(response, sessionId, i, z2, messageCallback)) {
                    this.this$0.LIZLLL(z, z2, messageCallback);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJI(int i, String sessionId, Function0 function0, Function1 function1) throws JSONException {
        long j;
        String strLIZJ = C2325021Fsv.LIZJ(this.LIZ);
        if (i == 2) {
            j = 1000;
        } else {
            j = 0;
        }
        C2326011FuW c2326011FuW = (C2326011FuW) this.LJI.getValue();
        ShoppingGuideViewModel shoppingGuideViewModel = this.LIZ;
        c2326011FuW.getClass();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (c2326011FuW.b != null) {
            function0.invoke();
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C2325511Fti c2325511Fti = new C2325511Fti();
        c2325511Fti.LJ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("session_id", sessionId);
        jSONObject.put("page_name", C2325021Fsv.LJ(shoppingGuideViewModel));
        jSONObject.put("api_name", "get_sug_list");
        c2325511Fti.LIZJ(jSONObject);
        MutableLiveData mutableLiveData = new MutableLiveData();
        Call<TipSugResponse> sugList = c2326011FuW.a.getSugList(i, sessionId, strLIZJ);
        c2326011FuW.b = sugList;
        if (sugList != null) {
            sugList.enqueue(new C2325701Fu1(j, mutableLiveData, c2326011FuW, c2325511Fti, intRef, objectRef));
        }
        mutableLiveData.observe(this.LIZJ.getViewLifecycleOwner(), new AObjectS66S0200000_4(function1, function0, 7));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r20, java.lang.String r21, java.lang.String r22, kotlin.jvm.functions.Function1 r23, boolean r24) {
        /*
            r19 = this;
            r12 = r21
            int r0 = r12.length()
            r1 = 1
            if (r0 == 0) goto L81
            r2 = r22
            int r0 = r2.length()
            if (r0 == 0) goto L81
            r3 = r20
            if (r3 == r1) goto L88
            r0 = 2
            if (r3 == r0) goto L85
            r0 = 3
            if (r3 == r0) goto L82
            r0 = 4
            if (r3 == r0) goto L88
            r0 = 5
            if (r3 == r0) goto L82
            java.lang.String r6 = ""
        L23:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "<title>"
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = "</title>\n"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r14 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = X.C1353620lDh.LIZ()
            r1 = r19
            X.1FvK r0 = r1.LJ
            long r9 = r0.LIZIZ()
            X.1FsE r2 = new X.1FsE
            kotlin.Lazy r0 = r1.LJFF
            java.lang.Object r13 = r0.getValue()
            com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender r13 = (com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender) r13
            r15 = 0
            r16 = 0
            r18 = 62
            r17 = r16
            android.text.SpannableStringBuilder r4 = com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender.LIZJ(r13, r14, r15, r16, r17, r18)
            r5 = 0
            r2 = r2
            r8 = r24
            r7 = r5
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            java.lang.String r0 = r2.LJIIL
            r2.LJIIL = r0
            r0 = 1
            r2.LJIILIIL = r0
            r0 = r23
            r0.invoke(r2)
            com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryHelloSugItem r11 = new com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryHelloSugItem
            r13 = r6
            r14 = r5
            r15 = r5
            r16 = r8
            r17 = r9
            r11.<init>(r12, r13, r14, r15, r16, r17)
            X.1Fsy r0 = r1.LIZLLL
            r0.LJ(r11, r3)
        L81:
            return
        L82:
            java.lang.String r6 = "old_recommend"
            goto L23
        L85:
            java.lang.String r6 = "success_clear"
            goto L23
        L88:
            java.lang.String r6 = "new_recommend"
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.sug.SystemMsgMiddleware.LJ(int, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.TipSugResponse r28, java.lang.String r29, int r30, boolean r31, kotlin.jvm.functions.Function1<? super X.InterfaceC1101290eei, kotlin.Unit> r32) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.sug.SystemMsgMiddleware.LJFF(com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.TipSugResponse, java.lang.String, int, boolean, kotlin.jvm.functions.Function1):boolean");
    }

    public SystemMsgMiddleware(ShoppingGuideViewModel shoppingGuideViewModel, Context context, Fragment fragment, HistoryMsgAIMiddleware historyOperator, InterfaceC2325711Fu2 neiApi, C2326511FvK snowFlake) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(historyOperator, "historyOperator");
        Intrinsics.checkNotNullParameter(neiApi, "neiApi");
        Intrinsics.checkNotNullParameter(snowFlake, "snowFlake");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = context;
        this.LIZJ = fragment;
        this.LIZLLL = historyOperator;
        this.LJ = snowFlake;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, BuildConfig.VERSION_CODE));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS575S0200000_50(this, neiApi, 29));
    }
}
