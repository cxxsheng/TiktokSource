package com.ss.android.ugc.effectmanager.knadapt;

import X.C0G3E;
import X.C2316561FfH;
import X.InterfaceC2315761Fdz;
import X.InterfaceC2317111FgA;
import com.ss.android.ugc.effectmanager.effect.DataExchangeUtil;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IDownloadProviderEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IDownloadProviderEffectProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectListResponseListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryInfoListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchHotEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchProviderEffect;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchResourceListener;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.IQueryCustomizedEffectsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IRewardEffectsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IScanQRCodeListener;
import com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListenerV2;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.CustomizedEffectsResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.effect.model.FetchHotEffectResponse;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.QueryRewardEffectsResponse;
import com.ss.android.ugc.effectmanager.effect.model.ResourceListModel;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectResponse;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.SearchEffectResponseV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ListenerAdaptExtKt {
    public static final IEffectPlatformBaseListener<EffectChannelResponse> toKNListener(final IFetchEffectChannelListener iFetchEffectChannelListener, C2316561FfH c2316561FfH) {
        if (iFetchEffectChannelListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<EffectChannelResponse>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.2
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(EffectChannelResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iFetchEffectChannelListener.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(EffectChannelResponse effectChannelResponse, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iFetchEffectChannelListener.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final IEffectPlatformBaseListener<Boolean> toKNListener(final ICheckChannelListener iCheckChannelListener) {
        if (iCheckChannelListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<Boolean>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.5
            public void onSuccess(boolean z) {
                iCheckChannelListener.checkChannelSuccess(z);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public /* bridge */ /* synthetic */ void onSuccess(Boolean bool) {
                onSuccess(bool.booleanValue());
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(Boolean bool, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iCheckChannelListener.checkChannelFailed(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final IEffectPlatformBaseListener<QueryRewardEffectsResponse> toKNListener(final IRewardEffectsListener iRewardEffectsListener) {
        if (iRewardEffectsListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<QueryRewardEffectsResponse>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.6
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(QueryRewardEffectsResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iRewardEffectsListener.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(QueryRewardEffectsResponse queryRewardEffectsResponse, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iRewardEffectsListener.onFailed(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final InterfaceC2317111FgA toKNListener(final IUpdateTagListener iUpdateTagListener) {
        if (iUpdateTagListener == null) {
            return null;
        }
        return new InterfaceC2317111FgA() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.10
            @Override // X.InterfaceC2317111FgA
            public void onFinally() {
                iUpdateTagListener.onFinally();
            }
        };
    }

    public static final IEffectPlatformBaseListener<Boolean> toKNListener(final IIsTagNeedUpdatedListener iIsTagNeedUpdatedListener) {
        if (iIsTagNeedUpdatedListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<Boolean>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.11
            public void onSuccess(boolean z) {
                if (z) {
                    iIsTagNeedUpdatedListener.onTagNeedUpdate();
                } else {
                    iIsTagNeedUpdatedListener.onTagNeedNotUpdate();
                }
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public /* bridge */ /* synthetic */ void onSuccess(Boolean bool) {
                onSuccess(bool.booleanValue());
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(Boolean bool, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iIsTagNeedUpdatedListener.onTagNeedNotUpdate();
            }
        };
    }

    public static final IEffectPlatformBaseListener<ProviderEffectModel> toKNListener(final IFetchProviderEffect iFetchProviderEffect) {
        if (iFetchProviderEffect == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<ProviderEffectModel>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.12
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(ProviderEffectModel response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iFetchProviderEffect.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(ProviderEffectModel providerEffectModel, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iFetchProviderEffect.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final C0G3E toKNListener(final IDownloadProviderEffectListener iDownloadProviderEffectListener) {
        if (iDownloadProviderEffectListener == null) {
            return null;
        }
        return new C0G3E() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.13
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(ProviderEffect response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iDownloadProviderEffectListener.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(ProviderEffect providerEffect, ExceptionResult exception) {
                ProviderEffect providerEffectWrap;
                Intrinsics.checkNotNullParameter(exception, "exception");
                IDownloadProviderEffectListener iDownloadProviderEffectListener2 = iDownloadProviderEffectListener;
                if (providerEffect == null) {
                    providerEffectWrap = null;
                } else {
                    providerEffectWrap = DataExchangeUtil.INSTANCE.wrap(providerEffect);
                }
                iDownloadProviderEffectListener2.onFail(providerEffectWrap, ListenerAdaptExtKt.toOldExceptionResult(exception));
            }

            @Override // X.C0G3E
            public void onProgress(ProviderEffect providerEffect, int i, long j) {
                ProviderEffect providerEffectWrap;
                IDownloadProviderEffectListener iDownloadProviderEffectListener2 = iDownloadProviderEffectListener;
                if (iDownloadProviderEffectListener2 instanceof IDownloadProviderEffectProgressListener) {
                    IDownloadProviderEffectProgressListener iDownloadProviderEffectProgressListener = (IDownloadProviderEffectProgressListener) iDownloadProviderEffectListener2;
                    if (providerEffect == null) {
                        providerEffectWrap = null;
                    } else {
                        providerEffectWrap = DataExchangeUtil.INSTANCE.wrap(providerEffect);
                    }
                    iDownloadProviderEffectProgressListener.onProgress(providerEffectWrap, i, j);
                }
            }
        };
    }

    public static final IEffectPlatformBaseListener<CategoryPageModel> toKNListener(final IFetchCategoryEffectListener iFetchCategoryEffectListener, C2316561FfH c2316561FfH) {
        if (iFetchCategoryEffectListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<CategoryPageModel>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.14
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(CategoryPageModel response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iFetchCategoryEffectListener.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(CategoryPageModel categoryPageModel, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iFetchCategoryEffectListener.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final IEffectPlatformBaseListener<PanelInfoModel> toKNListener(final IFetchPanelInfoListener iFetchPanelInfoListener, C2316561FfH c2316561FfH) {
        if (iFetchPanelInfoListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<PanelInfoModel>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.15
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(PanelInfoModel response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iFetchPanelInfoListener.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(PanelInfoModel panelInfoModel, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iFetchPanelInfoListener.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final IEffectPlatformBaseListener<CategoryInfoModelList> toKNListener(final IFetchCategoryInfoListener iFetchCategoryInfoListener, C2316561FfH c2316561FfH) {
        if (iFetchCategoryInfoListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<CategoryInfoModelList>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.16
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(CategoryInfoModelList response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iFetchCategoryInfoListener.onSuccess(response);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(CategoryInfoModelList categoryInfoModelList, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iFetchCategoryInfoListener.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final IEffectPlatformBaseListener<EffectListResponse> toKNListener(final IEffectListResponseListener iEffectListResponseListener) {
        if (iEffectListResponseListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<EffectListResponse>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.19
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(EffectListResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iEffectListResponseListener.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(EffectListResponse effectListResponse, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iEffectListResponseListener.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final IEffectPlatformBaseListener<FetchHotEffectResponse> toKNListener(final IFetchHotEffectListener iFetchHotEffectListener) {
        if (iFetchHotEffectListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<FetchHotEffectResponse>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.20
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(FetchHotEffectResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iFetchHotEffectListener.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(FetchHotEffectResponse fetchHotEffectResponse, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iFetchHotEffectListener.onFailed(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final IEffectPlatformBaseListener<ResourceListModel> toKNListener(final IFetchResourceListener iFetchResourceListener) {
        if (iFetchResourceListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<ResourceListModel>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.21
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(ResourceListModel response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iFetchResourceListener.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(ResourceListModel resourceListModel, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iFetchResourceListener.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final IEffectPlatformBaseListener<Effect> toKNListener(final IScanQRCodeListener iScanQRCodeListener) {
        if (iScanQRCodeListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<Effect>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.22
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(Effect response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iScanQRCodeListener.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(Effect effect, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iScanQRCodeListener.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final IEffectPlatformBaseListener<SearchEffectResponse> toKNListener(final ISearchEffectListener iSearchEffectListener) {
        if (iSearchEffectListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<SearchEffectResponse>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.7
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(SearchEffectResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iSearchEffectListener.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(SearchEffectResponse searchEffectResponse, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iSearchEffectListener.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final IEffectPlatformBaseListener<FetchFavoriteListResponse> toKNListener(final IFetchFavoriteList iFetchFavoriteList) {
        if (iFetchFavoriteList == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<FetchFavoriteListResponse>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.18
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(FetchFavoriteListResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iFetchFavoriteList.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(FetchFavoriteListResponse fetchFavoriteListResponse, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iFetchFavoriteList.onFailed(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final com.ss.android.ugc.effectmanager.common.task.ExceptionResult toOldExceptionResult(ExceptionResult exceptionResult) {
        Intrinsics.checkNotNullParameter(exceptionResult, "<this>");
        com.ss.android.ugc.effectmanager.common.task.ExceptionResult exceptionResult2 = new com.ss.android.ugc.effectmanager.common.task.ExceptionResult(exceptionResult.LIZ, exceptionResult.LIZLLL);
        exceptionResult2.setMsg(exceptionResult.LIZIZ);
        exceptionResult2.setLogId(exceptionResult.LIZJ);
        return exceptionResult2;
    }

    public static final IEffectPlatformBaseListener<EffectListResponse> toKNListener(final IFetchEffectListByIdsListener iFetchEffectListByIdsListener) {
        if (iFetchEffectListByIdsListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<EffectListResponse>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.4
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(EffectListResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iFetchEffectListByIdsListener.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(EffectListResponse effectListResponse, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iFetchEffectListByIdsListener.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final IEffectPlatformBaseListener<SearchEffectResponseV2> toKNListener(final ISearchEffectListenerV2 iSearchEffectListenerV2) {
        if (iSearchEffectListenerV2 == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<SearchEffectResponseV2>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.8
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(SearchEffectResponseV2 response) {
                SearchEffectModel searchEffectModelWrap;
                Intrinsics.checkNotNullParameter(response, "response");
                com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2 searchEffectResponseV2 = new com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2();
                SearchEffectModel data = response.getData();
                if (data == null) {
                    searchEffectModelWrap = null;
                } else {
                    searchEffectModelWrap = DataExchangeUtil.INSTANCE.wrap(data);
                }
                searchEffectResponseV2.setData(searchEffectModelWrap);
                searchEffectResponseV2.setStatus_code(response.getStatus_code());
                searchEffectResponseV2.setMessage(response.getMessage());
                iSearchEffectListenerV2.onSuccess(searchEffectResponseV2);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(SearchEffectResponseV2 searchEffectResponseV2, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iSearchEffectListenerV2.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final InterfaceC2315761Fdz toKNListener(final IFetchEffectListener iFetchEffectListener) {
        if (iFetchEffectListener == null) {
            return null;
        }
        return new InterfaceC2315761Fdz() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.1
            public Effect oldEffect;

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(Effect effect) {
                Effect effectWrap;
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (effect == null) {
                    effectWrap = null;
                } else {
                    effectWrap = DataExchangeUtil.INSTANCE.wrap(effect);
                }
                iFetchEffectListener2.onSuccess(effectWrap);
            }

            @Override // X.InterfaceC2315761Fdz
            public void onStart(Effect effect) {
                Effect effectWrap;
                if (this.oldEffect == null) {
                    if (effect == null) {
                        effectWrap = null;
                    } else {
                        effectWrap = DataExchangeUtil.INSTANCE.wrap(effect);
                    }
                    this.oldEffect = effectWrap;
                }
                iFetchEffectListener.onStart(this.oldEffect);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(Effect effect, ExceptionResult exception) {
                Effect effectWrap;
                Intrinsics.checkNotNullParameter(exception, "exception");
                Effect effectWrap2 = null;
                if (this.oldEffect == null) {
                    if (effect == null) {
                        effectWrap = null;
                    } else {
                        effectWrap = DataExchangeUtil.INSTANCE.wrap(effect);
                    }
                    this.oldEffect = effectWrap;
                }
                com.ss.android.ugc.effectmanager.common.task.ExceptionResult oldExceptionResult = ListenerAdaptExtKt.toOldExceptionResult(exception);
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (effect != null) {
                    effectWrap2 = DataExchangeUtil.INSTANCE.wrap(effect);
                }
                iFetchEffectListener2.onFail(effectWrap2, oldExceptionResult);
            }

            @Override // X.InterfaceC2315761Fdz
            public void onProgress(Effect effect, int i, long j) {
                Effect effectWrap;
                if (this.oldEffect == null) {
                    if (effect == null) {
                        effectWrap = null;
                    } else {
                        effectWrap = DataExchangeUtil.INSTANCE.wrap(effect);
                    }
                    this.oldEffect = effectWrap;
                }
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 instanceof IEffectDownloadProgressListener) {
                    ((IEffectDownloadProgressListener) iFetchEffectListener2).onProgress(this.oldEffect, i, j);
                }
            }
        };
    }

    public static final IEffectPlatformBaseListener<CustomizedEffectsResponse> toKNListener(final IQueryCustomizedEffectsListener iQueryCustomizedEffectsListener) {
        if (iQueryCustomizedEffectsListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<CustomizedEffectsResponse>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.9
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(CustomizedEffectsResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iQueryCustomizedEffectsListener.onSuccess(DataExchangeUtil.INSTANCE.wrap(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(CustomizedEffectsResponse customizedEffectsResponse, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iQueryCustomizedEffectsListener.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final IEffectPlatformBaseListener<List<String>> toKNListener(final IModFavoriteList iModFavoriteList) {
        if (iModFavoriteList == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<List<? extends String>>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.17
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends String> list) {
                onSuccess2((List<String>) list);
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(List<String> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iModFavoriteList.onSuccess(response);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public /* bridge */ /* synthetic */ void onFail(List<? extends String> list, ExceptionResult exceptionResult) {
                onFail2((List<String>) list, exceptionResult);
            }

            /* renamed from: onFail, reason: avoid collision after fix types in other method */
            public void onFail2(List<String> list, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iModFavoriteList.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }

    public static final IEffectPlatformBaseListener<List<Effect>> toKNListener(final IFetchEffectListListener iFetchEffectListListener) {
        if (iFetchEffectListListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<List<? extends Effect>>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt.toKNListener.3
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(List<? extends Effect> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iFetchEffectListListener.onSuccess(DataExchangeUtil.INSTANCE.wrapAll(response));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(List<? extends Effect> list, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iFetchEffectListListener.onFail(ListenerAdaptExtKt.toOldExceptionResult(exception));
            }
        };
    }
}
