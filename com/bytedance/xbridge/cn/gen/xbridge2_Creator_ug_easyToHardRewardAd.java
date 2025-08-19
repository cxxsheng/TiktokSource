package com.bytedance.xbridge.cn.gen;

import X.AbstractC1149000ftf;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.easyToHard.AdDoneApi;
import com.ss.android.ugc.aweme.easyToHard.AdDoneOneMoreApi;
import com.ss.android.ugc.aweme.easyToHard.OneMoreDetailApi;
import com.ss.android.ugc.aweme.goldbooster_api.DefaultAdCommentServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IRewardedAdCommentService;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge2_Creator_ug_easyToHardRewardAd {
    public static IDLXBridgeMethod create() {
        return new AbstractC1149000ftf() { // from class: X.0fti
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                Activity activityLIZJ;
                InterfaceC1149020fth params = (InterfaceC1149020fth) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                final Context context = AppContextManager.INSTANCE.getApplicationContext();
                final int iIntValue = params.getRitIdentity().intValue();
                final String adFrom = params.getAdFrom();
                final String creatorId = params.getCreatorId();
                final int iIntValue2 = params.getRewardAmount().intValue();
                final String rewardType = params.getRewardType();
                final String modalTitle = params.getModalTitle();
                final Boolean inspireModalAddModalManage = params.getInspireModalAddModalManage();
                final String taskKey = params.getTaskKey();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(adFrom, "adFrom");
                Intrinsics.checkNotNullParameter(creatorId, "creatorId");
                Intrinsics.checkNotNullParameter(rewardType, "rewardType");
                if (taskKey == null) {
                    callback.onFailure(-1, "params is null", C1148980ftd.LIZ(2, "params is null"));
                    return;
                }
                C19761912Dm c19761912DmLIZIZ = C1148980ftd.LIZIZ(Integer.valueOf(iIntValue2), rewardType, modalTitle);
                IRewardedAdSdkService iRewardedAdSdkServiceLIZ = RewardedAdSdkService.LIZ();
                if (!(context instanceof Activity) || (activityLIZJ = (Activity) context) == null) {
                    activityLIZJ = C1148980ftd.LIZJ();
                }
                iRewardedAdSdkServiceLIZ.loadRewardVideoAdV2(activityLIZJ, adFrom, creatorId, iIntValue, c19761912DmLIZIZ, new InterfaceC21456618rJ() { // from class: X.0ftj
                    @Override // X.InterfaceC21456618rJ
                    public final void onSuccess() {
                        Activity activityLIZJ2;
                        final Context context2 = context;
                        final String str = adFrom;
                        final String str2 = creatorId;
                        final int i = iIntValue;
                        int i2 = iIntValue2;
                        String str3 = rewardType;
                        String str4 = modalTitle;
                        final String str5 = taskKey;
                        final Boolean bool = inspireModalAddModalManage;
                        final CompletionBlock<InterfaceC1148990fte> completionBlock = callback;
                        C19761912Dm c19761912DmLIZIZ2 = C1148980ftd.LIZIZ(Integer.valueOf(i2), str3, str4);
                        IRewardedAdCommentService iRewardedAdCommentServiceLJII = DefaultAdCommentServiceImpl.LJII();
                        if (iRewardedAdCommentServiceLJII != null) {
                            iRewardedAdCommentServiceLJII.LJI();
                        }
                        DefaultAdCommentServiceImpl.LJII().LIZLLL();
                        IRewardedAdSdkService iRewardedAdSdkServiceLIZ2 = RewardedAdSdkService.LIZ();
                        if (!(context2 instanceof Activity) || (activityLIZJ2 = (Activity) context2) == null) {
                            activityLIZJ2 = C1148980ftd.LIZJ();
                        }
                        iRewardedAdSdkServiceLIZ2.showRewardVideoAdV2(activityLIZJ2, str, str2, i, c19761912DmLIZIZ2, new InterfaceC21457118rO() { // from class: X.0ftl
                            @Override // X.InterfaceC21457118rO
                            public final void LIZIZ(int i3, int i4) {
                            }

                            @Override // X.InterfaceC21457118rO
                            public final void onSuccess() {
                            }

                            @Override // X.InterfaceC21457118rO
                            public final void onClose() {
                                IRewardedAdCommentService iRewardedAdCommentServiceLJII2 = DefaultAdCommentServiceImpl.LJII();
                                if (iRewardedAdCommentServiceLJII2 != null) {
                                    iRewardedAdCommentServiceLJII2.LJFF();
                                }
                                CompletionBlock<InterfaceC1148990fte> completionBlock2 = completionBlock;
                                if (completionBlock2 != null) {
                                    completionBlock2.onFailure(-1, "unKnow onClose", C1148980ftd.LIZ(7, "unKnow onClose"));
                                }
                            }

                            @Override // X.InterfaceC21457118rO
                            public final void LIZ(C12CW params2) {
                                Observable<C410440FwN> observableCompleteWatchAdTask;
                                Observable<C410440FwN> observableSubscribeOn;
                                Observable<C410440FwN> observableObserveOn;
                                Intrinsics.checkNotNullParameter(params2, "params");
                                if (params2.LIZJ == 1) {
                                    if (params2.LIZ >= params2.LIZIZ) {
                                        IRewardedAdCommentService iRewardedAdCommentServiceLJII2 = DefaultAdCommentServiceImpl.LJII();
                                        if (iRewardedAdCommentServiceLJII2 != null) {
                                            iRewardedAdCommentServiceLJII2.LIZJ();
                                        }
                                        Context context3 = context2;
                                        String taskKey2 = str5;
                                        Boolean bool2 = bool;
                                        String adFrom2 = str;
                                        CompletionBlock<InterfaceC1148990fte> completionBlock2 = completionBlock;
                                        AdDoneApi.RealApi realApi = AdDoneApi.LIZ;
                                        Intrinsics.checkNotNullParameter(taskKey2, "taskKey");
                                        Intrinsics.checkNotNullParameter(adFrom2, "adFrom");
                                        C410550FwY c410550FwY = new C410550FwY(taskKey2, 0);
                                        if (Intrinsics.areEqual(adFrom2, "ug_incentive_easy")) {
                                            observableCompleteWatchAdTask = AdDoneApi.LIZ.completeExcitationAdTreasureBox(c410550FwY);
                                        } else if (!Intrinsics.areEqual(adFrom2, "ad_incentive_easy")) {
                                            return;
                                        } else {
                                            observableCompleteWatchAdTask = AdDoneApi.LIZ.completeWatchAdTask(c410550FwY);
                                        }
                                        if (observableCompleteWatchAdTask != null && (observableSubscribeOn = observableCompleteWatchAdTask.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                                            observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS248S0300000_25(context3, (Context) completionBlock2, (CompletionBlock<InterfaceC1148990fte>) bool2, (Boolean) 2), 42), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(completionBlock2, (CompletionBlock<InterfaceC1192080h19>) 76), 42));
                                            return;
                                        }
                                        return;
                                    }
                                    CompletionBlock<InterfaceC1148990fte> completionBlock3 = completionBlock;
                                    if (completionBlock3 == null) {
                                        return;
                                    }
                                    completionBlock3.onFailure(-1, "user skip", C1148980ftd.LIZ(5, "user skip"));
                                }
                            }

                            @Override // X.InterfaceC21457118rO
                            public final void onError(int i3, String str6, JSONObject jSONObject) {
                                CompletionBlock<InterfaceC1148990fte> completionBlock2 = completionBlock;
                                if (completionBlock2 != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("show ad fail,code = ");
                                    sb.append(i3);
                                    sb.append(", msg = ");
                                    sb.append(str6);
                                    completionBlock2.onFailure(-1, "show ad fail", C1148980ftd.LIZ(4, StringBuilderCache.release(sb)));
                                }
                            }
                        }, new InterfaceC1149120ftr() { // from class: X.0ftn
                            @Override // X.InterfaceC1149120ftr
                            public final void LIZIZ(int i3, C18PW getNextRewardInfoCallback) {
                                Observable<C410160Fvv> adOneMoreDetail;
                                Observable<C410160Fvv> observableSubscribeOn;
                                Observable<C410160Fvv> observableObserveOn;
                                Intrinsics.checkNotNullParameter(getNextRewardInfoCallback, "getNextRewardInfoCallback");
                                String taskKey2 = str5;
                                int i4 = i;
                                String str6 = str2;
                                String adFrom2 = str;
                                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str6);
                                if (longOrNull != null) {
                                    long jLongValue = longOrNull.longValue();
                                    OneMoreDetailApi.RealApi realApi = OneMoreDetailApi.LIZ;
                                    Intrinsics.checkNotNullParameter(taskKey2, "taskKey");
                                    Intrinsics.checkNotNullParameter(adFrom2, "adFrom");
                                    if (Intrinsics.areEqual(adFrom2, "ug_incentive_easy")) {
                                        adOneMoreDetail = OneMoreDetailApi.LIZ.getUgOneMoreDetail(taskKey2, i4, jLongValue, i3);
                                    } else if (!Intrinsics.areEqual(adFrom2, "ad_incentive_easy")) {
                                        return;
                                    } else {
                                        adOneMoreDetail = OneMoreDetailApi.LIZ.getAdOneMoreDetail(taskKey2, i4, jLongValue, i3);
                                    }
                                    if (adOneMoreDetail != null && (observableSubscribeOn = adOneMoreDetail.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                                        observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(getNextRewardInfoCallback, 77), 42));
                                    }
                                }
                            }

                            @Override // X.InterfaceC1149120ftr
                            public final void LIZ(C19761912Dm c19761912Dm, int i3, C19862512gm postNextRewardInfoCallback) {
                                Observable<C410450FwO> observableCompleteWatchAdTaskOneMore;
                                Observable<C410450FwO> observableSubscribeOn;
                                Observable<C410450FwO> observableObserveOn;
                                Intrinsics.checkNotNullParameter(postNextRewardInfoCallback, "postNextRewardInfoCallback");
                                Context contextLIZJ = context2;
                                if (!(contextLIZJ instanceof Activity) || contextLIZJ == null) {
                                    contextLIZJ = C1148980ftd.LIZJ();
                                }
                                String taskKey2 = str5;
                                String rit = str2;
                                String creatorId2 = String.valueOf(i);
                                String str6 = C1148980ftd.LIZ;
                                Boolean bool2 = bool;
                                String adFrom2 = str;
                                CompletionBlock<InterfaceC1148990fte> completionBlock2 = completionBlock;
                                AdDoneOneMoreApi.RealApi realApi = AdDoneOneMoreApi.LIZ;
                                Intrinsics.checkNotNullParameter(taskKey2, "taskKey");
                                Intrinsics.checkNotNullParameter(rit, "rit");
                                Intrinsics.checkNotNullParameter(creatorId2, "creatorId");
                                Intrinsics.checkNotNullParameter(adFrom2, "adFrom");
                                C412370FzU c412370FzU = new C412370FzU(taskKey2, rit, creatorId2, Integer.valueOf(i3), str6);
                                if (Intrinsics.areEqual(adFrom2, "ug_incentive_easy")) {
                                    observableCompleteWatchAdTaskOneMore = AdDoneOneMoreApi.LIZ.completeExcitationAdOneMore(c412370FzU);
                                } else if (!Intrinsics.areEqual(adFrom2, "ad_incentive_easy")) {
                                    return;
                                } else {
                                    observableCompleteWatchAdTaskOneMore = AdDoneOneMoreApi.LIZ.completeWatchAdTaskOneMore(c412370FzU);
                                }
                                if (observableCompleteWatchAdTaskOneMore != null && (observableSubscribeOn = observableCompleteWatchAdTaskOneMore.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                                    observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS248S0300000_25(contextLIZJ, (Context) completionBlock2, (CompletionBlock<InterfaceC1148990fte>) bool2, (Boolean) 1), 42), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(completionBlock2, (CompletionBlock<InterfaceC1192080h19>) 75), 42));
                                }
                            }
                        }, null, null);
                    }

                    @Override // X.InterfaceC21456618rJ
                    public final void onError(int i, String str, JSONObject jSONObject) {
                        CompletionBlock<InterfaceC1148990fte> completionBlock = callback;
                        if (completionBlock != null) {
                            completionBlock.onFailure(i, "load ad fail", C1148980ftd.LIZ(4, "load ad fail"));
                        }
                    }
                }, null, null);
            }
        };
    }
}
