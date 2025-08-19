package com.bytedance.ies.ugc.aweme.cube;

import X.C0XNL;
import X.C1914990zp8;
import X.C1918060zu5;
import X.C1GFB;
import Y.AComparatorS816S0100000_37;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.CubeContainerView;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.ies.ugc.aweme.cube.model.CubeEvent;
import com.bytedance.ies.ugc.aweme.cube.model.CubeSchemaData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS450S0000000_37;
import kotlin.jvm.internal.ALambdaS114S0400000_37;
import kotlin.jvm.internal.ALambdaS33S2000000_37;
import kotlin.jvm.internal.ALambdaS3S0020000_50;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class CubeContainerView extends FrameLayout {
    public CubeConfig a;
    public CubeInternalSchemaModel b;
    public long c;
    public volatile IPoiLynxKitDelegate d;
    public Function0<Unit> e;
    public final List<ICubeListener> f;
    public final Set<CubeEvent> g;
    public final Map<String, Object> h;
    public final C1914990zp8 i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CubeContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final CubeConfig getCubeConfig() {
        return this.a;
    }

    public final IPoiLynxKitDelegate getCubeInst() {
        return this.d;
    }

    public final long getOpenTime() {
        return this.c;
    }

    public final void LIZIZ() {
        if (this.d == null) {
            ALog.e("Cube", "cube instance is not initialized, you should call init function first!");
        }
    }

    public final String getContainerID() {
        LIZIZ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.d;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.getContainerID();
        }
        return null;
    }

    public final boolean LJ() {
        CubeContext cubeContext;
        LIZIZ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.d;
        if (iPoiLynxKitDelegate == null || (cubeContext = iPoiLynxKitDelegate.getCubeContext()) == null || !cubeContext.LJIIIZ) {
            return false;
        }
        return true;
    }

    public final void LJIIJ() {
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        Cube.LJIIL(this.d);
        ((ArrayList) this.f).clear();
        this.g.clear();
        ((LinkedHashMap) this.h).clear();
        this.e = null;
    }

    public final DelegateStatus getLoadState() {
        CubeContext cubeContext;
        DelegateStatus delegateStatusLIZ;
        LIZIZ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.d;
        if (iPoiLynxKitDelegate == null || (cubeContext = iPoiLynxKitDelegate.getCubeContext()) == null || (delegateStatusLIZ = cubeContext.LIZ()) == null) {
            return DelegateStatus.INIT;
        }
        return delegateStatusLIZ;
    }

    public final ResourceInfo getResourceInfo() {
        CubeContext cubeContext;
        LIZIZ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.d;
        if (iPoiLynxKitDelegate != null && (cubeContext = iPoiLynxKitDelegate.getCubeContext()) != null) {
            return cubeContext.LJIILLIIL;
        }
        return null;
    }

    public final String getSessionId() {
        CubeContext cubeContext;
        LIZIZ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.d;
        if (iPoiLynxKitDelegate != null && (cubeContext = iPoiLynxKitDelegate.getCubeContext()) != null) {
            return cubeContext.LJIILL;
        }
        return null;
    }

    public final Activity LJIIJJI() {
        Context baseContext;
        ContextWrapper contextWrapper;
        Activity activity;
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            Context context2 = getContext();
            if ((context2 instanceof ContextThemeWrapper) && (contextWrapper = (ContextWrapper) context2) != null) {
                baseContext = contextWrapper.getBaseContext();
            } else {
                baseContext = null;
            }
            if (!(baseContext instanceof Activity)) {
                return null;
            }
            return (Activity) baseContext;
        }
        return activity;
    }

    public final void LJIIIIZZ() {
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.d;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.addCubeListener(this.i);
            Function0<Unit> function0 = this.e;
            if (function0 != null) {
                iPoiLynxKitDelegate.setOnSizeChangedListener(function0);
            }
            if (!this.h.isEmpty()) {
                IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.d;
                if (iPoiLynxKitDelegate2 != null) {
                    iPoiLynxKitDelegate2.updateGlobalProps(this.h, this.b);
                }
                this.h.clear();
            }
            if (!this.f.isEmpty()) {
                for (ICubeListener iCubeListener : this.f) {
                    IPoiLynxKitDelegate iPoiLynxKitDelegate3 = this.d;
                    if (iPoiLynxKitDelegate3 != null) {
                        iPoiLynxKitDelegate3.addCubeListener(iCubeListener);
                    }
                }
                this.f.clear();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            addView(iPoiLynxKitDelegate.realView(), -1, -1);
        }
    }

    public final void setCubeInst(IPoiLynxKitDelegate iPoiLynxKitDelegate) {
        this.d = iPoiLynxKitDelegate;
    }

    public final void setOpenTime(long j) {
        this.c = j;
    }

    public final void LJII(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        LIZIZ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.d;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.measureLynxUI(id);
        }
    }

    public final void setOnLynxViewSizeChangedListener(Function0<Unit> function0) {
        IPoiLynxKitDelegate iPoiLynxKitDelegate;
        this.e = function0;
        if (function0 != null && (iPoiLynxKitDelegate = this.d) != null) {
            iPoiLynxKitDelegate.setOnSizeChangedListener(function0);
        }
    }

    public final void LIZ(ICubeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.d;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.addCubeListener(listener);
        } else {
            if (!((ArrayList) this.f).contains(listener)) {
                return;
            }
            ((ArrayList) this.f).add(listener);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cu.CubeContainerView", "com_bytedance_ies_ugc_aweme_cube_CubeContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super LynxLoadConfig, Unit> function1) {
        LJIIIZ(cubeInternalSchemaModel, new ALambdaS510S0200000_37(this, (CubeContainerView) function1, (Function1<? super LynxLoadConfig, Unit>) 17));
    }

    public final void LJIILIIL(Map map, CubeInternalSchemaModel cubeInternalSchemaModel) {
        if (map != null && !map.isEmpty()) {
            LIZIZ();
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.d;
            if (iPoiLynxKitDelegate != null) {
                IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate, cubeInternalSchemaModel, map, null, 4, null);
            }
        }
    }

    public final void LJIIIZ(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeInternalSchemaModel, Unit> function1) {
        String schema;
        Activity activityLJIIJJI;
        CubeInternalSchemaModel cubeInternalSchemaModel2 = cubeInternalSchemaModel;
        String schema2 = null;
        if (cubeInternalSchemaModel2 != null) {
            schema2 = cubeInternalSchemaModel2.getSchema();
        }
        if (schema2 == null || StringsKt__StringsKt.isBlank(schema2)) {
            cubeInternalSchemaModel2 = this.b;
        }
        if (cubeInternalSchemaModel2 != null && (schema = cubeInternalSchemaModel2.getSchema()) != null && !StringsKt__StringsKt.isBlank(schema)) {
            if (this.d == null && (activityLJIIJJI = LJIIJJI()) != null) {
                LIZLLL(this, new CubeConfig(activityLJIIJJI, "Scene_CubeContainerView", new CubeInitConfig(null, null), new LynxInitConfig(null, null, false, false, null, false, false, null, false, false, ScreenUtil.INSTANCE.getScreenWidth(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false)), cubeInternalSchemaModel2, false, 4);
            }
            if (this.d == null) {
                return;
            }
            this.b = cubeInternalSchemaModel2;
            LIZIZ();
            function1.invoke(cubeInternalSchemaModel2);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getContainerID());
        sb.append(" schema cannot be null if you want to load a lynx card");
        ALog.e("Cube", StringBuilderCache.release(sb));
    }

    public final void LJI(CubeInternalSchemaModel schemaModel, Function1<? super LynxLoadConfig, Unit> function1, Function1<? super Map<String, Object>, Unit> function12) {
        Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
        LJIIIZ(schemaModel, new ALambdaS114S0400000_37((Function1) function12, (Function1<? super Map<String, Object>, Unit>) this, (CubeContainerView) function1, (Function1<? super LynxLoadConfig, Unit>) schemaModel, (CubeInternalSchemaModel) 3));
    }

    public static void LJIIL(CubeContainerView cubeContainerView, String name, JSONObject jSONObject) {
        cubeContainerView.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
        if (iPoiLynxKitDelegate != null && iPoiLynxKitDelegate.isJsRuntimeReady()) {
            IPoiLynxKitDelegate iPoiLynxKitDelegate2 = cubeContainerView.d;
            if (iPoiLynxKitDelegate2 != null) {
                iPoiLynxKitDelegate2.sendEvent(name, jSONObject);
                return;
            }
            return;
        }
        cubeContainerView.g.add(new CubeEvent(name, jSONObject, -1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0zp8] */
    public CubeContainerView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        final String[] stringArray;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = System.currentTimeMillis();
        this.f = new ArrayList();
        this.g = new LinkedHashSet();
        this.h = new LinkedHashMap();
        this.i = new ICubeListener.Base() { // from class: X.0zp8
            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onRuntimeReady(CubeContext context2) {
                String schema;
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onRuntimeReady(context2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CubeContainerView jsRuntimeReady:");
                CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = context2.LIZJ();
                if (cubeInternalSchemaModelLIZJ != null) {
                    schema = cubeInternalSchemaModelLIZJ.getSchema();
                } else {
                    schema = null;
                }
                sb.append(schema);
                StringBuilderCache.release(sb);
                CubeContainerView cubeContainerView = this.a;
                if (!cubeContainerView.g.isEmpty()) {
                    CollectionsKt___CollectionsKt.sortedWith(cubeContainerView.g, new AComparatorS816S0100000_37(AFLambdaS450S0000000_37.get$arr$(0), 0));
                    for (CubeEvent cubeEvent : cubeContainerView.g) {
                        IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
                        if (iPoiLynxKitDelegate != null) {
                            iPoiLynxKitDelegate.sendEvent(cubeEvent.getName(), cubeEvent.getParams());
                        }
                    }
                    cubeContainerView.g.clear();
                }
            }
        };
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040480, R.attr.__res_0x7f040482, R.attr.__res_0x7f040483, R.attr.__res_0x7f040484, R.attr.__res_0x7f040485, R.attr.__res_0x7f040486, R.attr.__res_0x7f040487, R.attr.__res_0x7f040488, R.attr.__res_0x7f040489, R.attr.__res_0x7f04048a, R.attr.__res_0x7f04048b, R.attr.__res_0x7f04048c, R.attr.__res_0x7f04048d, R.attr.__res_0x7f04048e, R.attr.__res_0x7f04048f, R.attr.__res_0x7f040490, R.attr.__res_0x7f040491, R.attr.__res_0x7f040492, R.attr.__res_0x7f040493});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            String string = typedArrayObtainStyledAttributes.getString(14);
            string = string == null ? "Scene_CubeContainerView" : string;
            String string2 = typedArrayObtainStyledAttributes.getString(4);
            String str = string2 != null ? string2 : "Scene_CubeContainerView";
            String string3 = typedArrayObtainStyledAttributes.getString(9);
            final float f = typedArrayObtainStyledAttributes.getFloat(5, -999.0f);
            final boolean z = typedArrayObtainStyledAttributes.getBoolean(3, false);
            final String string4 = typedArrayObtainStyledAttributes.getString(6);
            final boolean z2 = typedArrayObtainStyledAttributes.getBoolean(15, false);
            final boolean z3 = typedArrayObtainStyledAttributes.getBoolean(0, false);
            final boolean z4 = typedArrayObtainStyledAttributes.getBoolean(1, false);
            final boolean z5 = typedArrayObtainStyledAttributes.getBoolean(2, false);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(10, 0);
            if (resourceId != 0) {
                stringArray = getResources().getStringArray(resourceId);
            } else {
                stringArray = null;
            }
            final int dimension = (int) typedArrayObtainStyledAttributes.getDimension(17, -999.0f);
            final int i2 = typedArrayObtainStyledAttributes.getInt(18, 1);
            final int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(7, -999.0f);
            final int i3 = typedArrayObtainStyledAttributes.getInt(8, 0);
            final boolean z6 = typedArrayObtainStyledAttributes.getBoolean(11, true);
            final int i4 = typedArrayObtainStyledAttributes.getInt(16, ThreadStrategyForRendering.MULTI_THREADS.id());
            boolean z7 = typedArrayObtainStyledAttributes.getBoolean(12, false);
            boolean z8 = typedArrayObtainStyledAttributes.getBoolean(13, false);
            typedArrayObtainStyledAttributes.recycle();
            Activity activityLJIIJJI = LJIIJJI();
            if (activityLJIIJJI != null) {
                CubeConfig cubeConfig = new CubeConfig(activityLJIIJJI, string, new CubeInitConfig(null, null), new LynxInitConfig(null, null, false, false, null, false, false, null, false, false, ScreenUtil.INSTANCE.getScreenWidth(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
                C1918060zu5.LIZ(cubeConfig, new ALambdaS33S2000000_37(str, string3, 1));
                C1918060zu5.LIZIZ(cubeConfig, new Function1<LynxInitConfig, Unit>() { // from class: com.bytedance.ies.ugc.aweme.cube.CubeContainerView$1$config$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LynxInitConfig lynxInitConfig) {
                        int iIntValue;
                        LynxInitConfig updateLynxInitConfig = lynxInitConfig;
                        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
                        float f2 = f;
                        int iIntValue2 = 0;
                        if (f2 != -999.0f) {
                            updateLynxInitConfig.setFontScale(Float.valueOf(f2));
                        }
                        updateLynxInitConfig.setEnableSyncFlush(z);
                        updateLynxInitConfig.setGroupName(string4);
                        updateLynxInitConfig.setShareGroup(z2);
                        updateLynxInitConfig.setEnableCanvas(z3);
                        updateLynxInitConfig.setEnableCanvasOptimize(z4);
                        updateLynxInitConfig.setEnableDynamicV8(z5);
                        updateLynxInitConfig.setJsPaths(stringArray);
                        int i5 = dimension;
                        if (i5 != -999) {
                            updateLynxInitConfig.setWidthSize(i5);
                        }
                        C1GFB c1gfb = C1GFB.LIZ;
                        int i6 = i2;
                        c1gfb.getClass();
                        Integer numLJIILIIL = C1GFB.LJIILIIL(i6);
                        if (numLJIILIIL != null) {
                            iIntValue = numLJIILIIL.intValue();
                        } else {
                            iIntValue = 1073741824;
                        }
                        updateLynxInitConfig.setWidthSpecMode(iIntValue);
                        int i7 = dimension2;
                        if (i7 != -999) {
                            updateLynxInitConfig.setHeightSize(i7);
                        }
                        Integer numLJIILIIL2 = C1GFB.LJIILIIL(i3);
                        if (numLJIILIIL2 != null) {
                            iIntValue2 = numLJIILIIL2.intValue();
                        }
                        updateLynxInitConfig.setHeightSpecMode(iIntValue2);
                        updateLynxInitConfig.setPresetSafePoint(z6);
                        updateLynxInitConfig.setThreadStrategy(i4);
                        return Unit.INSTANCE;
                    }
                });
                C1918060zu5.LIZJ(cubeConfig, new ALambdaS3S0020000_50(z7, z8, 0));
                if (this.d == null) {
                    this.a = cubeConfig;
                    this.d = Cube.LIZLLL(cubeConfig, null, System.currentTimeMillis());
                    LJIIIIZZ();
                }
            }
        }
    }

    public /* synthetic */ CubeContainerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public final void LIZJ(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super LynxLoadConfig, Unit> function1, Function1<? super Map<String, Object>, Unit> function12, Function0<Unit> function0) {
        DelegateStatus delegateStatusLIZ;
        Map<String, Object> linkedHashMap;
        LynxLoadConfig lynxLoadConfig;
        LynxLoadConfig lynxLoadConfig2;
        CubeContext cubeContext;
        LIZIZ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.d;
        if (iPoiLynxKitDelegate != null && (cubeContext = iPoiLynxKitDelegate.getCubeContext()) != null) {
            delegateStatusLIZ = cubeContext.LIZ();
        } else {
            delegateStatusLIZ = null;
        }
        if (delegateStatusLIZ != DelegateStatus.SUCCESS) {
            LIZIZ();
            IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.d;
            if (iPoiLynxKitDelegate2 == null || !iPoiLynxKitDelegate2.isPreloadSuccess()) {
                function0.invoke();
                return;
            }
        }
        CubeConfig cubeConfig = this.a;
        if (cubeConfig != null && (lynxLoadConfig2 = cubeConfig.getLynxLoadConfig()) != null && function1 != null) {
            function1.invoke(lynxLoadConfig2);
        }
        CubeConfig cubeConfig2 = this.a;
        if (cubeConfig2 == null || (lynxLoadConfig = cubeConfig2.getLynxLoadConfig()) == null || (linkedHashMap = lynxLoadConfig.getInitData()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        C1GFB c1gfb = C1GFB.LIZ;
        CubeConfig cubeConfig3 = this.a;
        c1gfb.getClass();
        linkedHashMap.put("queryItems", C1GFB.LJIIIZ(cubeInternalSchemaModel, cubeConfig3));
        function12.invoke(linkedHashMap);
    }

    public static void LIZLLL(CubeContainerView cubeContainerView, CubeConfig config, CubeInternalSchemaModel schemaModel, boolean z, int i) {
        long j;
        CubeConfig cubeConfig;
        LynxLoadConfig lynxLoadConfig;
        IPoiLynxKitDelegate iPoiLynxKitDelegate;
        CubeContext cubeContext;
        CubeConfig cubeConfig2;
        CubeContext cubeContext2;
        CubeConfig cubeConfig3;
        if ((i & 4) != 0) {
            j = cubeContainerView.c;
        } else {
            j = 0;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        cubeContainerView.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
        String schema = schemaModel.getSchema();
        C1GFB.LIZ.getClass();
        CubeSchemaData cubeSchemaDataLJIIL = C1GFB.LJIIL(schema);
        if (cubeContainerView.d != null && C1GFB.LJIIJ(cubeSchemaDataLJIIL)) {
            return;
        }
        LynxLoadConfig lynxLoadConfig2 = null;
        cubeContainerView.d = null;
        cubeContainerView.b = schemaModel;
        CubeConfig cubeConfigLJIIJJI = C1GFB.LJIIJJI(cubeSchemaDataLJIIL, config);
        cubeContainerView.a = cubeConfigLJIIJJI;
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        if (cubeConfigLJIIJJI != null) {
            config = cubeConfigLJIIJJI;
        }
        cubeContainerView.d = Cube.LIZLLL(config, schemaModel, j);
        if (z && (cubeConfig = cubeContainerView.a) != null && (lynxLoadConfig = cubeConfig.getLynxLoadConfig()) != null) {
            IPoiLynxKitDelegate iPoiLynxKitDelegate2 = cubeContainerView.d;
            if (iPoiLynxKitDelegate2 != null && (cubeContext2 = iPoiLynxKitDelegate2.getCubeContext()) != null && (cubeConfig3 = cubeContext2.LJIJI) != null) {
                lynxLoadConfig2 = cubeConfig3.getLynxLoadConfig();
            }
            if (!Intrinsics.areEqual(lynxLoadConfig2, lynxLoadConfig) && (iPoiLynxKitDelegate = cubeContainerView.d) != null && (cubeContext = iPoiLynxKitDelegate.getCubeContext()) != null && (cubeConfig2 = cubeContext.LJIJI) != null) {
                cubeConfig2.setLynxLoadConfig(lynxLoadConfig);
            }
        }
        cubeContainerView.LJIIIIZZ();
    }
}
