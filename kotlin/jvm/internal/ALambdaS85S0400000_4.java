package kotlin.jvm.internal;

import X.C09BI;
import X.C09CE;
import X.C1674750tZe;
import X.InterfaceC2027607qB;
import X.InterfaceC679930Qey;
import android.content.Intent;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeAutoRotatePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.EpisodePanelPayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public class ALambdaS85S0400000_4 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS85S0400000_4 aLambdaS85S0400000_4, Object obj) {
        Intent it = (Intent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.BooleanRef) aLambdaS85S0400000_4.l2).element = true;
        if (!((Ref.BooleanRef) aLambdaS85S0400000_4.l0).element) {
            ((InterfaceC679930Qey) aLambdaS85S0400000_4.l1).dismiss();
            Function1 function1 = (Function1) aLambdaS85S0400000_4.l3;
            if (function1 != null) {
                function1.invoke(it);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS85S0400000_4 aLambdaS85S0400000_4, Object obj) {
        ((Number) obj).intValue();
        ((Ref.BooleanRef) aLambdaS85S0400000_4.l2).element = true;
        if (!((Ref.BooleanRef) aLambdaS85S0400000_4.l0).element) {
            ((InterfaceC679930Qey) aLambdaS85S0400000_4.l1).dismiss();
            Function1 function1 = (Function1) aLambdaS85S0400000_4.l3;
            if (function1 != null) {
                function1.invoke(null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS85S0400000_4 aLambdaS85S0400000_4, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (((LandscapeAutoRotatePresenter) aLambdaS85S0400000_4.l3).a != zBooleanValue) {
            ((C09BI) aLambdaS85S0400000_4.l1).LIZJ(zBooleanValue, true, true);
            C09CE.LJJII(((LandscapeFeedItem) ((QModel) aLambdaS85S0400000_4.l0)).getAweme(), ((LandscapeActivityVM) aLambdaS85S0400000_4.l2).g1, ((C09BI) aLambdaS85S0400000_4.l1).LIZIZ(), zBooleanValue);
            ((LandscapeAutoRotatePresenter) aLambdaS85S0400000_4.l3).a = zBooleanValue;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS85S0400000_4 aLambdaS85S0400000_4, Object obj) {
        if (!((Boolean) obj).booleanValue() && ((ShareCompleteEvent) aLambdaS85S0400000_4.l1).showToast) {
            if (!((Aweme) aLambdaS85S0400000_4.l0).isAd()) {
                List<InterfaceC2027607qB> listLJJJLIIL = ((C1674750tZe) aLambdaS85S0400000_4.l3).LJJJLIIL();
                if (!(listLJJJLIIL instanceof Collection) || !listLJJJLIIL.isEmpty()) {
                    Iterator<T> it = listLJJJLIIL.iterator();
                    while (it.hasNext()) {
                        if (((InterfaceC2027607qB) it.next()).LJIJI()) {
                            final FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) aLambdaS85S0400000_4.l2;
                            Worker.postMain(new Runnable() { // from class: X.07q9
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    feedItemFragmentVM.w6.setValue(Boolean.FALSE);
                                    DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f114964, 1, 1).show();
                                }
                            });
                            break;
                        }
                    }
                }
            } else {
                final FeedItemFragmentVM feedItemFragmentVM2 = (FeedItemFragmentVM) aLambdaS85S0400000_4.l2;
                Worker.postMain(new Runnable() { // from class: X.07q9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        feedItemFragmentVM2.w6.setValue(Boolean.FALSE);
                        DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f114964, 1, 1).show();
                    }
                });
                break;
            }
        } else {
            final FeedItemFragmentVM feedItemFragmentVM3 = (FeedItemFragmentVM) aLambdaS85S0400000_4.l2;
            Worker.postMain(new Runnable() { // from class: X.07qA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    feedItemFragmentVM3.w6.setValue(Boolean.FALSE);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS85S0400000_4 r12, java.lang.Object r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS85S0400000_4.invoke$4(kotlin.jvm.internal.ALambdaS85S0400000_4, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0400000_4(LandscapeAutoRotatePresenter landscapeAutoRotatePresenter, C09BI c09bi, QModel qModel, LandscapeActivityVM landscapeActivityVM, int i) {
        super(1);
        this.$t = i;
        this.l3 = landscapeAutoRotatePresenter;
        this.l1 = c09bi;
        this.l0 = qModel;
        this.l2 = landscapeActivityVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0400000_4(ShareCompleteEvent shareCompleteEvent, Aweme aweme, C1674750tZe c1674750tZe, FeedItemFragmentVM feedItemFragmentVM, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareCompleteEvent;
        this.l0 = aweme;
        this.l3 = c1674750tZe;
        this.l2 = feedItemFragmentVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS85S0400000_4(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.BooleanRef booleanRef3, InterfaceC679930Qey interfaceC679930Qey, Function1<? super Intent, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = booleanRef;
        this.l0 = booleanRef2;
        this.l1 = booleanRef3;
        this.l3 = interfaceC679930Qey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0400000_4(DuxTextView duxTextView, DuxButton duxButton, Aweme aweme, EpisodePanelPayPresenter episodePanelPayPresenter, int i) {
        super(1);
        this.$t = i;
        this.l2 = duxTextView;
        this.l1 = duxButton;
        this.l0 = aweme;
        this.l3 = episodePanelPayPresenter;
    }
}
