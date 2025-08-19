package com.ss.android.ugc.aweme.comment.ui.page.ability.impl;

import X.C1053000dOp;
import X.C1053810dQ8;
import X.C1054070dQY;
import X.C1056840dV1;
import X.C1057030dVK;
import X.C1057040dVL;
import X.C1057280dVj;
import X.C1059960da3;
import X.C21629419e5;
import X.C2304211F1c;
import X.C2396821IlR;
import X.InterfaceC1057080dVP;
import X.InterfaceC2238708j8;
import android.content.Context;
import androidx.core.util.Consumer;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS137S0110000_24;
import kotlin.jvm.internal.ALambdaS200S1100000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes18.dex */
public final class CommentPageAbilityImpl implements InterfaceC1057080dVP {
    public static final /* synthetic */ int d = 0;
    public final CommentListPageFragment a;
    public CommentNestedLayout b;
    public final List<Consumer<Unit>> c;

    @Override // X.InterfaceC1057080dVP
    public final void onHide() {
        this.a.EV("other_type");
    }

    @Override // X.InterfaceC1057080dVP
    public final void show() {
        this.a.xV(C1057030dVK.LIZ);
    }

    @Override // X.InterfaceC1057080dVP
    public final String tl0() {
        return this.a.o;
    }

    @Override // X.InterfaceC1057080dVP
    public final void hide() {
        String strLJIIIZ;
        if (C2396821IlR.LIZIZ.LJIIIZ()) {
            strLJIIIZ = IPadMultiScreenDelegate.INSTANCE.LJIIIZ();
        } else {
            strLJIIIZ = "other_type";
        }
        jz(strLJIIIZ);
    }

    @Override // X.InterfaceC1057080dVP
    public final boolean isShowing() {
        CommentNestedLayout commentNestedLayout;
        if (!this.a.isVisible() || (commentNestedLayout = this.b) == null || !commentNestedLayout.LJIILL()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1057080dVP
    public final void onShow() {
        CommentListPageFragment commentListPageFragment = this.a;
        commentListPageFragment.c.LJIIJ(C1054070dQY.LIZ);
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = commentListPageFragment.l;
        if (interfaceC2238708j8 != null) {
            interfaceC2238708j8.onInternalEvent(new C21629419e5(67));
        }
    }

    @Override // X.InterfaceC1057080dVP
    public final boolean KE0() {
        CommentNestedLayout commentNestedLayout = this.b;
        if (commentNestedLayout == null) {
            return false;
        }
        if (commentNestedLayout.LJIIJ()) {
            if (commentNestedLayout.getTranslationX() != commentNestedLayout.s) {
                return false;
            }
        } else if (commentNestedLayout.getTranslationY() != commentNestedLayout.r) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1057080dVP
    public final boolean KO() {
        FragmentActivity fragmentActivity;
        Context context = this.a.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null || CommentHelper.LJ(fragmentActivity, this.a.o)) {
            return true;
        }
        SW(true, true);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    @Override // X.InterfaceC1057080dVP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1056080dTn x81() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment r0 = r4.a
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.f
            java.lang.Integer r0 = r0.getWithStingType()
            r3 = 0
            if (r0 == 0) goto L2c
            int r0 = r0.intValue()
            r2 = 111(0x6f, float:1.56E-43)
            if (r0 != r2) goto L2c
            X.0dHO r1 = X.InterfaceC1048380dHN.j2
            com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment r0 = r4.a
            r1.getClass()
            X.0dHN r0 = X.C1048390dHO.LIZ(r0)
            if (r0 == 0) goto L3e
            androidx.fragment.app.Fragment r1 = r0.Cd(r2)
        L24:
            boolean r0 = r1 instanceof X.InterfaceC1056080dTn
            if (r0 == 0) goto L2b
            r3 = r1
            X.0dTn r3 = (X.InterfaceC1056080dTn) r3
        L2b:
            return r3
        L2c:
            X.0dHO r1 = X.InterfaceC1048380dHN.j2
            com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment r0 = r4.a
            r1.getClass()
            X.0dHN r0 = X.C1048390dHO.LIZ(r0)
            if (r0 == 0) goto L3e
            androidx.fragment.app.Fragment r1 = r0.getCommentListFragment()
            goto L24
        L3e:
            r1 = r3
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.page.ability.impl.CommentPageAbilityImpl.x81():X.0dTn");
    }

    @Override // X.InterfaceC1057080dVP
    public final void J20(String str) {
        this.a.f.setBrowseRecordStatus(str);
    }

    @Override // X.InterfaceC1057080dVP
    public final void Sq(int i) {
        this.a.xV(new C1057040dVL(i));
    }

    @Override // X.InterfaceC1057080dVP
    public final void at(int i) {
        this.a.xV(new C1056840dV1(i));
    }

    public CommentPageAbilityImpl(CommentListPageFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = new ArrayList();
        C1059960da3.LIZLLL(fragment, C1057280dVj.class, new ALambdaS908S0100000_24(this, 276));
    }

    @Override // X.InterfaceC1057080dVP
    public final void onDismiss(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        CommentListPageFragment commentListPageFragment = this.a;
        commentListPageFragment.getClass();
        commentListPageFragment.c.LJIIJ(new C1053810dQ8(clickType));
    }

    @Override // X.InterfaceC1057080dVP
    public final boolean IW0(Function0<Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        String groupId = this.a.f.getGroupId();
        if (groupId == null) {
            groupId = "";
        }
        return PhotosScaleService.INSTANCE.LJIJ(iAwemeServiceLJIJI.getAwemeById(groupId), PhotoScaleScene.COMMENT, new ALambdaS855S0100000_24(function, 379));
    }

    @Override // X.InterfaceC1057080dVP
    public final void jz(String closeType) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        CommentNestedLayout commentNestedLayout = this.b;
        if (commentNestedLayout != null && commentNestedLayout.LJIIIZ()) {
            return;
        }
        if (IW0(new ALambdaS200S1100000_24(this, closeType, 3))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideByAction delay start:");
            sb.append(System.currentTimeMillis());
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            return;
        }
        CommentNestedLayout commentNestedLayout2 = this.b;
        if (commentNestedLayout2 != null) {
            commentNestedLayout2.LJII(closeType);
        }
        this.a.EV(closeType);
    }

    @Override // X.InterfaceC1057080dVP
    public final void SW(boolean z, boolean z2) {
        if (IW0(new ALambdaS137S0110000_24(this, z, 3))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideImmediately delay start:");
            sb.append(System.currentTimeMillis());
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            return;
        }
        if (z2) {
            VideoCommentPageParam pageParam = this.a.f;
            Intrinsics.checkNotNullParameter(pageParam, "pageParam");
            C2304211F1c.LIZJ("SHOW_COMMENT_LIST", pageParam.getGroupId());
            C2304211F1c.LIZJ("MOB_COMMENT_LIST", pageParam.getGroupId());
        }
        CommentNestedLayout commentNestedLayout = this.b;
        if (commentNestedLayout != null) {
            KProperty<Object>[] kPropertyArr = CommentNestedLayout.x1;
            commentNestedLayout.LJIIIIZZ(z, false);
        }
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(Unit.INSTANCE);
        }
        this.a.EV("unknown");
    }
}
