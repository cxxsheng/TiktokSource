package kotlin.jvm.internal;

import X.C0S0Z;
import X.C702820Ran;
import X.InterfaceC703660Rc9;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bytekn.foundation.logger.Log;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl;
import com.ss.android.ugc.aweme.album.performance.MaterialProcessPipeline;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleActionSheetFactory;
import com.ss.android.ugc.aweme.tools.infini.flow.ImMessageEditFlowControl;
import com.ss.android.ugc.aweme.tools.infini.im.ui.ImMessageEditAction;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class ALambdaS135S0400000_16 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS135S0400000_16 aLambdaS135S0400000_16) {
        ((InfiniChosenResultImpl) aLambdaS135S0400000_16.l3).LJIILJJIL((Intent) aLambdaS135S0400000_16.l0, (InfiniComposer) aLambdaS135S0400000_16.l1, (ShortVideoContext) aLambdaS135S0400000_16.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS135S0400000_16 aLambdaS135S0400000_16) {
        ((InfiniChosenResultImpl) aLambdaS135S0400000_16.l3).LJIILJJIL((Intent) aLambdaS135S0400000_16.l0, (InfiniComposer) aLambdaS135S0400000_16.l1, (ShortVideoContext) aLambdaS135S0400000_16.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS135S0400000_16 aLambdaS135S0400000_16) {
        C702820Ran c702820Ran = (C702820Ran) aLambdaS135S0400000_16.l3;
        MaterialProcessPipeline materialProcessPipeline = (MaterialProcessPipeline) aLambdaS135S0400000_16.l2;
        ArrayList arrayList = (ArrayList) aLambdaS135S0400000_16.l1;
        c702820Ran.getClass();
        ArrayList arrayListLIZ = C702820Ran.LIZ(materialProcessPipeline, arrayList);
        Continuation continuation = (Continuation) aLambdaS135S0400000_16.l0;
        Result.m1866constructorimpl(arrayListLIZ);
        continuation.resumeWith(arrayListLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS135S0400000_16 aLambdaS135S0400000_16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.INSTANCE.d("ch.kb", "onSendToCurrent");
        ((ImMessageEditAction) aLambdaS135S0400000_16.l1).LIZ();
        ImMessageEditFlowControl imMessageEditFlowControl = (ImMessageEditFlowControl) aLambdaS135S0400000_16.l3;
        imMessageEditFlowControl.LIZ((Serializable) aLambdaS135S0400000_16.l2, new ALambdaS30S0200100_16(jCurrentTimeMillis, imMessageEditFlowControl, (IFlowResultCallback) aLambdaS135S0400000_16.l0, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS135S0400000_16 aLambdaS135S0400000_16) {
        if (((Context) aLambdaS135S0400000_16.l0) instanceof FragmentActivity) {
            ImMessageEditAction imMessageEditAction = (ImMessageEditAction) aLambdaS135S0400000_16.l3;
            C0S0Z c0s0z = new C0S0Z();
            Function0 function0 = (Function0) aLambdaS135S0400000_16.l1;
            Function0 function02 = (Function0) aLambdaS135S0400000_16.l2;
            c0s0z.LIZ("发送至当前会话", false, new ALambdaS888S0100000_4(function0, (Function0<Unit>) 774));
            c0s0z.LIZ("分享给朋友", false, new ALambdaS888S0100000_4(function02, (Function0<Unit>) 775));
            imMessageEditAction.LIZ = CreativeStyleActionSheetFactory.LIZ(1001, c0s0z);
            InterfaceC703660Rc9 interfaceC703660Rc9 = ((ImMessageEditAction) aLambdaS135S0400000_16.l3).LIZ;
            if (interfaceC703660Rc9 != null) {
                FragmentManager supportFragmentManager = ((FragmentActivity) ((Context) aLambdaS135S0400000_16.l0)).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                interfaceC703660Rc9.show(supportFragmentManager, "");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S0400000_16(Context context, Context context2, ImMessageEditAction imMessageEditAction, Function0<Unit> function0, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l0 = context;
        this.l3 = context2;
        this.l1 = imMessageEditAction;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S0400000_16(C702820Ran c702820Ran, C702820Ran c702820Ran2, MaterialProcessPipeline materialProcessPipeline, ArrayList<MediaModel> arrayList, Continuation<? super ArrayList<VideoSegment>> continuation) {
        super(0);
        this.$t = continuation;
        this.l3 = c702820Ran;
        this.l2 = c702820Ran2;
        this.l1 = materialProcessPipeline;
        this.l0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0400000_16(InfiniChosenResultImpl infiniChosenResultImpl, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l3 = infiniChosenResultImpl;
        this.l1 = infiniComposer;
        this.l2 = shortVideoContext;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0400000_16(ImMessageEditAction imMessageEditAction, ImMessageEditFlowControl imMessageEditFlowControl, Serializable serializable, IFlowResultCallback iFlowResultCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = imMessageEditAction;
        this.l3 = imMessageEditFlowControl;
        this.l2 = serializable;
        this.l0 = iFlowResultCallback;
    }
}
