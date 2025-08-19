package kotlin.jvm.internal;

import X.C0GQE;
import X.C405450FoK;
import X.C425060Ger;
import X.InterfaceC418790GNm;
import android.app.Activity;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.pixelplastic.aigc.extension.AigcTemplateCommonExtensionKt;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginUtils;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AIGCTemplateLoadingBusinessImpl;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcAsyncTemplateEnterType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS7S0410000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S0410000_9 aLambdaS7S0410000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function0) aLambdaS7S0410000_9.l2).invoke();
        if (!aLambdaS7S0410000_9.z4) {
            InterfaceC418790GNm interfaceC418790GNm = ((AIGCTemplateLoadingBusinessImpl) aLambdaS7S0410000_9.l3).g;
            if (interfaceC418790GNm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aigcAsyncBridge");
                interfaceC418790GNm = null;
            }
            interfaceC418790GNm.LJFF((C0GQE) aLambdaS7S0410000_9.l0, (AigcAsyncTemplateEnterType) aLambdaS7S0410000_9.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0410000_9 aLambdaS7S0410000_9, Object obj) {
        InfiniPackMode infiniPackMode;
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        AICreationQueueServiceImpl aICreationQueueServiceImpl = AICreationQueueServiceImpl.LIZ;
        Activity activity = (Activity) aLambdaS7S0410000_9.l0;
        AigcMedia aigcMedia = (AigcMedia) aLambdaS7S0410000_9.l2;
        aICreationQueueServiceImpl.getClass();
        ClipComposer clipComposerLIZIZ = AICreationQueueServiceImpl.LIZIZ(activity, aigcMedia);
        if (clipComposerLIZIZ != null) {
            clipComposerLIZIZ.setAigcEffectId(((CreationData) aLambdaS7S0410000_9.l1).getRecordPropModel().getPropId());
            pack.addClip(clipComposerLIZIZ);
        }
        if (Intrinsics.areEqual(((AigcMedia) aLambdaS7S0410000_9.l2).getType(), "image")) {
            infiniPackMode = InfiniPackMode.SINGLE_IMAGE;
        } else {
            infiniPackMode = InfiniPackMode.SINGLE_VIDEO;
        }
        pack.setType(infiniPackMode);
        pack.aiCreationComposer(new ALambdaS39S0210000_9(aLambdaS7S0410000_9.z4, (AICreationModel) aLambdaS7S0410000_9.l3, (AigcMedia) aLambdaS7S0410000_9.l2, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0410000_9 aLambdaS7S0410000_9, Object obj) {
        Function3 function3;
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryInstallTeenPlugin Exception isInstallAfter = ");
        sb.append(zBooleanValue);
        sb.append(" trace = ");
        sb.append(Log.getStackTraceString((Exception) aLambdaS7S0410000_9.l1));
        C405450FoK.LIZ(6, "TeenPluginUtils", StringBuilderCache.release(sb));
        Runnable runnable = (Runnable) ((Ref.ObjectRef) aLambdaS7S0410000_9.l3).element;
        if (runnable != null) {
            QmiHandler.removeCallbacks2(TeenPluginUtils.LIZIZ, runnable);
        }
        if (!((Ref.BooleanRef) aLambdaS7S0410000_9.l2).element && (function3 = (Function3) aLambdaS7S0410000_9.l0) != null) {
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            if (zBooleanValue) {
                i = 0;
            } else {
                i = -19992222;
            }
            function3.invoke(boolValueOf, Integer.valueOf(i), Boolean.valueOf(!aLambdaS7S0410000_9.z4));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S0410000_9 aLambdaS7S0410000_9, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((Function0) aLambdaS7S0410000_9.l2).invoke();
        if (!aLambdaS7S0410000_9.z4) {
            InterfaceC418790GNm interfaceC418790GNm = ((AIGCTemplateLoadingBusinessImpl) aLambdaS7S0410000_9.l3).g;
            if (interfaceC418790GNm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aigcAsyncBridge");
                interfaceC418790GNm = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download fail ");
            sb.append(msg);
            interfaceC418790GNm.LIZ(new C425060Ger(StringBuilderCache.release(sb), AigcTemplateCommonExtensionKt.LIZIZ(msg, ((C0GQE) aLambdaS7S0410000_9.l0).LIZ())), ((C0GQE) aLambdaS7S0410000_9.l0).LJFF(), (AigcAsyncTemplateEnterType) aLambdaS7S0410000_9.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0410000_9(Activity activity, AigcMedia aigcMedia, CreationData creationData, boolean z, AICreationModel aICreationModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l2 = aigcMedia;
        this.l1 = creationData;
        this.z4 = z;
        this.l3 = aICreationModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S0410000_9(Exception exc, Exception exc2, Ref.ObjectRef<Runnable> objectRef, Ref.BooleanRef booleanRef, Function3<? super Boolean, ? super Integer, ? super Boolean, Unit> function3, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = exc;
        this.l3 = exc2;
        this.l2 = objectRef;
        this.l0 = booleanRef;
        this.z4 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S0410000_9(Function0 function0, Function0<Unit> function02, boolean z, AIGCTemplateLoadingBusinessImpl aIGCTemplateLoadingBusinessImpl, C0GQE c0gqe, AigcAsyncTemplateEnterType aigcAsyncTemplateEnterType) {
        super(1);
        this.$t = aigcAsyncTemplateEnterType;
        this.l2 = function0;
        this.z4 = function02;
        this.l3 = z;
        this.l0 = aIGCTemplateLoadingBusinessImpl;
        this.l1 = c0gqe;
    }
}
