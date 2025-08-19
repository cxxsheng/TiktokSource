package com.bytedance.xelement.markdown;

import X.C1893380zGH;
import X.C1893600zGd;
import X.C2292791Ei2;
import X.C2292831Ei6;
import X.C2292891EiC;
import X.InterfaceC2293031EiQ;
import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.CustomMeasureFunc;
import com.lynx.tasm.behavior.shadow.MeasureContext;
import com.lynx.tasm.behavior.shadow.MeasureParam;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes46.dex */
public class MarkdownShadowNode extends ShadowNode implements CustomMeasureFunc, InterfaceC2293031EiQ {
    public static final float[] R = {0.0f, 0.0f};
    public int B;
    public boolean D;
    public boolean E;
    public final Looper F;
    public final TransmitHandler G;
    public float H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f8148J;
    public long K;
    public int L;
    public float[] M;
    public String a;
    public String b;
    public String c;
    public boolean e;
    public ReadableMap f;
    public C2292791Ei2 g;
    public MarkdownDocument h;
    public C1893600zGd i;
    public HashMap<String, C2292891EiC> j;
    public HashSet<String> k;

    /* renamed from: m, reason: collision with root package name */
    public int f8150m;
    public int n;
    public int o;
    public float q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f8151t;
    public MeasureParam v;
    public MeasureContext w;
    public float x;
    public float y;
    public float z;
    public boolean d = true;
    public float l = 1.0f;
    public float p = 15.0f;
    public int u = -1;
    public float A = Float.MAX_VALUE;
    public int C = UserPublishActiveness.INVALID_VALUE;
    public final C2292831Ei6 N = new C2292831Ei6();

    /* renamed from: O, reason: collision with root package name */
    public boolean f8149O = true;
    public boolean P = false;
    public final Map<String, C1893380zGH> Q = new HashMap();

