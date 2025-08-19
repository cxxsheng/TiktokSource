package com.bytedance.android.livesdk.livecommerce.iron.ui;

import X.C04ER;
import X.C0ADD;
import X.C0OKQ;
import X.C0OKR;
import X.C0OR7;
import X.C0XNL;
import X.C1046803wN;
import X.C1630880sQt;
import X.C623660ORl;
import X.InterfaceC623690ORo;
import Y.AConsumerS101S0100000_14;
import android.animation.Animator;
import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.android.ec.model.live.ECElementText;
import com.bytedance.android.ec.model.live.ECUICountDown;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS96S0100100_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECCustomizedElementView extends LinearLayout {
    public static final /* synthetic */ int k = 0;
    public List<ECCustomizedElement> a;
    public C1046803wN b;
    public LoopTextView c;
    public ECUICountDown d;
    public Function0<Unit> e;
    public Animator f;
    public Animator g;
    public final Lazy h;
    public C0OKQ i;
    public final ECCustomizedElementView$countDownTickListener$1 j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECCustomizedElementView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final C0OKQ getAnimatorState() {
        return this.i;
    }

    public final List<ECCustomizedElement> getCurrentData() {
        return this.a;
    }

    public final InterfaceC623690ORo getDisposableContext() {
        return (InterfaceC623690ORo) this.h.getValue();
    }

    public final void LIZLLL() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.a = null;
        this.d = null;
        this.b = null;
        C0OR7.LIZ.LIZJ(this.j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Disposable disposable;
        getDisposableContext().clearDisposable();
        LoopTextView loopTextView = this.c;
        if (loopTextView != null && (disposable = loopTextView.b) != null) {
            disposable.dispose();
        }
        super.onDetachedFromWindow();
    }

    public final class LoopTextView extends TextView {
        public final C0ADD a;
        public Disposable b;
        public final /* synthetic */ ECCustomizedElementView c;

        public final float getLoopEndingTextWidth() {
            List<String> listLIZJ;
            String str;
            C0ADD c0add = this.a;
            if (c0add != null && (listLIZJ = c0add.LIZJ()) != null && (str = (String) CollectionsKt___CollectionsKt.lastOrNull((List) listLIZJ)) != null && str.length() != 0) {
                return getPaint().measureText(str);
            }
            return 0.0f;
        }

        public final void LIZ() {
            long jLIZ;
            C0ADD c0add = this.a;
            if (c0add != null) {
                jLIZ = c0add.LIZ();
            } else {
                jLIZ = 200;
            }
            Disposable disposableSubscribe = C1630880sQt.LIZ(200L, jLIZ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(this, this.c, 13), 19));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.b = C623660ORl.LIZ(disposableSubscribe, this.c.getDisposableContext());
        }

        @Override // android.widget.TextView, android.view.View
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
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.ECCustomizedElementView$LoopTextView", "com_bytedance_android_livesdk_livecommerce_iron_ui_ECCustomizedElementView$LoopTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public LoopTextView(com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView r5, X.C0ADD r6, android.content.Context r7) {
            /*
                r4 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                r4.c = r5
                r3 = 0
                r0 = 0
                r4.<init>(r7, r3, r0)
                r4.a = r6
                r2 = 1
                r4.setMaxLines(r2)
                if (r6 == 0) goto L61
                int r0 = r6.LJ()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                int r0 = r1.intValue()
                if (r0 <= 0) goto L61
                int r0 = r1.intValue()
                float r0 = (float) r0
            L27:
                r4.setTextSize(r2, r0)
                android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
                r0 = -2
                r1.<init>(r0, r0)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r1)
                if (r6 == 0) goto L40
                boolean r0 = r6.LIZIZ()
                if (r0 != r2) goto L40
                android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT_BOLD
                r4.setTypeface(r0)
            L40:
                android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.END
                r4.setEllipsize(r0)
                com.bytedance.android.ec.core.utils.ECColorUtils r0 = com.bytedance.android.ec.core.utils.ECColorUtils.INSTANCE
                if (r6 == 0) goto L4d
                java.lang.String r3 = r6.LIZLLL()
            L4d:
                r0.getClass()
                java.lang.Integer r0 = com.bytedance.android.ec.core.utils.ECColorUtils.LIZIZ(r3)
                if (r0 == 0) goto L5e
                int r0 = r0.intValue()
            L5a:
                r4.setTextColor(r0)
                return
            L5e:
                r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                goto L5a
            L61:
                r0 = 1094713344(0x41400000, float:12.0)
                goto L27
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView.LoopTextView.<init>(com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView, X.0ADD, android.content.Context):void");
        }
    }

    public final String getShowContent() {
        String text;
        List<ECCustomizedElement> list = this.a;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ECCustomizedElement) obj).getElementType() == 20) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ECElementText elementTextV2 = ((ECCustomizedElement) it.next()).getElementTextV2();
            if (elementTextV2 != null) {
                text = elementTextV2.getText();
            } else {
                text = null;
            }
            arrayList2.add(text);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null);
    }

    public final void setCountDownEndCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.e = callback;
    }

    public static float LJIIIZ(TextView textView) {
        String string;
        TextPaint paint = textView.getPaint();
        CharSequence text = textView.getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        return paint.measureText(string);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.ecc8", "com_bytedance_android_livesdk_livecommerce_iron_ui_ECCustomizedElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final View LJ(ECUrlModel eCUrlModel) {
        float fFloatValue;
        boolean z;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        float fFloatValue2 = 22.0f;
        if (eCUrlModel != null) {
            Float fValueOf = Float.valueOf(eCUrlModel.getWidth());
            if (fValueOf.floatValue() > 0.0f) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = 22.0f;
                if (eCUrlModel != null) {
                }
            }
            Float fValueOf2 = Float.valueOf(eCUrlModel.getHeight());
            if (fValueOf2.floatValue() > 0.0f) {
                fFloatValue2 = fValueOf2.floatValue();
            }
            List<String> urlList = eCUrlModel.getUrlList();
            if (urlList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : urlList) {
                    if (StringUtilsKt.isNonNullOrEmpty((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) next;
                    C04ER c04er = new C04ER(getContext());
                    c04er.getHierarchy().setRoundingParams(RoundingParams.asCircle());
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c04er.setClip(z);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(fFloatValue)), UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(fFloatValue2)));
                    if (i != 0) {
                        int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(-2.5f));
                        layoutParams.setMarginStart(iLIZJ);
                        layoutParams.leftMargin = iLIZJ;
                    }
                    ECFrescoHelper.bindImage(c04er, str);
                    linearLayout.addView(c04er, layoutParams);
                    i = i2;
                }
            }
        }
        return linearLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJIIIIZZ(com.bytedance.android.ec.model.live.ECCustomizedElement r19) {
        /*
            Method dump skipped, instructions count: 1160
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView.LJIIIIZZ(com.bytedance.android.ec.model.live.ECCustomizedElement):android.view.View");
    }

    public final void LIZ(List<ECCustomizedElement> data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!Intrinsics.areEqual(this.a, data) || z) {
            Animator animator = this.f;
            if (animator != null) {
                animator.cancel();
            }
            this.f = null;
            Animator animator2 = this.g;
            if (animator2 != null) {
                animator2.cancel();
            }
            this.g = null;
            LIZLLL();
            this.i = C0OKR.LIZ;
            this.a = data;
            Iterator<T> it = data.iterator();
            while (it.hasNext()) {
                View viewLJIIIIZZ = LJIIIIZZ((ECCustomizedElement) it.next());
                if (viewLJIIIIZZ != null) {
                    addView(viewLJIIIIZZ);
                }
            }
        }
        LoopTextView loopTextView = this.c;
        if (loopTextView != null) {
            loopTextView.LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r14, java.util.List r15) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView.LIZIZ(int, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00db A[PHI: r5
      0x00db: PHI (r5v1 android.view.View) = (r5v0 android.view.View), (r5v0 android.view.View), (r5v3 android.view.View), (r5v3 android.view.View) binds: [B:11:0x0038, B:13:0x003e, B:15:0x0048, B:17:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0117 A[EDGE_INSN: B:76:0x0117->B:69:0x0117 BREAK  A[LOOP:0: B:20:0x0061->B:38:0x0098], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r13, java.util.List r14) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView.LIZJ(int, java.util.List):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView$countDownTickListener$1] */
    public ECCustomizedElementView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(149));
        this.i = C0OKR.LIZ;
        this.j = new TickListener() { // from class: com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView$countDownTickListener$1
            @Override // com.bytedance.android.shopping.api.common.TickListener
            public final boolean onTick(long j) {
                ECCustomizedElementView eCCustomizedElementView = this.a;
                Boolean bool = (Boolean) UtilityKotlinExtentionsKt.LIZLLL(eCCustomizedElementView.d, eCCustomizedElementView.b, new ALambdaS96S0100100_14(j, eCCustomizedElementView, 0));
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            }
        };
        setOrientation(0);
        setGravity(16);
        setBaselineAligned(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1046803wN LJFF(com.bytedance.android.ec.model.live.ECUICountDown r10, java.lang.String r11, java.lang.Float r12) {
        /*
            r9 = this;
            long r7 = android.os.SystemClock.elapsedRealtime()
            r2 = 0
            if (r10 == 0) goto L6c
            long r5 = r10.getStartTime()
            long r3 = r10.getEndTime()
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            r3 = 1
            if (r0 >= 0) goto L6c
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 > 0) goto L6c
            r9.d = r10
            X.03wN r2 = new X.03wN
            android.content.Context r1 = r9.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.<init>(r1)
            r2.setMaxLines(r3)
            com.bytedance.android.ec.core.utils.ECColorUtils r0 = com.bytedance.android.ec.core.utils.ECColorUtils.INSTANCE
            r0.getClass()
            java.lang.Integer r0 = com.bytedance.android.ec.core.utils.ECColorUtils.LIZIZ(r11)
            if (r0 == 0) goto L69
            int r0 = r0.intValue()
        L3a:
            r2.setTextColor(r0)
            if (r12 == 0) goto L66
            float r0 = r12.floatValue()
        L43:
            r2.setTextSize(r3, r0)
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            r0 = -2
            r1.<init>(r0, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.END
            r2.setEllipsize(r0)
            long r0 = r10.getEndTime()
            long r0 = r0 - r7
            r2.LJIJJ(r0)
            X.0OWD r1 = X.C0OR7.LIZ
            com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView$countDownTickListener$1 r0 = r9.j
            r1.LIZIZ(r0)
            r9.b = r2
        L65:
            return r2
        L66:
            r0 = 1094713344(0x41400000, float:12.0)
            goto L43
        L69:
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            goto L3a
        L6c:
            r9.d = r2
            r9.b = r2
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r9.e
            if (r0 == 0) goto L65
            r0.invoke()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView.LJFF(com.bytedance.android.ec.model.live.ECUICountDown, java.lang.String, java.lang.Float):X.03wN");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJI(com.bytedance.android.ec.model.ECUrlModel r17, java.lang.Integer r18, com.bytedance.android.ec.model.live.ECElementBubble r19) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView.LJI(com.bytedance.android.ec.model.ECUrlModel, java.lang.Integer, com.bytedance.android.ec.model.live.ECElementBubble):android.view.View");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0127 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJII(java.lang.String r11, java.lang.Integer r12, java.lang.String r13, boolean r14, com.bytedance.android.ec.model.ECUrlModel r15, java.lang.Long r16, java.lang.Integer r17, java.lang.Integer r18) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView.LJII(java.lang.String, java.lang.Integer, java.lang.String, boolean, com.bytedance.android.ec.model.ECUrlModel, java.lang.Long, java.lang.Integer, java.lang.Integer):android.view.View");
    }
}
