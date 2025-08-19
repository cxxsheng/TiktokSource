package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C0A97;
import X.C407340FrN;
import X.C409480Fup;
import X.C534330Kqi;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* loaded from: classes5.dex */
public final class CKTemplateSocialInfoHandler extends BasePhotoStringValueInfoHandler {
    public final String LIZ = "social";
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(493));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 345));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 346));

    public interface SocialNetworkApi {
        public static final Companion LIZ = Companion.LIZ;

        public static final class Companion {
            public static final /* synthetic */ Companion LIZ = new Companion();
            public static final Lazy<SocialNetworkApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(492));
        }

        @POST("/media/api/material/userinfo/precise/get")
        Deferred<SocialNetworkResponse> requestPreciseUserInfo(@Body C0A97 c0a97);

        public static final class SocialNetworkResponse extends BaseResponse {

            @SerializedName("data")
            public final String a;
            public final Lazy b;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SocialNetworkResponse) && Intrinsics.areEqual(this.a, ((SocialNetworkResponse) obj).a);
            }

            public final int hashCode() {
                String str = this.a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SocialNetworkResponse(dataString=");
                sb.append(this.a);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String LJJLIIIJLJLI() {
                return this.a;
            }

            public SocialNetworkResponse() {
                this(null);
            }

            public SocialNetworkResponse(String str) {
                this.a = str;
                this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 344));
            }
        }
    }

    @Override // X.InterfaceC534590Kr8
    public final String getType() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BaseStringValueInfoHandler
    public final List<C534330Kqi> LIZJ() {
        return (List) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BasePhotoStringValueInfoHandler
    public final Map<String, Function3<NPCustomSlotInfo, String, Continuation<? super String>, Object>> LJ() {
        return (Map) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BasePhotoStringValueInfoHandler
    public final C407340FrN LJFF(C409480Fup textStickerMap, String value) {
        Intrinsics.checkNotNullParameter(textStickerMap, "textStickerMap");
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(textStickerMap.LIZIZ(), "n")) {
            return (C407340FrN) CollectionsKt___CollectionsKt.firstOrNull((List) textStickerMap.LIZ());
        }
        return super.LJFF(textStickerMap, value);
    }
}
