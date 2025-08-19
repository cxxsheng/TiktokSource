package com.bytedance.creativex.camerakit.camera.bytebench.impl;

import X.C1377330lpw;
import X.C1377380lq1;
import X.C704720Rdr;
import X.InterfaceC1377400lq3;
import X.InterfaceC699930RQu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DefaultBTCSessionServiceImpl {
    public String LIZJ;
    public final C1377380lq1 LIZ = new C1377380lq1();
    public final Gson LIZIZ = CukaieManifest.LJ();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 5));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 6));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 12));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 11));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 10));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 9));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 8));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 7));

    public final C704720Rdr LIZ(String str, List<? extends InterfaceC1377400lq3> list, boolean z) {
        String strJoinToString$default;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraKit_DefaultBTCSessionServiceImpl. #getBTCSessionContext, start, spaceId is ");
        sb.append(str);
        sb.append(", dynamic factors is ");
        String strJoinToString$default2 = null;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        sb.append(", isDynamic: ");
        sb.append(z);
        interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        C1377330lpw.LJIIIIZZ = System.currentTimeMillis();
        if (!this.LIZ.LJFF()) {
            InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CameraKit_DefaultBTCSessionServiceImpl. #getBTCSessionContext, finish, btc has not initialized, spaceId is ");
            sb2.append(str);
            sb2.append(", dynamic factors is ");
            if (list != null) {
                strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null);
            }
            sb2.append(strJoinToString$default2);
            sb2.append(", isDynamic: ");
            sb2.append(z);
            interfaceC699930RQuLJFF2.e(StringBuilderCache.release(sb2));
            C1377330lpw.LIZIZ(str, GeckoXAdapter.INVALID_BUCKET_ID);
            return new C704720Rdr("720x1280", "720x1280", "720x1280", false, OpenOptimizeTakePhotoMaxW.OPTION_W, 2500, 0, null, null, null, null, null);
        }
        JsonObject jsonObjectLJII = this.LIZ.LJII(str, list, null, z);
        if (jsonObjectLJII.size() == 0) {
            C1377330lpw.LIZIZ(str, ProfileManager.VERSION);
            InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("CameraKit_DefaultBTCSessionServiceImpl. #getBTCSessionContext, finish, btc return json object size = 0, spaceId is ");
            sb3.append(str);
            sb3.append(", dynamic factors is ");
            if (list != null) {
                strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null);
            }
            sb3.append(strJoinToString$default2);
            sb3.append(", isDynamic: ");
            sb3.append(z);
            interfaceC699930RQuLJFF3.e(StringBuilderCache.release(sb3));
            return new C704720Rdr("720x1280", "720x1280", "720x1280", false, OpenOptimizeTakePhotoMaxW.OPTION_W, 2500, 0, null, null, null, null, null);
        }
        String string = jsonObjectLJII.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C704720Rdr c704720Rdr = (C704720Rdr) GsonProtectorUtils.fromJson(this.LIZIZ, string, C704720Rdr.class);
        C1377330lpw.LIZIZ(str, "0");
        InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("CameraKit_DefaultBTCSessionServiceImpl. #getBTCSessionContext, finish normally, spaceId is ");
        sb4.append(str);
        sb4.append(", dynamic factors is ");
        if (list != null) {
            strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null);
        }
        sb4.append(strJoinToString$default2);
        sb4.append(", isDynamic: ");
        sb4.append(z);
        interfaceC699930RQuLJFF4.e(StringBuilderCache.release(sb4));
        Intrinsics.checkNotNull(c704720Rdr);
        return c704720Rdr;
    }
}
