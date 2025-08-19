package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my;

import X.C039G;
import X.C0O4K;
import X.C1075160dyZ;
import X.C11ET;
import X.C11EU;
import X.C19287610Rb;
import X.C19290810Sh;
import X.C19295510Uc;
import X.C19500911Bc;
import X.C1DZD;
import X.InterfaceC19307810Yv;
import X.InterfaceC19501011Bd;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideState;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideViewModel;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;

/* loaded from: classes33.dex */
public final class PostTabPublishGuideComponent extends AbsTabComponent implements InterfaceC19501011Bd, Disposable {
    public static final /* synthetic */ Collection p;
    public View f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11877m;
    public boolean n;
    public final /* synthetic */ C1075160dyZ e = new C1075160dyZ();
    public PublishGuidePosition o = PublishGuidePosition.BOTTOM;

    static {
        ArrayList arrayList = new ArrayList(2);
        p = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // X.InterfaceC19501011Bd
    public final void De1() {
        this.l = true;
    }

    @Override // X.InterfaceC19501011Bd
    public final void Qy0() {
        this.k = true;
    }

    @Override // X.InterfaceC19501011Bd
    public final void X1() {
        this.j = true;
    }

    @Override // X.InterfaceC19501011Bd
    public final void Xu0() {
        this.f11877m = true;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.e.dispose();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return p;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.e.isDisposed();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabPublishGuideComponent";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PublishGuidePosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PublishGuidePosition[] $VALUES;
        public static final PublishGuidePosition BOTTOM;
        public static final PublishGuidePosition UP;
        public static final PublishGuidePosition UP_INSPIRATION;
        public final String logStr;

        public static EnumEntries<PublishGuidePosition> getEntries() {
            return $ENTRIES;
        }

        public final String getLogStr() {
            return this.logStr;
        }

        public static PublishGuidePosition[] values() {
            return (PublishGuidePosition[]) $VALUES.clone();
        }

        static {
            PublishGuidePosition publishGuidePosition = new PublishGuidePosition("BOTTOM", 0, "bottom");
            BOTTOM = publishGuidePosition;
            PublishGuidePosition publishGuidePosition2 = new PublishGuidePosition("UP", 1, "up");
            UP = publishGuidePosition2;
            PublishGuidePosition publishGuidePosition3 = new PublishGuidePosition("UP_INSPIRATION", 2, "up_inspiration");
            UP_INSPIRATION = publishGuidePosition3;
            PublishGuidePosition[] publishGuidePositionArr = {publishGuidePosition, publishGuidePosition2, publishGuidePosition3};
            $VALUES = publishGuidePositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(publishGuidePositionArr);
        }

        public static PublishGuidePosition valueOf(String str) {
            return (PublishGuidePosition) Enum.valueOf(PublishGuidePosition.class, str);
        }

        public PublishGuidePosition(String str, int i, String str2) {
            this.logStr = str2;
        }
    }

    @Override // X.InterfaceC19501011Bd
    public final boolean QN0() {
        return this.i;
    }

    @Override // X.InterfaceC19501011Bd
    public final void LJJIIZ() {
        if (this.h) {
            this.h = false;
            this.i = true;
        }
        this.j = true;
    }

    @Override // X.InterfaceC19501011Bd
    public final void dismiss() {
        InterfaceC19307810Yv interfaceC19307810Yv;
        C1DZD c1dzdPy;
        ViewGroup viewGroupRd;
        View view = this.f;
        if (view != null && (interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class)) != null && (c1dzdPy = interfaceC19307810Yv.py()) != null && (viewGroupRd = c1dzdPy.rd()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupRd, view);
        }
    }

