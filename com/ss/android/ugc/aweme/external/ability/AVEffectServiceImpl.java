package com.ss.android.ugc.aweme.external.ability;

import X.C0GU1;
import X.C0RQX;
import X.C1885950z4I;
import X.C2268221DjV;
import X.C3277018u;
import X.C431770Gpg;
import X.C685610Qo8;
import X.InterfaceC1885970z4K;
import Y.ACallableS2S1000000_9;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.aweme.external.ability.AbilityServiceImpl;
import com.ss.android.ugc.aweme.external.legacy.UrlType;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.effect.EffectService;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.shortvideo.config.UserInitCameraFacing;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS323S0300000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class AVEffectServiceImpl implements IAVEffectService {
    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService
    public final Effect findFirstEffectApplyForDuet(List<? extends Effect> list) {
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (C0RQX.LJIILJJIL((Effect) next)) {
                obj = next;
                break;
            }
        }
        return (Effect) obj;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService
    public final void preloadHintIconIfNeed(Effect effect) {
        String strLIZ;
        if (effect == null || (strLIZ = C431770Gpg.LIZ(effect)) == null || StringsKt__StringsKt.isBlank(strLIZ)) {
            return;
        }
        Task.callInBackground(new ACallableS2S1000000_9(strLIZ, 0));
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService
    public final void provideResourceFinder(IAVEffectService.IAVEffectReadyCallback<IAVEffectService.ResourceFinder> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS867S0100000_36(callback, (IAVEffectService.IAVEffectReadyCallback<C0GU1>) 239);
        internalTask.LIZ = new ALambdaS867S0100000_36(callback, (IAVEffectService.IAVEffectReadyCallback<C0GU1>) ReportExperiment.MASK_REPORT);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService
    public final int checkUrlValid(String str) throws UnsupportedEncodingException {
        String strDecode = URLDecoder.decode(str, Charsets.UTF_8.name());
        String[] strArr = C3277018u.LIZ;
        try {
            String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("tool_effect_network_allowlist", String[].class, strArr);
            if (strArr2 != null) {
                strArr = strArr2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.exp1.eff43", "gli", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (strArr.length == 0) {
            return UrlType.Undefined.getValue();
        }
        for (String str2 : strArr) {
            Intrinsics.checkNotNull(strDecode);
            if (!StringsKt__StringsKt.contains$default((CharSequence) strDecode, (CharSequence) str2, false, 2, (Object) null)) {
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ext.abi.ave1", "ispat1mat", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2).matcher(strDecode).find()) {
                }
            }
            return UrlType.Valid.getValue();
        }
        return UrlType.Illegal.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService
    public final Integer getCameraFacingWithEffect(Effect effect) {
        if (C0RQX.LJJIJIL(effect, "camera_front")) {
            return 1;
        }
        if (!C0RQX.LJIIL(effect) && !C0RQX.LJJIJIL(effect, "camera_back")) {
            AVExternalServiceImpl.LIZ().abTestService();
            if (effect != null && !C0RQX.LJIIL(effect) && (!C685610Qo8.LIZ)) {
                return 1;
            }
            if (UserInitCameraFacing.LIZ()) {
                return 0;
            }
            return Integer.valueOf(C2268221DjV.LIZ().LJIJJLI().getCameraPosition(1));
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService
    public final void fetchEffectModel(String[] requirements, IAVEffectService.IAVEffectReadyCallback<String[]> iAVEffectReadyCallback) {
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS575S0200000_50(requirements, (String[]) iAVEffectReadyCallback, (IAVEffectService.IAVEffectReadyCallback<String[]>) 35);
        internalTask.LIZ = new ALambdaS867S0100000_36(iAVEffectReadyCallback, (IAVEffectService.IAVEffectReadyCallback<C0GU1>) 238);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService
    public final void preloadEffectResource(Context context, final Effect effect, final ReuseMobParamModel reuseMobParamModel) {
        if (context != null && effect != null && reuseMobParamModel != null) {
            buildEffectPlatform(context, new IAVEffectService.IAVEffectReadyCallback<C0GU1>() { // from class: X.0KpP
                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.IAVEffectReadyCallback
                public final void finish(C0GU1 c0gu1) {
                    C0GU1 c0gu12 = c0gu1;
                    if (c0gu12 != null) {
                        boolean z = true;
                        reuseMobParamModel.setEffectReady(c0gu12.LJJIIJZLJL(effect, true, false));
                        Effect effect2 = effect;
                        if (effect2 == null || effect2.getEffectType() != 1) {
                            z = false;
                        }
                        if (z) {
                            c0gu12.LIZ(CollectionsKt__CollectionsJVMKt.listOf(effect.getEffectId()), null, new IFetchEffectListByIdsListener() { // from class: X.0JZ2
                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                                public final void onFail(ExceptionResult exceptionResult) {
                                }

                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                public final void onSuccess(EffectListResponse effectListResponse) {
                                    IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectFetchService().setChildrenEffectListResponse(effectListResponse);
                                }
                            });
                        } else {
                            if (C699860RQn.LJIIJJI(effect) || !StringUtilsKt.isNonNullOrEmpty(effect.getParentId())) {
                                return;
                            }
                            String parentId = effect.getParentId();
                            Intrinsics.checkNotNull(parentId);
                            c0gu12.LIZ(CollectionsKt__CollectionsJVMKt.listOf(parentId), null, new IFetchEffectListByIdsListener() { // from class: X.0JZ3
                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                                public final void onFail(ExceptionResult exceptionResult) {
                                }

                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                public final void onSuccess(EffectListResponse effectListResponse) {
                                    IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectFetchService().setChildrenEffectListResponse(effectListResponse);
                                }
                            });
                        }
                    }
                }
            }, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService
    public final void downloadEffectWithMusic(Effect targetEffect, C0GU1 effectPlatform, IFetchEffectListener iFetchEffectListener) {
        Intrinsics.checkNotNullParameter(targetEffect, "targetEffect");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        EffectService.getInstance().downloadEffectWithMusicBind(targetEffect, effectPlatform, iFetchEffectListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService
    public final void buildEffectPlatform(Context context, IAVEffectService.IAVEffectReadyCallback<C0GU1> callback, Function1<? super EffectPlatformBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS323S0300000_50((IAVEffectService.IAVEffectReadyCallback) callback, (IAVEffectService.IAVEffectReadyCallback<C0GU1>) context, (Context) function1, (Function1<? super EffectPlatformBuilder, Unit>) 8);
        internalTask.LIZ = new ALambdaS867S0100000_36(callback, (IAVEffectService.IAVEffectReadyCallback<C0GU1>) 237);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService
    public final void fetchEffectListResource(List<String> effectIds, Map<String, String> map, boolean z, C0GU1 effectPlatform, IFetchEffectListListener iFetchEffectListListener) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        effectPlatform.LIZJ(effectIds, z, map, iFetchEffectListListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService
    public final void fetchEffectResource(String effectId, boolean z, Map<String, String> map, C0GU1 effectPlatform, IFetchEffectListener iFetchEffectListener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        if (z) {
            EffectService.getInstance().fetchEffectWithMusicBind(effectPlatform, effectId, map, iFetchEffectListener);
        } else {
            effectPlatform.LJIIJJI(effectId, map, iFetchEffectListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService
    public final InterfaceC1885970z4K getVideoCoverBitmapCache(LifecycleOwner owner, String videoPath, int i, int i2, int i3, float f) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        TENativeLibsLoader.loadLibrary();
        return new C1885950z4I(owner, videoPath, i, i2, i3, f);
    }
}
