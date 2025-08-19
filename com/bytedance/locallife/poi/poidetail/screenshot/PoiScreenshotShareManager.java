package com.bytedance.locallife.poi.poidetail.screenshot;

import X.AbstractC832020Wdh;
import X.AnonymousClass0968;
import X.C096R;
import X.C0XYM;
import X.C1001440c3f;
import X.C1494290osa;
import X.C160Y;
import X.C160Z;
import X.C207461160a;
import X.C207464160d;
import X.HandlerC207626166j;
import X.InterfaceC20787516Fy;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.poidetail.screenshot.model.PoiScreenshotMode;
import com.bytedance.locallife.poi.poidetail.screenshot.ui.PoiScreenshotPanelFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.screenshot.PoiScreenshotType;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiScreenshotShareManager implements InterfaceC20787516Fy {
    public final C207461160a a;
    public final PoiScreenshotType b;
    public final PoiScreenshotMode c;
    public final C207464160d d;
    public boolean e;
    public boolean f;
    public final PthreadHandlerThreadV2 g;
    public HandlerC207626166j h;
    public final Lazy i;
    public final AnonymousClass0968 j;
    public String k;

    @Override // X.InterfaceC20787516Fy
    public final void BJ() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void L8() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void kd() {
    }

    @Override // X.InterfaceC20787516Fy
    public void onImShareDialogEvent(boolean z) {
        C096R.onImShareDialogEvent(this, z);
    }

    @Override // X.InterfaceC20787516Fy
    public final void bK(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC20787516Fy
    public final void wn(C1001440c3f event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final List<AbstractC832020Wdh> LIZ(String str) {
        final C207461160a c207461160a = this.a;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C160Z(this.a, str), new AbstractC832020Wdh(c207461160a) { // from class: X.15zm
            public final int LIZJ;
            public final String LIZLLL;
            public final String LJ;

            @Override // X.AbstractC832020Wdh
            public final String LIZ() {
                return this.LJ;
            }

            @Override // X.AbstractC832020Wdh
            public final String LIZJ() {
                return this.LIZLLL;
            }

            @Override // X.AbstractC832020Wdh
            public final Integer LIZIZ() {
                return Integer.valueOf(this.LIZJ);
            }

            @Override // X.AbstractC832020Wdh
            public final boolean LIZLLL() {
                return ToolUtils.isInstalledApp(this.LIZ.LIZ(), "com.tencent.mm");
            }

            @Override // X.AbstractC832020Wdh
            public final void LJ() {
                String str2;
                String str3;
                String str4;
                String str5;
                String str6;
                String str7;
                PoiBundle poiBundle = this.LIZ.LIZIZ;
                C1909230zfq c1909230zfq = new C1909230zfq();
                c1909230zfq.LJ("enter_from", "poi_page");
                c1909230zfq.LJ("enter_method", "click_screenshot_tab");
                String str8 = null;
                if (poiBundle != null) {
                    str2 = poiBundle.poiId;
                } else {
                    str2 = null;
                }
                c1909230zfq.LJ("poi_id", str2);
                if (poiBundle != null) {
                    str3 = poiBundle.backendType;
                } else {
                    str3 = null;
                }
                c1909230zfq.LJ("poi_backend_type", str3);
                InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
                if (poiBundle != null) {
                    str4 = poiBundle.cityCode;
                } else {
                    str4 = null;
                }
                if (interfaceC207658167pLJIILL.LIZ(str4)) {
                    str5 = ProfileManager.VERSION;
                } else {
                    str5 = "0";
                }
                c1909230zfq.LJ("poi_device_samecity", str5);
                if (poiBundle != null) {
                    str6 = poiBundle.enterId;
                } else {
                    str6 = null;
                }
                c1909230zfq.LJ("poi_enter_id", str6);
                if (poiBundle != null) {
                    str7 = poiBundle.from;
                } else {
                    str7 = null;
                }
                c1909230zfq.LJ("poi_enter_page", str7);
                if (poiBundle != null) {
                    str8 = poiBundle.from;
                }
                c1909230zfq.LJ("previous_page", str8);
                c1909230zfq.LJ("platform", "weixin");
                c1909230zfq.LJ("click_area", "click_icon");
                Map<String, String> map = c1909230zfq.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
                C1015280cPz.LIZJ("share_poi", map);
                FragmentActivity fragmentActivityLIZ = this.LIZ.LIZ();
                if (fragmentActivityLIZ == null) {
                    return;
                }
                Intent intent = ToolUtils.getLaunchIntentForPackage(fragmentActivityLIZ, "com.tencent.mm");
                InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
                Intrinsics.checkNotNullExpressionValue(intent, "intent");
                interfaceC1507250pDULJJJJI.LJIJ(fragmentActivityLIZ, intent, TokenCert.Companion.with("bpea-poi_screenshot_share_to_open_wechat"));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c207461160a);
                Intrinsics.checkNotNullParameter(c207461160a, "env");
                this.LIZJ = R.drawable.__res_0x7f085300;
                this.LIZLLL = "微信";
                this.LJ = "share_app";
            }
        }, new C160Y(this.a));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMutableListOf) {
            if (((AbstractC832020Wdh) obj).LIZLLL()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void LIZIZ(String originScreenshotImagePath) {
        FragmentActivity fragmentActivityLIZ;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(originScreenshotImagePath, "originScreenshotImagePath");
        if (!TextUtils.isEmpty(originScreenshotImagePath) && (fragmentActivityLIZ = this.a.LIZ()) != null && !fragmentActivityLIZ.isFinishing() && !fragmentActivityLIZ.isDestroyed()) {
            try {
                C207464160d c207464160d = this.d;
                C207464160d c207464160d2 = null;
                if (c207464160d == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenshotMob");
                    c207464160d = null;
                }
                c207464160d.LIZIZ();
                C0XYM c0xym = PoiScreenshotPanelFragment.Companion;
                List<AbstractC832020Wdh> listLIZ = LIZ(originScreenshotImagePath);
                C207464160d c207464160d3 = this.d;
                if (c207464160d3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenshotMob");
                } else {
                    c207464160d2 = c207464160d3;
                }
                C207461160a c207461160a = this.a;
                c0xym.getClass();
                C0XYM.LIZ(originScreenshotImagePath, listLIZ, c207464160d2, c207461160a).show(fragmentActivityLIZ.getSupportFragmentManager(), "poi_screenshot_panel");
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.p.poi.scr.poi189", "sscr5pan", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                HostServiceUtilsKt.LIZ().LIZ(thM1869exceptionOrNullimpl);
            }
        }
    }

    @Override // X.InterfaceC20787516Fy
    public void onJsEvent(String str, JSONObject jSONObject) {
        C096R.onJsEvent(this, str, jSONObject);
    }

    @Override // X.InterfaceC20787516Fy
    public void onPoiComboCollectEvent(String str, String str2) {
        C096R.onPoiComboCollectEvent(this, str, str2);
    }

    @Override // X.InterfaceC20787516Fy
    public void onAwemeVideoEvent(int i, String str, Object obj) {
        C096R.onAwemeVideoEvent(this, i, str, obj);
    }

    public PoiScreenshotShareManager(C207461160a env, PoiScreenshotType type, PoiScreenshotMode screenMode) {
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(screenMode, "screenMode");
        this.a = env;
        this.b = type;
        this.c = screenMode;
        this.e = true;
        this.f = true;
        this.g = new PthreadHandlerThreadV2("delay_get_screenshot");
        if (C1494290osa.LIZ[type.ordinal()] == 1) {
            this.d = new C207464160d(env);
        }
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 116));
        this.j = HostServiceUtilsKt.LJIJI();
    }

    @Override // X.InterfaceC20787516Fy
    public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
        String str3;
        PoiBundle poiBundle = this.a.LIZIZ;
        if (poiBundle != null) {
            str3 = poiBundle.poiId;
        } else {
            str3 = null;
        }
        if (Intrinsics.areEqual(str, str3)) {
            C207461160a c207461160a = this.a;
            boolean z3 = true;
            if (i != 1) {
                z3 = false;
            }
            c207461160a.LJ = z3;
        }
    }
}
