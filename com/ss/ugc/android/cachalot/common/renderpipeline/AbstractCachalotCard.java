package com.ss.ugc.android.cachalot.common.renderpipeline;

import X.AbstractC893690Yuy;
import X.C0Z1L;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class AbstractCachalotCard<Data> extends AbstractC893690Yuy<Data> {
    public final Lazy b;
    public final Lazy c;
    public Type d;

    @Override // X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        LJJLIIIJJI();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0Z1L c0z1l = (C0Z1L) this.c.getValue();
        if (c0z1l != null) {
            c0z1l.LIZIZ(new ALambdaS905S0100000_21((AbstractCachalotCard) this, 270));
        }
    }

    private final void LJJLIIIJJI() {
        C0Z1L c0z1l = (C0Z1L) this.c.getValue();
        if (c0z1l != null) {
            c0z1l.LIZIZ(new ALambdaS905S0100000_21((AbstractCachalotCard) this, 267));
        }
        if (getHasError()) {
            C0Z1L c0z1l2 = (C0Z1L) this.c.getValue();
            if (c0z1l2 != null) {
                c0z1l2.LIZIZ(new ALambdaS905S0100000_21((AbstractCachalotCard) this, 268));
                return;
            }
            return;
        }
        C0Z1L c0z1l3 = (C0Z1L) this.c.getValue();
        if (c0z1l3 != null) {
            c0z1l3.LIZIZ(new ALambdaS905S0100000_21((AbstractCachalotCard) this, 269));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractCachalotCard(CachalotContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1131));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(context, 1132));
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public Data onParseData(FeedStructModel model) {
        Data data;
        Type rawType;
        ParameterizedType parameterizedType;
        Type type;
        Type rawType2;
        int iHashCode;
        ParameterizedType parameterizedType2;
        Intrinsics.checkNotNullParameter(model, "model");
        BusinessDataItem businessDataItem = model.getBusinessDataItem();
        if (businessDataItem != null && (data = (Data) businessDataItem.getData()) != null) {
            Type typeLJJLIIIJILLIZJL = this.d;
            if (typeLJJLIIIJILLIZJL == null) {
                typeLJJLIIIJILLIZJL = LJJLIIIJILLIZJL(getClass(), CachalotCard.class);
                if (typeLJJLIIIJILLIZJL != null) {
                    this.d = typeLJJLIIIJILLIZJL;
                } else {
                    String str = (String) this.b.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onParseData] typeNull! feedStructModel: ");
                    sb.append(System.identityHashCode(model));
                    CachalotALog.LJII(str, StringBuilderCache.release(sb), null);
                    return null;
                }
            }
            if (data instanceof LinkedTreeMap) {
                Gson gson = RenderPipelineManager.INSTANCE.getGson();
                return (Data) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJsonTree(gson, data), typeLJJLIIIJILLIZJL);
            }
            Class<?> cls = data.getClass();
            boolean z = typeLJJLIIIJILLIZJL instanceof Class;
            if (z) {
                rawType = typeLJJLIIIJILLIZJL;
            } else if ((typeLJJLIIIJILLIZJL instanceof ParameterizedType) && (parameterizedType = (ParameterizedType) typeLJJLIIIJILLIZJL) != null) {
                rawType = parameterizedType.getRawType();
            } else {
                rawType = null;
            }
            if (Intrinsics.areEqual(cls, rawType)) {
                return data;
            }
            if (z) {
                type = typeLJJLIIIJILLIZJL;
            } else {
                type = null;
            }
            if ((typeLJJLIIIJILLIZJL instanceof ParameterizedType) && (parameterizedType2 = (ParameterizedType) typeLJJLIIIJILLIZJL) != null) {
                rawType2 = parameterizedType2.getRawType();
            } else {
                rawType2 = null;
            }
            String str2 = (String) this.b.getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onParseData] elseNull! type:");
            sb2.append(typeLJJLIIIJILLIZJL);
            sb2.append(", javaClass:");
            sb2.append(data.getClass());
            sb2.append(", asClz:");
            sb2.append(type);
            sb2.append(", raw:");
            sb2.append(rawType2);
            sb2.append(", model: ");
            sb2.append(System.identityHashCode(model));
            sb2.append(", businessData:");
            BusinessDataItem businessDataItem2 = model.getBusinessDataItem();
            if (businessDataItem2 != null) {
                iHashCode = businessDataItem2.hashCode();
            } else {
                iHashCode = 0;
            }
            sb2.append(iHashCode);
            CachalotALog.LJII(str2, StringBuilderCache.release(sb2), null);
            return null;
        }
        String str3 = (String) this.b.getValue();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[onParseData] dataNull! feedStructModel: ");
        sb3.append(System.identityHashCode(model));
        CachalotALog.LJII(str3, StringBuilderCache.release(sb3), null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f A[PHI: r1
      0x003f: PHI (r1v4 java.lang.Class) = (r1v2 java.lang.Class), (r1v9 java.lang.Class) binds: [B:19:0x003d, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Type LJJLIIIJILLIZJL(java.lang.reflect.Type r8, java.lang.Class r9) {
        /*
            boolean r7 = r8 instanceof java.lang.reflect.ParameterizedType
            r4 = 0
            java.lang.String r3 = "getActualTypeArguments(...)"
            if (r7 == 0) goto L22
            r1 = r8
            java.lang.reflect.ParameterizedType r1 = (java.lang.reflect.ParameterizedType) r1
            java.lang.reflect.Type r0 = r1.getRawType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 == 0) goto L22
            java.lang.reflect.Type[] r0 = r1.getActualTypeArguments()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.lang.Object r0 = kotlin.collections.ArraysKt.getOrNull(r0, r4)
            java.lang.reflect.Type r0 = (java.lang.reflect.Type) r0
            return r0
        L22:
            boolean r0 = r8 instanceof java.lang.Class
            r2 = 0
            if (r0 == 0) goto L2c
            r1 = r8
            java.lang.Class r1 = (java.lang.Class) r1
            if (r1 != 0) goto L3f
        L2c:
            if (r7 == 0) goto L93
            r0 = r8
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            if (r0 == 0) goto L93
            java.lang.reflect.Type r1 = r0.getRawType()
        L37:
            boolean r0 = r1 instanceof java.lang.Class
            if (r0 == 0) goto L96
            java.lang.Class r1 = (java.lang.Class) r1
            if (r1 == 0) goto L96
        L3f:
            java.lang.reflect.Type r5 = r1.getGenericSuperclass()
            if (r5 == 0) goto L96
            java.lang.reflect.Type r6 = LJJLIIIJILLIZJL(r5, r9)
            if (r7 == 0) goto L95
            boolean r0 = r5 instanceof java.lang.reflect.ParameterizedType
            if (r0 == 0) goto L95
            boolean r0 = r6 instanceof java.lang.reflect.TypeVariable
            if (r0 == 0) goto L95
            java.lang.reflect.ParameterizedType r5 = (java.lang.reflect.ParameterizedType) r5
            java.lang.reflect.Type[] r0 = r5.getActualTypeArguments()
            int r2 = r0.length
        L5a:
            if (r4 >= r2) goto L95
            java.lang.reflect.Type[] r0 = r5.getActualTypeArguments()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.lang.Object r1 = kotlin.collections.ArraysKt.getOrNull(r0, r4)
            boolean r0 = r1 instanceof java.lang.reflect.TypeVariable
            if (r0 == 0) goto L90
            java.lang.reflect.TypeVariable r1 = (java.lang.reflect.TypeVariable) r1
            if (r1 == 0) goto L90
            java.lang.String r1 = r1.getName()
            r0 = r6
            java.lang.reflect.TypeVariable r0 = (java.lang.reflect.TypeVariable) r0
            java.lang.String r0 = r0.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L90
            java.lang.reflect.ParameterizedType r8 = (java.lang.reflect.ParameterizedType) r8
            java.lang.reflect.Type[] r0 = r8.getActualTypeArguments()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.lang.Object r0 = kotlin.collections.ArraysKt.getOrNull(r0, r4)
            java.lang.reflect.Type r0 = (java.lang.reflect.Type) r0
            return r0
        L90:
            int r4 = r4 + 1
            goto L5a
        L93:
            r1 = r2
            goto L37
        L95:
            return r6
        L96:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard.LJJLIIIJILLIZJL(java.lang.reflect.Type, java.lang.Class):java.lang.reflect.Type");
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onBindFinish(CachalotEvent cachalotEvent, FeedStructModel model, Data data) {
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        Intrinsics.checkNotNullParameter(model, "model");
        super.onBindFinish(cachalotEvent, model, data);
        if (getView().isAttachedToWindow()) {
            LJJLIIIJJI();
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onBindStart(CachalotEvent cachalotEvent, FeedStructModel model, Data data) {
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        Intrinsics.checkNotNullParameter(model, "model");
        super.onBindStart(cachalotEvent, model, data);
        C0Z1L c0z1l = (C0Z1L) this.c.getValue();
        if (c0z1l != null) {
            c0z1l.LIZIZ(new ALambdaS494S0200000_21(model, (FeedStructModel) this, 72));
        }
    }
}
