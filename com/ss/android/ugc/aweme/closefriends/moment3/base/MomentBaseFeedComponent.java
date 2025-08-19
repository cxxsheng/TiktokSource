package com.ss.android.ugc.aweme.closefriends.moment3.base;

import X.C1402880mV9;
import X.C1404550mXq;
import X.C1404600mXv;
import X.C551480LdH;
import X.InterfaceC1400660mRZ;
import X.InterfaceC1400690mRc;
import X.InterfaceC1403350mVu;
import X.InterfaceC1403360mVv;
import X.InterfaceC1403840mWh;
import X.InterfaceC1404590mXu;
import X.InterfaceC1404620mXx;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.MomentFeedContext;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.view.MomentFeedListFragmentPanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class MomentBaseFeedComponent extends AbsFeedComponent implements InterfaceC1404590mXu, InterfaceC1403360mVv {
    public final C1404550mXq j;
    public final CompositeDisposable k;
    public final List<Function0<Unit>> l;

    /* renamed from: m, reason: collision with root package name */
    public C1404600mXv f8925m;
    public final C1404550mXq n;

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1403360mVv LIZLLL() {
        return this.j.LIZLLL();
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1400660mRZ LJIIIIZZ() {
        return this.j.LJIIIIZZ();
    }

    @Override // X.InterfaceC1404590mXu
    public final MomentFeedPageParam LJIIJ() {
        return this.j.LJIIJ();
    }

    @Override // X.InterfaceC1404590mXu
    public final IMomentPageFloorViewModel LJIILIIL() {
        return this.j.LJIILIIL();
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1404620mXx LJIILJJIL() {
        return this.j.LJIILJJIL();
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1659530tB6 LJJIFFI() {
        return this.j.LJJIFFI();
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1403360mVv LJJIJ() {
        return this.j.LJJIJ();
    }

    @Override // X.InterfaceC1403360mVv
    public final ViewModelProvider LJJIJIIJI() {
        return this.j.LJJIJIIJI();
    }

    @Override // X.InterfaceC1403360mVv
    public final ViewModelProvider LJJJJLL() {
        return this.j.LJJJJLL();
    }

    @Override // X.InterfaceC1404590mXu
    public final C1402880mV9 LJJLI() {
        return this.j.LJJLI();
    }

    public abstract void LJL(LifecycleOwner lifecycleOwner);

    @Override // X.InterfaceC1403360mVv
    public final AppCompatActivity LLFII() {
        return this.j.LLFII();
    }

    @Override // X.InterfaceC1403360mVv
    public final AppCompatActivity activity() {
        return this.j.activity();
    }

    @Override // X.InterfaceC1403360mVv
    public final FragmentManager fragmentManager() {
        return this.j.fragmentManager();
    }

    @Override // X.InterfaceC1403360mVv
    public final LifecycleOwner lifecycleOwner() {
        return this.j.lifecycleOwner();
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1403840mWh LIZ() {
        return this.j.LIZ();
    }

    @Override // X.InterfaceC1403360mVv
    public final Fragment LJLLILLLL() {
        return this.j.LJLLILLLL();
    }

    @Override // X.InterfaceC1403360mVv
    public final Fragment LLF() {
        return this.j.LLF();
    }

    @Override // X.InterfaceC1403360mVv
    public final Context requireContext() {
        return this.j.LLFII();
    }

    public final InterfaceC1400690mRc LJJZ() {
        C1402880mV9 c1402880mV9LJJLI;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (c1402880mV9LJJLI = LJJLI()) != null) {
            return c1402880mV9LJJLI.Yk1(currentAweme);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDetach() {
        C1404600mXv c1404600mXv;
        MomentFeedListFragmentPanel momentFeedListFragmentPanel;
        if ((this instanceof InterfaceC1403350mVu) && (c1404600mXv = this.f8925m) != null && (momentFeedListFragmentPanel = c1404600mXv.LIZ) != null) {
            ((ArrayList) momentFeedListFragmentPanel.p2).remove(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onDestroy() {
        this.k.dispose();
        this.k.clear();
        Iterator<Function0<Unit>> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        ((ArrayList) this.l).clear();
    }

    public MomentBaseFeedComponent(InterfaceC1659530tB6 context) {
        C1404550mXq c1404550mXq = new C1404550mXq();
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        this.j = c1404550mXq;
        this.k = new CompositeDisposable();
        this.l = new ArrayList();
        this.n = c1404550mXq;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            LJL(viewLifecycleOwner);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onAttach(Activity activity, Fragment fragment) throws Exception {
        MomentFeedContext momentFeedContext;
        MomentFeedListFragmentPanel momentFeedListFragmentPanel;
        C1404600mXv c1404600mXv = (C1404600mXv) C551480LdH.LIZJ(LJJLIIJ(), "MomentFeedExtHelper");
        this.f8925m = c1404600mXv;
        if ((this instanceof InterfaceC1403350mVu) && c1404600mXv != null && (momentFeedListFragmentPanel = c1404600mXv.LIZ) != null) {
            ((ArrayList) momentFeedListFragmentPanel.p2).add(this);
        }
        C1404550mXq c1404550mXq = this.j;
        C1404600mXv c1404600mXv2 = this.f8925m;
        if (c1404600mXv2 != null && (momentFeedContext = c1404600mXv2.LIZJ) != null) {
            c1404550mXq.getClass();
            c1404550mXq.a = momentFeedContext;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("momentFeedContext not ready, ");
            sb.append(this);
            throw new Exception(StringBuilderCache.release(sb));
        }
    }
}
