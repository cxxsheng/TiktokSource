package com.ss.android.ugc.dynamic.preload;

import X.C0GU1;
import X.C1389820mA5;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2317371Fga;
import X.InterfaceC1389850mA8;
import Y.AConsumerS99S0100000_12;
import android.app.Application;
import android.net.Uri;
import com.bef.effectsdk.BuildConfig;
import com.bytedance.ies.bullet.service.base.IPreLoadService;
import com.bytedance.ies.bullet.service.base.PreloadConfig;
import com.bytedance.ies.bullet.service.base.PreloadImageConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.dynamic.cklynx.nle.GlobalEffectCache;
import com.ss.android.ugc.dynamic.network.api.PreloadImageApi;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ResourcePreloader {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        String queryParameter = Uri.parse(schema).getQueryParameter("dynamic_activity_id");
        if (queryParameter == null) {
            return;
        }
        String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        PreloadImageApi.Api api = (PreloadImageApi.Api) PreloadImageApi.LIZ.getValue();
        Intrinsics.checkNotNull(strLIZIZ);
        Application application = C2317371Fga.LIZ;
        api.preload(queryParameter, strLIZIZ, BuildConfig.VERSION_NAME, 1).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS63S1000000_12(queryParameter, 181), 112), new AConsumerS99S0100000_12((Function1) new ALambdaS63S1000000_12(queryParameter, 182), 112));
    }

    public static void LIZ(PreloadImageApi.Resource resource, String str) {
        List<PreloadImageApi.ResourceItem> imageList;
        if (resource == null) {
            return;
        }
        if (str != null && (imageList = resource.getImageList()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = imageList.iterator();
            while (it.hasNext()) {
                String resourceId = ((PreloadImageApi.ResourceItem) it.next()).getResourceId();
                if (resourceId != null) {
                    arrayList.add(resourceId);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(str2);
                arrayList2.add(StringBuilderCache.release(sb));
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(new PreloadImageConfig((String) it3.next(), 3, true, true));
            }
            IPreLoadService iPreLoadService = (IPreLoadService) StandardServiceManager.INSTANCE.get(IPreLoadService.class);
            if (iPreLoadService != null) {
                IPreLoadService.DefaultImpls.preload$default(iPreLoadService, new PreloadConfig(null, arrayList3, null, null, null), null, null, 6, null);
            }
        }
        List<PreloadImageApi.ResourceItem> effectList = resource.getEffectList();
        if (effectList != null) {
            ArrayList arrayList4 = new ArrayList();
            Iterator<T> it4 = effectList.iterator();
            while (it4.hasNext()) {
                String resourceId2 = ((PreloadImageApi.ResourceItem) it4.next()).getResourceId();
                if (resourceId2 != null) {
                    arrayList4.add(resourceId2);
                }
            }
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
            C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, AFLambdaS387S0000000_29.get$arr$(412));
            Iterator it5 = arrayList4.iterator();
            while (it5.hasNext()) {
                final String str3 = (String) it5.next();
                C2268221DjV.LIZ().LJIILLIIL().getEffectService().stickerFetcher(c0gu1LIZIZ).fetchEffect(str3, "", new IEffectDownloadProgressListener() { // from class: X.0Ks0
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                    public final void onProgress(Effect effect, int i, long j) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        Effect effect2 = effect;
                        if (effect2 != null) {
                            GlobalEffectCache.LIZ(effect2, str3);
                        }
                    }
                });
            }
        }
        List<PreloadImageApi.ResourceItem> templateList = resource.getTemplateList();
        if (templateList != null) {
            ArrayList arrayList5 = new ArrayList();
            Iterator<T> it6 = templateList.iterator();
            while (it6.hasNext()) {
                String resourceId3 = ((PreloadImageApi.ResourceItem) it6.next()).getResourceId();
                if (resourceId3 != null) {
                    arrayList5.add(resourceId3);
                }
            }
            Iterator it7 = arrayList5.iterator();
            while (it7.hasNext()) {
                String str4 = (String) it7.next();
                Application applicationLIZIZ2 = C2268221DjV.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ2, "getApplication(...)");
                C1389820mA5.LIZ(str4, false, applicationLIZIZ2, new InterfaceC1389850mA8() { // from class: X.0Ks1
                    @Override // X.InterfaceC1389850mA8
                    public final void LIZ(C1388330m7g model, boolean z) {
                        Intrinsics.checkNotNullParameter(model, "model");
                    }

                    @Override // X.InterfaceC1389850mA8
                    public final void onCancel() {
                    }

                    @Override // X.InterfaceC1389850mA8
                    public final void onError(int i, String message) {
                        Intrinsics.checkNotNullParameter(message, "message");
                    }

                    @Override // X.InterfaceC1389850mA8
                    public final void onProgress(float f) {
                    }
                });
            }
        }
        List<PreloadImageApi.ResourceItem> audioList = resource.getAudioList();
        if (audioList != null) {
            ArrayList arrayList6 = new ArrayList();
            Iterator<T> it8 = audioList.iterator();
            while (it8.hasNext()) {
                String resourceId4 = ((PreloadImageApi.ResourceItem) it8.next()).getResourceId();
                if (resourceId4 != null) {
                    arrayList6.add(resourceId4);
                }
            }
        }
    }
}
