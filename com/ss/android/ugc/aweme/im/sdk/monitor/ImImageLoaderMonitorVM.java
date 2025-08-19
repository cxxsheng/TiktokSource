package com.ss.android.ugc.aweme.im.sdk.monitor;

import X.C0URO;
import X.C1737770vDI;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C482901nc;
import android.os.SystemClock;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS213S1100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ImImageLoaderMonitorVM extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public boolean a;
    public volatile String b = "";
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(952));

    public final ConcurrentHashMap<String, C0URO> Yk1() {
        return (ConcurrentHashMap) this.c.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b = "";
        Yk1().clear();
        this.a = false;
    }

    public final void dl1(String str) {
        C482901nc.LIZIZ(new ALambdaS213S1100000_37(str, this, 9));
    }

    public final void cl1(String callId, String errorMsg) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Zk1(callId, errorMsg, null, true);
        if (!this.a) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("image_page", this.b);
        c1849320y7D.LJJIFFI("scene_tag", callId);
        c1849320y7D.LJIL(0, "is_success");
        c1849320y7D.LJJIFFI("error_msg", errorMsg);
        c1849320y7D.LJIL(1, "is_pre_check");
        Map<String, String> mapBuilder = c1849320y7D.builder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_image_render->onPreCheckFailed ");
        sb.append(callId);
        sb.append(' ');
        sb.append(mapBuilder);
        IMLog.i(StringBuilderCache.release(sb));
        C1866710yZG.LJFF("im_image_render", mapBuilder);
    }

    public final void al1(final int i, final String str, final String str2) {
        C482901nc.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.monitor.ImImageLoaderMonitorVM$onComplete$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (str != null) {
                    ImImageLoaderMonitorVM imImageLoaderMonitorVM = this;
                    if (imImageLoaderMonitorVM.a) {
                        C0URO c0uro = imImageLoaderMonitorVM.Yk1().get(str);
                        if (c0uro != null) {
                            ImImageLoaderMonitorVM imImageLoaderMonitorVM2 = this;
                            String str3 = str2;
                            int i2 = i;
                            String str4 = str;
                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D.LJJIFFI("image_page", imImageLoaderMonitorVM2.b);
                            c1849320y7D.LJJIFFI("scene_tag", str3);
                            c1849320y7D.LJIL(1, "is_success");
                            c1849320y7D.LJIL(i2 / 1000, "SIZE_RESOLUTION_KB");
                            c1849320y7D.LJIJJLI(SystemClock.uptimeMillis() - c0uro.LIZ, "render_duration");
                            c1849320y7D.LJJIFFI("url", str4);
                            C1737770vDI c1737770vDIW0 = PlatformAbility.LIZIZ.getAwemeMain().w0();
                            if (c1737770vDIW0 != null) {
                                c1849320y7D.LJIL(c1737770vDIW0.LIZ, "battery_cap");
                                c1849320y7D.LJI(Boolean.valueOf(c1737770vDIW0.LIZIZ), "is_charging");
                                c1849320y7D.LJI(Boolean.valueOf(c1737770vDIW0.LIZJ), "is_save_power");
                            }
                            Map<String, String> mapBuilder = c1849320y7D.builder();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("im_image_render->onComplete ");
                            sb.append(str3);
                            sb.append(' ');
                            sb.append(str4);
                            sb.append(' ');
                            sb.append(mapBuilder);
                            IMLog.LIZ(StringBuilderCache.release(sb));
                            C1866710yZG.LJFF("im_image_render", mapBuilder);
                        }
                        this.Yk1().remove(str);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void bl1(final String str, final String str2, final Throwable th) {
        C482901nc.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.monitor.ImImageLoaderMonitorVM$onFail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String strValueOf = String.valueOf(th);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("im_image_render->onFail ");
                sb.append(str2);
                sb.append(' ');
                sb.append(str);
                sb.append(" errorMsg ");
                sb.append(strValueOf);
                IMLog.i(StringBuilderCache.release(sb));
                ImImageLoaderMonitorVM imImageLoaderMonitorVM = this;
                String str3 = str2;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = str;
                imImageLoaderMonitorVM.getClass();
                ImImageLoaderMonitorVM.Zk1(str3, strValueOf, str4, false);
                if (str != null) {
                    ImImageLoaderMonitorVM imImageLoaderMonitorVM2 = this;
                    if (imImageLoaderMonitorVM2.a) {
                        if (imImageLoaderMonitorVM2.Yk1().get(str) != null) {
                            ImImageLoaderMonitorVM imImageLoaderMonitorVM3 = this;
                            String str5 = str2;
                            String str6 = str;
                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D.LJJIFFI("image_page", imImageLoaderMonitorVM3.b);
                            c1849320y7D.LJJIFFI("scene_tag", str5);
                            c1849320y7D.LJIL(0, "is_success");
                            c1849320y7D.LJJIFFI("error_msg", strValueOf);
                            c1849320y7D.LJJIFFI("url", str6);
                            C1737770vDI c1737770vDIW0 = PlatformAbility.LIZIZ.getAwemeMain().w0();
                            if (c1737770vDIW0 != null) {
                                c1849320y7D.LJIL(c1737770vDIW0.LIZ, "battery_cap");
                                c1849320y7D.LJI(Boolean.valueOf(c1737770vDIW0.LIZIZ), "is_charging");
                                c1849320y7D.LJI(Boolean.valueOf(c1737770vDIW0.LIZJ), "is_save_power");
                            }
                            Map<String, String> mapBuilder = c1849320y7D.builder();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("im_image_render->onFail ");
                            sb2.append(str5);
                            sb2.append(' ');
                            sb2.append(str6);
                            sb2.append(' ');
                            sb2.append(mapBuilder);
                            IMLog.i(StringBuilderCache.release(sb2));
                            C1866710yZG.LJFF("im_image_render", mapBuilder);
                        }
                        this.Yk1().remove(str);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void Zk1(String str, String str2, String str3, boolean z) {
        int i;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("scene_tag", str);
        c1849320y7D.LJJIFFI("error_msg", str2);
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        c1849320y7D.LJIL(i, "is_pre_check");
        c1849320y7D.LJJ("url", str3);
        C1866710yZG.LJFF("rd_im_image_render_failed", c1849320y7D.builder());
    }
}
