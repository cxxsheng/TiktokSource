package com.bytedance.xbridge.cn.gen;

import X.AbstractC522401tz;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.replay.setting.ReplaySdkExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayUploadExp;
import com.ss.android.ugc.aweme.services.HomeLaunchServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge3_Creator_on_feedback_success {
    public static IDLXBridgeMethod create() {
        return new AbstractC522401tz() { // from class: X.0KUP
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Object objCreateFailure;
                C0KUW c0kuw;
                String fileLocalUriPath;
                String feedbackId;
                String postId;
                InterfaceC522601u1 params = (InterfaceC522601u1) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                EventBusWrapper.post(params);
                if (ReplaySdkExp.LIZ()) {
                    Map<String, String> map = C0KUM.LIZ;
                    try {
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fee2.ReplayUploader2", "handleOnFeedbackSuccessJsb", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if ((ReplayUploadExp.LIZ() & 8) != 0 && ReplaySdkExp.LIZ()) {
                        if (Intrinsics.areEqual(params.getEventType(), "user_forum")) {
                            c0kuw = new C0KUW() { // from class: X.0KUQ
                                @Override // X.C0KUW
                                public final String getTypeName() {
                                    return "user_forum";
                                }
                            };
                        } else {
                            c0kuw = new C0KUW() { // from class: X.0KUU
                                @Override // X.C0KUW
                                public final String getTypeName() {
                                    return "feedback";
                                }
                            };
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("trigger", c0kuw.getTypeName());
                        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, "start");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "handleOnFeedbackSuccessJsb", "(Lcom/ss/android/ugc/aweme/feedback/AbsOnFeedbackSuccessMethodIDL$OnFeedbackSuccessParamModel;)V", "0");
                        if (Intrinsics.areEqual(c0kuw, new C0KUW() { // from class: X.0KUQ
                            @Override // X.C0KUW
                            public final String getTypeName() {
                                return "user_forum";
                            }
                        }) && ((postId = params.getPostId()) == null || postId.length() == 0)) {
                            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder2.appendParam("trigger", c0kuw.getTypeName());
                            eventMapBuilderNewBuilder2.appendParam(MiPushCommandMessage.KEY_REASON, "post_id_is_invalid");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "handleOnFeedbackSuccessJsb", "(Lcom/ss/android/ugc/aweme/feedback/AbsOnFeedbackSuccessMethodIDL$OnFeedbackSuccessParamModel;)V", "0");
                            C1240910iHu c1240910iHu = C1240910iHu.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Replay upload failed, post id: ");
                            sb.append(params.getPostId());
                            c1240910iHu.LIZ(StringBuilderCache.release(sb));
                        } else if (Intrinsics.areEqual(c0kuw, new C0KUW() { // from class: X.0KUU
                            @Override // X.C0KUW
                            public final String getTypeName() {
                                return "feedback";
                            }
                        }) && ((feedbackId = params.getFeedbackId()) == null || feedbackId.length() == 0)) {
                            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder3.appendParam("trigger", c0kuw.getTypeName());
                            eventMapBuilderNewBuilder3.appendParam(MiPushCommandMessage.KEY_REASON, "feedback_id_is_invalid");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "handleOnFeedbackSuccessJsb", "(Lcom/ss/android/ugc/aweme/feedback/AbsOnFeedbackSuccessMethodIDL$OnFeedbackSuccessParamModel;)V", "0");
                            C1240910iHu c1240910iHu2 = C1240910iHu.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Replay upload failed, feedback id: ");
                            sb2.append(params.getFeedbackId());
                            c1240910iHu2.LIZ(StringBuilderCache.release(sb2));
                        } else {
                            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                            ArrayList arrayList = new ArrayList();
                            List<InterfaceC522701u2> mediaFiles = params.getMediaFiles();
                            boolean z = mediaFiles != null ? !mediaFiles.isEmpty() : false;
                            List<InterfaceC522701u2> mediaFiles2 = params.getMediaFiles();
                            String str = "";
                            if (mediaFiles2 != null) {
                                int i = 0;
                                for (Object obj : mediaFiles2) {
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    InterfaceC522701u2 interfaceC522701u2 = (InterfaceC522701u2) obj;
                                    MediaModel mediaModelLIZLLL = C703580Rc1.LIZLLL(applicationContext, interfaceC522701u2.getLocalUri());
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("Replay upload, file: ");
                                    if (mediaModelLIZLLL == null) {
                                        fileLocalUriPath = null;
                                    } else {
                                        fileLocalUriPath = mediaModelLIZLLL.getFileLocalUriPath();
                                    }
                                    sb3.append(fileLocalUriPath);
                                    sb3.append(" local uri: ");
                                    sb3.append(interfaceC522701u2.getLocalUri());
                                    StringBuilderCache.release(sb3);
                                    if (mediaModelLIZLLL != null) {
                                        String fileLocalUriPath2 = mediaModelLIZLLL.getFileLocalUriPath();
                                        String[] strArr = C0IJX.LJ;
                                        if (C468590IJa.LIZ(fileLocalUriPath2)) {
                                            String fileLocalUriPath3 = mediaModelLIZLLL.getFileLocalUriPath();
                                            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath3, "getFileLocalUriPath(...)");
                                            String strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(fileLocalUriPath3, "/", (String) null, 2, (Object) null);
                                            String onlineUri = (String) ((LinkedHashMap) C0KUM.LIZ).get(interfaceC522701u2.getLocalUri());
                                            if (onlineUri == null) {
                                                onlineUri = interfaceC522701u2.getOnlineUri();
                                            }
                                            if (onlineUri == null) {
                                                onlineUri = "";
                                            }
                                            arrayList.add(new Pair(strSubstringAfterLast$default, onlineUri));
                                        }
                                    }
                                    i = i2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder4.appendParam("trigger", c0kuw.getTypeName());
                                eventMapBuilderNewBuilder4.appendParam(MiPushCommandMessage.KEY_REASON, "screen_shot");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "handleOnFeedbackSuccessJsb", "(Lcom/ss/android/ugc/aweme/feedback/AbsOnFeedbackSuccessMethodIDL$OnFeedbackSuccessParamModel;)V", "0");
                                C468610IJc c468610IJc = C468610IJc.LIZ;
                                String feedbackId2 = params.getFeedbackId();
                                if (feedbackId2 != null || (feedbackId2 = params.getPostId()) != null) {
                                    str = feedbackId2;
                                }
                                objCreateFailure = Boolean.valueOf(C851880XNf.LJFF(c0kuw, c468610IJc, arrayList, str));
                            } else if (!z) {
                                EventMapBuilder eventMapBuilderNewBuilder5 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder5.appendParam("trigger", c0kuw.getTypeName());
                                eventMapBuilderNewBuilder5.appendParam(MiPushCommandMessage.KEY_REASON, "by_times");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilderNewBuilder5.builder(), "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "handleOnFeedbackSuccessJsb", "(Lcom/ss/android/ugc/aweme/feedback/AbsOnFeedbackSuccessMethodIDL$OnFeedbackSuccessParamModel;)V", "0");
                                if (Intrinsics.areEqual(c0kuw, new C0KUW() { // from class: X.0KUU
                                    @Override // X.C0KUW
                                    public final String getTypeName() {
                                        return "feedback";
                                    }
                                })) {
                                    C0KUS c0kus = C0KUS.LIZ;
                                    List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Pair(Long.valueOf(System.currentTimeMillis()), ""));
                                    String feedbackId3 = params.getFeedbackId();
                                    if (feedbackId3 != null) {
                                        str = feedbackId3;
                                    }
                                    objCreateFailure = Boolean.valueOf(C851880XNf.LJI(c0kuw, c0kus, listMutableListOf, str, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL));
                                } else {
                                    C0KUR c0kur = C0KUR.LIZ;
                                    List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(new Pair(Long.valueOf(System.currentTimeMillis()), ""));
                                    String postId2 = params.getPostId();
                                    if (postId2 == null) {
                                        postId2 = "";
                                    }
                                    if (!C851880XNf.LJI(c0kuw, c0kur, listMutableListOf2, postId2, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL)) {
                                        C0KUT c0kut = C0KUT.LIZ;
                                        List listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf(new Pair(Long.valueOf(System.currentTimeMillis()), ""));
                                        String postId3 = params.getPostId();
                                        if (postId3 != null) {
                                            str = postId3;
                                        }
                                        objCreateFailure = Boolean.valueOf(C851880XNf.LJI(c0kuw, c0kut, listMutableListOf3, str, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL));
                                    } else {
                                        objCreateFailure = Unit.INSTANCE;
                                    }
                                }
                            } else {
                                EventMapBuilder eventMapBuilderNewBuilder6 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder6.appendParam("trigger", c0kuw.getTypeName());
                                eventMapBuilderNewBuilder6.appendParam(MiPushCommandMessage.KEY_REASON, "error_image");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilderNewBuilder6.builder(), "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "handleOnFeedbackSuccessJsb", "(Lcom/ss/android/ugc/aweme/feedback/AbsOnFeedbackSuccessMethodIDL$OnFeedbackSuccessParamModel;)V", "0");
                                objCreateFailure = Unit.INSTANCE;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                CrashlyticsWrapper.log("releaseRunCatching", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
                            }
                            Result.m1873isSuccessimpl(objCreateFailure);
                        }
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC506201rN() { // from class: X.01Z1
                    @Override // X.InterfaceC506201rN
                    public final void setCode(Number number) {
                    }

                    @Override // X.InterfaceC506201rN
                    public final Number getCode() {
                        return 1;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", (Object) 1);
                        return jSONObject;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        int i3 = 1;
                        if (1 == null) {
                            i3 = 0;
                        }
                        return MapsKt__MapsJVMKt.mapOf(new Pair("code", i3));
                    }
                }, null, 2, null);
                if (params.getEventType().equals("user_forum")) {
                    HomeLaunchServiceImpl.createHomeLaunchServicebyMonsterPlugin(false).videoFeedbackForOuter(params.getFeedbackId(), params.getPostId());
                }
            }
        };
    }
}
