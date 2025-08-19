package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C500380Jd3;
import X.C501180JeL;
import X.C528780Khl;
import X.C528800Khn;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.property.EnterInfiniSafeSwitch;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ability.IOpenPhotoNextService;
import com.ss.android.ugc.aweme.services.external.ability.IPageToFinish;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.services.external.ui.IEditService;
import com.ss.android.ugc.aweme.services.external.ui.ShareConfig;
import com.ss.ugc.aweme.EditorComposer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcPublishComponent$startEditPageWithCheck$2", f = "EcPublishComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EcPublishComponent$startEditPageWithCheck$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Boolean, Unit> $onDone;
    public final /* synthetic */ List<C528800Khn> $resultList;
    public int label;
    public final /* synthetic */ EcPublishComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EcPublishComponent$startEditPageWithCheck$2(List<C528800Khn> list, EcPublishComponent ecPublishComponent, Function1<? super Boolean, Unit> function1, Continuation<? super EcPublishComponent$startEditPageWithCheck$2> continuation) {
        super(2, continuation);
        this.$resultList = list;
        this.this$0 = ecPublishComponent;
        this.$onDone = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcPublishComponent$startEditPageWithCheck$2(this.$resultList, this.this$0, this.$onDone, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Long durationMs;
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<C528800Khn> list = this.$resultList;
            if ((list instanceof Collection) && list.isEmpty()) {
                z = true;
            } else {
                for (C528800Khn c528800Khn : list) {
                    C528780Khl c528780Khl = c528800Khn.LIZ;
                    Intrinsics.checkNotNull(c528780Khl);
                    if (c528780Khl.LJII() && (durationMs = c528800Khn.LIZ.LIZ.getDurationMs()) != null && durationMs.longValue() >= 1000) {
                        z = false;
                        break;
                    }
                }
                z = true;
            }
            if (z) {
                C501180JeL.LIZ("EcPublishComponent startEditPage all photos goto edit photo");
                FragmentActivity fragmentActivity = this.this$0.d;
                List<C528800Khn> list2 = this.$resultList;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    String str = ((C528800Khn) it.next()).LJFF;
                    Intrinsics.checkNotNull(str);
                    arrayList.add(str);
                }
                final ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12(this.this$0, (EcPublishComponent) this.$onDone, (Function1<? super Boolean, Unit>) 165);
                IOpenPhotoNextService iOpenPhotoNextServiceOpenGotoNextService = AVExternalServiceImpl.LIZ().openGotoNextService();
                Bundle bundle = new Bundle();
                bundle.putString("creation_id", C500380Jd3.LIZ());
                bundle.putString("shoot_way", "cloud_album");
                bundle.putString("enter_from", "cloud_album");
                iOpenPhotoNextServiceOpenGotoNextService.gotoNextPage(fragmentActivity, false, bundle, arrayList, false, false, false, new IPageToFinish() { // from class: X.0Jdw
                    @Override // com.ss.android.ugc.aweme.services.external.ability.IPageToFinish
                    public final void onFinish(int i) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("EcAssetPreviewScene photoGoToEditPage: onFinish: ");
                        sb.append(i);
                        C501180JeL.LIZ(StringBuilderCache.release(sb));
                        aLambdaS485S0200000_12.invoke(Integer.valueOf(i));
                    }
                });
            } else {
                C501180JeL.LIZ("EcPublishComponent startEditPage photo video mix, goto edit video");
                this.this$0.u0(false);
                List<C528800Khn> list3 = this.$resultList;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list3) {
                    Intrinsics.checkNotNull(((C528800Khn) obj2).LIZ);
                    if (!r0.LJII()) {
                        arrayList2.add(obj2);
                    }
                }
                final int size = arrayList2.size();
                final FragmentActivity fragmentActivity2 = this.this$0.d;
                List<C528800Khn> list4 = this.$resultList;
                final ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it2 = list4.iterator();
                while (it2.hasNext()) {
                    String str2 = ((C528800Khn) it2.next()).LJFF;
                    Intrinsics.checkNotNull(str2);
                    arrayList3.add(str2);
                }
                final ALambdaS485S0200000_12 aLambdaS485S0200000_122 = new ALambdaS485S0200000_12((Function1) this.$onDone, (Function1<? super Boolean, Unit>) this.this$0, (EcPublishComponent) 166);
                if ((EnterInfiniSafeSwitch.LIZ() & 512) != 0) {
                    Hive.INSTANCE.loadService(IExternalService.class).addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0JcM
                        @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                        public final void onSuccess(Object obj3, String str3) {
                            IExternalService iExternalService = (IExternalService) obj3;
                            String strLIZ = C500380Jd3.LIZ();
                            Creation creation = CreationDslKt.creation(new ALambdaS137S1100000_12((List) arrayList3, (List<String>) strLIZ, (String) 46));
                            iExternalService.composerService().callbackService().setCallback(strLIZ, CreationDslKt.callback(new ALambdaS94S1200000_12((Function1) aLambdaS485S0200000_122, (Function1<? super Integer, Unit>) iExternalService, (IExternalService) strLIZ, (String) 24)));
                            IComposerService iComposerServiceComposerService = iExternalService.composerService();
                            FragmentActivity fragmentActivity3 = fragmentActivity2;
                            EditorComposer infiniEditor = creation.getInfiniEditor();
                            Intrinsics.checkNotNull(infiniEditor);
                            IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, fragmentActivity3, infiniEditor, creation.getPublish(), creation.getBizData(), null, null, null, null, null, 384, null);
                        }
                    }).LIZ().requireByUser("videoGoToInfiniEditPage");
                } else {
                    AVExternalServiceImpl.LIZ().asyncService("cloud_album", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcPublishComponent$videoGoToEditPage$1
                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onLoad(AsyncAVService service, long j) {
                            int i;
                            Intrinsics.checkNotNullParameter(service, "service");
                            if (size == 0) {
                                if (arrayList3.size() == 1) {
                                    i = 2;
                                } else {
                                    i = 4;
                                }
                            } else {
                                i = 5;
                            }
                            IEditService iEditServiceEditService = service.uiService().editService();
                            FragmentActivity fragmentActivity3 = fragmentActivity2;
                            EditConfig.Builder builder = new EditConfig.Builder();
                            builder.creationId(C500380Jd3.LIZ());
                            builder.shootWay("cloud_album");
                            builder.enterFrom("cloud_album");
                            builder.setOnFinish(new ALambdaS888S0100000_4((Function1) aLambdaS485S0200000_122, 578));
                            EditConfig editConfigBuild = builder.build();
                            ShareConfig shareConfig = new ShareConfig(new ShareContext(new Bundle()), i);
                            List<String> list5 = arrayList3;
                            if (list5.size() == 1) {
                                shareConfig.setFile((String) CollectionsKt___CollectionsKt.firstOrNull((List) list5));
                            }
                            shareConfig.setShowErrorToast(true);
                            shareConfig.setVideoList(list5);
                            shareConfig.setCheckStoragePermission(false);
                            shareConfig.setCheckMediaImportLegal(false);
                            iEditServiceEditService.startEdit(fragmentActivity3, editConfigBuild, shareConfig);
                        }
                    });
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
