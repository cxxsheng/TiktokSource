package com.ss.android.ugc.aweme.shortvideo.util.textcorrection;

import X.C13318052z;
import X.C1382960lz1;
import X.C1383010lz6;
import X.C759580Tk9;
import X.RunnableC1382950lz0;
import android.content.Context;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ClickableSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.experiment.PublishTitleErrorCorrectionRequestDelayExperiment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.util.textcorrection.EditorItem;
import com.ss.android.ugc.aweme.textcorrection.ErrorTextDataRes;
import com.ss.android.ugc.aweme.textcorrection.Replacements;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectResult;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectionApi;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectionResponse;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.o2;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EditorItem implements TextWatcher {
    public final Context a;
    public final C759580Tk9 b;
    public final String c;
    public final ContentCorrectionMobUtils d;
    public final Function2<EditorItem, C1383010lz6, Unit> e;
    public final Function0<Unit> f;
    public final TransmitHandler g;
    public final RunnableC1382950lz0 h;
    public Disposable i;
    public Set<C1383010lz6> j;
    public final Object k;

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final void LIZ() {
        boolean z;
        synchronized (this.k) {
            z = true;
            if (!this.j.isEmpty()) {
                this.j.clear();
            } else {
                z = false;
            }
        }
        if (z) {
            LIZLLL();
        }
    }

    public final void LIZIZ() {
        C1382960lz1.LIZ("notifyRequestCorrectionData");
        QmiHandler.removeCallbacks2(this.g, this.h);
        this.g.postDelayed(this.h, ((Number) PublishTitleErrorCorrectionRequestDelayExperiment.LIZ.getValue()).longValue());
    }

    public final void LIZLLL() {
        C759580Tk9 c759580Tk9 = this.b;
        c759580Tk9.getClass();
        Editable text = c759580Tk9.LIZ.getText();
        if (text != null) {
            Object[] spans = text.getSpans(0, text.length(), C13318052z.class);
            if (spans != null && spans.length != 0) {
                for (Object obj : spans) {
                    text.removeSpan(obj);
                }
            }
        }
        synchronized (this.k) {
            Iterator it = ((HashSet) this.j).iterator();
            while (it.hasNext()) {
                C1383010lz6 c1383010lz6 = (C1383010lz6) it.next();
                if (!this.b.LIZIZ(c1383010lz6.LIZJ, c1383010lz6.LIZLLL, c1383010lz6.LIZ)) {
                    it.remove();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("纠错原始信息不匹配：");
                    sb.append(c1383010lz6.LIZ);
                    sb.append(',');
                    sb.append(c1383010lz6.LIZJ);
                    sb.append(',');
                    sb.append(c1383010lz6.LIZLLL);
                    C1382960lz1.LIZ(StringBuilderCache.release(sb));
                } else {
                    C759580Tk9 c759580Tk92 = this.b;
                    final Context context = this.a;
                    final ALambdaS554S0200000_29 aLambdaS554S0200000_29 = new ALambdaS554S0200000_29(c1383010lz6, this, 64);
                    ClickableSpan clickableSpan = new ClickableSpan(context, aLambdaS554S0200000_29) { // from class: X.052z
                        public final Context a;
                        public final Function0<Unit> b;

                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View widget) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            this.b.invoke();
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0616ee));
                            ds.bgColor = 1308503125;
                            ds.setUnderlineText(false);
                        }

                        {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(aLambdaS554S0200000_29, "onClick");
                            this.a = context;
                            this.b = aLambdaS554S0200000_29;
                        }
                    };
                    int i = c1383010lz6.LIZJ;
                    int i2 = c1383010lz6.LIZLLL;
                    c759580Tk92.getClass();
                    Editable text2 = c759580Tk92.LIZ.getText();
                    if (text2 != null) {
                        text2.setSpan(clickableSpan, i, i2, 17);
                    }
                }
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        this.f.invoke();
        synchronized (this.k) {
            Iterator it = ((HashSet) this.j).iterator();
            z = false;
            while (it.hasNext()) {
                C1383010lz6 c1383010lz6 = (C1383010lz6) it.next();
                if (!this.b.LIZIZ(c1383010lz6.LIZJ, c1383010lz6.LIZLLL, c1383010lz6.LIZ)) {
                    it.remove();
                    z = true;
                }
            }
        }
        if (z) {
            LIZLLL();
        }
        LIZIZ();
    }

    public final void LIZJ(TextCorrectResult textCorrectResult) {
        String strJoinToString$default;
        String value;
        Replacements replacements;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result: ");
        List<ErrorTextDataRes> matches = textCorrectResult.getMatches();
        if (matches == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(matches, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS387S0000000_29.get$arr$(186), 30, null)) == null) {
            strJoinToString$default = "empty";
        }
        sb.append(strJoinToString$default);
        C1382960lz1.LIZ(StringBuilderCache.release(sb));
        HashSet hashSet = new HashSet();
        List<ErrorTextDataRes> matches2 = textCorrectResult.getMatches();
        if (matches2 != null) {
            for (ErrorTextDataRes errorTextDataRes : matches2) {
                String originalText = errorTextDataRes.getOriginalText();
                if (originalText == null) {
                    originalText = "";
                }
                List<Replacements> replacements2 = errorTextDataRes.getReplacements();
                if (replacements2 == null || (replacements = (Replacements) CollectionsKt___CollectionsKt.firstOrNull((List) replacements2)) == null || (value = replacements.getValue()) == null) {
                    value = "";
                }
                hashSet.add(new C1383010lz6(originalText, value, errorTextDataRes.getOffset(), errorTextDataRes.getOffset() + errorTextDataRes.getLength()));
            }
        }
        synchronized (this.k) {
            this.j = hashSet;
        }
        LIZLLL();
        synchronized (this.k) {
            for (final C1383010lz6 errorData : this.j) {
                final ContentCorrectionMobUtils contentCorrectionMobUtils = this.d;
                final String creationId = this.c;
                contentCorrectionMobUtils.getClass();
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                Schedulers.computation().scheduleDirect(new Runnable() { // from class: com.ss.android.ugc.aweme.shortvideo.util.textcorrection.ContentCorrectionMobUtils$mobTextErrorShow$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ContentCorrectionMobUtils contentCorrectionMobUtils2 = contentCorrectionMobUtils;
                        Object obj = contentCorrectionMobUtils2.LIZIZ;
                        C1383010lz6 c1383010lz6 = errorData;
                        synchronized (obj) {
                            if (contentCorrectionMobUtils2.LIZ.get(c1383010lz6) != null) {
                                return;
                            }
                            contentCorrectionMobUtils2.LIZ.put(c1383010lz6, Unit.INSTANCE);
                            CreativeMonitorExperiment.LJII("text_error_show", new ALambdaS154S1100000_29(creationId, errorData, 14));
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        r3.LJ = true;
        r2 = r5.d;
        r1 = r5.c;
        r2.getClass();
        com.ss.android.ugc.aweme.shortvideo.util.textcorrection.ContentCorrectionMobUtils.LIZ(r1, "delete", r3);
     */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void beforeTextChanged(java.lang.CharSequence r6, int r7, int r8, int r9) {
        /*
            r5 = this;
            if (r8 <= 0) goto L3c
            if (r9 != 0) goto L3c
            int r7 = r7 + r8
            java.lang.Object r4 = r5.k
            monitor-enter(r4)
            java.util.Set<X.0lz6> r0 = r5.j     // Catch: java.lang.Throwable -> L38
            java.util.HashSet r0 = (java.util.HashSet) r0     // Catch: java.lang.Throwable -> L38
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L38
        L10:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L3b
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L38
            X.0lz6 r3 = (X.C1383010lz6) r3     // Catch: java.lang.Throwable -> L38
            int r0 = r3.LIZJ     // Catch: java.lang.Throwable -> L38
            if (r7 <= r0) goto L10
            int r0 = r3.LIZLLL     // Catch: java.lang.Throwable -> L38
            if (r7 > r0) goto L10
            boolean r0 = r3.LJ     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L10
            r0 = 1
            r3.LJ = r0     // Catch: java.lang.Throwable -> L38
            com.ss.android.ugc.aweme.shortvideo.util.textcorrection.ContentCorrectionMobUtils r2 = r5.d     // Catch: java.lang.Throwable -> L38
            java.lang.String r1 = r5.c     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = "delete"
            r2.getClass()     // Catch: java.lang.Throwable -> L38
            com.ss.android.ugc.aweme.shortvideo.util.textcorrection.ContentCorrectionMobUtils.LIZ(r1, r0, r3)     // Catch: java.lang.Throwable -> L38
            goto L3b
        L38:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L3b:
            monitor-exit(r4)
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.util.textcorrection.EditorItem.beforeTextChanged(java.lang.CharSequence, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0lz0] */
    public EditorItem(Context context, C759580Tk9 source, String creationId, ContentCorrectionMobUtils mobUtils, Function2<? super EditorItem, ? super C1383010lz6, Unit> showPopupWindow, Function0<Unit> hidePopupWindow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(mobUtils, "mobUtils");
        Intrinsics.checkNotNullParameter(showPopupWindow, "showPopupWindow");
        Intrinsics.checkNotNullParameter(hidePopupWindow, "hidePopupWindow");
        this.a = context;
        this.b = source;
        this.c = creationId;
        this.d = mobUtils;
        this.e = showPopupWindow;
        this.f = hidePopupWindow;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EditorItem_<init>_handler");
        this.g = transmitHandler;
        this.h = new Runnable() { // from class: X.0lz0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final EditorItem editorItem = this.a;
                if (editorItem.i == null) {
                    String strLIZ = editorItem.b.LIZ();
                    if (TextUtils.isEmpty(strLIZ)) {
                        editorItem.LIZ();
                        return;
                    }
                    String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
                    TextCorrectionApi textCorrectionApi = (TextCorrectionApi) CreativeNetworkFactory.LIZ(strLIZIZ, TextCorrectionApi.class, 1119, null);
                    String json = GsonUtil.toJson(new String[]{strLIZ});
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    textCorrectionApi.getErrorText(json, ProfileManager.VERSION, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TextCorrectionResponse>() { // from class: X.0lyz
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                            editorItem.i = null;
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                            editorItem.i = d;
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable ex) {
                            Intrinsics.checkNotNullParameter(ex, "ex");
                            C1G59.LJIIIIZZ(C0GHI.LIZIZ, "PublishContentCorrectionLogger", ex);
                            EditorItem editorItem2 = editorItem;
                            editorItem2.i = null;
                            editorItem2.LIZ();
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(TextCorrectionResponse textCorrectionResponse) {
                            String str;
                            TextCorrectionResponse t2 = textCorrectionResponse;
                            Intrinsics.checkNotNullParameter(t2, "t");
                            try {
                                List<String> data = t2.getData();
                                if (data != null) {
                                    str = (String) CollectionsKt___CollectionsKt.getOrNull(data, 0);
                                } else {
                                    str = null;
                                }
                                TextCorrectResult textCorrectResult = (TextCorrectResult) GsonUtil.fromJson(str, TextCorrectResult.class);
                                if (textCorrectResult == null) {
                                    textCorrectResult = new TextCorrectResult();
                                }
                                editorItem.LIZJ(textCorrectResult);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.textcorrection.EditorItem$realRequestCorrectionData$1", "onex", "java/lang/Exception", ProfileManager.VERSION);
                                editorItem.LIZ();
                            }
                        }
                    });
                }
            }
        };
        this.j = new HashSet();
        this.k = new Object();
        source.LIZ.setMovementMethod(o2.LIZ);
    }
}
