package com.ss.android.ugc.pendant.pendant_optimize.component;

import X.AbstractC1130440fPj;
import X.AbstractC1133610fUq;
import X.InterfaceC1126290fJ2;
import X.InterfaceC1126420fJF;
import X.InterfaceC1126510fJO;
import X.InterfaceC1136760fZv;
import android.app.Activity;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public abstract class AbsBlockComponent<T extends AbstractC1130440fPj> extends AbstractC1133610fUq {
    public abstract BlockType LJJLJ();

    public abstract T LLLFF(ViewGroup viewGroup, InterfaceC1136760fZv interfaceC1136760fZv);

    public final List<T> LLLLLIL() {
        return this.a.LJL(LJJLIIJ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsBlockComponent(InterfaceC1126290fJ2 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final AbstractC1130440fPj LLLLJ(InterfaceC1126510fJO interfaceC1126510fJO) {
        AbstractC1130440fPj abstractC1130440fPj;
        if (interfaceC1126510fJO == null || (abstractC1130440fPj = (AbstractC1130440fPj) interfaceC1126510fJO.LJIILIIL(LJJLIIJ())) == null) {
            return LLLIIL(interfaceC1126510fJO);
        }
        return abstractC1130440fPj;
    }

    public final InterfaceC1126510fJO LLIFFJFJJ(Activity activity) {
        List listLLJL;
        InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) this.a.query(InterfaceC1126420fJF.class);
        Object obj = null;
        if (interfaceC1126420fJF == null || (listLLJL = interfaceC1126420fJF.LLJL()) == null) {
            return null;
        }
        Iterator it = listLLJL.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(UIExtKt.getActivity(((InterfaceC1126510fJO) next).getView()), activity)) {
                obj = next;
                break;
            }
        }
        return (InterfaceC1126510fJO) obj;
    }

    public final T LLLIIL(InterfaceC1126510fJO interfaceC1126510fJO) {
        InterfaceC1126420fJF interfaceC1126420fJF;
        if (interfaceC1126510fJO == null && ((interfaceC1126420fJF = (InterfaceC1126420fJF) this.a.query(InterfaceC1126420fJF.class)) == null || (interfaceC1126510fJO = interfaceC1126420fJF.getTopView()) == null)) {
            return null;
        }
        return (T) interfaceC1126510fJO.LJJLIIJ(LJJLIIJ(), LJJLJ(), new ALambdaS962S0100000_25(this, 25), this instanceof WatchVideoTaskComponent);
    }

    public final T LLLLL(boolean z) {
        InterfaceC1126510fJO topView;
        T t2 = (T) this.a.LJIILIIL(LJJLIIJ());
        if (z && t2 == null) {
            InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) this.a.query(InterfaceC1126420fJF.class);
            if (interfaceC1126420fJF != null) {
                topView = interfaceC1126420fJF.getTopView();
            } else {
                topView = null;
            }
            return (T) LLLIIL(topView);
        }
        return t2;
    }
}
