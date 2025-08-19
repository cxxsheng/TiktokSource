package com.bytedance.bdp.app.miniapp.reader;

import X.AbstractC2222311Bre;
import X.AbstractC2222411Bro;
import X.C0JSL;
import X.C0XNL;
import X.C1919130zvo;
import X.C2220501Boj;
import X.C2222271Bra;
import X.C2222501Brx;
import X.C2222511Bry;
import X.C2222521Brz;
import X.C2222701BsH;
import X.C2222801BsR;
import X.C2222971Bsi;
import X.C2222991Bsk;
import X.C2223041Bsp;
import X.InterfaceC2222301Brd;
import X.InterfaceC2222531Bs0;
import X.InterfaceC2222961Bsh;
import X.InterfaceC2222981Bsj;
import X.InterfaceC473280IaR;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.reader.Reader;
import com.bytedance.bdp.app.miniapp.reader.ReaderEventListener;
import com.bytedance.bdp.app.miniapp.reader.domain.ReaderClient;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory;
import com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter;
import com.bytedance.bdp.app.miniapp.reader.domain.storage.IDataStorage;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderPageFactoryService;
import com.bytedance.bdp.app.miniapp.reader.ui.flip_container.FlipContainerType;
import com.bytedance.bdp.app.miniapp.reader.ui.page.v2.content.ChapterContentReaderPage;
import com.bytedance.bdp.app.miniapp.reader.util.PerformanceMonitor;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.ad.model.FlowAdState;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.NativeViewRenderParams;
import com.tt.miniapp.reader.BdpReader;
import com.tt.miniapp.reader.model.custom_view.general.GeneralElement;
import com.tt.miniapp.reader.model.custom_view.page.PageElement;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS171S1200000_47;
import kotlin.jvm.internal.ALambdaS221S1100000_47;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class Reader extends FrameLayout implements BdpReader {
    public final NativeComponentService.RenderType a;
    public final MiniAppContext b;
    public final C2222971Bsi c;
    public final ReaderClient d;
    public boolean e;
    public final Lazy f;

    public final MiniAppContext getAppContext() {
        return this.b;
    }

    public final ReaderClient getReaderClient() {
        return this.d;
    }

    public final NativeComponentService.RenderType getRenderType() {
        return this.a;
    }

    private final Paint getEyeProtectionPaint() {
        return (Paint) this.f.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNull(motionEvent);
        if ((motionEvent.getAction() & 255) == 0) {
            requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.e) {
            int iSaveLayer = canvas.saveLayer(null, null, 31);
            BdpLogger.d("BdpReader", "eyeProtection draw");
            super.dispatchDraw(canvas);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), getEyeProtectionPaint());
            canvas.restoreToCount(iSaveLayer);
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.Reader", "com_bytedance_bdp_app_miniapp_reader_Reader_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.tt.miniapp.reader.BdpReader
    public final void flipPageInHotZone(boolean z, BdpReader.Callback callback) {
        InterfaceC2222301Brd interfaceC2222301Brd;
        InterfaceC2222301Brd interfaceC2222301Brd2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        int iLIZIZ = 2;
        if (z) {
            ReaderClient readerClient = this.d;
            readerClient.getClass();
            BdpLogger.i("ReaderClient", "animateScrollNext");
            C2222271Bra c2222271Bra = readerClient.LIZ;
            if (c2222271Bra != null && (interfaceC2222301Brd2 = c2222271Bra.d) != null) {
                iLIZIZ = interfaceC2222301Brd2.LIZLLL();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("animateScrollNext, result: ");
            sb.append(iLIZIZ);
            BdpLogger.i("ReaderClient", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("flipPageInHotZone: isForward=");
            sb2.append(z);
            sb2.append(", res: ");
            sb2.append(iLIZIZ);
            BdpLogger.i("BdpReader", StringBuilderCache.release(sb2));
            if (iLIZIZ == 0) {
                callback.onSuccess(null);
                return;
            } else {
                callback.onFail(iLIZIZ, "animateScrollNext failed");
                return;
            }
        }
        ReaderClient readerClient2 = this.d;
        readerClient2.getClass();
        BdpLogger.i("ReaderClient", "animateScrollPrevious");
        C2222271Bra c2222271Bra2 = readerClient2.LIZ;
        if (c2222271Bra2 != null && (interfaceC2222301Brd = c2222271Bra2.d) != null) {
            iLIZIZ = interfaceC2222301Brd.LIZIZ();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("flipPageInHotZone: isForward=");
        sb3.append(z);
        sb3.append(", res: ");
        sb3.append(iLIZIZ);
        BdpLogger.i("BdpReader", StringBuilderCache.release(sb3));
        if (iLIZIZ == 0) {
            callback.onSuccess(null);
        } else {
            callback.onFail(iLIZIZ, "animateScrollPrevious failed");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, X.1Brz] */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, X.1Brz] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, X.1Brz] */
    @Override // com.tt.miniapp.reader.BdpReader
    public final void silentRefreshCurrentContent(String bookId, final BdpReader.Callback callback) {
        PageFactory pageFactory;
        String str;
        String str2;
        AbstractC2222311Bre currentPage;
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("silentRefreshCurrentContent: bookId=");
        sb.append(bookId);
        BdpLogger.i("BdpReader", StringBuilderCache.release(sb));
        final ReaderClient readerClient = this.d;
        readerClient.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("silentRefreshContent: ");
        sb2.append(bookId);
        BdpLogger.i("ReaderClient", StringBuilderCache.release(sb2));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = readerClient.LJ;
        String str3 = readerClient.LIZLLL;
        if (str3 != null && Intrinsics.areEqual(str3, bookId)) {
            Integer num = null;
            if (readerClient.LJ == null && readerClient.LIZLLL != null) {
                C2222271Bra c2222271Bra = readerClient.LIZ;
                if (c2222271Bra != null) {
                    currentPage = c2222271Bra.getCurrentPage();
                } else {
                    currentPage = null;
                }
                if (currentPage instanceof AbstractC2222411Bro) {
                    BdpLogger.i("ReaderClient", "silentRefreshCurrentContent: currentPage is null, update currentProgress from ContentReaderPage");
                    String str4 = readerClient.LIZLLL;
                    Intrinsics.checkNotNull(str4);
                    ?? c2222521Brz = new C2222521Brz(str4, currentPage.getContentId(), ((AbstractC2222411Bro) currentPage).getComposedPage().LIZIZ.getFirst());
                    readerClient.LJ = c2222521Brz;
                    objectRef.element = c2222521Brz;
                }
            }
            if (objectRef.element == 0 && (pageFactory = readerClient.LIZIZ) != null && pageFactory.LJ != null && pageFactory != null && pageFactory.LJI != null && pageFactory != null && pageFactory.LJII != null) {
                if (pageFactory != null) {
                    str = pageFactory.LJ;
                } else {
                    str = null;
                }
                Intrinsics.checkNotNull(str);
                PageFactory pageFactory2 = readerClient.LIZIZ;
                if (pageFactory2 != null) {
                    str2 = pageFactory2.LJI;
                } else {
                    str2 = null;
                }
                Intrinsics.checkNotNull(str2);
                PageFactory pageFactory3 = readerClient.LIZIZ;
                if (pageFactory3 != null) {
                    num = pageFactory3.LJII;
                }
                Intrinsics.checkNotNull(num);
                objectRef.element = new C2222521Brz(str, str2, num.intValue());
            }
            if (objectRef.element == 0) {
                BdpLogger.e("ReaderClient", "silentRefreshCurrentContent failed, currentProgress is null");
                callback.onFail(4, "currentProgress is null");
                return;
            }
            readerClient.LIZ();
            final Ref.IntRef intRef = new Ref.IntRef();
            PageFactory pageFactory4 = readerClient.LIZIZ;
            if (pageFactory4 != null) {
                C2222521Brz c2222521Brz2 = (C2222521Brz) objectRef.element;
                pageFactory4.LJI(c2222521Brz2.LIZIZ, new C1919130zvo(Integer.valueOf(c2222521Brz2.LIZJ), true), new InterfaceC2222981Bsj() { // from class: com.bytedance.bdp.app.miniapp.reader.domain.ReaderClient$silentRefreshCurrentContent$1
                    @Override // X.InterfaceC2222981Bsj
                    public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj) {
                        return C2223041Bsp.LIZ(this, interfaceC2222981Bsj);
                    }

                    @Override // X.InterfaceC2222981Bsj
                    public final void onFailed(int i) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("silentRefreshCurrentContent failed, compose errCode=");
                        sb3.append(i);
                        BdpLogger.e("ReaderClient", StringBuilderCache.release(sb3));
                        BdpReader.Callback callback2 = callback;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("composer error, inner code=");
                        sb4.append(i);
                        callback2.onFail(3, StringBuilderCache.release(sb4));
                    }

                    @Override // X.InterfaceC2222981Bsj
                    public final void LIZIZ(C2222501Brx composedResult, boolean z) {
                        Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                        BdpPool.postMain(new ALambdaS320S0300000_47(readerClient, (ReaderClient) objectRef, (Ref.ObjectRef<C2222521Brz>) intRef, (Ref.IntRef) 7));
                        callback.onSuccess(null);
                    }

                    @Override // X.InterfaceC2222981Bsj
                    public final void LIZ(int i, int i2, C2222501Brx composedResult) {
                        Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                        intRef.element = i2;
                    }
                });
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            BdpLogger.e("ReaderClient", "silentRefreshCurrentContent failed, page factory is null");
            callback.onFail(2, "composer error, page factory is null");
            return;
        }
        BdpLogger.e("ReaderClient", "silentRefreshContent failed, bookId is not match");
        callback.onFail(6, "bookId is not match");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013d  */
    @Override // com.tt.miniapp.reader.BdpReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateRenderConfig(com.tt.miniapp.reader.model.RenderConfig r9, com.tt.miniapp.reader.BdpReader.Callback r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.reader.Reader.updateRenderConfig(com.tt.miniapp.reader.model.RenderConfig, com.tt.miniapp.reader.BdpReader$Callback):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.1BsG] */
    public Reader(NativeComponentService.RenderType renderType, MiniAppContext appContext, C2222971Bsi eventHelper) {
        super(appContext.getApplicationContext());
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(eventHelper, "eventHelper");
        this.a = renderType;
        this.b = appContext;
        this.c = eventHelper;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(25));
        UIUtils.dip2Px(getContext(), 108.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        final PageFactory pageFactory = ((ReaderPageFactoryService) appContext.getService(ReaderPageFactoryService.class)).getPageFactory();
        String componentId = eventHelper.LIZ;
        pageFactory.getClass();
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        pageFactory.LJFF = componentId;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        final C2222701BsH c2222701BsH = new C2222701BsH(context);
        c2222701BsH.LIZJ = pageFactory;
        c2222701BsH.LIZLLL = new ReaderEventListener() { // from class: X.1BsN
            @Override // com.bytedance.bdp.app.miniapp.reader.ReaderEventListener
            public final void LIZJ() throws JSONException {
                JSONObject jSONObject;
                BdpLogger.i("ReaderComponent", "onNovelRenderBack");
                C2222971Bsi c2222971Bsi = this.LIZ.c;
                c2222971Bsi.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("componentId", c2222971Bsi.LIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.uti.EventHelper", "onNovelRenderBack", "org/json/JSONException", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "try {\n            JSONOb…ct()\n        }.toString()");
                c2222971Bsi.LIZJ.invoke("onNovelRenderBack", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }

            @Override // com.bytedance.bdp.app.miniapp.reader.ReaderEventListener
            public final void LIZIZ(float f, float f2) throws JSONException {
                JSONObject jSONObject;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onNovelRenderClick: x=");
                sb.append(f);
                sb.append(", y=");
                sb.append(f2);
                BdpLogger.d("BdpReader", StringBuilderCache.release(sb));
                Reader reader = this.LIZ;
                C2222971Bsi c2222971Bsi = reader.c;
                float fPx2dip = UIUtils.px2dip(reader.getContext(), f);
                float fPx2dip2 = UIUtils.px2dip(this.LIZ.getContext(), f2);
                c2222971Bsi.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("componentId", c2222971Bsi.LIZ);
                    jSONObject.put("x", Float.valueOf(fPx2dip));
                    jSONObject.put("y", Float.valueOf(fPx2dip2));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.uti.EventHelper", "onNovelRenderClick", "org/json/JSONException", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "try {\n            JSONOb…ct()\n        }.toString()");
                c2222971Bsi.LIZJ.invoke("onNovelRenderClick", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x00f3 A[Catch: JSONException -> 0x0116, TryCatch #2 {JSONException -> 0x0116, blocks: (B:21:0x00db, B:23:0x00f3, B:24:0x00fa, B:26:0x0103, B:27:0x010a, B:29:0x010e), top: B:47:0x00db }] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0103 A[Catch: JSONException -> 0x0116, TryCatch #2 {JSONException -> 0x0116, blocks: (B:21:0x00db, B:23:0x00f3, B:24:0x00fa, B:26:0x0103, B:27:0x010a, B:29:0x010e), top: B:47:0x00db }] */
            /* JADX WARN: Removed duplicated region for block: B:29:0x010e A[Catch: JSONException -> 0x0116, TRY_LEAVE, TryCatch #2 {JSONException -> 0x0116, blocks: (B:21:0x00db, B:23:0x00f3, B:24:0x00fa, B:26:0x0103, B:27:0x010a, B:29:0x010e), top: B:47:0x00db }] */
            @Override // com.bytedance.bdp.app.miniapp.reader.ReaderEventListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJII(java.lang.String r25, X.C2222841BsV r26, X.C2222841BsV r27, com.bytedance.bdp.app.miniapp.reader.ReaderEventListener.RollingDirection r28) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 367
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2222761BsN.LJII(java.lang.String, X.1BsV, X.1BsV, com.bytedance.bdp.app.miniapp.reader.ReaderEventListener$RollingDirection):void");
            }

            @Override // com.bytedance.bdp.app.miniapp.reader.ReaderEventListener
            public final void LIZLLL(String bookId, PageElement pageElement, FlowAdState state, Integer num, String str) throws JSONException {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(bookId, "bookId");
                Intrinsics.checkNotNullParameter(pageElement, "pageElement");
                Intrinsics.checkNotNullParameter(state, "state");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onNovelFlowAdStateChange: bookId=");
                sb.append(bookId);
                sb.append(", pageElement=");
                sb.append(pageElement);
                sb.append(", state=");
                sb.append(state);
                sb.append(", errorCode=");
                sb.append(num);
                sb.append(", errorType=");
                sb.append("F");
                sb.append(", errMsg=");
                sb.append(str);
                BdpLogger.i("ReaderComponent", StringBuilderCache.release(sb));
                C2222971Bsi c2222971Bsi = this.LIZ.c;
                String insertPageCondition = pageElement.getRaw();
                c2222971Bsi.getClass();
                Intrinsics.checkNotNullParameter(insertPageCondition, "insertPageCondition");
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("componentId", c2222971Bsi.LIZ);
                    jSONObject.put("bookId", bookId);
                    jSONObject.put("insertPageCondition", insertPageCondition);
                    jSONObject.put("state", state.getValue());
                    if (num != null) {
                        jSONObject.put("errorCode", num.intValue());
                    }
                    if (str != null) {
                        jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
                    }
                    jSONObject.put("errorType", "F");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.uti.EventHelper", "onNovelFlowAdStateChange", "org/json/JSONException", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "try {\n            JSONOb…ct()\n        }.toString()");
                c2222971Bsi.LIZJ.invoke("onNovelFlowAdStateChange", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }

            @Override // com.bytedance.bdp.app.miniapp.reader.ReaderEventListener
            public final void LJ(String bookId, String contentId, long j, PageElement pageElement, List<GeneralElement> generalElements) throws JSONException {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(bookId, "bookId");
                Intrinsics.checkNotNullParameter(contentId, "contentId");
                Intrinsics.checkNotNullParameter(generalElements, "generalElements");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onViewExposure: bookId=");
                sb.append(bookId);
                sb.append(", contentId=");
                sb.append(contentId);
                sb.append(", timestamp=");
                sb.append(j);
                sb.append(", pageElement=");
                sb.append(pageElement);
                sb.append(", generalElements=");
                sb.append(generalElements);
                BdpLogger.i("ReaderComponent", StringBuilderCache.release(sb));
                C2222971Bsi c2222971Bsi = this.LIZ.c;
                c2222971Bsi.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("componentId", c2222971Bsi.LIZ);
                    jSONObject.put("bookId", bookId);
                    jSONObject.put("contentId", contentId);
                    jSONObject.put("timestamp", j);
                    if (pageElement != null) {
                        jSONObject.put("pageElement", pageElement.getRaw());
                    }
                    if (!generalElements.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<T> it = generalElements.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(((GeneralElement) it.next()).getRaw());
                        }
                        jSONObject.put("generalElements", jSONArray.toString());
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.uti.EventHelper", "onViewExposure", "org/json/JSONException", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "try {\n            JSONOb…ct()\n        }.toString()");
                c2222971Bsi.LIZJ.invoke("onViewExposure", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }

            @Override // com.bytedance.bdp.app.miniapp.reader.ReaderEventListener
            public final void LJI(String bookId, String contentId, int i, ReaderEventListener.ScrollChangeAction action, boolean z) throws JSONException {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(bookId, "bookId");
                Intrinsics.checkNotNullParameter(contentId, "contentId");
                Intrinsics.checkNotNullParameter(action, "action");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onScrollChange: bookId=");
                sb.append(bookId);
                sb.append(", contentId=");
                sb.append(contentId);
                sb.append(", status=");
                sb.append(i);
                sb.append(", action=");
                sb.append(action);
                sb.append(", reachEnd=");
                sb.append(z);
                BdpLogger.i("ReaderComponent", StringBuilderCache.release(sb));
                C2222971Bsi c2222971Bsi = this.LIZ.c;
                c2222971Bsi.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("componentId", c2222971Bsi.LIZ);
                    jSONObject.put("bookId", bookId);
                    jSONObject.put("contentId", contentId);
                    jSONObject.put("status", i);
                    jSONObject.put("action", action.getValue());
                    jSONObject.put("reachEnd", z);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.uti.EventHelper", "onScrollChange", "org/json/JSONException", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "try {\n            JSONOb…ct()\n        }.toString()");
                c2222971Bsi.LIZJ.invoke("onScrollChange", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }

            @Override // com.bytedance.bdp.app.miniapp.reader.ReaderEventListener
            public final void LIZ(ReaderEventListener.ViewType viewType, long j, int i, int i2, String str, String str2) {
                Intrinsics.checkNotNullParameter(viewType, "viewType");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onNativeViewRender: viewType=");
                sb.append(viewType);
                sb.append(", width=");
                sb.append(i);
                sb.append(", height=");
                sb.append(i2);
                sb.append(", timestamp=");
                sb.append(j);
                BdpLogger.i("ReaderComponent", StringBuilderCache.release(sb));
                C2222971Bsi c2222971Bsi = this.LIZ.c;
                c2222971Bsi.getClass();
                c2222971Bsi.LIZIZ.invoke(new NativeViewRenderParams("reader", c2222971Bsi.LIZ, viewType.getValue(), j, i, i2, str, str2));
            }

            @Override // com.bytedance.bdp.app.miniapp.reader.ReaderEventListener
            public final void LJFF(String bookId, String contentId, String contentType, String viewType, ReaderEventListener.ViewState state, PageElement pageElement, C2222801BsR c2222801BsR, JSONObject freeWordsInfo, Chapter.LockState lockState, String str, Integer num) throws JSONException {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(bookId, "bookId");
                Intrinsics.checkNotNullParameter(contentId, "contentId");
                Intrinsics.checkNotNullParameter(contentType, "contentType");
                Intrinsics.checkNotNullParameter(viewType, "viewType");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(freeWordsInfo, "freeWordsInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onViewStateChange: bookId=");
                sb.append(bookId);
                sb.append(", contentId=");
                sb.append(contentId);
                sb.append(", contentType=");
                sb.append(contentType);
                sb.append(", viewType=");
                sb.append(viewType);
                sb.append(", state=");
                sb.append(state);
                sb.append(", pageElement=");
                sb.append(pageElement);
                sb.append(", performanceData=");
                sb.append(c2222801BsR);
                sb.append(", freeWordsInfo=");
                sb.append(freeWordsInfo);
                sb.append(", lockState=");
                sb.append(lockState);
                sb.append(", title=");
                sb.append(str);
                sb.append(", rawLength=");
                sb.append(num);
                BdpLogger.i("ReaderComponent", StringBuilderCache.release(sb));
                C2222971Bsi c2222971Bsi = this.LIZ.c;
                c2222971Bsi.getClass();
                try {
                    jSONObject = new JSONObject();
                } catch (JSONException e) {
                    e = e;
                }
                try {
                    jSONObject.put("componentId", c2222971Bsi.LIZ);
                    jSONObject.put("bookId", bookId);
                    jSONObject.put("contentId", contentId);
                    jSONObject.put("contentType", contentType);
                    jSONObject.put("viewType", viewType);
                    jSONObject.put("state", state.getValue());
                    if (c2222801BsR != null) {
                        jSONObject.put("performData", c2222801BsR.LIZJ());
                    }
                    jSONObject.put("freeWordsInfo", freeWordsInfo);
                } catch (JSONException e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.uti.EventHelper", "onViewStateChange", "org/json/JSONException", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "try {\n            JSONOb…ct()\n        }.toString()");
                    c2222971Bsi.LIZJ.invoke("onViewStateChange", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "try {\n            JSONOb…ct()\n        }.toString()");
                c2222971Bsi.LIZJ.invoke("onViewStateChange", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            }
        };
        c2222701BsH.LIZIZ = new C2220501Boj(FlipContainerType.VERTICAL_LOOP);
        if (c2222701BsH.LIZJ != null) {
            final ReaderClient readerClient = new ReaderClient();
            PageFactory pageFactory2 = c2222701BsH.LIZJ;
            readerClient.LIZIZ = pageFactory2;
            Intrinsics.checkNotNull(pageFactory2);
            pageFactory2.LJIIJ = new InterfaceC2222961Bsh() { // from class: com.bytedance.bdp.app.miniapp.reader.domain.ReaderClient$Builder$build$1$1
                @Override // X.InterfaceC2222961Bsh
                public final void LIZ(String contentId) {
                    Intrinsics.checkNotNullParameter(contentId, "contentId");
                    BdpPool.postMain(new ALambdaS221S1100000_47(readerClient, contentId, 4));
                }

                @Override // X.InterfaceC2222961Bsh
                public final void LIZLLL(C2222501Brx composedChapter, C2222511Bry composedPage) {
                    Intrinsics.checkNotNullParameter(composedChapter, "composedChapter");
                    Intrinsics.checkNotNullParameter(composedPage, "composedPage");
                    ReaderClient readerClient2 = readerClient;
                    if (readerClient2.LIZLLL != null) {
                        C2222521Brz c2222521Brz = readerClient2.LJ;
                        if (c2222521Brz == null || !Intrinsics.areEqual(c2222521Brz.LIZIZ, composedChapter.LIZ.LIZ)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("update currentProgress: contentId=");
                            sb.append(composedChapter.LIZ.LIZ);
                            sb.append(", rangeStart=");
                            sb.append(composedPage.LIZIZ.getFirst());
                            BdpLogger.i("ReaderClient", StringBuilderCache.release(sb));
                            ReaderClient readerClient3 = readerClient;
                            String str = readerClient3.LIZLLL;
                            Intrinsics.checkNotNull(str);
                            readerClient3.LJ = new C2222521Brz(str, composedChapter.LIZ.LIZ, composedPage.LIZIZ.getFirst());
                        }
                    }
                }

                @Override // X.InterfaceC2222961Bsh
                public final boolean LIZIZ(UUID uuid, String event, JSONObject jSONObject) {
                    InterfaceC2222301Brd interfaceC2222301Brd;
                    Intrinsics.checkNotNullParameter(event, "event");
                    C2222271Bra c2222271Bra = readerClient.LIZ;
                    if (c2222271Bra == null || (interfaceC2222301Brd = c2222271Bra.d) == null) {
                        return false;
                    }
                    return interfaceC2222301Brd.LIZJ(uuid, event, jSONObject);
                }

                @Override // X.InterfaceC2222961Bsh
                public final void LIZJ(PageElement pageElement, Integer num, String str) {
                    Intrinsics.checkNotNullParameter(pageElement, "pageElement");
                    ReaderClient readerClient2 = readerClient;
                    String str2 = readerClient2.LIZLLL;
                    if (str2 != null) {
                        ReaderEventListener readerEventListener = readerClient2.LIZJ;
                        if (readerEventListener != null) {
                            Intrinsics.checkNotNull(str2);
                            readerEventListener.LIZLLL(str2, pageElement, FlowAdState.Error, num, str);
                            return;
                        }
                        return;
                    }
                    BdpLogger.e("ReaderClient", "bookId is null");
                }
            };
            readerClient.LIZJ = c2222701BsH.LIZLLL;
            Context context2 = c2222701BsH.LIZ;
            C2220501Boj c2220501Boj = c2222701BsH.LIZIZ;
            PageFactory pageFactory3 = c2222701BsH.LIZJ;
            Intrinsics.checkNotNull(pageFactory3);
            C2222271Bra c2222271Bra = new C2222271Bra(context2, c2220501Boj, pageFactory3, new InterfaceC2222531Bs0() { // from class: X.1BsG
                @Override // X.InterfaceC2222531Bs0
                public final void LIZJ() {
                    ReaderEventListener readerEventListener = c2222701BsH.LIZLLL;
                    if (readerEventListener != null) {
                        readerEventListener.LIZJ();
                    }
                }

                @Override // X.InterfaceC2222531Bs0
                public final void LJ(AbstractC2222411Bro page) {
                    ReaderEventListener readerEventListener;
                    Intrinsics.checkNotNullParameter(page, "page");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onScrollMove, contentId=");
                    sb.append(page.getContentId());
                    sb.append(", index=");
                    sb.append(page.getIndexOfContent().LIZIZ());
                    BdpLogger.i("ReaderClient", StringBuilderCache.release(sb));
                    ReaderClient readerClient2 = readerClient;
                    readerClient2.LJFF = true;
                    String str = readerClient2.LIZLLL;
                    if (str != null && (readerEventListener = c2222701BsH.LIZLLL) != null) {
                        readerEventListener.LJI(str, page.getComposedChapter().LIZ.LIZ, page.getComposedChapter().LIZ.LJ.ordinal(), ReaderEventListener.ScrollChangeAction.ScrollStart, false);
                    }
                }

                @Override // X.InterfaceC2222531Bs0
                public final void LIZIZ(float f, float f2) {
                    ReaderEventListener readerEventListener = c2222701BsH.LIZLLL;
                    if (readerEventListener != null) {
                        readerEventListener.LIZIZ(f, f2);
                    }
                }

                @Override // X.InterfaceC2222531Bs0
                public final void LIZLLL(AbstractC2222411Bro page, boolean z) {
                    Intrinsics.checkNotNullParameter(page, "page");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onScrollStay, contentId=");
                    sb.append(page.getContentId());
                    sb.append(", index=");
                    sb.append(page.getIndexOfContent().LIZIZ());
                    sb.append(", contentOfLastVisiblePageReachEnd=");
                    sb.append(z);
                    BdpLogger.i("ReaderClient", StringBuilderCache.release(sb));
                    ReaderClient readerClient2 = readerClient;
                    String str = readerClient2.LIZLLL;
                    if (str == null) {
                        return;
                    }
                    C2222271Bra c2222271Bra2 = readerClient2.LIZ;
                    if (c2222271Bra2 != null) {
                        c2222271Bra2.LIZJ(page.getComposedChapter().LIZ.LIZLLL.LJFF);
                    }
                    ReaderEventListener readerEventListener = c2222701BsH.LIZLLL;
                    if (readerEventListener != null) {
                        readerEventListener.LJI(str, page.getComposedChapter().LIZ.LIZ, page.getComposedChapter().LIZ.LJ.ordinal(), ReaderEventListener.ScrollChangeAction.ScrollEnd, z);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC2222531Bs0
                public final void LJI(int i, final AbstractC2222411Bro pageAfterChange, AbstractC2222411Bro pageBeforeChange) {
                    C2222881BsZ c2222881BsZLJIILIIL;
                    List<GeneralElement> listEmptyList;
                    ChapterContentReaderPage chapterContentReaderPage;
                    InterfaceC2222611Bs8 interfaceC2222611Bs8;
                    int i2;
                    C2222881BsZ c2222881BsZLJIIJJI;
                    PageElement pageElement;
                    List<GeneralElement> listEmptyList2;
                    ChapterContentReaderPage chapterContentReaderPage2;
                    InterfaceC2222611Bs8 interfaceC2222611Bs82;
                    Intrinsics.checkNotNullParameter(pageAfterChange, "pageAfterChange");
                    Intrinsics.checkNotNullParameter(pageBeforeChange, "pageBeforeChange");
                    String str = readerClient.LIZLLL;
                    if (str == null) {
                        return;
                    }
                    pageAfterChange.LJIILLIIL();
                    if (i != -1) {
                        if (i == 1) {
                            ReaderEventListener readerEventListener = readerClient.LIZJ;
                            if (readerEventListener != null) {
                                String str2 = pageAfterChange.getComposedChapter().LIZ.LIZ;
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if ((pageAfterChange instanceof InterfaceC2222611Bs8) && (interfaceC2222611Bs82 = (InterfaceC2222611Bs8) pageAfterChange) != null) {
                                    pageElement = interfaceC2222611Bs82.getPageElement();
                                } else {
                                    pageElement = null;
                                }
                                if (!(pageAfterChange instanceof ChapterContentReaderPage) || (chapterContentReaderPage2 = (ChapterContentReaderPage) pageAfterChange) == null || (listEmptyList2 = chapterContentReaderPage2.getGeneralElementList()) == null) {
                                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                                }
                                i2 = 1;
                                readerEventListener.LJ(str, str2, jCurrentTimeMillis, pageElement, listEmptyList2);
                            } else {
                                i2 = 1;
                            }
                            if (pageAfterChange.LJIILJJIL()) {
                                PageFactory pageFactory4 = readerClient.LIZIZ;
                                if (pageFactory4 != null && (c2222881BsZLJIIJJI = pageFactory4.LJIIJJI(pageAfterChange.getComposedChapter().LIZ.LIZ)) != null) {
                                    if (readerClient.LIZIZ != null) {
                                        Object[] objArr = new Object[i2];
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("setRelatedContentIndex pre: ");
                                        sb.append(c2222881BsZLJIIJJI.LIZ);
                                        sb.append(", ");
                                        PageFactory pageFactory5 = readerClient.LIZIZ;
                                        Intrinsics.checkNotNull(pageFactory5);
                                        sb.append(pageFactory5.LJIILL(pageAfterChange.getComposedChapter().LIZ.LIZ) + 1);
                                        objArr[0] = StringBuilderCache.release(sb);
                                        BdpLogger.d("ReaderClient", objArr);
                                        PageFactory pageFactory6 = readerClient.LIZIZ;
                                        Intrinsics.checkNotNull(pageFactory6);
                                        String str3 = c2222881BsZLJIIJJI.LIZ;
                                        PageFactory pageFactory7 = readerClient.LIZIZ;
                                        Intrinsics.checkNotNull(pageFactory7);
                                        pageFactory6.LJIJ(pageFactory7.LJIILL(pageAfterChange.getComposedChapter().LIZ.LIZ) + 1, str3);
                                    }
                                    PageFactory pageFactory8 = readerClient.LIZIZ;
                                    if (pageFactory8 != null) {
                                        pageFactory8.LJI(c2222881BsZLJIIJJI.LIZ, new C1919130zvo((Integer) null, 3), new InterfaceC2222981Bsj() { // from class: X.1BsK
                                            @Override // X.InterfaceC2222981Bsj
                                            public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj) {
                                                return C2223041Bsp.LIZ(this, interfaceC2222981Bsj);
                                            }

                                            @Override // X.InterfaceC2222981Bsj
                                            public final void onFailed(int i3) {
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("pre compose next chapter for ");
                                                sb2.append(pageAfterChange.getComposedChapter().LIZ.LIZ);
                                                sb2.append(" failed, errCode=");
                                                sb2.append(i3);
                                                BdpLogger.e("ReaderClient", StringBuilderCache.release(sb2));
                                            }

                                            @Override // X.InterfaceC2222981Bsj
                                            public final void LIZIZ(C2222501Brx composedResult, boolean z) {
                                                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                                                Lazy<PerformanceMonitor> lazy = PerformanceMonitor.LJ;
                                                C0JSL.LIZ().LIZIZ(composedResult.LIZ.LIZ);
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("pre compose next chapter for ");
                                                sb2.append(pageAfterChange.getComposedChapter().LIZ.LIZ);
                                                sb2.append(" done, new contentId=");
                                                sb2.append(composedResult.LIZ.LIZ);
                                                BdpLogger.d("ReaderClient", StringBuilderCache.release(sb2));
                                            }

                                            @Override // X.InterfaceC2222981Bsj
                                            public final void LIZ(int i3, int i4, C2222501Brx composedResult) {
                                                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                Object[] objArr2 = new Object[i2];
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("pre compose next chapter for ");
                                sb2.append(pageAfterChange.getComposedChapter().LIZ.LIZ);
                                sb2.append(" failed, nextMeta is null");
                                objArr2[0] = StringBuilderCache.release(sb2);
                                BdpLogger.d("ReaderClient", objArr2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    PageElement pageElement2 = null;
                    ReaderEventListener readerEventListener2 = readerClient.LIZJ;
                    if (readerEventListener2 != null) {
                        String str4 = pageAfterChange.getComposedChapter().LIZ.LIZ;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if ((pageAfterChange instanceof InterfaceC2222611Bs8) && (interfaceC2222611Bs8 = (InterfaceC2222611Bs8) pageAfterChange) != null) {
                            pageElement2 = interfaceC2222611Bs8.getPageElement();
                        }
                        if (!(pageAfterChange instanceof ChapterContentReaderPage) || (chapterContentReaderPage = (ChapterContentReaderPage) pageAfterChange) == null || (listEmptyList = chapterContentReaderPage.getGeneralElementList()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        readerEventListener2.LJ(str, str4, jCurrentTimeMillis2, pageElement2, listEmptyList);
                    }
                    if (!pageAfterChange.LJIILL()) {
                        return;
                    }
                    PageFactory pageFactory9 = readerClient.LIZIZ;
                    if (pageFactory9 != null && (c2222881BsZLJIILIIL = pageFactory9.LJIILIIL(pageAfterChange.getComposedChapter().LIZ.LIZ)) != null) {
                        if (readerClient.LIZIZ != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("setRelatedContentIndex pre: ");
                            sb3.append(c2222881BsZLJIILIIL.LIZ);
                            sb3.append(", ");
                            PageFactory pageFactory10 = readerClient.LIZIZ;
                            Intrinsics.checkNotNull(pageFactory10);
                            sb3.append(pageFactory10.LJIILL(pageAfterChange.getComposedChapter().LIZ.LIZ) - 1);
                            BdpLogger.d("ReaderClient", StringBuilderCache.release(sb3));
                            PageFactory pageFactory11 = readerClient.LIZIZ;
                            Intrinsics.checkNotNull(pageFactory11);
                            String str5 = c2222881BsZLJIILIIL.LIZ;
                            PageFactory pageFactory12 = readerClient.LIZIZ;
                            Intrinsics.checkNotNull(pageFactory12);
                            pageFactory11.LJIJ(pageFactory12.LJIILL(pageAfterChange.getComposedChapter().LIZ.LIZ) - 1, str5);
                        }
                        PageFactory pageFactory13 = readerClient.LIZIZ;
                        if (pageFactory13 == null) {
                            return;
                        }
                        pageFactory13.LJI(c2222881BsZLJIILIIL.LIZ, new C1919130zvo((Integer) null, 3), new InterfaceC2222981Bsj() { // from class: X.1BsJ
                            @Override // X.InterfaceC2222981Bsj
                            public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj) {
                                return C2223041Bsp.LIZ(this, interfaceC2222981Bsj);
                            }

                            @Override // X.InterfaceC2222981Bsj
                            public final void onFailed(int i3) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("pre compose previoud chapter for ");
                                sb4.append(pageAfterChange.getComposedChapter().LIZ.LIZ);
                                sb4.append(" failed, errCode=");
                                sb4.append(i3);
                                BdpLogger.e("ReaderClient", StringBuilderCache.release(sb4));
                            }

                            @Override // X.InterfaceC2222981Bsj
                            public final void LIZIZ(C2222501Brx composedResult, boolean z) {
                                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                                Lazy<PerformanceMonitor> lazy = PerformanceMonitor.LJ;
                                C0JSL.LIZ().LIZIZ(composedResult.LIZ.LIZ);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("pre compose previous chapter for ");
                                sb4.append(pageAfterChange.getComposedChapter().LIZ.LIZ);
                                sb4.append(" done, new contentId=");
                                sb4.append(composedResult.LIZ.LIZ);
                                BdpLogger.d("ReaderClient", StringBuilderCache.release(sb4));
                            }

                            @Override // X.InterfaceC2222981Bsj
                            public final void LIZ(int i3, int i4, C2222501Brx composedResult) {
                                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                            }
                        });
                        return;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("pre compose previous chapter for ");
                    sb4.append(pageAfterChange.getComposedChapter().LIZ.LIZ);
                    sb4.append(" failed, nextMeta is null");
                    BdpLogger.d("ReaderClient", StringBuilderCache.release(sb4));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC2222531Bs0
                public final void LJFF(int i, int i2, AbstractC2222411Bro pageAfterChange, AbstractC2222411Bro pageBeforeChange) throws JSONException {
                    JSONObject jSONObject;
                    Integer numValueOf;
                    PageElement pageElement;
                    JSONObject jSONObject2;
                    Integer numValueOf2;
                    InterfaceC2222611Bs8 interfaceC2222611Bs8;
                    C2222321Brf c2222321Brf;
                    InterfaceC2222611Bs8 interfaceC2222611Bs82;
                    C2222321Brf c2222321Brf2;
                    JSONObject jSONObject3;
                    Integer numValueOf3;
                    PageElement pageElement2;
                    JSONObject jSONObject4;
                    Integer numValueOf4;
                    InterfaceC2222611Bs8 interfaceC2222611Bs83;
                    C2222321Brf c2222321Brf3;
                    InterfaceC2222611Bs8 interfaceC2222611Bs84;
                    C2222321Brf c2222321Brf4;
                    Intrinsics.checkNotNullParameter(pageAfterChange, "pageAfterChange");
                    Intrinsics.checkNotNullParameter(pageBeforeChange, "pageBeforeChange");
                    pageBeforeChange.LJIJ();
                    pageAfterChange.LJIIZILJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPageChangeDismiss:position=");
                    sb.append(i);
                    sb.append(", direction=");
                    sb.append(i2);
                    BdpLogger.i("ReaderClient", StringBuilderCache.release(sb));
                    String str = readerClient.LIZLLL;
                    if (str == null) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("update currentProgress: contentId=");
                    sb2.append(pageAfterChange.getComposedChapter().LIZ.LIZ);
                    sb2.append(", rangeStart=");
                    sb2.append(pageAfterChange.getComposedPage().LIZIZ.getFirst());
                    BdpLogger.d("ReaderClient", StringBuilderCache.release(sb2));
                    readerClient.LJ = new C2222521Brz(str, pageAfterChange.getComposedChapter().LIZ.LIZ, pageAfterChange.getComposedPage().LIZIZ.getFirst());
                    C2222271Bra c2222271Bra2 = readerClient.LIZ;
                    if (c2222271Bra2 != null) {
                        c2222271Bra2.LIZJ(pageAfterChange.getComposedChapter().LIZ.LIZLLL.LJFF);
                    }
                    PageElement pageElement3 = null;
                    if (i2 != -1) {
                        if (i2 != 1) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onPageChangeDismiss:direction=");
                            sb3.append(i2);
                            sb3.append(" is not supported");
                            BdpLogger.e("ReaderClient", StringBuilderCache.release(sb3));
                            return;
                        }
                        PageFactory pageFactory4 = readerClient.LIZIZ;
                        if ((pageFactory4 == null || pageFactory4.LJIIJJI(pageAfterChange.getContentId()) == null) && pageAfterChange.LJIILL() && pageAfterChange.getComposedChapter().LIZ.LJ == Chapter.LockState.UNLOCKED) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("onPageChangeDismiss: contentId=");
                            sb4.append(pageAfterChange.getContentId());
                            sb4.append(", index=");
                            sb4.append(pageAfterChange.getIndexOfContent().LIZIZ());
                            sb4.append(", type=");
                            sb4.append(pageAfterChange.getClass().getName());
                            sb4.append(" is last page of content");
                            BdpLogger.i("ReaderClient", StringBuilderCache.release(sb4));
                            jSONObject3 = new JSONObject();
                            try {
                                jSONObject3.put("isLastContent", true);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.dom.ReaderClient$Builder$build$1$2", "onPageChangeDismiss", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("ReaderClient", "onPageChangeDismiss: put isLastContent failed");
                            }
                        } else {
                            jSONObject3 = null;
                        }
                        String str2 = pageAfterChange.getComposedChapter().LIZ.LIZ;
                        String str3 = pageAfterChange.getComposedChapter().LIZ.LIZLLL.LIZIZ;
                        int first = pageAfterChange.getComposedPage().LIZIZ.getFirst();
                        String viewType = pageAfterChange.getViewType();
                        AbstractC2222631BsA indexOfContent = pageAfterChange.getIndexOfContent();
                        if ((indexOfContent instanceof C2222321Brf) && (c2222321Brf4 = (C2222321Brf) indexOfContent) != null) {
                            numValueOf3 = Integer.valueOf(c2222321Brf4.LIZIZ);
                        } else {
                            numValueOf3 = null;
                        }
                        int iOrdinal = pageAfterChange.getComposedChapter().LIZ.LJ.ordinal();
                        if ((pageAfterChange instanceof InterfaceC2222611Bs8) && (interfaceC2222611Bs84 = (InterfaceC2222611Bs8) pageAfterChange) != null) {
                            pageElement2 = interfaceC2222611Bs84.getPageElement();
                        } else {
                            pageElement2 = null;
                        }
                        C2222841BsV c2222841BsV = new C2222841BsV(str2, str3, first, viewType, numValueOf3, iOrdinal, pageElement2, jSONObject3);
                        PageFactory pageFactory5 = readerClient.LIZIZ;
                        if ((pageFactory5 == null || pageFactory5.LJIIJJI(pageBeforeChange.getContentId()) == null) && pageBeforeChange.LJIILL() && pageBeforeChange.getComposedChapter().LIZ.LJ == Chapter.LockState.UNLOCKED) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("onPageChangeDismiss: contentId=");
                            sb5.append(pageBeforeChange.getContentId());
                            sb5.append(", index=");
                            sb5.append(pageBeforeChange.getIndexOfContent().LIZIZ());
                            sb5.append(", type=");
                            sb5.append(pageBeforeChange.getClass().getName());
                            sb5.append(" is last page of content");
                            BdpLogger.i("ReaderClient", StringBuilderCache.release(sb5));
                            jSONObject4 = new JSONObject();
                            try {
                                jSONObject4.put("isLastContent", true);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.rea1.dom.ReaderClient$Builder$build$1$2", "onPageChangeDismiss", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("ReaderClient", "onPageChangeDismiss: put isLastContent failed");
                            }
                        } else {
                            jSONObject4 = null;
                        }
                        String str4 = pageBeforeChange.getComposedChapter().LIZ.LIZ;
                        String str5 = pageBeforeChange.getComposedChapter().LIZ.LIZLLL.LIZIZ;
                        int first2 = pageBeforeChange.getComposedPage().LIZIZ.getFirst();
                        String viewType2 = pageBeforeChange.getViewType();
                        AbstractC2222631BsA indexOfContent2 = pageBeforeChange.getIndexOfContent();
                        if ((indexOfContent2 instanceof C2222321Brf) && (c2222321Brf3 = (C2222321Brf) indexOfContent2) != null) {
                            numValueOf4 = Integer.valueOf(c2222321Brf3.LIZIZ);
                        } else {
                            numValueOf4 = null;
                        }
                        int iOrdinal2 = pageBeforeChange.getComposedChapter().LIZ.LJ.ordinal();
                        if ((pageBeforeChange instanceof InterfaceC2222611Bs8) && (interfaceC2222611Bs83 = (InterfaceC2222611Bs8) pageBeforeChange) != null) {
                            pageElement3 = interfaceC2222611Bs83.getPageElement();
                        }
                        C2222841BsV c2222841BsV2 = new C2222841BsV(str4, str5, first2, viewType2, numValueOf4, iOrdinal2, pageElement3, jSONObject4);
                        ReaderEventListener readerEventListener = readerClient.LIZJ;
                        if (readerEventListener != null) {
                            readerEventListener.LJII(str, c2222841BsV2, c2222841BsV, ReaderEventListener.RollingDirection.Tail);
                            return;
                        }
                        return;
                    }
                    PageFactory pageFactory6 = readerClient.LIZIZ;
                    if ((pageFactory6 == null || pageFactory6.LJIIJJI(pageAfterChange.getContentId()) == null) && pageAfterChange.LJIILL() && pageAfterChange.getComposedChapter().LIZ.LJ == Chapter.LockState.UNLOCKED) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("onPageChangeDismiss: contentId=");
                        sb6.append(pageAfterChange.getContentId());
                        sb6.append(", index=");
                        sb6.append(pageAfterChange.getIndexOfContent().LIZIZ());
                        sb6.append(", type=");
                        sb6.append(pageAfterChange.getClass().getName());
                        sb6.append(" is last page of content");
                        BdpLogger.i("ReaderClient", StringBuilderCache.release(sb6));
                        jSONObject = new JSONObject();
                        try {
                            jSONObject.put("isLastContent", true);
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.rea1.dom.ReaderClient$Builder$build$1$2", "onPageChangeDismiss", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("ReaderClient", "onPageChangeDismiss: put isLastContent failed");
                        }
                    } else {
                        jSONObject = null;
                    }
                    String str6 = pageAfterChange.getComposedChapter().LIZ.LIZ;
                    String str7 = pageAfterChange.getComposedChapter().LIZ.LIZLLL.LIZIZ;
                    int first3 = pageAfterChange.getComposedPage().LIZIZ.getFirst();
                    String viewType3 = pageAfterChange.getViewType();
                    AbstractC2222631BsA indexOfContent3 = pageAfterChange.getIndexOfContent();
                    if ((indexOfContent3 instanceof C2222321Brf) && (c2222321Brf2 = (C2222321Brf) indexOfContent3) != null) {
                        numValueOf = Integer.valueOf(c2222321Brf2.LIZIZ);
                    } else {
                        numValueOf = null;
                    }
                    int iOrdinal3 = pageAfterChange.getComposedChapter().LIZ.LJ.ordinal();
                    if ((pageAfterChange instanceof InterfaceC2222611Bs8) && (interfaceC2222611Bs82 = (InterfaceC2222611Bs8) pageAfterChange) != null) {
                        pageElement = interfaceC2222611Bs82.getPageElement();
                    } else {
                        pageElement = null;
                    }
                    C2222841BsV c2222841BsV3 = new C2222841BsV(str6, str7, first3, viewType3, numValueOf, iOrdinal3, pageElement, jSONObject);
                    PageFactory pageFactory7 = readerClient.LIZIZ;
                    if ((pageFactory7 == null || pageFactory7.LJIIJJI(pageBeforeChange.getContentId()) == null) && pageBeforeChange.LJIILL() && pageBeforeChange.getComposedChapter().LIZ.LJ == Chapter.LockState.UNLOCKED) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("onPageChangeDismiss: contentId=");
                        sb7.append(pageBeforeChange.getContentId());
                        sb7.append(", index=");
                        sb7.append(pageBeforeChange.getIndexOfContent().LIZIZ());
                        sb7.append(", type=");
                        sb7.append(pageBeforeChange.getClass().getName());
                        sb7.append(" is last page of content");
                        BdpLogger.i("ReaderClient", StringBuilderCache.release(sb7));
                        jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("isLastContent", true);
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.bd.ap.m.rea1.dom.ReaderClient$Builder$build$1$2", "onPageChangeDismiss", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("ReaderClient", "onPageChangeDismiss: put isLastContent failed");
                        }
                    } else {
                        jSONObject2 = null;
                    }
                    String str8 = pageBeforeChange.getComposedChapter().LIZ.LIZ;
                    String str9 = pageBeforeChange.getComposedChapter().LIZ.LIZLLL.LIZIZ;
                    int first4 = pageBeforeChange.getComposedPage().LIZIZ.getFirst();
                    String viewType4 = pageBeforeChange.getViewType();
                    AbstractC2222631BsA indexOfContent4 = pageBeforeChange.getIndexOfContent();
                    if ((indexOfContent4 instanceof C2222321Brf) && (c2222321Brf = (C2222321Brf) indexOfContent4) != null) {
                        numValueOf2 = Integer.valueOf(c2222321Brf.LIZIZ);
                    } else {
                        numValueOf2 = null;
                    }
                    int iOrdinal4 = pageBeforeChange.getComposedChapter().LIZ.LJ.ordinal();
                    if ((pageBeforeChange instanceof InterfaceC2222611Bs8) && (interfaceC2222611Bs8 = (InterfaceC2222611Bs8) pageBeforeChange) != null) {
                        pageElement3 = interfaceC2222611Bs8.getPageElement();
                    }
                    C2222841BsV c2222841BsV4 = new C2222841BsV(str8, str9, first4, viewType4, numValueOf2, iOrdinal4, pageElement3, jSONObject2);
                    ReaderEventListener readerEventListener2 = readerClient.LIZJ;
                    if (readerEventListener2 != null) {
                        readerEventListener2.LJII(str, c2222841BsV3, c2222841BsV4, ReaderEventListener.RollingDirection.Head);
                    }
                }

                @Override // X.InterfaceC2222531Bs0
                public final boolean LIZ(ReaderEventListener.ViewType viewType, long j, int i, int i2, String str, String str2) {
                    Intrinsics.checkNotNullParameter(viewType, "viewType");
                    ReaderClient readerClient2 = readerClient;
                    if (!readerClient2.LJFF) {
                        if (readerClient2.LJI < 2 || !readerClient2.LJII) {
                            readerClient2.LJII = true;
                            C2222701BsH c2222701BsH2 = c2222701BsH;
                            ReaderEventListener readerEventListener = c2222701BsH2.LIZLLL;
                            if (readerEventListener != null) {
                                readerEventListener.LIZ(viewType, j, UIUtils.px2dip(c2222701BsH2.LIZ, i), UIUtils.px2dip(c2222701BsH.LIZ, i2), str, str2);
                            }
                            return true;
                        }
                        return false;
                    }
                    return false;
                }

                @Override // X.InterfaceC2222531Bs0
                public final void LJII(String contentId, String viewType, ReaderEventListener.ViewState state, String str, PageElement pageElement, C2222801BsR c2222801BsR, boolean z, Chapter.LockState lockState, String str2, Integer num) throws JSONException {
                    String str3;
                    String str4 = str;
                    Intrinsics.checkNotNullParameter(contentId, "contentId");
                    Intrinsics.checkNotNullParameter(viewType, "viewType");
                    Intrinsics.checkNotNullParameter(state, "state");
                    ReaderClient readerClient2 = readerClient;
                    String str5 = readerClient2.LIZLLL;
                    if (str5 == null) {
                        return;
                    }
                    if (str4 == null) {
                        PageFactory pageFactory4 = readerClient2.LIZIZ;
                        if (pageFactory4 != null && (str3 = pageFactory4.LJ) != null) {
                            IDataStorage iDataStorage = pageFactory4.LIZIZ;
                            Intrinsics.checkNotNull(str3);
                            C2222881BsZ chapterMetaById = iDataStorage.getChapterMetaById(str3, contentId);
                            if (chapterMetaById == null || (str4 = chapterMetaById.LIZIZ) == null) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    ReaderEventListener readerEventListener = c2222701BsH.LIZLLL;
                    if (readerEventListener != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("reachEnd", z);
                        readerEventListener.LJFF(str5, contentId, str4, viewType, state, pageElement, c2222801BsR, jSONObject, lockState, str2, num);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2222271Bra, new FrameLayout.LayoutParams(-1, -1));
            final Context context3 = c2222271Bra.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            c2222271Bra.addView(new View(context3) { // from class: X.048p
                public final float a;
                public final float b;
                public final float c;
                public final float d;
                public final Paint e;

                public final float getContentHeight() {
                    return this.c;
                }

                public final float getEdge() {
                    return this.a;
                }

                public final float getPadding() {
                    return this.d;
                }

                public final Paint getPaint() {
                    return this.e;
                }

                public final float getTitleHeight() {
                    return this.b;
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.pag.LoadingView", "com_bytedance_bdp_app_miniapp_reader_ui_page_LoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context3, null, 0);
                    Intrinsics.checkNotNullParameter(context3, "context");
                    this.a = UIUtils.dip2Px(context3, 24.0f);
                    this.b = UIUtils.dip2Px(context3, 56.0f);
                    this.c = UIUtils.dip2Px(context3, 32.0f);
                    this.d = UIUtils.dip2Px(context3, 16.0f);
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    paint.setAlpha(26);
                    this.e = paint;
                }

                @Override // android.view.View
                public final void onDraw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    super.onDraw(canvas);
                    float f = this.a;
                    float width = getWidth();
                    float f2 = this.a;
                    canvas.drawRect(f, f, width - f2, f2 + this.b, this.e);
                    float f3 = this.a;
                    float f4 = this.b + f3 + this.d;
                    float width2 = getWidth();
                    float f5 = this.a;
                    float f6 = this.b;
                    canvas.drawRect(f3, f4, (width2 - f5) - f5, f5 + f6 + this.d + f6, this.e);
                    float f7 = this.a;
                    float f8 = this.b;
                    float f9 = this.d;
                    float f10 = f7 + f8 + f9 + f8 + f9 + f9;
                    while (true) {
                        float f11 = this.c + f10;
                        float height = getHeight();
                        float f12 = this.a;
                        if (f11 < height - f12) {
                            canvas.drawRect(f12, f10, getWidth() - this.a, f10 + this.c, this.e);
                            f10 += this.c + this.d;
                        } else {
                            return;
                        }
                    }
                }
            }, new FrameLayout.LayoutParams(-1, -1));
            readerClient.LIZ = c2222271Bra;
            this.d = readerClient;
            addView(c2222271Bra);
            ((ReaderDataStorageService) appContext.getService(ReaderDataStorageService.class)).registerListener(new InterfaceC473280IaR() { // from class: X.1BsI
                @Override // X.InterfaceC473280IaR
                public final void LIZ(String bookId, final String contentId) {
                    String str;
                    String str2;
                    AbstractC2222311Bre currentPage;
                    Intrinsics.checkNotNullParameter(bookId, "bookId");
                    Intrinsics.checkNotNullParameter(contentId, "contentId");
                    final ReaderClient readerClient2 = this.LIZ.getReaderClient();
                    readerClient2.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reRender: ");
                    sb.append(bookId);
                    sb.append(", ");
                    sb.append(contentId);
                    int i = 0;
                    BdpLogger.i("ReaderClient", StringBuilderCache.release(sb));
                    String str3 = null;
                    if (readerClient2.LJ == null && readerClient2.LIZLLL != null) {
                        C2222271Bra c2222271Bra2 = readerClient2.LIZ;
                        if (c2222271Bra2 != null) {
                            currentPage = c2222271Bra2.getCurrentPage();
                        } else {
                            currentPage = null;
                        }
                        if (currentPage instanceof AbstractC2222411Bro) {
                            BdpLogger.i("ReaderClient", "reRender: currentPage is null, update currentProgress from ContentReaderPage");
                            String str4 = readerClient2.LIZLLL;
                            Intrinsics.checkNotNull(str4);
                            readerClient2.LJ = new C2222521Brz(str4, currentPage.getContentId(), ((AbstractC2222411Bro) currentPage).getComposedPage().LIZIZ.getFirst());
                        }
                    }
                    PageFactory pageFactory4 = readerClient2.LIZIZ;
                    if (pageFactory4 != null) {
                        str = pageFactory4.LJ;
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.areEqual(bookId, str)) {
                        Object[] objArr = new Object[1];
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("reRender: bookId not match, boundBookId=");
                        PageFactory pageFactory5 = readerClient2.LIZIZ;
                        if (pageFactory5 != null) {
                            str3 = pageFactory5.LJ;
                        }
                        sb2.append(str3);
                        sb2.append(", targetBookId=");
                        sb2.append(bookId);
                        objArr[0] = StringBuilderCache.release(sb2);
                        BdpLogger.e("ReaderClient", objArr);
                        return;
                    }
                    C2222751BsM.LIZ.remove(contentId);
                    C2222521Brz c2222521Brz = readerClient2.LJ;
                    if (c2222521Brz != null) {
                        str2 = c2222521Brz.LIZ;
                    } else {
                        str2 = null;
                    }
                    if (Intrinsics.areEqual(bookId, str2)) {
                        C2222521Brz c2222521Brz2 = readerClient2.LJ;
                        if (c2222521Brz2 != null) {
                            str3 = c2222521Brz2.LIZIZ;
                        }
                        if (Intrinsics.areEqual(contentId, str3)) {
                            Lazy<PerformanceMonitor> lazy = PerformanceMonitor.LJ;
                            PerformanceMonitor performanceMonitorLIZ = C0JSL.LIZ();
                            performanceMonitorLIZ.getClass();
                            if (performanceMonitorLIZ.LIZ.containsKey(contentId)) {
                                C2222801BsR c2222801BsR = performanceMonitorLIZ.LIZ.get(contentId);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("resetAfterUpdateContent: ");
                                sb3.append(contentId);
                                sb3.append(", ");
                                sb3.append(c2222801BsR);
                                BdpLogger.i("PerformanceMonitor", StringBuilderCache.release(sb3));
                                if (c2222801BsR != null && c2222801BsR.LIZJ != 0) {
                                    performanceMonitorLIZ.LIZ.put(contentId, C2222801BsR.LIZ(c2222801BsR, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0, PerformanceMonitor.Type.RE_RENDER, 7));
                                }
                            }
                            final Ref.IntRef intRef = new Ref.IntRef();
                            PageFactory pageFactory6 = readerClient2.LIZIZ;
                            if (pageFactory6 == null) {
                                return;
                            }
                            C2222521Brz c2222521Brz3 = readerClient2.LJ;
                            if (c2222521Brz3 != null) {
                                i = c2222521Brz3.LIZJ;
                            }
                            pageFactory6.LJI(contentId, new C1919130zvo(Integer.valueOf(i), true), new InterfaceC2222981Bsj() { // from class: com.bytedance.bdp.app.miniapp.reader.domain.ReaderClient$reRender$1
                                @Override // X.InterfaceC2222981Bsj
                                public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj) {
                                    return C2223041Bsp.LIZ(this, interfaceC2222981Bsj);
                                }

                                @Override // X.InterfaceC2222981Bsj
                                public final void onFailed(int i2) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("reRender failed, errCode=");
                                    sb4.append(i2);
                                    BdpLogger.e("ReaderClient", StringBuilderCache.release(sb4));
                                }

                                @Override // X.InterfaceC2222981Bsj
                                public final void LIZIZ(C2222501Brx composedResult, boolean z) {
                                    Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                                    BdpPool.postMain(new ALambdaS171S1200000_47(readerClient2, contentId, intRef, 3));
                                }

                                @Override // X.InterfaceC2222981Bsj
                                public final void LIZ(int i2, int i3, C2222501Brx composedResult) {
                                    Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                                    intRef.element = i3;
                                }
                            });
                            return;
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("reRender failed, currentProgress=");
                    sb4.append(readerClient2.LJ);
                    sb4.append(" not match");
                    BdpLogger.e("ReaderClient", StringBuilderCache.release(sb4));
                }
            });
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.bytedance.bdp.app.miniapp.reader.Reader.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Reader, width: ");
                    sb.append(Reader.this.getWidth());
                    sb.append(", height: ");
                    sb.append(Reader.this.getHeight());
                    BdpLogger.i("ReaderSize", StringBuilderCache.release(sb));
                    ViewTreeObserver viewTreeObserver = Reader.this.getViewTreeObserver();
                    final Reader reader = Reader.this;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1BrX
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Reader, onGlobalLayout, width: ");
                            sb2.append(reader.getWidth());
                            sb2.append(", height: ");
                            sb2.append(reader.getHeight());
                            BdpLogger.i("ReaderSize", StringBuilderCache.release(sb2));
                        }
                    });
                    if (pageFactory.LJIL("viewPost", new ALambdaS931S0100000_47(Reader.this, 40))) {
                        Reader.this.getReaderClient().LIZJ();
                    }
                }
            });
            return;
        }
        throw new IllegalArgumentException("PageFactory is null");
    }

    @Override // com.tt.miniapp.reader.BdpReader
    public final void updateDataComplete(String bookId, String contentId, final BdpReader.Callback callback) {
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDataComplete: bookId=");
        sb.append(bookId);
        sb.append(", contentId=");
        sb.append(contentId);
        BdpLogger.i("BdpReader", StringBuilderCache.release(sb));
        final ReaderClient readerClient = this.d;
        readerClient.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fillChapter: ");
        sb2.append(bookId);
        sb2.append(", ");
        sb2.append(contentId);
        BdpLogger.i("ReaderClient", StringBuilderCache.release(sb2));
        String str = readerClient.LIZLLL;
        if ((str != null && StringsKt__StringsKt.isBlank(str)) || !Intrinsics.areEqual(bookId, readerClient.LIZLLL)) {
            callback.onFail(1, "bookId is not match");
            return;
        }
        PageFactory pageFactory = readerClient.LIZIZ;
        if (pageFactory == null) {
            return;
        }
        pageFactory.LJI(contentId, new C1919130zvo((Integer) null, 3), new InterfaceC2222981Bsj() { // from class: com.bytedance.bdp.app.miniapp.reader.domain.ReaderClient$fillChapter$1
            @Override // X.InterfaceC2222981Bsj
            public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj) {
                return C2223041Bsp.LIZ(this, interfaceC2222981Bsj);
            }

            @Override // X.InterfaceC2222981Bsj
            public final void onFailed(int i) {
                BdpReader.Callback callback2 = callback;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("composer error, inner code=");
                sb3.append(i);
                callback2.onFail(3, StringBuilderCache.release(sb3));
            }

            @Override // X.InterfaceC2222981Bsj
            public final void LIZIZ(C2222501Brx composedResult, boolean z) {
                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                BdpPool.postMain(new ALambdaS572S0200000_47(readerClient, composedResult, 9));
                callback.onSuccess(new JSONObject());
            }

            @Override // X.InterfaceC2222981Bsj
            public final void LIZ(int i, int i2, C2222501Brx composedResult) {
                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
            }
        });
    }

    @Override // com.tt.miniapp.reader.BdpReader
    public final void operateNovelContent(String bookId, String contentId, String type, String operateType, final BdpReader.Callback callback) {
        IDataStorage iDataStorage;
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operateNovelContent: bookId=");
        sb.append(bookId);
        sb.append(", contentId=");
        sb.append(contentId);
        sb.append(", type=");
        sb.append(type);
        sb.append(", operateType=");
        sb.append(operateType);
        BdpLogger.i("BdpReader", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(operateType, "layout")) {
            ReaderClient readerClient = this.d;
            readerClient.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("composeChapter: ");
            sb2.append(bookId);
            sb2.append(", ");
            sb2.append(contentId);
            sb2.append(", ");
            sb2.append(readerClient.LIZIZ);
            BdpLogger.i("ReaderClient", StringBuilderCache.release(sb2));
            String str = readerClient.LIZLLL;
            if (str != null && !Intrinsics.areEqual(str, bookId)) {
                readerClient.LIZ();
            }
            readerClient.LIZLLL = bookId;
            PageFactory pageFactory = readerClient.LIZIZ;
            if (pageFactory != null) {
                pageFactory.LJ = bookId;
            }
            PageFactory pageFactory2 = readerClient.LIZIZ;
            if (pageFactory2 != null && (iDataStorage = pageFactory2.LIZIZ) != null && iDataStorage.getChapterMetaById(bookId, contentId) != null) {
                PageFactory pageFactory3 = readerClient.LIZIZ;
                if (pageFactory3 != null) {
                    pageFactory3.LJI(contentId, new C1919130zvo((Integer) null, 3), new InterfaceC2222981Bsj() { // from class: X.1BsL
                        @Override // X.InterfaceC2222981Bsj
                        public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj) {
                            return C2223041Bsp.LIZ(this, interfaceC2222981Bsj);
                        }

                        @Override // X.InterfaceC2222981Bsj
                        public final void onFailed(int i) {
                            BdpReader.Callback callback2 = callback;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("composer error, inner error code: ");
                            sb3.append(i);
                            callback2.onFail(3, StringBuilderCache.release(sb3));
                        }

                        @Override // X.InterfaceC2222981Bsj
                        public final void LIZIZ(C2222501Brx composedResult, boolean z) {
                            Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                            callback.onSuccess(new JSONObject());
                        }

                        @Override // X.InterfaceC2222981Bsj
                        public final void LIZ(int i, int i2, C2222501Brx composedResult) {
                            Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                        }
                    });
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                callback.onFail(2, "composer error, page factory is null");
                return;
            }
            callback.onFail(5, "chapter meta not found");
            return;
        }
        callback.onFail(1, "invalid operateType");
    }

    @Override // com.tt.miniapp.reader.BdpReader
    public final void updateRenderContent(String bookId, String contentId, int i, boolean z, BdpReader.Callback callback) {
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRenderContent: bookId=");
        sb.append(bookId);
        sb.append(", contentId=");
        sb.append(contentId);
        sb.append(", offset=");
        sb.append(i);
        sb.append(", forceReload=");
        sb.append(z);
        BdpLogger.i("BdpReader", StringBuilderCache.release(sb));
        Lazy<PerformanceMonitor> lazy = PerformanceMonitor.LJ;
        PerformanceMonitor performanceMonitorLIZ = C0JSL.LIZ();
        performanceMonitorLIZ.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = performanceMonitorLIZ.LIZIZ;
        if (str == null) {
            performanceMonitorLIZ.LIZIZ = bookId;
        } else if (!Intrinsics.areEqual(str, bookId)) {
            performanceMonitorLIZ.LIZ.clear();
            performanceMonitorLIZ.LIZIZ = bookId;
        }
        if (performanceMonitorLIZ.LIZJ > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateContentNativeStart: ");
            sb2.append(contentId);
            sb2.append(", FIRST");
            BdpLogger.i("PerformanceMonitor", StringBuilderCache.release(sb2));
            performanceMonitorLIZ.LIZ.put(contentId, new C2222801BsR(performanceMonitorLIZ.LIZJ, performanceMonitorLIZ.LIZLLL, jCurrentTimeMillis, 0L, PerformanceMonitor.Type.FIRST, 8184));
            performanceMonitorLIZ.LIZJ = 0L;
            performanceMonitorLIZ.LIZLLL = 0L;
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateContentNativeStart: ");
            sb3.append(contentId);
            sb3.append(", UPDATE");
            BdpLogger.i("PerformanceMonitor", StringBuilderCache.release(sb3));
            performanceMonitorLIZ.LIZ.put(contentId, new C2222801BsR(0L, 0L, jCurrentTimeMillis, 0L, PerformanceMonitor.Type.UPDATE, 8187));
        }
        this.d.LIZIZ(bookId, contentId, i, z, callback);
    }

    @Override // com.tt.miniapp.reader.BdpReader
    public final void updateElementConfig(String bookId, int i, int i2, List<? extends PageElement> pageElementList, List<GeneralElement> generalElementList, BdpReader.Callback callback) {
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(pageElementList, "pageElementList");
        Intrinsics.checkNotNullParameter(generalElementList, "generalElementList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateElementConfig: bookId=");
        sb.append(bookId);
        sb.append(", flowAdIntervalDuration=");
        sb.append(i);
        sb.append(", flowAdIntervalPreloadDuration=");
        sb.append(i2);
        sb.append(", pageElementList=");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(pageElementList, null, null, null, 0, null, null, 63, null));
        sb.append(", generalElementList=");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(generalElementList, null, null, null, 0, null, null, 63, null));
        BdpLogger.i("BdpReader", StringBuilderCache.release(sb));
        ((ReaderPageFactoryService) this.b.getService(ReaderPageFactoryService.class)).getPageFactory().LJIJJ(bookId, i, i2, pageElementList, generalElementList, callback);
    }
}
