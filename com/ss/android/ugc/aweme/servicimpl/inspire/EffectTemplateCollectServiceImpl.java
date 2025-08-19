package com.ss.android.ugc.aweme.servicimpl.inspire;

import X.C0G9Z;
import X.C0GU1;
import X.C2268221DjV;
import X.C422980GbV;
import X.C423120Gbj;
import X.C424380Gdl;
import Y.AConsumerS97S0100000_9;
import com.bytedance.ies.ckresource_combined_impl.CKResource;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateUpdateFavoriteData;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings;
import com.ss.android.ugc.aweme.inspire.model.CollectScene;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.InspireListResponse;
import com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService;
import com.ss.android.ugc.aweme.setting.InspirationTabAllMaterialsSupportCollection;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelName;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticRequestId;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EffectTemplateCollectServiceImpl implements C0G9Z {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(525));

    @Override // X.C0G9Z
    public final String getEditGenericEffectPanelName() {
        return (String) EditGenericEffectPanelName.LIZ.getValue();
    }

    @Override // X.C0G9Z
    public final void collectPixelPlasticTemplate(String templateId, int i, boolean z, final Function1<? super C423120Gbj, Unit> onSuccess, final Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (InspirationTabAllMaterialsSupportCollection.getEnable()) {
            if (i != GenericTemplateType.PixelPlastic.getIndex() && i != GenericTemplateType.PixelImageTemplate.getIndex()) {
                onError.invoke(new Throwable("Unsupported template type!"));
                return;
            }
        } else if (i != GenericTemplateType.PixelPlastic.getIndex()) {
            onError.invoke(new Throwable("Unsupported template type!"));
            return;
        }
        PixelPlasticRequestId pixelPlasticRequestId = new PixelPlasticRequestId(templateId, Long.valueOf(i));
        String str = (String) EditGenericEffectPanelName.LIZ.getValue();
        String json = GsonUtil.toJson(CollectionsKt__CollectionsJVMKt.listOf(pixelPlasticRequestId));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C422980GbV c422980GbV = new C422980GbV(z ? 1 : 0, json, str, C2268221DjV.LIZ().LJLJJL().LJIILL());
        CKResource cKResource = CKResource.LJIIIIZZ;
        IEffectPlatformBaseListener<CKTemplateUpdateFavoriteData> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<CKTemplateUpdateFavoriteData>() { // from class: X.0GbN
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CKTemplateUpdateFavoriteData response) {
                Intrinsics.checkNotNullParameter(response, "response");
                onSuccess.invoke(new C423120Gbj(0, null, null, null));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CKTemplateUpdateFavoriteData cKTemplateUpdateFavoriteData, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                onError.invoke(new Throwable());
            }
        };
        cKResource.getClass();
        CKResource.LIZLLL(c422980GbV, null, iEffectPlatformBaseListener);
    }

    @Override // X.C0G9Z
    public final Disposable collectTemplate(long j, int i, boolean z, Function1<? super C423120Gbj, Unit> onSuccess, final Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Disposable disposableSubscribe = ((IToolsTemplateService) this.LIZ.getValue()).collectTemplate(j, i, z ? 1 : 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9((Function1) onSuccess, 472), 45), new AConsumerS97S0100000_9((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.inspire.EffectTemplateCollectServiceImpl.collectTemplate.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function1 = onError;
                Intrinsics.checkNotNull(th2);
                function1.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 45));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // X.C0G9Z
    public final void collectEffect(C0GU1 effectPlatform, String panel, List<String> favoriteIds, boolean z, final Function1<? super List<String>, Unit> onSuccess, final Function1<? super com.ss.android.ugc.effectmanager.common.task.ExceptionResult, Unit> onError) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(favoriteIds, "favoriteIds");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        effectPlatform.LJIIIZ(new IModFavoriteList() { // from class: X.0G3H
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList
            public final void onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult exceptionResult) {
                onError.invoke(exceptionResult);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<String> list) {
                if (list != null) {
                    onSuccess.invoke(list);
                } else {
                    onError.invoke(null);
                }
            }
        }, panel, favoriteIds, z);
    }

    @Override // X.C0G9Z
    public final Object getCollectedList(long j, int i, CollectScene collectScene, String str, String str2, String str3, Continuation<? super InspireListResponse> continuation) {
        InspireRequestApi.Companion companion = InspireRequestApi.LIZ;
        C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ == null) {
            c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ;
        }
        return companion.LIZLLL(new InspireCategory("", c424380GdlLIZ.LIZJ() + collectScene.getValue()), str, j, i, collectScene.getValue(), str2, str3, continuation);
    }
}
