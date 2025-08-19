package com.ss.android.ugc.aweme.familiar.friends_story.logic;

import X.AbstractC1025460cgP;
import X.C1025430cgM;
import X.InterfaceC972203kL;
import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class StoryListLogicWrapper extends AbstractC1025460cgP {
    public final InterfaceC972203kL b;
    public final List<AbstractC1025460cgP> c;

    @Override // X.AbstractC1025460cgP
    public final void LIZIZ() {
        LJIIIIZZ(AFLambdaS412S0000000_52.get$arr$(31));
    }

    @Override // X.AbstractC1025460cgP
    public final void LIZLLL() {
        LJIIIIZZ(AFLambdaS412S0000000_52.get$arr$(33));
    }

    @Override // X.AbstractC1025460cgP
    public final void LJ() {
        LJIIIIZZ(AFLambdaS412S0000000_52.get$arr$(34));
    }

    @Override // X.AbstractC1025460cgP
    public final void LJFF() {
        LJIIIIZZ(AFLambdaS412S0000000_52.get$arr$(35));
    }

    @Override // X.AbstractC1025460cgP
    public final void LJI() {
        LJIIIIZZ(AFLambdaS412S0000000_52.get$arr$(36));
    }

    @Override // X.AbstractC1025460cgP
    public final void LIZJ() {
        LJIIIIZZ(AFLambdaS412S0000000_52.get$arr$(32));
        ((ArrayList) this.c).clear();
    }

    @Override // X.AbstractC1025460cgP
    public final void LIZ() {
        List<AbstractC1025460cgP> list = this.c;
        InterfaceC972203kL context = this.b;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_familiar_story_IStoryFlowLogicFactory = MonsterSingleTon.com_ss_android_ugc_aweme_familiar_story_IStoryFlowLogicFactory(false);
        if (setCom_ss_android_ugc_aweme_familiar_story_IStoryFlowLogicFactory != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setCom_ss_android_ugc_aweme_familiar_story_IStoryFlowLogicFactory) {
                ((IStoryFlowLogicFactory) obj).LIZIZ(context);
                arrayList.add(obj);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ArrayList) list).add(((IStoryFlowLogicFactory) it.next()).LIZ(context));
            }
        }
        LJIIIIZZ(AFLambdaS412S0000000_52.get$arr$(30));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryListLogicWrapper(C1025430cgM context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.c = new ArrayList();
    }

    @Override // X.AbstractC1025460cgP
    public final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<AbstractC1025460cgP> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJII(view);
        }
    }

    public final void LJIIIIZZ(Function1<? super AbstractC1025460cgP, Unit> function1) {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }
}
