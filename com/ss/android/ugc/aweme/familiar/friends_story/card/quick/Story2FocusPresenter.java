package com.ss.android.ugc.aweme.familiar.friends_story.card.quick;

import X.AbstractC1078480e3v;
import X.C03E1;
import X.C1078470e3u;
import X.C1677760teV;
import X.InterfaceC973003kT;
import X.InterfaceC987503mo;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2FocusPresenter extends AbstractC1078480e3v {
    @Override // X.AbstractC1078480e3v
    public final void unBind() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unBind: aid = ");
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
    }

    public final void X() {
        Boolean boolValueOf;
        Object value;
        Object value2;
        MutableLiveData mutableLiveDataE91;
        MutableLiveData mutableLiveDataQj;
        InterfaceC973003kT interfaceC973003kT = this.f2925m;
        String aid = null;
        if (interfaceC973003kT != null) {
            boolValueOf = Boolean.valueOf(interfaceC973003kT.getCanPlay());
        } else {
            boolValueOf = null;
        }
        InterfaceC973003kT interfaceC973003kT2 = this.f2925m;
        if (interfaceC973003kT2 != null && (mutableLiveDataQj = interfaceC973003kT2.qj()) != null) {
            value = mutableLiveDataQj.getValue();
        } else {
            value = null;
        }
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (mutableLiveDataE91 = interfaceC987503mo.e91()) != null) {
            value2 = mutableLiveDataE91.getValue();
        } else {
            value2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("story2_focus_pre: calOnFocusPlayerContent: aid = ");
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        sb.append(", this.hashcode = ");
        sb.append(hashCode());
        sb.append(", isFragmentVisible = ");
        sb.append(value);
        sb.append(", hasFocus = ");
        sb.append(value2);
        sb.append(", canPlay = ");
        sb.append(boolValueOf);
        C1677760teV.LIZ(StringBuilderCache.release(sb));
        if (value != null && value2 != null) {
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(value2, bool) && Intrinsics.areEqual(boolValueOf, bool)) {
                InterfaceC987503mo interfaceC987503mo2 = this.k;
                if (interfaceC987503mo2 != null) {
                    interfaceC987503mo2.d01(true);
                    return;
                }
                return;
            }
            InterfaceC987503mo interfaceC987503mo3 = this.k;
            if (interfaceC987503mo3 == null) {
                return;
            }
            interfaceC987503mo3.d01(false);
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        String aid;
        super.T(c1078470e3u);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind: aid = ");
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveDataQj;
        MutableLiveData mutableLiveDataE91;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (mutableLiveDataE91 = interfaceC987503mo.e91()) != null) {
            mutableLiveDataE91.observe(fragment, new C03E1(new ALambdaS885S0100000_1(this, 108)));
        }
        InterfaceC973003kT interfaceC973003kT = this.f2925m;
        if (interfaceC973003kT != null && (mutableLiveDataQj = interfaceC973003kT.qj()) != null) {
            mutableLiveDataQj.observe(fragment, new C03E1(new ALambdaS885S0100000_1(this, 109)));
        }
    }
}
