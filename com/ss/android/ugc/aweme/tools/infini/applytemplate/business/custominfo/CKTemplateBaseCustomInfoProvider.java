package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C319960CZj;
import X.C534620KrB;
import X.C534880Krb;
import X.C534910Kre;
import X.C534920Krf;
import X.C534930Krg;
import android.util.LruCache;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.vesdk.VEUtils;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;

/* loaded from: classes5.dex */
public final class CKTemplateBaseCustomInfoProvider {
    public final LifecycleOwner LIZ;
    public final CreationData LIZIZ;
    public final LruCache<String, Calendar> LIZJ;
    public final LruCache<String, Deferred<Pair<double[], Boolean>>> LIZLLL;
    public final LruCache<String, Deferred<C534620KrB>> LJ;

    public interface LocationNetworkApi {
        public static final Companion LIZ = Companion.LIZ;

        public static final class Companion {
            public static final /* synthetic */ Companion LIZ = new Companion();
            public static final Lazy<LocationNetworkApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(489));
        }

        public static final class LocationResponse extends BaseResponse {

            @SerializedName("location")
            public final C534880Krb a;
            public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 340));
        }

        @FormUrlEncoded
        @POST("/location/gis/reverse_geolocation")
        Object getLocationInfo(@Field("longitude") double d, @Field("latitude") double d2, @Field("extension") int i, @Field("distance_type") int i2, @Field("language") String str, Continuation<? super LocationResponse> continuation);
    }

    public interface LocationNetworkNewApi {
        public static final Companion LIZ = Companion.LIZ;

        public static final class Companion {
            public static final /* synthetic */ Companion LIZ = new Companion();
            public static final Lazy<LocationNetworkNewApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(490));
        }

        @POST("/media/api/material/geo/get")
        Object getLocationInfo(@Body C534930Krg c534930Krg, Continuation<? super LocationResponse> continuation);

        public static final class LocationResponse extends BaseResponse {

            @SerializedName("country")
            public final C534920Krf a;

            @SerializedName("city")
            public final C534920Krf b;

            @SerializedName("district")
            public final C534920Krf c;

            @SerializedName("sub_divisions")
            public final List<C534920Krf> d;

            @SerializedName("place")
            public final C534910Kre e;

            @SerializedName("poi")
            public final C319960CZj f;
            public final Lazy g;

            public final C534920Krf LJJLIIIJLJLI() {
                return this.b;
            }

            public final C534920Krf LJJLIIIJLLLLLLLZ() {
                return this.a;
            }

            public final C534920Krf LJJLIIJ() {
                return this.c;
            }

            public final C534910Kre LJJLJ() {
                return this.e;
            }

            public final C319960CZj LJJLJLI() {
                return this.f;
            }

            public final List<C534920Krf> LJJLL() {
                return this.d;
            }

            public LocationResponse() {
                this(null, null, null, null, null, null);
            }

            public LocationResponse(C534920Krf c534920Krf, C534920Krf c534920Krf2, C534920Krf c534920Krf3, List<C534920Krf> list, C534910Kre c534910Kre, C319960CZj c319960CZj) {
                this.a = c534920Krf;
                this.b = c534920Krf2;
                this.c = c534920Krf3;
                this.d = list;
                this.e = c534910Kre;
                this.f = c319960CZj;
                this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 341));
            }
        }
    }

    public final Deferred<C534620KrB> LIZIZ(NPCustomSlotInfo customSlotInfo) {
        boolean z;
        CoroutineScope coroutineScopeMainScope;
        Intrinsics.checkNotNullParameter(customSlotInfo, "customSlotInfo");
        String materialID = customSlotInfo.getMaterialID();
        if (materialID.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            materialID = customSlotInfo.getMaterialPath();
        }
        Deferred<C534620KrB> deferred = this.LJ.get(materialID);
        if (deferred != null) {
            return deferred;
        }
        LifecycleOwner lifecycleOwner = this.LIZ;
        if (lifecycleOwner == null || (coroutineScopeMainScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        }
        Deferred<C534620KrB> deferredAsync = BuildersKt.async(coroutineScopeMainScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), CoroutineStart.LAZY, new CKTemplateBaseCustomInfoProvider$getGeoLocation$1(this, customSlotInfo, null));
        this.LJ.put(materialID, deferredAsync);
        return deferredAsync;
    }

    public final Deferred<Pair<double[], Boolean>> LIZJ(NPCustomSlotInfo customSlotInfo) {
        boolean z;
        CoroutineScope coroutineScopeMainScope;
        Intrinsics.checkNotNullParameter(customSlotInfo, "customSlotInfo");
        String materialID = customSlotInfo.getMaterialID();
        if (materialID.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            materialID = customSlotInfo.getMaterialPath();
        }
        Deferred<Pair<double[], Boolean>> deferred = this.LIZLLL.get(materialID);
        if (deferred != null) {
            return deferred;
        }
        LifecycleOwner lifecycleOwner = this.LIZ;
        if (lifecycleOwner == null || (coroutineScopeMainScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        }
        Deferred<Pair<double[], Boolean>> deferredAsync = BuildersKt.async(coroutineScopeMainScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), CoroutineStart.LAZY, new CKTemplateBaseCustomInfoProvider$getLocation$1(this, customSlotInfo, null));
        this.LIZLLL.put(materialID, deferredAsync);
        return deferredAsync;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Calendar LIZ(com.bytedance.creationkit.jni.NPCustomSlotInfo r12) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateBaseCustomInfoProvider.LIZ(com.bytedance.creationkit.jni.NPCustomSlotInfo):java.util.Calendar");
    }

    public final Pair<InfiniResourceMode, String> LIZLLL(NPCustomSlotInfo customSlotInfo) {
        Object next;
        String materialPath;
        Intrinsics.checkNotNullParameter(customSlotInfo, "customSlotInfo");
        String materialID = customSlotInfo.getMaterialID();
        Intrinsics.checkNotNullExpressionValue(materialID, "getMaterialID(...)");
        if (materialID.length() == 0) {
            materialPath = customSlotInfo.getMaterialPath();
        } else {
            Iterator it = SequencesKt___SequencesKt.flatMapIterable(CollectionsKt___CollectionsKt.asSequence(this.LIZIZ.getEditorData().getPackData()), AFLambdaS365S0000000_12.get$arr$(869)).iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((InfiniClipOriginalData) next).getClipUUID(), customSlotInfo.getMaterialID()));
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) next;
            if (infiniClipOriginalData != null) {
                materialPath = infiniClipOriginalData.getOriginResourcePath();
                if (materialPath == null || materialPath.length() == 0) {
                    materialPath = infiniClipOriginalData.getDraftDirFilePath();
                }
            } else {
                materialPath = customSlotInfo.getMaterialPath();
            }
        }
        int fileType = VEUtils.getFileType(materialPath);
        if (fileType != VEUtils.AVFileType.type_AudioVideo.getValue() && fileType != VEUtils.AVFileType.type_Video.getValue()) {
            return TuplesKt.to(InfiniResourceMode.IMAGE, materialPath);
        }
        return TuplesKt.to(InfiniResourceMode.VIDEO, materialPath);
    }

    public CKTemplateBaseCustomInfoProvider(LifecycleOwner lifecycleOwner, CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = creationData;
        this.LIZJ = new LruCache<>(5);
        this.LIZLLL = new LruCache<>(5);
        this.LJ = new LruCache<>(5);
    }
}
