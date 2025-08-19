package com.ss.android.ugc.aweme.familiar.friends_story.card.holder;

import X.AbstractC1677700teP;
import X.AbstractC1677870teg;
import X.C02Q0;
import X.C03B7;
import X.C1025120cfr;
import X.C1056070dTm;
import X.C1068800doJ;
import X.C1666700tMf;
import X.C1677690teO;
import X.C1677710teQ;
import X.C1677720teR;
import X.C1677760teV;
import X.C1DCZ;
import X.C276530Als;
import X.InterfaceC1067450dm8;
import X.InterfaceC19380410lD;
import X.InterfaceC1992507kW;
import X.InterfaceC972203kL;
import X.InterfaceC973003kT;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.SocialExtentionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public abstract class Story2FeedBaseHolder extends AbstractC1677870teg implements LifecycleEventObserver, InterfaceC1067450dm8 {
    public final InterfaceC972203kL j;
    public final C1677690teO k;
    public final C1025120cfr l;

    /* renamed from: m, reason: collision with root package name */
    public final String f9736m;
    public C1677710teQ n;
    public final Lazy o;

    public abstract String getLogTag();

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return new C1056070dTm(this.d);
    }

    @Override // X.AbstractC1677870teg
    public final void LIZLLL() {
        C1677710teQ c1677710teQ = this.n;
        if (c1677710teQ != null) {
            c1677710teQ.e.setValue(Boolean.TRUE);
        }
    }

    @Override // X.AbstractC1677870teg
    public final void onViewAttachedToWindow() {
        C1677710teQ c1677710teQ = this.n;
        if (c1677710teQ != null) {
            c1677710teQ.c.setValue(Boolean.TRUE);
        }
    }

    @Override // X.AbstractC1677870teg
    public final void onViewDetachedFromWindow() {
        C1677710teQ c1677710teQ = this.n;
        if (c1677710teQ != null) {
            c1677710teQ.c.setValue(Boolean.FALSE);
        }
    }

    @Override // X.AbstractC1677870teg
    public final void stopPlay() {
        C1677710teQ c1677710teQ = this.n;
        if (c1677710teQ != null) {
            c1677710teQ.e.setValue(Boolean.FALSE);
        }
    }

    @Override // X.AbstractC1677870teg
    public final View h2() {
        View view;
        boolean z;
        C1677710teQ c1677710teQ = this.n;
        if (c1677710teQ != null) {
            view = c1677710teQ.i;
        } else {
            view = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append(": vh = ");
        sb.append(hashCode());
        sb.append(" getPlayerView: view is null = ");
        if (view == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1677760teV.LIZ(StringBuilderCache.release(sb));
        return view;
    }

    @Override // X.AbstractC1677870teg
    public final void j2() {
        String logTag = getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailedToRecycleView: position: ");
        sb.append(this.k.LIZ());
        sb.append(", ");
        sb.append(this.k.c);
        ALog.e(logTag, StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story2FeedBaseHolder(InterfaceC972203kL context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = context;
        this.k = new C1677690teO(this, context, this);
        this.l = new C1025120cfr();
        this.f9736m = "Story2ItemHolderFragment";
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 263));
    }

    @Override // X.AbstractC1677870teg
    public void onViewCreated(View view) {
        FragmentManager childFragmentManager;
        Intrinsics.checkNotNullParameter(view, "view");
        Fragment fragment = this.b;
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            if (C02Q0.LIZ(childFragmentManager)) {
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(this.l, this.f9736m);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            } else {
                FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction2.add(this.l, this.f9736m);
                fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
            }
        }
        C1677710teQ c1677710teQ = (C1677710teQ) ViewModelProviders.of(this.l).get(C1677710teQ.class);
        c1677710teQ.d.setValue(Boolean.FALSE);
        this.n = c1677710teQ;
        InterfaceC973003kT interfaceC973003kTLIZ = this.j.LIZ();
        if (interfaceC973003kTLIZ != null) {
            interfaceC973003kTLIZ.lJ0((C1677720teR) this.o.getValue());
        }
    }

    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        String str = this.k.g;
        String str2 = "homepage_familiar";
        if (str == null) {
            str = "homepage_familiar";
        }
        C1068800doJ.LIZ(params, "enter_from", str, InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "is_waterfall_flow", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "is_waterfall_detail", "0", InterfaceC1992507kW.LIZ);
        Aweme aweme = this.d;
        User author = null;
        if (aweme != null) {
            boolValueOf = Boolean.valueOf(aweme.isFamiliar());
        } else {
            boolValueOf = null;
        }
        C1068800doJ.LIZ(params, "is_familiar", SocialExtentionsKt.LIZIZ(boolValueOf), InterfaceC1992507kW.LIZ);
        InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
        String str3 = this.k.f;
        if (str3 != null) {
            str2 = str3;
        }
        Aweme aweme2 = this.d;
        if (aweme2 != null) {
            author = aweme2.getAuthor();
        }
        C1068800doJ.LIZ(params, "is_friend", SocialExtentionsKt.LIZIZ(Boolean.valueOf(interfaceC19380410lDLIZ.LJI(author, str2))), InterfaceC1992507kW.LIZ);
    }

    @Override // X.AbstractC1677870teg
    public void i2(int i, FamiliarFeed item) {
        int iIntValue;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(item, "item");
        item.getAweme();
        super.i2(i, item);
        C1677690teO c1677690teO = this.k;
        c1677690teO.a = this;
        c1677690teO.b = item;
        c1677690teO.c = item.getAweme();
        c1677690teO.f = this.j.getEventType();
        c1677690teO.g = this.j.getEnterFrom();
        c1677690teO.h = this.j.LJJIL();
        c1677690teO.d = this.l;
        c1677690teO.e = this.b;
        c1677690teO.i = this.g;
        c1677690teO.j = this;
        Aweme aweme = c1677690teO.c;
        if (aweme == null) {
            aweme = new Aweme();
        }
        Integer pageType = this.j.getPageType();
        if (pageType != null) {
            iIntValue = pageType.intValue();
        } else {
            iIntValue = 0;
        }
        String enterFrom = this.j.getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        c1677690teO.l = new C1666700tMf(aweme, iIntValue, enterFrom);
        c1677690teO.k = this.h;
        Fragment fragment = this.b;
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) throws JSONException {
        FragmentManager childFragmentManager;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (C276530Als.LIZ[event.ordinal()] == 1) {
            AbstractC1677700teP abstractC1677700teP = (AbstractC1677700teP) this;
            QUIManager qUIManager = abstractC1677700teP.p;
            if (qUIManager != null) {
                qUIManager.unbind(abstractC1677700teP.l2());
            }
            C1677710teQ c1677710teQ = abstractC1677700teP.n;
            if (c1677710teQ != null) {
                c1677710teQ.i = null;
            }
            Fragment fragment = abstractC1677700teP.b;
            if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(abstractC1677700teP.l);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append(":  onStateChanged: ");
        sb.append(event);
        C1677760teV.LIZ(StringBuilderCache.release(sb));
    }
}
