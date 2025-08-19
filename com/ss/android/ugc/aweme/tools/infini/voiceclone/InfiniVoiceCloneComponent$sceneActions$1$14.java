package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import X.C0GU1;
import X.C1392720mEl;
import X.C2316521FfD;
import X.C676260QXt;
import X.C677850Qbc;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS111S1200000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniVoiceCloneComponent$sceneActions$1$14 extends FunctionReferenceImpl implements Function3<String, Function1<? super Integer, ? extends Unit>, Function1<? super Integer, ? extends Unit>, Unit> {
    public InfiniVoiceCloneComponent$sceneActions$1$14(Object obj) {
        super(3, obj, InfiniVoiceCloneComponent.class, "updateVoiceName", "updateVoiceName(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, Function1<? super Integer, ? extends Unit> function1, Function1<? super Integer, ? extends Unit> function12) {
        invoke2(str, (Function1<? super Integer, Unit>) function1, (Function1<? super Integer, Unit>) function12);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, Function1<? super Integer, Unit> p1, final Function1<? super Integer, Unit> p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        InfiniVoiceCloneComponent infiniVoiceCloneComponent = (InfiniVoiceCloneComponent) this.receiver;
        if (!NetworkUtils.isNetworkAvailable(infiniVoiceCloneComponent.getActivity())) {
            FragmentActivity activity = infiniVoiceCloneComponent.getActivity();
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = infiniVoiceCloneComponent.getActivity().getString(R.string.__res_0x7f1120f5);
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
            p2.invoke(-1);
            return;
        }
        VoiceCloneHelper voiceCloneHelper = infiniVoiceCloneComponent.k;
        Long l = infiniVoiceCloneComponent.p;
        ALambdaS111S1200000_29 aLambdaS111S1200000_29 = new ALambdaS111S1200000_29(infiniVoiceCloneComponent, (InfiniVoiceCloneComponent) p0, (String) p1, (Function1<? super Integer, Unit>) 8);
        Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneComponent$updateVoiceName$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                p2.invoke(Integer.valueOf(num.intValue()));
                return Unit.INSTANCE;
            }
        };
        voiceCloneHelper.getClass();
        C0GU1 c0gu1 = (C0GU1) voiceCloneHelper.LIZ.getValue();
        String strLJJLIIIJJIZ = C2316521FfD.LJJLIIIJJIZ();
        Intrinsics.checkNotNullExpressionValue(strLJJLIIIJJIZ, "getAppId(...)");
        c0gu1.LJJJJJL(Long.parseLong(strLJJLIIIJJIZ), String.valueOf(l), p0, new C1392720mEl(function1, aLambdaS111S1200000_29));
    }
}
