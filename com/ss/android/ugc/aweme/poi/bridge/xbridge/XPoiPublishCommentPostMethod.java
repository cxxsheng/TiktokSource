package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.AbstractC520460KMn;
import X.C0KLP;
import X.C0KN6;
import X.C0KPX;
import X.C520400KMh;
import X.C520490KMq;
import X.InterfaceC520450KMm;
import Y.AConsumerS99S0100000_12;
import Y.AOSubscribeS33S1000000_12;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentAsNoteExperiment;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.poi.POIModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS25S0500000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes5.dex */
public final class XPoiPublishCommentPostMethod extends AbstractC520460KMn implements StatefulMethod {
    public static final List<String> d = new ArrayList();

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    public final Context getContext() {
        ContextProviderFactory contextProviderFactory;
        Context context;
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null) {
            return context;
        }
        XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
        if (contextProviderFactory3 == null) {
            return null;
        }
        return (Context) contextProviderFactory3.provideInstance(Context.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, java.lang.String, kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r10v7 */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        String str;
        String str2;
        String str3;
        String str4;
        EditReportModel editReportModel;
        Map<String, String> publishTrackJson;
        InterfaceC520450KMm params = (InterfaceC520450KMm) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String strLIZ = C0KPX.LIZ(getContextProviderFactory());
        String str5 = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        String str6 = 0;
        Object obj = null;
        C520400KMh.LJIILJJIL(strLIZ, params, null, null, 28);
        Context context = getContext();
        if (context != 0 && (context instanceof FragmentActivity) && (context instanceof C0KLP)) {
            AVPublishInfo aVPublishInfoN = ((C0KLP) context).N();
            if (aVPublishInfoN == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("publishInfo is ");
                sb.append(context);
                String strRelease = StringBuilderCache.release(sb);
                C520400KMh.LJIILJJIL(strLIZ, params, null, strRelease, 16);
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, strRelease, null, 4, null);
                return;
            }
            ((ArrayList) d).add(aVPublishInfoN.getCreationId());
            Boolean useOpenCreation = params.getUseOpenCreation();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(useOpenCreation, bool) && !Intrinsics.areEqual(bool, params.getNoDefaultLanding())) {
                String strLIZ2 = C0KPX.LIZ(getContextProviderFactory());
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                BaseShortVideoContext videoContext = aVPublishInfoN.getVideoContext();
                if (videoContext != 0 && (videoContext instanceof Serializable)) {
                    Object obj2 = params.getLogParams().get("enter_from");
                    if (obj2 instanceof String) {
                        str = (String) obj2;
                    } else {
                        str = null;
                    }
                    if (((Boolean) PoiCommentAsNoteExperiment.LIZ.getValue()).booleanValue()) {
                        CreationModel creationModel = videoContext.getEditReportModel().getCreationModel();
                        if (creationModel == null) {
                            obj = null;
                            creationModel = new CreationModel(null, new LinkedHashMap(), null, null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null);
                            videoContext.getEditReportModel().setCreationModel(creationModel);
                        }
                        creationModel.getCreateAwemeParams().put("publish_way", ProfileManager.VERSION);
                        str6 = obj;
                    }
                    PublishModel publishModel = videoContext.getPublishModel();
                    if (publishModel != null) {
                        publishModel.setText(params.getRateContent());
                    }
                    POIModel pOIModel = new POIModel(str6, str6, str6, str6, str6, str6, str6, str6, str6, str6, str6, str6, str6, str6, str6, str6, str6, str6, 0L, str6, str6, str6, str6, str6, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), str6, str6);
                    Object obj3 = params.getLogParams().get("poi_id");
                    if (obj3 instanceof String) {
                        str2 = (String) obj3;
                    } else {
                        str2 = str6;
                    }
                    pOIModel.setSelectPoiId(str2);
                    Object obj4 = params.getLogParams().get("poi_name");
                    if (obj4 instanceof String) {
                        str3 = (String) obj4;
                    } else {
                        str3 = str6;
                    }
                    pOIModel.setSelectPoiName(str3);
                    pOIModel.setPoiRatingId(params.getRateId());
                    pOIModel.setPoiRatingGrade(Long.valueOf(params.getRateGrade().longValue()));
                    pOIModel.setPoiRatingDesc(params.getRateContent());
                    pOIModel.setPoiVideoType(1);
                    videoContext.setPOIModel(pOIModel);
                    EditReportModel editReportModel2 = videoContext.getEditReportModel();
                    if (editReportModel2 != null) {
                        if (str != null) {
                            str5 = str;
                        }
                        editReportModel2.setEnterFrom(str5);
                    }
                    EditContextModel editContextModel = videoContext.getEditContextModel();
                    if (editContextModel != null) {
                        editContextModel.setResetBizContext(Boolean.FALSE);
                    }
                    Object obj5 = params.getLogParams().get("comment_shoot_way");
                    if ((obj5 instanceof String) && (str4 = (String) obj5) != null && StringUtilsKt.isNonNullOrEmpty(str4) && (editReportModel = videoContext.getEditReportModel()) != null && (publishTrackJson = editReportModel.getPublishTrackJson()) != null) {
                        publishTrackJson.put("comment_shoot_way", str4);
                    }
                    IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, str6, 1, str6).publishService();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    Intent intent = new Intent();
                    intent.putExtra("args", (Serializable) videoContext);
                    intent.putExtra("new_comer_publish_story", false);
                    iAVPublishServicePublishService.quickPublish((FragmentActivity) context, intent, str);
                    C520400KMh.LJIILJJIL(strLIZ2, params, (C0KN6) XBridgeKTXKt.createXModel(C0KN6.class), str6, 24);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C0KN6.class), str6, 2, str6);
                    PoiServiceImpl.LLJJJJLIIL().LJLJL();
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("video context is ");
                sb2.append(videoContext);
                String strRelease2 = StringBuilderCache.release(sb2);
                C520400KMh.LJIILJJIL(strLIZ2, params, null, strRelease2, 16);
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, strRelease2, null, 4, null);
                return;
            }
            String challengeID = params.getChallengeID();
            if (challengeID != null) {
                Observable.create(new AOSubscribeS33S1000000_12(challengeID, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS25S0500000_12(this, (XPoiPublishCommentPostMethod) context, (Context) aVPublishInfoN, (AVPublishInfo) params, (InterfaceC520450KMm) callback, (CompletionBlock<C0KN6>) 6), 80), new AConsumerS99S0100000_12((Function1) new ALambdaS25S0500000_12(this, (XPoiPublishCommentPostMethod) context, (Context) aVPublishInfoN, (AVPublishInfo) params, (InterfaceC520450KMm) callback, (CompletionBlock<C0KN6>) 7), 80));
                return;
            } else {
                LIZJ(context, aVPublishInfoN, params, callback, null);
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ctx is ");
        sb3.append(context);
        C520400KMh.LJIILJJIL(strLIZ, params, null, StringBuilderCache.release(sb3), 16);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ctx is ");
        sb4.append(context);
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb4), null, 4, null);
    }

    public final void LIZJ(Context context, AVPublishInfo aVPublishInfo, InterfaceC520450KMm interfaceC520450KMm, CompletionBlock<C0KN6> completionBlock, String str) {
        String strLIZ = C0KPX.LIZ(getContextProviderFactory());
        if (strLIZ == null) {
            strLIZ = "";
        }
        Iterator<T> it = aVPublishInfo.getImageList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C520490KMq) next).LIZ) {
                if (next != null) {
                    C0KN6 c0kn6 = (C0KN6) XBridgeKTXKt.createXModel(C0KN6.class);
                    C520400KMh.LJIILJJIL(strLIZ, interfaceC520450KMm, c0kn6, null, 24);
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, c0kn6, null, 2, null);
                    return;
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new XPoiPublishCommentPostMethod$silentPublish$1(interfaceC520450KMm, context, strLIZ, completionBlock, aVPublishInfo, str, this, null), 3, null);
    }
}
