package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0XAQ;
import X.C0XBT;
import X.C527540Kfl;
import X.C527860KgH;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuPendantActivityAB;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuExtraStruct;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuLogoStruct;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuPlatformConfig;
import com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.IConLoader;
import com.ss.android.ugc.aweme.feed.danmaku.utils.ActivityDanmakuUtils;
import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IConLoader {
    public static final IConLoader LIZJ = new IConLoader();
    public final HashMap<String, Bitmap> LIZ = new HashMap<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));

    public final C0XBT LIZ(final C0XAQ data, List<Integer> validStickerIds) {
        Integer stickerId;
        DanmakuExtraStruct extra;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(validStickerIds, "validStickerIds");
        if (data.LIZJ.getDanmakuPreLogo() != null) {
            return new C0XBT(data, this) { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.IConLoader$leftStickerLoad$1
                public final DanmakuLogoStruct LIZ;
                public final /* synthetic */ IConLoader LIZIZ;

                @Override // X.C0XBT
                public final float LIZIZ() {
                    float width;
                    DanmakuLogoStruct danmakuLogoStruct = this.LIZ;
                    float height = 1.0f;
                    if (danmakuLogoStruct != null) {
                        width = danmakuLogoStruct.getWidth();
                    } else {
                        width = 1.0f;
                    }
                    DanmakuLogoStruct danmakuLogoStruct2 = this.LIZ;
                    if (danmakuLogoStruct2 != null) {
                        height = danmakuLogoStruct2.getHeight();
                    }
                    return width / height;
                }

                @Override // X.InterfaceC532020Kmz
                public final Object LIZ(Continuation<? super Bitmap> continuation) {
                    List<String> url;
                    String str;
                    Uri uri;
                    DanmakuLogoStruct danmakuLogoStruct = this.LIZ;
                    if (danmakuLogoStruct != null && (url = danmakuLogoStruct.getUrl()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) url)) != null && (uri = Uri.parse(str)) != null) {
                        IConLoader iConLoader = this.LIZIZ;
                        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                        iConLoader.LIZIZ(uri, false, new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.IConLoader$leftStickerLoad$1$load$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                                Bitmap it = bitmap;
                                Intrinsics.checkNotNullParameter(it, "it");
                                Continuation<Bitmap> continuation2 = safeContinuation;
                                Result.m1866constructorimpl(it);
                                continuation2.resumeWith(it);
                                return Unit.INSTANCE;
                            }
                        }, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.IConLoader$leftStickerLoad$1$load$2$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                Continuation<Bitmap> continuation2 = safeContinuation;
                                Result.m1866constructorimpl(null);
                                continuation2.resumeWith(null);
                                return Unit.INSTANCE;
                            }
                        });
                        Object orThrow = safeContinuation.getOrThrow();
                        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(continuation);
                        }
                        return orThrow;
                    }
                    return null;
                }

                {
                    this.LIZIZ = this;
                    this.LIZ = data.LIZJ.getDanmakuPreLogo();
                }
            };
        }
        DanmakuExtraStruct extra2 = data.LIZJ.getExtra();
        if (extra2 != null) {
            stickerId = extra2.getStickerId();
        } else {
            stickerId = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(validStickerIds, stickerId) || (extra = data.LIZJ.getExtra()) == null || extra.getStickerMaterialId() == null || !DanmakuPendantActivityAB.LIZ()) {
            return null;
        }
        return new C0XBT() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.IConLoader$leftStickerLoad$2
            @Override // X.C0XBT
            public final float LIZIZ() {
                Integer stickerId2;
                Integer stickerMaterialId;
                Map<String, C527860KgH> mapLJJLJ;
                C527860KgH c527860KgH;
                List<C527540Kfl> listLIZJ;
                DanmakuExtraStruct extra3 = data.LIZJ.getExtra();
                if (extra3 != null && (stickerId2 = extra3.getStickerId()) != null) {
                    int iIntValue = stickerId2.intValue();
                    DanmakuExtraStruct extra4 = data.LIZJ.getExtra();
                    if (extra4 != null && (stickerMaterialId = extra4.getStickerMaterialId()) != null) {
                        int iIntValue2 = stickerMaterialId.intValue();
                        ActivityDanmakuUtils activityDanmakuUtils = ActivityDanmakuUtils.LIZ;
                        DanmakuPlatformConfig danmakuPlatformConfig = ActivityDanmakuUtils.LIZLLL;
                        Object obj = null;
                        if (danmakuPlatformConfig != null && (mapLJJLJ = danmakuPlatformConfig.LJJLJ()) != null && (c527860KgH = mapLJJLJ.get(String.valueOf(iIntValue))) != null && (listLIZJ = c527860KgH.LIZJ()) != null) {
                            Iterator<T> it = listLIZJ.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (((C527540Kfl) next).LIZ() == iIntValue2) {
                                    obj = next;
                                    break;
                                }
                            }
                            C527540Kfl c527540Kfl = (C527540Kfl) obj;
                            if (c527540Kfl != null) {
                                return c527540Kfl.LIZJ();
                            }
                            return 1.0f;
                        }
                        return 1.0f;
                    }
                    return 1.0f;
                }
                return 1.0f;
            }

            @Override // X.InterfaceC532020Kmz
            public final Object LIZ(Continuation<? super Bitmap> continuation) {
                Integer stickerId2;
                Integer stickerMaterialId;
                Map<String, C527860KgH> mapLJJLJ;
                C527860KgH c527860KgH;
                List<C527540Kfl> listLIZJ;
                Object next;
                Uri uriFromFile;
                DanmakuExtraStruct extra3 = data.LIZJ.getExtra();
                if (extra3 != null && (stickerId2 = extra3.getStickerId()) != null) {
                    int iIntValue = stickerId2.intValue();
                    DanmakuExtraStruct extra4 = data.LIZJ.getExtra();
                    if (extra4 != null && (stickerMaterialId = extra4.getStickerMaterialId()) != null) {
                        int iIntValue2 = stickerMaterialId.intValue();
                        ActivityDanmakuUtils activityDanmakuUtils = ActivityDanmakuUtils.LIZ;
                        DanmakuPlatformConfig danmakuPlatformConfig = ActivityDanmakuUtils.LIZLLL;
                        if (danmakuPlatformConfig != null && (mapLJJLJ = danmakuPlatformConfig.LJJLJ()) != null && (c527860KgH = mapLJJLJ.get(String.valueOf(iIntValue))) != null && (listLIZJ = c527860KgH.LIZJ()) != null) {
                            Iterator<T> it = listLIZJ.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (((C527540Kfl) next).LIZ() == iIntValue2) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C527540Kfl c527540Kfl = (C527540Kfl) next;
                            if (c527540Kfl != null) {
                                String strLIZIZ = c527540Kfl.LIZIZ();
                                ResourceManager.LIZIZ.getClass();
                                File fileLIZ = ResourceManager.LIZ(strLIZIZ);
                                if (fileLIZ != null) {
                                    uriFromFile = Uri.fromFile(new File(fileLIZ, "image.png"));
                                } else {
                                    uriFromFile = Uri.parse(strLIZIZ);
                                }
                                ActivityDanmakuUtils activityDanmakuUtils2 = ActivityDanmakuUtils.LIZ;
                                String activityId = String.valueOf(iIntValue);
                                Intrinsics.checkNotNullParameter(activityId, "activityId");
                                Set<String> set = ActivityDanmakuUtils.LIZJ;
                                if (strLIZIZ != null && set.add(strLIZIZ)) {
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_pendant_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("is_from_url", ProfileManager.VERSION), TuplesKt.to("pendant_url", strLIZIZ), TuplesKt.to("activity_id", activityId)), "com.ss.android.ugc.aweme.feed.danmaku.utils.ActivityDanmakuUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.ActivityDanmakuUtils", "logPendantShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                                }
                                IConLoader iConLoader = this;
                                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                                iConLoader.LIZIZ(uriFromFile, false, new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.IConLoader$leftStickerLoad$2$load$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                                        Bitmap it2 = bitmap;
                                        Intrinsics.checkNotNullParameter(it2, "it");
                                        Continuation<Bitmap> continuation2 = safeContinuation;
                                        Result.m1866constructorimpl(it2);
                                        continuation2.resumeWith(it2);
                                        return Unit.INSTANCE;
                                    }
                                }, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.IConLoader$leftStickerLoad$2$load$2$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        Continuation<Bitmap> continuation2 = safeContinuation;
                                        Result.m1866constructorimpl(null);
                                        continuation2.resumeWith(null);
                                        return Unit.INSTANCE;
                                    }
                                });
                                Object orThrow = safeContinuation.getOrThrow();
                                if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    DebugProbesKt.probeCoroutineSuspended(continuation);
                                }
                                return orThrow;
                            }
                        }
                    }
                }
                return null;
            }
        };
    }

    public final void LIZIZ(final Uri uri, boolean z, final Function1<? super Bitmap, Unit> function1, final Function0<Unit> function0) {
        if (uri == null) {
            function0.invoke();
            return;
        }
        Bitmap bitmap = this.LIZ.get(uri.toString());
        if (bitmap != null && (!bitmap.isRecycled())) {
            function1.invoke(bitmap);
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
        if (z) {
            lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLIZJ.transform((ITransform) this.LIZIZ.getValue());
        }
        lightenImageRequestBuilderLIZJ.loadBitmap(new ImageLoadListener() { // from class: X.08Yz
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
                function0.invoke();
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                function0.invoke();
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C08ED.LIZ(1, string);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap2) {
                C1275970jCS.LIZ(bitmap2);
                if (bitmap2 != null) {
                    IConLoader iConLoader = this.a;
                    Uri uri2 = uri;
                    Function1<Bitmap, Unit> function12 = function1;
                    iConLoader.LIZ.put(uri2.toString(), bitmap2);
                    function12.invoke(bitmap2);
                    String string = uri2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    C08ED.LIZ(0, string);
                    return;
                }
                Function0<Unit> function02 = function0;
                Uri uri3 = uri;
                function02.invoke();
                String string2 = uri3.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                C08ED.LIZ(1, string2);
            }
        });
    }
}
