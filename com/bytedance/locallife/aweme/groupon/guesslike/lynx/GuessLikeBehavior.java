package com.bytedance.locallife.aweme.groupon.guesslike.lynx;

import X.C2288331Eaq;
import X.C2288341Ear;
import X.C991020bmr;
import X.C991160bn5;
import X.C998070byE;
import X.InterfaceC991370bnQ;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeBehavior;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxBaseContext;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class GuessLikeBehavior extends LynxUI<GuessLikeContainer> {
    public GuessLikeContainer a;
    public GuessLikeRecyclerView b;
    public C2288331Eaq c;
    public final C2288341Ear d;
    public boolean e;
    public boolean f;
    public final long g;

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        super.destroy();
        this.e = false;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes33.dex */
    public static final class FindMethod {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FindMethod[] $VALUES;
        public static final FindMethod ID;
        public static final FindMethod NAME;

        public static EnumEntries<FindMethod> getEntries() {
            return $ENTRIES;
        }

        public static FindMethod[] values() {
            return (FindMethod[]) $VALUES.clone();
        }

        static {
            FindMethod findMethod = new FindMethod("ID", 0);
            ID = findMethod;
            FindMethod findMethod2 = new FindMethod("NAME", 1);
            NAME = findMethod2;
            FindMethod[] findMethodArr = {findMethod, findMethod2};
            $VALUES = findMethodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(findMethodArr);
        }

        public static FindMethod valueOf(String str) {
            return (FindMethod) Enum.valueOf(FindMethod.class, str);
        }

        public FindMethod(String str, int i) {
        }
    }

    public GuessLikeBehavior(LynxContext lynxContext) {
        super(lynxContext);
        this.d = new C2288341Ear();
        this.g = System.currentTimeMillis();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void setEvents(Map<String, EventsListener> map) {
        boolean zContainsKey;
        super.setEvents(map);
        C2288331Eaq c2288331Eaq = this.c;
        if (c2288331Eaq != null) {
            if (map != null) {
                c2288331Eaq.a = map.containsKey("scroll");
                c2288331Eaq.b = map.containsKey("scrollstatechange");
                zContainsKey = map.containsKey("onDataChange");
            }
            zContainsKey = false;
        } else if (map != null) {
            zContainsKey = map.containsKey("onDataChange");
        } else {
            zContainsKey = false;
        }
        this.f = zContainsKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = true;
        Context context2 = ((LynxBaseContext) context).getContext();
        Intrinsics.checkNotNull(context2);
        Intrinsics.checkNotNullParameter(context2, "context");
        GuessLikeContainer guessLikeContainer = new GuessLikeContainer(context2, null);
        this.a = guessLikeContainer;
        if (context2 instanceof LifecycleOwner) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) context2;
            guessLikeContainer.LJJ(lifecycleOwner, lifecycleOwner, new C991020bmr(false, false, 255));
        }
        GuessLikeContainer guessLikeContainer2 = this.a;
        if (guessLikeContainer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guessLikeContainer");
            guessLikeContainer2 = null;
        }
        GuessLikeRecyclerView recyclerView = guessLikeContainer2.getRecyclerView();
        if (recyclerView != null) {
            this.b = recyclerView;
            EventEmitter eventEmitter = getLynxContext().getEventEmitter();
            Intrinsics.checkNotNullExpressionValue(eventEmitter, "getEventEmitter(...)");
            this.c = new C2288331Eaq(eventEmitter, recyclerView, this);
        }
        GuessLikeContainer guessLikeContainer3 = this.a;
        if (guessLikeContainer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guessLikeContainer");
            guessLikeContainer3 = null;
        }
        InterfaceC991370bnQ interfaceC991370bnQ = new InterfaceC991370bnQ() { // from class: X.0zVK
            @Override // X.InterfaceC991370bnQ
            public final void LIZ(C1009820cHB struct) {
                LynxContext lynxContext;
                EventEmitter eventEmitter2;
                Intrinsics.checkNotNullParameter(struct, "struct");
                if (!struct.LIZ) {
                    GuessLikeBehavior guessLikeBehavior = this.LIZ;
                    if (guessLikeBehavior.f) {
                        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("dataSize", Integer.valueOf(struct.LIZIZ)), TuplesKt.to("bizData", struct.LIZJ));
                        if (guessLikeBehavior.e && (lynxContext = guessLikeBehavior.getLynxContext()) != null && (eventEmitter2 = lynxContext.getEventEmitter()) != null) {
                            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(guessLikeBehavior.getSign(), "onDataChange");
                            if (mapMapOf != null) {
                                for (Map.Entry entry : mapMapOf.entrySet()) {
                                    lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
                                }
                            }
                            eventEmitter2.sendCustomEvent(lynxDetailEvent);
                        }
                    }
                }
            }
        };
        guessLikeContainer3.getClass();
        if (!((ArrayList) guessLikeContainer3.x).contains(interfaceC991370bnQ)) {
            ((ArrayList) guessLikeContainer3.x).add(interfaceC991370bnQ);
        }
        GuessLikeContainer guessLikeContainer4 = this.a;
        if (guessLikeContainer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guessLikeContainer");
            return null;
        }
        return guessLikeContainer4;
    }

    @LynxProp(name = "perf-data")
    public final void setPerfData(ReadableMap readableMap) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        long jCurrentTimeMillis3;
        Map mapEmptyMap;
        ReadableMap map;
        try {
            if (readableMap == null) {
                jCurrentTimeMillis = System.currentTimeMillis();
                jCurrentTimeMillis2 = System.currentTimeMillis();
                jCurrentTimeMillis3 = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = readableMap.getLong("container_init_start");
                jCurrentTimeMillis2 = readableMap.getLong("open_time");
                jCurrentTimeMillis3 = readableMap.getLong("container_init_end");
            }
            if (readableMap == null || (map = readableMap.getMap("biz_custom_params")) == null || (mapEmptyMap = map.asHashMap()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            JSONObject jSONObject = new JSONObject(mapEmptyMap);
            GuessLikeContainer guessLikeContainer = this.a;
            if (guessLikeContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guessLikeContainer");
                guessLikeContainer = null;
            }
            guessLikeContainer.LJJIFFI(new C998070byE(jCurrentTimeMillis2, Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis3)), new C991160bn5(this.g), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.ly.gue12", "seper2d", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017 A[Catch: all -> 0x009d, PHI: r6
      0x0017: PHI (r6v1 java.lang.String) = (r6v3 java.lang.String), (r6v4 java.lang.String) binds: [B:9:0x0015, B:7:0x000d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x009d, blocks: (B:4:0x0004, B:8:0x000f, B:10:0x0017, B:13:0x0037, B:25:0x0064, B:27:0x0068, B:29:0x006e, B:32:0x0076, B:37:0x0081, B:38:0x0085, B:40:0x008c, B:41:0x0091, B:24:0x005e, B:19:0x0051), top: B:47:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[PHI: r3 r4 r7
      0x0059: PHI (r3v5 com.lynx.react.bridge.ReadableMap) = (r3v2 com.lynx.react.bridge.ReadableMap), (r3v6 com.lynx.react.bridge.ReadableMap) binds: [B:20:0x0057, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r4v5 com.lynx.react.bridge.ReadableMap) = (r4v2 com.lynx.react.bridge.ReadableMap), (r4v6 com.lynx.react.bridge.ReadableMap) binds: [B:20:0x0057, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:20:0x0057, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[Catch: all -> 0x009d, PHI: r3 r4 r7 r11
      0x005e: PHI (r3v3 com.lynx.react.bridge.ReadableMap) = (r3v2 com.lynx.react.bridge.ReadableMap), (r3v5 com.lynx.react.bridge.ReadableMap) binds: [B:20:0x0057, B:22:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r4v3 com.lynx.react.bridge.ReadableMap) = (r4v2 com.lynx.react.bridge.ReadableMap), (r4v5 com.lynx.react.bridge.ReadableMap) binds: [B:20:0x0057, B:22:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:20:0x0057, B:22:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String) binds: [B:20:0x0057, B:22:0x005a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x009d, blocks: (B:4:0x0004, B:8:0x000f, B:10:0x0017, B:13:0x0037, B:25:0x0064, B:27:0x0068, B:29:0x006e, B:32:0x0076, B:37:0x0081, B:38:0x0085, B:40:0x008c, B:41:0x0091, B:24:0x005e, B:19:0x0051), top: B:47:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076 A[Catch: all -> 0x009d, TryCatch #0 {all -> 0x009d, blocks: (B:4:0x0004, B:8:0x000f, B:10:0x0017, B:13:0x0037, B:25:0x0064, B:27:0x0068, B:29:0x006e, B:32:0x0076, B:37:0x0081, B:38:0x0085, B:40:0x008c, B:41:0x0091, B:24:0x005e, B:19:0x0051), top: B:47:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008c A[Catch: all -> 0x009d, TryCatch #0 {all -> 0x009d, blocks: (B:4:0x0004, B:8:0x000f, B:10:0x0017, B:13:0x0037, B:25:0x0064, B:27:0x0068, B:29:0x006e, B:32:0x0076, B:37:0x0081, B:38:0x0085, B:40:0x008c, B:41:0x0091, B:24:0x005e, B:19:0x0051), top: B:47:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000f A[Catch: all -> 0x009d, PHI: r6
      0x000f: PHI (r6v3 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:5:0x000a, B:7:0x000d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x009d, blocks: (B:4:0x0004, B:8:0x000f, B:10:0x0017, B:13:0x0037, B:25:0x0064, B:27:0x0068, B:29:0x006e, B:32:0x0076, B:37:0x0081, B:38:0x0085, B:40:0x008c, B:41:0x0091, B:24:0x005e, B:19:0x0051), top: B:47:0x0004 }] */
    @com.lynx.tasm.behavior.LynxProp(name = "data")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setData(com.lynx.react.bridge.ReadableMap r14) {
        /*
            r13 = this;
            java.lang.String r5 = ""
            if (r14 == 0) goto Lc
            java.lang.String r0 = "scene"
            java.lang.String r6 = r14.getString(r0)     // Catch: java.lang.Throwable -> L9d
            if (r6 != 0) goto Lf
        Lc:
            r6 = r5
            if (r14 == 0) goto L17
        Lf:
            java.lang.String r0 = "sessionId"
            java.lang.String r8 = r14.getString(r0)     // Catch: java.lang.Throwable -> L9d
            if (r8 != 0) goto L34
        L17:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L9d
            java.util.UUID r0 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L9d
            r2.append(r0)     // Catch: java.lang.Throwable -> L9d
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L9d
            r2.append(r0)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r8 = com.ss.android.ugc.aweme.utils.Md5Utils.hexDigest(r0)     // Catch: java.lang.Throwable -> L9d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.lang.Throwable -> L9d
        L34:
            r2 = 0
            if (r14 == 0) goto L4c
            java.lang.String r0 = "extraRequestParams"
            com.lynx.react.bridge.ReadableMap r4 = r14.getMap(r0)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r0 = "trackParams"
            com.lynx.react.bridge.ReadableMap r3 = r14.getMap(r0)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r0 = "enterFrom"
            java.lang.String r7 = r14.getString(r0)     // Catch: java.lang.Throwable -> L9d
            if (r7 != 0) goto L51
            goto L4e
        L4c:
            r4 = r2
            r3 = r2
        L4e:
            r7 = r5
            if (r14 == 0) goto L59
        L51:
            java.lang.String r0 = "containerSessionId"
            java.lang.String r11 = r14.getString(r0)     // Catch: java.lang.Throwable -> L9d
            if (r11 != 0) goto L5e
        L59:
            r11 = r5
            if (r14 != 0) goto L5e
            r1 = r2
            goto L64
        L5e:
            java.lang.String r0 = "containerBizDataParams"
            com.lynx.react.bridge.ReadableMap r1 = r14.getMap(r0)     // Catch: java.lang.Throwable -> L9d
        L64:
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikePageInitData r5 = new com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikePageInitData     // Catch: java.lang.Throwable -> L9d
            if (r4 == 0) goto L73
            java.util.HashMap r0 = r4.asHashMap()     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L73
            java.util.Map r9 = kotlin.collections.MapsKt.toMutableMap(r0)     // Catch: java.lang.Throwable -> L9d
            goto L74
        L73:
            r9 = r2
        L74:
            if (r3 == 0) goto L7b
            java.util.HashMap r10 = r3.asHashMap()     // Catch: java.lang.Throwable -> L9d
            goto L7c
        L7b:
            r10 = r2
        L7c:
            if (r1 == 0) goto L7f
            goto L81
        L7f:
            r12 = r2
            goto L85
        L81:
            java.util.HashMap r12 = r1.asHashMap()     // Catch: java.lang.Throwable -> L9d
        L85:
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L9d
            com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer r0 = r13.a     // Catch: java.lang.Throwable -> L9d
            if (r0 != 0) goto L9a
            java.lang.String r0 = "guessLikeContainer"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)     // Catch: java.lang.Throwable -> L9d
        L91:
            r2.setInitData(r5)     // Catch: java.lang.Throwable -> L9d
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9d
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L9d
            goto L9c
        L9a:
            r2 = r0
            goto L91
        L9c:
            return
        L9d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.aw.groupon.gue.ly.gue12"
            java.lang.String r0 = "sed"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeBehavior.setData(com.lynx.react.bridge.ReadableMap):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0014 A[PHI: r5
      0x0014: PHI (r5v4 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String) binds: [B:10:0x0012, B:8:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001c A[PHI: r5
      0x001c: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:10:0x0012, B:12:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x001f A[PHI: r4 r5
      0x001f: PHI (r4v0 java.lang.String) = (r4v5 java.lang.String), (r4v6 java.lang.String) binds: [B:14:0x001d, B:12:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x001f: PHI (r5v1 java.lang.String) = (r5v3 java.lang.String), (r5v4 java.lang.String) binds: [B:14:0x001d, B:12:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0107  */
    @com.lynx.tasm.behavior.LynxProp(name = "container-strategy")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setContainerStrategy(com.lynx.react.bridge.ReadableMap r9) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeBehavior.setContainerStrategy(com.lynx.react.bridge.ReadableMap):void");
    }

    @LynxUIMethod
    public final void nestedScrollToTop(ReadableMap readableMap, final Callback callback) {
        if (callback == null) {
            return;
        }
        if (readableMap != null && readableMap.hasKey("offset")) {
            final int iDipToPx = (int) PixelUtils.dipToPx(readableMap.getDouble("offset", 0.0d));
            final int i = readableMap.getInt("duration", LivePhotoEditExperiments.DEFAULT);
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.0cCc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    final int iRoundToInt;
                    boolean zLIZJ;
                    int i2;
                    InterfaceC991760bo3 interfaceC991760bo3;
                    GuessLikeContainer guessLikeContainer = this.a.a;
                    RefreshState state = null;
                    if (guessLikeContainer == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("guessLikeContainer");
                        guessLikeContainer = null;
                    }
                    int i3 = iDipToPx;
                    int i4 = i;
                    SmartRefreshLayout smartRefreshLayout = guessLikeContainer.h;
                    if (smartRefreshLayout != null) {
                        state = smartRefreshLayout.getState();
                    }
                    if (state == RefreshState.Loading) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (guessLikeContainer.u.getHeight() != 0) {
                        iRoundToInt = guessLikeContainer.u.getHeight();
                    } else {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 70, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    final GuessLikeRecyclerView recyclerView = guessLikeContainer.getRecyclerView();
                    if (recyclerView != null && (interfaceC991760bo3 = recyclerView.d) != null) {
                        zLIZJ = interfaceC991760bo3.LIZJ(i3, i4);
                        if (zLIZJ && z) {
                            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0cCd
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    recyclerView.smoothScrollBy(0, -iRoundToInt);
                                }
                            }, i4 + 300 + 16);
                        }
                    } else {
                        zLIZJ = false;
                    }
                    JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                    Callback callback2 = callback;
                    Object[] objArr = new Object[2];
                    if (zLIZJ) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    objArr[0] = Integer.valueOf(i2);
                    objArr[1] = javaOnlyMap;
                    callback2.invoke(objArr);
                }
            });
            return;
        }
        callback.invoke(4, "Invoke scrollBy failed due to index param is null");
    }

    @LynxUIMethod
    public final void scrollTo(ReadableMap readableMap, final Callback callback) {
        if (callback == null) {
            return;
        }
        if (readableMap != null && readableMap.hasKey("offset")) {
            final int iDipToPx = (int) PixelUtils.dipToPx(readableMap.getDouble("offset", 0.0d));
            final boolean z = readableMap.getBoolean("smooth", true);
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.0cCe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GuessLikeContainer guessLikeContainer = null;
                    if (z) {
                        GuessLikeContainer guessLikeContainer2 = this.a;
                        if (guessLikeContainer2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("guessLikeContainer");
                        } else {
                            guessLikeContainer = guessLikeContainer2;
                        }
                        GuessLikeRecyclerView recyclerView = guessLikeContainer.getRecyclerView();
                        if (recyclerView != null) {
                            recyclerView.smoothScrollBy(0, iDipToPx);
                        }
                    } else {
                        GuessLikeContainer guessLikeContainer3 = this.a;
                        if (guessLikeContainer3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("guessLikeContainer");
                        } else {
                            guessLikeContainer = guessLikeContainer3;
                        }
                        GuessLikeRecyclerView recyclerView2 = guessLikeContainer.getRecyclerView();
                        if (recyclerView2 != null) {
                            recyclerView2.scrollBy(0, iDipToPx);
                        }
                    }
                    callback.invoke(0, new JavaOnlyMap());
                }
            });
            return;
        }
        callback.invoke(4, "Invoke scrollBy failed due to index param is null");
    }
}