    @Override // com.lynx.tasm.behavior.shadow.LayoutNode
    public final void onLayoutBefore() {
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public final Object getExtraBundle() {
        return this.g;
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode, com.lynx.tasm.behavior.shadow.LayoutNode
    public final void markDirty() {
        if (isDestroyed()) {
            return;
        }
        super.markDirty();
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public final void onDestroy() {
        super.onDestroy();
        this.a = "";
        this.f8149O = true;
        synchronized (this) {
            this.r = false;
            this.o = 0;
            this.I = false;
            this.f8148J = false;
        }
        this.K = 0L;
    }

    public MarkdownShadowNode() {
        setCustomMeasureFunc(this);
        Looper looperMyLooper = Looper.myLooper();
        this.F = looperMyLooper;
        if (looperMyLooper != null) {
            TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
            QmiHandler.setName2(transmitHandler, "MarkdownShadowNode_<init>_mLayoutHandler");
            this.G = transmitHandler;
        }
    }

    @LynxProp(name = "allow-break-around-punctuation")
    public void setAllowBreakAroundPunctuation(boolean z) {
        this.D = z;
    }

    @LynxProp(name = "animation-frame-rate")
    public void setAnimationFrameRate(float f) {
        this.p = f;
    }

    @LynxProp(name = "content-id")
    public void setContentID(String str) {
        this.b = str;
    }

    @LynxProp(name = "image-downsampling")
    public void setImageDownSampling(boolean z) {
        this.E = z;
    }

    @LynxProp(name = "typewriter-height-transition-duration")
    public void setTypewriterHeightTransitionDuration(float f) {
        this.q = f;
    }

    @LynxProp(name = "initial-animation-step")
    public void setInitialAnimationStep(int i) {
        this.f8150m = i;
        this.o = i;
        markDirty();
    }

    @LynxProp(name = "markdown-max-height")
    public void setMarkdownMaxHeight(float f) {
        this.A = f;
        markDirty();
    }

    @LynxProp(name = "typewriter-dynamic-height")
    public void setTypewriterAutoHeight(boolean z) {
        this.e = z;
        markDirty();
    }

    public final void LIZ(Runnable runnable) {
        if (this.F != null) {
            this.G.post(runnable);
        } else {
            UIThreadUtils.runOnUiThread(runnable);
        }
    }

    public final boolean isBindEvent(String str) {
        Map<String, EventsListener> map = this.mEvents;
        if (map != null && map.containsKey(str)) {
            return true;
        }
        return false;
    }

    @LynxProp(name = "animation-velocity")
    public void setAnimationVelocity(float f) {
        if (f < 0.0f) {
            f = 1.0f;
        }
        this.l = f;
        markDirty();
    }

    @LynxProp(name = MiPushMessage.KEY_CONTENT)
    public void setContent(String str) {
        this.a = str;
        this.P = true;
        this.f8149O = true;
        markDirty();
    }

    @LynxProp(name = "content-complete")
    public void setContentComplete(boolean z) {
        this.d = z;
        this.f8149O = true;
        markDirty();
    }

    @LynxProp(name = "markdown-style")
    public void setStyleSheet(ReadableMap readableMap) {
        this.f = readableMap;
        this.f8149O = true;
        markDirty();
    }

    @LynxProp(name = "text-maxline")
    public void setTextMaxLine(int i) {
        this.u = i;
        this.f8149O = true;
        markDirty();
    }

    @LynxProp(name = "animation-type")
    public void setAnimationType(String str) {
        if (str.equals("typewriter")) {
            this.n = 1;
        } else {
            this.n = 0;
        }
        markDirty();
    }

    @LynxProp(name = "exposure-tags")
    public void setExposureTags(ReadableArray readableArray) {
        this.k = new HashSet<>();
        for (int i = 0; i < readableArray.size(); i++) {
            this.k.add(readableArray.getString(i));
        }
    }

    @LynxProp(name = "content-range")
    public void setMarkdownContentRange(ReadableArray readableArray) {
        if (readableArray.size() > 0) {
            this.B = readableArray.getInt(0);
        }
        if (readableArray.size() > 1) {
            this.C = readableArray.getInt(1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    @Override // com.lynx.tasm.behavior.shadow.CustomMeasureFunc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void align(com.lynx.tasm.behavior.shadow.AlignParam r7, com.lynx.tasm.behavior.shadow.AlignContext r8) {
        /*
            r6 = this;
            r5 = 0
            r4 = 0
        L2:
            int r0 = r6.getChildCount()
            if (r4 >= r0) goto L51
            com.lynx.tasm.behavior.shadow.ShadowNode r3 = r6.getChildAt(r4)
            boolean r0 = r3 instanceof com.lynx.tasm.behavior.shadow.NativeLayoutNodeRef
            if (r0 == 0) goto L47
            com.lynx.tasm.behavior.shadow.NativeLayoutNodeRef r3 = (com.lynx.tasm.behavior.shadow.NativeLayoutNodeRef) r3
            java.lang.String r1 = r3.getIdSelector()
            if (r1 == 0) goto L32
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L32
            com.bytedance.xelement.markdown.MarkdownDocument r0 = r6.h
            if (r0 == 0) goto L32
            java.lang.String r0 = r6.c
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4a
            float[] r2 = r6.M
        L2c:
            if (r2 == 0) goto L32
            int r1 = r2.length
            r0 = 2
            if (r1 >= r0) goto L34
        L32:
            float[] r2 = com.bytedance.xelement.markdown.MarkdownShadowNode.R
        L34:
            com.lynx.tasm.behavior.shadow.AlignParam r1 = new com.lynx.tasm.behavior.shadow.AlignParam
            r1.<init>()
            r0 = r2[r5]
            r1.setLeftOffset(r0)
            r0 = 1
            r0 = r2[r0]
            r1.setTopOffset(r0)
            r3.alignNativeNode(r8, r1)
        L47:
            int r4 = r4 + 1
            goto L2
        L4a:
            com.bytedance.xelement.markdown.MarkdownDocument r0 = r6.h
            float[] r2 = r0.getInlineViewOrigin(r1)
            goto L2c
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.xelement.markdown.MarkdownShadowNode.align(com.lynx.tasm.behavior.shadow.AlignParam, com.lynx.tasm.behavior.shadow.AlignContext):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0308  */
    @Override // com.lynx.tasm.behavior.shadow.CustomMeasureFunc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.lynx.tasm.behavior.shadow.MeasureResult measure(com.lynx.tasm.behavior.shadow.MeasureParam r16, com.lynx.tasm.behavior.shadow.MeasureContext r17) {
        /*
            Method dump skipped, instructions count: 865
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.xelement.markdown.MarkdownShadowNode.measure(com.lynx.tasm.behavior.shadow.MeasureParam, com.lynx.tasm.behavior.shadow.MeasureContext):com.lynx.tasm.behavior.shadow.MeasureResult");
    }
}
