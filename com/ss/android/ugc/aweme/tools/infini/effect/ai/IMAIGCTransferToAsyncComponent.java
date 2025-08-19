package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.InterfaceC383470Ety;
import X.InterfaceC417850GJw;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ISingleCreationService;
import com.ss.android.ugc.aweme.services.video.IActivityNameService;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class IMAIGCTransferToAsyncComponent extends LogicComponent<InterfaceC417850GJw> implements InterfaceC680210QfQ, InterfaceC417850GJw {
    public final ObjectContainer a;
    public final String b;
    public final IMAIGCTransferToAsyncComponent c;
    public final CreationData d;
    public String e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC417850GJw
    public final void rn0(String str) {
        this.e = str;
    }

    @Override // X.InterfaceC417850GJw
    public final void X21(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transferToAsync taskId = ");
        sb.append(str);
        sb.append(", effectId = ");
        sb.append(this.b);
        IMLog.i("mango/net", StringBuilderCache.release(sb));
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().LJI(this.b, str, this.e, true);
    }

    @Override // X.InterfaceC417850GJw
    public final void M21(Activity activity) {
        Class<? extends Activity> mvChoosePhotoActivityClass;
        Class<? extends Activity> aICreationCreateLoraActivity;
        Class<? extends Activity> aICreationLoraUploadResultActivity;
        Class<? extends Activity> aICreationCreateActivity;
        ISingleCreationService iSingleCreationServiceSingleCreationService;
        ISingleCreationService iSingleCreationServiceSingleCreationService2;
        IActivityNameService iActivityNameServiceClassnameService;
        IActivityNameService iActivityNameServiceClassnameService2;
        IActivityNameService iActivityNameServiceClassnameService3;
        IActivityNameService iActivityNameServiceClassnameService4;
        IActivityNameService iActivityNameServiceClassnameService5;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Activity previousActivity = ActivityStack.getPreviousActivity(activity);
        if (previousActivity == null) {
            return;
        }
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService orNull = companion.getOrNull();
        Class<? extends Activity> aICreationMultiLoraChooseActivity = null;
        if (orNull != null && (iActivityNameServiceClassnameService5 = orNull.classnameService()) != null) {
            mvChoosePhotoActivityClass = iActivityNameServiceClassnameService5.getMvChoosePhotoActivityClass();
        } else {
            mvChoosePhotoActivityClass = null;
        }
        IExternalService orNull2 = companion.getOrNull();
        if (orNull2 != null && (iActivityNameServiceClassnameService4 = orNull2.classnameService()) != null) {
            aICreationCreateLoraActivity = iActivityNameServiceClassnameService4.getAICreationCreateLoraActivity();
        } else {
            aICreationCreateLoraActivity = null;
        }
        IExternalService orNull3 = companion.getOrNull();
        if (orNull3 != null && (iActivityNameServiceClassnameService3 = orNull3.classnameService()) != null) {
            aICreationLoraUploadResultActivity = iActivityNameServiceClassnameService3.getAICreationLoraUploadResultActivity();
        } else {
            aICreationLoraUploadResultActivity = null;
        }
        IExternalService orNull4 = companion.getOrNull();
        if (orNull4 != null && (iActivityNameServiceClassnameService2 = orNull4.classnameService()) != null) {
            aICreationCreateActivity = iActivityNameServiceClassnameService2.getAICreationCreateActivity();
        } else {
            aICreationCreateActivity = null;
        }
        IExternalService orNull5 = companion.getOrNull();
        if (orNull5 != null && (iActivityNameServiceClassnameService = orNull5.classnameService()) != null) {
            aICreationMultiLoraChooseActivity = iActivityNameServiceClassnameService.getAICreationMultiLoraChooseActivity();
        }
        if (Intrinsics.areEqual(previousActivity.getClass(), mvChoosePhotoActivityClass)) {
            previousActivity.finish();
            Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
            while (it.hasNext()) {
                Activity activity2 = (Activity) it.next();
                if (Intrinsics.areEqual(activity2.getClass(), aICreationCreateLoraActivity)) {
                    activity2.finish();
                    return;
                }
            }
            return;
        }
        if (Intrinsics.areEqual(previousActivity.getClass(), aICreationCreateLoraActivity)) {
            previousActivity.finish();
            return;
        }
        if (Intrinsics.areEqual(previousActivity.getClass(), aICreationLoraUploadResultActivity)) {
            previousActivity.finish();
            Iterator it2 = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
            while (it2.hasNext()) {
                Activity activity3 = (Activity) it2.next();
                if (Intrinsics.areEqual(activity3.getClass(), aICreationLoraUploadResultActivity) || Intrinsics.areEqual(activity3.getClass(), mvChoosePhotoActivityClass) || Intrinsics.areEqual(activity3.getClass(), aICreationCreateLoraActivity)) {
                    activity3.finish();
                    return;
                }
            }
            return;
        }
        if (Intrinsics.areEqual(previousActivity.getClass(), aICreationCreateActivity)) {
            previousActivity.finish();
            return;
        }
        IExternalService orNull6 = companion.getOrNull();
        if (orNull6 != null && (iSingleCreationServiceSingleCreationService = orNull6.singleCreationService()) != null && iSingleCreationServiceSingleCreationService.isRecordPageCompat(previousActivity)) {
            IExternalService orNull7 = companion.getOrNull();
            if (orNull7 != null && (iSingleCreationServiceSingleCreationService2 = orNull7.singleCreationService()) != null) {
                iSingleCreationServiceSingleCreationService2.finishVideoRecordNewActivityCompat(previousActivity);
            }
            M21(previousActivity);
            return;
        }
        if (!Intrinsics.areEqual(previousActivity.getClass(), aICreationMultiLoraChooseActivity)) {
            return;
        }
        previousActivity.finish();
    }

    @Override // X.InterfaceC417850GJw
    public final void r70(String str, String str2) {
        CreativeMonitorExperiment.LJII("video_edit_page_click", new ALambdaS33S2100000_9(this, str, str2, 24));
    }

    public IMAIGCTransferToAsyncComponent(ObjectContainer diContainer, String str) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = str;
        this.c = this;
        this.d = (CreationData) diContainer.LJII(null, CreationData.class);
    }
}