    public final C11ET LJIIIZ() {
        PandaMyRoot pandaMyRoot;
        MyProfileGuideWidget myProfileGuideWidget;
        MyProfileGuideState myProfileGuideStateLJ;
        List<C19500911Bc> profileTip;
        Object next;
        C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this.b);
        if (c19290810ShLIZIZ == null || (pandaMyRoot = (PandaMyRoot) c19290810ShLIZIZ.LIZIZ(PandaMyRoot.class)) == null || (myProfileGuideWidget = pandaMyRoot.x) == null || (myProfileGuideStateLJ = myProfileGuideWidget.LJ()) == null || (profileTip = myProfileGuideStateLJ.getProfileTip()) == null) {
            return null;
        }
        Iterator<T> it = profileTip.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C19500911Bc c19500911Bc = (C19500911Bc) next;
                if (c19500911Bc != null && c19500911Bc.LIZJ() == 200) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C19500911Bc c19500911Bc2 = (C19500911Bc) next;
        if (c19500911Bc2 == null) {
            return null;
        }
        return c19500911Bc2.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0160  */
    /* JADX WARN: Type inference failed for: r0v74, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC19501011Bd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Xh() {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabPublishGuideComponent.Xh():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a4  */
    @Override // X.InterfaceC19501011Bd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void lJ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabPublishGuideComponent.lJ():void");
    }

    public final void LJIIL(int i) {
        int itemCount;
        boolean z;
        String strLIZ;
        String str;
        C1DZD c1dzdPy;
        C11ET c11etLJIIIZ = LJIIIZ();
        if (c11etLJIIIZ == null) {
            return;
        }
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        PostAwemeAdapter awemeAdapter = null;
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null) {
            awemeAdapter = c1dzdPy.getAwemeAdapter();
        }
        if (awemeAdapter != null) {
            itemCount = awemeAdapter.getItemCount();
        } else {
            itemCount = 0;
        }
        if (itemCount <= 0) {
            z = true;
        } else {
            z = false;
        }
        if (i != 2) {
            strLIZ = "";
            if (i != 3) {
                if (i != 4) {
                    if (i != 7) {
                        str = "";
                    } else {
                        strLIZ = C19295510Uc.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{c11etLJIIIZ.LJIIL(), c11etLJIIIZ.LJIIJJI()}));
                        str = "icon";
                    }
                } else {
                    str = "close";
                }
            } else {
                str = "cover";
            }
        } else {
            strLIZ = C19295510Uc.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{c11etLJIIIZ.LJIIJJI(), c11etLJIIIZ.LJIIL()}));
            str = "btn";
        }
        C11EU.LJI(C11EU.LIZ, c11etLJIIIZ, str, strLIZ, z, this.o, 0, 32);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078 A[PHI: r4
      0x0078: PHI (r4v4 com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType) = 
      (r4v3 com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType)
      (r4v2 com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType)
      (r4v1 com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType)
     binds: [B:48:0x00d4, B:43:0x00c5, B:25:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC19501011Bd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void jx0(int r11, X.C11ET r12) {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.profile.api.ProfileTipActionType r3 = com.ss.android.ugc.aweme.profile.api.ProfileTipActionType.ACTION_SHOW
            r0 = 1
            switch(r11) {
                case 1: goto L59;
                case 2: goto L4d;
                case 3: goto L4d;
                case 4: goto L40;
                case 5: goto L3b;
                case 6: goto L32;
                case 7: goto L4d;
                case 8: goto L27;
                default: goto L6;
            }
        L6:
            r1 = 0
        L8:
            androidx.fragment.app.Fragment r0 = r10.b
            X.10Sh r4 = X.C19287610Rb.LIZIZ(r0)
            if (r4 == 0) goto L26
            java.lang.Class<com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot> r0 = com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot.class
            X.10TV r4 = r4.LIZIZ(r0)
            com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot r4 = (com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot) r4
            if (r4 == 0) goto L26
            java.lang.String r0 = "actionType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget r0 = r4.x
            if (r0 == 0) goto L26
            r0.LJIILLIIL(r12, r3, r1)
        L26:
            return
        L27:
            com.ss.android.ugc.aweme.profile.api.ProfileTipActionType r3 = com.ss.android.ugc.aweme.profile.api.ProfileTipActionType.ACTION_CLICK
            long r1 = java.lang.System.currentTimeMillis()
            r10.h = r0
            r10.g = r0
            goto L8
        L32:
            com.ss.android.ugc.aweme.profile.api.ProfileTipActionType r3 = com.ss.android.ugc.aweme.profile.api.ProfileTipActionType.ACTION_CLICK
            long r1 = java.lang.System.currentTimeMillis()
            r10.g = r0
            goto L8
        L3b:
            r0 = 2
            r10.LJIIL(r0)
            goto L6
        L40:
            com.ss.android.ugc.aweme.profile.api.ProfileTipActionType r3 = com.ss.android.ugc.aweme.profile.api.ProfileTipActionType.ACTION_CLOSE
            long r1 = java.lang.System.currentTimeMillis()
            r10.g = r0
            r0 = 4
            r10.LJIIL(r0)
            goto L8
        L4d:
            com.ss.android.ugc.aweme.profile.api.ProfileTipActionType r3 = com.ss.android.ugc.aweme.profile.api.ProfileTipActionType.ACTION_CLICK
            long r1 = java.lang.System.currentTimeMillis()
            r10.g = r0
            r10.LJIIL(r11)
            goto L8
        L59:
            if (r12 == 0) goto L88
            X.11Be r0 = r12.LJIILLIIL()
            r5 = 0
            if (r0 == 0) goto Ld7
            int r0 = r0.LIZIZ()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L6a:
            com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType r4 = com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType.PastMemorySubType_ANNIVERASARY
            int r1 = r4.getType()
            if (r2 == 0) goto Lb9
            int r0 = r2.intValue()
            if (r0 != r1) goto Lb9
        L78:
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncService r2 = r0.asyncSpi(r5)
            kotlin.jvm.internal.ALambdaS485S0200000_12 r1 = new kotlin.jvm.internal.ALambdaS485S0200000_12
            r0 = 256(0x100, float:3.59E-43)
            r1.<init>(r12, r4, r0)
            r2.execute(r1)
        L88:
            X.11ET r5 = r10.LJIIIZ()
            if (r5 == 0) goto L6
            java.lang.Class<X.10Yv> r0 = X.InterfaceC19307810Yv.class
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r10.LIZJ(r0)
            X.10Yv r0 = (X.InterfaceC19307810Yv) r0
            r8 = 0
            if (r0 == 0) goto Lb7
            X.1DZD r0 = r0.py()
            if (r0 == 0) goto Lb7
            com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter r0 = r0.getAwemeAdapter()
            if (r0 == 0) goto Lb7
            int r0 = r0.getItemCount()
            if (r0 <= 0) goto Lb7
            r6 = 0
        Lac:
            X.11EU r4 = X.C11EU.LIZ
            com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabPublishGuideComponent$PublishGuidePosition r7 = r10.o
            r9 = 8
            X.C11EU.LJII(r4, r5, r6, r7, r8, r9)
            goto L6
        Lb7:
            r6 = 1
            goto Lac
        Lb9:
            com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType r4 = com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType.PastMemorySubType_MILESTONE
            int r1 = r4.getType()
            if (r2 == 0) goto Lc8
            int r0 = r2.intValue()
            if (r0 != r1) goto Lc8
            goto L78
        Lc8:
            com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType r4 = com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType.PastMemorySubType_THEME_STORY
            int r1 = r4.getType()
            if (r2 == 0) goto L88
            int r0 = r2.intValue()
            if (r0 != r1) goto L88
            goto L78
        Ld7:
            r2 = r5
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabPublishGuideComponent.jx0(int, X.11ET):void");
    }

    public final void LJIIJ(View view, int i, C11ET c11et) {
        String strLIZ;
        if (i != 2) {
            if (i != 7) {
                strLIZ = "";
            } else {
                strLIZ = C19295510Uc.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{c11et.LJIIL(), c11et.LJIIJJI()}));
            }
        } else {
            strLIZ = C19295510Uc.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{c11et.LJIIJJI(), c11et.LJIIL()}));
        }
        if (strLIZ.length() == 0) {
            PandaLog.LIZIZ("PostTabPublishGuideCom", "scheme is empty");
            return;
        }
        SmartRouter.buildRoute(view.getContext(), strLIZ).open();
        jx0(i, c11et);
        this.g = true;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        PandaMyRoot pandaMyRoot;
        MyProfileGuideWidget myProfileGuideWidget;
        MyProfileGuideViewModel myProfileGuideViewModelLJI;
        if (i == 101) {
            C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this.b);
            if (c19290810ShLIZIZ != null && (pandaMyRoot = (PandaMyRoot) c19290810ShLIZIZ.LIZIZ(PandaMyRoot.class)) != null && (myProfileGuideWidget = pandaMyRoot.x) != null && (myProfileGuideViewModelLJI = myProfileGuideWidget.LJI()) != null) {
                myProfileGuideViewModelLJI.Yk1(new ALambdaS922S0100000_38(this, 750));
                return;
            }
            return;
        }
        if (i == 102) {
            dispose();
            this.g = false;
            this.i = false;
            this.j = false;
            this.k = false;
            this.l = false;
            this.f11877m = false;
            this.f = null;
        }
    }
}
