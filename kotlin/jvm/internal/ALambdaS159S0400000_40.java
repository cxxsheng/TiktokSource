package kotlin.jvm.internal;

import X.AbstractC19892712le;
import X.AnonymousClass1477;
import X.C146X;
import X.C147P;
import X.C14AO;
import X.C14FX;
import X.C14FZ;
import X.C1893700zGn;
import X.C1894750zIU;
import X.C20167713ou;
import X.C20167913ow;
import X.C202522146b;
import X.C20275514Fa;
import X.InterfaceC20267514By;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.feed.controller.FeedPrerenderControl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagContainer;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.ugc.aweme.LabelElement;
import com.ss.ugc.aweme.LabelImageInfo;
import com.ss.ugc.aweme.LabelTextInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes36.dex */
public class ALambdaS159S0400000_40 extends Lambda implements Function0 {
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
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS159S0400000_40 aLambdaS159S0400000_40) {
        Lazy lazy = FeedPrerenderControl.LIZ;
        FeedPrerenderControl.LIZ((IBaseListFragmentPanel) aLambdaS159S0400000_40.l2, (Aweme) aLambdaS159S0400000_40.l1, (Aweme) aLambdaS159S0400000_40.l3, (Function2) aLambdaS159S0400000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS159S0400000_40 aLambdaS159S0400000_40) {
        Lazy lazy = FeedPrerenderControl.LIZ;
        FeedPrerenderControl.LIZ((IBaseListFragmentPanel) aLambdaS159S0400000_40.l2, (Aweme) aLambdaS159S0400000_40.l1, (Aweme) aLambdaS159S0400000_40.l3, (Function2) aLambdaS159S0400000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS159S0400000_40 aLambdaS159S0400000_40) {
        Lazy lazy = FeedPrerenderControl.LIZ;
        FeedPrerenderControl.LIZ((IBaseListFragmentPanel) aLambdaS159S0400000_40.l2, (Aweme) aLambdaS159S0400000_40.l1, (Aweme) aLambdaS159S0400000_40.l3, (Function2) aLambdaS159S0400000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS159S0400000_40 aLambdaS159S0400000_40) {
        ((InterfaceC20267514By) aLambdaS159S0400000_40.l3).LJ((Aweme) aLambdaS159S0400000_40.l1, (DiggAction) aLambdaS159S0400000_40.l0, (Throwable) aLambdaS159S0400000_40.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS159S0400000_40 aLambdaS159S0400000_40) {
        ((InterfaceC20267514By) aLambdaS159S0400000_40.l3).LIZ((Aweme) aLambdaS159S0400000_40.l1, (DiggAction) aLambdaS159S0400000_40.l0, (Throwable) aLambdaS159S0400000_40.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS159S0400000_40 aLambdaS159S0400000_40) {
        TemplateTagContainer templateTagContainer = (TemplateTagContainer) aLambdaS159S0400000_40.l3;
        LabelTextInfo labelTextInfo = (LabelTextInfo) aLambdaS159S0400000_40.l2;
        LabelElement labelElement = (LabelElement) aLambdaS159S0400000_40.l1;
        List list = (List) aLambdaS159S0400000_40.l0;
        Context context = templateTagContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1894750zIU c1894750zIU = new C1894750zIU(context);
        c1894750zIU.LJIJJLI(labelTextInfo);
        List actions = C14FX.LIZ(list, labelElement.eventId);
        Intrinsics.checkNotNullParameter(actions, "actions");
        Iterator it = ((ArrayList) actions).iterator();
        while (it.hasNext()) {
            C14FZ c14fz = (C14FZ) it.next();
            if (c14fz instanceof C20275514Fa) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1894750zIU, new ACListenerS16S0200000_2(c14fz, c1894750zIU, 548));
            }
        }
        templateTagContainer.addView(c1894750zIU);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS159S0400000_40 aLambdaS159S0400000_40) {
        TemplateTagContainer templateTagContainer = (TemplateTagContainer) aLambdaS159S0400000_40.l3;
        LabelImageInfo labelImageInfo = (LabelImageInfo) aLambdaS159S0400000_40.l2;
        LabelElement labelElement = (LabelElement) aLambdaS159S0400000_40.l1;
        List list = (List) aLambdaS159S0400000_40.l0;
        Context context = templateTagContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1893700zGn c1893700zGn = new C1893700zGn(context);
        c1893700zGn.LJI(labelImageInfo);
        List actions = C14FX.LIZ(list, labelElement.eventId);
        Intrinsics.checkNotNullParameter(actions, "actions");
        Iterator it = ((ArrayList) actions).iterator();
        while (it.hasNext()) {
            C14FZ c14fz = (C14FZ) it.next();
            if (c14fz instanceof C20275514Fa) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1893700zGn, new ACListenerS16S0200000_2(c14fz, c1893700zGn, 546));
            }
        }
        templateTagContainer.addView(c1893700zGn);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d2 A[PHI: r11
      0x00d2: PHI (r11v3 android.graphics.drawable.Drawable) = (r11v1 android.graphics.drawable.Drawable), (r11v4 android.graphics.drawable.Drawable) binds: [B:49:0x00d0, B:44:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS159S0400000_40 r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS159S0400000_40.invoke$5(kotlin.jvm.internal.ALambdaS159S0400000_40):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS159S0400000_40 aLambdaS159S0400000_40) {
        C147P.LIZ("FeedVideoViewManagerTag_", "preloadFirstVideo buildFirstAweme");
        View view = ((C202522146b) aLambdaS159S0400000_40.l3).g;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedView");
            view = null;
        }
        view.setAlpha(1.0f);
        ((C202522146b) aLambdaS159S0400000_40.l3).getClass();
        C202522146b c202522146b = (C202522146b) aLambdaS159S0400000_40.l3;
        C202522146b.LJIJI(c202522146b, c202522146b.LJIIIZ(), null, ((Video) aLambdaS159S0400000_40.l2).getWidth(), ((Video) aLambdaS159S0400000_40.l2).getHeight(), 18);
        DmtStatusView dmtStatusView = ((C202522146b) aLambdaS159S0400000_40.l3).u;
        if (dmtStatusView != null) {
            dmtStatusView.reset(true);
        }
        ((Video) aLambdaS159S0400000_40.l2).setRationAndSourceId(((Aweme) aLambdaS159S0400000_40.l0).getAid());
        ((C20167713ou) aLambdaS159S0400000_40.l1).a = ((C202522146b) aLambdaS159S0400000_40.l3).LJIIIZ().getSurface();
        IPlayerManager iPlayerManagerLIZIZ = ((C20167713ou) aLambdaS159S0400000_40.l1).LIZIZ();
        if (iPlayerManagerLIZIZ != null) {
            iPlayerManagerLIZIZ.LJIIJ(((C202522146b) aLambdaS159S0400000_40.l3).LJIIIZ().getSurface());
        }
        ((C20167713ou) aLambdaS159S0400000_40.l1).LIZ(((C202522146b) aLambdaS159S0400000_40.l3).Q);
        C202522146b c202522146b2 = (C202522146b) aLambdaS159S0400000_40.l3;
        if (!c202522146b2.f4138J) {
            C146X c146x = c202522146b2.N;
            if (c146x != null) {
                c146x.LIZLLL(Integer.valueOf(((Aweme) aLambdaS159S0400000_40.l0).getAwemeType()));
            }
            ((C202522146b) aLambdaS159S0400000_40.l3).f4138J = true;
        }
        ((C202522146b) aLambdaS159S0400000_40.l3).getClass();
        if (AnonymousClass1477.B) {
            C20167713ou c20167713ou = C20167913ow.LIZ;
            c20167713ou.LJIIJ(((Aweme) aLambdaS159S0400000_40.l0).getVideo());
            c20167713ou.LJI();
            ((C202522146b) aLambdaS159S0400000_40.l3).LJFF().setVisibility(0);
            ((C202522146b) aLambdaS159S0400000_40.l3).LJ().setVisibility(8);
            C202522146b c202522146b3 = (C202522146b) aLambdaS159S0400000_40.l3;
            c202522146b3.E = true;
            c202522146b3.LJJIFFI();
        } else {
            C20167913ow.LIZ.LJIIJ(((Aweme) aLambdaS159S0400000_40.l0).getVideo());
            ((C202522146b) aLambdaS159S0400000_40.l3).LJJIFFI();
            ((C202522146b) aLambdaS159S0400000_40.l3).LJJ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0400000_40(C202522146b c202522146b, Video video, Aweme aweme, C20167713ou c20167713ou, int i) {
        super(0);
        this.$t = i;
        this.l3 = c202522146b;
        this.l2 = video;
        this.l0 = aweme;
        this.l1 = c20167713ou;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0400000_40(InterfaceC20267514By interfaceC20267514By, Aweme aweme, DiggAction diggAction, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l3 = interfaceC20267514By;
        this.l1 = aweme;
        this.l0 = diggAction;
        this.l2 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0400000_40(C14AO c14ao, FeedBottomMaskPresenter feedBottomMaskPresenter, C14AO c14ao2, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = c14ao;
        this.l3 = feedBottomMaskPresenter;
        this.l2 = c14ao2;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS159S0400000_40(TemplateTagContainer templateTagContainer, TemplateTagContainer templateTagContainer2, LabelTextInfo labelTextInfo, LabelElement labelElement, List<? extends C14FZ> list) {
        super(0);
        this.$t = list;
        this.l3 = templateTagContainer;
        this.l2 = templateTagContainer2;
        this.l1 = labelTextInfo;
        this.l0 = labelElement;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS159S0400000_40(TemplateTagContainer templateTagContainer, TemplateTagContainer templateTagContainer2, LabelImageInfo labelImageInfo, LabelElement labelElement, List<? extends C14FZ> list) {
        super(0);
        this.$t = list;
        this.l3 = templateTagContainer;
        this.l2 = templateTagContainer2;
        this.l1 = labelImageInfo;
        this.l0 = labelElement;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS159S0400000_40(IBaseListFragmentPanel iBaseListFragmentPanel, IBaseListFragmentPanel iBaseListFragmentPanel2, Aweme aweme, Aweme aweme2, Function2<? super AbstractC19892712le, ? super Boolean, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l2 = iBaseListFragmentPanel;
        this.l1 = iBaseListFragmentPanel2;
        this.l3 = aweme;
        this.l0 = aweme2;
    }
}
