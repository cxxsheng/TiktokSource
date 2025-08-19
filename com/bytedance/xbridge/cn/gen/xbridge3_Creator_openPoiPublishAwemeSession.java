package com.bytedance.xbridge.cn.gen;

import X.C0K69;
import X.C0K6I;
import android.app.Activity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.EditorComposer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS7S2400000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public class xbridge3_Creator_openPoiPublishAwemeSession {
    public static IDLXBridgeMethod create() {
        return new C0K6I() { // from class: X.0K6b
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final HashMap map;
                InterfaceC516190K6c params = (InterfaceC516190K6c) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("shortvideo.ui.VideoRecordNewActivity", "tools.infini.core.InfiniEditActivity", "shortvideo.ui.common.PublishActivity", "poi.anchor.poi.publish.lynx.SelectPoiActivity");
                final Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context null", null, 4, null);
                    return;
                }
                final String enterFrom = params.getEnterFrom();
                final Object publishParams = params.getPublishParams();
                final Object trackParams = params.getTrackParams();
                final Object poiInfo = params.getPoiInfo();
                final Object productInfo = params.getProductInfo();
                final String shootWay = params.getShootWay();
                final Object video = params.getVideo();
                Object text = params.getText();
                if (text instanceof HashMap) {
                    map = (HashMap) text;
                } else {
                    map = null;
                }
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                asyncServiceAsyncSpi.withDialog(ownerActivity);
                asyncServiceAsyncSpi.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XOpenPoiPublishAwemeSessionMethod$handle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                        IExternalService execute = iExternalService;
                        Intrinsics.checkNotNullParameter(execute, "$this$execute");
                        final Activity activity = ownerActivity;
                        final String str = shootWay;
                        final HashMap<?, ?> map2 = map;
                        final Object obj = video;
                        final String str2 = enterFrom;
                        final Object obj2 = publishParams;
                        final Object obj3 = poiInfo;
                        final Object obj4 = productInfo;
                        final Object obj5 = trackParams;
                        final ArrayList<String> arrayList = arrayListArrayListOf;
                        final CompletionBlock<C0K69> completionBlock = callback;
                        execute.asyncService(activity, str, new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XOpenPoiPublishAwemeSessionMethod$handle$1.1
                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                            public final void onLoad(AsyncAVService service, long j) {
                                Intrinsics.checkNotNullParameter(service, "service");
                                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                                final HashMap<?, ?> map3 = map2;
                                final Object obj6 = obj;
                                final Activity activity2 = activity;
                                final String str3 = str;
                                final String str4 = str2;
                                final Object obj7 = obj2;
                                final Object obj8 = obj3;
                                final Object obj9 = obj4;
                                final Object obj10 = obj5;
                                Creation creation = CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XOpenPoiPublishAwemeSessionMethod$handle$1$1$onLoad$creation$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Creation creation2) {
                                        Creation creation3 = creation2;
                                        Intrinsics.checkNotNullParameter(creation3, "$this$creation");
                                        creation3.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS485S0200000_12(obj6, activity2, 241)));
                                        creation3.setBizData(CreationDslKt.bizData(new ALambdaS7S2400000_12(str3, str4, obj7, obj8, obj9, obj10, 2)));
                                        HashMap<?, ?> map4 = map3;
                                        if (map4 != null) {
                                            creation3.setPublish(CreationDslKt.publish(new ALambdaS896S0100000_12((HashMap) map4, (HashMap<?, ?>) 682)));
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                                Activity[] activityStack = ActivityStack.getActivityStack();
                                if (activityStack != null) {
                                    ArrayList<String> arrayList2 = arrayList;
                                    for (Activity activity3 : activityStack) {
                                        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                            Iterator<String> it = arrayList2.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    String next = it.next();
                                                    String localClassName = activity3.getLocalClassName();
                                                    Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
                                                    if (StringsKt__StringsKt.contains((CharSequence) localClassName, (CharSequence) next, true)) {
                                                        activity3.finish();
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                Activity activity4 = activity;
                                EditorComposer infiniEditor = creation.getInfiniEditor();
                                Intrinsics.checkNotNull(infiniEditor);
                                IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity4, infiniEditor, creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), CreationDslKt.callback(new ALambdaS896S0100000_12((CompletionBlock) completionBlock, (CompletionBlock<Object>) 679)), null, 256, null);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                });
            }
        };
    }
}
