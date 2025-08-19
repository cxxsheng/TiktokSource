package com.ss.android.ugc.aweme.poi.player.layer;

import X.C028L;
import X.C0G00;
import X.C0XUD;
import X.C15X9;
import X.C15XH;
import X.C20577015Wz;
import X.C20717715vQ;
import X.InterfaceC373400Edj;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.event.UpdateDataEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.poi.player.api.PlayState;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class AbsLynxLayer implements C15XH {
    public final Activity a;
    public final Lazy b;
    public JsonObject c;
    public String d;
    public JsonObject e;
    public C15X9 f;

    @Override // X.C15XH
    public final void LJI() {
    }

    public abstract ViewGroup.LayoutParams LJIIJ();

    public abstract void LJIIJJI();

    public abstract void LJIIL();

    public abstract void LJIILIIL();

    public abstract void LJIILJJIL();

    public abstract void LJIILL();

    @Override // X.InterfaceC20575915Wo
    public final void onPlayCompleted() {
    }

    @Override // X.InterfaceC20575915Wo
    public final void onProgressUpdate(int i, int i2) {
    }

    @Override // X.InterfaceC20575915Wo
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC20575915Wo
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.C15XH
    public final void LJFF() {
        LJIIJJI();
    }

    @Override // X.C15XH
    public final void release() {
        LJIIIZ().release();
    }

    public final BulletContainerView LJIIIZ() {
        return (BulletContainerView) this.b.getValue();
    }

    @Override // X.C15XH
    public final void LIZIZ(C15X9 c15x9) {
        this.f = c15x9;
        LJIILIIL();
    }

    @Override // X.InterfaceC20575915Wo
    public final void LIZJ(PlayState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // X.C15XH
    public final void LIZLLL(JsonObject jsonObject) {
        this.c = jsonObject;
        LJIILL();
    }

    @Override // X.C15XH
    public final void LJII(JsonObject jsonObject) {
        this.e = jsonObject;
        LJIIL();
    }

    @Override // X.C15XH
    public final void LJIIIIZZ(String str) {
        this.d = str;
        LJIILJJIL();
    }

    @Override // X.InterfaceC20575915Wo
    public final void onError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    public AbsLynxLayer(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 480));
    }

    @Override // X.C15XH
    public final View createView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        BulletContainerView bulletContainerViewLJIIIZ = LJIIIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerViewLJIIIZ, LJIIJ());
        return bulletContainerViewLJIIIZ;
    }

    public final Map<String, Object> LJ(String str) {
        String str2;
        Set<String> setKeySet;
        String string;
        JsonElement jsonElement;
        String string2;
        String string3;
        String strLIZIZ;
        C20577015Wz c20577015WzLIZLLL;
        C20577015Wz c20577015WzLIZLLL2;
        C20717715vQ c20717715vQ = (C20717715vQ) C0XUD.LIZ(this.a, C20717715vQ.class);
        String strLIZIZ2 = null;
        if (c20717715vQ != null) {
            str2 = c20717715vQ.a;
        } else {
            str2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current author id = ");
        C15X9 c15x9 = this.f;
        if (c15x9 != null && (c20577015WzLIZLLL2 = c15x9.LIZLLL()) != null) {
            strLIZIZ2 = c20577015WzLIZLLL2.LIZIZ();
        }
        sb.append(strLIZIZ2);
        StringBuilderCache.release(sb);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("raw_data", str);
        String str3 = this.d;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            String str4 = this.d;
            if (str4 == null) {
                str4 = "";
            }
            linkedHashMap.put("sync_data", str4);
        } else {
            JsonObject jsonObject = this.e;
            if (jsonObject != null && (setKeySet = jsonObject.keySet()) != null) {
                for (String str5 : setKeySet) {
                    Intrinsics.checkNotNull(str5);
                    JsonObject jsonObject2 = this.e;
                    if (jsonObject2 == null || (jsonElement = jsonObject2.get(str5)) == null || (string = jsonElement.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put(str5, string);
                }
            }
        }
        JsonObject jsonObject3 = this.c;
        if (jsonObject3 == null || (string2 = jsonObject3.toString()) == null) {
            string2 = "";
        }
        linkedHashMap.put("track_data", string2);
        JsonObject jsonObject4 = this.e;
        if (jsonObject4 == null || (string3 = jsonObject4.toString()) == null) {
            string3 = "";
        }
        linkedHashMap.put("extra_params", string3);
        C15X9 c15x92 = this.f;
        if (c15x92 == null || (c20577015WzLIZLLL = c15x92.LIZLLL()) == null || (strLIZIZ = c20577015WzLIZLLL.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        linkedHashMap.put("author_id", strLIZIZ);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("trace_session_id", str2);
        return linkedHashMap;
    }

    @Override // X.C15XH
    public final void LIZ(C0G00 c0g00) {
        JsonObject jsonObjectLIZ;
        String asString;
        String str;
        boolean z;
        if (c0g00 != null && (jsonObjectLIZ = c0g00.LIZ()) != null && jsonObjectLIZ.has("lynx_url")) {
            String asString2 = jsonObjectLIZ.get("lynx_url").getAsString();
            boolean z2 = true;
            if (asString2 != null && !StringsKt__StringsKt.isBlank(asString2)) {
                if (jsonObjectLIZ.has("raw_data")) {
                    asString = jsonObjectLIZ.get("raw_data").getAsString();
                } else {
                    asString = null;
                }
                if (LJIIIZ().isLoadSuccess()) {
                    if (LJIIIZ().isLoadSuccess()) {
                        BulletContainerView bulletContainerViewLJIIIZ = LJIIIZ();
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry entry : ((LinkedHashMap) LJ(asString)).entrySet()) {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                        bulletContainerViewLJIIIZ.onEvent(new UpdateDataEvent(jSONObject));
                        return;
                    }
                    return;
                }
                C20717715vQ c20717715vQ = (C20717715vQ) C0XUD.LIZ(this.a, C20717715vQ.class);
                if (c20717715vQ != null) {
                    str = c20717715vQ.a;
                } else {
                    str = null;
                }
                List<String> list = C028L.LIZ;
                Pair[] pairArr = new Pair[2];
                if (str == null) {
                    str = "";
                }
                pairArr[0] = TuplesKt.to("trace_session_id", str);
                pairArr[1] = TuplesKt.to("font_scale", String.valueOf(LargeFontModeService.LIZ().getCurrentFontScale()));
                String strLIZ = C028L.LIZ(asString2, MapsKt__MapsKt.mapOf(pairArr), null, 12);
                if (strLIZ != null) {
                    asString2 = strLIZ;
                }
                BulletContainerView bulletContainerViewLJIIIZ2 = LJIIIZ();
                Uri uriOldToNew = BulletUriBuilder.oldToNew(asString2);
                Bundle bundle = new Bundle();
                bundle.putInt("lynx_preset_width_spec", ScreenUtil.INSTANCE.getScreenWidth());
                bundle.putInt("lynx_preset_height_spec", DimensUtilKt.getDp(100));
                bundle.putBoolean("preset_safe_point", true);
                if (ABManager.getInstance().getIntValue(true, "poi_lynx_preload_experiment", 31744, 0) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (ABManager.getInstance().getIntValue(true, "poi_dove_lynx_thread_strategy", 31744, 0) != 1) {
                    z2 = false;
                }
                if (!z2 && !z) {
                    bundle.putInt("thread_strategy", ThreadStrategyForRendering.PART_ON_LAYOUT.id());
                } else {
                    bundle.putInt("thread_strategy", ThreadStrategyForRendering.MULTI_THREADS.id());
                    if (z) {
                        bundle.putBoolean("render_temp_in_main", false);
                        bundle.putBoolean("read_res_info_in_main", false);
                    }
                }
                ContextProviderFactory contextProviderFactory = CubeServiceImpl.createICubeServicebyMonsterPlugin(false).getContextProviderFactory(LJ(asString));
                contextProviderFactory.registerProvider(InterfaceC373400Edj.class, AFLambdaS316S0000000_18.get$arr$(145));
                bulletContainerViewLJIIIZ2.loadUri(uriOldToNew, bundle, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.0qHJ
                    public ILynxClientDelegate a = new ILynxClientDelegate.Base() { // from class: X.0qHH
                        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                        public final void onLoadSuccess(IKitViewService iKitViewService) {
                            super.onLoadSuccess(iKitViewService);
                        }

                        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                        public final void onLoadFailed(IKitViewService iKitViewService, String str2) {
                            super.onLoadFailed(iKitViewService, str2);
                        }

                        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                        public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
                            super.onReceivedError(iKitViewService, lynxError);
                        }
                    };

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final ILynxClientDelegate getLynxClient() {
                        return this.a;
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
                        this.a = iLynxClientDelegate;
                    }
                });
            }
        }
    }
}
