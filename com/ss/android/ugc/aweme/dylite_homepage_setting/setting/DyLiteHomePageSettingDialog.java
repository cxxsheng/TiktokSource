package com.ss.android.ugc.aweme.dylite_homepage_setting.setting;

import X.C1144030fle;
import X.C18F3;
import X.C19BP;
import X.C788130Up6;
import X.InterfaceC1138260fcL;
import android.content.ComponentCallbacks2;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes40.dex */
public final class DyLiteHomePageSettingDialog {
    public C19BP LIZIZ;
    public Disposable LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(228));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(227));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 278));

    public static void LIZJ() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new DyLiteHomePageSettingDialog$showToast$1(null), 2, null);
    }

    public final void LIZ(String position) {
        C18F3 c18f3;
        String strLIZJ;
        C19BP c19bp = this.LIZIZ;
        if (c19bp != null && (c18f3 = c19bp.LIZ) != null && (strLIZJ = c18f3.LIZJ()) != null) {
            Intrinsics.checkNotNullParameter(position, "position");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("type", strLIZJ);
            eventMapBuilderNewBuilder.appendParam("position", position);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("arrangement_pop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingBizMobHelper", "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingBizMobHelper", "mobArrangementPopClickEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    public final void LIZLLL(String str) {
        LifecycleOwner lifecycleOwner;
        if (Intrinsics.areEqual(str, "notice")) {
            ((Keva) this.LIZ.getValue()).storeBoolean("lucky_bag_setting_top_right_camera_tips", true);
            ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) currentActivity) != null) {
                C788130Up6.LIZ.getClass();
                InterfaceC1138260fcL interfaceC1138260fcL = (InterfaceC1138260fcL) C788130Up6.LJFF(InterfaceC1138260fcL.class, lifecycleOwner);
                if (interfaceC1138260fcL != null) {
                    interfaceC1138260fcL.KB0();
                }
            }
        }
    }

    public final void LJ(Context context, String str, Function0 function0) {
        Object obj;
        if (context == null) {
            return;
        }
        AFLambdaS342S0000000_44 aFLambdaS342S0000000_44 = AFLambdaS342S0000000_44.get$arr$(364);
        ALambdaS517S0200000_44 aLambdaS517S0200000_44 = new ALambdaS517S0200000_44(function0, (Function0<Unit>) this, (DyLiteHomePageSettingDialog) 21);
        IHomePageDLiteTabService iHomePageDLiteTabService = C1144030fle.LIZ;
        String str2 = "bottom";
        if (iHomePageDLiteTabService.isLuckyBagRightFirstEntrance()) {
            obj = "top_right";
        } else if (iHomePageDLiteTabService.isLuckyBagBottomEntrance()) {
            obj = "bottom";
        } else {
            obj = "";
        }
        if (Intrinsics.areEqual(str, obj)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("selectedLuckyBagPosition = ");
            sb.append(str);
            sb.append(", luckyBagRealPosition = ");
            if (iHomePageDLiteTabService.isLuckyBagRightFirstEntrance()) {
                str2 = "top_right";
            } else if (!iHomePageDLiteTabService.isLuckyBagBottomEntrance()) {
                str2 = "";
            }
            sb.append(str2);
            aLambdaS517S0200000_44.invoke(StringBuilderCache.release(sb));
            return;
        }
        this.LIZJ = ((IDyliteHomePageSettingService) this.LIZLLL.getValue()).uploadLuckyBagPosition("popup", str, new ALambdaS875S0100000_44(aFLambdaS342S0000000_44, (Function0<Unit>) 277), new ALambdaS885S0100000_1(aLambdaS517S0200000_44, (Function1<? super Boolean, Unit>) 101));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[PHI: r10
      0x003a: PHI (r10v8 java.lang.String) = (r10v0 java.lang.String), (r10v9 java.lang.String) binds: [B:10:0x0038, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0040 A[PHI: r10
      0x0040: PHI (r10v7 java.lang.String) = (r10v0 java.lang.String), (r10v8 java.lang.String) binds: [B:10:0x0038, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043 A[PHI: r9 r10
      0x0043: PHI (r9v0 java.lang.String) = (r9v7 java.lang.String), (r9v8 java.lang.String) binds: [B:14:0x0041, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0043: PHI (r10v1 java.lang.String) = (r10v7 java.lang.String), (r10v8 java.lang.String) binds: [B:14:0x0041, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[PHI: r9 r10
      0x0049: PHI (r9v6 java.lang.String) = (r9v0 java.lang.String), (r9v7 java.lang.String) binds: [B:16:0x0047, B:14:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r10v6 java.lang.String) = (r10v1 java.lang.String), (r10v7 java.lang.String) binds: [B:16:0x0047, B:14:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c A[PHI: r7 r9 r10
      0x004c: PHI (r7v6 java.lang.String) = (r7v0 java.lang.String), (r7v7 java.lang.String) binds: [B:16:0x0047, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r9v5 java.lang.String) = (r9v0 java.lang.String), (r9v6 java.lang.String) binds: [B:16:0x0047, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r10v5 java.lang.String) = (r10v1 java.lang.String), (r10v6 java.lang.String) binds: [B:16:0x0047, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052 A[PHI: r7 r9 r10
      0x0052: PHI (r7v1 java.lang.String) = (r7v6 java.lang.String), (r7v7 java.lang.String) binds: [B:20:0x0050, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r9v1 java.lang.String) = (r9v5 java.lang.String), (r9v6 java.lang.String) binds: [B:20:0x0050, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r10v2 java.lang.String) = (r10v5 java.lang.String), (r10v6 java.lang.String) binds: [B:20:0x0050, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055 A[PHI: r4 r7 r9 r10
      0x0055: PHI (r4v9 java.lang.String) = (r4v0 java.lang.String), (r4v10 java.lang.String) binds: [B:22:0x0053, B:20:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r7v5 java.lang.String) = (r7v1 java.lang.String), (r7v6 java.lang.String) binds: [B:22:0x0053, B:20:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r9v4 java.lang.String) = (r9v1 java.lang.String), (r9v5 java.lang.String) binds: [B:22:0x0053, B:20:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r10v4 java.lang.String) = (r10v2 java.lang.String), (r10v5 java.lang.String) binds: [B:22:0x0053, B:20:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, com.bytedance.dux.panel.DuxBasicPanel] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.042s, android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(kotlin.jvm.functions.Function0<kotlin.Unit> r47, final kotlin.jvm.functions.Function0<kotlin.Unit> r48, final android.content.Context r49, androidx.fragment.app.FragmentManager r50, X.C18F3 r51) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dylite_homepage_setting.setting.DyLiteHomePageSettingDialog.LIZIZ(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, android.content.Context, androidx.fragment.app.FragmentManager, X.18F3):void");
    }
}
