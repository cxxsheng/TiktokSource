package com.ss.android.ugc.aweme.homepage.bubble.popview;

import X.AbstractC1022410cbU;
import X.C0LNW;
import X.C112J;
import X.C1791600wc7;
import X.C19277110Na;
import X.C1BTK;
import X.C1BUJ;
import X.C1BXY;
import X.C1FBU;
import X.C1FBX;
import X.C1FBZ;
import X.C2254751D6w;
import X.C2266561Dgp;
import X.C2301211Evc;
import X.C23597096i;
import X.C856600XcF;
import X.InterfaceC1005100c9Z;
import X.InterfaceC1790950wb4;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.popviewmanager.triggerbarrier.PopViewShowingManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.HomePageTabBubbleShowJudgeExp;
import com.ss.android.ugc.aweme.homepage.bubble.ability.listener.FailType;
import com.ss.android.ugc.aweme.homepage.bubble.expr.HomeBubbleSupportScrollTab;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HomePageTabBubblePopViewTask extends SimpleCustomPopViewTask {
    public C1FBZ a;
    public DuxPopover b;
    public String c;

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.AbstractC19821912aE
    public final void dismiss() {
        C1FBZ c1fbz;
        super.dismiss();
        DuxPopover duxPopover = this.b;
        if (duxPopover != null && duxPopover.isShowing() && duxPopover.LJFF() && (c1fbz = this.a) != null) {
            c1fbz.onDismiss();
        }
        this.a = null;
    }

    public final void LJI(C112J c112j, C2301211Evc c2301211Evc) {
        int iDp2px = DuxUnitExtensionKt.dp2px(c2301211Evc.LIZLLL);
        DuxPopover duxPopover = this.b;
        Intrinsics.checkNotNull(duxPopover);
        Context context = c112j.LIZ;
        View view = c2301211Evc.LIZ;
        if (view == null) {
            return;
        }
        C23597096i.LIZ(duxPopover, context, view, c2301211Evc.LIZJ, iDp2px);
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        InterfaceC1005100c9Z interfaceC1005100c9Z;
        InterfaceC1005100c9Z interfaceC1005100c9Z2;
        AbstractC1022410cbU abstractC1022410cbU;
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        if (toState == PopViewState.ON_IGNORED) {
            if (this.c != null) {
                return;
            }
            HomePageTabTrigger homePageTabTrigger = HomePageTabTrigger.LIZ;
            homePageTabTrigger.getClass();
            C1FBX c1fbx = (C1FBX) PopViewManager.LIZLLL(C0LNW.LIZ(homePageTabTrigger));
            if (c1fbx != null && (abstractC1022410cbU = c1fbx.LIZ) != null) {
                PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
                Collection collectionValues = PopViewShowingManager.LIZIZ().values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                abstractC1022410cbU.LJIJJLI = new C1FBU(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toList(collectionValues), ", ", null, null, 0, null, AFLambdaS397S0000000_39.get$arr$(222), 30, null));
            }
            FailType failType = FailType.HAS_OTHER_POPUP_WINDOW_SHOWING;
            this.c = failType.getMessage();
            C1FBZ c1fbz = this.a;
            if (c1fbz == null) {
                if (c1fbx != null && (interfaceC1005100c9Z2 = c1fbx.LIZIZ) != null) {
                    interfaceC1005100c9Z2.onFail(failType.getMessage());
                    return;
                }
                return;
            }
            c1fbz.onFail(failType.getMessage());
            this.a = null;
            return;
        }
        if (toState != PopViewState.ON_FAILED || this.c != null) {
            return;
        }
        FailType failType2 = FailType.POPVIEW_FAIL;
        this.c = failType2.getMessage();
        C1FBZ c1fbz2 = this.a;
        if (c1fbz2 == null) {
            HomePageTabTrigger homePageTabTrigger2 = HomePageTabTrigger.LIZ;
            homePageTabTrigger2.getClass();
            C1FBX c1fbx2 = (C1FBX) PopViewManager.LIZLLL(C0LNW.LIZ(homePageTabTrigger2));
            if (c1fbx2 != null && (interfaceC1005100c9Z = c1fbx2.LIZIZ) != null) {
                interfaceC1005100c9Z.onFail(failType2.getMessage());
                return;
            }
            return;
        }
        c1fbz2.onFail(failType2.getMessage());
        this.a = null;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(final C112J context, C856600XcF wrapper) {
        String str;
        String strU5;
        String strHo0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        HomePageTabTrigger homePageTabTrigger = HomePageTabTrigger.LIZ;
        homePageTabTrigger.getClass();
        final C1FBX c1fbx = (C1FBX) PopViewManager.LIZLLL(C0LNW.LIZ(homePageTabTrigger));
        if (c1fbx == null) {
            C1BUJ.LIZIZ.LIZ("Bubble", "HomePageTabBubblePopViewTask showPopView failed by params empty.");
            wrapper.LIZJ();
            return;
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageTabBubblePopViewTask showPopView.\ttabId:");
        sb.append(c1fbx.LIZ.LIZ);
        sb.append("\tcomponentId:");
        sb.append(c1fbx.LIZ.LIZIZ);
        sb.append("\tbizId:");
        sb.append(c1fbx.LIZ.LJFF);
        sb.append("\tblocked:");
        sb.append(c1fbx.LIZ.LJ);
        c1buj.LIZLLL("Bubble", StringBuilderCache.release(sb));
        AbstractC1022410cbU abstractC1022410cbU = c1fbx.LIZ;
        final String str2 = abstractC1022410cbU.LIZ;
        Integer num = abstractC1022410cbU.LJIIJJI;
        final C1FBZ c1fbz = new C1FBZ(c1fbx, this, wrapper);
        this.a = c1fbz;
        C2266561Dgp.LIZ.getClass();
        final C2301211Evc c2301211EvcLJIIIIZZ = C2266561Dgp.LJIIIIZZ(context, str2, abstractC1022410cbU, c1fbz, num);
        if (c2301211EvcLJIIIIZZ == null) {
            wrapper.LIZJ();
            return;
        }
        if (C2254751D6w.LIZIZ.LIZIZ() && !HomePageTabBubbleShowJudgeExp.LIZ(c1fbx.LIZ.LIZ)) {
            if (!TextUtils.isEmpty(c1fbx.LIZ.LJFF)) {
                str = c1fbx.LIZ.LJFF;
            } else {
                str = str2;
            }
            String str3 = "";
            if (TextUtils.isEmpty(c1fbx.LIZ.LIZIZ)) {
                AbstractC1022410cbU abstractC1022410cbU2 = c1fbx.LIZ;
                C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
                if (homeTabPzAbility == null || (strHo0 = homeTabPzAbility.Ho0(2, str)) == null) {
                    strHo0 = "";
                }
                abstractC1022410cbU2.getClass();
                abstractC1022410cbU2.LIZIZ = strHo0;
            }
            String[] strArr = new String[2];
            strArr[0] = str;
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            C1BXY homeTabPzAbility2 = ezHomePage.getHomeTabPzAbility();
            if (homeTabPzAbility2 != null && (strU5 = homeTabPzAbility2.U5(c2301211EvcLJIIIIZZ.LIZIZ)) != null) {
                str3 = strU5;
            }
            strArr[1] = str3;
            List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) strArr);
            C1BXY homeTabPzAbility3 = ezHomePage.getHomeTabPzAbility();
            if (homeTabPzAbility3 != null) {
                AbstractC1022410cbU abstractC1022410cbU3 = c1fbx.LIZ;
                homeTabPzAbility3.sp0(str2, abstractC1022410cbU3.LIZIZ, listListOf, abstractC1022410cbU3.LJIILL, new Function2<C1791600wc7, InterfaceC1790950wb4, Unit>() { // from class: com.ss.android.ugc.aweme.homepage.bubble.popview.HomePageTabBubblePopViewTask.showPopView.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
                    @Override // kotlin.jvm.functions.Function2
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C1791600wc7 r7, X.InterfaceC1790950wb4 r8) {
                        /*
                            Method dump skipped, instructions count: 249
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.bubble.popview.HomePageTabBubblePopViewTask.AnonymousClass1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                });
                return;
            }
            return;
        }
        DuxPopover duxPopoverLJFF = LJFF(str2, context, c1fbx, c1fbz);
        this.b = duxPopoverLJFF;
        if (duxPopoverLJFF == null) {
            c1fbz.onFail(FailType.BUBBLE_CREATE_FAIL.getMessage());
            return;
        }
        if (c2301211EvcLJIIIIZZ.LIZIZ instanceof C1BTK) {
            AbstractC1022410cbU abstractC1022410cbU4 = c1fbx.LIZ;
            if (abstractC1022410cbU4.LJIIJ && HomeBubbleSupportScrollTab.LIZ(abstractC1022410cbU4.LIZIZ)) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    topTabAbility.scrollToShowTabWhenItHide(str2);
                }
                ThreadUtils.runOnUiThread(new Runnable(context, c1fbx, c2301211EvcLJIIIIZZ, c1fbz) { // from class: X.1FBa
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ C112J b;
                    public final /* synthetic */ C2301211Evc c;

                    {
                        this.c = c2301211EvcLJIIIIZZ;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJI(this.b, this.c);
                    }
                });
                return;
            }
        }
        LJI(context, c2301211EvcLJIIIIZZ);
    }

    public static DuxPopover LJFF(String str, C112J c112j, C1FBX c1fbx, InterfaceC1005100c9Z interfaceC1005100c9Z) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        boolean zBooleanValue4;
        C19277110Na c19277110Na = C19277110Na.LIZ;
        Context context = c112j.LIZ;
        AbstractC1022410cbU abstractC1022410cbU = c1fbx.LIZ;
        c19277110Na.getClass();
        View viewLIZ = C19277110Na.LIZ(context, abstractC1022410cbU);
        if (viewLIZ != null) {
            Context context2 = c112j.LIZ;
            AbstractC1022410cbU abstractC1022410cbU2 = c1fbx.LIZ;
            int i = abstractC1022410cbU2.LIZJ;
            boolean z = abstractC1022410cbU2.LIZLLL;
            Integer num = abstractC1022410cbU2.LJI;
            Float f = abstractC1022410cbU2.LJIIIIZZ;
            boolean z2 = abstractC1022410cbU2.LJIIIZ;
            Boolean bool = abstractC1022410cbU2.LJIIZILJ;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Boolean bool2 = c1fbx.LIZ.LJIJ;
            if (bool2 != null) {
                zBooleanValue2 = bool2.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            Boolean bool3 = c1fbx.LIZ.LJIJI;
            if (bool3 != null) {
                zBooleanValue3 = bool3.booleanValue();
            } else {
                zBooleanValue3 = false;
            }
            Boolean bool4 = c1fbx.LIZ.LJIJJ;
            if (bool4 != null) {
                zBooleanValue4 = bool4.booleanValue();
            } else {
                zBooleanValue4 = false;
            }
            return C2266561Dgp.LIZ(context2, str, i, z, viewLIZ, interfaceC1005100c9Z, num, f, z2, zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4);
        }
        return null;
    }
}
