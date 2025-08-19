package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order;

import X.C534140KqP;
import X.C567980M9h;
import X.InterfaceC1302640jtT;
import X.InterfaceC307850BvI;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.order.IOrderShowOffService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.publish.AnchorDsl;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS14S1100100_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS25S0500000_12;
import kotlin.jvm.internal.ALambdaS3S3000000_12;
import kotlin.jvm.internal.ALambdaS41S0210000_12;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS64S0201000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class ECOrderShowOffService implements IOrderShowOffService {
    public static final ECOrderShowOffService LIZ = new ECOrderShowOffService();

    @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order.ECOrderShowOffService", f = "ECOrderShowOffService.kt", i = {}, l = {165}, m = "downloadResource", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order.ECOrderShowOffService$downloadResource$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ECOrderShowOffService.this.downloadResource(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object downloadResource(java.lang.String r15, kotlin.coroutines.Continuation<? super java.lang.String> r16) {
        /*
            r14 = this;
            r3 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order.ECOrderShowOffService.AnonymousClass1
            if (r0 == 0) goto L51
            r11 = r3
            com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order.ECOrderShowOffService$downloadResource$1 r11 = (com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order.ECOrderShowOffService.AnonymousClass1) r11
            int r2 = r11.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L51
            int r2 = r2 - r1
            r11.label = r2
        L14:
            java.lang.Object r3 = r11.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r1 = 1
            if (r0 == 0) goto L2b
            if (r0 != r1) goto L57
            kotlin.ResultKt.throwOnFailure(r3)
        L24:
            com.ss.android.ugc.aweme.services.external.ui.DownloadResultParams r3 = (com.ss.android.ugc.aweme.services.external.ui.DownloadResultParams) r3
            java.lang.String r0 = r3.getLocalPath()
            return r0
        L2b:
            kotlin.ResultKt.throwOnFailure(r3)
            r5 = r15
            java.lang.String r4 = com.ss.android.ugc.aweme.utils.Md5Utils.hexDigest(r5)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.ensureReady()
            com.ss.android.ugc.aweme.services.external.ui.IStoryService r3 = r0.storyService()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r6 = 0
            r7 = 0
            r12 = 120(0x78, float:1.68E-43)
            r11.label = r1
            r8 = r7
            r9 = r7
            r10 = r7
            r13 = r7
            java.lang.Object r3 = com.ss.android.ugc.aweme.services.external.ui.IStoryService.DefaultImpls.downloadVideoWithDownloader$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r3 != r2) goto L24
            return r2
        L51:
            com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order.ECOrderShowOffService$downloadResource$1 r11 = new com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order.ECOrderShowOffService$downloadResource$1
            r11.<init>(r3)
            goto L14
        L57:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order.ECOrderShowOffService.downloadResource(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final void startComposerEditorV2(final Context context, Bundle bundle) {
        final List mutableList;
        final List mutableList2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String[] stringArray = bundle.getStringArray("image_paths");
        if (stringArray != null) {
            mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
        } else {
            mutableList = null;
        }
        String[] stringArray2 = bundle.getStringArray("video_paths");
        if (stringArray2 != null) {
            mutableList2 = ArraysKt___ArraysKt.toMutableList(stringArray2);
        } else {
            mutableList2 = null;
        }
        final long j = bundle.getLong("comment_id", 0L);
        final String string = bundle.getString("product_name", "");
        final String string2 = bundle.getString("comment_content", "");
        final String string3 = bundle.getString("anchor_icon", "https://p3-ecom-commentpic.byteimg.com/tos-cn-i-fceoirpogb/showorders.png~tplv-fceoirpogb-image.image");
        final String string4 = bundle.getString("activity_extra_json", "");
        final String string5 = bundle.getString("shaidan_source_page", "");
        final String string6 = bundle.getString("shoot_way", "");
        final long j2 = bundle.getLong("rand_good", 0L);
        final String string7 = bundle.getString("anchor_content_v2", "");
        Creation creation = CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order.OrderShowPublishHelperV2$startEditor$creation$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Creation creation2) {
                Creation creation3 = creation2;
                Intrinsics.checkNotNullParameter(creation3, "$this$creation");
                creation3.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS485S0200000_12(mutableList, mutableList2, (List<String>) 66)));
                creation3.setBizData(CreationDslKt.bizData(new ALambdaS3S3000000_12(string6, string5, string4, 2)));
                final Context context2 = context;
                final long j3 = j2;
                final String str = string2;
                final long j4 = j;
                final String str2 = string;
                final String str3 = string3;
                final String str4 = string7;
                creation3.setPublish(CreationDslKt.publish(new Function1<PublishComposerDsl, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order.OrderShowPublishHelperV2$startEditor$creation$1.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PublishComposerDsl publishComposerDsl) {
                        PublishComposerDsl publish = publishComposerDsl;
                        Intrinsics.checkNotNullParameter(publish, "$this$publish");
                        publish.setText(publish.text(new ALambdaS14S1100100_12(context2, j3, str, 0)));
                        final long j5 = j4;
                        final String str5 = str2;
                        final String str6 = str3;
                        final String str7 = str4;
                        publish.anchor(new Function1<AnchorDsl, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order.OrderShowPublishHelperV2.startEditor.creation.1.3.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(AnchorDsl anchorDsl) {
                                AnchorDsl anchor = anchorDsl;
                                Intrinsics.checkNotNullParameter(anchor, "$this$anchor");
                                anchor.setTag("晒单");
                                anchor.setType(AnchorBusinessType.ORDER_SHOW_ANCHOR.getTYPE());
                                anchor.setId(String.valueOf(j5));
                                anchor.setTitle(str5);
                                anchor.setSource(1);
                                anchor.setIcon(str6);
                                anchor.setContent(str7);
                                anchor.setCommerceAnchor(false);
                                return Unit.INSTANCE;
                            }
                        });
                        return Unit.INSTANCE;
                    }
                }));
                return Unit.INSTANCE;
            }
        });
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(context);
        asyncServiceAsyncSpi.execute(new ALambdaS482S0200000_9(context, creation, 20));
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final void startUGEditActivity(Context context, Bundle editConfigParams, int i) {
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        AsyncService.Companion.from(IExternalService.class).call(new ALambdaS64S0201000_12(context, editConfigParams, i, 6));
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final void getVideoPublishModelBySilent(Context context, Bundle editConfigParams, Function1<Object, Unit> callBack) {
        Activity activity;
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            AsyncService.Companion.from(IExternalService.class).call(new ALambdaS235S0300000_12(activity, (Activity) editConfigParams, (Bundle) callBack, (Function1<Object, Unit>) 17));
        }
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final void startComposerEditor(Context context, Bundle editConfigParams, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        String string = editConfigParams.getString("video_path");
        if (string == null) {
            string = "";
        }
        String[] stringArray = editConfigParams.getStringArray("image_paths");
        String string2 = editConfigParams.getString("anchor_id");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = editConfigParams.getString("product_title");
        if (string3 == null) {
            string3 = "";
        }
        String string4 = editConfigParams.getString(MiPushMessage.KEY_CONTENT);
        if (string4 == null) {
            string4 = "";
        }
        String string5 = editConfigParams.getString("anchor_icon");
        if (string5 == null) {
            string5 = "";
        }
        long j = editConfigParams.getLong("rank_good");
        String string6 = editConfigParams.getString(MiPushMessage.KEY_CONTENT);
        if (string6 == null) {
            string6 = "";
        }
        String string7 = editConfigParams.getString("activity_extra_json", "");
        String string8 = editConfigParams.getString("shaidan_source_page", "");
        String string9 = editConfigParams.getString("shoot_way", "");
        String string10 = editConfigParams.getString("product_id");
        if (string10 == null) {
            string10 = "";
        }
        String string11 = editConfigParams.getString("anchor_content_v2", "");
        ArrayList arrayList = new ArrayList();
        arrayList.add(string);
        ArrayList arrayList2 = new ArrayList();
        if (stringArray != null) {
            for (String str : stringArray) {
                Intrinsics.checkNotNull(str);
                arrayList2.add(str);
            }
        }
        Intrinsics.checkNotNull(string7);
        Intrinsics.checkNotNull(string9);
        Intrinsics.checkNotNull(string8);
        Intrinsics.checkNotNull(string11);
        C534140KqP c534140KqP = new C534140KqP(arrayList, arrayList2, string2, string5, string4, string3, string6, j, string7, string8, string9, string10, string11);
        if (context != null) {
            if (stringArray != null && stringArray.length != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && string.length() == 0) {
                VideoComposer videoComposer = VideoComposerDslKt.videoComposer(new ALambdaS41S0210000_12(context, c534140KqP, z, 6));
                List<String> srcImageList = c534140KqP.LIZIZ;
                Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
                Intrinsics.checkNotNullParameter(srcImageList, "srcImageList");
                videoComposer.images(new ALambdaS896S0100000_12((List) srcImageList, (List<String>) CameraPositionSearchWaitTime.DEFAULT));
                videoComposer.music(AFLambdaS365S0000000_12.get$arr$(229));
                videoComposer.mob(new ALambdaS896S0100000_12(c534140KqP, 196));
                videoComposer.bizData(new ALambdaS896S0100000_12(c534140KqP, 199));
                ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS482S0200000_9(context, videoComposer, 17));
                return;
            }
            IABTestService iABTestServiceAbTestService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService();
            String str2 = c534140KqP.LJIIJ;
            if (str2.length() == 0) {
                str2 = "comment_success_page_commerce_share";
            }
            if (iABTestServiceAbTestService.enableVideoComposerMigrateInfini(str2)) {
                ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS482S0200000_9(context, CreationDslKt.creation(new ALambdaS41S0210000_12(c534140KqP, context, z, 3)), 19));
                return;
            }
            VideoComposer videoComposer2 = VideoComposerDslKt.videoComposer(new ALambdaS41S0210000_12(context, c534140KqP, z, 6));
            List<String> srcVideoList = c534140KqP.LIZ;
            List<String> srcImageList2 = c534140KqP.LIZIZ;
            Intrinsics.checkNotNullParameter(videoComposer2, "videoComposer");
            Intrinsics.checkNotNullParameter(srcVideoList, "srcVideoList");
            Intrinsics.checkNotNullParameter(srcImageList2, "srcImageList");
            videoComposer2.music(new ALambdaS485S0200000_12(srcImageList2, srcVideoList, (List<String>) 64));
            videoComposer2.m963import(new ALambdaS485S0200000_12(srcVideoList, srcImageList2, (List<String>) 65));
            videoComposer2.mob(new ALambdaS896S0100000_12(c534140KqP, 196));
            videoComposer2.bizData(new ALambdaS896S0100000_12(c534140KqP, 199));
            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS482S0200000_9(context, videoComposer2, 18));
        }
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final Function0<Unit> getSynthesizedOrderShowOffVideo(Context context, List<String> images, String video, Function2<? super String, ? super String, Unit> synthesizeFinishCallback) {
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(video, "video");
        Intrinsics.checkNotNullParameter(synthesizeFinishCallback, "synthesizeFinishCallback");
        if (video.length() != 0) {
            List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(video);
            listMutableListOf.addAll(images);
            images = listMutableListOf;
        }
        C567980M9h c567980M9h = new C567980M9h();
        AsyncService.Companion.from(IExternalService.class).call(new ALambdaS235S0300000_12((List) images, (List<String>) c567980M9h, (C567980M9h) synthesizeFinishCallback, (Function2<? super String, ? super String, Unit>) 16));
        return new ALambdaS843S0100000_12(c567980M9h, 63);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final void startVideoEditActivity(Context context, Bundle editConfigParams, int i, final Function2<? super Integer, Object, Unit> callBack) {
        Activity activity;
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if ((context instanceof Activity) && (activity = (Activity) context) != 0) {
            if (activity instanceof IActivityResult) {
                ((IActivityResult) activity).setActivityResultListener(new ActivityResultListener() { // from class: X.0Kav
                    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
                    public final boolean onActivityResult(int i2, int i3, Intent intent) {
                        Object serializableExtra;
                        if (i2 == 1002) {
                            Function2<Integer, Object, Unit> function2 = callBack;
                            Integer numValueOf = Integer.valueOf(i3);
                            if (intent != null) {
                                serializableExtra = intent.getSerializableExtra("args");
                                if (serializableExtra == null) {
                                    serializableExtra = intent.getParcelableExtra("creation_data");
                                }
                            } else {
                                serializableExtra = null;
                            }
                            function2.invoke(numValueOf, serializableExtra);
                            return true;
                        }
                        return true;
                    }
                });
            } else if (activity instanceof InterfaceC307850BvI) {
                ((InterfaceC307850BvI) activity).setOnLiveActivityResultListener(new InterfaceC1302640jtT() { // from class: X.0KeS
                    @Override // X.InterfaceC1302640jtT
                    public final void onActivityResult(int i2, int i3, Intent intent) {
                        Object serializableExtra;
                        if (i2 == 1002) {
                            Function2<Integer, Object, Unit> function2 = callBack;
                            Integer numValueOf = Integer.valueOf(i3);
                            if (intent != null) {
                                serializableExtra = intent.getSerializableExtra("args");
                                if (serializableExtra == null) {
                                    serializableExtra = intent.getParcelableExtra("creation_data");
                                }
                            } else {
                                serializableExtra = null;
                            }
                            function2.invoke(numValueOf, serializableExtra);
                        }
                    }
                });
            }
            AsyncService.Companion.from(IExternalService.class).call(new ALambdaS64S0201000_12(activity, editConfigParams, i, 7));
        }
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final void publishVideo(Context context, Bundle publishExtra, Object obj, Function2<? super Boolean, ? super String, Unit> callBack) throws JSONException {
        FragmentActivity fragmentActivity;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(publishExtra, "publishExtra");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            try {
                jSONObject = new JSONObject();
                jSONObject.put("type", 20002);
                jSONObject.put("id", publishExtra.getString("anchor_id", ""));
                jSONObject.put(MiPushMessage.KEY_CONTENT, publishExtra.getString(MiPushMessage.KEY_CONTENT, ""));
                jSONObject.put("source", 1);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.ord.ECOrderShowOffService", "publishVideo", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            AsyncService.Companion.from(IExternalService.class).call(new ALambdaS25S0500000_12(fragmentActivity, (FragmentActivity) publishExtra, (Bundle) MapsKt__MapsKt.hashMapOf(TuplesKt.to("create_scene", "2"), TuplesKt.to("anchor", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), TuplesKt.to("commodity_evaluate_type", publishExtra.getString("rank_type", ""))), (HashMap<String, String>) obj, (Object) callBack, (Function2<? super Boolean, ? super String, Unit>) 0));
            return;
        }
        callBack.invoke(Boolean.FALSE, null);
    }
}
